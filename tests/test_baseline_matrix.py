"""UT-07~13: matrix.py 裁决引擎 + detectors.py 观察层。

测试计划 §3.2 的核心语义单测：非对称规则（UT-08a~d）、三态（UT-09a）、
记录级 polarity（UT-10a/b）、absence-witness（UT-11a/b）、floor/proxy/
not_applicable 输出规则（UT-12a/b）、A1 caliber 分流。

全部用合成 SurfaceResult / SampleContext 喂真 pack —— matrix 测试不依赖
任何真实 APK 或外部工具（design §11.3 守则5：每层可独立测试）。
"""
from __future__ import annotations

import zipfile
from pathlib import Path

import pytest

from ampkit_static.baseline.context import SampleContext, ScanCacheProbe, Toolchain
from ampkit_static.baseline.detectors import Hit, detect, required_content_classes
from ampkit_static.baseline.matrix import (
    RESULT_NA,
    RESULT_RISK,
    RESULT_SAFE,
    RESULT_UNDETERMINED,
    RESULT_UNTESTED,
    TIER_COVERED,
    TIER_FLOOR,
    TIER_NA,
    TIER_PROXY,
    TIER_UNTESTED,
    evaluate_all,
)
from ampkit_static.baseline.pack import BaselinePack
from ampkit_static.baseline.surfaces import FAILED, NOT_APPLICABLE, SUCCESS, SurfaceResult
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


def make_ctx(apk: Path, tmp_path: Path, *, is_flutter: bool = True,
             obfuscate: bool = False) -> SampleContext:
    flutter = FlutterTarget(
        is_flutter=is_flutter,
        is_aot=is_flutter,
        snapshot_flags={"obfuscate": obfuscate, "product": True} if is_flutter else {},
    )
    return SampleContext(
        apk=apk, apk_sha256="0" * 64, tools=Toolchain(paths={}, versions={}),
        flutter=flutter, scan_cache=ScanCacheProbe.missing(), workdir=tmp_path,
    )


def sr(surface_id: str, state: str = SUCCESS, facts: dict | None = None,
       scope: dict | None = None, truncated: bool = False,
       errors: list[str] | None = None) -> SurfaceResult:
    return SurfaceResult(surface_id=surface_id, state=state, facts=facts or {},
                         scope=scope or {}, truncated=truncated, errors=errors or [])


def run(pack, surfaces, ctx, current_phase=1):
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    return evaluate_all(pack, surfaces, outcomes, ctx, current_phase=current_phase)


def item(result, record_id):
    return next(i for i in result.items if i.record_id == record_id)


# ── UT-07a: 空输入下的诚实全表 ───────────────────────────────────────────────

def test_empty_surfaces_yields_honest_37_rows(pack, apk, tmp_path):
    """零面运行：covered 记录全部未检测（不冒充），floor/proxy/NA 各归其位。"""
    ctx = make_ctx(apk, tmp_path)
    result = run(pack, {}, ctx)
    assert len(result.items) == 37
    assert sum(result.counts.values()) == 37
    for row in result.items:
        if row.tier == TIER_COVERED:
            pytest.fail(f"{row.record_id} 在零证据下不应 covered")
    # floor 6 + proxy 1 + not_applicable 1（Flutter 样本上的 3.7.5）
    assert result.counts[TIER_FLOOR] == 6
    assert result.counts[TIER_PROXY] == 1
    assert result.counts[TIER_NA] == 1
    assert result.counts[TIER_UNTESTED] == 29
    assert result.manual_followup_count == 7          # §8.4「仍需人工 7」
    # 期次门控理由明确（AD-5）
    assert "期2" in item(result, "3.4.1").reason


