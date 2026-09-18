"""Tests for the AIPK Web UI backend (ampkit_static.webapp.server).

Covers:
  - progress hook forwarding (stderr + hook) in stages/infra.py
  - ScanJob stage skeleton + _classify + monotonic stage advancement
  - token auth middleware (on/off)
  - the SSE / status / report HTTP routes (via FastAPI TestClient)

These tests exercise the web layer only — no scan engine binaries are needed.
"""
from __future__ import annotations

import asyncio
import hashlib
import io
import os
import subprocess
from pathlib import Path

import pytest

from ampkit_static.stages import infra
from ampkit_static.webapp import server
from ampkit_static.webapp.server import ScanJob, build_skeleton, _classify


# ────────────────────────────────────────────────────────────
# progress hook (stages/infra.py)
# ────────────────────────────────────────────────────────────

def test_log_progress_forwards_to_hook(capsys):
    captured: list[str] = []
    infra.set_progress_hook(captured.append)
    try:
        infra._log_progress("stage: manifest — done (coverage=complete)")
    finally:
        infra.set_progress_hook(None)

    assert captured == ["stage: manifest — done (coverage=complete)"]
    # Still printed to stderr (backward compatible).
    err = capsys.readouterr().err
    assert "[ampkit] stage: manifest — done (coverage=complete)" in err


def test_log_progress_without_hook_is_stderr_only(capsys):
    infra.set_progress_hook(None)
    infra._log_progress("hello")
    assert "[ampkit] hello" in capsys.readouterr().err


# ────────────────────────────────────────────────────────────
# skeleton + classify
# ────────────────────────────────────────────────────────────

def test_skeleton_default_path():
    stages = build_skeleton(enable_ifds=False, llm_enabled=False)
    keys = [s["key"] for s in stages]
    assert "cha-export" in keys and "graph-gate" in keys
    assert "appshark" not in keys and "flowdroid" not in keys and "callgraph" not in keys
    assert "callgraph-verify" not in keys  # llm-only
    assert keys[0] == "manifest" and keys[-1] == "report"


def test_skeleton_ifds_path_with_llm():
    stages = build_skeleton(enable_ifds=True, llm_enabled=True)
    keys = [s["key"] for s in stages]
    assert "appshark" in keys and "flowdroid" in keys and "callgraph" in keys
    assert "cha-export" not in keys and "graph-gate" not in keys
    assert "callgraph-verify" in keys and "llm-guard-assessment" in keys
    assert "reachability" in keys


@pytest.mark.parametrize(
    "detail,expected",
    [
        ("done (coverage=complete)", "done"),
        ("skipped (resume)", "done"),
        ("PASSED (edges=42)", "done"),
        ("HTML report written", "done"),
        ("FAILED (status=error)", "failed"),
        ("failed (non-fatal): boom", "warn"),
        ("FAILED (x), continuing with ungraded", "warn"),
        ("inspecting AndroidManifest.xml", "running"),
        ("running taint analysis (3 rules)", "running"),
    ],
)
def test_classify(detail, expected):
    assert _classify(detail) == expected


# ────────────────────────────────────────────────────────────
# ScanJob stage advancement
# ────────────────────────────────────────────────────────────

def _job(llm=False, ifds=False) -> ScanJob:
    return ScanJob(
        scan_id="scan-test",
        apk_name="x.apk",
        upload_path=Path("/tmp/x.apk"),
        output_dir=Path("/tmp/scans/scan-test"),
        llm_enabled=llm,
        enable_ifds=ifds,
        use_cache=True,
    )


def test_monotonic_advancement():
    job = _job()
    job.handle_message("stage: manifest — inspecting AndroidManifest.xml")
    job.handle_message("stage: jadx — decompiling APK")

    snap = job.snapshot()
    by_key = {s["key"]: s for s in snap["stages"]}
    assert by_key["manifest"]["status"] == "done"  # advanced by next stage
    assert by_key["jadx"]["status"] == "running"


