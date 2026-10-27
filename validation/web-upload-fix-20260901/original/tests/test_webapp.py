"""Tests for the AIPK Web UI backend (ampkit_static.webapp.server).

Covers:
  - progress hook forwarding (stderr + hook) in stages/infra.py
  - ScanJob stage skeleton + _classify + monotonic stage advancement
  - token auth middleware (on/off)
  - the SSE / status / report HTTP routes (via FastAPI TestClient)

These tests exercise the web layer only — no scan engine binaries are needed.
"""
from __future__ import annotations

import json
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


def test_index_and_healthz(client):
    assert client.get("/healthz").json() == {"status": "ok"}
    assert client.get("/").status_code == 200


def test_auth_required(monkeypatch, tmp_path):
    monkeypatch.setattr(server, "DATA_DIR", tmp_path)
    monkeypatch.setattr(server, "WEB_TOKEN", "sekret")
    from fastapi.testclient import TestClient
    c = TestClient(server.app)
    assert c.get("/api/scans").status_code == 401
    assert c.get("/api/scans?token=wrong").status_code == 401
    assert c.get("/api/scans?token=sekret").status_code == 200
    assert c.get("/api/scans", headers={"Authorization": "Bearer sekret"}).status_code == 200


def test_scan_lifecycle_endpoints(client, monkeypatch):
    # Avoid spawning a real pipeline scan (which would need jadx/aapt2/etc.):
    # replace the worker body so submit() just records the job as done.
    def fake_run(self, job):
        job.status = "done"
        job.finish("done")
    monkeypatch.setattr(server.ScanManager, "_run", fake_run)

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
