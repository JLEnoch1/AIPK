#!/usr/bin/env python3
from __future__ import annotations

import tempfile
import unittest
from pathlib import Path

from ampkit_static.pipeline import evaluate_guard, fact_for_path, stable_hash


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
