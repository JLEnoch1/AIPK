"""Adjudication layer — "what conclusion is ADMISSIBLE?" (design §3.5).

The single home of the three core semantics (test plan §1 requires all three
to be assertable here):

* **§6.7 asymmetric rule** — positive hit: one surface suffices; negative
  conclusion ("safe" / "protection missing"): every applicable surface must be
  success and untruncated-in-scope, plus the record's W-prerequisites.
* **§6.8 tri-state** — `not_applicable` surfaces never count against
  completeness (C5: non-Flutter APKs still get a full 37-row report).
* **§3.4 record-level polarity** — `hit_is_safe` (9 records) mirrors the
  conclusion direction; nothing may infer polarity from judgment basis.

Everything the report shows is decided here; `report.py` only formats. The
invariants at the end (`_enforce_invariants`) are the track's LAST line of
defense — 验收门 2/3/6 (no witness-less 安全, no floor 安全) are structurally
enforced, not style guidance.

Runtime tier semantics (differs from pack `tier`, design AD-5): pack tier is
the record's *potential*; runtime tier is what this scan achieved. A `covered`
record that could not conclude (phase-gated, surface failed, witness
unsatisfied) reports runtime tier `未检测` — §8.4 forbids counting it as
covered. floor/proxy/not_applicable tiers pass through.

Observation channels: besides the 11 pack surfaces, `flutter_detect` is a
ctx-level channel that always succeeds during `build_context` (it is the
§6.8 not_applicable source). Records whose criteria consume snapshot flags
(3.1.5) attribute hits to it, and it then appears in `surfaces_used` — an
honest extra row, never a fabricated pack-surface state.
"""
from __future__ import annotations

from collections.abc import Callable
from dataclasses import dataclass, field
from typing import TYPE_CHECKING, Any

from ampkit_static import __version__
from ampkit_static.baseline.detectors import DetectorOutcome, Hit, class_coverage, is_third_party

if TYPE_CHECKING:
    from ampkit_static.baseline.context import SampleContext
    from ampkit_static.baseline.pack import BaselinePack, BaselineRecord
    from ampkit_static.baseline.surfaces import SurfaceResult

__all__ = [
    "TIER_COVERED", "TIER_UNTESTED", "TIER_PROXY", "TIER_NA", "TIER_FLOOR",
    "RESULT_RISK", "RESULT_SAFE", "RESULT_UNDETERMINED", "RESULT_UNTESTED", "RESULT_NA",
    "ItemVerdict", "MatrixResult", "MatrixInvariantError", "evaluate_all",
    "CURRENT_PHASE",
]

# 五档（A10 封闭集）与检测结果的唯一字面量来源 —— 全轨禁止散写中文档位字面量
TIER_COVERED = "covered"
TIER_UNTESTED = "未检测"
TIER_PROXY = "proxy"
TIER_NA = "not_applicable"
TIER_FLOOR = "floor"

RESULT_RISK = "风险"
RESULT_SAFE = "安全"
RESULT_UNDETERMINED = "无法确定"
RESULT_UNTESTED = "未检测"
RESULT_NA = "不适用"

#: ctx 级观察通道（detect_flutter，build_context 恒成功执行一次）
CTX_CHANNEL = "flutter_detect"

#: 当前构建已实现的最高期次（期2 taint / 期3 semantic / 期4 structural 落地时递增）。
#: 高于此期次的记录如实出「未检测 + reason」，报告恒 37 行（design AD-5）。
#: 期2（2026-10-08）：taint 面接入（surfaces/taint.py 只读消费 scan 产物），
#: 3.4.1/3.4.2/3.5.7 从期次门控转 detector 求值——正面方向（污点路径→风险）
#: 生效；负面方向（0 路径判安全）恒由 INCOMPLETE_CRITERIA 挡住。
#: 期3（2026-10-08）：semantic 面接入（surfaces/semantic.py LLM 窄口），
#: 3.5.2/3.5.3（branch：LLM 审查 × semgrep 锚点合取）+ 3.2.2（classify：
#: safe_apis 存在性）转 detector 求值；负面方向同恒开。
CURRENT_PHASE = 3


