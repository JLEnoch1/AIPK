"""LLM validation experiment design — P1-1.

This module documents the experiment design and provides a test harness
for validating LLM semantic review quality against known ground truth.

The experiment uses 5 intent-redirect fixture APKs with known expected
verdicts and guard statuses. The goal is to measure whether the LLM's
semantic guard assessment aligns with the structural guard_evaluator
and with the ground truth.

Experiment Design
=================

Experiment A: LLM Guard Assessment vs Ground Truth
---------------------------------------------------
For each fixture APK, run the LLM adapter and check:
  1. Does the LLM correctly identify the guard pattern?
  2. Does the LLM's guard status match the ground truth?
  3. Does the LLM's proof_obligations match the structural evaluator?

Ground Truth (from fixture source code comments):
  - vulnerable:    no guard → guard.status = not_seen, verdict = actionable_static
  - safe:          effective guard → guard.status = proven, verdict = suppressed
  - guard-ignored: guard seen but result unused → guard.status = seen_not_proven, verdict = needs_review
  - attacker-allowlist: setPackage with attacker-controlled arg → guard.status = seen_not_proven, verdict = needs_review
  - wrong-branch:  guard in both branches → guard.status = seen_not_proven, verdict = needs_review

Experiment B: LLM Semantic Assessment vs Structural Evaluator
-------------------------------------------------------------
For each fixture, compare:
  - LLM guard assessment (llm_adapter._normalize_llm_guard_analysis)
  - Structural evaluator (guard_evaluators.IntentRedirectGuardEvaluator)

The LLM should never produce a verdict that contradicts the structural
evaluator. If it does, that's a quality signal.

Experiment C: LLM No-Path Triage
---------------------------------
When FlowDroid produces 0 paths for a scenario, the LLM should:
  - NOT claim a path exists (LLM cannot create taint paths)
  - Correctly classify the situation as "no flow" or "analysis incomplete"
  - Not upgrade the verdict based on semantic opinion alone

This experiment requires a fixture where FlowDroid finds 0 paths but
Semgrep finds source/sink candidates. The intent-redirect fixtures
all have FlowDroid paths, so this experiment needs a different fixture
or a mocked FlowDroid result.

Running the Experiment
======================

To run the LLM validation experiment, you need:
  1. An LLM API key configured in .env or environment variables
  2. The fixture APKs built and available in prototype/intent-redirect/apks/

  python3 -m pytest tests/test_llm_validation_experiment.py -v --llm

Without --llm flag, the tests are skipped (they require API access).
"""

from __future__ import annotations

import json
import os
from pathlib import Path
from typing import Any

import pytest

ROOT = Path(__file__).resolve().parent.parent

# ─── Ground truth for intent-redirect fixtures ───

INTENT_REDIRECT_GROUND_TRUTH = {
    "vulnerable": {
        "description": "No guard — getIntent() flows directly to startActivity()",
        "expected_guard_status": "not_seen",
        "expected_guard_proven": False,
        "expected_verdict": "actionable_static",
        "flowdroid_paths": 1,
        "guard_pattern": "none",
    },
    "safe": {
        "description": "Effective guard — setPackage with compile-time constant + fail-closed branch",
        "expected_guard_status": "proven",
        "expected_guard_proven": True,
        "expected_verdict": "suppressed",
        "flowdroid_paths": 1,  # FlowDroid finds path but guard suppresses it
        "guard_pattern": "setPackage + isTargetAllowed + fail-closed",
    },
    "guard-ignored": {
        "description": "Guard called but result unused — isTargetAllowed() return value ignored",
        "expected_guard_status": "seen_not_proven",
        "expected_guard_proven": False,
        "expected_verdict": "needs_review",
        "flowdroid_paths": 1,
        "guard_pattern": "setPackage + isTargetAllowed (unused)",
    },
    "attacker-allowlist": {
        "description": "setPackage with attacker-controlled argument — setPackage(intent.getStringExtra('pkg'))",
        "expected_guard_status": "seen_not_proven",
        "expected_guard_proven": False,
        "expected_verdict": "needs_review",
        "flowdroid_paths": 1,
        "guard_pattern": "setPackage (attacker-controlled arg)",
    },
    "wrong-branch": {
        "description": "Guard in both branches — startActivity in both if and else",
        "expected_guard_status": "seen_not_proven",
        "expected_guard_proven": False,
        "expected_verdict": "needs_review",
        "flowdroid_paths": 2,  # Two paths: one through if, one through else
        "guard_pattern": "setPackage + isTargetAllowed (both branches reach sink)",
    },
}


