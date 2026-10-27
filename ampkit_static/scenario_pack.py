"""Scenario-pack loader for ampkit_static.

Reads scenario-pack.json and provides scenario configuration
to the pipeline, replacing hardcoded scenario logic.
"""
from __future__ import annotations

import json
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parent.parent
DEFAULT_PACK_PATH = ROOT / "scenario-pack.json"

# Canonical analysis-requirement values.  Each scenario's `analysis.requirement`
# is the single source of truth for which engines run, which evidence_level is
# produced, and which evidence dimensions apply.  Keep this in sync with
# full_validation.py's taxonomy, which classifies the same work at item level.
REQUIREMENT_VALUES = (
    "taint_required",           # needs a source->sink witness (FlowDroid/AppShark)
    "structural",               # object construction / flags / capability exposure
    "manifest",                 # component export / permission configuration
    "absence",                  # negative witness: absence of a hardening control
    "pattern_or_configuration", # semgrep pattern + optional LLM code review
)


class ScenarioPack:
    """Loaded scenario-pack configuration."""

    def __init__(self, config: dict[str, Any], pack_path: Path) -> None:
        self.config = config
        self.pack_path = pack_path
        self.pack_id = config.get("pack_id", "unknown")
        self.schema_version = config.get("schema_version", "scenario-pack/v1")
        self._scenarios = {
            s["scenario_id"]: ScenarioConfig(s) for s in config.get("scenarios", [])
        }

    @classmethod
    def load(cls, path: Path | None = None) -> ScenarioPack:
        """Load scenario-pack from JSON file."""
        effective = path or DEFAULT_PACK_PATH
        if not effective.is_file():
            raise FileNotFoundError(f"scenario-pack not found: {effective}")
        config = json.loads(effective.read_text(encoding="utf-8"))
        return cls(config, effective)

    def scenario(self, scenario_id: str) -> ScenarioConfig:
        """Get a scenario config by ID."""
        if scenario_id not in self._scenarios:
            raise KeyError(f"scenario '{scenario_id}' not in pack '{self.pack_id}'")
        return self._scenarios[scenario_id]

    def first_scenario(self) -> ScenarioConfig:
        """Get the first scenario in the pack (for default profile)."""
        if not self._scenarios:
            raise KeyError(f"pack '{self.pack_id}' has no scenarios")
        return next(iter(self._scenarios.values()))

    def all_scenario_ids(self) -> list[str]:
        """List all scenario IDs in the pack."""
        return list(self._scenarios.keys())

    def scenario_ids_for_profile(self, profile: str) -> list[str]:
        """List scenario IDs available for a given profile.

        Each scenario may specify which profiles it belongs to via
        a "profiles" list. If no "profiles" field is present, the
        scenario is included in all profiles. The "static-m0" profile
        includes only scenarios that explicitly list it or have no
        profiles field; "static-m1" includes all scenarios.
        """
        result = []
        for sid, sc in self._scenarios.items():
            raw_profiles = sc.raw.get("profiles")
            if raw_profiles is None or profile in raw_profiles:
                result.append(sid)
        return result


