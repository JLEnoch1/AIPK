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

from ampkit_static import __version__ as AMPKIT_VERSION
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

# ── baseline stage skeleton (baseline-compliance-detect skill) ────────────
# 2026-10-12 换水管：合规轨从 ampkit_static.baseline.run_baseline（pack/context/
# surfaces/matrix/report 五阶段）整体切到 reverse-skill 的 baseline-compliance-detect
# 扫描器（25 项基线检测）。阶段键与 scan_baseline.run() 的 progress 发射点对齐。
BASELINE_STAGE_DEFS: list[tuple[str, str]] = [
    ("decode", "解包（apktool）"),
    ("decompile", "反编译（jadx）"),
    ("faces", "取证面采集"),
    ("detect", "25 项判定"),
    ("review", "LLM 形态复核"),
    ("report", "报告生成"),
]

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


class BaseJob:
    """Shared plumbing for one submitted job: stage list, SSE queue, lifecycle.

    Two concrete tracks live on top of it (DEC-034 two-track rule):
      * ScanJob     — vulnerability track, stages parsed from _log_progress
      * BaselineJob — compliance baseline track, stages driven by the skill
                      scanner's progress callback (2.1.9 换水管后引擎是
                      baseline_skill.scan_baseline，不再是 run_baseline)

    Both share one ScanManager and one semaphore (concurrency == 1 container-wide).
    """

    mode = "job"

    def __init__(self, job_id: str, apk_name: str, upload_path: Path, output_dir: Path) -> None:
        self.scan_id = job_id  # generic job id — kept as `scan_id` in payloads for API stability
        self.apk_name = apk_name
        self.upload_path = upload_path
        self.output_dir = output_dir
        self.status = "queued"  # queued | running | done | failed
        self.error: str | None = None
        self.created_ts = _now()
        self.finished_ts: str | None = None
        self.thread: threading.Thread | None = None

        self.stages: list[dict[str, Any]] = []
        self._index: dict[str, int] = {}
        self._lock = threading.Lock()
        self._events: queue.Queue[Any] = queue.Queue()

    # ── event plumbing ────────────────────────────────────────────────
    def _push(self, event: dict[str, Any]) -> None:
        self._events.put(event)

    def _advance_stage(self, key: str, detail: str) -> None:
        """Set stage `key` per its detail text, monotonically completing earlier stages."""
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
    def _base_snapshot(self) -> dict[str, Any]:
        with self._lock:
            stages = [dict(s) for s in self.stages]
            status = self.status
            error = self.error
        done = sum(1 for s in stages if s["status"] in ("done", "failed", "warn"))
        total = len(stages)
        report_exists = (self.output_dir / "report.html").is_file()
        return {
            "scan_id": self.scan_id,
            "mode": self.mode,
            "status": status,
            "apk_name": self.apk_name,
            "stages": stages,
            "progress": round(done / total, 3) if total else 1.0,
            "done_stages": done,
            "total_stages": total,
            "error": error,
            "report_url": f"/api/scan/{self.scan_id}/report" if report_exists else None,
        }

    def snapshot(self) -> dict[str, Any]:
        return self._base_snapshot()


class ScanJob(BaseJob):
    """One submitted scan: pipeline stages, an SSE event queue, and result metadata."""

    mode = "scan"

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
        super().__init__(scan_id, apk_name, upload_path, output_dir)
        self.llm_enabled = llm_enabled
        self.enable_ifds = enable_ifds
        self.use_cache = use_cache
        self.verdict_counts: dict[str, int] | None = None
        self.state: str | None = None

        self.stages = build_skeleton(enable_ifds, llm_enabled)
        self._index = {s["key"]: i for i, s in enumerate(self.stages)}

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
        self._advance_stage(match.group(1), match.group(2))

    # ── reads ─────────────────────────────────────────────────────────
    def snapshot(self) -> dict[str, Any]:
        snap = self._base_snapshot()
        with self._lock:
            verdict = dict(self.verdict_counts) if self.verdict_counts else None
        snap.update({
            "llm_enabled": self.llm_enabled,
            "enable_ifds": self.enable_ifds,
            "verdict_counts": verdict,
        })
        return snap


