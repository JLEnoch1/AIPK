"""期3 semantic 面 × 3.5.2/3.5.3（branch）/ 3.2.2（classify）判据测试。

与期2 测试同构的三层：
    1. 面层：E1 miss 诚实 failed；LLM 未配置 → not_applicable（三态）；
       LLM 审查意见的结构化产出
    2. detector 层：branch = LLM 意见 × semgrep 锚点**合取**（DEC-021——
       悬空意见不命中）；classify = safe_apis 存在性（hit_is_safe 方向）
    3. 负面方向恒开：LLM 判完备不判安全；3.2.2 risk_apis 单独不定案
"""
from __future__ import annotations

import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline.context import SampleContext, ScanCacheProbe, Toolchain
from ampkit_static.baseline.detectors import INCOMPLETE_CRITERIA, detect
from ampkit_static.baseline.matrix import evaluate_all
from ampkit_static.baseline.pack import BaselinePack
from ampkit_static.baseline.surfaces import FAILED, SUCCESS, SurfaceResult
from ampkit_static.baseline.surfaces.semantic import SEMANTIC_TARGETS, scan_semantic
from ampkit_static.flutter.flutter_detect import FlutterTarget


@pytest.fixture(scope="module")
def pack() -> BaselinePack:
    return BaselinePack.load()


@pytest.fixture()
def apk(tmp_path: Path) -> Path:
    path = tmp_path / "mini.apk"
    with zipfile.ZipFile(path, "w") as archive:
        archive.writestr("AndroidManifest.xml", b"<manifest/>")
    return path


def make_ctx(apk: Path, tmp_path: Path, probe: ScanCacheProbe | None = None) -> SampleContext:
    flutter = FlutterTarget(
        is_flutter=True, is_aot=True,
        snapshot_flags={"obfuscate": False, "product": True},
    )
    return SampleContext(
        apk=apk, apk_sha256="0" * 64, tools=Toolchain(paths={}, versions={}),
        flutter=flutter,
        scan_cache=probe or ScanCacheProbe.missing(), workdir=tmp_path,
    )


def sr(surface_id: str, state: str = SUCCESS, facts: dict | None = None,
       errors: list[str] | None = None) -> SurfaceResult:
    return SurfaceResult(surface_id=surface_id, state=state, facts=facts or {},
                         scope={}, truncated=False, errors=errors or [])


def item(result, record_id):
    return next(i for i in result.items if i.record_id == record_id)


# ── 1. 面层 ─────────────────────────────────────────────────────────────────

class _Ctx:
    pass


def test_semantic_surface_e1_miss_is_failed():
    ctx = _Ctx()
    ctx.scan_cache = ScanCacheProbe.missing("先跑 `ampkit scan`（E1）")
    result = scan_semantic(ctx)
    assert result.state == FAILED
    assert "E1" in result.errors[0]


def test_semantic_surface_llm_disabled_is_not_applicable(apk, tmp_path, monkeypatch):
    """LLM 未配置 → not_applicable（三态，与 dart_surface 非 Flutter 同款），
    不是 failed——「不适用」与「失败」在矩阵侧语义不同（C5）。"""
    monkeypatch.setattr("ampkit_static.llm_adapter.LLMConfig.from_env",
                        classmethod(lambda cls: _disabled_config()))
    probe = ScanCacheProbe(
        found=True, scan_output=tmp_path,
        semgrep_results=None, jadx_sources=tmp_path, hint="")
    ctx = make_ctx(apk, tmp_path, probe)
    result = scan_semantic(ctx)
    assert result.state == "not_applicable"
    assert "未启用" in result.errors[0]


class _DisabledConfig:
    enabled = False
    api_key = None
    api_base = None
    model = ""
    api = ""


def _disabled_config():
    return _DisabledConfig()


# ── 2. branch detector：合取纪律 ───────────────────────────────────────────

def _semantic_surface(reviews: list[dict]):
    return sr("semantic", facts={"review_items": reviews,
                                 "review_count": len(reviews), "llm": {}})


def _jadx_surface(anchored: bool):
    return sr("jadx_semgrep", facts={"semgrep_facts": ([{
        "check_id": "rules.semgrep.ampkit.android.hostname-verifier.source",
        "path": "com/example/BadVerifier.java", "line": 10,
    }] if anchored else [])})