class MatrixInvariantError(RuntimeError):
    """裁决不变式被违反 = 编程错误（不是样本错误），必须炸，不许降级为警告。"""


@dataclass(frozen=True)
class ItemVerdict:
    """37 行矩阵的一行 —— §8.1 的 11 字段 + §8.2 的 10 字段全部在此，report 只搬不改。"""

    record_id: str
    name: str
    tier: str                          # 运行期五档
    result: str                        # 风险/安全/无法确定/未检测/不适用
    judgment_basis: str
    polarity: str | None
    conclusion_direction: str          # positive_hit | negative_conclusion | clue_only | no_verdict
    hits: list[Hit] = field(default_factory=list)
    clues: list[Hit] = field(default_factory=list)
    surfaces_used: dict[str, str] = field(default_factory=dict)   # 逐面三态（§8.2，禁布尔）
    witnesses: dict[str, bool] = field(default_factory=dict)      # 本记录 D2 子集评估结果
    absence_witness: dict[str, Any] | None = None                 # 负面结论必填搜索范围
    degradations: list[str] = field(default_factory=list)
    reason: str = ""                   # 未检测/floor/not_applicable 的具体原因（§6.4）
    proxy_of: str | None = None
    proxy_strength: str | None = None
    method_variant: str | None = None  # 3.7.5 必填（原方法/失效原因/外部依据）
    uncovered_note: str = ""           # 已声明缺口（不影响本结论）
    ownership_notes: list[str] = field(default_factory=list)      # §6.6 标注而非过滤
    search_list_version: dict[str, Any] = field(default_factory=dict)  # R10②：清单版本+条目数

    def to_dict(self) -> dict[str, Any]:
        return {
            "record_id": self.record_id,
            "name": self.name,
            "tier": self.tier,
            "result": self.result,
            "judgment_basis": self.judgment_basis,
            "polarity": self.polarity,
            "conclusion_direction": self.conclusion_direction,
            "hits": [
                {
                    "detector": h.detector, "surface_id": h.surface_id, "kind": h.kind,
                    "location": h.location, "evidence_ref": h.evidence_ref,
                    "ownership": h.ownership, "dead_code": h.dead_code, "detail": h.detail,
                }
                for h in self.hits
            ],
            "clues": [
                {"detector": h.detector, "surface_id": h.surface_id, "kind": h.kind,
                 "location": h.location, "evidence_ref": h.evidence_ref}
                for h in self.clues
            ],
            "surfaces_used": dict(self.surfaces_used),
            "witnesses": dict(self.witnesses),
            "absence_witness": self.absence_witness,
            "degradations": list(self.degradations),
            "reason": self.reason,
            "proxy_of": self.proxy_of,
            "proxy_strength": self.proxy_strength,
            "method_variant": self.method_variant,
            "uncovered_note": self.uncovered_note,
            "ownership_notes": list(self.ownership_notes),
            "search_list_version": self.search_list_version,
        }