class ScenarioConfig:
    """Configuration for a single scenario."""

    def __init__(self, raw: dict[str, Any]) -> None:
        self.raw = raw
        self.scenario_id = raw["scenario_id"]
        self.title = raw.get("title", "")
        self.domain = raw.get("domain", "security")
        self.semgrep_rules = raw.get("semgrep_rules", "")
        self.appshark = raw.get("appshark_rules", {})
        self.selector = raw.get("selector", {})
        self.guard_config = raw.get("guard", {})
        self.analysis = raw.get("analysis", {})
        self.dataflow = raw.get("dataflow", {})
        self.verdict_map = raw.get("verdicts", {})
        self.titles = raw.get("titles", {})
        self.remediation = raw.get("remediation", "")
        self.inconclusive_title = raw.get(
            "inconclusive_title", f"{self.scenario_id} 路径分析未完成"
        )
        self.inconclusive_remediation = raw.get(
            "inconclusive_remediation",
            "修复工具链或提高受控资源后重扫；当前结果不能解释为安全。",
        )
        # Heuristic-only scenario support
        self._heuristic_verdict_map = raw.get("heuristic_verdict_map", {})

    @property
    def is_security(self) -> bool:
        """Whether this scenario is a security vulnerability."""
        return self.domain == "security"

    @property
    def is_compliance(self) -> bool:
        """Whether this scenario is a compliance fact (not a vulnerability)."""
        return self.domain == "compliance"

    @property
    def is_info_only(self) -> bool:
        """Whether this scenario produces only info-level findings (needs human confirmation)."""
        return self.domain == "security_info"

    @property
    def appshark_rule_file(self) -> str:
        return self.appshark.get("rule_file", "")

    @property
    def appshark_rule_name(self) -> str:
        return self.appshark.get("rule_name", "")

    @property
    def appshark_category(self) -> str:
        return self.appshark.get("category", "")

    @property
    def appshark_slice_mode(self) -> bool:
        return self.appshark.get("slice_mode", False)

    @property
    def selector_manifest_required(self) -> list[str]:
        return self.selector.get("manifest_required", [])

    @property
    def selector_semgrep_required_kinds(self) -> list[str]:
        return self.selector.get("semgrep_required_kinds", [])

    @property
    def selector_force_deep_on_degraded(self) -> bool:
        return self.selector.get("force_deep_on_coverage_degraded", True)

    @property
    def guard_policy(self) -> str:
        return self.guard_config.get("policy", "")

    @property
    def sink_method_signature(self) -> str:
        legacy = self.guard_config.get("sink_method_signature", "")
        return legacy or next(iter(self.flowdroid_sink_signatures), "")

    @property
    def analysis_requirement(self) -> str:
        """Evidence required before the scenario may be called confirmed.

        This is intentionally configuration-driven.  Pipeline code must not
        maintain a second, hard-coded list of taint scenarios because the two
        lists inevitably drift and silently turn source/sink candidates into
        findings without a reachability witness.
        """
        explicit = str(self.analysis.get("requirement") or "").strip()
        inferred = "pattern_or_configuration" if self.skip_deep else "taint_required"
        if explicit and explicit in REQUIREMENT_VALUES:
            return explicit
        # Unknown or missing value → fall back to the skip_deep inference so a
        # stale pack cannot silently reclassify a scenario; we never invent a
        # requirement that the pack did not express.
        return inferred

    @property
    def taxonomy_item_ids(self) -> list[str]:
        return [str(value) for value in self.analysis.get("taxonomy_items", [])]

    @property
    def requires_taint_analysis(self) -> bool:
        return self.analysis_requirement == "taint_required"

    @property
    def is_structural(self) -> bool:
        return self.analysis_requirement == "structural"

    @property
    def is_manifest(self) -> bool:
        return self.analysis_requirement == "manifest"

    @property
    def is_absence(self) -> bool:
        return self.analysis_requirement == "absence"

    @property
    def is_pattern_or_config(self) -> bool:
        return self.analysis_requirement == "pattern_or_configuration"

    @property
    def candidate_gate_enabled(self) -> bool:
        """Whether Semgrep source+sink facts may suppress deep analysis.

        The completeness-oriented default is false: Semgrep is a prioritizer,
        not an allow-list for which FlowDroid models are permitted to run.
        """
        return self.analysis.get("candidate_gate") is True

    @property
    def flowdroid_source_signatures(self) -> list[str]:
        return [
            str(value).strip()
            for value in self.dataflow.get("sources", [])
            if str(value).strip()
        ]

    @property
    def flowdroid_sink_signatures(self) -> list[str]:
        configured = [
            str(value).strip()
            for value in self.dataflow.get("sinks", [])
            if str(value).strip()
        ]
        legacy = str(self.guard_config.get("sink_method_signature") or "").strip()
        if legacy and legacy not in configured:
            configured.append(legacy)
        return configured

    @property
    def has_flowdroid_model(self) -> bool:
        return bool(self.flowdroid_sink_signatures)

    @property
    def selector_manifest_required_any(self) -> list[str]:
        """Manifest facts where ANY one being true triggers selection.
        Different from manifest_required where ALL must be true."""
        return self.selector.get("manifest_required_any", [])

    @property
    def skip_deep(self) -> bool:
        """Skip AppShark entirely for heuristic-only scenarios."""
        return self.selector.get("skip_deep", False)

    @property
    def heuristic_verdict_map(self) -> dict[str, Any]:
        """Map from heuristic kind to verdict/title/remediation."""
        return self._heuristic_verdict_map

    @property
    def has_appshark_rules(self) -> bool:
        """Whether this scenario has AppShark rules (taint-path scenarios)."""
        return bool(self.appshark.get("rule_file"))

    def verdict_for_guard(self, guard_status: str) -> str:
        """Map guard status to verdict using scenario config."""
        if guard_status in self.verdict_map:
            return self.verdict_map[guard_status]
        if self.requires_taint_analysis:
            return {
                "proven": "suppressed",
                "seen_not_proven": "needs_review",
                "not_proven": "needs_review",
                "not_evaluated": "needs_review",
                "not_seen": "actionable_static",
            }.get(guard_status, "needs_review")
        return "needs_review"

    def title_for_guard(self, guard_status: str) -> str:
        """Map guard status to title using scenario config."""
        return self.titles.get(guard_status, self.title)