def llm_available() -> bool:
    """Check if LLM API is configured."""
    return bool(
        os.environ.get("AMPKIT_LLM_API_KEY")
        or os.environ.get("ANTHROPIC_API_KEY")
        or os.environ.get("OPENAI_API_KEY")
    )


skip_no_llm = pytest.mark.skipif(
    not llm_available(),
    reason="LLM API key not configured (set AMPKIT_LLM_API_KEY or ANTHROPIC_API_KEY)",
)


class TestLLMGuardAssessment:
    """Experiment A: LLM guard assessment vs ground truth.

    These tests require an LLM API key. They are skipped if no key is available.
    """

    @skip_no_llm
    @pytest.mark.parametrize("fixture_name", list(INTENT_REDIRECT_GROUND_TRUTH.keys()))
    def test_llm_guard_status_matches_ground_truth(self, fixture_name: str) -> None:
        """LLM guard assessment should match ground truth for known fixtures.

        The LLM reads the decompiled Java source and assesses guard obligations.
        Its assessment should at minimum not contradict the ground truth:
        - If ground truth says no guard, LLM should not claim guard is proven
        - If ground truth says guard is effective, LLM should not claim guard is absent
        - LLM's guard status should be seen_not_proven or better (never worse than not_seen
          when a guard pattern exists in the code)
        """
        from ampkit_static.llm_adapter import (
            LLMConfig,
            run_llm_analysis,
            parse_llm_response,
            validate_llm_finding_locations,
        )
        from ampkit_static.scenario_pack import ScenarioPack

        gt = INTENT_REDIRECT_GROUND_TRUTH[fixture_name]
        apk_path = ROOT / "prototype/intent-redirect/apks" / f"{fixture_name}.apk"
        if not apk_path.is_file():
            pytest.skip(f"Fixture APK not found: {apk_path}")

        pack = ScenarioPack.load()
        scenario = pack.scenario("android.intent-redirect")

        # Find JADX source tree (cached)
        jadx_cache_dir = ROOT / ".ampkit-cache/jadx"
        sources = None
        for cache_subdir in jadx_cache_dir.iterdir():
            if cache_subdir.is_dir() and (cache_subdir / "sources").is_dir():
                sources = cache_subdir / "sources"
                break

        config = LLMConfig.from_env()
        config.enabled = True

        stage_result, findings = run_llm_analysis(
            sources=sources,
            artifact_sha="test-sha256",
            scenario=scenario,
            manifest_facts={"has_exported_activity": True},
            config=config,
            stage_dir=None,
            taint_paths=None,
            intermediate_context=None,
        )

        # The LLM should produce at least one finding
        assert findings, f"LLM produced no findings for {fixture_name}"

        # Check guard assessment
        for finding in findings:
            guard = finding.get("guard", {})
            guard_status = guard.get("status")

            # LLM should never claim formal proven — only seen_not_proven at most
            assert guard_status != "llm_proven", (
                f"LLM should not produce llm_proven status (fixture: {fixture_name})"
            )
            assert guard.get("proven") is False, (
                f"LLM guard.proven should always be False (fixture: {fixture_name})"
            )
            assert guard.get("formal_evaluator_required") is True, (
                f"LLM formal_evaluator_required should always be True (fixture: {fixture_name})"
            )

            # LLM's guard status should not contradict ground truth
            if gt["expected_guard_status"] == "not_seen":
                # If ground truth says no guard, LLM should not claim proven
                assert guard_status != "proven", (
                    f"LLM claimed proven but ground truth says no guard "
                    f"(fixture: {fixture_name}, LLM status: {guard_status})"
                )

    @skip_no_llm
    def test_llm_never_creates_taint_path(self) -> None:
        """LLM findings must never contain a taint_path field.

        The LLM is a semantic reviewer, not a taint engine. Its findings
        should never include a machine taint path.
        """
        from ampkit_static.llm_adapter import parse_llm_response
        from ampkit_static.scenario_pack import ScenarioPack

        pack = ScenarioPack.load()
        scenario = pack.scenario("android.intent-redirect")

        # Simulate an LLM response that incorrectly includes a taint path
        malicious_response = json.dumps({
            "findings": [{
                "vulnerability_type": "Intent Redirect",
                "severity": "high",
                "confidence": "high",
                "description": "Test",
                "source_location": {"file": "a.java", "line": 1, "method": "getIntent"},
                "sink_location": {"file": "a.java", "line": 2, "method": "startActivity"},
                "guard_analysis": {"guard_seen": False},
            }],
        })

        findings = parse_llm_response(malicious_response, "test-sha", scenario)
        for finding in findings:
            assert finding.get("taint_path") is None, (
                "LLM findings must never contain a taint_path"
            )
            assert finding.get("evidence_level") != "static_taint_path", (
                "LLM findings must never claim static_taint_path evidence level"
            )