def test_branch_hit_requires_cross_source_conjunction(pack, apk, tmp_path):
    """3.5.2 命中 = LLM 判不完备 × jadx 锚点，两者缺一不可（DEC-021）。"""
    ctx = make_ctx(apk, tmp_path)
    review = {"record_id": "3.5.2", "target_class": "com/example/BadVerifier.java",
              "finding": "branch_incomplete",
              "branches_summary": "verify() 无条件 return true"}

    # 双源齐 → 风险
    surfaces = {"semantic": _semantic_surface([review]),
                "jadx_semgrep": _jadx_surface(anchored=True)}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row = item(result, "3.5.2")
    assert row.tier == "covered" and row.result == "风险"
    assert row.conclusion_direction == "positive_hit"
    assert "合取" in row.hits[0].evidence_ref

    # 锚点缺失 → 悬空意见不命中（notes 声明）
    surfaces2 = {"semantic": _semantic_surface([review]),
                 "jadx_semgrep": _jadx_surface(anchored=False)}
    outcomes2 = {r.item_id: detect(r, surfaces2, ctx) for r in pack.records}
    result2 = evaluate_all(pack, surfaces2, outcomes2, ctx)
    row2 = item(result2, "3.5.2")
    assert row2.tier == "未检测"
    assert any("跨源合取不成立" in n for n in outcomes2["3.5.2"].notes)


def test_branch_llm_complete_never_yields_safe(pack, apk, tmp_path):
    """LLM 判 branch_complete ≠ 安全证明（INCOMPLETE_CRITERIA 恒挡）。"""
    assert "3.5.2" in INCOMPLETE_CRITERIA and "3.5.3" in INCOMPLETE_CRITERIA
    ctx = make_ctx(apk, tmp_path)
    surfaces = {
        "semantic": _semantic_surface([
            {"record_id": "3.5.2", "finding": "branch_complete",
             "target_class": "x", "branches_summary": "全分支比对"},
            {"record_id": "3.5.3", "finding": "branch_complete",
             "target_class": "y", "branches_summary": "全路径 throw"}]),
        "jadx_semgrep": _jadx_surface(anchored=True),
    }
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    for rid in ("3.5.2", "3.5.3"):
        assert item(result, rid).tier == "未检测"