def test_terminal_done_and_scan_complete():
    job = _job()
    job.handle_message("stage: manifest — inspecting AndroidManifest.xml")
    job.handle_message("stage: manifest — done (coverage=complete)")
    job.handle_message("scan complete — {}")
    snap = job.snapshot()
    assert all(s["status"] == "done" for s in snap["stages"])


def test_failed_stage_preserved():
    job = _job()
    job.handle_message("stage: cha-export — FAILED (status=error)")
    job.handle_message("stage: reachability — starting (loading CHA edges)")
    snap = job.snapshot()
    by_key = {s["key"]: s for s in snap["stages"]}
    assert by_key["cha-export"]["status"] == "failed"  # not overwritten
    assert by_key["reachability"]["status"] == "running"


def test_snapshot_progress_and_report_url(tmp_path):
    job = ScanJob(
        scan_id="scan-test", apk_name="x.apk",
        upload_path=Path("/tmp/x.apk"), output_dir=tmp_path,
        llm_enabled=False, enable_ifds=False, use_cache=True,
    )
    # write a report.html to check report_url detection
    (tmp_path / "report.html").write_text("<html></html>")
    snap = job.snapshot()
    assert snap["progress"] == 0.0
    assert snap["report_url"] == "/api/scan/scan-test/report"
    assert snap["status"] == "queued"


# ────────────────────────────────────────────────────────────
# HTTP routes + auth (TestClient)
# ────────────────────────────────────────────────────────────

@pytest.fixture
def client(monkeypatch, tmp_path):
    monkeypatch.setattr(server, "DATA_DIR", tmp_path)
    monkeypatch.setattr(server, "WEB_TOKEN", "")
    from fastapi.testclient import TestClient
    return TestClient(server.app)


def _finish_without_pipeline(monkeypatch):
    """Record submitted uploads without invoking jadx/aapt2/etc."""
    def fake_run(self, job):
        job.status = "done"
        job.finish("done")

    monkeypatch.setattr(server.ScanManager, "_run", fake_run)


def test_index_and_healthz(client):
    assert client.get("/healthz").json() == {"status": "ok"}
    assert client.get("/").status_code == 200


def test_public_config_exposes_upload_limit(client, monkeypatch):
    monkeypatch.setattr(server, "AMPKIT_MAX_APK_MIB", 1)

    r = client.get("/api/config")

    assert r.status_code == 200
    assert r.json() == {
        "profile": server.PROFILE,
        "max_apk_mib": 1,
        "max_apk_bytes": 1024 * 1024,
        "chunk_size_bytes": server._UPLOAD_CHUNK_BYTES,
    }


def test_auth_required(monkeypatch, tmp_path):
    monkeypatch.setattr(server, "DATA_DIR", tmp_path)
    monkeypatch.setattr(server, "WEB_TOKEN", "sekret")
    from fastapi.testclient import TestClient
    c = TestClient(server.app)
    assert c.get("/api/scans").status_code == 401
    assert c.get("/api/config").status_code == 401
    assert c.get("/api/scans?token=wrong").status_code == 401
    assert c.get("/api/scans?token=sekret").status_code == 200
    assert c.get("/api/config?token=sekret").status_code == 200
    assert c.get("/api/scans", headers={"Authorization": "Bearer sekret"}).status_code == 200

    # Authentication remains the first decision, even for an obviously
    # oversized request.
    r = c.post(
        "/api/scan",
        headers={"content-length": str(server._max_apk_bytes() + 2 * 1024 * 1024)},
    )
    assert r.status_code == 401


def test_scan_lifecycle_endpoints(client, monkeypatch):
    # Avoid spawning a real pipeline scan (which would need jadx/aapt2/etc.):
    # replace the worker body so submit() just records the job as done.
    _finish_without_pipeline(monkeypatch)

    # unknown scan -> 404
    assert client.get("/api/scan/nope").status_code == 404
    assert client.get("/api/scan/nope/events").status_code == 404
    assert client.get("/api/scan/nope/report").status_code == 404

    r = client.post(
        "/api/scan",
        files={"file": ("fixture.apk", b"PK\x03\x04 fake apk bytes", "application/vnd.android.package-archive")},
        data={"llm": "false", "enable_ifds": "false", "use_cache": "true"},
    )
    assert r.status_code == 200
    scan_id = r.json()["scan_id"]

    snap = client.get(f"/api/scan/{scan_id}").json()
    assert snap["scan_id"] == scan_id
    assert snap["stages"][0]["key"] == "manifest"

    # scan list includes it
    ids = [s["scan_id"] for s in client.get("/api/scans").json()["scans"]]
    assert scan_id in ids


