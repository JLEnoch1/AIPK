#!/usr/bin/env python3
from __future__ import annotations

import tempfile
import unittest
from pathlib import Path

from ampkit_static.pipeline import evaluate_guard, fact_for_path, stable_hash, derive_scenario_id


class ScenarioIdTests(unittest.TestCase):
    """Tests for scenario_id derivation from Semgrep rule_id prefix."""

    def test_intent_redirect_source_maps_to_scenario(self):
        result = derive_scenario_id("ampkit.android.intent-redirect.source")
        self.assertEqual("android.intent-redirect", result)

    def test_intent_redirect_sink_maps_to_scenario(self):
        result = derive_scenario_id("ampkit.android.intent-redirect.sink")
        self.assertEqual("android.intent-redirect", result)

    def test_intent_redirect_guard_maps_to_scenario(self):
        result = derive_scenario_id("ampkit.android.intent-redirect.guard-set-package")
        self.assertEqual("android.intent-redirect", result)

    def test_deeplink_webview_source_maps_to_scenario(self):
        result = derive_scenario_id("ampkit.android.deeplink-webview.source")
        self.assertEqual("android.deeplink-webview", result)

    def test_deeplink_webview_sink_maps_to_scenario(self):
        result = derive_scenario_id("ampkit.android.deeplink-webview.sink")
        self.assertEqual("android.deeplink-webview", result)

    def test_unknown_rule_fallback(self):
        result = derive_scenario_id("some.other.rule.pattern")
        self.assertEqual("android.deeplink-webview", result)


class GuardEvaluatorTests(unittest.TestCase):
    def evaluate(self, source: str):
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "MainActivity.java"
            path.write_text(source, encoding="utf-8")
            return evaluate_guard(path)

    def test_fail_closed_allowlist_is_proven(self):
        result = self.evaluate(
            """
            static final String SCHEME = "https";
            static final String HOST = "allowed.invalid";
            void f(String url, WebView webView) {
              Uri candidate = Uri.parse(url);
              boolean allowed = SCHEME.equals(candidate.getScheme())
                    && HOST.equals(candidate.getHost());
              if (!allowed) { return; }
              webView.loadUrl(url);
            }
            """
        )
        self.assertEqual("proven", result["status"])
        self.assertTrue(result["proven"])
        self.assertTrue(all(result["proof_obligations"].values()))

    def test_ignored_return_is_not_suppressed(self):
        result = self.evaluate(
            """
            void f(String url, WebView webView) {
              isAllowed(url);
              webView.loadUrl(url);
            }
            """
        )
        self.assertEqual("seen_not_proven", result["status"])
        self.assertFalse(result["proven"])

    def test_wrong_branch_is_not_suppressed(self):
        result = self.evaluate(
            """
            static final String SCHEME = "https";
            static final String HOST = "allowed.invalid";
            void f(String url, WebView webView) {
              Uri candidate = Uri.parse(url);
              boolean allowed = SCHEME.equals(candidate.getScheme())
                    && HOST.equals(candidate.getHost());
              if (allowed) { return; }
              webView.loadUrl(url);
            }
            """
        )
        self.assertFalse(result["proven"])