class BaselineJob(BaseJob):
    """One submitted compliance baseline run (baseline-compliance-detect skill).

    2026-10-12 换水管：分析引擎从 ampkit_static.baseline.run_baseline 整体切到
    reverse-skill `baseline-compliance-detect/scripts/scan_baseline.py`（25 项
    基线检测，三态判定 风险/安全/未检测）。Stages follow the skill scanner's
    progress emission (decode/decompile/faces/detect/review/report — 六段，
    与 BASELINE_STAGE_DEFS 一致). Counts are
    three-state — never verdict_counts (the two value domains are
    non-interchangeable, AD-6).
    """

    mode = "baseline"

    def __init__(self, job_id: str, apk_name: str, upload_path: Path, output_dir: Path) -> None:
        super().__init__(job_id, apk_name, upload_path, output_dir)
        self.baseline_counts: dict[str, int] | None = None
        self.manual_followup_count: int | None = None
        self.surface_states: dict[str, str] | None = None

        self.stages = [
            {"key": key, "label": label, "status": "pending", "detail": "", "ts": None}
            for key, label in BASELINE_STAGE_DEFS
        ]
        self._index = {s["key"]: i for i, s in enumerate(self.stages)}

    def progress(self, stage: str, detail: str) -> None:
        """Progress callback handed to the skill scanner's run(); also used for log lines."""
        self._push({"type": "log", "text": f"stage: {stage} — {detail}"})
        self._advance_stage(stage, detail)

    def snapshot(self) -> dict[str, Any]:
        snap = self._base_snapshot()
        with self._lock:
            counts = dict(self.baseline_counts) if self.baseline_counts else None
            followup = self.manual_followup_count
            surface_states = dict(self.surface_states) if self.surface_states else None
        snap.update({
            # uniform rendering fields (frontend expects these keys on every job)
            "llm_enabled": False,
            "enable_ifds": False,
            "verdict_counts": None,
            "baseline_counts": counts,
            "manual_followup_count": followup,
            "surface_states": surface_states,
        })
        return snap


# ── restart persistence（2026-10-12 报障：重启后历史报告 404） ──────────────
# The manager is in-memory: after a deploy/restart every pre-restart job id
# vanishes from the history list and /api/scan/{id}/report 404s even though the
# artifacts are still on disk under DATA_DIR/baselines/<id>/. Recovery below
# rebuilds a minimal done-state BaselineJob from the artifacts so the shared
# routes (history / report / artifact / status) keep serving.
def _disk_baseline_ids() -> list[str]:
    """Baseline job dirs with a rendered report on disk, newest first."""
    root = DATA_DIR / "baselines"
    if not root.is_dir():
        return []
    out = []
    for d in root.iterdir():
        if d.is_dir() and (d / "report.html").is_file():
            out.append(d.name)
    return sorted(out, reverse=True)  # job ids embed a timestamp prefix


def _disk_baseline_job(job_id: str) -> BaselineJob | None:
    """Rebuild a finished baseline job from disk artifacts (or None)."""
    if not job_id or "/" in job_id or job_id.startswith("."):
        return None
    out = DATA_DIR / "baselines" / job_id
    if not (out / "report.html").is_file():
        return None
    job = BaselineJob(job_id, apk_name="", upload_path=out, output_dir=out)
    job.status = "done"
    counts: dict[str, int] | None = None
    try:
        data = json.loads((out / "findings.json").read_text(encoding="utf-8"))
        job.apk_name = (
            str(data.get("app_label") or "").strip()
            or Path(str(data.get("apk", ""))).name
        )
        counts = data.get("counts") or None
    except (OSError, json.JSONDecodeError):
        pass
    job.baseline_counts = counts
    job.manual_followup_count = (counts or {}).get("未检测", 0)
    try:
        ts = datetime.fromtimestamp(out.stat().st_mtime).astimezone()
        job.created_ts = ts.isoformat(timespec="seconds")
        job.finished_ts = job.created_ts
    except OSError:
        pass
    return job