def test_apk_extension_enforced(client):
    r = client.post(
        "/api/scan",
        files={"file": ("not_apk.txt", b"hello", "text/plain")},
        data={},
    )
    assert r.status_code == 400


def test_create_scan_closes_upload_file(monkeypatch, tmp_path):
    monkeypatch.setattr(server, "DATA_DIR", tmp_path)
    _finish_without_pipeline(monkeypatch)
    backing_file = io.BytesIO(b"apk bytes")
    upload = server.UploadFile(backing_file, filename="closed.apk")

    result = asyncio.run(
        server.create_scan(
            file=upload,
            llm=False,
            enable_ifds=False,
            use_cache=True,
        )
    )

    assert result["scan_id"].startswith("scan-")
    assert backing_file.closed


def test_upload_accepts_below_and_at_exact_file_limit(client, monkeypatch):
    monkeypatch.setattr(server, "AMPKIT_MAX_APK_MIB", 1)
    _finish_without_pipeline(monkeypatch)

    for name, payload in (
        ("small.apk", b"small apk"),
        ("boundary.apk", b"x" * (1024 * 1024)),
    ):
        r = client.post(
            "/api/scan",
            files={"file": (name, payload, "application/vnd.android.package-archive")},
            data={},
        )
        assert r.status_code == 200
        assert r.json()["scan_id"].startswith("scan-")

    uploads = server.DATA_DIR / "uploads"
    stored = sorted(uploads.glob("*.apk"))
    assert sorted(path.stat().st_size for path in stored) == [9, 1024 * 1024]
    assert list(uploads.glob("*.part")) == []


def test_upload_over_limit_by_one_byte_returns_json_413_and_cleans_up(client, monkeypatch):
    monkeypatch.setattr(server, "AMPKIT_MAX_APK_MIB", 1)
    _finish_without_pipeline(monkeypatch)

    r = client.post(
        "/api/scan",
        files={
            "file": (
                "too-large.apk",
                b"x" * (1024 * 1024 + 1),
                "application/vnd.android.package-archive",
            )
        },
        data={},
    )

    assert r.status_code == 413
    assert r.json() == {
        "code": "apk_too_large",
        "detail": "APK exceeds 1 MiB",
        "max_bytes": 1024 * 1024,
    }
    uploads = server.DATA_DIR / "uploads"
    assert list(uploads.glob("*.apk")) == []
    assert list(uploads.glob("*.part")) == []


def test_clearly_oversized_content_length_is_rejected_before_parsing(client, monkeypatch):
    monkeypatch.setattr(server, "AMPKIT_MAX_APK_MIB", 1)

    r = client.post(
        "/api/scan",
        content=b"",
        headers={
            "content-type": "application/octet-stream",
            "content-length": str(2 * 1024 * 1024 + 1),
        },
    )

    assert r.status_code == 413
    assert r.json()["code"] == "apk_too_large"
    # The endpoint never ran, so it did not even create upload directories.
    assert not (server.DATA_DIR / "uploads").exists()


def test_submit_failure_removes_published_upload(client, monkeypatch):
    def fail_submit(*args, **kwargs):
        raise RuntimeError("thread creation failed")

    monkeypatch.setattr(server.manager, "submit", fail_submit)

    with pytest.raises(RuntimeError, match="thread creation failed"):
        client.post(
            "/api/scan",
            files={
                "file": (
                    "orphan.apk",
                    b"valid upload bytes",
                    "application/vnd.android.package-archive",
                )
            },
            data={},
        )

    uploads = server.DATA_DIR / "uploads"
    assert list(uploads.glob("*.apk")) == []
    assert list(uploads.glob("*.part")) == []