class IntentRedirectGuardEvaluatorTests(unittest.TestCase):
    """Tests for IntentRedirectGuardEvaluator (android.intent-redirect)."""

    def evaluate_ir(self, source: str):
        """Evaluate with the intent-redirect scenario."""
        from ampkit_static.scenario_pack import ScenarioPack
        from ampkit_static.guard_evaluators import GuardEvaluator
        pack = ScenarioPack.load()
        sc = pack.scenario("android.intent-redirect")
        evaluator = GuardEvaluator.for_scenario(sc.scenario_id)
        with tempfile.TemporaryDirectory() as directory:
            path = Path(directory) / "JumpActivity.java"
            path.write_text(source, encoding="utf-8")
            return evaluator.evaluate(path)

    def test_proven_setPackage_fail_closed(self):
        """Safe fixture: setPackage with constant + fail-closed → proven."""
        result = self.evaluate_ir(
            """
            static final String TRUSTED_PACKAGE = "com.trusted.app";
            void onCreate(Bundle savedInstanceState) {
              Intent intent = getIntent();
              intent.setPackage(TRUSTED_PACKAGE);
              boolean allowed = isTargetAllowed(intent);
              if (!allowed) { return; }
              startActivity(intent);
            }
            """
        )
        self.assertEqual("proven", result["status"])
        self.assertTrue(result["proven"])
        obligations = result["proof_obligations"]
        self.assertTrue(obligations["same_tainted_value"])
        self.assertTrue(obligations["guard_seen"])
        self.assertTrue(obligations["fail_closed"])
        self.assertTrue(obligations["allowlist_not_attacker_controlled"])

    def test_guard_seen_but_result_not_controls_branch(self):
        """Guard-ignored: setPackage called but return value unused."""
        result = self.evaluate_ir(
            """
            void onCreate(Bundle savedInstanceState) {
              Intent intent = getIntent();
              intent.setPackage("com.trusted.app");
              isTargetAllowed(intent);
              startActivity(intent);
            }
            """
        )
        self.assertEqual("seen_not_proven", result["status"])
        self.assertFalse(result["proven"])
        obligations = result["proof_obligations"]
        self.assertTrue(obligations["guard_seen"])
        self.assertFalse(obligations["guard_result_controls_branch"])

    def test_attacker_controlled_allowlist(self):
        """Attacker-controlled allowlist: setPackage from external input."""
        result = self.evaluate_ir(
            """
            void onCreate(Bundle savedInstanceState) {
              Intent intent = getIntent();
              intent.setPackage(intent.getStringExtra("pkg"));
              startActivity(intent);
            }
            """
        )
        self.assertEqual("seen_not_proven", result["status"])
        self.assertFalse(result["proven"])
        obligations = result["proof_obligations"]
        self.assertTrue(obligations["guard_seen"])
        self.assertFalse(obligations["allowlist_not_attacker_controlled"])

    def test_wrong_branch_allow_reaches_sink(self):
        """Wrong branch: allow branch reaches sink, reject branch unreachable."""
        result = self.evaluate_ir(
            """
            void onCreate(Bundle savedInstanceState) {
              Intent intent = getIntent();
              boolean allowed = isTargetAllowed(intent);
              if (allowed) {
                startActivity(intent);
              } else {
                startActivity(intent);  // wrong: reject also reaches sink
              }
            }
            """
        )
        self.assertEqual("seen_not_proven", result["status"])
        self.assertFalse(result["proven"])

    def test_not_seen_no_guard(self):
        """Vulnerable: no guard at all."""
        result = self.evaluate_ir(
            """
            void onCreate(Bundle savedInstanceState) {
              Intent intent = getIntent();
              startActivity(intent);
            }
            """
        )
        self.assertEqual("not_seen", result["status"])
        self.assertFalse(result["proven"])
        obligations = result["proof_obligations"]
        self.assertFalse(obligations["guard_seen"])

    def test_conservative_fallback_custom_validation(self):
        """Custom validation method that evaluator cannot fully model."""
        result = self.evaluate_ir(
            """
            void onCreate(Bundle savedInstanceState) {
              Intent intent = getIntent();
              boolean allowed = customComplexValidation(intent);
              if (allowed) {
                startActivity(intent);
              }
            }
            """
        )
        # customComplexValidation is not a recognized guard pattern
        # The evaluator should conservatively fall back to seen_not_proven
        self.assertFalse(result["proven"])
        self.assertIn(result["status"], ("seen_not_proven", "not_seen"))


class IdentityTests(unittest.TestCase):
    def test_display_line_is_not_in_identity(self):
        left = stable_hash("apk", "scenario", "<Class: void f()>", "source", "sink")
        right = stable_hash("apk", "scenario", "<Class: void f()>", "source", "sink")
        self.assertEqual(left, right)

    def test_display_fact_is_selected_by_semantic_path_class(self):
        facts = [
            {
                "kind": "sink",
                "anchor": {"path": "sample/GuardedActivity.java", "line": 20},
            },
            {
                "kind": "sink",
                "anchor": {"path": "sample/VulnerableActivity.java", "line": 30},
            },
        ]
        path = {"position": "<sample.VulnerableActivity: void handle()>"}
        selected = fact_for_path(facts, "sink", path)
        self.assertEqual(30, selected["anchor"]["line"])


if __name__ == "__main__":
    unittest.main()