def test_semantic_surface_failed_defers_items(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    surfaces = {"semantic": sr("semantic", state=FAILED, errors=["E1 miss"])}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    for rid in ("3.5.2", "3.5.3"):
        assert item(result, rid).tier == "未检测"


# ── 3. classify detector（3.2.2）───────────────────────────────────────────

def _smali_surface(matched_literals: dict[str, list[dict]]):
    return sr("smali", facts={"literal_matches": matched_literals, "dead_classes": []})


def test_classify_safe_api_yields_safe(pack, apk, tmp_path):
    """3.2.2 hit_is_safe：SQLCipher 存在 → 命中 → 安全（正面方向）。"""
    ctx = make_ctx(apk, tmp_path)
    smali = _smali_surface({"net.zetetic:android-database-sqlcipher": [
        {"loc": "smali/com/x/Db.smali:5", "domain": "string", "ownership": "unknown"}]})
    surfaces = {"smali": smali}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row = item(result, "3.2.2")
    assert row.tier == "covered"
    assert row.result == "安全"
    assert row.conclusion_direction == "positive_hit"


def test_classify_risk_only_does_not_convict(pack, apk, tmp_path):
    """risk_apis 命中 + safe_apis 0 命中 → 不定案（第三级「敏感写入」
    静态不可验），notes 声明——绝不误判风险。"""
    assert "3.2.2" in INCOMPLETE_CRITERIA
    ctx = make_ctx(apk, tmp_path)
    smali = _smali_surface({"getDatabasesPath": [
        {"loc": "smali/com/x/Db.smali:5", "domain": "ref", "ownership": "unknown"}]})
    surfaces = {"smali": smali}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row = item(result, "3.2.2")
    assert row.tier == "未检测"
    assert any("不单独定案" in n for n in outcomes["3.2.2"].notes)


# ── 4. 期次门控回归：期3 解锁、期4 仍门控 ──────────────────────────────────

def test_phase3_lifted_phase4_still_gated(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    outcomes = {r.item_id: detect(r, {}, ctx) for r in pack.records}
    result = evaluate_all(pack, {}, outcomes, ctx)   # CURRENT_PHASE=3（默认）
    for rid in ("3.5.2", "3.5.3", "3.2.2"):
        assert "期3" not in item(result, rid).reason, (
            f"{rid} 已是期3 实现项：{item(result, rid).reason}")
    assert "期4" in item(result, "3.2.1").reason


def test_semantic_targets_cover_the_two_branch_records():
    """判据映射守护：SEMANTIC_TARGETS 只服务 3.5.2/3.5.3（branch 类）。"""
    assert set(SEMANTIC_TARGETS) == {"3.5.2", "3.5.3"}


# ── 5. OPS-3 收尾守卫（2026-10-09 critique-first 巡检产出）──────────────────

def test_extract_method_targets_definition_not_call_site():
    """定义/调用消歧（OPS-3②）：`verify(` 裸正则会切到 `v.verify(...)`
    调用点——定义形态（缩进+签名前缀）必须胜出。活体：修复前正则模板
    的 {method} 是字面量非插值，finditer 永不命中 → 回退裸匹配 → 调用点
    块被当方法体送 LLM（此前 9 测全绿未拦住 = 守护缺位实证）。"""
    from ampkit_static.baseline.surfaces.semantic import _extract_method
    java = (
        "public class BadVerifier implements HostnameVerifier {\n"
        "    private void helper() {\n"
        "        if (v.verify(\"host\", null)) {  // call site\n"
        "            return;\n"
        "        }\n"
        "    }\n"
        "\n"
        "    @Override\n"
        "    public boolean verify(String hostname, SSLSession session) {\n"
        "        return true;\n"
        "    }\n"
        "}\n")
    out = _extract_method(java, "verify")
    assert "public boolean verify" in out, f"未定位到定义：{out!r}"
    assert "v.verify" not in out, f"切到调用点：{out!r}"

    java3 = (
        "public class TrustAll implements X509TrustManager {\n"
        "    public void checkServerTrusted(X509Certificate[] chain, String a) {\n"
        "        // empty - swallows\n"
        "    }\n"
        "    private void log() { helper.checkServerTrusted(x, y); }\n"
        "}\n")
    out3 = _extract_method(java3, "checkServerTrusted")
    assert "helper.checkServerTrusted" not in out3, f"3.5.3 切到调用点：{out3!r}"


def test_semantic_target_class_is_relative(tmp_path, monkeypatch):
    """AD-10（OPS-3①）：target_class 必须是 jadx 树内相对路径。修复前落
    str(path) 绝对路径——且 _redact_volatile 只替换 apk/输出目录，E1
    缓存树路径不在替换表（盲区实证），须源头相对化。"""
    import ampkit_static.baseline.surfaces.semantic as sem

    sources = tmp_path / "jadx"
    (sources / "com" / "example").mkdir(parents=True)
    (sources / "com" / "example" / "Verifier.java").write_text(
        "public class Verifier implements HostnameVerifier {\n"
        "    public boolean verify(String h, SSLSession s) { return true; }\n"
        "}\n", encoding="utf-8")

    class _Probe:
        found = True
        jadx_sources = str(sources)
        hint = None

    class _Ctx2:
        apk = tmp_path / "x.apk"
        scan_cache = _Probe()

    monkeypatch.setattr(sem, "_ask_llm",
                        lambda q, c, ctx: {"finding": "branch_complete",
                                           "branches_summary": "L2 return true"})
    # CI 密封性（2026-10-13 CI 红教训）：from_env 的 LLM 门控必须打桩——
    # 干净环境（无 key）下 scan_semantic 走 not_applicable 早退，断言随宿主机
    # 环境翻转（本机有 ANTHROPIC_* 环境变量时假绿）。同文件 §6 既有模式。
    monkeypatch.setattr("ampkit_static.llm_adapter.LLMConfig.from_env",
                        classmethod(lambda cls: _EnabledConfig()))
    result = sem.scan_semantic(_Ctx2())
    assert result.state == SUCCESS
    assert result.facts["review_items"], "应至少审到一个文件"
    for entry in result.facts["review_items"]:
        tc = entry["target_class"]
        assert not tc.startswith("/"), f"绝对路径泄漏：{tc}"
        assert str(tmp_path) not in tc, f"缓存树路径泄漏：{tc}"
        assert tc == "com/example/Verifier.java"


def test_scan_semantic_survives_unreadable_entry(tmp_path, monkeypatch):
    """OSError 防护一致性（OPS-3④）：主循环读文件必须与 _find_target_files
    同款防护——rglob 出的条目不可读（如目录同名 .java）不炸面，如实跳过。"""
    import ampkit_static.baseline.surfaces.semantic as sem

    sources = tmp_path / "jadx"
    sources.mkdir()
    (sources / "Weird.java").mkdir()  # 目录伪装 .java → read_text 抛 OSError
    (sources / "Verifier.java").write_text(
        "public class Verifier implements HostnameVerifier {\n"
        "    public boolean verify(String h, SSLSession s) { return true; }\n"
        "}\n", encoding="utf-8")

    class _Probe:
        found = True
        jadx_sources = str(sources)
        hint = None

    class _Ctx2:
        apk = tmp_path / "x.apk"
        scan_cache = _Probe()

    monkeypatch.setattr(sem, "_ask_llm",
                        lambda q, c, ctx: {"finding": "branch_complete",
                                           "branches_summary": "ok"})
    # CI 密封性：同上（from_env 门控打桩，防 not_applicable 早退假红/假绿）
    monkeypatch.setattr("ampkit_static.llm_adapter.LLMConfig.from_env",
                        classmethod(lambda cls: _EnabledConfig()))
    result = sem.scan_semantic(_Ctx2())
    assert result.state == SUCCESS  # 坏条目跳过，好文件照常审
    assert result.facts["review_items"]


# ── 6. call_llm 状态码契约守护（2026-10-09 活体冒烟教训）───────────────────
#
# _ask_llm 曾比对 `status == "ok"`，而 llm_adapter 的成功码是 "complete"
# （四个 caller 一致）——永假比对把活体 LLM 命中静默吞成 llm_unavailable。
# mock 若自造 "ok" 打桩，测试全绿也测不到（本文件此前全在 SurfaceResult
# 层打桩 = 盲区实证）。本节按**生产契约**打桩并锁死字面量。

class _EnabledConfig:
    enabled = True
    api_key = "test-key"
    api_base = "https://example.invalid"
    model = "test-model"
    api = "anthropic"


def _stub_call_llm(status: str, response: str | None):
    def fake(prompt, config, *, system_prompt="", timeout_seconds=None):
        return {"status": status, "response": response,
                "model": config.model, "usage": {}, "error": None}
    return fake


def test_ask_llm_complete_status_passthrough(monkeypatch):
    """① 生产契约：complete + 合法 JSON → finding 透传（命中不被吞）。"""
    from ampkit_static.baseline.surfaces.semantic import _ask_llm
    monkeypatch.setattr(
        "ampkit_static.llm_adapter.LLMConfig.from_env",
        classmethod(lambda cls: _EnabledConfig()))
    monkeypatch.setattr(
        "ampkit_static.llm_adapter.call_llm",
        _stub_call_llm(
            "complete",
            '{"finding": "branch_incomplete", '
            '"branches_summary": "verify() 无条件 return true（L3）"}'))
    verdict = _ask_llm("question", "code", None)
    assert verdict is not None
    assert verdict["finding"] == "branch_incomplete"
    assert "return true" in verdict["branches_summary"]


def test_ask_llm_non_success_and_malformed_rejected(monkeypatch):
    """② 防御分层：error 状态 / 无 JSON / finding 出值域 → None。"""
    from ampkit_static.baseline.surfaces.semantic import _ask_llm
    monkeypatch.setattr(
        "ampkit_static.llm_adapter.LLMConfig.from_env",
        classmethod(lambda cls: _EnabledConfig()))
    for status, response in [
        ("error", None),                       # 网络/网关失败
        ("complete", "I cannot answer in JSON, sorry."),   # 无 JSON
        ("complete", '{"finding": "totally_safe", "branches_summary": ""}'),  # 出值域
        ("complete", None),                    # 空响应
    ]:
        monkeypatch.setattr(
            "ampkit_static.llm_adapter.call_llm",
            _stub_call_llm(status, response))
        assert _ask_llm("q", "c", None) is None, (
            f"status={status!r} response={response!r} 应返回 None")


def test_call_llm_success_status_is_complete():
    """③ 契约单侧锁定：llm_adapter 成功码字面量 = "complete"（≥4 处），
    且不存在 "ok" 形态成功路径。若 llm_adapter 改成功码，semantic 面的
    比对必须同车改——本测试红即提醒（防「改一漏一」的静默回归）。"""
    import inspect

    from ampkit_static import llm_adapter
    source = inspect.getsource(llm_adapter)
    assert source.count('"status": "complete"') >= 4, (
        "llm_adapter 成功码不再是 complete×4——semantic._ask_llm 的比对"
        "需同车更新（及本文件 _stub_call_llm 的打桩值）")
    assert '"status": "ok"' not in source, "llm_adapter 出现 ok 成功码——与既有四 caller 契约冲突"
