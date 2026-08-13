#!/usr/bin/env python3
"""Real LLM adapter integration test — calls Anthropic API."""
from __future__ import annotations

import json
import os
import sys
from pathlib import Path

import pytest

# Ensure API key is set (check the same fallback chain as LLMConfig)
_API_KEY_VARS = (
    os.environ.get("AMPKIT_LLM_API_KEY")
    or os.environ.get("ANTHROPIC_API_KEY")
    or os.environ.get("ANTHROPIC_AUTH_TOKEN")
    or os.environ.get("OPENAI_API_KEY")
)
if not _API_KEY_VARS:
    pytest.skip(
        "No LLM API key set (checked AMPKIT_LLM_API_KEY, ANTHROPIC_API_KEY, ANTHROPIC_AUTH_TOKEN, OPENAI_API_KEY)",
        allow_module_level=True,
    )

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))

from ampkit_static.llm_adapter import (
    LLMConfig, call_llm, build_system_prompt, build_scenario_prompt,
    collect_source_files, parse_llm_response, run_llm_analysis,
    run_gap_analysis, summarize_existing_findings,
)
from ampkit_static.scenario_pack import ScenarioPack
from ampkit_static.cross_validation import (
    CrossValidationConfig, run_cross_validation, parse_cross_validation_response,
    apply_cross_validation,
)
from ampkit_static.union_aggregator import union_merge
from ampkit_static.evidence_chain import apply_evidence_chain_and_verdict

ARTIFACT_SHA = "a" * 64
pack = ScenarioPack.load()

# Find a JADX source tree
jadx_dirs = list(Path(ROOT / ".ampkit-cache/jadx").rglob("sources"))
sources = None
for d in jadx_dirs:
    if list(d.rglob("*.java"))[:1]:
        sources = d
        break

if not sources:
    pytest.skip("No JADX source tree found", allow_module_level=True)

print(f"Using source tree: {sources}")


# ─── Helper functions (used by E2E test, not pytest test functions) ───


def _run_llm_adapter_direct():
    """Test 1: Direct LLM call for intent-redirect scenario."""
    print("\n=== Test 1: LLM Adapter Direct Call ===")
    scenario = pack.scenario("android.intent-redirect")
    source_files = collect_source_files(sources, scenario, max_bytes=50000)
    print(f"  Collected {len(source_files)} source files")

    config = LLMConfig.from_env()
    print(f"  Config: api={config.api}, model={config.model}")

    system_prompt = build_system_prompt()
    user_prompt = build_scenario_prompt(scenario, source_files[:3])

    result = call_llm(user_prompt, config, system_prompt=system_prompt, timeout_seconds=60)
    print(f"  Status: {result['status']}")

    if result["status"] != "complete":
        print(f"  Error: {result.get('error', 'unknown')}")
        return []

    usage = result.get("usage", {})
    print(f"  Usage: input={usage.get('input_tokens', '?')}, output={usage.get('output_tokens', '?')}")
    print(f"  Response length: {len(result.get('response', ''))} chars")

    findings = parse_llm_response(result["response"], ARTIFACT_SHA, scenario)
    print(f"  Parsed findings: {len(findings)}")
    for f in findings:
        print(f"    - verdict={f['verdict']}, evidence={f['evidence_level']}, guard={f['guard']['status']}")
        print(f"      title: {f['title'][:80]}")
        src = f["source"].get("display")
        if src:
            print(f"      source: {src.get('path')}:{src.get('line')}")
    return findings


def _run_llm_gap_analysis(llm_findings):
    """Test 2: Gap analysis with real LLM."""
    print("\n=== Test 2: LLM Gap Analysis ===")
    scenario = pack.scenario("android.intent-redirect")
    config = LLMConfig.from_env()

    existing = llm_findings[:5] if llm_findings else []
    summary = summarize_existing_findings(existing) if existing else None
    print(f"  Existing findings summary: {len(summary) if summary else 0} chars")

    stage_result, gap_findings = run_gap_analysis(
        sources=sources,
        artifact_sha=ARTIFACT_SHA,
        scenario=scenario,
        existing_findings=existing,
        config=config,
    )
    print(f"  Status: {stage_result['status']}")
    print(f"  Gap findings: {len(gap_findings)}")
    for f in gap_findings:
        print(f"    - evidence_level={f['evidence_level']}, verdict={f['verdict']}")
        print(f"      title: {f['title'][:80]}")
    return gap_findings