def _disk_scan_ids() -> list[str]:
    """Scan job dirs with a rendered report on disk, newest first.

    _disk_baseline_ids() 的漏洞轨对偶（2026-10-28 结构治理轮：2.1.1 修复只给
    合规轨做了磁盘兜底，重启后漏洞轨的历史行与报告 URL 同样丢失——两轨共用
    history/report/artifact/status 路由集，恢复能力必须对称）。
    """
    root = DATA_DIR / "scans"
    if not root.is_dir():
        return []
    out = []
    for d in root.iterdir():
        if d.is_dir() and (d / "report.html").is_file():
            out.append(d.name)
    return sorted(out, reverse=True)  # job ids embed a timestamp prefix


def _disk_scan_job(job_id: str) -> ScanJob | None:
    """Rebuild a finished scan job from disk artifacts (or None).

    数据来源全部是既有扫描产物，**不新增任何持久化字段**——run.json 与
    findings.json 被 E2E-09 golden 字节钉死，不可加键：
      - apk_name / state / 时间戳 ← run.json（artifact.name / state / started_at）
      - verdict_counts ← findings.json 重算 Counter(finding.verdict)——与
        pipeline.py:3051 的内存计算同源同式（findings.json 即 merged_findings，
        pipeline.py:2925），重算值与重启前内存值恒等
      - llm_enabled / enable_ifds 无法从产物恢复（run.json 不记录提交参数），
        置 False——沿用 _disk_baseline_job 统一渲染字段的先例；只影响历史
        徽标展示，报告/artifact 内容本体不受影响。
    """
    if not job_id or "/" in job_id or job_id.startswith("."):
        return None
    out = DATA_DIR / "scans" / job_id
    if not (out / "report.html").is_file():
        return None
    job = ScanJob(
        job_id, apk_name="", upload_path=out, output_dir=out,
        llm_enabled=False, enable_ifds=False, use_cache=True,
    )
    job.status = "done"
    started: Any = None
    finished: Any = None
    try:
        run = json.loads((out / "run.json").read_text(encoding="utf-8"))
        job.apk_name = str((run.get("artifact") or {}).get("name") or "")
        job.state = run.get("state")
        started, finished = run.get("started_at"), run.get("finished_at")
    except (OSError, json.JSONDecodeError, AttributeError):
        pass
    try:
        findings = json.loads((out / "findings.json").read_text(encoding="utf-8"))
    except (OSError, json.JSONDecodeError):
        findings = None
    if isinstance(findings, list):
        counts: dict[str, int] = {}
        for finding in findings:
            if isinstance(finding, dict):
                verdict = str(finding.get("verdict") or "")
                if verdict:
                    counts[verdict] = counts.get(verdict, 0) + 1
        job.verdict_counts = counts or None

    def _iso(value: Any) -> str | None:
        try:
            return datetime.fromisoformat(str(value)).isoformat(timespec="seconds")
        except (TypeError, ValueError):
            return None

    job.created_ts = _iso(started) or job.created_ts
    job.finished_ts = _iso(finished) or job.created_ts
    if _iso(started) is None:
        # run.json 缺失/不可解析 → 目录 mtime 兜底（与 baseline 侧同款形态）。
        try:
            ts = datetime.fromtimestamp(out.stat().st_mtime).astimezone()
            job.created_ts = ts.isoformat(timespec="seconds")
            job.finished_ts = job.created_ts
        except OSError:
            pass
    return job