@dataclass(frozen=True)
class MatrixResult:
    apk_sha256: str
    pack_revision: int
    toolchain: dict[str, Any]
    items: list[ItemVerdict]                    # 恰 37 条，pack 顺序（= 报告行序）
    counts: dict[str, int]                      # 五档计数，分母恒 37
    manual_followup_count: int                  # 「仍需人工 N」= proxy + floor（§8.4）
    surface_states: dict[str, str]              # 全局逐面三态
    degradation_declarations: list[dict[str, Any]]
    vulnerability_feed: list[Hit]               # 章节② 输入（V1 类，A1/E9）
    #: 产出本矩阵的代码版本（ampkit __version__）。0b 纪律①的延伸：产出必须
    #: 自证版本 —— 2026-09-22 I5 事故的取证痛点是 matrix.json 只有 pack rev、
    #: 没有代码版本，嵌合体无法从产物直接读出。确定性值，不违反 AD-10。
    code_version: str = ""
    #: 应用显示身份（2.1.8 报告「应用」字段）：aapt2 badging 的默认标签 +
    #: versionName。面 failed / 缺行 → 空串（报告侧诚实落 "—"）。additive 键，
    #: 不参与裁决——纯呈现数据走 MatrixResult 只为让 report 无须再接 surfaces。
    app_label: str = ""
    app_version_name: str = ""

    def to_dict(self) -> dict[str, Any]:
        """matrix.json 的内容 —— 验收结果载体（E2E-02 diff 的直接输入）。
        ⚠️ 可重放性（验收门 4/AD-10）：不含时间戳/scan_id/绝对路径。"""
        return {
            "schema_version": "baseline-matrix/v1",
            "apk_sha256": self.apk_sha256,
            "pack_revision": self.pack_revision,
            "code_version": self.code_version,
            # 2.1.8：应用显示身份（additive，不参与裁决；报告「应用」字段源）
            "app_identity": {
                "app_label": self.app_label or None,
                "version_name": self.app_version_name or None,
            },
            "toolchain": self.toolchain,
            "counts": dict(self.counts),
            "manual_followup_count": self.manual_followup_count,
            "surface_states": dict(self.surface_states),
            "degradation_declarations": list(self.degradation_declarations),
            "items": [item.to_dict() for item in self.items],
            "vulnerability_feed": [
                {"kind": h.kind, "location": h.location, "evidence_ref": h.evidence_ref,
                 "surface_id": h.surface_id}
                for h in sorted(self.vulnerability_feed, key=lambda h: (h.location, h.kind))
            ],
        }


# ── Entry point ──────────────────────────────────────────────────────────────

def evaluate_all(
    pack: "BaselinePack",
    surfaces: dict[str, "SurfaceResult"],
    outcomes: dict[str, DetectorOutcome],
    ctx: "SampleContext",
    *,
    current_phase: int = CURRENT_PHASE,
) -> MatrixResult:
    items = [
        _adjudicate(record, pack, surfaces, outcomes, ctx, current_phase)
        for record in pack.records
    ]
    counts = {tier: 0 for tier in (TIER_COVERED, TIER_UNTESTED, TIER_PROXY, TIER_NA, TIER_FLOOR)}
    for item in items:
        counts[item.tier] += 1
    # 应用显示身份（2.1.8）：只从 aapt2 面 facts 取——面 failed/缺行即空串，
    # 报告侧落 "—"（错误即数据，不臆造）。不参与任何裁决路径。
    aapt2_facts = (surfaces.get("aapt2").facts or {}) if surfaces.get("aapt2") is not None else {}
    result = MatrixResult(
        apk_sha256=ctx.apk_sha256,
        pack_revision=pack.revision,
        app_label=str(aapt2_facts.get("app_label") or ""),
        app_version_name=str(aapt2_facts.get("version_name") or ""),
        toolchain={
            name: {
                "path": (str(path) if path else "unavailable"),
                # resolved 版本必须落盘。**当时** dev=apktool 3.0.2 / CI+部署 part5=2.9.3，
                # 而 2.9.3 会枚举归档内任意 *.dex 去解码（撞上 MSA OAID 的
                # assets/A3AEECD8.dex 加密 blob 即整面 abort）—— 09-18 的 A 路径
                # 账本用 3.0.2 祝圣，CI 那时用 2.9.3 跑夹具，唯一会炸的组合无人覆盖，
                # 且报告里没有任何版本号可比。轴2 修复后 ci.yml:60 / pack.sh:62 均已钉
                # 3.0.2（dev 与 CI/部署同版本），但**版本落盘的纪律不变**：下次谁再动
                # 钉版，产物自己能证明当时跑的是哪个 apktool。数据本来就有：context.py
                # resolve_toolchain() 早已填好 versions，此前只序列化了 paths。
                "version": ctx.tools.versions.get(name, "unavailable"),
            }
            for name, path in ctx.tools.paths.items()
        },
        items=items,
        counts=counts,
        manual_followup_count=counts[TIER_PROXY] + counts[TIER_FLOOR],
        surface_states={sid: r.state for sid, r in sorted(surfaces.items())},
        degradation_declarations=_degradations(pack, surfaces, ctx),
        vulnerability_feed=sorted(
            (h for outcome in outcomes.values() for h in outcome.chapter2),
            key=lambda h: (h.location, h.kind),
        ),
        code_version=__version__,
    )
    _enforce_invariants(result)
    return result