def test_frontend_upload_contract_handles_limits_and_transport_errors():
    html = (server.STATIC_DIR / "index.html").read_text(encoding="utf-8")
    upload_start = html.index("function uploadScan(")
    upload_end = html.index("// ── SSE", upload_start)
    upload_branch = html[upload_start:upload_end]

    assert 'fetch(tokenUrl("/api/config")' in html
    assert "data.max_apk_bytes" in html
    assert 'id="submit-msg"' in html
    assert "if (!response.ok)" in html
    for status in (401, 413, 429, 502, 504):
        assert f"error.status === {status}" in html
    assert "openEvents(data.scan_id)" in upload_branch
    assert 'go.textContent = "开始安全扫描 →"' in upload_branch
    # Upload-phase state surfacing: XHR exposes request-body progress while the
    # periodic ticker and timeout distinguish a slow transfer from a hung one.
    assert "UPLOAD_TIMEOUT_MS" in html
    assert "new XMLHttpRequest()" in upload_branch
    assert 'xhr.upload.addEventListener("progress"' in upload_branch
    assert "event.lengthComputable" in upload_branch
    assert "event.loaded" in upload_branch
    assert "event.total" in upload_branch
    assert "state.ticker = setInterval" in upload_branch
    assert "xhr.timeout = UPLOAD_TIMEOUT_MS" in upload_branch
    assert "xhr.ontimeout" in upload_branch
    assert "xhr.onerror" in upload_branch
    assert "xhr.onabort" in upload_branch
    assert "activeUpload.abort()" in upload_branch
    assert 'endUploadProgress(state, "success"' in upload_branch
    assert 'endUploadProgress(state, "failed"' in upload_branch


def test_frontend_upload_progress_is_visible_and_specific():
    html = (server.STATIC_DIR / "index.html").read_text(encoding="utf-8")

    for element_id in (
        "upload-limit",
        "upload-progress",
        "upload-phase",
        "upload-percent",
        "upload-track",
        "upload-fill",
        "upload-bytes",
        "upload-speed",
        "upload-eta",
        "upload-elapsed",
        "upload-cancel",
    ):
        assert f'id="{element_id}"' in html

    assert 'role="progressbar"' in html
    assert 'aria-valuenow="0"' in html
    assert 'setAttribute("aria-valuenow", String(pct))' in html
    assert 'formatBytes(state.loaded) + " / " + formatBytes(state.total)' in html
    assert '"速度 " + formatBytes(speed) + "/s"' in html
    assert '"剩余 " + formatDuration(eta)' in html
    assert '"已用 " + formatDuration(elapsedSeconds)' in html
    assert "上传已发送，服务端正在校验并创建任务" in html
    assert "上传失败 · HTTP " in html
    assert "上传被平台网关拒绝（HTTP 413）" in html
    assert "APK 超出应用上限" in html


def test_frontend_blocks_file_origin_with_actionable_service_url():
    html = (server.STATIC_DIR / "index.html").read_text(encoding="utf-8")
    guard_start = html.index("function blockFileOrigin()")
    guard_end = html.index("function responseJson", guard_start)
    guard = html[guard_start:guard_end]

    assert 'window.location.protocol !== "file:"' in guard
    assert 'qs("#go").disabled = true' in guard
    assert "当前页面通过本地文件打开" in guard
    assert "lingji 平台生成的 HTTP 域名" in guard
    assert "http://127.0.0.1:8000/" in guard
    assert "if (blockFileOrigin()) return;" in html
    assert "if (!blockFileOrigin()) {" in html