class ScanManager:
    """Owns all jobs and serializes execution (concurrency == 1, both tracks).

    The single semaphore is shared by the vulnerability scan and the baseline
    track on purpose: one container, JVM-heavy tools on both sides (FlowDroid /
    apktool+aapt2), and the module-global progress hook is only safe at
    concurrency == 1.
    """

    def __init__(self) -> None:
        self._jobs: dict[str, BaseJob] = {}
        self._lock = threading.Lock()
        self._semaphore = threading.Semaphore(1)

    def get(self, scan_id: str) -> BaseJob | None:
        with self._lock:
            job = self._jobs.get(scan_id)
        if job is not None:
            return job
        # Restart persistence: pre-restart job ids are gone from memory while
        # their artifacts live on under DATA_DIR/{scans,baselines}/<id>/ —
        # recover a done-state job so history/report/artifact routes keep
        # serving (2026-10-12 user report: report URLs dead after deploy;
        # 2026-10-28 补齐漏洞轨对称侧)。按磁盘目录路由：id 带 scan-/baseline-
        # 前缀，但目录存在性才是真相（兼容前缀时代之前的历史 id）。
        if (DATA_DIR / "scans" / scan_id).is_dir():
            return _disk_scan_job(scan_id)
        return _disk_baseline_job(scan_id)

    def list(self) -> list[dict[str, Any]]:
        with self._lock:
            jobs = list(self._jobs.values())
        rows = [
            {
                "scan_id": j.scan_id,
                "mode": j.mode,
                "status": j.status,
                "apk_name": j.apk_name,
                "llm_enabled": getattr(j, "llm_enabled", False),
                "enable_ifds": getattr(j, "enable_ifds", False),
                "created_ts": j.created_ts,
                "finished_ts": j.finished_ts,
            }
            for j in jobs
        ]
        # 同上：重启后历史列表不丢——磁盘上有产物的 baseline job 并入列表。
        seen = {r["scan_id"] for r in rows}
        for name in _disk_baseline_ids():
            if name in seen:
                continue
            job = _disk_baseline_job(name)
            if job is not None:
                rows.append({
                    "scan_id": job.scan_id,
                    "mode": job.mode,
                    "status": job.status,
                    "apk_name": job.apk_name,
                    "llm_enabled": False,
                    "enable_ifds": False,
                    "created_ts": job.created_ts,
                    "finished_ts": job.finished_ts,
                })
        # 同上：漏洞轨对称侧（2026-10-28）——磁盘 scan job 并入历史列表。
        # 两轨 id 前缀不同（scan-/baseline-），rows 内不会互撞。
        for name in _disk_scan_ids():
            if name in seen:
                continue
            job = _disk_scan_job(name)
            if job is not None:
                rows.append({
                    "scan_id": job.scan_id,
                    "mode": job.mode,
                    "status": job.status,
                    "apk_name": job.apk_name,
                    "llm_enabled": False,
                    "enable_ifds": False,
                    "created_ts": job.created_ts,
                    "finished_ts": job.finished_ts,
                })
        rows.sort(key=lambda r: r["created_ts"] or "", reverse=True)
        return rows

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

    def submit_baseline(
        self,
        job_id: str,
        apk_name: str,
        upload_path: Path,
        output_dir: Path,
    ) -> BaselineJob:
        """Queue a compliance baseline run. Distinct worker method (`_run_baseline_job`)
        so scan-side test doubles never intercept it — and vice versa."""
        job = BaselineJob(job_id, apk_name, upload_path, output_dir)
        with self._lock:
            self._jobs[job_id] = job
        job.thread = threading.Thread(target=self._run_baseline_job, args=(job,), daemon=True)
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

    def _run_baseline_job(self, job: BaselineJob) -> None:
        self._semaphore.acquire()
        try:
            with job._lock:
                job.status = "running"
            job._push({"type": "status", "status": "running"})
            try:
                scanner = _load_baseline_skill_scanner()
                try:
                    findings = scanner.run(
                        job.upload_path,
                        job.output_dir,
                        skip_jadx=False,
                        progress=job.progress,
                        keep_decode=_baseline_keep_decode(),
                        # None = 自动：LLM 配置在（.env/AMPKIT_LLM_*）即复核，
                        # 未配置则 review 阶段如实 skipped（机器轨判定为准）。
                        llm_review=None,
                    )
                except Exception as exc:  # noqa: BLE001 — scanner fatal → job failed
                    job._set_all_done()
                    job.finish("failed", error=f"BaselineSkillError: {exc}")
                    return
                # report-baseline.html → report.html：/report 路由与前端零改动
                src = job.output_dir / "report-baseline.html"
                if src.is_file():
                    shutil.copyfile(src, job.output_dir / "report.html")
                counts = {"安全": 0, "风险": 0, "未检测": 0}
                for item in findings.get("items", []):
                    counts[item["result"]] = counts.get(item["result"], 0) + 1
                with job._lock:
                    # 历史行显示应用名（findings app_label），回退上传文件名
                    if findings.get("app_label"):
                        job.apk_name = str(findings["app_label"])
                    job.baseline_counts = counts
                    job.manual_followup_count = counts.get("未检测", 0)
                    job.surface_states = None
            except Exception as exc:  # noqa: BLE001 — surface any baseline failure
                job._set_all_done()
                job.finish("failed", error=f"{type(exc).__name__}: {exc}")
                return
            job._set_all_done()
            job._push({"type": "complete"})
            job.finish("done")
        finally:
            self._semaphore.release()


