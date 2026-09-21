"""R11 CI guard: baseline-pack.json ↔ requirements doc ↔ CLAUDE.md consistency.

Prevents the pack↔doc↔CLAUDE.md drift that DEC-035 corrected (G1). The pack is
the structured source of truth for the 合规轨; this test pins the audited
invariants so a stale regen or a doc decision that isn't propagated to the pack
fails CI instead of silently shipping.

Run: pytest tests/test_baseline_pack_doc_sync.py -v
"""
from __future__ import annotations

import json
import re
from pathlib import Path

import pytest

REPO = Path(__file__).resolve().parents[1]
PACK = REPO / "baseline-pack.json"
DOC = REPO / "12_baseline_compliance_requirements.md"
CLAUDE = REPO / "CLAUDE.md"

EXPECTED_HIT_IS_SAFE = [
    "3.1.1", "3.1.2", "3.1.3", "3.1.4", "3.1.5",
    "3.1.6", "3.1.8", "3.1.9", "3.2.2",
]  # 9 条 (A13: 3.2.3 = hit_is_risk, dropped)
STALE_ITEM_IDS = {"3.1.2a", "3.1.2b", "3.7.1a", "3.7.1b"}  # A12 merged
EXPECTED_VERDICT_SCALE = {"covered", "未检测", "proxy", "not_applicable", "floor"}


@pytest.fixture(scope="module")
def pack():
    assert PACK.exists(), f"{PACK} missing"
    return json.loads(PACK.read_text(encoding="utf-8"))


@pytest.fixture(scope="module")
def items(pack):
    return {it["id"]: it for it in pack["items"]}


# ── pack: counts & structure ─────────────────────────────────────────

def test_pack_record_count_37(pack):
    assert pack["counts"]["record_count"] == 37
    assert len(pack["items"]) == 37


def test_pack_no_stale_split_ids(items):
    assert not (STALE_ITEM_IDS & set(items)), (
        f"stale a/b split records present: {STALE_ITEM_IDS & set(items)}"
    )


def test_pack_no_aggregation_key(pack):
    """A12: a/b splits removed ⇒ no record-level aggregation block."""
    assert "aggregation" not in pack, "aggregation block should be removed (A12)"


def test_pack_no_field_level_polarity(pack):
    """A14: polarity is record-level, not field-level."""
    assert "polarity_is_field_level" not in pack, (
        "polarity_is_field_level should be removed (A14)"
    )


# ── pack: verdict scale (A10: partial → 未检测) ───────────────────────

def test_pack_verdict_scale_no_partial(pack):
    assert "partial" not in pack["verdict_scale"], (
        "partial 档 should be removed (A10); merged into 未检测"
    )
    assert set(pack["verdict_scale"].keys()) == EXPECTED_VERDICT_SCALE


# ── pack: polarity (A13 余: 9 hit_is_safe; 3.2.3 = hit_is_risk) ────────

def test_pack_hit_is_safe_records_9(pack):
    assert pack["hit_is_safe_records"] == EXPECTED_HIT_IS_SAFE
    assert len(pack["hit_is_safe_records"]) == 9
    assert "3.2.3" not in pack["hit_is_safe_records"]


def test_pack_323_polarity_hit_is_risk(items):
    """A13: 3.2.3 = hit_is_risk (默安缺陷口径: 无敏感数据→安全)."""
    assert items["3.2.3"]["polarity"] == "hit_is_risk"


def test_pack_312_single_record_polarity(items):
    """A14: 3.1.2 single record, hit_is_safe (3.1.2b cut)."""
    assert items["3.1.2"]["polarity"] == "hit_is_safe"
    assert items["3.1.2"]["judgment_basis"] == "presence"


def test_pack_371_two_detectors(items):
    """A12: 3.7.1 merged, two detectors (config + artifact), both hit_is_risk."""
    it = items["3.7.1"]
    assert it["polarity"] == "hit_is_risk"
    assert "config" in it["judgment_basis"] and "artifact" in it["judgment_basis"]
    dets = it.get("detectors", {})
    assert {"config_debuggable", "artifact_sensitive_log"} <= set(dets.keys())


