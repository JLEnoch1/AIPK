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
        if profile == "static-m1":
            return list(self._scenarios.keys())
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
        self.semgrep_rules = raw.get("semgrep_rules", "")
        self.appshark = raw.get("appshark_rules", {})
        self.selector = raw.get("selector", {})
        self.guard_config = raw.get("guard", {})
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
        return self.guard_config.get("sink_method_signature", "")

    def verdict_for_guard(self, guard_status: str) -> str:
        """Map guard status to verdict using scenario config."""
        return self.verdict_map.get(guard_status, "needs_review")

    def title_for_guard(self, guard_status: str) -> str:
        """Map guard status to title using scenario config."""
        return self.titles.get(guard_status, self.title)