manager = ScanManager()


# ── baseline-compliance-detect skill loader（2026-10-12 换水管） ──────────
def _baseline_skill_script() -> Path:
    """Resolve the skill scanner script. Precedence:
    1. AMPKIT_BASELINE_SKILL_SCRIPT env（部署树显式指认）
    2. repo 内 reverse-skill checkout（本地/开发——作者源）
    3. **包内 vendor 副本**（ampkit_static/baseline_skill/scan_baseline.py——
       容器没有 reverse-skill，运行源靠它；同步由 tests/test_baseline_skill_sync.py 守护）
    """
    override = os.environ.get("AMPKIT_BASELINE_SKILL_SCRIPT")
    if override:
        return Path(override)
    skill = (
        ROOT / "reverse-skill" / "skills" / "baseline-compliance-detect"
        / "scripts" / "scan_baseline.py"
    )
    if skill.is_file():
        return skill
    from ampkit_static.baseline_skill import scan_baseline as _sb
    return Path(_sb.__file__)


def _load_baseline_skill_scanner():
    """importlib-load the skill scanner module (no package structure).

    The script only defines functions/constants at import time (main() is
    __main__-guarded), so exec_module is side-effect free.
    """
    import importlib.util

    script = _baseline_skill_script()
    if not script.is_file():
        raise RuntimeError(
            f"baseline-compliance-detect scanner not found: {script} "
            "(set AMPKIT_BASELINE_SKILL_SCRIPT or checkout reverse-skill)"
        )
    spec = importlib.util.spec_from_file_location("baseline_skill_scan", script)
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)  # type: ignore[union-attr]
    return mod


def _baseline_keep_decode() -> bool:
    """Web jobs default to cleaning apktool_out/jadx_out after the report is
    rendered (a 100MB APK decodes to ~650MB; job history would fill the disk).
    Set AMPKIT_BASELINE_KEEP_DECODE=1 to retain trees for debugging."""
    return os.environ.get("AMPKIT_BASELINE_KEEP_DECODE", "") == "1"
# 版本号单一来源 = ampkit_static.__version__。此处曾是硬编码字面量 "2.1.0"，
# 2026-09-22 混合包事故取证时发现的漂移陷阱：openapi 版本无法作为部署鉴别器。
app = FastAPI(title="AIPK Static Web", version=AMPKIT_VERSION)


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
    if request.method == "POST" and request.url.path in ("/api/scan", "/api/baseline"):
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