def test_frontend_console_design_live_progress_and_report_redirect():
    html = (server.STATIC_DIR / "index.html").read_text(encoding="utf-8")

    # Responsive console shell and MobSF-inspired blue/cyan progress treatment.
    for marker in (
        'class="topbar"',
        'class="hero-copy"',
        'class="upload-glow"',
        'class="stage-list"',
        'class="terminal"',
        'class="terminal-bar"',
        'id="current-stage"',
        'id="stage-count"',
        'id="scan-progress-track"',
        "linear-gradient(90deg,#5874ff 0%,#548fff 48%,#37d8ca 100%)",
        "@keyframes sheen",
    ):
        assert marker in html

    # Every stage event advances the aggregate bar, not just the final snapshot.
    stage_branch = html[html.index('else if (inner.type === "stage")'):html.index("function findStage")]
    assert "renderOverallProgress();" in stage_branch
    assert 'stages[i].status = "done"' in stage_branch
    assert 'setAttribute("aria-valuenow", String(pct))' in html
    assert 'qs("#stage-count").textContent' in html
    assert 'qs("#current-stage").textContent' in html

    # A completed scan automatically navigates in the same tab to its HTML report.
    assert "function scheduleReportRedirect(snap)" in html
    assert "REPORT_REDIRECT_DELAY_MS = 900" in html
    assert "window.location.assign(tokenUrl(snap.report_url))" in html
    done_branch = html[html.index('if (snap.status === "done" || snap.status === "failed")'):html.index("function renderOverallProgress")]
    assert "scheduleReportRedirect(snap)" in done_branch
    assert 'id="report-redirect"' in html


def test_bash_terminal_launcher_and_deployment_packaging(tmp_path):
    root = server.ROOT
    launcher = root / "run.sh"
    assert launcher.is_file()
    assert os.access(launcher, os.X_OK)

    syntax = subprocess.run(["bash", "-n", str(launcher)], capture_output=True, text=True)
    assert syntax.returncode == 0, syntax.stderr

    help_result = subprocess.run([str(launcher), "--help"], capture_output=True, text=True)
    assert help_result.returncode == 0
    assert "AIPK Static Web · Bash terminal" in help_result.stdout
    for option in ("--daemon", "--status", "--stop", "--logs", "--check"):
        assert option in help_result.stdout

    env = dict(os.environ)
    env["AMPKIT_DATA_DIR"] = str(tmp_path)
    check = subprocess.run([str(launcher), "--check"], env=env, capture_output=True, text=True)
    assert check.returncode == 0, check.stderr
    assert "[READY] Runtime check passed" in check.stdout

    pack = (root / "pack.sh").read_text(encoding="utf-8")
    deploy = (root / "deploy.sh").read_text(encoding="utf-8")
    assert "deploy.sh run.sh" in pack
    assert 'exec bash "$WORKDIR/run.sh" --serve' in deploy


# ────────────────────────────────────────────────────────────
# chunked upload (bypasses a single-request body/timeout limit)
# ────────────────────────────────────────────────────────────

@pytest.fixture
def chunk_client(client, monkeypatch):
    """A TestClient with a tiny chunk size and clean upload session state."""
    monkeypatch.setattr(server, "_UPLOAD_CHUNK_BYTES", 4)
    server._uploads.clear()
    yield client
    server._uploads.clear()


def _init_upload(client, filename="big.apk", size=10, sha256=None):
    r = client.post(
        "/api/upload/init",
        json={
            "filename": filename,
            "total_size": size,
            "total_chunks": (size + server._UPLOAD_CHUNK_BYTES - 1) // server._UPLOAD_CHUNK_BYTES,
            "sha256": sha256,
        },
    )
    assert r.status_code == 200, r.text
    return r.json()["upload_id"]


def test_upload_init_rejects_non_apk(chunk_client):
    r = chunk_client.post(
        "/api/upload/init",
        json={"filename": "x.txt", "total_size": 4, "total_chunks": 1},
    )
    assert r.status_code == 400


def test_upload_init_rejects_over_limit(chunk_client, monkeypatch):
    monkeypatch.setattr(server, "AMPKIT_MAX_APK_MIB", 1)
    r = chunk_client.post(
        "/api/upload/init",
        json={"filename": "x.apk", "total_size": 1024 * 1024 + 1, "total_chunks": 1},
    )
    assert r.status_code == 413


def test_upload_init_rejects_wrong_chunk_count(chunk_client):
    r = chunk_client.post(
        "/api/upload/init",
        json={"filename": "x.apk", "total_size": 10, "total_chunks": 1},
    )
    assert r.status_code == 400