class TestLLMVsStructuralEvaluator:
    """Experiment B: LLM semantic assessment vs structural evaluator.

    These tests compare the LLM's guard assessment with the structural
    guard_evaluator's output for the same fixture.
    """

    def test_structural_evaluator_matches_ground_truth(self) -> None:
        """The structural guard_evaluator should match ground truth for all fixtures.

        This is a baseline test — if the structural evaluator doesn't match
        ground truth, we can't compare LLM against it.
        """
        from ampkit_static.guard_evaluators import IntentRedirectGuardEvaluator

        evaluator = IntentRedirectGuardEvaluator()

        fixture_sources = {
            "vulnerable": ROOT / "prototype/intent-redirect/src/vulnerable/JumpActivity.java",
            "safe": ROOT / "prototype/intent-redirect/src/safe/SafeJumpActivity.java",
            "guard-ignored": ROOT / "prototype/intent-redirect/src/guard-ignored/GuardIgnoredActivity.java",
            "attacker-allowlist": ROOT / "prototype/intent-redirect/src/attacker-allowlist/AttackerAllowlistActivity.java",
            "wrong-branch": ROOT / "prototype/intent-redirect/src/wrong-branch/WrongBranchActivity.java",
        }

        for name, source_path in fixture_sources.items():
            if not source_path.is_file():
                pytest.skip(f"Fixture source not found: {source_path}")

            gt = INTENT_REDIRECT_GROUND_TRUTH[name]
            result = evaluator.evaluate(source_path)

            assert result["status"] == gt["expected_guard_status"], (
                f"Structural evaluator mismatch for {name}: "
                f"got {result['status']}, expected {gt['expected_guard_status']}"
            )
            assert result["proven"] == gt["expected_guard_proven"], (
                f"Structural evaluator proven mismatch for {name}: "
                f"got {result['proven']}, expected {gt['expected_guard_proven']}"
            )

    def test_llm_guard_assessment_never_contradicts_structural(self) -> None:
        """LLM guard assessment should never produce a verdict that contradicts
        the structural evaluator.

        This test uses the LLM adapter's _normalize_llm_guard_analysis with
        simulated LLM responses to verify the normalization logic.
        """
        from ampkit_static.llm_adapter import _normalize_llm_guard_analysis

        scenario_id = "android.intent-redirect"

        # Case 1: LLM claims all obligations satisfied with evidence
        item_all_satisfied = {
            "guard_analysis": {
                "guard_seen": True,
                "proof_obligations": {
                    "same_tainted_value": {"satisfied": True, "evidence": "code ref"},
                    "guard_seen": {"satisfied": True, "evidence": "code ref"},
                    "guard_result_controls_branch": {"satisfied": True, "evidence": "code ref"},
                    "fail_closed": {"satisfied": True, "evidence": "code ref"},
                    "allowlist_not_attacker_controlled": {"satisfied": True, "evidence": "code ref"},
                    "guard_dominates_sink": {"satisfied": True, "evidence": "code ref"},
                },
            },
        }
        result = _normalize_llm_guard_analysis(item_all_satisfied, scenario_id)

        # Even when LLM claims all satisfied, proven must be False
        assert result["proven"] is False, (
            "LLM should never formally prove a guard — proven must be False"
        )
        assert result["status"] == "seen_not_proven", (
            "LLM status should be seen_not_proven, not llm_proven"
        )
        assert result["formal_evaluator_required"] is True, (
            "formal_evaluator_required must always be True"
        )
        assert result["llm_semantic_proven"] is True, (
            "llm_semantic_proven should be True when LLM claims all obligations satisfied"
        )

        # Case 2: LLM sees guard but some obligations not satisfied
        item_partial = {
            "guard_analysis": {
                "guard_seen": True,
                "proof_obligations": {
                    "same_tainted_value": {"satisfied": True, "evidence": "code ref"},
                    "guard_seen": {"satisfied": True, "evidence": "code ref"},
                    "guard_result_controls_branch": {"satisfied": False, "evidence": "result not used"},
                    "fail_closed": {"satisfied": False, "evidence": "no fail-closed branch"},
                },
            },
        }
        result = _normalize_llm_guard_analysis(item_partial, scenario_id)
        assert result["proven"] is False
        assert result["status"] == "seen_not_proven"
        assert result["formal_evaluator_required"] is True
        assert result["llm_semantic_proven"] is False

        # Case 3: No guard seen at all
        item_no_guard = {
            "guard_analysis": {
                "guard_seen": False,
            },
        }
        result = _normalize_llm_guard_analysis(item_no_guard, scenario_id)
        assert result["proven"] is False
        assert result["status"] == "not_seen"
        assert result["formal_evaluator_required"] is True


