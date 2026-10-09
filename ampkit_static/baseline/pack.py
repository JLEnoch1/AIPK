"""baseline-pack.json loader — load-time validation, closed enums, zero surprises.

Design doc §3.2. Mirrors `scenario_pack.py` conventions (thin typed views over
raw dicts) but validates **harder**: the pack is the single source of truth for
37 records' criteria (D19), and nothing downstream re-checks it. Every rule
enforced here is one that `matrix.py` would otherwise have to defend against —
把错误定义掉 (design-craft #5): a loaded pack cannot contain an illegal tier,
a dangling witness reference, or a polarity count that drifted from the records.

Validation checklist (需求 §5.6 机器校验 + UT-01a/b/d/e):

1. `verdict_scale` keys == the closed five-tier set — `partial` was cut (A10)
   and its reappearance is a schema error, not a warning.
2. `len(items) == counts.record_count == counts.reported_item_count`
   (A12: 37 records = 37 reported items; the number itself is pinned by
   test_baseline_pack_doc_sync.py, the loader enforces internal consistency).
3. Per record: closed enums for tier / judgment bases / polarity / phase;
   required keys present (完成标准 1).
4. Cross references resolve: surfaces, witnesses (W1~W6), degradations (G1~G5).
5. `hit_is_safe_records` == the set of records actually carrying that polarity
   (A13/A14: 9 records — the list and the records must never drift).
6. proxy tier ⇒ `proxy_of` + `proxy_strength` present (R7); strength closed set.
7. ground_truth entries: `kind` closed set; `verdict` kind ⇒ expected ∈
   {安全, 风险, 不适用}; ledger counts recomputed and compared (A17/D22).
8. basis `none` ⇒ tier proxy + null polarity (D9: only expressible for 3.1.7).
9. polarity null ⇔ tier ∈ {floor, proxy} (A18: 9 safe + 21 risk + 7 null = 37).
"""
from __future__ import annotations

import json
from dataclasses import dataclass, field
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parent.parent.parent
DEFAULT_PACK_PATH = ROOT / "baseline-pack.json"

__all__ = ["PackError", "BaselinePack", "BaselineRecord", "SurfaceSpec", "DegradationSpec",
           "EXPECTED_PACK_REVISION"]

#: 本代码快照配对的 pack revision —— 与 baseline-pack.json 的 `pack_revision`
#: **同 commit 递增**（两者同乘 part1 分片，部署后必然同版；不同版 = 漂移）。
#:
#: 为什么要在加载时 fail fast（2026-09-22 线上 I5 事故）：容器 part1 已解包
#: rev6 pack（3.7.1 的 evidence_surfaces 已去 pub_deps），但 uvicorn 进程未
#: 重启（runbook M2），内存里还是 pre-rev6 代码 —— 旧 `_dual_detector_371`
#: 仍按 pub 判据给 3.7.1 产出 `surface_id="pub_deps"` 的命中，而
#: `_surfaces_used` 只登记记录声明过的面 → I5 报出天书般的
#: 「hit attributed to non-success surface pub_deps=None」。
#: pack 是**数据**（每次 job 从磁盘重读），代码在**进程启动时冻结** ——
#: 重启是唯一同步点；本常量把「忘记重启」从深层不变式错误提前为加载期
#: 自证错误。改 pack revision 忘了同步这里 = 测试全红，正是想要的方向。
#: rev9（2026-10-09）：窄读车——3.1.4/3.1.8/3.1.9 值域词×API 合取（代码侧
#: 词级分档）+ 3.1.3 shell_so_names 补爱加密/娜迦（APK-1 拍板补两行）。
#: 判据机械语义在 detectors._api_value_conjunction_hits（纯 code 落点，
#: pack 键结构未动）；版本号递增承载「10-08 三 App 假安全收口」的判据
#: 口径变化（W2R 白名单 {3.1.4,3.1.8,3.1.9}）。
EXPECTED_PACK_REVISION = 9

# Closed enums — values come from the requirements doc, not from the pack, so a
# mutated pack cannot legalize its own drift.
TIER_VALUES = frozenset({"covered", "未检测", "proxy", "not_applicable", "floor"})
STATIC_TIER_VALUES = frozenset({"covered", "proxy", "not_applicable", "floor"})  # 未检测 是运行期结果，不可静态声明
POLARITY_VALUES = frozenset({"hit_is_risk", "hit_is_safe"})
JUDGMENT_BASIS_VALUES = frozenset({
    "presence", "artifact", "config", "absence", "pattern", "taint",
    "branch", "classify", "structural", "not_applicable", "floor", "none",
})
PHASE_VALUES = frozenset({1, 2, 3, 4})
PROXY_STRENGTHS = frozenset({"strong", "medium", "weak"})
GROUND_TRUTH_KINDS = frozenset({"verdict", "open", "negative_assertion", "methodology_reference"})
GROUND_TRUTH_EXPECTED = frozenset({"安全", "风险", "不适用"})
DETECTION_RESULT_VALUES = frozenset({"风险", "安全", "无法确定", "未检测", "不适用"})

