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


# ── 漏洞轨对称侧（2026-10-28 结构治理轮）─────────────────────────────────────
# 2.1.1 修复只给合规轨做了磁盘兜底；重启后漏洞轨历史行/报告 URL 同样丢失。
# _disk_scan_ids/_disk_scan_job 镜像 baseline 侧实现，两轨恢复能力对称。


def _seed_disk_scan(job_id: str, verdicts: list[str], apk_name: str = "fixture.apk") -> None:
    """在 DATA_DIR/scans/<id> 造产物并确保内存表无此 job（重启形态）。

    产物字段仿 pipeline 真实输出：run.json 的 state/artifact.name/started_at/
    finished_at（:2962-2991），findings.json = merged_findings 数组（:2925，
    verdict_counts 重算与 pipeline.py:3051 同源同式）。
    """
    out = server.DATA_DIR / "scans" / job_id
    out.mkdir(parents=True, exist_ok=True)
    (out / "report.html").write_text("<html>recovered scan</html>", encoding="utf-8")
    (out / "findings.json").write_text(
        json.dumps([{"finding_id": f"fnd_{i}", "verdict": v}
                    for i, v in enumerate(verdicts)]),
        encoding="utf-8")
    (out / "run.json").write_text(json.dumps({
        "scan_id": job_id,
        "state": "actionable",
        "started_at": "2026-10-28T09:00:00+08:00",
        "finished_at": "2026-10-28T09:05:00+08:00",
        "artifact": {"name": apk_name},
    }), encoding="utf-8")
    with server.manager._lock:
        server.manager._jobs.pop(job_id, None)


def test_disk_scan_ids_and_job_recovery(client):
    _seed_disk_scan("scan-20261028090000-a1b2c3",
                    ["actionable_static", "actionable_static", "needs_review"],
                    apk_name="gpcclient.apk")

    # 历史列表：磁盘 scan job 并入，mode=scan
    rows = {r["scan_id"]: r for r in client.get("/api/scans").json()["scans"]}
    rec = rows.get("scan-20261028090000-a1b2c3")
    assert rec is not None, "磁盘 scan 产物未并入历史列表（漏洞轨兜底缺失）"
    assert rec["mode"] == "scan"
    assert rec["status"] == "done"
    assert rec["apk_name"] == "gpcclient.apk"
    assert rec["created_ts"] == "2026-10-28T09:00:00+08:00"

    # manager.get 兜底 → 报告/artifact/status 路由全部复活
    assert client.get("/api/scan/scan-20261028090000-a1b2c3/report").status_code == 200
    assert client.get(
        "/api/scan/scan-20261028090000-a1b2c3/artifact/findings.json"
    ).status_code == 200
    snap = client.get("/api/scan/scan-20261028090000-a1b2c3").json()
    assert snap["status"] == "done"
    assert snap["mode"] == "scan"
    # verdict_counts 从 findings.json 重算（与 pipeline :3051 同式）
    assert snap["verdict_counts"] == {"actionable_static": 2, "needs_review": 1}
    assert snap["report_url"] == "/api/scan/scan-20261028090000-a1b2c3/report"


def test_disk_scan_recovery_survives_missing_run_json(client):
    """run.json 缺失/损坏 → 仍能恢复（apk_name 空、时间戳 mtime 兜底），不 500。"""
    job_id = "scan-20261028100000-d4e5f6"
    _seed_disk_scan(job_id, ["not_seen"])
    (server.DATA_DIR / "scans" / job_id / "run.json").write_text("{broken", encoding="utf-8")

    snap = client.get(f"/api/scan/{job_id}").json()
    assert snap["status"] == "done"
    assert snap["verdict_counts"] == {"not_seen": 1}
    rows = {r["scan_id"]: r for r in client.get("/api/scans").json()["scans"]}
    assert rows[job_id]["created_ts"]  # mtime 兜底非空


def test_disk_scan_recovery_sse_shortcircuits_terminal(client):
    """磁盘恢复 scan job 的 SSE 流必须立即收流（与 baseline 侧同款约束）。"""
    _seed_disk_scan("scan-20261028110000-abcdef", ["needs_review"])
    with client.stream("GET", "/api/scan/scan-20261028110000-abcdef/events") as resp:
        body = b"".join(resp.iter_bytes())
    assert b'"type": "done"' in body or b'"type":"done"' in body


def test_disk_scan_recovery_rejects_unknown_and_unfinished(client):
    assert client.get("/api/scan/scan-99999999999999-zzzzzz/report").status_code == 404
    # 有目录但无 report.html（未完成/失败 job）→ 不恢复
    out = server.DATA_DIR / "scans" / "scan-20261028120000-aaaaaa"
    out.mkdir(parents=True, exist_ok=True)
    try:
        assert client.get("/api/scan/scan-20261028120000-aaaaaa/report").status_code == 404
    finally:
        import shutil
        shutil.rmtree(out, ignore_errors=True)


def test_history_merges_both_tracks_newest_first(client):
    """两轨磁盘 job 同列表并存，按 created_ts 降序（前端 slice(0,5) 依赖此序）。"""
    _seed_disk_scan("scan-20261027080000-aaaaaa", ["not_seen"])
    _seed_disk_baseline("baseline-20261028080000-bbbbbb", {"安全": 1, "风险": 0})
    rows = client.get("/api/scans").json()["scans"]
    ids = [r["scan_id"] for r in rows]
    assert "baseline-20261028080000-bbbbbb" in ids
    assert "scan-20261027080000-aaaaaa" in ids
    assert ids.index("baseline-20261028080000-bbbbbb") < ids.index("scan-20261027080000-aaaaaa")
