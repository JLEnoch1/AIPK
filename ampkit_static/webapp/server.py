"""Web backend for AIPK: upload an APK, stream pipeline progress (SSE), serve the
HTML report.

Design constraints (single container, team-internal, lightweight):
  * One scan at a time — the AppShark/FlowDroid engines already assume one
    process per APK, and running several concurrently would stack JVM heaps.
  * Progress is derived from the pipeline's single logging choke point
    `_log_progress` (stages/infra.py) via a module-global hook. The hook is a
    global, not a contextvar — safe only because concurrency == 1.
  * No task queue / persistence: jobs live in memory, artifacts on disk under
    AMPKIT_DATA_DIR.
"""
from __future__ import annotations

import json
import os
import queue
import re
import shutil
import threading
from datetime import datetime
from pathlib import Path
from typing import Any

from fastapi import FastAPI, File, Form, HTTPException, Request, UploadFile
from fastapi.responses import FileResponse, JSONResponse, Response, StreamingResponse
from pydantic import BaseModel

from ampkit_static.stages.infra import set_progress_hook, sha256_file

ROOT = Path(__file__).resolve().parent.parent.parent  # repo root


def _default_data_dir() -> Path:
    """Default runtime data dir, externalized from the source tree.

    The container always sets AMPKIT_DATA_DIR (to /data via docker-compose /
    merge-deploy). For a bare local run, fall back to ~/.ampkit/data so
    uploads/scans never pollute the repo.
    """
    return (Path.home() / ".ampkit" / "data").resolve()


DATA_DIR = Path(os.environ.get("AMPKIT_DATA_DIR", str(_default_data_dir()))).resolve()
STATIC_DIR = Path(__file__).resolve().parent / "static"

# Shared access token. Empty -> no auth (rely on network isolation).
WEB_TOKEN = os.environ.get("AMPKIT_WEB_TOKEN", "").strip()

PROFILE = "static-m2"  # fixed: full 28-scenario profile (per product decision)

# File-size policy is deliberately separate from the reverse proxy's request-body
# limit.  The proxy must leave enough room for multipart headers/form fields,
# while this application limit is enforced against the APK bytes themselves.
try:
    AMPKIT_MAX_APK_MIB = int(os.environ.get("AMPKIT_MAX_APK_MIB", "200"))
except ValueError as exc:
    raise RuntimeError("AMPKIT_MAX_APK_MIB must be a positive integer") from exc
if AMPKIT_MAX_APK_MIB <= 0:
    raise RuntimeError("AMPKIT_MAX_APK_MIB must be a positive integer")

_MIB = 1024 * 1024
_MULTIPART_OVERHEAD_ALLOWANCE_BYTES = _MIB

# Chunked-upload policy. Splitting the request body lets a large APK pass
# through a reverse proxy whose per-request body cap / read timeout is far
# below the APK size (e.g. the lingji platform ingress at 100 MiB / ~60 s).
# Each chunk is a raw POST body well under any such limit.
try:
    _UPLOAD_CHUNK_MIB = int(os.environ.get("AMPKIT_UPLOAD_CHUNK_MIB", "8"))
except ValueError as exc:
    raise RuntimeError("AMPKIT_UPLOAD_CHUNK_MIB must be a positive integer") from exc
if _UPLOAD_CHUNK_MIB <= 0:
    raise RuntimeError("AMPKIT_UPLOAD_CHUNK_MIB must be a positive integer")
_UPLOAD_CHUNK_BYTES = _UPLOAD_CHUNK_MIB * _MIB

# In-flight chunked uploads. Sessions live in memory (like scan jobs — no
# durable queue) with chunk bytes and a manifest persisted under DATA_DIR so a
# dropped/replayed chunk is idempotent and survives a per-worker restart.
_uploads: dict[str, dict[str, Any]] = {}
_uploads_lock = threading.Lock()