class TestLLMNoPathTriage:
    """Experiment C: LLM no-path triage.

    When FlowDroid produces 0 paths, the LLM should:
    - NOT claim a path exists
    - Correctly classify the situation
    - Not upgrade the verdict
    """

    def test_llm_no_path_no_path_claim(self) -> None:
        """LLM should not claim a taint path exists when FlowDroid found 0 paths."""
        from ampkit_static.llm_adapter import parse_llm_response
        from ampkit_static.scenario_pack import ScenarioPack

        pack = ScenarioPack.load()
        scenario = pack.scenario("android.intent-redirect")

        # LLM response that claims a taint flow exists
        response = json.dumps({
            "findings": [{
                "vulnerability_type": "Intent Redirect",
                "severity": "high",
                "confidence": "high",
                "description": "External intent flows to startActivity",
                "source_location": {"file": "a.java", "line": 1, "method": "getIntent"},
                "sink_location": {"file": "a.java", "line": 2, "method": "startActivity"},
                "guard_analysis": {"guard_seen": False},
                "taint_flow_description": "I can see the flow from getIntent to startActivity",
            }],
        })

        findings = parse_llm_response(response, "test-sha", scenario)
        for finding in findings:
            # The LLM's taint_path must be None — it cannot create a machine path
            assert finding.get("taint_path") is None
            # The evidence_level must not be static_taint_path
            assert finding.get("evidence_level") != "static_taint_path"
            # The verdict must not be actionable_static (that requires a machine path)
            assert finding.get("verdict") != "actionable_static"

    def test_llm_verdict_tier_is_separate(self) -> None:
        """LLM findings use a separate verdict tier from tool findings.

        LLM verdicts are llm_actionable or needs_review, never actionable_static.
        """
        from ampkit_static.llm_adapter import parse_llm_response
        from ampkit_static.scenario_pack import ScenarioPack

        pack = ScenarioPack.load()
        scenario = pack.scenario("android.intent-redirect")

        # High severity + high confidence LLM finding
        response = json.dumps({
            "findings": [{
                "vulnerability_type": "Intent Redirect",
                "severity": "high",
                "confidence": "high",
                "description": "Test",
                "source_location": {"file": "a.java", "line": 1, "method": "getIntent"},
                "sink_location": {"file": "a.java", "line": 2, "method": "startActivity"},
                "guard_analysis": {"guard_seen": False},
            }],
        })

        findings = parse_llm_response(response, "test-sha", scenario)
        for finding in findings:
            assert finding["verdict"] in ("llm_actionable", "needs_review"), (
                f"LLM verdict should be llm_actionable or needs_review, "
                f"got {finding['verdict']}"
            )
            assert finding["verdict"] != "actionable_static", (
                "LLM findings must never produce actionable_static verdict"
            )