def _new_baseline_id() -> str:
    return f"baseline-{datetime.now():%Y%m%d%H%M%S}-{os.urandom(3).hex()}"


class _ApkTooLarge(Exception):
    """Internal sentinel: APK exceeded the application-level size cap.

    Routes catch it and reply with the canonical 413 JSON body
    (_apk_too_large_response) so both tracks share one error contract.
    """


async def _receive_apk(file: UploadFile, job_id: str) -> tuple[str, Path]:
    """Stream an uploaded APK to DATA_DIR/uploads/<job_id>.apk with size enforcement.

    Shared by POST /api/scan and POST /api/baseline — identical receive
    semantics (extension check, chunked streaming, .part → atomic publish,
    _ApkTooLarge on overflow, cleanup on any failure). Returns
    (apk_name, final published path).
    """
    uploads_dir = DATA_DIR / "uploads"
    upload_path = uploads_dir / f"{job_id}.apk"
    part_path = upload_path.with_suffix(".apk.part")
    apk_name = file.filename or "upload.apk"
    try:
        uploads_dir.mkdir(parents=True, exist_ok=True)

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
            raise _ApkTooLarge()

        # Publish only a complete, size-validated APK. os.replace is atomic on
        # the uploads filesystem and prevents workers from observing .part data.
        os.replace(part_path, upload_path)
    except (_ApkTooLarge, HTTPException):
        part_path.unlink(missing_ok=True)
        upload_path.unlink(missing_ok=True)
        raise
    except Exception:
        part_path.unlink(missing_ok=True)
        upload_path.unlink(missing_ok=True)
        raise
    finally:
        await file.close()
    return apk_name, upload_path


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


def _submit_baseline_job(
    job_id: str,
    apk_name: str,
    upload_path: Path,
    output_dir: Path,
) -> dict[str, str]:
    """Hand a validated APK to the baseline worker, cleaning up on submission failure.

    Response keeps the `scan_id` key (generic job id) so the frontend's
    SSE/status/report code paths work unchanged for both tracks.
    """
    try:
        job = manager.submit_baseline(
            job_id=job_id,
            apk_name=apk_name,
            upload_path=upload_path,
            output_dir=output_dir,
        )
    except Exception:
        # A file is not a submitted job until the manager has accepted it.
        upload_path.unlink(missing_ok=True)
        try:
            output_dir.rmdir()
        except OSError:
            pass
        raise
    return {"scan_id": job.scan_id, "mode": "baseline"}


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
    # Which track consumes the merged APK. Default "scan" preserves the
    # existing behavior byte-for-byte; "baseline" routes to the DEC-034 track.
    mode: str = "scan"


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
    scans_dir = DATA_DIR / "scans"

    # Reserve a scan id first so output dir is deterministic and unique.
    scan_id = _new_scan_id()
    output_dir = scans_dir / scan_id

    try:
        scans_dir.mkdir(parents=True, exist_ok=True)
        apk_name, upload_path = await _receive_apk(file, scan_id)
    except _ApkTooLarge:
        return _apk_too_large_response()

    return _submit_job(
        scan_id=scan_id,
        apk_name=apk_name,
        upload_path=upload_path,
        output_dir=output_dir,
        llm=llm,
        enable_ifds=enable_ifds,
        use_cache=use_cache,
    )