# ── Per-record adjudication（全部裁决知识的唯一所在，别处不得复制）──────────

def _adjudicate(
    record: "BaselineRecord",
    pack: "BaselinePack",
    surfaces: dict[str, "SurfaceResult"],
    outcomes: dict[str, DetectorOutcome],
    ctx: "SampleContext",
    current_phase: int,
) -> ItemVerdict:
    outcome = outcomes.get(record.item_id) or DetectorOutcome(record_id=record.item_id)
    surfaces_used = _surfaces_used(record, surfaces, outcome)
    common = dict(
        record_id=record.item_id,
        name=record.name,
        judgment_basis=str(record.raw.get("judgment_basis", "")),
        polarity=record.polarity,
        surfaces_used=surfaces_used,
        degradations=_record_degradations(record, surfaces, ctx),
        ownership_notes=_ownership_notes(outcome),
    )

    # step 1a — floor：静态不可定案（§6.4）。构造上无「安全」分支。
    if record.is_floor:
        return ItemVerdict(
            tier=TIER_FLOOR, result=RESULT_UNTESTED, conclusion_direction="no_verdict",
            reason=_floor_reason(record), **common,
        )

    # step 0 — 期次门控（design AD-5）：未实现期次如实出未检测，报告恒 37 行。
    if record.phase is None or record.phase > current_phase:
        return ItemVerdict(
            tier=TIER_UNTESTED, result=RESULT_UNTESTED, conclusion_direction="no_verdict",
            reason=f"判定依据「{common['judgment_basis']}」于期{record.phase or '?'}实现"
                   f"（当前构建 phase={current_phase}），本项暂无法定案",
            **common,
        )

    # step 1b — proxy（3.1.7，D9）：只出线索，永不出安全/风险（R7）。
    if record.is_proxy:
        return ItemVerdict(
            tier=TIER_PROXY, result=RESULT_UNDETERMINED, conclusion_direction="clue_only",
            clues=outcome.clues,
            reason=record.report.get("mandatory_disclaimer", record.intent),
            proxy_of=record.proxy_of, proxy_strength=record.proxy_strength,
            **common,
        )

    # step 1c — not_applicable 及 3.7.5 条件翻转（G3/O5/D21）
    if record.tier == TIER_NA:
        flips_to_covered = (
            "G3_not_flutter" in record.degradations and not ctx.flutter.is_flutter
        )
        if not flips_to_covered:
            variant = record.method_variant
            variant_text = variant.get("flutter") if isinstance(variant, dict) else (variant or None)
            return ItemVerdict(
                tier=TIER_NA, result=RESULT_NA, conclusion_direction="no_verdict",
                reason=record.report.get("not_applicable_reason", record.intent),
                method_variant=variant_text or record.report.get("method_variant"),
                **common,
            )
        # 非 Flutter → 按 covered 路径继续（查 __stack_chk_fail，polarity=hit_is_risk）

    # step 2 — covered 路径
    return _adjudicate_covered(record, pack, surfaces, outcome, ctx, common)


