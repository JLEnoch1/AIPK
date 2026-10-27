"""UT-01: baseline/pack.py loader — schema validation, closed enums, fail-fast.

Test plan §3.2 (UT-01a~e) + the loader-side rules from design doc §3.2.
Mutation style: take the real pack, break exactly one thing, assert PackError —
every validation rule must have a failing input that proves it fires.
"""
from __future__ import annotations

import copy
import json
from pathlib import Path

import pytest

from ampkit_static.baseline.pack import (
    DEFAULT_PACK_PATH,
    EXPECTED_PACK_REVISION,
    BaselinePack,
    PackError,
)

REAL_PACK = json.loads(DEFAULT_PACK_PATH.read_text(encoding="utf-8"))


@pytest.fixture()
def pack() -> BaselinePack:
    return BaselinePack.load()


def _load_mutated(tmp_path: Path, mutate) -> BaselinePack:
    config = copy.deepcopy(REAL_PACK)
    mutate(config)
    path = tmp_path / "baseline-pack.json"
    path.write_text(json.dumps(config, ensure_ascii=False), encoding="utf-8")
    return BaselinePack.load(path)


def _mutated_raises(tmp_path: Path, mutate, match: str) -> None:
    with pytest.raises(PackError, match=match):
        _load_mutated(tmp_path, mutate)


# ── UT-01a: real pack loads, 37 records, enums legal ─────────────────────────

def test_loads_37_records_with_required_fields(pack: BaselinePack):
    assert len(pack.records) == 37
    assert pack.counts["record_count"] == 37
    assert pack.counts["reported_item_count"] == 37
    ids = [r.item_id for r in pack.records]
    assert len(set(ids)) == 37
    for record in pack.records:
        assert record.name and record.intent
        assert record.tier in {"covered", "proxy", "not_applicable", "floor"}
        assert record.judgment_bases  # non-empty, all in closed enum (validated at load)
        assert isinstance(record.evidence_surfaces, list)


def test_compound_judgment_basis_splits(pack: BaselinePack):
    """3.7.1 = 'config + artifact'（A12 合一，双 detector）；3.5.7 = 'taint + pattern'。"""
    assert pack.record("3.7.1").judgment_bases == ["config", "artifact"]
    assert pack.record("3.5.7").judgment_bases == ["taint", "pattern"]


def test_phase_gating_and_value_domains(pack: BaselinePack):
    assert len(pack.records_for_phase(1)) == 24   # 期1 = 24 记录（§5.6）
    assert len(pack.records_for_phase(2)) == 27
    assert len(pack.records_for_phase(3)) == 30
    assert len(pack.records_for_phase(4)) == 31
    assert len(pack.surface_specs) == 11          # B3 砍 apkid 后 11 面
    assert set(pack.witness_defs) == {f"W{i}_{n}" for i, n in [
        (1, "dex_unpacked"), (2, "dart_unobfuscated"), (3, "all_abi_parsed"),
        (4, "deps_reachable"), (5, "nsc_resolved"), (6, "scope_enumerated"),
    ]}
    assert set(pack.degradations) == {
        "G1_dart_obfuscated", "G2_packed", "G3_not_flutter",
        "G4_pub_unreachable", "G5_resource_names_obfuscated",
    }


def test_polarity_census_matches_a18(pack: BaselinePack):
    """A18: 9 hit_is_safe + 21 hit_is_risk + 7 null = 37."""
    safe = [r for r in pack.records if r.polarity == "hit_is_safe"]
    risk = [r for r in pack.records if r.polarity == "hit_is_risk"]
    null = [r for r in pack.records if r.polarity is None]
    assert (len(safe), len(risk), len(null)) == (9, 21, 7)
    assert {r.item_id for r in safe} == set(pack.config["hit_is_safe_records"])
    # 3.7.5 = hit_is_risk（A18/D21，非 Flutter 分支消费）
    assert pack.record("3.7.5").polarity == "hit_is_risk"
    # 3.2.3 = hit_is_risk（A13：默安缺陷口径，不在 safe 集）
    assert pack.record("3.2.3").polarity == "hit_is_risk"


def test_ground_truth_ledger_is_recomputable(pack: BaselinePack):
    """A17/D22: 账本 = 唯一机器可消费真值；计数与实物一致（loader 已重算校验）。"""
    ledger = pack.ground_truth_ledger
    gt = pack.ground_truth_records()
    assert ledger["records_with_ground_truth"] == len(gt) == 14
    assert ledger["total_entries"] == sum(len(entries) for _, entries in gt) == 15


# ── UT-01b: 3.1.7 特例可表达（D9）────────────────────────────────────────────