# ── canonical stage skeleton ──────────────────────────────────────────────
# (key, label, kind). kind: always | default | ifds | llm
# "default" stages run only on the CHA path (--enable-ifds off); "ifds" stages
# run only when IFDS is enabled; "llm" stages appear only when the LLM engine
# is enabled. Order mirrors the pipeline execution order.
STAGE_DEFS: list[tuple[str, str, str]] = [
    ("manifest", "Manifest 解析", "always"),
    ("jadx", "JADX 反编译", "always"),
    ("semgrep", "Semgrep 模式分析", "always"),
    ("cha-export", "CHA 调用图导出", "default"),
    ("graph-gate", "调用图完整性门禁", "default"),
    ("appshark", "AppShark 污点分析", "ifds"),
    ("flowdroid", "FlowDroid 污点分析", "ifds"),
    ("callgraph", "调用图边导出", "ifds"),
    ("reachability", "场景可达性", "always"),
    ("pre-llm", "LLM 上下文构建", "always"),
    ("llm", "LLM 语义评审", "always"),
    ("judge", "场景裁决", "always"),
    ("callgraph-verify", "LLM 轨迹验证", "llm"),
    ("llm-guard-assessment", "LLM 防护评估", "llm"),
    ("evidence-chain", "证据链与定级", "always"),
    ("detection-matrix", "检测矩阵", "always"),
    ("report-fields", "报告字段补全", "always"),
    ("report", "报告生成", "always"),
]

_STAGE_RE = re.compile(r"^stage:\s*([a-z0-9-]+)\s*—\s*(.*)$")

_END = object()  # SSE end-of-stream sentinel


def _now() -> str:
    return datetime.now().astimezone().isoformat(timespec="seconds")


def build_skeleton(enable_ifds: bool, llm_enabled: bool) -> list[dict[str, Any]]:
    stages: list[dict[str, Any]] = []
    for key, label, kind in STAGE_DEFS:
        if kind == "default" and enable_ifds:
            continue
        if kind == "ifds" and not enable_ifds:
            continue
        if kind == "llm" and not llm_enabled:
            continue
        stages.append({"key": key, "label": label, "status": "pending", "detail": "", "ts": None})
    return stages


def _classify(detail: str) -> str:
    """Classify a stage message's terminal state from its detail text."""
    low = detail.strip().lower()
    if "non-fatal" in low or "continuing" in low:
        return "warn"
    if "failed" in low:
        return "failed"
    if (
        low.startswith(("done", "skipped"))
        or "passed" in low
        or "written" in low
        or "exported" in low
        or "contexts built" in low
        or "verified" in low
        or "p0=" in low
        or "review_items=" in low
    ):
        return "done"
    return "running"


class ScanJob:
    """One submitted scan: pipeline stages, an SSE event queue, and result metadata."""

    def __init__(
        self,
        scan_id: str,
        apk_name: str,
        upload_path: Path,
        output_dir: Path,
        llm_enabled: bool,
        enable_ifds: bool,
        use_cache: bool,
    ) -> None:
        self.scan_id = scan_id
        self.apk_name = apk_name
        self.upload_path = upload_path
        self.output_dir = output_dir
        self.llm_enabled = llm_enabled
        self.enable_ifds = enable_ifds
        self.use_cache = use_cache
        self.status = "queued"  # queued | running | done | failed
        self.error: str | None = None
        self.verdict_counts: dict[str, int] | None = None
        self.state: str | None = None
        self.created_ts = _now()
        self.finished_ts: str | None = None
        self.thread: threading.Thread | None = None

        self.stages = build_skeleton(enable_ifds, llm_enabled)
        self._index = {s["key"]: i for i, s in enumerate(self.stages)}
        self._lock = threading.Lock()
        self._events: queue.Queue[Any] = queue.Queue()

    # ── event plumbing ────────────────────────────────────────────────
    def _push(self, event: dict[str, Any]) -> None:
        self._events.put(event)

    def handle_message(self, raw: str) -> None:
        """Progress hook target: called from the scan thread via _log_progress."""
        self._push({"type": "log", "text": raw})
        if raw.startswith("scan complete"):
            self._set_all_done()
            self._push({"type": "complete"})
            return
        match = _STAGE_RE.match(raw)
        if not match:
            return
        key, detail = match.group(1), match.group(2)
        idx = self._index.get(key)
        if idx is None:
            return
        status = _classify(detail)
        with self._lock:
            # Monotonic advancement: any stage before this one that never
            # emitted a terminal message is now past.
            for i in range(idx):
                if self.stages[i]["status"] in ("pending", "running"):
                    self.stages[i]["status"] = "done"
            stage = self.stages[idx]
            stage["status"] = status
            stage["detail"] = detail
            stage["ts"] = _now()
        self._push({"type": "stage", "key": key, "status": status, "detail": detail})

    def _set_all_done(self) -> None:
        with self._lock:
            for stage in self.stages:
                if stage["status"] in ("pending", "running"):
                    stage["status"] = "done"

    def finish(self, status: str, error: str | None = None) -> None:
        with self._lock:
            self.status = status
            self.error = error
            self.finished_ts = _now()
        self._events.put(_END)

    # ── reads ─────────────────────────────────────────────────────────
    def snapshot(self) -> dict[str, Any]:
        with self._lock:
            stages = [dict(s) for s in self.stages]
            status = self.status
            verdict = dict(self.verdict_counts) if self.verdict_counts else None
            error = self.error
        done = sum(1 for s in stages if s["status"] in ("done", "failed", "warn"))
        total = len(stages)
        report_exists = (self.output_dir / "report.html").is_file()
        return {
            "scan_id": self.scan_id,
            "status": status,
            "apk_name": self.apk_name,
            "llm_enabled": self.llm_enabled,
            "enable_ifds": self.enable_ifds,
            "stages": stages,
            "progress": round(done / total, 3) if total else 1.0,
            "done_stages": done,
            "total_stages": total,
            "verdict_counts": verdict,
            "error": error,
            "report_url": f"/api/scan/{self.scan_id}/report" if report_exists else None,
        }