# ── pack: per-item audit outcomes ─────────────────────────────────────

def test_pack_344_345_floor(items):
    """D5: 3.4.4/3.4.5 structural → floor (需 drozer)."""
    for iid in ("3.4.4", "3.4.5"):
        assert items[iid]["tier"] == "floor", f"{iid} should be floor (D5)"
        assert items[iid]["judgment_basis"] == "floor"


def test_pack_357_pattern_not_classify(items):
    """C2: 3.5.7 taint+pattern (砍 LLM classify)."""
    jb = items["3.5.7"]["judgment_basis"]
    assert "pattern" in jb and "classify" not in jb, (
        f"3.5.7 should be taint+pattern, got {jb}"
    )


def test_pack_374_pattern_not_classify(items):
    """C2: 3.7.4 artifact+pattern."""
    jb = items["3.7.4"]["judgment_basis"]
    assert "pattern" in jb and "classify" not in jb


def test_pack_331_crypto_scope(items):
    """C1: 3.3.1 = crypto 密钥窄口径; V1 appSecret → 漏洞清单."""
    intent = items["3.3.1"]["intent"]
    assert "crypto" in intent or "加密密钥" in intent, (
        f"3.3.1 intent should be crypto-scoped, got: {intent[:60]}"
    )


def test_pack_375_method_variant_non_flutter(items):
    """C3/D3: 3.7.5 has non-Flutter covered branch."""
    mv = items["3.7.5"].get("method_variant", {})
    assert "flutter" in mv and "non_flutter" in mv


def test_pack_no_apkid_surface(pack):
    """B3: APKiD surface removed."""
    assert not any(s.get("id") == "apkid" for s in pack["evidence_surfaces"])


def test_pack_356_private_key_check(items):
    """C4: 3.5.6 has python private-key check (openssl removed)."""
    dets = items["3.5.6"].get("detectors", {})
    assert any("private_key" in k.lower() for k in dets), (
        "3.5.6 should have private_key_check detector (C4)"
    )


def test_pack_degradations_no_stale_refs(pack):
    """A12: degradations reference 3.1.2/3.7.1, not 3.1.2a/3.7.1b."""
    for gname, g in pack["degradations"].items():
        for r in g.get("degraded_records", []):
            assert not r.startswith("3.1.2a") and not r.startswith("3.7.1b"), (
                f"{gname} has stale ref {r}"
            )


# ── doc-side: hard-stale patterns must be absent ──────────────────────

def test_doc_no_field_level_polarity_title():
    """§3.4 title changed from 字段级 to 记录级 (A14)."""
    text = DOC.read_text(encoding="utf-8")
    assert "字段级而非项级" not in text, "§3.4 title still says 字段级而非项级"
    assert "polarity 必须是字段级" not in text, "stale 'polarity 必须是字段级' present"


def test_doc_states_37_records():
    text = DOC.read_text(encoding="utf-8")
    assert "37 条记录" in text or "37 条记录 = 对外 37 项" in text


# ── CLAUDE.md sync ────────────────────────────────────────────────────

def test_claude_md_no_stale_counts():
    """CLAUDE.md DEC-034/两轨/极性 synced to audit (R11)."""
    text = CLAUDE.read_text(encoding="utf-8")
    assert "7 项是 `polarity: hit_is_safe`" not in text
    assert "39 条记录，对外聚合为 37 项" not in text
    assert "covered/partial/proxy/not_applicable/floor" not in text, (
        "CLAUDE.md still lists partial in verdict scale"
    )
    assert "9 项是 `polarity: hit_is_safe`" in text


# ── A17/A18: ground_truth semantics (2026-09-17 语义审计) ──────────────
# 真值 = findings 裸观察 × A1 scope × §6.6 归属 × §6.7 合成。初版 pack 直接搬
# 裸观察导致 3.3.1/3.3.2/3.5.5/3.7.1/3.5.6 五条真值与口径决策打架——以下守护
# 把合成结果钉死，防止从 findings 反向回填（R11 语义层，补 IT-16 盲区）。

