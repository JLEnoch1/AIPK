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