REQUIRED_RECORD_KEYS = (
    "id", "name", "intent", "judgment_basis", "polarity", "tier",
    "evidence_surfaces", "witness_prereqs_for_negative", "degradations",
    "report", "ground_truth",
)
# `detectors` 对 floor 记录可选（3.4.4/3.4.5 只出线索不定案，判据无消费方）；
# 其余档位必填——covered/proxy/not_applicable 的判定都要读它。


class PackError(Exception):
    """baseline-pack.json violates its schema — fail fast, never limp on."""


def _split_bases(raw: Any) -> list[str]:
    """'config + artifact' → ['config', 'artifact']（§3.3 次级判定依据）。"""
    if not isinstance(raw, str):
        raise PackError(f"judgment_basis must be a string, got {type(raw).__name__}")
    return [part.strip() for part in raw.split("+") if part.strip()]


@dataclass(frozen=True)
class SurfaceSpec:
    id: str
    desc: str
    tool: str
    phase: int
    applies_when: str
    finder_required: bool = False


@dataclass(frozen=True)
class DegradationSpec:
    id: str
    detect: str
    action: str
    failed_surfaces: tuple[str, ...] = ()
    not_applicable_surfaces: tuple[str, ...] = ()
    degraded_records: tuple[str, ...] = ()


class BaselineRecord:
    """Thin typed view over one raw record — mirrors ScenarioConfig conventions.

    The raw dict stays accessible (`raw`) for report.* 文案 passthrough; typed
    properties are the only sanctioned read path for judgment logic.
    """

    def __init__(self, raw: dict[str, Any]) -> None:
        # Tolerant constructor: missing keys become sentinels so `_validate()`
        # can raise a precise PackError instead of a bare KeyError.
        self.raw = raw
        self.item_id: str = raw.get("id", "<missing-id>")
        self.name: str = raw.get("name", "")
        self.intent: str = raw.get("intent", "")
        self.polarity: str | None = raw.get("polarity")
        self.tier: str = raw.get("tier", "<missing-tier>")
        self.phase: int | None = raw.get("phase")
        self.evidence_surfaces: list[str] = list(raw.get("evidence_surfaces", []))
        self.witness_prereqs: list[str] = list(raw.get("witness_prereqs_for_negative", []))
        self.degradations: list[str] = list(raw.get("degradations", []))
        self.detectors: dict[str, Any] = raw.get("detectors", {})
        self.report: dict[str, Any] = raw.get("report", {})
        self.ground_truth: list[dict[str, Any]] = list(raw.get("ground_truth", []))
        self.proxy_of: str | None = raw.get("proxy_of")
        self.proxy_strength: str | None = raw.get("proxy_strength")
        self.method_variant: Any = raw.get("method_variant")

    @property
    def judgment_bases(self) -> list[str]:
        return _split_bases(self.raw.get("judgment_basis"))

    @property
    def is_hit_is_safe(self) -> bool:
        return self.polarity == "hit_is_safe"

    @property
    def is_floor(self) -> bool:
        return self.tier == "floor"

    @property
    def is_proxy(self) -> bool:
        return self.tier == "proxy"

    def detector_names(self) -> list[str]:
        """Detector keys for multi-detector records (3.7.1); sorted for
        deterministic iteration (验收门 4)."""
        return sorted(self.detectors.keys())