class ScanManager:
    """Owns all jobs and serializes pipeline execution (concurrency == 1)."""

    def __init__(self) -> None:
        self._jobs: dict[str, ScanJob] = {}
        self._lock = threading.Lock()
        self._semaphore = threading.Semaphore(1)

    def get(self, scan_id: str) -> ScanJob | None:
        with self._lock:
            return self._jobs.get(scan_id)

    def list(self) -> list[dict[str, Any]]:
        with self._lock:
            jobs = list(self._jobs.values())
        return [
            {
                "scan_id": j.scan_id,
                "status": j.status,
                "apk_name": j.apk_name,
                "llm_enabled": j.llm_enabled,
                "enable_ifds": j.enable_ifds,
                "created_ts": j.created_ts,
                "finished_ts": j.finished_ts,
            }
            for j in sorted(jobs, key=lambda x: x.created_ts, reverse=True)
        ]

    def submit(
        self,
        scan_id: str,
        apk_name: str,
        upload_path: Path,
        output_dir: Path,
        llm_enabled: bool,
        enable_ifds: bool,
        use_cache: bool,
    ) -> ScanJob:
        # scan_id is reserved by create_scan so the returned id matches the
        # on-disk upload/output paths; do not mint a second id here.
        job = ScanJob(
            scan_id, apk_name, upload_path, output_dir,
            llm_enabled, enable_ifds, use_cache,
        )
        with self._lock:
            self._jobs[scan_id] = job
        job.thread = threading.Thread(target=self._run, args=(job,), daemon=True)
        job.thread.start()
        return job

    def _run(self, job: ScanJob) -> None:
        self._semaphore.acquire()
        try:
            with job._lock:
                job.status = "running"
            job._push({"type": "status", "status": "running"})
            set_progress_hook(job.handle_message)
            try:
                # Imported here so app startup stays light and the CLI path
                # never drags in FastAPI on the reverse import.
                from ampkit_static.pipeline import scan_apk

                summary = scan_apk(
                    apk=job.upload_path,
                    output=job.output_dir,
                    profile=PROFILE,
                    cache_dir=None,
                    use_cache=job.use_cache,
                    always_deep=False,
                    inject_fault=None,
                    appshark_timeout_seconds=240,
                    flowdroid_timeout_seconds=1800,
                    llm_enabled=job.llm_enabled,
                    llm_model=None,
                    llm_api=None,
                    enable_ifds=job.enable_ifds,
                    resume=False,
                    apk_name=job.apk_name,
                )
                job.verdict_counts = summary.get("verdict_counts")
                job.state = summary.get("state")
            except Exception as exc:  # noqa: BLE001 — surface any scan failure
                job._set_all_done()
                job.finish("failed", error=f"{type(exc).__name__}: {exc}")
                return
            job.finish("done")
        finally:
            set_progress_hook(None)
            self._semaphore.release()


