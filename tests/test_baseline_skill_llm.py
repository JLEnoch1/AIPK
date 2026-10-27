"""baseline-compliance-detect skill 扫描器（web 合规轨引擎）的 LLM 形态复核测试。

扫描器位于 reverse-skill checkout（server._baseline_skill_script 解析），
经 importlib 加载——与 webapp worker 同一加载路径。这里只测复核层的
合并与值域守护，不跑 apktool/jadx/真实 LLM。
"""
from __future__ import annotations

import importlib.util
from pathlib import Path

import pytest

from ampkit_static.webapp import server


@pytest.fixture(scope="module")
def scanner():
    script = server._baseline_skill_script()
    if not script.is_file():
        pytest.skip(f"skill scanner not checked out: {script}")
    spec = importlib.util.spec_from_file_location("baseline_skill_scan_test", script)
    mod = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(mod)
    return mod


def _items(scanner):
    return [
        {"no": "3.1.4", "name": "DEX 动态调试检测", "result": "风险", "danger": "不安全",
         "basis": "调试检测 API 零命中", "refs": [{"面": "smali", "证据": "零命中"}],
         "remediation": "补检测"},
        {"no": "3.1.8", "name": "模拟器检测", "result": "安全", "danger": "安全",
         "basis": "模拟器特征串 2 处", "refs": [{"面": "smali", "证据": "goldfish"}],
         "remediation": "维持"},
    ]


def test_parse_llm_adjustments_tolerates_fences(scanner):
    text = '前置闲话\n```json\n{"items":[{"no":"3.1.4","result":"安全"}]}\n```\n后缀'
    adj = scanner._parse_llm_adjustments(text)
    assert adj == [{"no": "3.1.4", "result": "安全"}]


def test_parse_llm_adjustments_rejects_garbage(scanner):
    assert scanner._parse_llm_adjustments("") == []
    assert scanner._parse_llm_adjustments("模型没有输出 JSON") == []
    assert scanner._parse_llm_adjustments('{"items": "not-a-list"}') == []


def test_apply_adjustments_validates_result_domain(scanner):
    items = _items(scanner)
    adjustments = [
        # 值域外 → 弃
        {"no": "3.1.4", "result": "covered"},
        # 放松向（风险→安全）→ 单向棘轮拒绝，留痕
        {"no": "3.1.4", "result": "安全", "basis": "命中在检测分支", "note": "形态确认"},
        # 收紧向（安全→风险）→ 采纳
        {"no": "3.1.8", "result": "风险", "basis": "命中形态是纯上报", "note": "收紧"},
        # 未知编号 → 弃
        {"no": "9.9.9", "result": "风险"},
    ]
    adjusted = scanner._apply_adjustments(items, adjustments)
    assert adjusted == ["3.1.8"]
    it = items[0]
    assert it["result"] == "风险"  # 放松被拒，判定不动
    assert "不采纳" in it["llm_rejected"]
    it8 = items[1]
    assert it8["result"] == "风险"
    assert it8["danger"] == "不安全"
    assert it8["machine_result"] == "安全"  # 机器轨留档（审计）
    assert it8["llm_note"] == "收紧"


def test_apply_adjustments_danger_follows_result(scanner):
    items = _items(scanner)
    scanner._apply_adjustments(items, [{"no": "3.1.8", "result": "风险"}])
    assert items[1]["result"] == "风险"
    assert items[1]["danger"] == "不安全"
    assert items[1]["machine_result"] == "安全"


def test_apply_adjustments_one_way_ratchet(scanner):
    """单向棘轮：LLM 不得把机器轨判定向安全方向放松（假安全=致死方向）。"""
    items = _items(scanner)
    # 机器=风险 → LLM 建议 安全 = 放松 → 拒绝留痕
    adjusted = scanner._apply_adjustments(
        items, [{"no": "3.1.4", "result": "安全", "note": "我认为是遥测"}])
    assert adjusted == []
    assert items[0]["result"] == "风险"  # 判定不动
    assert "不采纳" in items[0]["llm_rejected"]
    # 机器=安全 → LLM 建议 风险 = 收紧 → 采纳
    adjusted = scanner._apply_adjustments(
        items, [{"no": "3.1.8", "result": "风险"}])
    assert adjusted == ["3.1.8"]
    assert items[1]["result"] == "风险"
    # 机器=风险 → 未检测 也是放松（弱化缺口语义）→ 拒绝
    scanner._apply_adjustments(items, [{"no": "3.1.4", "result": "未检测"}])
    assert items[0]["result"] == "风险"


def test_llm_review_unconfigured_returns_disabled(scanner, monkeypatch):
    monkeypatch.setenv("AMPKIT_LLM_ENABLED", "false")
    monkeypatch.setattr(scanner, "_llm_auto_config", lambda: None)
    items = _items(scanner)
    adjusted, meta = scanner.llm_review_items(items, {"smali": [], "java_scan": {}})
    assert adjusted == []
    assert meta == {"enabled": False}
    assert items[0]["result"] == "风险"  # 机器轨原样


def test_llm_review_stubbed_call_applies_and_never_kills(scanner, monkeypatch):
    calls = []

    class FakeCfg:
        model = "fake-model"
        timeout = 5

    def fake_call(prompt, cfg, *, system_prompt="", timeout_seconds=60):
        calls.append((prompt[:64], system_prompt[:16]))
        return {"status": "complete", "response":
                '{"items":[{"no":"3.1.8","result":"风险","basis":"命中形态是纯上报","note":"收紧"}]}'}

    monkeypatch.setattr(
        scanner, "_llm_auto_config",
        lambda: (FakeCfg(), fake_call),
    )
    items = _items(scanner)
    adjusted, meta = scanner.llm_review_items(items, {"smali": [], "java_scan": {}})
    assert adjusted == ["3.1.8"]  # 安全→风险 = 收紧向，采纳
    assert meta["enabled"] is True and meta["model"] == "fake-model"
    assert items[1]["result"] == "风险"
    assert items[1]["machine_result"] == "安全"


def test_llm_review_call_error_never_kills(scanner, monkeypatch):
    class FakeCfg:
        model = "fake-model"
        timeout = 5

    def fake_call(prompt, cfg, *, system_prompt="", timeout_seconds=60):
        return {"status": "error", "error": "HTTP 503: upstream"}

    monkeypatch.setattr(scanner, "_llm_auto_config", lambda: (FakeCfg(), fake_call))
    items = _items(scanner)
    adjusted, meta = scanner.llm_review_items(items, {"smali": [], "java_scan": {}})
    assert adjusted == []
    assert "503" in meta["error"]
    assert items[0]["result"] == "风险"  # 机器轨判定为准


def test_review_prompt_contains_items_and_criteria(scanner):
    items = _items(scanner)
    ctx = {"smali": [], "java_scan": {}, "apktool_out": Path("/nonexistent")}
    prompt = scanner._build_review_prompt(items, ctx)
    assert "3.1.4" in prompt and "机器判定: 风险" in prompt
    assert "只输出需要调整的项" in scanner._REVIEW_SYSTEM_PROMPT
    assert "未检测" in scanner._REVIEW_SYSTEM_PROMPT  # 值域进系统提示
