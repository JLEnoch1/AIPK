#!/usr/bin/env python3
"""Consistency tests for the Semgrep rule → (scenario_id, kind) mapping.

Guards RULE_ID_MAP against drift: every Semgrep rule must resolve to a
scenario_id that exists in scenario-pack.json, and every explicitly-mapped
kind must be consumable downstream (a verdict_map key for non-taint
scenarios, or a source/sink anchor for taint scenarios).
"""
from __future__ import annotations

import re
import unittest
from pathlib import Path

from ampkit_static.scenario_pack import ScenarioPack
from ampkit_static.stages.semgrep import RULE_ID_MAP, purpose_for, resolve_rule

ROOT = Path(__file__).resolve().parent.parent
RULE_FILE = ROOT / "rules" / "semgrep" / "static-m0.yml"


def _rule_ids() -> list[str]:
    text = RULE_FILE.read_text(encoding="utf-8")
    return sorted(set(re.findall(r"^\s*-?\s*id:\s*([a-z0-9_.-]+)", text, re.M)))


class RuleMapConsistencyTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls) -> None:
        cls.pack = ScenarioPack.load()
        cls.rule_ids = _rule_ids()

    def test_every_rule_resolves_to_a_known_scenario(self) -> None:
        """No rule may derive a scenario_id absent from the pack.

        This is the exact bug that dropped crypto/storage/privacy/runtime/sdk/
        network/provider-sql: the fine-grained prefix (crypto-ecb, …) was used
        verbatim as the scenario_id instead of collapsing onto the parent
        scenario (crypto-risk, …).
        """
        known = set(self.pack.all_scenario_ids())
        for rule_id in self.rule_ids:
            scenario_id, _ = resolve_rule(rule_id, "other")
            self.assertIn(
                scenario_id,
                known,
                f"rule {rule_id} resolved to unknown scenario {scenario_id}",
            )

    def test_mapped_rules_point_at_valid_verdict_kinds(self) -> None:
        """Every explicitly-mapped (scenario_id, kind) must be consumable."""
        for rule_id, (scenario_id, kind) in RULE_ID_MAP.items():
            sc = self.pack.scenario(scenario_id)
            if sc.requires_taint_analysis:
                # taint scenarios consume source/sink anchors, not verdict keys
                self.assertIn(
                    kind,
                    ("source", "sink"),
                    f"{rule_id}: taint scenario kind must be source/sink, got {kind}",
                )
            else:
                verdict_keys = set((sc.heuristic_verdict_map or {}).keys())
                self.assertIn(
                    kind,
                    verdict_keys,
                    f"{rule_id}: kind {kind} not in {scenario_id} verdict_map "
                    f"{sorted(verdict_keys)}",
                )

    def test_regression_fine_grained_prefixes(self) -> None:
        """The specific rules that used to fire but produce zero findings."""
        cases = {
            "ampkit.android.crypto-ecb.ecb-mode": ("android.crypto-risk", "ecb-mode"),
            "ampkit.android.storage-world-mode.world-readable": ("android.storage-risk", "world-readable"),
            "ampkit.android.webview-risk.url-bypass.sink": ("android.webview-risk", "url-bypass"),
            "ampkit.android.code-security.hardcoded-aes-key": ("android.code-security", "hardcoded-aes-key"),
            "ampkit.android.provider-sql-projection.source": ("android.provider-sql", "source"),
            "ampkit.android.runtime-biometric.biometric-fallback": ("android.config-risk", "biometric-fallback"),
            "ampkit.android.sdk-hardcoded-key.sdk-hardcoded-key": ("android.code-security", "sdk-hardcoded-key"),
            # Purpose-split rules must collapse onto the parent kind so the
            # selector/coverage accounting is unchanged.
            "ampkit.android.crypto-weak-algo.weak-cipher": ("android.crypto-risk", "weak-algorithm"),
            "ampkit.android.crypto-weak-algo.md5-password": ("android.crypto-risk", "weak-algorithm"),
            "ampkit.android.crypto-weak-algo.md5-checksum": ("android.crypto-risk", "weak-algorithm"),
            "ampkit.android.crypto-insecure-random.random-non-security": ("android.crypto-risk", "insecure-random"),
        }
        for rule_id, expected in cases.items():
            self.assertEqual(expected, resolve_rule(rule_id, "other"), rule_id)

    def test_purpose_for_split_rules(self) -> None:
        """purpose_for must yield the purpose sub-key for split rules and "" elsewhere."""
        self.assertEqual(
            purpose_for("ampkit.android.crypto-weak-algo.md5-checksum"),
            "md5-checksum",
        )
        self.assertEqual(
            purpose_for("rules.semgrep.ampkit.android.crypto-weak-algo.md5-password"),
            "md5-password",
        )
        self.assertEqual(
            purpose_for("ampkit.android.crypto-insecure-random.random-non-security"),
            "random-non-security",
        )
        # The legacy parent id and unrelated rules carry no purpose.
        self.assertEqual(
            purpose_for("ampkit.android.crypto-weak-algo.weak-algorithm"), ""
        )
        self.assertEqual(purpose_for("ampkit.android.crypto-ecb.ecb-mode"), "")

    def test_purpose_keys_present_in_verdict_map(self) -> None:
        """Every purpose sub-key emitted by purpose_for must be consumable by
        judge_heuristic via the crypto-risk verdict map."""
        sc = self.pack.scenario("android.crypto-risk")
        verdict_keys = set((sc.heuristic_verdict_map or {}).keys())
        for purpose_key in ("weak-algorithm.weak-cipher", "weak-algorithm.md5-password",
                            "weak-algorithm.md5-checksum", "insecure-random.random-non-security"):
            self.assertIn(purpose_key, verdict_keys, purpose_key)

    def test_leading_rules_namespace_is_stripped(self) -> None:
        """Semgrep emits check_id as rules.semgrep.ampkit…; the map keys are
        bare ampkit.… — resolve_rule must normalize before lookup."""
        got = resolve_rule(
            "rules.semgrep.ampkit.android.crypto-ecb.ecb-mode", "other"
        )
        self.assertEqual(("android.crypto-risk", "ecb-mode"), got)


if __name__ == "__main__":
    unittest.main()