manager = ScanManager()
app = FastAPI(title="AIPK Static Web", version="2.0.0")


# ── auth ────────────────────────────────────────────────────────────────
@app.middleware("http")
async def require_token(request: Request, call_next):
    if WEB_TOKEN:
        token = request.query_params.get("token")
        auth_header = request.headers.get("authorization", "")
        if auth_header.lower().startswith("bearer "):
            token = auth_header[7:].strip()
        if token != WEB_TOKEN:
            return JSONResponse({"detail": "unauthorized"}, status_code=401)

    # Reject a request before multipart parsing only when its total body is
    # unambiguously too large.  Exact-limit APKs remain valid because multipart
    # framing and the boolean form fields add bytes beyond the APK itself.
    if request.method == "POST" and request.url.path == "/api/scan":
        raw_content_length = request.headers.get("content-length")
        if raw_content_length:
            try:
                content_length = int(raw_content_length)
            except ValueError:
                content_length = None
            if (
                content_length is not None
                and content_length
                > _max_apk_bytes() + _MULTIPART_OVERHEAD_ALLOWANCE_BYTES
            ):
                return _apk_too_large_response()
    return await call_next(request)


def _max_apk_bytes() -> int:
    return AMPKIT_MAX_APK_MIB * _MIB


def _apk_too_large_response() -> JSONResponse:
    return JSONResponse(
        status_code=413,
        content={
            "code": "apk_too_large",
            "detail": f"APK exceeds {AMPKIT_MAX_APK_MIB} MiB",
            "max_bytes": _max_apk_bytes(),
        },
    )


def _new_scan_id() -> str:
    return f"scan-{datetime.now():%Y%m%d%H%M%S}-{os.urandom(3).hex()}"


def _submit_job(
    scan_id: str,
    apk_name: str,
    upload_path: Path,
    output_dir: Path,
    llm: bool,
    enable_ifds: bool,
    use_cache: bool,
) -> dict[str, str]:
    """Hand a validated APK to the scan manager, cleaning up on submission failure."""
    try:
        job = manager.submit(
            scan_id=scan_id,
            apk_name=apk_name,
            upload_path=upload_path,
            output_dir=output_dir,
            llm_enabled=llm,
            enable_ifds=enable_ifds,
            use_cache=use_cache,
        )
    except Exception:
        # A file is not a submitted scan until the manager has accepted it.
        # Avoid orphaning a validated APK when thread/job creation fails.
        upload_path.unlink(missing_ok=True)
        try:
            output_dir.rmdir()
        except OSError:
            pass
        raise
    return {"scan_id": job.scan_id, "profile": PROFILE}


# ── chunked upload session helpers ──────────────────────────────────────
class UploadInitRequest(BaseModel):
    filename: str
    total_size: int
    total_chunks: int
    sha256: str | None = None


class UploadCompleteRequest(BaseModel):
    upload_id: str
    llm: bool = False
    enable_ifds: bool = False
    use_cache: bool = True


def _session_dir(upload_id: str) -> Path:
    return DATA_DIR / "uploads" / upload_id


def _expected_chunk_size(total_size: int, chunk_index: int, total_chunks: int) -> int:
    if chunk_index < total_chunks - 1:
        return _UPLOAD_CHUNK_BYTES
    return total_size - _UPLOAD_CHUNK_BYTES * (total_chunks - 1)


def _sse(payload: dict[str, Any]) -> str:
    return f"data: {json.dumps(payload, ensure_ascii=False)}\n\n"


# ── routes ──────────────────────────────────────────────────────────────
@app.get("/healthz")
def healthz() -> dict[str, str]:
    return {"status": "ok"}


@app.get("/api/config")
def public_config() -> dict[str, Any]:
    """Return non-secret limits needed by the upload UI."""
    return {
        "profile": PROFILE,
        "max_apk_mib": AMPKIT_MAX_APK_MIB,
        "max_apk_bytes": _max_apk_bytes(),
        "chunk_size_bytes": _UPLOAD_CHUNK_BYTES,
    }


@app.get("/")
def index() -> Response:
    return FileResponse(STATIC_DIR / "index.html")


@app.get("/api/scans")
def list_scans() -> dict[str, Any]:
    return {"scans": manager.list()}