def test_proxy_record_with_none_basis_loads(pack: BaselinePack):
    record = pack.record("3.1.7")
    assert record.judgment_bases == ["none"]
    assert record.polarity is None
    assert record.tier == "proxy"
    assert record.proxy_of == "3.1.7"
    assert record.proxy_strength == "medium"
    # §5.2 报告措辞硬约束的文案在 pack 里
    assert "有效性" in record.report.get("mandatory_disclaimer", "")


# ── UT-01c: 3.3.1 caliber 标注（A1/E9）───────────────────────────────────────

def test_331_ground_truth_carries_crypto_caliber(pack: BaselinePack):
    entries = pack.record("3.3.1").ground_truth
    verdicts = [e for e in entries if e["kind"] == "verdict"]
    assert len(verdicts) == 1
    entry = verdicts[0]
    assert entry["expected"] == "安全"
    assert "加密密钥" in entry["caliber"]
    # V1 appSecret → 漏洞清单第②章，不作 3.3.1 矩阵行真值
    assert "漏洞清单第②章" in entry["evidence_ref"]


# ── UT-01d: 非法 pack 拒绝加载 ───────────────────────────────────────────────

def test_missing_required_key_rejected(tmp_path: Path):
    def mutate(cfg):
        del cfg["items"][0]["tier"]
    _mutated_raises(tmp_path, mutate, "missing required key 'tier'")


def test_floor_records_may_lack_detectors(pack: BaselinePack):
    """3.4.4/3.4.5 只出线索不定案，detectors 缺省合法；其余档位必填。"""
    assert "detectors" not in pack.record("3.4.4").raw
    assert pack.record("3.4.4").detectors == {}
    assert pack.record("3.6.4").detectors  # floor 但有线索清单 → 也合法


def test_covered_record_without_detectors_rejected(tmp_path: Path):
    def mutate(cfg):
        for item in cfg["items"]:
            if item["id"] == "3.7.6":
                del item["detectors"]
    _mutated_raises(tmp_path, mutate, "requires 'detectors'")


def test_illegal_tier_rejected(tmp_path: Path):
    def mutate(cfg):
        cfg["items"][0]["tier"] = "partial"   # A10 砍掉的档位
    _mutated_raises(tmp_path, mutate, "tier 'partial'")


def test_unknown_judgment_basis_rejected(tmp_path: Path):
    def mutate(cfg):
        cfg["items"][0]["judgment_basis"] = "vibes"
    _mutated_raises(tmp_path, mutate, "unknown judgment_basis 'vibes'")


def test_dangling_witness_reference_rejected(tmp_path: Path):
    def mutate(cfg):
        cfg["items"][0]["witness_prereqs_for_negative"] = ["W7_not_a_witness"]
    _mutated_raises(tmp_path, mutate, "dangling witness reference 'W7")


def test_dangling_surface_reference_rejected(tmp_path: Path):
    def mutate(cfg):
        cfg["items"][0]["evidence_surfaces"] = ["apkid"]   # B3 砍掉的面
    _mutated_raises(tmp_path, mutate, "dangling surface reference 'apkid'")


def test_dangling_degradation_reference_rejected(tmp_path: Path):
    def mutate(cfg):
        cfg["items"][0]["degradations"] = ["G9_solar_flare"]
    _mutated_raises(tmp_path, mutate, "dangling degradation reference")


def test_record_count_drift_rejected(tmp_path: Path):
    def mutate(cfg):
        cfg["counts"]["record_count"] = 39    # D17 的旧拆分口径
    _mutated_raises(tmp_path, mutate, "counts drift")


# ── UT-01e: verdict_scale 五档封闭（A10 代码级防线）──────────────────────────

def test_partial_in_verdict_scale_rejected(tmp_path: Path):
    def mutate(cfg):
        cfg["verdict_scale"]["partial"] = "限定范围后可出安全"
    _mutated_raises(tmp_path, mutate, "'partial' was cut")


def test_missing_tier_in_verdict_scale_rejected(tmp_path: Path):
    def mutate(cfg):
        del cfg["verdict_scale"]["not_applicable"]
    _mutated_raises(tmp_path, mutate, "verdict_scale keys")


# ── 其余 loader 规则 ─────────────────────────────────────────────────────────

def test_hit_is_safe_list_drift_rejected(tmp_path: Path):
    def mutate(cfg):
        cfg["hit_is_safe_records"].append("3.2.3")   # A13：3.2.3 = hit_is_risk
    _mutated_raises(tmp_path, mutate, "hit_is_safe_records")