GT_KINDS = {"verdict", "open", "negative_assertion", "methodology_reference"}
VERDICT_EXPECTED = {"安全", "风险", "不适用"}


def _gt(items, iid):
    return items[iid].get("ground_truth") or []


def _verdicts(items, iid):
    return [e for e in _gt(items, iid) if e.get("kind") == "verdict"]


def test_pack_gt_entries_have_valid_kind(items):
    for iid, it in items.items():
        for e in it.get("ground_truth") or []:
            assert e.get("kind") in GT_KINDS, f"{iid}: entry missing/invalid kind"


def test_pack_gt_one_verdict_per_record(items):
    """§6.7: 记录级单值 verdict——初版 3.7.1 存两条矛盾 expected 的教训。"""
    for iid, it in items.items():
        vs = _verdicts(items, iid)
        assert len(vs) <= 1, f"{iid}: {len(vs)} verdict entries (need record-level single value)"
        for e in vs:
            assert e["expected"] in VERDICT_EXPECTED, f"{iid}: bad verdict {e['expected']!r}"


def test_pack_gt_ledger_matches_entries(pack, items):
    """counts.ground_truth_ledger = 唯一机器可消费账本，必须与实物一致（R4）。"""
    from collections import Counter
    led = pack["counts"]["ground_truth_ledger"]
    kinds = Counter(e["kind"] for it in items.values() for e in (it.get("ground_truth") or []))
    records = sum(1 for it in items.values() if it.get("ground_truth"))
    assert led["records_with_ground_truth"] == records == 14
    assert led["verdict_entries"] == kinds["verdict"] == 10
    assert led["open_entries"] == kinds["open"] == 2
    assert led["negative_assertion_entries"] == kinds["negative_assertion"] == 2
    assert led["methodology_reference_entries"] == kinds["methodology_reference"] == 1
    assert led["total_entries"] == sum(kinds.values()) == 15


def test_pack_331_crypto_caliber_not_appsecret(items):
    """A1/E9: 3.3.1 = crypto caliber；V1 appSecret → 漏洞清单第②章，非本行真值。"""
    vs = _verdicts(items, "3.3.1")
    assert len(vs) == 1 and vs[0]["expected"] == "安全"
    assert "crypto" in vs[0].get("caliber", "") or "加密密钥" in vs[0].get("caliber", "")
    assert "漏洞清单" in vs[0]["evidence_ref"] + vs[0].get("note", "")
    first_hand = items["3.3.1"]["moan_reference"].get("first_hand", "")
    assert "假阴性" not in first_hand, "初版「默安假阴性」口径已撤（A1：scope 内成立）"


def test_pack_332_355_risk_annotated_not_filtered(items):
    """§6.6: 归属标注而非过滤——初版「安全(一方)/安全(死代码)」是被撤回的过度纠正。"""
    for iid in ("3.3.2", "3.5.5"):
        vs = _verdicts(items, iid)
        assert len(vs) == 1 and vs[0]["expected"] == "风险", (
            f"{iid}: verdict must be 风险 (§6.6 标注不过滤; 撤过度纠正 §1.1)"
        )
        first_hand = items[iid]["moan_reference"].get("first_hand", "")
        assert "假阳性" not in first_hand, f"{iid}: 初版「默安假阳性」口径已撤"
    # U5 负向断言保留在 3.3.2 内（ru4.smali 归属未定，不阻塞风险判定）
    assert any(e.get("kind") == "negative_assertion" for e in _gt(items, "3.3.2"))