@app.post("/api/scan")
async def create_scan(
    file: UploadFile = File(...),
    llm: bool = Form(False),
    enable_ifds: bool = Form(False),
    use_cache: bool = Form(True),
) -> Any:
    uploads_dir = DATA_DIR / "uploads"
    scans_dir = DATA_DIR / "scans"

    # Reserve a scan id first so output dir is deterministic and unique.
    scan_id = _new_scan_id()
    upload_path = uploads_dir / f"{scan_id}.apk"
    part_path = upload_path.with_suffix(".apk.part")
    output_dir = scans_dir / scan_id

    try:
        uploads_dir.mkdir(parents=True, exist_ok=True)
        scans_dir.mkdir(parents=True, exist_ok=True)

        apk_name = file.filename or "upload.apk"
        if not apk_name.lower().endswith(".apk"):
            raise HTTPException(status_code=400, detail="file must be an .apk")

        uploaded_bytes = 0
        too_large = False
        with part_path.open("xb") as handle:
            while True:
                chunk = await file.read(_MIB)
                if not chunk:
                    break
                uploaded_bytes += len(chunk)
                if uploaded_bytes > _max_apk_bytes():
                    too_large = True
                    break
                handle.write(chunk)

        if too_large:
            part_path.unlink(missing_ok=True)
            upload_path.unlink(missing_ok=True)
            return _apk_too_large_response()

        # Publish only a complete, size-validated APK. os.replace is atomic on
        # the uploads filesystem and prevents workers from observing .part data.
        os.replace(part_path, upload_path)
    except Exception:
        part_path.unlink(missing_ok=True)
        upload_path.unlink(missing_ok=True)
        raise
    finally:
        await file.close()

    return _submit_job(
        scan_id=scan_id,
        apk_name=apk_name,
        upload_path=upload_path,
        output_dir=output_dir,
        llm=llm,
        enable_ifds=enable_ifds,
        use_cache=use_cache,
    )


@app.post("/api/upload/init")
def upload_init(req: UploadInitRequest) -> dict[str, Any]:
    if not req.filename.lower().endswith(".apk"):
        raise HTTPException(status_code=400, detail="file must be an .apk")
    if req.total_size <= 0 or req.total_size > _max_apk_bytes():
        raise HTTPException(status_code=413, detail=f"APK exceeds {AMPKIT_MAX_APK_MIB} MiB")
    expected_chunks = (req.total_size + _UPLOAD_CHUNK_BYTES - 1) // _UPLOAD_CHUNK_BYTES
    if req.total_chunks != expected_chunks:
        raise HTTPException(status_code=400, detail=f"total_chunks must be {expected_chunks}")

    upload_id = f"up-{datetime.now():%Y%m%d%H%M%S}-{os.urandom(3).hex()}"
    session_dir = _session_dir(upload_id)
    chunks_dir = session_dir / "chunks"
    try:
        chunks_dir.mkdir(parents=True, exist_ok=False)
    except FileExistsError:
        # Practically unreachable with a random id; surface rather than clobber.
        raise HTTPException(status_code=409, detail="upload id collision")

    manifest = {
        "upload_id": upload_id,
        "filename": req.filename,
        "total_size": req.total_size,
        "total_chunks": req.total_chunks,
        "chunk_size": _UPLOAD_CHUNK_BYTES,
        "sha256": req.sha256,
        "created_ts": _now(),
    }
    (session_dir / "manifest.json").write_text(json.dumps(manifest), encoding="utf-8")
    with _uploads_lock:
        _uploads[upload_id] = {
            "received": set(),
            "filename": req.filename,
            "total_size": req.total_size,
            "total_chunks": req.total_chunks,
            "sha256": req.sha256,
        }
    return {"upload_id": upload_id, "chunk_size": _UPLOAD_CHUNK_BYTES}