def test_ledger_drift_rejected(tmp_path: Path):
    def mutate(cfg):
        cfg["items"] = [i for i in cfg["items"] if i["id"] != "3.7.6"]  # 删一条带真值的记录
        cfg["counts"]["record_count"] = len(cfg["items"])
        cfg["counts"]["reported_item_count"] = len(cfg["items"])
    # 记录数变了但账本没 regen → A17 防线
    _mutated_raises(tmp_path, mutate, "ground_truth_ledger")


def test_polarity_tier_coupling_rejected(tmp_path: Path):
    def mutate(cfg):
        for item in cfg["items"]:
            if item["id"] == "3.6.1":          # floor 记录
                item["polarity"] = "hit_is_risk"   # A18：floor 必须 null
    _mutated_raises(tmp_path, mutate, "polarity=hit_is_risk but tier=floor")


def test_none_basis_outside_proxy_rejected(tmp_path: Path):
    def mutate(cfg):
        for item in cfg["items"]:
            if item["id"] == "3.7.1":
                item["judgment_basis"] = "none"    # D9：none 只有 3.1.7 形态可用
    _mutated_raises(tmp_path, mutate, "requires tier=proxy")


def test_proxy_without_strength_rejected(tmp_path: Path):
    def mutate(cfg):
        for item in cfg["items"]:
            if item["id"] == "3.1.7":
                item["proxy_strength"] = None
    _mutated_raises(tmp_path, mutate, "proxy tier requires")


def test_illegal_ground_truth_expected_rejected(tmp_path: Path):
    def mutate(cfg):
        for item in cfg["items"]:
            for entry in item.get("ground_truth", []):
                if entry.get("kind") == "verdict":
                    entry["expected"] = "maybe"
                    return
    _mutated_raises(tmp_path, mutate, "not in")


def test_missing_pack_file_raises(tmp_path: Path):
    with pytest.raises(PackError, match="not found"):
        BaselinePack.load(tmp_path / "nope.json")


def test_broken_json_raises(tmp_path: Path):
    path = tmp_path / "baseline-pack.json"
    path.write_text("{not json", encoding="utf-8")
    with pytest.raises(PackError, match="not valid JSON"):
        BaselinePack.load(path)


# ── 代码/pack 握手（2026-09-22 线上 I5 嵌合体事故的加载期防线）───────────────

def test_real_pack_revision_matches_code_expectation():
    """常量与实发 pack 同 commit 递增的机器化钉死：只改一头 → 本测试红。"""
    assert REAL_PACK["pack_revision"] == EXPECTED_PACK_REVISION


def test_pack_revision_mismatch_fails_fast_as_chimera(tmp_path: Path):
    """revision 不匹配 = 部署嵌合体（part1 解包了但进程未重启 / 旧分片被选中），
    必须加载即败且报错自带处置路径 —— 而不是带病进裁决、在 matrix 深层炸出
    天书般的「I5: 3.7.1 hit attributed to non-success surface pub_deps=None」。"""
    def mutate(cfg):
        cfg["pack_revision"] = EXPECTED_PACK_REVISION + 1
    with pytest.raises(PackError, match="嵌合体"):
        _load_mutated(tmp_path, mutate)
    # 反方向（旧 pack + 新代码）同样拦截
    def mutate_down(cfg):
        cfg["pack_revision"] = EXPECTED_PACK_REVISION - 1
    with pytest.raises(PackError, match="runbook"):
        _load_mutated(tmp_path, mutate_down)


# ── BT-UT-03/05（2.1.3 bug 车 R2）：rev7 数据卫生 ────────────────────────────

def test_g4_action_matches_degraded_records(pack: BaselinePack):
    """BT-UT-03：G4 的 action 文本必须与 degraded_records 清单一致 —— rev6 撤了
    3.7.1 出清单却漏改 action（附录 B 自相矛盾，浙里报 c9a7f6 报告实锤）。"""
    g4 = pack.degradations["G4_pub_unreachable"]
    assert "3.7.1" not in g4.degraded_records
    assert "3.7.1" not in g4.action, f"G4 action 仍引用 3.7.1: {g4.action}"


def test_ledger_counts_frozen_at_rev7(pack: BaselinePack):
    """BT-UT-05：rev7 = 数据卫生（账本零变化的机器化钉死）。"""
    ledger = pack.ground_truth_ledger
    assert ledger["records_with_ground_truth"] == 14
    assert ledger["total_entries"] == 15
    assert ledger["verdict_entries"] == 10
    assert ledger["open_entries"] == 2
    assert ledger["negative_assertion_entries"] == 2
    assert ledger["methodology_reference_entries"] == 1