def test_phase_gate_defers_later_phases(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    result = run(pack, {}, ctx, current_phase=1)
    for rid in ("3.4.1", "3.4.2", "3.5.7"):          # 期2 taint
        assert item(result, rid).tier == TIER_UNTESTED
    for rid in ("3.5.2", "3.5.3", "3.2.2"):          # 期3 semantic
        assert item(result, rid).tier == TIER_UNTESTED
    assert item(result, "3.2.1").tier == TIER_UNTESTED  # 期4 structural


def test_matrix_json_is_replayable(pack, apk, tmp_path):
    """验收门 4：内容零时间戳/零绝对路径；两次求值 to_dict 相同。"""
    ctx = make_ctx(apk, tmp_path)
    a = run(pack, {}, ctx).to_dict()
    b = run(pack, {}, ctx).to_dict()
    assert a == b
    blob = repr(a)
    assert "generated_at" not in blob and str(tmp_path) not in blob


# ── UT-08a / 完成标准 11：非对称规则·正面命中 ────────────────────────────────

def test_positive_hit_survives_other_surface_failure(pack, apk, tmp_path):
    """crypto 密钥命中 + 其余面全缺 → 3.3.1 判风险，不是未检测（D16 防回退）。"""
    ctx = make_ctx(apk, tmp_path)
    surfaces = {
        "apk_zip": sr("apk_zip", facts={
            "certificates": [{"path": "assets/secret.pem", "kind": "private_key",
                              "ext": ".pem", "pem_marker": "pkcs8_private_key"}],
            "credentials": [],
        }),
    }
    result = run(pack, surfaces, ctx)
    row = item(result, "3.3.1")
    assert row.tier == TIER_COVERED
    assert row.result == RESULT_RISK
    assert row.conclusion_direction == "positive_hit"
    assert row.surfaces_used["apk_zip"] == SUCCESS
    assert "未覆盖面" in row.uncovered_note          # 缺口如实声明，不阻塞结论


# ── A1/E9 caliber 分流 ───────────────────────────────────────────────────────

def test_appsecret_credentials_go_to_chapter2_not_331_row(pack, apk, tmp_path):
    """V1 形态：appSecret 明文凭据 → 漏洞清单第②章 feed，绝不定案 3.3.1 风险。

    gpcclient 真值：3.3.1 expected=安全（caliber=加密密钥）而 V1 有 10+ 组
    appSecret —— 混淆两者会直接翻转账本（IT-16 语义守护的口径）。
    """
    ctx = make_ctx(apk, tmp_path)
    surfaces = {
        "apk_zip": sr("apk_zip", facts={
            "certificates": [],
            "credentials": [{"path": "assets/appBuildConfig_android.json",
                             "field_path": "appSecret", "matched_by": "json_field_key",
                             "format": "alnum", "length": 32, "sha256_12": "abc123def456"}],
        }),
    }
    result = run(pack, surfaces, ctx)
    row = item(result, "3.3.1")
    assert row.result != RESULT_RISK                  # 正面命中不成立
    assert row.hits == []
    feed = result.vulnerability_feed
    assert any(h.kind == "credential_appsecret"
               and h.location == "assets/appBuildConfig_android.json" for h in feed)


# ── UT-08b：负面结论被 failed/缺失面拦截 ─────────────────────────────────────

def test_negative_conclusion_blocked_by_missing_surfaces(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    # 3.1.3 声明 dex+apk_zip+smali；只跑 dex（未加壳）→ 负面被拦
    surfaces = {"dex": sr("dex", facts={"packed": False, "verdict": {}, "confidence": "high"})}
    result = run(pack, surfaces, ctx)
    row = item(result, "3.1.3")
    assert row.tier == TIER_UNTESTED
    assert "smali" in row.reason


def test_truncated_surface_without_class_info_blocks_negative(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    surfaces = {
        "dex": sr("dex", facts={"packed": False, "verdict": {}, "confidence": "high"}),
        "apk_zip": sr("apk_zip", truncated=True),     # 无 truncated_classes → 保守阻塞
        "smali": sr("smali", facts={"decompile_ok": True}),
    }
    result = run(pack, surfaces, ctx)
    assert item(result, "3.1.3").tier == TIER_UNTESTED


# ── UT-08c：hit_is_safe 镜像（防护缺失=风险需前置全满足；R10②④）─────────────

def test_protection_missing_risk_requires_full_witnesses(pack, apk, tmp_path):
    """3.1.3 未加壳 + 全面成功 + W6 → 风险（防护缺失），带清单版本+搜索范围。"""
    ctx = make_ctx(apk, tmp_path)
    surfaces = {
        "dex": sr("dex", facts={"packed": False, "verdict": {"reason": "magic ok"},
                                "confidence": "high"}),
        "apk_zip": sr("apk_zip", facts={"certificates": [], "credentials": []},
                      scope={"entry_count": 10, "truncated_classes": []}),
        "smali": sr("smali", facts={"decompile_ok": True}),
    }
    result = run(pack, surfaces, ctx)
    row = item(result, "3.1.3")
    assert row.tier == TIER_COVERED
    assert row.result == RESULT_RISK                  # hit_is_safe 极性反转（§3.4）
    assert row.conclusion_direction == "negative_conclusion"
    assert row.absence_witness is not None            # 验收门 2
    assert row.search_list_version["pack_revision"] == pack.revision   # R10②
    assert "W6_scope_enumerated" in row.witnesses


def test_protection_present_hit_is_safe_positive(pack, apk, tmp_path):
    """3.1.3 加壳命中 → 安全（hit_is_safe 正面命中，任一面即定案）。"""
    ctx = make_ctx(apk, tmp_path)
    surfaces = {
        "dex": sr("dex", facts={"packed": True, "confidence": "high",
                                "verdict": {"reason": "encrypted blob", "evidence": "assets/x.dex"}}),
    }
    result = run(pack, surfaces, ctx)
    row = item(result, "3.1.3")
    assert row.tier == TIER_COVERED
    assert row.result == RESULT_SAFE
    assert row.conclusion_direction == "positive_hit"
    assert any(h.kind == "packer_detected" for h in row.hits)


# ── UT-09a：三态语义（not_applicable 不计入完备性分母，C5）───────────────────

def test_not_applicable_surfaces_do_not_block_negative(pack, apk, tmp_path):
    """非 Flutter 样本：dart/pub = not_applicable → W2/W4 vacuous True，
    3.1.2（hit_is_safe）照常出防护缺失=风险。若把 NA 当 failed，本行会掉
    未检测 —— 完成标准 12 防的就是这个。"""
    ctx = make_ctx(apk, tmp_path, is_flutter=False)
    surfaces = {
        "smali": sr("smali", facts={"decompile_ok": True}),
        "dart_surface": SurfaceResult.not_applicable("dart_surface", "非 Flutter APK"),
        "pub_deps": SurfaceResult.not_applicable("pub_deps", "非 Flutter APK"),
        "dex": sr("dex", facts={"packed": False, "verdict": {}, "confidence": "high"}),
    }
    result = run(pack, surfaces, ctx)
    row = item(result, "3.1.2")
    assert row.surfaces_used["dart_surface"] == NOT_APPLICABLE
    assert row.witnesses["W2_dart_unobfuscated"] is True   # vacuous（AD-4）
    assert row.witnesses["W4_deps_reachable"] is True
    assert row.tier == TIER_COVERED
    assert row.result == RESULT_RISK                        # 防护缺失


# ── UT-10a/b：记录级 polarity 独立判定（A14/完成标准 13）─────────────────────

def test_polarity_is_record_level_not_section_level(pack, apk, tmp_path):
    """同一组面事实下，3.1.2（S）与 3.2.3（R）判定方向相反且各自正确。"""
    ctx = make_ctx(apk, tmp_path, is_flutter=False)
    surfaces = {
        "smali": sr("smali", facts={"decompile_ok": True}),
        "dart_surface": SurfaceResult.not_applicable("dart_surface", "非 Flutter"),
        "pub_deps": SurfaceResult.not_applicable("pub_deps", "非 Flutter"),
        "jadx_semgrep": sr("jadx_semgrep", facts={"semgrep_facts": []}),
        "dex": sr("dex", facts={"packed": False, "verdict": {}, "confidence": "high"}),
    }
    result = run(pack, surfaces, ctx)
    safe_pol = item(result, "3.1.2")     # hit_is_safe：0 命中 → 风险（防护缺失）
    risk_pol = item(result, "3.2.3")     # hit_is_risk：0 命中 → 安全
    assert safe_pol.result == RESULT_RISK
    assert risk_pol.result == RESULT_SAFE
    assert risk_pol.absence_witness is not None             # UT-11a：安全必带 witness


def test_nine_hit_is_safe_records_driven_by_pack(pack):
    """UT-10b：9 条清单从 pack 读取（loader 已双向校验，此处锁死集合）。"""
    safe_ids = {r.item_id for r in pack.records if r.is_hit_is_safe}
    assert safe_ids == {"3.1.1", "3.1.2", "3.1.3", "3.1.4", "3.1.5",
                        "3.1.6", "3.1.8", "3.1.9", "3.2.2"}


# ── UT-12a：floor 输出规则 ───────────────────────────────────────────────────

def test_floor_rows_never_emit_verdicts(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    result = run(pack, {}, ctx)
    floor_ids = {"3.6.1", "3.6.2", "3.6.3", "3.6.4", "3.4.4", "3.4.5"}
    for rid in floor_ids:
        row = item(result, rid)
        assert row.tier == TIER_FLOOR
        assert row.result == RESULT_UNTESTED
        assert row.reason and "静态不可定案" in row.reason   # §6.4 具体原因
        assert row.result not in (RESULT_SAFE, RESULT_RISK)


# ── UT-12b：3.7.5 双分支（Flutter 不适用 / 非 Flutter covered）───────────────

def test_375_flutter_is_not_applicable_with_method_variant(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path, is_flutter=True)
    surfaces = {"elf": sr("elf", facts={
        "all_abis_parsed": True, "has_dart_snapshot_container": True,
        "dart_snapshot_containers": ["lib/arm64-v8a/libapp.so"],
        "libs_without_stack_chk": [], "libraries": [],
    })}
    result = run(pack, surfaces, ctx)
    row = item(result, "3.7.5")
    assert row.tier == TIER_NA
    assert row.result == RESULT_NA
    assert row.method_variant and "Dart" in row.method_variant  # 原方法+失效原因
    assert "MASTG" in row.method_variant                        # 外部依据（pack 文案）


def test_375_non_flutter_flips_to_covered(pack, apk, tmp_path):
    """G3 翻转：非 Flutter → covered，缺 __stack_chk_fail 的库 = 风险（A18/D21）。"""
    ctx = make_ctx(apk, tmp_path, is_flutter=False)
    risky = {"elf": sr("elf", facts={
        "all_abis_parsed": True, "has_dart_snapshot_container": False,
        "libs_without_stack_chk": ["lib/arm64-v8a/libnative.so"], "libraries": [],
    })}
    row = item(run(pack, risky, ctx), "3.7.5")
    assert row.tier == TIER_COVERED
    assert row.result == RESULT_RISK                          # hit_is_risk 正面命中
    assert any(h.kind == "unprotected_native_lib" for h in row.hits)

    safe = {"elf": sr("elf", facts={
        "all_abis_parsed": True, "has_dart_snapshot_container": False,
        "libs_without_stack_chk": [], "libraries": [],
    })}
    row = item(run(pack, safe, ctx), "3.7.5")
    assert row.result == RESULT_SAFE                          # 0 命中 + W3 → 安全
    assert row.witnesses["W3_all_abi_parsed"] is True


# ── UT-13a：proxy 档约束 ─────────────────────────────────────────────────────

def test_proxy_row_never_verdicts_and_carries_metadata(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    result = run(pack, {}, ctx)
    row = item(result, "3.1.7")
    assert row.tier == TIER_PROXY
    assert row.result == RESULT_UNDETERMINED
    assert row.proxy_of == "3.1.7" and row.proxy_strength == "medium"
    # §5.2 报告措辞硬约束：有效性口径显式文案
    assert "有效性" in row.reason


# ── 3.5.6 账本 kind=open 的机器化表达 ────────────────────────────────────────

def test_356_private_key_positive_hit(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path)
    surfaces = {"apk_zip": sr("apk_zip", facts={
        "certificates": [{"path": "assets/client.p12", "kind": "private_key",
                          "ext": ".p12", "pem_marker": ""}],
    })}
    row = item(run(pack, surfaces, ctx), "3.5.6")
    assert row.result == RESULT_RISK                          # 任一面命中即定案


def test_356_public_cert_only_stays_open(pack, apk, tmp_path):
    """默安 3.5.6 教训的机器化：公钥证书 ≠ 风险；binary_content 私钥面在期1
    无任何面可覆盖 → 负面永远关不上 → 未定 + 缺口声明（账本 kind=open，
    E2E-02），绝不输出「安全」。"""
    ctx = make_ctx(apk, tmp_path)
    surfaces = {"apk_zip": sr("apk_zip", facts={
        "certificates": [{"path": "assets/ag_sdk_cbg_root.cer", "kind": "certificate",
                          "ext": ".cer", "pem_marker": "certificate"}],
    }, scope={"entry_count": 3140, "truncated_classes": []})}
    row = item(run(pack, surfaces, ctx), "3.5.6")
    assert row.result == RESULT_UNTESTED
    assert row.tier == TIER_UNTESTED
    assert "binary_content" in row.reason                     # 缺口具体到内容类
    assert required_content_classes(pack.record("3.5.6")) >= {"binary_content"}
    # 公钥证书是 safe artifact：不产生 Hit，不进 vulnerability_feed
    assert row.hits == []


# ── 3.3.1 vs 3.5.6 的 W6 区分（同一 apk_zip，不同内容类需求）─────────────────

def test_331_negative_can_close_with_declared_surfaces(pack, apk, tmp_path):
    """3.3.1 的 .so(strings)/.dex(strings) 层由其声明的 elf/smali 面覆盖 →
    text/cert 完整时负面可关闭（gpcclient 真值 expected=安全 的结构前提）。"""
    ctx = make_ctx(apk, tmp_path, is_flutter=False)
    surfaces = {
        "apk_zip": sr("apk_zip", facts={"certificates": [], "credentials": []},
                      scope={"entry_count": 100, "truncated_classes": []}),
        "aapt2": sr("aapt2", facts={}),
        "dex": sr("dex", facts={"packed": False, "verdict": {}, "confidence": "high"}),
        "smali": sr("smali", facts={"decompile_ok": True}),
        "dart_surface": SurfaceResult.not_applicable("dart_surface", "非 Flutter"),
        "pub_deps": SurfaceResult.not_applicable("pub_deps", "非 Flutter"),
        "elf": sr("elf", facts={"all_abis_parsed": True, "libraries": []}),
    }
    result = run(pack, surfaces, ctx)
    row = item(result, "3.3.1")
    assert row.tier == TIER_COVERED
    assert row.result == RESULT_SAFE
    assert row.witnesses["W6_scope_enumerated"] is True
    assert row.witnesses["W1_dex_unpacked"] is True


def test_url_hit_cap_does_not_block_credential_negative(pack, apk, tmp_path):
    """类级截断：urls 命中上限截断 text_content？——不，URL 属 text_content 类，
    但 cert_content 完整时 3.5.6 不受影响；3.3.1 需要 text_content，故被挡。
    验证「按类申报」的两面性：不相关类不阻塞，相关类阻塞。"""
    ctx = make_ctx(apk, tmp_path, is_flutter=False)
    base = {
        "aapt2": sr("aapt2", facts={}),
        "dex": sr("dex", facts={"packed": False, "verdict": {}, "confidence": "high"}),
        "smali": sr("smali", facts={"decompile_ok": True}),
        "dart_surface": SurfaceResult.not_applicable("dart_surface", "非 Flutter"),
        "pub_deps": SurfaceResult.not_applicable("pub_deps", "非 Flutter"),
        "elf": sr("elf", facts={"all_abis_parsed": True, "libraries": []}),
    }
    # cert 类完整、text 类截断 → 3.5.6 的 cert_content 不受影响（仍被 binary_content 挡），
    # 3.3.1 的 text_content 被挡 → 未检测
    truncated_zip = sr("apk_zip", facts={"certificates": [], "credentials": []},
                       truncated=True, scope={"truncated_classes": ["text_content"]})
    result = run(pack, {**base, "apk_zip": truncated_zip}, ctx)
    assert item(result, "3.3.1").tier == TIER_UNTESTED


# ── 退化声明（§6.3）──────────────────────────────────────────────────────────

def test_degradation_declarations_fire(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path, is_flutter=False)
    surfaces = {"dex": sr("dex", facts={"packed": True, "verdict": {}, "confidence": "high"})}
    result = run(pack, surfaces, ctx)
    declared = {d["id"] for d in result.degradation_declarations}
    assert "G2_packed" in declared and "G3_not_flutter" in declared


def test_g1_obfuscation_declared_and_blocks_dart_dependent_rows(pack, apk, tmp_path):
    ctx = make_ctx(apk, tmp_path, is_flutter=True, obfuscate=True)
    result = run(pack, {}, ctx)
    assert "G1_dart_obfuscated" in {d["id"] for d in result.degradation_declarations}
    # presence 记录（Dart 面是其声明面之一）零证据 → 未检测 + 退化标注
    row = item(result, "3.1.9")
    assert row.tier == TIER_UNTESTED
    assert "G1_dart_obfuscated" in row.degradations


# ── 不变式防线 ───────────────────────────────────────────────────────────────

def test_invariants_reject_forged_safe_without_witness():
    """I2：绕过 _adjudicate 手工伪造无 witness 的安全行 → 必须炸（编程错误）。"""
    from ampkit_static.baseline.matrix import ItemVerdict, MatrixResult, MatrixInvariantError
    forged = ItemVerdict(
        record_id="9.9.9", name="forged", tier=TIER_COVERED, result=RESULT_SAFE,
        judgment_basis="artifact", polarity="hit_is_risk",
        conclusion_direction="negative_conclusion", absence_witness=None,
    )
    bad = MatrixResult(
        apk_sha256="0" * 64, pack_revision=2, toolchain={}, items=[forged],
        counts={TIER_COVERED: 1, TIER_UNTESTED: 0, TIER_PROXY: 0, TIER_NA: 0, TIER_FLOOR: 0},
        manual_followup_count=0, surface_states={}, degradation_declarations=[],
        vulnerability_feed=[],
    )
    from ampkit_static.baseline.matrix import _enforce_invariants
    with pytest.raises(MatrixInvariantError, match="I2"):
        _enforce_invariants(bad)


def test_i5_hit_on_undeclared_surface_names_chimera():
    """I5 嵌合体形态（2026-09-22 线上事故复刻）：hit 归因到记录**未声明**的面
    （pre-rev6 代码给 3.7.1 产出 pub_deps 命中 × rev6 pack 已撤 pub_deps）→
    报错必须点名「嵌合体」与处置路径，而不是天书般的 `pub_deps=None`。"""
    from ampkit_static.baseline.matrix import ItemVerdict, MatrixResult, MatrixInvariantError, _enforce_invariants
    forged_hit = Hit(
        record_id="3.7.1", detector="artifact_sensitive_log", surface_id="pub_deps",
        kind="sensitive_log", location="dep/lib.dart:1",
        evidence_ref="log_api×sensitive_var",
    )
    item = ItemVerdict(
        record_id="3.7.1", name="forged", tier=TIER_COVERED, result=RESULT_RISK,
        judgment_basis="artifact", polarity="hit_is_risk",
        conclusion_direction="positive_hit", hits=[forged_hit],
        surfaces_used={"aapt2": "success", "apk_zip": "success"},  # rev6：无 pub_deps
    )
    bad = MatrixResult(
        apk_sha256="0" * 64, pack_revision=6, toolchain={}, items=[item],
        counts={TIER_COVERED: 1, TIER_UNTESTED: 0, TIER_PROXY: 0, TIER_NA: 0, TIER_FLOOR: 0},
        manual_followup_count=0, surface_states={}, degradation_declarations=[],
        vulnerability_feed=[],
    )
    with pytest.raises(MatrixInvariantError, match="嵌合体"):
        _enforce_invariants(bad)


def test_i5_hit_on_declared_failed_surface_keeps_plain_state_message():
    """I5 的另一支：面**在**声明内但 failed → 保持原 `面=failed` 形态（不是嵌合体，
    是取证面失败），两种病灶的文案不得混同。"""
    from ampkit_static.baseline.matrix import ItemVerdict, MatrixResult, MatrixInvariantError, _enforce_invariants
    hit = Hit(
        record_id="3.3.1", detector="presence", surface_id="smali",
        kind="presence_literal", location="a.smali:1", evidence_ref="literal='DES'",
    )
    item = ItemVerdict(
        record_id="3.3.1", name="forged", tier=TIER_COVERED, result=RESULT_RISK,
        judgment_basis="presence", polarity="hit_is_risk",
        conclusion_direction="positive_hit", hits=[hit],
        surfaces_used={"smali": "failed"},
    )
    bad = MatrixResult(
        apk_sha256="0" * 64, pack_revision=6, toolchain={}, items=[item],
        counts={TIER_COVERED: 1, TIER_UNTESTED: 0, TIER_PROXY: 0, TIER_NA: 0, TIER_FLOOR: 0},
        manual_followup_count=0, surface_states={}, degradation_declarations=[],
        vulnerability_feed=[],
    )
    with pytest.raises(MatrixInvariantError, match=r"smali=failed") as exc_info:
        _enforce_invariants(bad)
    assert "嵌合体" not in str(exc_info.value)


def test_dead_code_hits_do_not_count_positive(pack, apk, tmp_path):
    """动作3：dead_code Hit 不触发正面定案（3.5.5 的 ZcyWebView$a 形态）。"""
    ctx = make_ctx(apk, tmp_path)
    record = pack.record("3.5.5")
    outcome = detect(record, {}, ctx)
    outcome.hits_by_detector["pattern"] = [
        Hit(record_id="3.5.5", detector="pattern", surface_id="jadx_semgrep",
            kind="ssl_error_proceed", location="ZcyWebView$a.smali",
            evidence_ref="onReceivedSslError → proceed()", dead_code=True),
    ]
    assert outcome.live_hits == []      # 死代码不算正面命中


# ── UT-08d：3.7.1 记录内双 detector 合成（§3.5 记录内非对称）─────────────────

def test_371_dual_detector_any_hit_verdicts_risk(pack, apk, tmp_path):
    """任一 detector 命中即风险 —— 即使另一 detector 的面 failed（记录内非对称）。"""
    ctx = make_ctx(apk, tmp_path, is_flutter=True)
    aapt2 = sr("aapt2", facts={"debuggable": True, "test_only": False})
    pub = SurfaceResult(surface_id="pub_deps", state="success",
                        facts={"log_call_index": [], "fetch_errors": []},
                        scope={"truncated_classes": []})
    surfaces = {"aapt2": aapt2, "pub_deps": pub}
    outcome = detect(pack.record("3.7.1"), surfaces, ctx)
    assert outcome.hits_by_detector["config_debuggable"]
    # matrix 级：debuggable 命中 → 风险（其余声明面缺失不阻塞正面命中）
    outcomes = {"3.7.1": outcome}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row = next(i for i in result.items if i.record_id == "3.7.1")
    assert row.result == RESULT_RISK
    assert row.conclusion_direction == "positive_hit"


def test_371_negative_blocked_until_scope_complete(pack, apk, tmp_path):
    """全部门面过了也不关「安全」：3.7.1 判据 scope_must_include **三层**
    （assets 中的 JS / smali 中的 Log.x / libapp.so 字符串池）期1 一层都未实现
    → INCOMPLETE_CRITERIA 诚实申报挡负面（§6.1「搜了一面没搜到就判安全」防线）。

    ⚠️ rev6 前这里是「四层只实现 pub_deps 一层」；pub 层已撤（内网镜像内容不作
    产品判据），detector 随之失去唯一数据源 → 3.7.1 由 verdict(风险) 改 open。
    断言必须写 **"三层"** 而不是 "四层"：新文案里有「原第四层」字样，用 "四层"
    做子串匹配会**侥幸通过**（假绿），掩盖判据层数已经变化的事实。

    三层齐后本测试翻转为断言 RESULT_SAFE（成熟度里程碑）；三层均不依赖内网。
    """
    ctx = make_ctx(apk, tmp_path, is_flutter=False)
    surfaces = {
        "aapt2": sr("aapt2", facts={"debuggable": False, "test_only": False}),
        "jadx_semgrep": sr("jadx_semgrep", facts={"semgrep_facts": []}),
        "dart_surface": SurfaceResult.not_applicable("dart_surface", "非 Flutter"),
    }
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row = next(i for i in result.items if i.record_id == "3.7.1")
    assert row.tier == TIER_UNTESTED and row.result == RESULT_UNTESTED
    assert "判据未完整求值" in row.reason
    assert "三层" in row.reason and "rev6" in row.reason, row.reason
    assert row.result != RESULT_SAFE, "判据未闭环时绝不允许判安全"


# ── UT-11b：witness 子集按记录裁剪（D2）──────────────────────────────────────

def test_witness_subsets_are_record_scoped(pack, apk, tmp_path):
    """3.1.3/3.1.5 不要求 W5（NSC 与其无关）；3.5.4 要求 W5 —— 子集来自 pack
    声明而非一刀切（D2：一刀切会过宽 → 假未检测）。"""
    ctx = make_ctx(apk, tmp_path)
    surfaces = {
        "dex": sr("dex", facts={"packed": False, "verdict": {}, "confidence": "high"}),
        "apk_zip": sr("apk_zip", facts={"certificates": [], "credentials": []},
                      scope={"truncated_classes": []}),
        "smali": sr("smali", facts={"decompile_ok": True}),
    }
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    row313 = next(i for i in result.items if i.record_id == "3.1.3")
    assert "W5_nsc_resolved" not in row313.witnesses          # 不因 W5 判未检测
    assert row313.result == RESULT_RISK                        # 防护缺失照常定案
    assert set(pack.record("3.5.4").witness_prereqs) >= {"W5_nsc_resolved"}


# ── UT-07a：37 条记录全表扫（合成输入，合法性 + 不变式无崩溃）────────────────

def test_full_table_sweep_with_synthetic_success_surfaces(pack, apk, tmp_path):
    """11 类判定依据 × 极性 × 三态的表驱动冒烟：全部声明面合成 success/NA，
    37 条记录逐条过一遍 —— 只断言值域合法与档位自洽（具体 verdict 由各专项测）。"""
    ctx = make_ctx(apk, tmp_path, is_flutter=False)
    surfaces = {
        "apk_zip": sr("apk_zip", facts={"certificates": [], "credentials": [], "urls": [],
                                  "private_hosts": [], "test_info": []},
                      scope={"truncated_classes": []}),
        "dex": sr("dex", facts={"packed": False, "verdict": {}, "confidence": "high"}),
        "elf": sr("elf", facts={"all_abis_parsed": True, "libraries": [],
                          "libs_without_stack_chk": [], "anti_debug_hits": [],
                          "has_dart_snapshot_container": False}),
        "aapt2": sr("aapt2", facts={"min_sdk": 24, "target_sdk": 30, "debuggable": False,
                              "test_only": False, "allow_backup": False,
                              "uses_cleartext_traffic": False,
                              "exported_providers": [], "exported_receivers": [],
                              "nsc": {"absent": True, "resolved_by_resource_id": False,
                                      "cleartext_global": None, "cleartext_domains": []}}),
        "apksigner": sr("apksigner", facts={"v1": True, "v2": True, "v3": False}),
        "smali": sr("smali", facts={"decompile_ok": True, "literal_matches": {},
                              "dead_classes": []}),
        "dart_surface": SurfaceResult.not_applicable("dart_surface", "非 Flutter"),
        "pub_deps": SurfaceResult.not_applicable("pub_deps", "非 Flutter"),
        "jadx_semgrep": sr("jadx_semgrep", facts={"semgrep_facts": [], "cache_found": True}),
    }
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    assert len(result.items) == 37 and sum(result.counts.values()) == 37
    legal = {"风险", "安全", "无法确定", "未检测", "不适用"}
    for row in result.items:
        assert row.result in legal, row.record_id
        if row.tier == TIER_COVERED:
            assert row.result in (RESULT_RISK, RESULT_SAFE), row.record_id
        if row.tier == TIER_FLOOR:
            assert row.result == RESULT_UNTESTED, row.record_id
        if row.result == RESULT_SAFE and row.conclusion_direction == "negative_conclusion":
            assert row.absence_witness is not None, row.record_id


# ── UT-12c：structural 档（期4 预留位，R4 唯一测试落点，不得删除）────────────

@pytest.mark.skip(reason="期4 structural（3.2.1）开工前占位 —— R4 的唯一测试落点，不得删除")
def test_structural_tier_independent_label(pack, apk, tmp_path):
    """3.2.1 → 独立标签「结构性成立，爆炸半径需人工确认」；不计入对外 covered
    计数；在每个 Flutter APK 上命中的形态不产生「报出来的不成立」式风险定案。
    期4 开工时把本 skip 摘除并实现断言（§6.5 / R4 / O2）。"""
    raise NotImplementedError("期4")


# ── IT-09 补全：G4/G5 退化链（G1/G2/G3 已有专项）────────────────────────────

def test_g4_pub_unreachable_declared(pack, apk, tmp_path):
    """G4：pub 镜像部分失败（fetch_errors 非空）→ 全局申报 + 记录级标注；
    开源依赖 fallback 语义在面内（errors 如实申报），matrix 只认事实。"""
    ctx = make_ctx(apk, tmp_path, is_flutter=True)
    surfaces = {
        "pub_deps": sr("pub_deps", facts={
            "fetch_errors": ["https://pub.cai-inc.com/x: 404"],
            "deps_recovered": [{"name": "open_pkg", "version": "1.0"}],
            "log_call_index": [],
        }),
    }
    result = run(pack, surfaces, ctx)
    declared = {d["id"] for d in result.degradation_declarations}
    assert "G4_pub_unreachable" in declared
    row = item(result, "3.1.9")                      # G4 受影响记录
    assert "G4_pub_unreachable" in row.degradations


def test_g5_resource_obfuscation_declared_and_blocks_w5(pack, apk, tmp_path):
    """G5（AndResGuard）：资源名混淆检出 → 全局申报 + 3.5.4/3.7.2 记录级标注；
    NSC 未经资源 ID 解析成功时 W5=false → 3.5.4 负面被拦（R2 复现防线闭环）。"""
    ctx = make_ctx(apk, tmp_path, is_flutter=False)
    surfaces = {
        "aapt2": sr("aapt2", facts={
            "min_sdk": 24, "target_sdk": 30, "debuggable": False, "test_only": False,
            "allow_backup": False, "uses_cleartext_traffic": None,
            "exported_providers": [], "exported_receivers": [],
            "resource_names_obfuscated": True,        # G5 检出
            "nsc": {"absent": False, "declared_ref": "0x7f150008",
                    "resolved_by_resource_id": False,  # 解析失败 → W5 不满足
                    "resolved_path": None, "cleartext_global": None,
                    "cleartext_domains": [], "parse_error": "资源 ID 未命中"},
        }),
    }
    result = run(pack, surfaces, ctx)
    assert "G5_resource_names_obfuscated" in {d["id"] for d in result.degradation_declarations}
    row354 = item(result, "3.5.4")
    assert "G5_resource_names_obfuscated" in row354.degradations
    assert row354.witnesses["W5_nsc_resolved"] is False
    assert row354.result != RESULT_SAFE               # R2：解析失败绝不判安全
    row372 = item(result, "3.7.2")
    assert "G5_resource_names_obfuscated" in row372.degradations


# ── BT-UT-01/02（2.1.3 bug 车 R1）：_absence 归属必须按文件 join，不取全局首条 ──

def _smali_surface_with(literal_matches: dict) -> "SurfaceResult":
    return SurfaceResult(
        surface_id="smali", state=SUCCESS,
        facts={"literal_matches": literal_matches, "dead_classes": []},
        scope={},
    )


def test_absence_ownership_is_per_file(pack):
    """BT-UT-01（浙里报 c9a7f6 实锤复刻）：一方文件 GPCClientApp.smali 的 absence
    命中曾被全局首条匹配（androidx 文件）的 ownership 盖掉 → 整改责任指错主体。
    修复后：每条 Hit 的 ownership 必须来自**本文件**的匹配条目。"""
    from ampkit_static.baseline.detectors import _absence
    record = pack.record("3.2.3")
    risk = "getSharedPreferences("
    key = "token"
    assert risk in record.detectors["risk_apis"] and key in record.detectors["sensitive_keys"]
    matches = {
        risk: [
            {"loc": "smali/androidx/core/app/X.smali:10", "ownership": "third_party:androidx", "domain": "ref"},
            {"loc": "smali/cn/gov/zcy/app/App.smali:20", "ownership": "unknown", "domain": "ref"},
        ],
        key: [
            {"loc": "smali/androidx/core/app/X.smali:12", "ownership": "third_party:androidx", "domain": "string"},
            {"loc": "smali/cn/gov/zcy/app/App.smali:22", "ownership": "unknown", "domain": "string"},
        ],
    }
    surfaces = {"smali": _smali_surface_with(matches)}
    hits = _absence(record, surfaces, None, None).get("absence", [])
    assert len(hits) == 2
    by_loc = {h.location.split(":")[0]: h for h in hits}
    # 核心断言：各自文件的归属，不得串
    assert by_loc["smali/androidx/core/app/X.smali"].ownership == "third_party:androidx"
    assert by_loc["smali/cn/gov/zcy/app/App.smali"].ownership == "unknown"


def test_absence_ownership_fallback_unknown(pack):
    """BT-UT-02：本文件条目缺 ownership 键 → 回退 unknown，绝不继承全局首条的归属。"""
    from ampkit_static.baseline.detectors import _absence
    record = pack.record("3.2.3")
    risk = "getSharedPreferences("
    key = "token"
    matches = {
        risk: [
            {"loc": "smali/androidx/core/app/X.smali:10", "ownership": "third_party:androidx", "domain": "ref"},
            {"loc": "smali/cn/gov/zcy/app/App.smali:20", "domain": "ref"},  # 无 ownership 键
        ],
        key: [
            {"loc": "smali/cn/gov/zcy/app/App.smali:22", "domain": "string"},
        ],
    }
    surfaces = {"smali": _smali_surface_with(matches)}
    hits = _absence(record, surfaces, None, None).get("absence", [])
    app_hit = next(h for h in hits if h.location.startswith("smali/cn/gov/zcy/app/App.smali"))
    assert app_hit.ownership == "unknown"


# ── 2.1.4 G0~G3：3.1.6 意图信号过滤（拍板判据，docs/test-plan-2.1.4-intent-filter.md）──
# 方向纠偏在案：hit_is_safe 的致死方向是「误报防护→假安全」。浙里报/gpcclient 活体：
# 3.1.6=安全 的 18 个命中全是三方 .so（libsentry/libcrashsdk 的 ptrace 是崩溃处理
# 副产品）——零一方反调试证据。拍板判据：防护命中须携带意图信号（TracerPid /
# PTRACE_TRACEME）；裸 ptrace 符号与 /proc/self/* 通用内省串不计。

def _elf_surface(entries) -> "SurfaceResult":
    return SurfaceResult(surface_id="elf", state=SUCCESS,
                         facts={"anti_debug_hits": entries, "all_abis_parsed": True},
                         scope={})


CRASHLIB_ENTRY = {  # 浙里报 libcrashsdk.so 活体形态的合成等价物
    "path": "lib/arm64-v8a/libcrashsdk.so",
    "symbols": ["ptrace", "dl_iterate_phdr", "fork", "kill"],
    "strings": ["/proc/self/cmdline", "/proc/self/maps", "/proc/self/status"],
}


def test_316_crashlib_symbols_do_not_count_as_protection(pack):
    """G0（修复前必须红）：崩溃库形态（ptrace 符号 + 通用 /proc 串）不得计防护。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.6")
    outcome = DetectorOutcome(record_id="3.1.6")
    hits = _presence(record, {"elf": _elf_surface([CRASHLIB_ENTRY])}, None, outcome)
    assert hits.get("presence", []) == [], "崩溃库 ptrace 被计为反调试防护 = 假安全向量（B4/拍板判据）"


def test_316_intent_signal_counts(pack):
    """G1（正对照，防空洞化）：TracerPid 意图信号必须命中——修复前后都绿。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.6")
    entry = {"path": "lib/arm64-v8a/libsecneo.so",
             "symbols": ["ptrace"], "strings": ["TracerPid", "/proc/self/status"]}
    outcome = DetectorOutcome(record_id="3.1.6")
    hits = _presence(record, {"elf": _elf_surface([entry])}, None, outcome)
    got = hits.get("presence", [])
    assert len(got) == 1
    assert "TracerPid" in got[0].evidence_ref


def test_316_smali_noise_tokens_do_not_count(pack):
    """G2（修复前必须红）：smali 路径的 fork/wait 短 token 噪音不得垫「安全」；
    TracerPid const-string（Java 层反调试解析）才计。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.6")
    noise = {"literal_matches": {
        "fork": [{"loc": "smali/x.smali:1", "ownership": "unknown", "domain": "ref"}],
        "wait": [{"loc": "smali/y.smali:2", "ownership": "unknown", "domain": "ref"}],
    }}
    outcome = DetectorOutcome(record_id="3.1.6")
    hits = _presence(record, {"smali": SurfaceResult(surface_id="smali", state=SUCCESS,
                                                     facts=noise, scope={})}, None, outcome)
    assert hits.get("presence", []) == [], "fork/wait 噪音计入 3.1.6 = 假安全向量"
    intent = {"literal_matches": {
        "TracerPid": [{"loc": "smali/z.smali:3", "ownership": "unknown", "domain": "string"}],
    }}
    outcome2 = DetectorOutcome(record_id="3.1.6")
    hits2 = _presence(record, {"smali": SurfaceResult(surface_id="smali", state=SUCCESS,
                                                      facts=intent, scope={})}, None, outcome2)
    assert len(hits2.get("presence", [])) == 1


def test_316_excluded_entries_are_noted(pack):
    """G3（修复前必须红）：排除必须可见——被滤掉的条目落 notes（never silent 纪律）。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.6")
    outcome = DetectorOutcome(record_id="3.1.6")
    _presence(record, {"elf": _elf_surface([CRASHLIB_ENTRY])}, None, outcome)
    joined = "\n".join(outcome.notes)
    assert "意图" in joined and "libcrashsdk.so" in joined


# ── 2.1.6 R1：3.1.1/3.1.2 窄读形态过滤（D-A2-6，test-plan-2.1.6-rev8-criteria.md §1）──
# 真值背景：A2 冲突登记册 ⚡——3.1.1/3.1.2 真值=风险 vs 实得=安全（hits=71/27），
# 宽清单命中全部是平台鉴权/plumbing 形态（N16：sharesdk 转发、baidu AK 鉴权、
# R8 androidx 桥）。窄读判据：「检测自己被魔改」的自校验比对形态才计入；
# 「检测对方是否可信」的鉴权转发形态排除。排除项落 notes（never silent，G3 同型）。
# 字面量全部取自 pack 真实判据清单（红必须来自过宽缺陷，不是测试写错）。

AUTH_FORWARD_312 = {  # sharesdk 转发形态合成等价物：签名外送平台，无本地比对
    "PackageInfo.signatures": [
        {"loc": "smali/com/example/share/WXSign.smali:315", "ownership": "third_party:share", "domain": "ref"}],
    "Signature.toCharsString": [
        {"loc": "smali/com/example/share/WXSign.smali:320", "ownership": "third_party:share", "domain": "ref"}],
}
AK_AUTH_311 = {  # 地图 SDK AK 鉴权形态合成等价物：hashCode 供外部鉴权，无摘要/常量比对
    "PackageManager.getPackageInfo": [
        {"loc": "smali/com/example/map/SignUtils.smali:116", "ownership": "third_party:map", "domain": "ref"}],
    "Signature.hashCode": [
        {"loc": "smali/com/example/map/SignUtils.smali:193", "ownership": "third_party:map", "domain": "ref"}],
}
SELF_CHECK_312 = {  # 自校验比对形态：同文件 Signature 摘要 API + checkSign 关键词
    "Signature.toByteArray": [
        {"loc": "smali/com/example/app/Guard.smali:40", "ownership": "unknown", "domain": "ref"}],
    "checkSign": [
        {"loc": "smali/com/example/app/Guard.smali:50", "ownership": "unknown", "domain": "string"}],
}
INTEGRITY_SDK_311 = {  # 完整性/壳 SDK 类名 = 防护存在本身（pack shell_or_integrity_sdk_classes）
    "com.secneo.apkwrapper.ApplicationWrapper": [
        {"loc": "smali/com/secneo/apkwrapper/ApplicationWrapper.smali:1",
         "ownership": "third_party:secneo", "domain": "ref"}],
}


def test_r1_312_auth_forward_excluded(pack):
    """R1-a（修复前必须红）：签名外送形态无本地比对 ≠ 签名自校验 → 不计防护。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.2")
    outcome = DetectorOutcome(record_id="3.1.2")
    hits = _presence(record, {"smali": _smali_surface_with(AUTH_FORWARD_312)}, None, outcome)
    assert hits.get("presence", []) == [], (
        "鉴权转发形态被计为『有签名自校验』= 假安全方向（D-A2-6 窄读/冲突登记册 ⚡3.1.2）")


def test_r1_311_ak_auth_excluded(pack):
    """R1-b（修复前必须红）：AK 鉴权 hashCode（无摘要、无常量比对、无关键词）≠ 完整性自校验。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.1")
    outcome = DetectorOutcome(record_id="3.1.1")
    hits = _presence(record, {"smali": _smali_surface_with(AK_AUTH_311)}, None, outcome)
    assert hits.get("presence", []) == [], (
        "AK 鉴权形态被计为『有完整性检测』= 假安全方向（D-A2-6 窄读/冲突登记册 ⚡3.1.1）")


def test_r1_312_self_check_counts(pack):
    """R1-c 正对照（防空洞化，修复前后都绿）：同文件摘要 API + checkSign = 自校验形态，必须计。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.2")
    outcome = DetectorOutcome(record_id="3.1.2")
    hits = _presence(record, {"smali": _smali_surface_with(SELF_CHECK_312)}, None, outcome)
    assert len(hits.get("presence", [])) >= 1, "自校验比对形态必须计入（窄读≠全滤）"


def test_r1_311_integrity_sdk_counts(pack):
    """R1-d 正对照（修复前后都绿）：完整性/壳 SDK 类名是防护存在本身。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.1")
    outcome = DetectorOutcome(record_id="3.1.1")
    hits = _presence(record, {"smali": _smali_surface_with(INTEGRITY_SDK_311)}, None, outcome)
    assert len(hits.get("presence", [])) >= 1, "完整性 SDK 类名必须计入"


def test_r1b_mixed_corpus_no_overcount(pack):
    """R1b（修复前必须红）：混合语料——鉴权形态被排除、自校验形态保留（命中不归零）、
    排除项落 notes（never silent）。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.2")
    merged = {}
    for d in (AUTH_FORWARD_312, SELF_CHECK_312):
        for k, v in d.items():
            merged.setdefault(k, []).extend(v)
    outcome = DetectorOutcome(record_id="3.1.2")
    hits = _presence(record, {"smali": _smali_surface_with(merged)}, None, outcome)
    got = hits.get("presence", [])
    assert got, "过滤过紧：自校验形态必须保留（R1b 不归零）"
    assert all("WXSign" not in h.location for h in got), "鉴权转发文件不得出现在命中"
    joined = "\n".join(outcome.notes)
    assert "WXSign" in joined or "鉴权" in joined, "排除项必须落 notes（never silent，G3 同型）"


# ── 2.1.6 R1e/R1f：认证集收紧（A2 红线活体教训，2026-09-24）─────────────────
# 活体病灶（E2E-02' 首跑 3.1.2=安全≠真值风险）：androidx PackageInfoCompat.smali
# 的日志文案 const-string（"SHA256 cert checking"）以 \bcert\b 命中 channel_keyword
# 「cert」→ 通用名词给同文件签名 API 发了「自校验」通行证。该文件 = N8「fq2 族 =
# R8 androidx 桥」的非混淆孪生 = P1 拍板的鉴权/plumbing 类，非检测标识。
# 修复对齐冻结计划 §1 R1 认证集：「checkSign·verifyApk·tamper 类关键词」（检查动词，
# pack self_check_verbs 键）才认证；通用名词（cert/sign/signature/integrity/checksum）
# 只作命中不认证。R1f：认证只认 A 域 string 命中——「checkSign」≥8 字符有 B 域子串
# 形态，代码 ref 里的 WXAPI「checkSignature」（P1 明文排除）不得认证（N18/B3 同族；
# 假阴性=假风险方向保守，非致死）。

PACKAGE_INFO_COMPAT_FORM = {  # androidx PackageInfoCompat 活体等价物（A2 红线实锤形态）
    "cert": [  # 日志文案 "SHA256 cert checking" 的 \bcert\b A 域命中
        {"loc": "smali/androidx/core/content/pm/PackageInfoCompat.smali", "ownership": "third_party:androidx", "domain": "string"}],
    "PackageInfo.signatures": [
        {"loc": "smali/androidx/core/content/pm/PackageInfoCompat.smali:287", "ownership": "third_party:androidx", "domain": "ref"}],
    "Signature.toByteArray": [
        {"loc": "smali/androidx/core/content/pm/PackageInfoCompat.smali:823", "ownership": "third_party:androidx", "domain": "ref"}],
}


def test_r1e_generic_noun_does_not_qualify_file(pack):
    """R1e（修复前必须红）：通用名词（cert 日志文案）× 签名 API 同文件 ≠ 自校验
    ——认证集 = 检查动词（计划 §1 R1：checkSign·verifyApk·tamper 类），名词不认证。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.2")
    outcome = DetectorOutcome(record_id="3.1.2")
    hits = _presence(record, {"smali": _smali_surface_with(PACKAGE_INFO_COMPAT_FORM)}, None, outcome)
    assert hits.get("presence", []) == [], (
        "通用名词 cert（日志文案）给 androidx 签名 plumbing 发了自校验通行证 = 假安全方向"
        "（A2 红线活体教训；认证集=检查动词，计划 §1 R1）")


WXAPI_CHECK_SIGNATURE_FORM = {  # P1 明文排除形态：WXAPI checkSignature 平台鉴权（B 域子串泄漏）
    "checkSign": [  # "checkSign"⊂"checkSignature" 的 B 域 ref 命中（子串形态）
        {"loc": "smali/com/example/wxapi/WXAPIEntry.smali:88", "ownership": "third_party:tencent", "domain": "ref"}],
    "PackageInfo.signatures": [
        {"loc": "smali/com/example/wxapi/WXAPIEntry.smali:120", "ownership": "third_party:tencent", "domain": "ref"}],
}


def test_r1f_ref_domain_verb_does_not_qualify(pack):
    """R1f（修复前必须红）：B 域 ref 命中的 checkSign（实为 checkSignature 子串，
    WXAPI 平台鉴权 = P1 明文排除）不得认证——认证只认 A 域 string（词边界保护下
    「checkSign」不命中「checkSignature」）；假阴性=假风险方向保守。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.2")
    outcome = DetectorOutcome(record_id="3.1.2")
    hits = _presence(record, {"smali": _smali_surface_with(WXAPI_CHECK_SIGNATURE_FORM)}, None, outcome)
    assert hits.get("presence", []) == [], (
        "checkSignature（WXAPI 平台鉴权，P1 明文排除）经 B 域子串认证 = 假安全方向（N18/B3 同族）")


ANET_LOG_TAG_FORM = {  # anet 网络库 dispatch/b.smali 活体等价物（A2 红线第二形态实锤）：
    # "checkSign" = ALog.e 日志标签（网络响应验签失败分支 = P1「检测对方可信」鉴权类），
    # 全文件零签名/摘要 API——动词×动词自我合取（string 认证 + 自身 ref 充当另一侧）
    # 不得放行；名词 sign（日志文案）不算 API 侧。
    "checkSign": [
        {"loc": "smali/anet/channel/strategy/dispatch/b.smali", "ownership": "third_party:anet", "domain": "string"},
        {"loc": "smali/anet/channel/strategy/dispatch/b.smali:674", "ownership": "third_party:anet", "domain": "ref"}],
    "sign": [
        {"loc": "smali/anet/channel/strategy/dispatch/b.smali", "ownership": "third_party:anet", "domain": "string"}],
}


def test_r1g_verb_without_api_does_not_qualify(pack):
    """R1g（A2 红线活体教训③）：合取两侧须不同桶——检查动词 A 域命中（日志
    标签形态）× 零真 API 文件不得认证；动词自身 ref 命中/通用名词不算 API 侧。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    for iid in ("3.1.1", "3.1.2"):
        record = pack.record(iid)
        outcome = DetectorOutcome(record_id=iid)
        hits = _presence(record, {"smali": _smali_surface_with(ANET_LOG_TAG_FORM)}, None, outcome)
        assert hits.get("presence", []) == [], (
            f"{iid}: anet 验签日志标签形态（checkSign 零 API）被认证 = 假安全方向"
            f"（活体教训③：动词×动词自我合取禁止）")
        joined = "\n".join(outcome.notes)
        assert "dispatch/b.smali" in joined, f"{iid}: 排除未落 notes（never silent）"


# ── 2.1.6 R2/R3：3.1.6 frida 族入判据 + _strings 截断诚实化（D-A2-5，test-plan §1）──
# 真值背景：A2 冲突登记册 ⚡3.1.6——真值=安全（frida 检测例程 N26 指令级 xref 实锤，
# libtiny_magic.so strstr(栈缓冲,"frida")）vs 实得=风险（hits=0）。三重缺陷叠加：
# ① detectors.strings 无 frida 族 ② ANTI_DEBUG_INTENT 只含 TracerPid/PTRACE_TRACEME
# ③ _strings(limit=20000) 静默截断（TracerPid@39,957，N3/N13）。
# 关键耦合（写进 plan §0）：detectors.py:272 `literals=[l for l in literals if l in
# ANTI_DEBUG_INTENT]`——frida 族入 pack detectors.strings 后仍被这行门禁滤掉，
# 故 rev8 须**同时**动 pack detectors.strings **和** detectors.py:350 ANTI_DEBUG_INTENT，
# 单动 pack 无效。纯提取修复禁止（D-A2-5）。

FRIDA_DETECT_ENTRY = {  # libtiny_magic.so 活体等价物：frida 检测串（N26 strstr 例程）
    "path": "lib/arm64-v8a/libtiny_magic.so",
    "symbols": [],
    "strings": ["frida-server", "gum-js-loop", "frida-agent"],
}


def test_r2_316_frida_family_detected(pack):
    """R2（修复前必须红）：frida 检测串（frida-server/gum-js-loop/frida-agent）
    是活体反 frida 防护，须计入——ANTI_DEBUG_INTENT 缺 frida 族 = 漏认真防护（过严方向，N26）。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.6")
    outcome = DetectorOutcome(record_id="3.1.6")
    hits = _presence(record, {"elf": _elf_surface([FRIDA_DETECT_ENTRY])}, None, outcome)
    assert hits.get("presence", []), (
        "frida 检测串未被计为反调试防护 = 漏认真防护（D-A2-5/N26；ANTI_DEBUG_INTENT 缺 frida 族）")


def test_r2b_316_frida_word_boundary_excludes_blackfriday():
    """R2b（绿→保持绿，子串防线）：frida 族中纯标识符 token（bare 'frida'）走 \\b 词边界
    ——blackfriday/Friday 不命中（N18，evidence-grep-hygiene 铁律2，B3 同款）。
    frida 族入判据后须仍不误命中（regression guard）。"""
    from ampkit_static.baseline.surfaces.smali_ownership import _compile_bounded
    pat = _compile_bounded(["frida"])
    assert pat is not None, "frida token 须进 _compile_bounded（纯标识符）"
    assert pat.search("frida"), "真命中：bare frida 必须匹配"
    assert not pat.search("blackfriday"), "frida⊂blackfriday 但 \\b 须挡住（N18 假阳形态）"
    assert not pat.search("Friday"), "case-sensitive + \\b 须挡住日历/locale 串"


def test_r3_elf_strings_truncation_honest():
    """R3（修复前必须红）：_strings(limit=20000) 命中串数上限时不得静默截断——
    TracerPid@位次>20000 须被提取到，或 errors 记录 count-cap 截断（N3/N13，活体漏检）。"""
    import struct
    from ampkit_static.baseline.surfaces.elf import inspect_elf_blob
    # 最小 ELF64：e_phnum=0/e_shnum=0 → 无 program/section 解析，直抵 :332 strings 扫描段
    e_ident = b"\x7fELF" + bytes([2, 1, 1, 0]) + b"\x00" * 8           # 16 bytes
    fields = struct.pack("<HHIQQQIHHHHHH", 3, 0xB7, 1, 0, 0, 0, 0, 64, 0, 0, 0, 0, 0)  # 48 bytes
    header = e_ident + fields                                          # 64 bytes
    # 20000 个 ≥6 字符串占满 limit，TracerPid 作第 20001 个 → 静默截断
    payload = (b"aaaaaa\x00" * 20000) + b"TracerPid\x00"
    blob = header + payload
    facts = inspect_elf_blob("lib/arm64-v8a/libhuge.so", "arm64-v8a", blob)
    joined = "\n".join(facts.errors).lower()
    recovered = "TracerPid" in facts.anti_debug_strings
    signaled = ("truncat" in joined) or ("20000" in joined) or ("count" in joined)
    assert recovered or signaled, (
        "_strings(limit=20000) 静默截断：TracerPid@20001 既未提取也未落 errors = 活体漏检"
        "（D-A2-5/N3·N13；纯提取修复禁止，须与路径判定同 commit）")


def test_r3b_elf_strings_gate_A_not_over_blocked(pack):
    """R3b（待实证→绿）：截断诚实化后 gate A 不误拦——count-cap 落 errors 不得
    把面判 failed（非零变化传导评估，test-plan §1 R3b）。占位：实现后跑双样本 gate A。"""
    # R3b 为实证型，实现后以 A 路径红线 + 双样本 gate A 状态断言（非单测）
    pytest.skip("R3b：实现后以 A 路径红线 gate A 状态实证（test-plan §1 标注待实证）")


# ── 2.1.6 R4：TracerPid 库级防御上下文共现（拍板=候选 B，2026-09-24）──────────
# 规则（D-A2-2/N9/N13 + 拍板①）：TracerPid 串计入意图信号 **当且仅当同一 .so
# 同时含 ptrace 系防御符号/串**（防御上下文共现）；串形态（冒号与否）不作判别键
# ——候选 A 的语义反例：真检测解析 /proc/self/status 的标准 token 恰是 "TracerPid:"。
# PTRACE_TRACEME（自占=直接防御动作）与 frida 族（R2）不受共现约束。
# 双样本回归锚：NIM libhigh_available（TracerPid + 反调试符号=0，ITEM 1/N9）→ 排除；
# 2.1.4 G1 正对照（TracerPid + ptrace 符号）→ 保持计入（向后兼容）。
# 已知局限（plan §7）：库粒度代理——「同库既有崩溃处理 ptrace 又打印 TracerPid」
# 的第三形态会误计；指令级 xref（GAP-9d 工具链）留作人工裁决增强。

NIM_MONITOR_ENTRY = {  # libhigh_available_android.so 活体等价物（N9/N13：监控 SDK 崩溃报告标签）
    "path": "lib/arm64-v8a/libhigh_available_android.so",
    "symbols": [],                                  # ITEM 1 实测：反调试系符号=0
    "strings": ["TracerPid", "/proc/self/status"],  # 截断修复后可见（位次 39,957）
}
DEFENSIVE_ENTRY = {  # 真反调试库形态：TracerPid 解析 + ptrace 防御符号共现
    "path": "lib/arm64-v8a/libsecneo.so",
    "symbols": ["ptrace"],
    "strings": ["TracerPid", "/proc/self/status"],
}


def test_r4_nim_form_tracerpid_without_defense_context_excluded(pack):
    """R4-a（修复前必须红）：TracerPid 无防御上下文（同 .so 零 ptrace 系符号）=
    监控/崩溃报告标签形态 → 不计防护（D-A2-2：2.1.4 裸串=意图信号被字节证伪）。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.6")
    outcome = DetectorOutcome(record_id="3.1.6")
    hits = _presence(record, {"elf": _elf_surface([NIM_MONITOR_ENTRY])}, None, outcome)
    assert hits.get("presence", []) == [], (
        "TracerPid 无防御上下文被计防护 = 假安全向量（拍板①=B 库级共现；NIM 活体形态）")


def test_r4_nim_exclusion_is_noted(pack):
    """R4-d（修复前必须红）：共现不满足的排除必须落 notes（never silent，G3 同型）
    ——截断诚实化后该串会可见，静默排除会让报告读者无从对账。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.6")
    outcome = DetectorOutcome(record_id="3.1.6")
    _presence(record, {"elf": _elf_surface([NIM_MONITOR_ENTRY])}, None, outcome)
    joined = "\n".join(outcome.notes)
    assert "libhigh_available_android.so" in joined and ("共现" in joined or "防御" in joined), (
        "TracerPid 无共现排除项未落 notes（never silent）")


def test_r4_defensive_cooccurrence_counts(pack):
    """R4-b 正对照（修复前后都绿，含 2.1.4 G1 向后兼容）：TracerPid + ptrace 防御
    符号同库共现 = 防御路径形态 → 必须计入。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.6")
    outcome = DetectorOutcome(record_id="3.1.6")
    hits = _presence(record, {"elf": _elf_surface([DEFENSIVE_ENTRY])}, None, outcome)
    got = hits.get("presence", [])
    assert len(got) == 1, "防御上下文共现形态必须计入（窄读≠全滤）"
    assert "TracerPid" in got[0].evidence_ref


def test_r4_ptrace_traceme_counts_alone(pack):
    """R4-c 正对照（修复前后都绿）：PTRACE_TRACEME 自占=直接防御动作，
    不受共现约束（拍板①明文豁免）。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.6")
    entry = {"path": "lib/arm64-v8a/libguard.so", "symbols": [], "strings": ["PTRACE_TRACEME"]}
    outcome = DetectorOutcome(record_id="3.1.6")
    hits = _presence(record, {"elf": _elf_surface([entry])}, None, outcome)
    assert len(hits.get("presence", [])) == 1, "PTRACE_TRACEME 自占须独立计入"


# ── 2.1.6 R5：3.2.3 sensitive_keys 复合形态（rev8 队列③，test-plan §1 R5 裁决细规则）──
# 真值背景：2.1.5/B3 词边界改造（\b）出清 phone⊂phoneModel、cookie⊂
# network_cookie_monitor 子串假阳，同时暴露召回缺口——复合键（phone_number/
# phoneNumber 等）不再被裸词兜住。R5 = 26 条基底**原样保留**上补复合键
# （子项3；裸词 phone/cookie/token 继续服役 3.7.1 判据），非删裸词。
# 清单作者化 = JR/T 0171-2020 C2/C3 类目引用 + 作者裁决（计划 §1 R5 细规则
# = 唯一依据；生成流程 = 词干×连接×后缀机械生成→人工裁剪→枚举固化入 pack，
# 运行时不生成）。总原则：新加词干以具体敏感标识入，不立裸泛词。

def _sp_file_with_key(key: str) -> dict:
    """合成等价物：同一文件 risk_api × 敏感键（合取形态，_absence 联结规则）。"""
    return {
        "getSharedPreferences(": [
            {"loc": "smali/com/example/app/Prefs.smali:20", "ownership": "unknown", "domain": "ref"}],
        key: [
            {"loc": "smali/com/example/app/Prefs.smali:22", "ownership": "unknown", "domain": "string"}],
    }


def test_sensitive_keys_compound_forms(pack):
    """R5（修复前必须红）：复合键须独立入判据——\b 后裸词 phone/mobile 不再
    兜住 phone_number/phoneNumber/mobile_number（2.1.5 召回缺口，A2 独立取证实锤）。"""
    from ampkit_static.baseline.detectors import _absence
    record = pack.record("3.2.3")
    for key in ("phone_number", "phoneNumber", "mobile_number"):
        hits = _absence(record, {"smali": _smali_surface_with(_sp_file_with_key(key))},
                        None, None).get("absence", [])
        assert hits, (
            f"复合键 {key!r} 未入 sensitive_keys = 2.1.5 召回缺口（rev8 队列③；"
            f"清单作者化=JR/T 0171 引用+作者裁决，计划 §1 R5 细规则）")


def test_sensitive_keys_base_26_retained(pack):
    """R5 子项3（绿→保持绿）：26 条基底原样保留——R5 是基底上补复合键，
    非删裸词（裸词继续服役 3.7.1 判据；3.2.3 侧 \b 已防 phoneModel 类假阳）。"""
    base26 = {
        "token", "access_token", "accessToken", "refresh_token", "refreshToken",
        "password", "passwd", "pwd", "secret", "idcard", "id_card", "identity",
        "phone", "mobile", "credential", "session", "sessionId", "cookie",
        "auth", "authorization", "bankcard", "card_no", "cvv", "pin",
        "private_key", "appSecret",
    }
    keys = set(pack.record("3.2.3").detectors["sensitive_keys"])
    assert base26 <= keys, f"基底被删改：{sorted(base26 - keys)}（子项3：原样保留）"


def test_sensitive_keys_bare_generic_words_not_admitted(pack):
    """R5 总原则守护（绿→保持绿）：裸泛词 device/account/userName 不入，
    deviceName 留排除表（watch 在案，runtime 值判定层将来降级）——防未来
    清单扩容回退到裸泛词方向（兜住 deviceModel/deviceInfo/deviceConfig 假阳）。"""
    keys = set(pack.record("3.2.3").detectors["sensitive_keys"])
    for banned in ("device", "account", "userName", "user_name", "deviceName", "device_name"):
        assert banned not in keys, f"裸泛词 {banned!r} 入表违反总原则（计划 §1 R5）"


def test_sensitive_keys_list_author_sourced(pack):
    """R5b（绿→保持绿，守则 §2/C3 同轴）：清单为作者化产生的**通用形态**——
    ① 形态语法闭包：全部为纯标识符 token（A 域 \\b 词边界保护成立；无路径/
    标点形态混入，无子串语义弱防护 token）② 无单样本特征（政采云系字面量
    不得经清单入判定路径，C3 来源断言同轴）③ 复合键均可由词干×后缀语法
    derive（枚举固化，运行时不生成）。"""
    import re as _re
    keys = pack.record("3.2.3").detectors["sensitive_keys"]
    ident = _re.compile(r"[A-Za-z][A-Za-z0-9_]*")
    for key in keys:
        assert ident.fullmatch(key), f"非纯标识符 token（\\b 防线不成立）：{key!r}"
        lowered = key.lower()
        for feature in ("zcy", "gpcclient", "zhelibao", "reimburse", "480", "303"):
            assert feature not in lowered, f"键含单样本特征 {feature!r}：{key!r}（C3 同轴）"
    # ③ 词干×后缀语法闭包：复合键 = 已裁决词干 + 已裁决后缀（或词干形态变体）
    stems = {"phone", "mobile", "imei", "imsi", "oaid", "serial",
             "device", "token", "bank", "account", "real", "name",
             # 基底自带词干（26 条内的复合形态）
             "access", "refresh", "id", "card", "session", "private", "app"}
    suffixes = {"number", "no", "num", "code", "id", "value", "key",
                "token", "card", "name", "secret", "id"}
    for key in keys:
        parts = [p for p in _re.split(r"[_]+", key.lower()) if p]
        if len(parts) == 1:
            continue  # 裸词/直连形态：camel 拆分成本高，靠 ①② + 人工裁剪记录兜底
        assert parts[0] in stems or parts[-1] in suffixes, (
            f"复合键 {key!r} 不可由裁决词干×后缀语法 derive（防清单私扩容）")


# ── rev9 R1：3.1.8/3.1.9 API×值域合取（test-plan-rev9-narrow-read.md §2）──────
# 真值背景：10-08 三 App 假安全报障（job 99062d/c65d6a/5ae8f6）——first_party
# hits=0，「安全」全由三方 SDK 日常词命中支撑（umeng Build.MODEL / sentry
# File.exists / 'unknown'/'sdk'/'which'/'eng' 字面量 any-match）。
# 窄读判据（OPS-1 拍板 2026-10-09）：值域词（build_values/binaries/commands/
# build_type_values_flagged/system_properties 的日常词）撤出独立匹配，须同文件
# 判据 API 命中（build_fields / su_paths·root_packages·apis）合取；
# 高特异性清单（emulator_files/su_paths/root_packages）保持独立计入
# （§11.4 通则强证据第 2 条——撤的是值域词不是高特异性清单）。
# 字面量全部取自 pack 真实判据清单（红必须来自过宽缺陷，不是测试写错）。

DAILY_VALUE_318 = {  # 三 App 假安全活体形态的合成等价物：孤立 'sdk' 值，无同文件 Build API
    "sdk": [
        {"loc": "smali/com/umeng/analytics/AnalyticsConfig.smali:88",
         "ownership": "third_party:umeng", "domain": "string"}],
    "unknown": [
        {"loc": "smali/com/alibaba/sdk/baichuan/TradeConfig.smali:12",
         "ownership": "third_party:alibaba", "domain": "string"}],
}
CONJUNCTION_318 = {  # 合取正对照：同文件 Build.MODEL API 读 × 'sdk' 值 = 模拟器检测形态
    "Build.MODEL": [
        {"loc": "smali/com/example/app/EmuCheck.smali:30",
         "ownership": "unknown", "domain": "ref"}],
    "sdk": [
        {"loc": "smali/com/example/app/EmuCheck.smali:42",
         "ownership": "unknown", "domain": "string"}],
}
HIGH_SPECIFICITY_318 = {  # 高特异性独立计入正对照：/dev/qemu_pipe 无 API 也计
    "/dev/qemu_pipe": [
        {"loc": "smali/com/example/app/EmuCheck.smali:55",
         "ownership": "unknown", "domain": "string"}],
}
DAILY_VALUE_319 = {  # 孤立命令词（'which su'），无同文件 exec/exists API
    "which su": [
        {"loc": "smali/com/bytedance/bdp/tools/DeviceUtil.smali:210",
         "ownership": "third_party:bytedance", "domain": "string"}],
    "id": [
        {"loc": "smali/io/sentry/environment/SentryEnvironment.smali:77",
         "ownership": "third_party:sentry", "domain": "string"}],
}
HIGH_SPECIFICITY_319 = {  # su_paths 高特异性：独立计入（§11.4 强证据）
    "/system/xbin/su": [
        {"loc": "smali/com/example/app/RootCheck.smali:20",
         "ownership": "unknown", "domain": "string"}],
}


def test_rev9_r1_isolated_daily_values_excluded(pack):
    """rev9-R1（修复前必须红）：孤立值域词（'sdk'/'unknown'，无同文件
    Build API）不得垫 3.1.8 的「安全」——三 App 假安全活体形态。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.8")
    outcome = DetectorOutcome(record_id="3.1.8")
    hits = _presence(record, {"smali": _smali_surface_with(DAILY_VALUE_318)}, None, outcome)
    assert hits.get("presence", []) == [], (
        "孤立日常词计入 3.1.8 = 假安全方向（10-08 三 App 报障根因①②）")


def test_rev9_r1_isolated_commands_excluded_319(pack):
    """rev9-R1（修复前必须红）：孤立命令词（'which su'/'id'，无同文件
    su 路径/root 包/API）不得垫 3.1.9 的「安全」。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.9")
    outcome = DetectorOutcome(record_id="3.1.9")
    hits = _presence(record, {"smali": _smali_surface_with(DAILY_VALUE_319)}, None, outcome)
    assert hits.get("presence", []) == [], (
        "孤立命令词计入 3.1.9 = 假安全方向（10-08 三 App 报障根因①②）")


def test_rev9_r1_conjunction_counts(pack):
    """rev9-R1 正对照（防空洞化，修复前后都绿）：同文件 Build.MODEL API
    × 'sdk' 值 = 模拟器检测形态，必须计。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.8")
    outcome = DetectorOutcome(record_id="3.1.8")
    hits = _presence(record, {"smali": _smali_surface_with(CONJUNCTION_318)}, None, outcome)
    assert len(hits.get("presence", [])) >= 1, "合取形态必须计入（窄读≠全滤）"


def test_rev9_r1b_high_specificity_still_independent(pack):
    """rev9-R1b（红绿基线定形态）：高特异性清单（emulator_files/su_paths）
    保持独立计入——§11.4 通则强证据第 2 条。若实现一刀切合取会误杀真
    防护（A2 3.1.9 libtiny_magic su 检测表 = 高特异性命中，无 API 侧）。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    for rid, corpus in (("3.1.8", HIGH_SPECIFICITY_318),
                        ("3.1.9", HIGH_SPECIFICITY_319)):
        record = pack.record(rid)
        outcome = DetectorOutcome(record_id=rid)
        hits = _presence(record, {"smali": _smali_surface_with(corpus)}, None, outcome)
        assert len(hits.get("presence", [])) >= 1, (
            f"{rid} 高特异性清单独立计入被破坏 = 窄过头（A2 真防护误杀风险）")


def test_rev9_r1_exclusions_in_notes(pack):
    """rev9-R5 同型（never silent）：被合取排除的值域词命中落 notes。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.8")
    outcome = DetectorOutcome(record_id="3.1.8")
    _presence(record, {"smali": _smali_surface_with(DAILY_VALUE_318)}, None, outcome)
    joined = "\n".join(outcome.notes)
    assert "值域" in joined or "合取" in joined, "排除项必须落 notes（never silent）"


# ── rev9 R2/R3：3.1.4 窄读（test-plan-rev9-narrow-read.md §2）──────────────────
# 真值锚：A2 3.1.4 = 安全 由 com.baidu.mshield 的 Debug.isDebuggerConnected
# ref 撑（2.1.4 归属不过滤拍板照计）——强检测 API 单命中是真防护，不得被
# 合取误杀（双向红线）。孤立值域词（'eng'/'userdebug'/'ro.debuggable'）排除。

STRONG_DEBUG_API_314 = {  # A2 真值锚的合成等价物：mshield isDebuggerConnected 单 API ref
    "Debug.isDebuggerConnected": [
        {"loc": "smali/com/baidu/mshield/MsConfig.smali:120",
         "ownership": "third_party:baidu", "domain": "ref"}],
}
ISOLATED_VALUE_314 = {  # 孤立值域词：无同文件 API（三方日常串）
    "eng": [
        {"loc": "smali/com/alibaba/sdk/utils/Config.smali:33",
         "ownership": "third_party:alibaba", "domain": "string"}],
    "ro.debuggable": [
        {"loc": "smali/io/sentry/android/core/Util.smali:201",
         "ownership": "third_party:sentry", "domain": "string"}],
}
JDWP_NOISE_314 = {  # jdwp 通用词孤立命中（Thread.getAllStackTraces 是崩溃库常态 API）
    "Thread.getAllStackTraces": [
        {"loc": "smali/com/xiaomi/crash/CrashHandler.smali:88",
         "ownership": "third_party:xiaomi", "domain": "ref"}],
}
NATIVE_TRACERPID_314 = {  # R3：TracerPid 意图信号（3.1.6 同款判据）
    "TracerPid": [
        {"loc": "smali/com/example/app/AntiDebug.smali:10",
         "ownership": "unknown", "domain": "string"}],
}
NATIVE_PROCSTATUS_ONLY_314 = {  # R3：/proc/self/status 通用内省串（无意图信号）
    "/proc/self/status": [
        {"loc": "smali/com/tencent/bugly/CrashReport.smali:55",
         "ownership": "third_party:tencent", "domain": "string"}],
}


def test_rev9_r2_strong_debug_api_counts_alone(pack):
    """rev9-R2（A2 真值锚，修复前必须红）：Debug.isDebuggerConnected 单 API
    ref = 强检测意图（显式调试器检测语义），独立计入——合取不得误杀
    mshield 真防护（E2E-02' 双向红线）。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.4")
    outcome = DetectorOutcome(record_id="3.1.4")
    hits = _presence(record, {"smali": _smali_surface_with(STRONG_DEBUG_API_314)}, None, outcome)
    assert len(hits.get("presence", [])) >= 1, (
        "强检测 API 单命中被合取排除 = 窄过头（A2 3.1.4 mshield 真防护误杀）")


def test_rev9_r2_isolated_values_excluded_314(pack):
    """rev9-R2（修复前状态视 R2-a 实现而定）：孤立 'eng'/'ro.debuggable'
    无同文件 API → 排除（notes 声明）。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.4")
    outcome = DetectorOutcome(record_id="3.1.4")
    hits = _presence(record, {"smali": _smali_surface_with(ISOLATED_VALUE_314)}, None, outcome)
    assert hits.get("presence", []) == [], "孤立值域词计入 3.1.4 = 假安全方向"


def test_rev9_r2_jdwp_generic_thread_api_needs_conjunction(pack):
    """rev9-R2：jdwp_thread_detection 的 Thread.getAllStackTraces 是崩溃/
    监控库常态 API（泛），孤立命中不算调试检测——须同文件强检测 API
    或 JDWP 标识合取。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.4")
    outcome = DetectorOutcome(record_id="3.1.4")
    hits = _presence(record, {"smali": _smali_surface_with(JDWP_NOISE_314)}, None, outcome)
    assert hits.get("presence", []) == [], (
        "Thread.getAllStackTraces 孤立命中计入 3.1.4 = 三方崩溃库垫假安全")


def test_rev9_r3_tracerpid_counts_procstatus_alone_does_not(pack):
    """rev9-R3（计划 §0：native_side 沿用 3.1.6 意图判据）：TracerPid =
    意图信号（计入）；/proc/self/status = 通用内省串（无 TracerPid/JDWP
    合取不计，崩溃库常态——3.1.6 拍板同款）。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.1.4")
    outcome = DetectorOutcome(record_id="3.1.4")
    hits = _presence(record, {"smali": _smali_surface_with(NATIVE_TRACERPID_314)}, None, outcome)
    assert len(hits.get("presence", [])) >= 1, "TracerPid 意图信号必须计入 3.1.4"

    outcome2 = DetectorOutcome(record_id="3.1.4")
    hits2 = _presence(record, {"smali": _smali_surface_with(NATIVE_PROCSTATUS_ONLY_314)},
                      None, outcome2)
    assert hits2.get("presence", []) == [], (
        "/proc/self/status 孤立串计入 3.1.4 = 崩溃库常态垫假安全（3.1.6 同款判据）")


def test_rev9_r4_a2_true_protection_survives_matrix(pack, apk, tmp_path):
    """rev9-R4（A2 真值锚矩阵层复证）：mshield 强检测 API + libtiny_magic
    su 检测表形态 → 3.1.4/3.1.9 仍判「安全」——窄读不得误杀真防护
    （双向红线，E2E-02' 的合成语料前置）。"""
    from ampkit_static.baseline.detectors import detect
    from ampkit_static.baseline.matrix import evaluate_all
    from ampkit_static.baseline.context import SampleContext, ScanCacheProbe, Toolchain
    from ampkit_static.flutter.flutter_detect import FlutterTarget

    ctx = SampleContext(
        apk=apk, apk_sha256="0" * 64, tools=Toolchain(paths={}, versions={}),
        flutter=FlutterTarget(is_flutter=True, is_aot=True, snapshot_flags={}),
        scan_cache=ScanCacheProbe.missing(), workdir=tmp_path)
    surfaces = {"smali": _smali_surface_with({
        # A2 3.1.4 真值锚：mshield isDebuggerConnected 单 API ref
        "Debug.isDebuggerConnected": [
            {"loc": "smali/com/baidu/mshield/MsConfig.smali:120",
             "ownership": "third_party:baidu", "domain": "ref"}],
        # A2 3.1.9 真值锚：libtiny_magic su 检测表（N20/N23，高特异性）
        "/system/xbin/su": [
            {"loc": "smali/baidu/mshield/tiny_magic.smali:3957",
             "ownership": "third_party:baidu", "domain": "string"}],
        # A2 3.1.8：模拟器检测形态（Build API × 值域合取）
        "Build.FINGERPRINT": [
            {"loc": "smali/com/example/app/EmuCheck.smali:20",
             "ownership": "unknown", "domain": "ref"}],
        "generic": [
            {"loc": "smali/com/example/app/EmuCheck.smali:35",
             "ownership": "unknown", "domain": "string"}],
    })}
    outcomes = {r.item_id: detect(r, surfaces, ctx) for r in pack.records}
    result = evaluate_all(pack, surfaces, outcomes, ctx)
    for rid in ("3.1.4", "3.1.8", "3.1.9"):
        row = next(i for i in result.items if i.record_id == rid)
        assert row.tier == "covered" and row.result == "安全", (
            f"{rid} 真防护被窄读误杀：tier={row.tier} result={row.result}（A2 双向红线）")


def test_rev9_r6_other_records_untouched(pack, apk, tmp_path):
    """rev9-R6：窄读只挂 3.1.4/3.1.8/3.1.9——default 分支记录语义不变。
    3.2.3（hit_is_risk，走 `_presence` default any-match）的敏感键孤立
    命中照产 absence-Hit（孤立字面量不计入的只应是三个窄读记录）。"""
    from ampkit_static.baseline.detectors import DetectorOutcome, _presence
    record = pack.record("3.2.3")
    outcome = DetectorOutcome(record_id="3.2.3")
    corpus = {"token": [
        {"loc": "smali/com/x/App.smali:5", "ownership": "unknown", "domain": "string"}]}
    hits = _presence(record, {"smali": _smali_surface_with(corpus)}, None, outcome)
    assert len(hits.get("presence", [])) >= 1, (
        "default 分支记录的孤立字面量命中消失 = 窄读外溢（R6 零扰动红线被破坏）")