def test_upload_chunk_stores_and_counts(chunk_client):
    upload_id = _init_upload(chunk_client, size=10)
    r = chunk_client.post(
        f"/api/upload/chunk?upload_id={upload_id}&chunk_index=0", content=b"abcd"
    )
    assert r.status_code == 200
    body = r.json()
    assert body["received_count"] == 1
    assert body["received"] == [0]

    chunk_path = server.DATA_DIR / "uploads" / upload_id / "chunks" / "000000"
    assert chunk_path.read_bytes() == b"abcd"


def test_upload_chunk_rejects_bad_index(chunk_client):
    upload_id = _init_upload(chunk_client, size=10)
    assert chunk_client.post(
        f"/api/upload/chunk?upload_id={upload_id}&chunk_index=3", content=b"abcd"
    ).status_code == 400


def test_upload_chunk_rejects_wrong_size(chunk_client):
    upload_id = _init_upload(chunk_client, size=10)
    assert chunk_client.post(
        f"/api/upload/chunk?upload_id={upload_id}&chunk_index=0", content=b"abc"
    ).status_code == 400


def test_upload_complete_requires_all_chunks(chunk_client):
    upload_id = _init_upload(chunk_client, size=10)  # 3 chunks
    r = chunk_client.post("/api/upload/complete", json={"upload_id": upload_id})
    assert r.status_code == 400
    assert r.json()["detail"]["code"] == "chunks_missing"
    assert r.json()["detail"]["missing"] == [0, 1, 2]


def test_upload_complete_merges_and_submits(chunk_client, monkeypatch):
    _finish_without_pipeline(monkeypatch)
    payload = b"abcdefghij"  # 10 bytes -> chunks 4/4/2
    digest = hashlib.sha256(payload).hexdigest()
    upload_id = _init_upload(chunk_client, size=10, sha256=digest)
    for i, start in enumerate(range(0, 10, 4)):
        r = chunk_client.post(
            f"/api/upload/chunk?upload_id={upload_id}&chunk_index={i}",
            content=payload[start:start + 4],
        )
        assert r.status_code == 200, r.text

    r = chunk_client.post(
        "/api/upload/complete",
        json={"upload_id": upload_id, "llm": False, "enable_ifds": False, "use_cache": True},
    )
    assert r.status_code == 200, r.text
    scan_id = r.json()["scan_id"]

    final = server.DATA_DIR / "uploads" / f"{scan_id}.apk"
    assert final.read_bytes() == payload
    # Session cleaned up after a successful complete.
    assert not (server.DATA_DIR / "uploads" / upload_id).exists()


def test_upload_complete_rejects_sha256_mismatch(chunk_client):
    payload = b"abcdefghij"
    upload_id = _init_upload(chunk_client, size=10, sha256="deadbeef")
    for i, start in enumerate(range(0, 10, 4)):
        chunk_client.post(
            f"/api/upload/chunk?upload_id={upload_id}&chunk_index={i}",
            content=payload[start:start + 4],
        )
    r = chunk_client.post("/api/upload/complete", json={"upload_id": upload_id})
    assert r.status_code == 400
    assert "sha256" in r.json()["detail"]


def test_config_exposes_chunk_size(chunk_client):
    r = chunk_client.get("/api/config")
    assert r.status_code == 200
    assert r.json()["chunk_size_bytes"] == 4


def test_frontend_chunked_upload_contract():
    html = (server.STATIC_DIR / "index.html").read_text(encoding="utf-8")
    assert 'data.chunk_size_bytes' in html
    assert '"/api/upload/init"' in html
    assert '"/api/upload/chunk' in html
    assert '"/api/upload/complete"' in html
    assert "function uploadChunked(" in html
    assert "function sha256Hex(" in html
    assert "crypto.subtle" in html
    assert "CHUNK_RETRY_LIMIT" in html
    assert "selectedFile.size > chunkSizeBytes" in html
    assert "uploadChunked(selectedFile" in html
    assert "uploadScan(fd, selectedFile" in html
    assert "自动分片上传" in html