class BaselinePack:
    """Loaded and validated baseline-pack.json. Immutable after `load()`."""

    def __init__(self, config: dict[str, Any], pack_path: Path) -> None:
        self.config = config
        self.pack_path = pack_path
        self.pack_id: str = config.get("pack_id", "unknown")
        self.schema_version: str = config.get("schema_version", "unknown")
        self.revision: int = int(config.get("pack_revision", 0))
        self.counts: dict[str, Any] = config.get("counts", {})
        self.verdict_scale: dict[str, str] = config.get("verdict_scale", {})
        self.judgment_bases: dict[str, str] = config.get("judgment_bases", {})
        self.polarities: dict[str, str] = config.get("polarities", {})
        self.report_contract: dict[str, Any] = config.get("report_contract", {})
        self._records = [BaselineRecord(item) for item in config.get("items", [])]
        self._by_id = {r.item_id: r for r in self._records}
        self.surface_specs: dict[str, SurfaceSpec] = {
            s["id"]: SurfaceSpec(
                id=s["id"], desc=s.get("desc", ""), tool=s.get("tool", ""),
                phase=int(s.get("phase", 1)), applies_when=s.get("applies_when", "always"),
                finder_required=bool(s.get("finder_required", False)),
            )
            for s in config.get("evidence_surfaces", [])
        }
        self.witness_defs: dict[str, str] = dict(config.get("witness_prereqs", {}))
        self.degradations: dict[str, DegradationSpec] = {
            gid: DegradationSpec(
                id=gid, detect=g.get("detect", ""), action=g.get("action", ""),
                failed_surfaces=tuple(g.get("failed_surfaces", ())),
                not_applicable_surfaces=tuple(g.get("not_applicable_surfaces", ())),
                degraded_records=tuple(g.get("degraded_records", ())),
            )
            for gid, g in config.get("degradations", {}).items()
        }
        self._validate()

    # ── loading ──

    @classmethod
    def load(cls, path: Path | None = None) -> "BaselinePack":
        effective = Path(path) if path else DEFAULT_PACK_PATH
        if not effective.is_file():
            raise PackError(f"baseline-pack not found: {effective}")
        try:
            config = json.loads(effective.read_text(encoding="utf-8"))
        except json.JSONDecodeError as exc:
            raise PackError(f"baseline-pack is not valid JSON: {effective}: {exc}") from exc
        return cls(config, effective)

    # ── access ──

    @property
    def records(self) -> list[BaselineRecord]:
        return list(self._records)

    def record(self, item_id: str) -> BaselineRecord:
        if item_id not in self._by_id:
            raise KeyError(f"baseline record '{item_id}' not in pack '{self.pack_id}'")
        return self._by_id[item_id]

    def records_for_phase(self, phase: int) -> list[BaselineRecord]:
        return [r for r in self._records if r.phase is not None and r.phase <= phase]

    @property
    def ground_truth_ledger(self) -> dict[str, Any]:
        return dict(self.counts.get("ground_truth_ledger", {}))

    def ground_truth_records(self) -> list[tuple[BaselineRecord, list[dict[str, Any]]]]:
        """Records carrying ground truth — the generator input for 夹具 A
        (A17: fixtures are generated FROM the pack ledger, never back-filled
        from findings 裸观察)."""
        return [(r, r.ground_truth) for r in self._records if r.ground_truth]

    # ── validation (single convergence point; downstream never re-checks) ──

    def _fail(self, message: str) -> None:
        raise PackError(f"{self.pack_path.name}: {message}")

    def _validate(self) -> None:
        cfg = self.config

        # 0. 代码/pack 握手（EXPECTED_PACK_REVISION 注释即事故记录）：
        #    不匹配 = 部署嵌合体，加载即败并直指处置路径，绝不带病进裁决
        if self.revision != EXPECTED_PACK_REVISION:
            self._fail(
                f"pack_revision={self.revision} != 代码配对版本 EXPECTED_PACK_REVISION="
                f"{EXPECTED_PACK_REVISION} —— 代码/pack 嵌合体（部署漂移：part1 解包了"
                f"但服务进程未重启，或旧分片被选中）。处置：docs/runbook-lingji-deploy.md "
                f"步骤 5 重启 + scripts/deploy-verify.sh A2/A6 断言"
            )

        # 1. closed five-tier scale (A10: partial 复活 = schema 错误)
        if set(self.verdict_scale) != TIER_VALUES:
            self._fail(
                f"verdict_scale keys {sorted(self.verdict_scale)} != closed set "
                f"{sorted(TIER_VALUES)} (A10: 'partial' was cut; five tiers only)"
            )

        # 2. record counts internally consistent (A12: records == reported items)
        items = cfg.get("items", [])
        declared = self.counts.get("record_count")
        reported = self.counts.get("reported_item_count")
        if not isinstance(items, list) or not items:
            self._fail("items must be a non-empty list")
        if declared != len(items) or reported != len(items):
            self._fail(
                f"counts drift: record_count={declared} reported_item_count={reported} "
                f"but {len(items)} items (A12: all three must agree)"
            )
        if len(self._by_id) != len(items):
            self._fail("duplicate record ids in items")

        # 3./4./6./8./9. per-record rules
        for record in self._records:
            rid = record.item_id
            for key in REQUIRED_RECORD_KEYS:
                if key not in record.raw:
                    self._fail(f"record {rid}: missing required key '{key}' (完成标准 1)")
            if "detectors" not in record.raw and record.tier != "floor":
                self._fail(f"record {rid}: tier '{record.tier}' requires 'detectors' (floor 可缺省)")
            if record.tier not in STATIC_TIER_VALUES:
                self._fail(f"record {rid}: tier '{record.tier}' not in {sorted(STATIC_TIER_VALUES)}")
            bases = record.judgment_bases
            if not bases:
                self._fail(f"record {rid}: judgment_basis is empty")
            for basis in bases:
                if basis not in JUDGMENT_BASIS_VALUES:
                    self._fail(f"record {rid}: unknown judgment_basis '{basis}'")
            if record.polarity is not None and record.polarity not in POLARITY_VALUES:
                self._fail(f"record {rid}: polarity '{record.polarity}' not in {sorted(POLARITY_VALUES)}")
            if record.phase is not None and record.phase not in PHASE_VALUES:
                self._fail(f"record {rid}: phase '{record.phase}' not in {sorted(PHASE_VALUES)}")
            for surface in record.evidence_surfaces:
                if surface not in self.surface_specs:
                    self._fail(f"record {rid}: dangling surface reference '{surface}'")
            for witness in record.witness_prereqs:
                if witness not in self.witness_defs:
                    self._fail(f"record {rid}: dangling witness reference '{witness}'")
            for degradation in record.degradations:
                if degradation not in self.degradations:
                    self._fail(f"record {rid}: dangling degradation reference '{degradation}'")
            # 6. proxy constraints (R7)
            if record.tier == "proxy":
                if not record.proxy_of or record.proxy_strength not in PROXY_STRENGTHS:
                    self._fail(
                        f"record {rid}: proxy tier requires proxy_of + proxy_strength "
                        f"∈ {sorted(PROXY_STRENGTHS)}"
                    )
            elif record.proxy_strength is not None:
                self._fail(f"record {rid}: proxy_strength set but tier != proxy")
            # 8. basis 'none' is the 3.1.7 shape only (D9)
            if "none" in bases and (record.tier != "proxy" or record.polarity is not None):
                self._fail(f"record {rid}: judgment_basis 'none' requires tier=proxy + polarity=null (D9)")
            # 9. polarity null ⇔ floor/proxy (A18: 9 safe + 21 risk + 7 null)
            if (record.polarity is None) != (record.tier in {"floor", "proxy"}):
                self._fail(
                    f"record {rid}: polarity={'null' if record.polarity is None else record.polarity} "
                    f"but tier={record.tier} (null polarity ⇔ tier ∈ {{floor, proxy}}, A18)"
                )
            # 7. ground truth entries
            for entry in record.ground_truth:
                kind = entry.get("kind")
                if kind not in GROUND_TRUTH_KINDS:
                    self._fail(f"record {rid}: ground_truth kind '{kind}' not in {sorted(GROUND_TRUTH_KINDS)}")
                if kind == "verdict" and entry.get("expected") not in GROUND_TRUTH_EXPECTED:
                    self._fail(f"record {rid}: verdict ground_truth expected '{entry.get('expected')}' "
                               f"not in {sorted(GROUND_TRUTH_EXPECTED)}")

        # 5. hit_is_safe_records ↔ actual polarities (A13/A14: 9 条，双向)
        declared_safe = set(cfg.get("hit_is_safe_records", []))
        actual_safe = {r.item_id for r in self._records if r.is_hit_is_safe}
        if declared_safe != actual_safe:
            self._fail(
                f"hit_is_safe_records {sorted(declared_safe)} != records with polarity "
                f"hit_is_safe {sorted(actual_safe)} (A13/A14: must be the same 9)"
            )

        # 7b. ledger counts recomputed (A17/D22)
        ledger = self.counts.get("ground_truth_ledger", {})
        gt_records = [r for r in self._records if r.ground_truth]
        entries = [e for r in gt_records for e in r.ground_truth]
        per_kind: dict[str, int] = {}
        for entry in entries:
            per_kind[entry["kind"]] = per_kind.get(entry["kind"], 0) + 1
        expected_ledger = {
            "records_with_ground_truth": len(gt_records),
            "total_entries": len(entries),
            "verdict_entries": per_kind.get("verdict", 0),
            "open_entries": per_kind.get("open", 0),
            "negative_assertion_entries": per_kind.get("negative_assertion", 0),
            "methodology_reference_entries": per_kind.get("methodology_reference", 0),
        }
        for key, value in expected_ledger.items():
            if ledger.get(key) != value:
                self._fail(
                    f"ground_truth_ledger.{key}={ledger.get(key)} but recomputed {value} "
                    f"(A17: regen the pack after changing ground truth)"
                )

        # report_contract detection results must equal the closed value set (§8.2)
        results = self.report_contract.get("detection_result_values")
        if results is not None and set(results) != DETECTION_RESULT_VALUES:
            self._fail(
                f"report_contract.detection_result_values {sorted(results or [])} != "
                f"{sorted(DETECTION_RESULT_VALUES)}"
            )