def _adjudicate_covered(
    record: "BaselineRecord",
    pack: "BaselinePack",
    surfaces: dict[str, "SurfaceResult"],
    outcome: DetectorOutcome,
    ctx: "SampleContext",
    common: dict[str, Any],
) -> ItemVerdict:
    gate_a, gate_a_reasons = _surface_completeness(record, surfaces)
    witnesses = _check_witnesses(record, surfaces, ctx, gate_a)
    live_hits = outcome.live_hits

    # step 2a — 正面命中：任一面命中即定案（§6.7），failed 兄弟面不阻塞
    if live_hits:
        result = RESULT_RISK if record.polarity == "hit_is_risk" else RESULT_SAFE
        return ItemVerdict(
            tier=TIER_COVERED, result=result, conclusion_direction="positive_hit",
            hits=live_hits, witnesses=witnesses,
            uncovered_note=_uncovered_note(record, surfaces),
            **common,
        )

    # step 2b — 负面结论三道门（§6.1/§6.2/R10④）+ 判据完整性申报
    # （INCOMPLETE_CRITERIA：判据只搜了一部分时负面不关闭 —— §6.1「搜了一面
    # 没搜到就判安全」的防线；不挡正面命中，§6.7 语义不变）
    gate_b = all(witnesses.values()) and not outcome.incomplete
    blocked = gate_a_reasons + [f"witness {w} 未满足" for w, ok in witnesses.items() if not ok]
    if outcome.incomplete:
        blocked.append(f"判据未完整求值：{outcome.incomplete}")

    if gate_a and gate_b:
        absence_witness = _absence_witness(record, surfaces, outcome, pack)
        search_lists = {
            "pack_revision": pack.revision,
            "detector_literal_counts": outcome.searched.get("detector_literal_counts", {}),
        }
        if record.polarity == "hit_is_safe":
            # 防护缺失 = 风险（§6.2 前置全满足才允许；R10② 附清单版本+条目数；
            # R10④ 由同一道门实现：0 命中 + 前置不全 → 未检测，绝不直接判风险）
            return ItemVerdict(
                tier=TIER_COVERED, result=RESULT_RISK, conclusion_direction="negative_conclusion",
                witnesses=witnesses, absence_witness=absence_witness,
                search_list_version=search_lists,
                reason="判据清单 0 命中且 §6.2 前置全满足 → 防护缺失",
                **common,
            )
        return ItemVerdict(
            tier=TIER_COVERED, result=RESULT_SAFE, conclusion_direction="negative_conclusion",
            witnesses=witnesses, absence_witness=absence_witness,
            search_list_version=search_lists,
            **common,
        )

    return ItemVerdict(
        tier=TIER_UNTESTED, result=RESULT_UNTESTED, conclusion_direction="no_verdict",
        witnesses=witnesses,
        reason="无法定案：" + "；".join(blocked) + "（负面结论需全部 applicable 面成功，§6.7）",
        uncovered_note=_uncovered_note(record, surfaces),
        **common,
    )


# ── Gate A：面完备性（§6.7 负面侧 + §6.8 三态）──────────────────────────────

def _surfaces_used(
    record: "BaselineRecord",
    surfaces: dict[str, "SurfaceResult"],
    outcome: DetectorOutcome,
) -> dict[str, str]:
    """逐面三态。未跑的面如实标 failed —— 缺键比 failed 更危险（静默）。

    ctx 通道（flutter_detect）只在记录实际消费了它时出现（3.1.5 的
    snapshot_flags 判据）——诚实加行，绝不伪造 pack 面的状态。
    """
    used: dict[str, str] = {}
    for sid in record.evidence_surfaces:
        result = surfaces.get(sid)
        used[sid] = result.state if result is not None else "failed"
    consumed = {h.surface_id for h in (*outcome.all_hits, *outcome.clues)}
    if CTX_CHANNEL in consumed:
        used[CTX_CHANNEL] = "success"  # build_context 恒成功执行 detect_flutter
    return used


