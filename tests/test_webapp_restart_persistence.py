"""webapp 重启持久化（2026-10-12 报障修复）+ 报告返回平台按钮。

报障：部署重启后历史 job 从平台消失、报告 URL 404（manager 是内存表）。
修复 = manager.get/list 磁盘兜底（_disk_baseline_job/_disk_baseline_ids）。
"""
from __future__ import annotations

import json

import pytest
from fastapi.testclient import TestClient

from ampkit_static.webapp import server


@pytest.fixture
def client(monkeypatch, tmp_path):
    """同 test_webapp.client：DATA_DIR 指向 tmp，避免污染真实 baselines 目录。"""
    monkeypatch.setattr(server, "DATA_DIR", tmp_path)
    monkeypatch.setattr(server, "WEB_TOKEN", "")
    return TestClient(server.app)


def _seed_disk_baseline(job_id: str, counts: dict) -> None:
    """在 DATA_DIR/baselines/<id> 造产物并确保内存表无此 job——
    模拟「重启后内存丢空、磁盘产物在」形态。"""
    out = server.DATA_DIR / "baselines" / job_id
    out.mkdir(parents=True, exist_ok=True)
    (out / "report.html").write_text("<html>recovered</html>", encoding="utf-8")
    (out / "report-baseline.html").write_text("<html>recovered</html>", encoding="utf-8")
    findings = {
        "apk": f"/data/uploads/{job_id}.apk",
        "counts": counts,
        "items": [{"result": r} for r in ["安全"] * counts.get("安全", 0)
                  + ["风险"] * counts.get("风险", 0)],
    }
    (out / "findings.json").write_text(json.dumps(findings), encoding="utf-8")
    with server.manager._lock:
        server.manager._jobs.pop(job_id, None)


def test_disk_baseline_ids_and_job_recovery(client, monkeypatch):
    _seed_disk_baseline("baseline-20261012133934-d30c55",
                        {"安全": 6, "风险": 19})

    # 历史列表：磁盘 job 并入
    rows = {r["scan_id"]: r for r in client.get("/api/scans").json()["scans"]}
    rec = rows.get("baseline-20261012133934-d30c55")
    assert rec is not None, "磁盘产物 job 未并入历史列表"
    assert rec["mode"] == "baseline"
    assert rec["status"] == "done"
    assert rec["apk_name"].endswith(".apk")

    # manager.get 兜底 → 报告/artifact/status 路由全部复活
    assert client.get("/api/scan/baseline-20261012133934-d30c55/report").status_code == 200
    assert client.get(
        "/api/scan/baseline-20261012133934-d30c55/artifact/findings.json"
    ).status_code == 200
    snap = client.get("/api/scan/baseline-20261012133934-d30c55").json()
    assert snap["status"] == "done"
    assert snap["mode"] == "baseline"
    assert snap["baseline_counts"] == {"安全": 6, "风险": 19}
    assert snap["manual_followup_count"] == 0


def test_disk_recovery_sse_shortcircuits_terminal(client, monkeypatch):
    """磁盘恢复 job 的 SSE 流必须立即收流（事件队列空，不挂连接）。"""
    _seed_disk_baseline("baseline-20261012140000-abcdef",
                        {"安全": 1, "风险": 2})
    with client.stream("GET", "/api/scan/baseline-20261012140000-abcdef/events") as resp:
        body = b"".join(resp.iter_bytes())
    assert b'"type": "done"' in body or b'"type":"done"' in body


def test_disk_recovery_rejects_unknown_and_unfinished(client, monkeypatch):
    assert client.get("/api/scan/baseline-99999999999999-zzzzzz/report").status_code == 404
    # 有目录但无 report.html（未完成/失败 job）→ 不恢复
    out = server.DATA_DIR / "baselines" / "baseline-20261012141000-aaaaaa"
    out.mkdir(parents=True, exist_ok=True)
    try:
        assert client.get("/api/scan/baseline-20261012141000-aaaaaa/report").status_code == 404
    finally:
        import shutil
        shutil.rmtree(out, ignore_errors=True)


def test_old_report_served_with_injected_home_link(client):
    """2.1.10 之前的历史报告（模板无 nav-home）服务时注入返回平台角标。"""
    job_id = "baseline-20261012133934-d30c55"
    out = server.DATA_DIR / "baselines" / job_id
    out.mkdir(parents=True, exist_ok=True)
    # 模拟旧模板：无「返回平台首页」字样
    (out / "report.html").write_text(
        "<html><body><h1>old report</h1></body></html>", encoding="utf-8")
    try:
        r = client.get(f"/api/scan/{job_id}/report")
        assert r.status_code == 200
        assert "返回平台首页" in r.text
        assert 'href="/"' in r.text
        # 新模板（已含字样）不重复注入
        (out / "report.html").write_text(
            '<html><body><a class="nav-home" href="/">返回平台首页</a></body></html>',
            encoding="utf-8")
        r2 = client.get(f"/api/scan/{job_id}/report")
        assert r2.text.count("返回平台首页") == 1
    finally:
        import shutil
        shutil.rmtree(out, ignore_errors=True)


def test_report_template_has_platform_home_link():
    """报告模板带「返回平台首页」按钮（href=/ 相对路径——本地/云端通用）。"""
    from ampkit_static.baseline_skill import scan_baseline

    html = scan_baseline.render_report(
        [{"no": "3.1.1", "name": "x", "result": "风险", "verdict": "命中", "danger": "不安全",
          "basis": "b", "refs": [], "remediation": "r"}],
        {"sha256": "ab" * 32, "app_label": "t", "package": "p", "version": "1",
         "toolchain": "x", "llm": {"enabled": False}},
    )
    assert 'class="nav-home" href="/"' in html
    assert "返回平台首页" in html
    assert "window.print()" in html  # 打印按钮仍在
