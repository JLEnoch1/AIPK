"""UT-16 / IT-10：not_applicable 与既有 verdict 链共存（§7.3 防回归保险）。

数据流走向显式声明（IT-10 要求，AD-6）：baseline 的 37 行矩阵**不流经**
union_aggregator / evidence_chain —— 五档值域与 6 级 verdict「并行且不互通」
（§3.2）。本文件测的是 §7.3 强制的共享模块最小改动：not_applicable 作为
special verdict（与 inconclusive 同级，不参与 max 归并，R3），保证未来任何
baseline fact 进入共享链时不破坏 dedup 语义。UT-16b 锁死改动最小性（A6）。
"""
from __future__ import annotations

import zipfile
from pathlib import Path

import pytest

from ampkit_static import evidence_chain, union_aggregator
from ampkit_static.report_admission import VERDICT_ZH, verdict_zh
from ampkit_static.union_aggregator import union_merge


def _finding(verdict: str, *, scenario="android.test", line=10,
             engine="semgrep", **extra) -> dict:
    # location 结构对齐 _location_key 的真实读取路径（location.file/line），
    # 保证同位置 finding 进同一 dedup 组
    base = {
        "scenario_id": scenario,
        "location": {"file": "src/A.java", "line": line},
        "verdict": verdict,
        "engines": [engine],
        "evidence_level": "static_pattern",
        "evidence_refs": [],
    }
    base.update(extra)
    return base


# ── UT-16a：special verdict 不压真实 finding、自身不被吞 ─────────────────────

def test_not_applicable_does_not_override_real_finding():
    merged = union_merge([
        _finding("not_applicable", engine="baseline"),
        _finding("actionable_static"),
    ])
    assert len(merged) == 1
    assert merged[0]["verdict"] == "actionable_static"


def test_real_finding_wins_regardless_of_input_order():
    for order in (["needs_review", "not_applicable"], ["not_applicable", "needs_review"]):
        merged = union_merge([_finding(v) for v in order])
        assert merged[0]["verdict"] == "needs_review"


def test_not_applicable_only_group_is_not_swallowed():
    """全组只有 not_applicable → 保持 not_applicable（不被默认 rank 吞成别的档）。"""
    merged = union_merge([_finding("not_applicable")])
    assert merged[0]["verdict"] == "not_applicable"


def test_it10_mixed_chain_proven_wins():
    """IT-10：proven + not_applicable + inconclusive 混合 → proven 代表组。"""
    merged = union_merge([
        _finding("inconclusive"),
        _finding("not_applicable"),
        _finding("proven"),
    ])
    assert len(merged) == 1
    assert merged[0]["verdict"] == "proven"


def test_inconclusive_legacy_behavior_unchanged():
    """A6 回归保险：既有 inconclusive 语义一字未动（原测试形态复刻）。"""
    merged = union_merge([
        _finding("inconclusive"),
        _finding("actionable_static"),
    ])
    assert merged[0]["verdict"] == "actionable_static"


# ── UT-16b：改动最小性（A6 审计）─────────────────────────────────────────────

def test_verdict_order_only_appends_special():
    """VERDICT_ORDER 的前 9 项（not_seen..inconclusive 之前的原序）不动；
    新增项只允许是末尾的 special（inconclusive 之后）。"""
    order = union_aggregator.VERDICT_ORDER
    assert order[:9] == [
        "not_seen", "info", "fact", "heuristic_only", "needs_review",
        "actionable_static", "suppressed", "proven", "inconclusive",
    ]
    assert order[9:] == ["not_applicable"]           # 唯一新增，且是 special 位
    assert union_aggregator.SPECIAL_VERDICTS == {"inconclusive", "not_applicable"}


def test_evidence_chain_maps_not_applicable_as_special():
    assert evidence_chain.VERDICT_LEVELS["not_applicable"] == -1
    assert evidence_chain.VERDICT_LEVELS["not_applicable"] == \
        evidence_chain.VERDICT_LEVELS["inconclusive"]
    assert evidence_chain.verdict_rank("not_applicable") == -1


# ── UT-16c：report_admission 标签与豁免边界 ──────────────────────────────────