def _surface_completeness(
    record: "BaselineRecord",
    surfaces: dict[str, "SurfaceResult"],
) -> tuple[bool, list[str]]:
    """全部 applicable（非 not_applicable）面 success 且所需内容类未截断。

    not_applicable 不阻塞（C5/完成标准 12）；未跑 = failed（诚实）。
    截断判定用 detectors 的内容类模型：只有记录判据所需的内容类被截断才算
    不完备 —— 3.3.1（text/cert 类完整）不因 URL 命中上限而阻塞；3.5.6
    （binary_content 无任何面可覆盖）永远无法关闭负面 → 账本 kind=open 的
    机器化表达（E2E-02），不是特判。
    """
    reasons: list[str] = []
    coverage = class_coverage(record, surfaces)
    for klass, ok in sorted(coverage.items()):
        if not ok:
            reasons.append(f"内容类 {klass} 未被任何已声明且成功的面覆盖")
    for sid in record.evidence_surfaces:
        result = surfaces.get(sid)
        if result is None:
            reasons.append(f"面 {sid} 未运行")
        elif result.state == "failed":
            detail = result.errors[0] if result.errors else ""
            reasons.append(f"面 {sid} failed（{detail}）")
        elif result.state == "success" and result.truncated:
            truncated_classes = result.scope.get("truncated_classes")
            if truncated_classes is None:
                reasons.append(f"面 {sid} 截断（无类细分，保守阻塞）")
    return (not reasons), reasons


# ── Witness W1~W6（输入只有面三态 + facts 契约键 + ctx，不读其他记录的裁决，AD-3）──

def _check_witnesses(
    record: "BaselineRecord",
    surfaces: dict[str, "SurfaceResult"],
    ctx: "SampleContext",
    gate_a: bool,
) -> dict[str, bool]:
    evaluated: dict[str, bool] = {}
    for witness in record.witness_prereqs:
        if witness == "W6_scope_enumerated":
            # W6 = gate A（面完备 + 内容类覆盖）——§6.1 三条前置的后两条的
            # 结构化实现；不重复求值，避免出现两个真相。
            evaluated[witness] = gate_a
            continue
        checker = _WITNESS_EVALUATORS.get(witness)
        evaluated[witness] = checker(surfaces, ctx) if checker else False
    return evaluated


def _w1_dex_unpacked(surfaces, ctx) -> bool:
    """apktool 反编译成功 且 未加固（= 3.1.3 判定输入的同源事实，非其裁决结果，AD-3）。"""
    smali = surfaces.get("smali")
    dex = surfaces.get("dex")
    if smali is None or dex is None:
        return False
    return (
        smali.state == "success" and bool(smali.facts.get("decompile_ok", False))
        and dex.state == "success" and not dex.facts.get("packed", True)
    )


def _w2_dart_unobfuscated(surfaces, ctx) -> bool:
    dart = surfaces.get("dart_surface")
    if dart is not None and dart.state == "not_applicable":
        return True  # vacuous：非 Flutter 样本上 dart 面不适用，不得反阻塞（C5，AD-4）
    if not ctx.flutter.is_flutter:
        return True
    return not bool((ctx.flutter.snapshot_flags or {}).get("obfuscate", True))


def _w3_all_abi_parsed(surfaces, ctx) -> bool:
    elf = surfaces.get("elf")
    return bool(elf is not None and elf.state == "success" and elf.facts.get("all_abis_parsed"))


def _w4_deps_reachable(surfaces, ctx) -> bool:
    pub = surfaces.get("pub_deps")
    if pub is not None and pub.state == "not_applicable":
        return True  # vacuous（同 W2）
    if pub is None:
        return False
    # pack W4 字面含括注「PubFetcher.errors 为空（或已逐条记录到报告）」——
    # errors 恒经 SurfaceResult.errors 进退化申报（G4），括注分支实现上恒成立，
    # 故 W4 = 面 success。部分依赖不可达的实质降级由 G4 申报 + 3.7.1
    # INCOMPLETE 承担；若 W4 重复拦截，gpcclient 形态（私有镜像部分失败）下
    # 3.3.1 expected=安全 会被误挡 —— 首跑教训。
    return pub.state == "success"


def _w5_nsc_resolved(surfaces, ctx) -> bool:
    aapt2 = surfaces.get("aapt2")
    if aapt2 is None or aapt2.state != "success":
        return False
    nsc = aapt2.facts.get("nsc") or {}
    if nsc.get("absent"):
        return True  # manifest 未声明 NSC → 真空满足；minSdk 平台默认值规则归 3.5.4 detector（UT-02d）
    return bool(nsc.get("resolved_by_resource_id"))