@app.post("/api/baseline")
async def create_baseline(file: UploadFile = File(...)) -> Any:
    """Compliance baseline track (DEC-034) — additive to /api/scan, never a replacement.

    No llm/ifds/use_cache knobs: `ampkit baseline` has none (CLI parity).
    """
    baselines_dir = DATA_DIR / "baselines"

    job_id = _new_baseline_id()
    output_dir = baselines_dir / job_id

    try:
        baselines_dir.mkdir(parents=True, exist_ok=True)
        apk_name, upload_path = await _receive_apk(file, job_id)
    except _ApkTooLarge:
        return _apk_too_large_response()

    return _submit_baseline_job(
        job_id=job_id,
        apk_name=apk_name,
        upload_path=upload_path,
        output_dir=output_dir,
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

    if req.mode not in ("scan", "baseline"):
        raise HTTPException(status_code=400, detail="mode must be 'scan' or 'baseline'")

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

    uploads_dir = DATA_DIR / "uploads"
    uploads_dir.mkdir(parents=True, exist_ok=True)
    if req.mode == "baseline":
        job_id = _new_baseline_id()
        out_root = DATA_DIR / "baselines"
    else:
        job_id = _new_scan_id()
        out_root = DATA_DIR / "scans"
    out_root.mkdir(parents=True, exist_ok=True)
    final_path = uploads_dir / f"{job_id}.apk"
    os.replace(merged_path, final_path)

    # Release the session (best effort) before handing off the APK.
    with _uploads_lock:
        _uploads.pop(req.upload_id, None)
    shutil.rmtree(session_dir, ignore_errors=True)

    if req.mode == "baseline":
        return _submit_baseline_job(
            job_id=job_id,
            apk_name=session["filename"],
            upload_path=final_path,
            output_dir=out_root / job_id,
        )
    return _submit_job(
        scan_id=job_id,
        apk_name=session["filename"],
        upload_path=final_path,
        output_dir=out_root / job_id,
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
        if job.status in ("done", "failed"):
            # 终态（含磁盘恢复的 job——事件队列空，直接收流）
            yield _sse({"type": "done", **job.snapshot()})
            return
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


# 服务时注入的返回平台角标——2.1.10 之前的磁盘历史报告模板里没有 nav-home，
# 读取注入让全部历史报告（含换水管前产物）都带返回入口（2026-10-12 报障②）。
_RETURN_HOME_BANNER = (
    '<div style="position:fixed;top:14px;right:16px;z-index:99;background:#fff;">'
    '<a href="/" style="display:inline-block;padding:8px 14px;font-size:13px;'
    'text-decoration:none;border:1px solid #ccc;border-radius:8px;color:#4a5560;"'
    '>返回平台首页</a></div>'
)


@app.get("/api/scan/{scan_id}/report")
def scan_report(scan_id: str) -> Response:
    job = manager.get(scan_id)
    if job is None:
        raise HTTPException(status_code=404, detail="scan not found")
    report = job.output_dir / "report.html"
    if not report.is_file():
        raise HTTPException(status_code=404, detail="report not ready")
    try:
        text = report.read_text(encoding="utf-8", errors="ignore")
    except OSError:
        return FileResponse(report, media_type="text/html")
    if "返回平台首页" not in text:
        text = text.replace("</body>", _RETURN_HOME_BANNER + "</body>", 1)
    return Response(text, media_type="text/html")


# Baseline artifacts are downloadable alongside the shared report route.
# Strict allowlist — never build a path from user input beyond these names.
# 2026-10-12 换水管：新 skill 产物 = findings.json（结构化证据）+
# report-baseline.html（与 /report 路由的 report.html 同内容）。
_BASELINE_ARTIFACTS: dict[str, str] = {
    "findings.json": "application/json",
    "report-baseline.html": "text/html; charset=utf-8",
}


@app.get("/api/scan/{scan_id}/artifact/{name}")
def scan_artifact(scan_id: str, name: str) -> Response:
    job = manager.get(scan_id)
    if job is None:
        raise HTTPException(status_code=404, detail="scan not found")
    media_type = _BASELINE_ARTIFACTS.get(name)
    if media_type is None:
        raise HTTPException(status_code=404, detail="unknown artifact")
    path = job.output_dir / name
    if not path.is_file():
        raise HTTPException(status_code=404, detail="artifact not ready")
    return FileResponse(path, media_type=media_type, filename=name)