def _run_cross_validation(merged_findings):
    """Test 3: Cross-validation with real LLM."""
    print("\n=== Test 3: Cross-Validation ===")
    config = CrossValidationConfig.from_env()

    if not merged_findings:
        print("  SKIP: No findings to validate")
        return merged_findings

    stage_result, validated = run_cross_validation(
        findings=merged_findings,
        sources=sources,
        artifact_sha=ARTIFACT_SHA,
        config=config,
    )
    print(f"  Status: {stage_result['status']}")
    print(f"  Validated: {stage_result.get('validated_count', 0)}")
    print(f"  Coverage: {stage_result.get('coverage_pct', 0)}%")

    for f in validated:
        cv = f.get("cross_validation", {})
        print(f"    - {f['scenario_id']}: judgment={cv.get('judgment', '?')}, "
              f"confidence={f.get('confidence', '?')}, verdict={f['verdict']}")
    return validated


def _run_evidence_chain_and_verdict(findings):
    """Test 4: Evidence chain + verdict grading."""
    print("\n=== Test 4: Evidence Chain + Verdict Grading ===")
    final = apply_evidence_chain_and_verdict(findings, artifact_sha=ARTIFACT_SHA)
    for f in final:
        print(f"  {f['scenario_id']}: verdict={f['verdict']}, confidence={f.get('confidence', '?')}")
        print(f"    grading: {f['verdict_grading']['graded_verdict']} (from {f['verdict_grading']['original_verdict']})")
        print(f"    chain steps: {len(f['evidence_chain'])}")
    return final


# ─── Pytest test functions ───


def test_llm_adapter_direct():
    """Test 1: Direct LLM call for intent-redirect scenario."""
    return _run_llm_adapter_direct()


def test_llm_gap_analysis():
    """Test 2: Gap analysis — requires llm_findings from test 1."""
    pytest.skip("Chained test — run via test_full_pipeline_e2e instead")


def test_cross_validation():
    """Test 3: Cross-validation — requires merged_findings from test 2."""
    pytest.skip("Chained test — run via test_full_pipeline_e2e instead")


def test_evidence_chain_and_verdict():
    """Test 4: Evidence chain + verdict — requires findings from test 3."""
    pytest.skip("Chained test — run via test_full_pipeline_e2e instead")


def test_full_pipeline_e2e():
    """End-to-end pipeline test with real LLM."""
    print("\n" + "=" * 60)
    print("FULL E2E PIPELINE TEST WITH REAL LLM")
    print("=" * 60)

    # Phase 1: LLM analysis
    llm_findings = _run_llm_adapter_direct()
    if not llm_findings:
        print("\nWARNING: LLM produced 0 findings, trying gap analysis anyway")

    # Phase 2: Gap analysis
    gap_findings = _run_llm_gap_analysis(llm_findings)

    # Phase 3: UNION merge
    print("\n=== UNION Merge ===")
    all_findings = llm_findings + gap_findings
    # Add mock semgrep finding for dedup test
    if llm_findings:
        mock_semgrep = llm_findings[0].copy()
        mock_semgrep["finding_id"] = "fnd_semgrep_mock"
        mock_semgrep["evidence_level"] = "static_pattern"
        mock_semgrep["source"] = llm_findings[0].get("source", {})
        all_findings.append(mock_semgrep)

    merged = union_merge(all_findings)
    print(f"  {len(all_findings)} input → {len(merged)} merged")
    for f in merged:
        print(f"    - {f['scenario_id']}: engines={f.get('engines', [])}, verdict={f['verdict']}")

    # Phase 4: Cross-validation
    validated = _run_cross_validation(merged)

    # Phase 5: Evidence chain + verdict
    final = _run_evidence_chain_and_verdict(validated)

    # Summary
    print("\n" + "=" * 60)
    print("SUMMARY")
    print("=" * 60)
    print(f"  LLM findings: {len(llm_findings)}")
    print(f"  Gap findings: {len(gap_findings)}")
    print(f"  After UNION: {len(merged)}")
    print(f"  After cross-validation: {len(validated)}")
    print(f"  After evidence chain: {len(final)}")

    verdict_dist = {}
    for f in final:
        v = f["verdict"]
        verdict_dist[v] = verdict_dist.get(v, 0) + 1
    print(f"  Verdict distribution: {verdict_dist}")

    all_have_chain = all("evidence_chain" in f for f in final)
    print(f"  All have evidence_chain: {all_have_chain}")

    print("\nDONE" if final else "\nNO FINDINGS PRODUCED")


if __name__ == "__main__":
    test_full_pipeline_e2e()