_WITNESS_EVALUATORS: dict[str, Callable[[dict, "SampleContext"], bool]] = {
    "W1_dex_unpacked": _w1_dex_unpacked,
    "W2_dart_unobfuscated": _w2_dart_unobfuscated,
    "W3_all_abi_parsed": _w3_all_abi_parsed,
    "W4_deps_reachable": _w4_deps_reachable,
    "W5_nsc_resolved": _w5_nsc_resolved,
}


# ── absence-witness 载荷（§6.1：安全结论必须打印搜索范围）────────────────────

def _absence_witness(
    record: "BaselineRecord",
    surfaces: dict[str, "SurfaceResult"],
    outcome: DetectorOutcome,
    pack: "BaselinePack",
) -> dict[str, Any]:
    return {
        "searched": outcome.searched,
        "pack_revision": pack.revision,
        "surface_scope": {
            sid: surfaces[sid].scope
            for sid in record.evidence_surfaces
            if sid in surfaces and surfaces[sid].state == "success"
        },
        "note": "第三方可按本范围复跑验证（验收门 2）",
    }


# ── 退化声明（§6.3，禁止静默降级）────────────────────────────────────────────

def _record_degradations(record, surfaces, ctx) -> list[str]:
    hit: list[str] = []
    for gid in record.degradations:
        if gid == "G1_dart_obfuscated" and (ctx.flutter.snapshot_flags or {}).get("obfuscate"):
            hit.append(gid)
        elif gid == "G2_packed":
            dex = surfaces.get("dex")
            if dex is not None and dex.facts.get("packed"):
                hit.append(gid)
        elif gid == "G3_not_flutter" and not ctx.flutter.is_flutter:
            hit.append(gid)
        elif gid == "G4_pub_unreachable":
            pub = surfaces.get("pub_deps")
            if pub is not None and pub.state == "success" and pub.facts.get("fetch_errors"):
                hit.append(gid)
        elif gid == "G5_resource_names_obfuscated":
            aapt2 = surfaces.get("aapt2")
            if aapt2 is not None and aapt2.facts.get("resource_names_obfuscated"):
                hit.append(gid)
    return hit


def _degradations(pack, surfaces, ctx) -> list[dict[str, Any]]:
    """全局退化声明（报告附录）：命中的 G 条件 + pack 声明的影响面。"""
    declarations = []
    triggered = {
        "G1_dart_obfuscated": bool((ctx.flutter.snapshot_flags or {}).get("obfuscate")),
        "G2_packed": bool(surfaces.get("dex") is not None and surfaces["dex"].facts.get("packed")),
        "G3_not_flutter": not ctx.flutter.is_flutter,
        "G4_pub_unreachable": bool(
            surfaces.get("pub_deps") is not None
            and surfaces["pub_deps"].facts.get("fetch_errors")
        ),
        "G5_resource_names_obfuscated": bool(
            surfaces.get("aapt2") is not None
            and surfaces["aapt2"].facts.get("resource_names_obfuscated")
        ),
    }
    for gid, fired in sorted(triggered.items()):
        if not fired:
            continue
        spec = pack.degradations.get(gid)
        declarations.append({
            "id": gid,
            "detect": spec.detect if spec else "",
            "failed_surfaces": list(spec.failed_surfaces) if spec else [],
            "not_applicable_surfaces": list(spec.not_applicable_surfaces) if spec else [],
            "degraded_records": list(spec.degraded_records) if spec else [],
            "action": spec.action if spec else "",
        })
    return declarations


# ── 行内辅助 ─────────────────────────────────────────────────────────────────

def _floor_reason(record) -> str:
    """§6.4：原因必须具体到需服务端/账号/双机/运行时，绝不出现「安全」。"""
    intent = record.intent or record.name
    return f"{intent} —— 需运行时 / 服务端策略 / 账号 / 第二台设备，静态不可定案（§6.4）"