def test_pack_371_open_after_pub_withdrawal(items):
    """rev6：3.7.1 撤出 pub 判据 → ground_truth 由 verdict(风险) 改 **open**。

    内网 pub 镜像内容不作为产品判据（用户拍板，DEC-034 口径变更）。撤掉 pub 层后
    `artifact_sensitive_log` 失去唯一数据源，`config_debuggable` 单层的「安全」
    不足以闭环 → open（§1.1、完成标准4）。§6.7 记录内非对称合成本身不变。

    锁三条红线：
      1. **能力净减必须写在条目里** —— 不得静默降级（默安此项假阴性的纠正能力
         随之失去，这是取舍不是修复，必须可追溯）；
      2. **恢复路径必须写明** —— 余下三层均不依赖内网，否则 open 会变成永久失能；
      3. **条目内不得残留内网包名/源码路径** —— 本 rev 的清理目标。
    """
    gt = _gt(items, "3.7.1")
    assert len(gt) == 1 and gt[0]["kind"] == "open"
    assert "未定" in gt[0]["expected"]
    blob = json.dumps(gt[0], ensure_ascii=False) + "\n" + items["3.7.1"]["notes"]
    assert "rev6" in blob, "撤回必须标注 rev，否则日后看不出这是口径变更还是漏判"
    assert "净减" in blob, "能力净减必须显式认领，不得静默"
    assert "不依赖内网" in blob, "必须写明恢复路径（余下三层），否则 open = 永久失能"
    for banned in ("flutter_official_webview", "gpc_get_login_info", "pub.cai-inc.com"):
        assert banned not in blob, f"内网内容残留：{banned}"
    # 撤 pub 后 3.7.1 不得再声明该面（否则 gate A 白要求一个不产证据的面）
    assert "pub_deps" not in items["3.7.1"]["evidence_surfaces"]
    smi = items["3.7.1"]["detectors"]["artifact_sensitive_log"]["scope_must_include"]
    assert len(smi) == 3 and not any(s.startswith("pub_deps") for s in smi)


def test_pack_356_open_not_risk(items):
    """§1.1/§6.1: .cer = 华为 CBG 公钥根 CA = safe artifact；私钥面未闭环 → 未定。"""
    gt = _gt(items, "3.5.6")
    assert len(gt) == 1 and gt[0]["kind"] == "open"
    assert "未定" in gt[0]["expected"]
    blob = json.dumps(gt[0], ensure_ascii=False)
    assert "公钥" in blob, "必须记录 .cer = 公钥证书（不触发风险结论）"
    assert "农业银行" not in blob, "初版误标农业银行；openssl 闭环 = 华为 CBG Root CA（§6.1）"
    assert "假阴性" not in items["3.5.6"]["moan_reference"].get("first_hand", "")


def test_pack_375_polarity_hit_is_risk(items):
    """A18/D21: 非 Flutter covered 分支需极性；命中 = 存在未保护 native 库。"""
    it = items["3.7.5"]
    assert it["polarity"] == "hit_is_risk"
    nf = (it.get("method_variant") or {}).get("non_flutter", "")
    assert "hit_is_risk" in nf and "__stack_chk_fail" in nf


def test_pack_polarity_null_list_7(items):
    """A18: null = 3.1.7 proxy + 3.4.4/3.4.5 + 3.6.1~3.6.4 floor（初版漏 3.4.4/3.4.5，3.7.5 移出）。"""
    nulls = {iid for iid, it in items.items() if it.get("polarity") is None}
    assert nulls == {"3.1.7", "3.4.4", "3.4.5", "3.6.1", "3.6.2", "3.6.3", "3.6.4"}


def test_pack_moan_error_rate_not_stale_58(pack):
    """§1.1: 初版「7 错/58%」含 2 项过度纠正，已撤 → 3 实错（25%）。"""
    gtf = pack["ground_truth_fixture"]
    rate = gtf["primary_sample"]["moan_error_rate"]
    assert "58%" not in rate and "25%" in rate
    assert "58%" not in gtf["policy"]


def test_doc_states_gt_ledger():
    """A17: doc §5.6/§9.3/§10.2 与 pack 账本对齐（14 记录 15 条真值）。"""
    text = DOC.read_text(encoding="utf-8")
    assert "ground_truth_ledger" in text, "doc must reference the machine-consumable ledger"
    assert "14 条记录含 15 条真值" in text
    assert "16 条记录含 17 条真值" not in text, "stale pre-A17 snapshot count"