@app.post("/api/upload/chunk")
async def upload_chunk(upload_id: str, chunk_index: int, request: Request) -> dict[str, Any]:
    with _uploads_lock:
        session = _uploads.get(upload_id)
    if session is None:
        raise HTTPException(status_code=404, detail="upload session not found")

    total_chunks = session["total_chunks"]
    total_size = session["total_size"]
    if chunk_index < 0 or chunk_index >= total_chunks:
        raise HTTPException(status_code=400, detail="chunk_index out of range")

    body = await request.body()
    expected = _expected_chunk_size(total_size, chunk_index, total_chunks)
    if len(body) != expected:
        raise HTTPException(
            status_code=400,
            detail=f"chunk {chunk_index} must be {expected} bytes, got {len(body)}",
        )

    chunks_dir = _session_dir(upload_id) / "chunks"
    # Idempotent overwrite: a replayed/retried chunk writes the same bytes.
    (chunks_dir / f"{chunk_index:06d}").write_bytes(body)
    with _uploads_lock:
        session["received"].add(chunk_index)
        received = sorted(session["received"])
    return {
        "received_count": len(received),
        "total_chunks": total_chunks,
        "received": received,
    }


@app.post("/api/upload/complete")
def upload_complete(req: UploadCompleteRequest) -> dict[str, str]:
    with _uploads_lock:
        session = _uploads.get(req.upload_id)
    if session is None:
        raise HTTPException(status_code=404, detail="upload session not found")

    total_chunks = session["total_chunks"]
    missing = [i for i in range(total_chunks) if i not in session["received"]]
    if missing:
        raise HTTPException(
            status_code=400,
            detail={"code": "chunks_missing", "missing": missing},
        )

    session_dir = _session_dir(req.upload_id)
    chunks_dir = session_dir / "chunks"
    merged_path = session_dir / "merged.apk"

    # Merge chunks in order. "xb" guards against a double-complete racing.
    try:
        with merged_path.open("xb") as out:
            for i in range(total_chunks):
                out.write((chunks_dir / f"{i:06d}").read_bytes())
    except FileExistsError:
        raise HTTPException(status_code=409, detail="upload already completed")

    if merged_path.stat().st_size != session["total_size"]:
        merged_path.unlink(missing_ok=True)
        raise HTTPException(status_code=400, detail="merged size mismatch")

    if session["sha256"] and sha256_file(merged_path) != session["sha256"]:
        merged_path.unlink(missing_ok=True)
        raise HTTPException(status_code=400, detail="sha256 mismatch")

    scans_dir = DATA_DIR / "scans"
    scan_id = _new_scan_id()
    uploads_dir = DATA_DIR / "uploads"
    uploads_dir.mkdir(parents=True, exist_ok=True)
    scans_dir.mkdir(parents=True, exist_ok=True)
    final_path = uploads_dir / f"{scan_id}.apk"
    os.replace(merged_path, final_path)

    # Release the session (best effort) before handing off the APK.
    with _uploads_lock:
        _uploads.pop(req.upload_id, None)
    shutil.rmtree(session_dir, ignore_errors=True)

    return _submit_job(
        scan_id=scan_id,
        apk_name=session["filename"],
        upload_path=final_path,
        output_dir=scans_dir / scan_id,
        llm=req.llm,
        enable_ifds=req.enable_ifds,
        use_cache=req.use_cache,
    )


@app.get("/api/scan/{scan_id}")
def scan_status(scan_id: str) -> dict[str, Any]:
    job = manager.get(scan_id)
    if job is None:
        raise HTTPException(status_code=404, detail="scan not found")
    return job.snapshot()


@app.get("/api/scan/{scan_id}/events")
def scan_events(scan_id: str) -> StreamingResponse:
    job = manager.get(scan_id)
    if job is None:
        raise HTTPException(status_code=404, detail="scan not found")

    def stream():
        yield _sse({"type": "snapshot", **job.snapshot()})
        while True:
            try:
                item = job._events.get(timeout=15)
            except queue.Empty:
                yield ": ping\n\n"
                continue
            if item is _END:
                yield _sse({"type": "done", **job.snapshot()})
                break
            yield _sse({"type": "event", "data": item})

    return StreamingResponse(
        stream(),
        media_type="text/event-stream",
        headers={
            "Cache-Control": "no-cache",
            "Connection": "keep-alive",
            "X-Accel-Buffering": "no",
        },
    )


@app.get("/api/scan/{scan_id}/report")
def scan_report(scan_id: str) -> Response:
    job = manager.get(scan_id)
    if job is None:
        raise HTTPException(status_code=404, detail="scan not found")
    report = job.output_dir / "report.html"
    if not report.is_file():
        raise HTTPException(status_code=404, detail="report not ready")
    return FileResponse(report, media_type="text/html")