def _uncovered_note(record, surfaces) -> str:
    notes = []
    for sid in record.evidence_surfaces:
        result = surfaces.get(sid)
        if result is None:
            notes.append(f"{sid}=未运行")
        elif result.state == "failed":
            notes.append(f"{sid}=failed({result.errors[0] if result.errors else ''})")
        elif result.truncated:
            notes.append(f"{sid}=截断({','.join(result.scope.get('truncated_classes', ['*']))})")
    if not notes:
        return ""
    return "未覆盖面：" + "；".join(notes) + "（已声明缺口，不影响正面命中结论，§6.7）"


def _ownership_notes(outcome: DetectorOutcome) -> list[str]:
    """§6.6：三方 SDK 命中标注而非过滤。"""
    notes = []
    for hit in outcome.all_hits:
        if is_third_party(hit.ownership):
            notes.append(f"{hit.location} 归属 {hit.ownership}（整改责任在 SDK 供应商/需升级依赖）")
    return notes


# ── 不变式（验收门 2/3/6 的结构化防线，单一收敛点）──────────────────────────

def _enforce_invariants(result: MatrixResult) -> None:
    # I1: 计数自洽 + 行不重复（37 这个数由 pack loader 保证，此处防拼装错误）
    if sum(result.counts.values()) != len(result.items):
        raise MatrixInvariantError(f"I1: counts {result.counts} != {len(result.items)} items")
    seen_ids = [item.record_id for item in result.items]
    if len(set(seen_ids)) != len(seen_ids):
        raise MatrixInvariantError("I1: duplicate record rows")
    for item in result.items:
        # I2: 负面「安全」必带 absence_witness（验收门 2 / 完成标准 6）
        if item.result == RESULT_SAFE and item.conclusion_direction == "negative_conclusion" \
                and not item.absence_witness:
            raise MatrixInvariantError(f"I2: {item.record_id} 安全 without absence_witness")
        # I3: floor / not_applicable 永不出现安全或风险（验收门 3）
        if item.tier in (TIER_FLOOR, TIER_NA) and item.result in (RESULT_SAFE, RESULT_RISK):
            raise MatrixInvariantError(f"I3: {item.tier} row {item.record_id} emitted {item.result}")
        # I4: proxy 必附 proxy_of/strength，永不出安全/风险（R7）
        if item.tier == TIER_PROXY:
            if not item.proxy_of or not item.proxy_strength:
                raise MatrixInvariantError(f"I4: proxy row {item.record_id} missing proxy metadata")
            if item.result in (RESULT_SAFE, RESULT_RISK):
                raise MatrixInvariantError(f"I4: proxy row {item.record_id} emitted verdict {item.result}")
        # I5: 正面命中行的每个 Hit 所属面必须 success（§6.7 归因）
        if item.conclusion_direction == "positive_hit":
            if not item.hits:
                raise MatrixInvariantError(f"I5: {item.record_id} positive_hit without hits")
            for hit in item.hits:
                state = item.surfaces_used.get(hit.surface_id)
                if state != "success":
                    if hit.surface_id in item.surfaces_used:
                        detail = f"{hit.surface_id}={state}"
                    else:
                        # 面根本不在记录声明的 evidence_surfaces 里 = detector
                        # 归因与 pack 记录不同版。2026-09-22 线上事故形态：
                        # pre-rev6 代码给 3.7.1 产出 pub_deps 命中，rev6 pack
                        # 已把 pub_deps 从该记录撤出 → lookup None。
                        detail = (
                            f"{hit.surface_id}=None —— 该面不在记录声明的 "
                            f"evidence_surfaces {sorted(item.surfaces_used)} 内："
                            f"代码/pack 嵌合体（进程代码与磁盘 pack 不同版，"
                            f"runbook M2，重启服务）或 detector 归因 bug"
                        )
                    raise MatrixInvariantError(
                        f"I5: {item.record_id} hit attributed to non-success surface "
                        f"{detail}"
                    )
        # I6: covered 档必须真的下了结论（运行期档位语义，防 §8.4 冒充计数）
        if item.tier == TIER_COVERED and item.result not in (RESULT_SAFE, RESULT_RISK):
            raise MatrixInvariantError(f"I6: covered row {item.record_id} without verdict")