def test_not_applicable_chinese_label_exists():
    assert VERDICT_ZH["not_applicable"] == "不适用"
    assert verdict_zh("not_applicable") == "不适用"


def test_admission_scope_declared_in_docstring():
    """§6.6/§8.3：severity/ownership 门只管漏洞清单章节 —— 声明必须在
    report_admission 模块 docstring（单一事实源），baseline report 引用之。"""
    import ampkit_static.report_admission as ra
    assert "EXEMPT" in (ra.__doc__ or "")
    assert "vulnerability-list chapter only" in (ra.__doc__ or "")


def test_matrix_rows_exempt_chapter2_gated():
    """合规矩阵行 100% 通过（37/37 无过滤，含三方 SDK 命中行带归属标注）；
    章节② 受 severity/ownership 门约束（三方命中被排除出漏洞清单）。"""
    from ampkit_static.baseline.context import SampleContext, ScanCacheProbe, Toolchain
    from ampkit_static.baseline.detectors import Hit
    from ampkit_static.baseline.matrix import (
        TIER_COVERED, TIER_UNTESTED, ItemVerdict, MatrixResult,
    )
    from ampkit_static.baseline.pack import BaselinePack
    from ampkit_static.baseline.report import build_model
    from ampkit_static.flutter.flutter_detect import FlutterTarget

    pack = BaselinePack.load()
    apk = Path(__file__).parent / "fixtures"  # 仅占位路径；build_model 不读 APK
    ctx = SampleContext(
        apk=apk, apk_sha256="0" * 64, tools=Toolchain(paths={}, versions={}),
        flutter=FlutterTarget(is_flutter=False, snapshot_flags={}),
        scan_cache=ScanCacheProbe.missing(), workdir=apk,
    )
    items = []
    for record in pack.records:
        if record.item_id == "3.3.2":
            items.append(ItemVerdict(
                record_id="3.3.2", name=record.name, tier=TIER_COVERED, result="风险",
                judgment_basis="pattern", polarity="hit_is_risk",
                conclusion_direction="positive_hit",
                hits=[Hit(record_id="3.3.2", detector="pattern", surface_id="smali",
                          kind="pattern_literal", location="com/netease/.../ru4.smali:88",
                          evidence_ref="literal='DES'", ownership="third_party:com.netease")],
                ownership_notes=["com/netease/.../ru4.smali:88 归属 third_party:com.netease"
                                 "（整改责任在 SDK 供应商/需升级依赖）"],
            ))
        else:
            items.append(ItemVerdict(
                record_id=record.item_id, name=record.name, tier=TIER_UNTESTED,
                result="未检测", judgment_basis=str(record.raw.get("judgment_basis", "")),
                polarity=record.polarity, conclusion_direction="no_verdict",
            ))
    matrix = MatrixResult(
        apk_sha256="0" * 64, pack_revision=pack.revision, toolchain={},
        items=items,
        counts={TIER_COVERED: 1, TIER_UNTESTED: 36, "proxy": 0,
                "not_applicable": 0, "floor": 0},
        manual_followup_count=0, surface_states={}, degradation_declarations=[],
        vulnerability_feed=[
            Hit(record_id="chapter2", detector="x", surface_id="smali",
                kind="credential_appsecret", location="com/netease/sdk/Cfg.smali",
                evidence_ref="field=appSecret", ownership="third_party:com.netease"),
            Hit(record_id="chapter2", detector="x", surface_id="apk_zip",
                kind="credential_appsecret", location="assets/appBuildConfig.json",
                evidence_ref="field=appSecret", ownership="unknown"),
        ],
    )
    model = build_model(matrix, pack, ctx)
    # 章节①：37/37 无过滤，三方命中行带归属标注（沉默错误的防线）
    assert len(model.matrix_rows) == 37
    row332 = next(r for r in model.matrix_rows if r["编号"] == "3.3.2")
    assert row332["ownership"] and "com.netease" in row332["ownership"][0]
    # 章节②：ownership 门排除三方 SDK 条目，一方/未知保留
    assert len(model.vulnerabilities) == 1
    assert model.vulnerabilities[0]["location"] == "assets/appBuildConfig.json"
