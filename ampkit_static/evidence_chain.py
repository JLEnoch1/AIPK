"""Evidence chain builder and Verdict grading for ampkit_static (Spec-007).

Implements:
  1. Evidence chain: each finding gets a complete chain documenting
     how the vulnerability was discovered, from source to sink to guard.
  2. Verdict grading: five-level verdict (no confirmed — proven is highest)
     - proven: multi-dimensional evidence satisfied (exposure + data-flow
       witness + guard absent + analysis complete)
     - suppressed: taint path found but guard proven effective
     - needs_review: some evidence but not fully proven
     - heuristic_only: only heuristic evidence, no taint path
     - not_seen: no evidence found

Key constraints (Spec-007 / DEC-020 / DEC-026):
  - No confirmed (runtime PoC) — highest = proven (static taint path)
  - Judge can downgrade but NEVER delete findings
  - Guard verification: LLM reads code, not Frida runtime test
  - proven requires independent evidence dimensions, NOT engine count
  - Two engines may share call graph, SDK stubs, or lifecycle modeling
    flaws; counting them as independent evidence is unsound
"""
from __future__ import annotations

import json
from pathlib import Path
from typing import Any


# ─── Verdict definitions ───

VERDICT_LEVELS = {
    "proven":         5,  # Multi-dimensional evidence satisfied
    "suppressed":     4,  # Taint path found but guard proven effective
    "actionable_static": 3,  # Clear evidence, actionable without taint path confirmation
    "needs_review":   2,  # Some evidence but not fully proven
    "heuristic_only": 1,  # Only heuristic evidence
    "fact":           0,  # Compliance fact — not a vulnerability
    "info":           0,  # Unconfirmed observation — not a vulnerability
    "not_seen":       0,  # No evidence found
    "inconclusive":  -1,  # Analysis incomplete — cannot determine
    "not_applicable": -1,  # Method structurally inapplicable (DEC-034) — special, like inconclusive
}


def verdict_rank(verdict: str) -> int:
    """Get numeric rank of a verdict (higher = more actionable)."""
    return VERDICT_LEVELS.get(verdict, 2)


# ─── Evidence dimension scoring ───

# Each dimension is scored on a 0-2 scale:
#   2 = strong evidence (satisfied)
#   1 = partial evidence (some support)
#   0 = absent or contradicted

EXPOSURE_SCORES = {
    "exported_browsable": 2,   # Component is exported + browsable (strongest)
    "component_exported": 2,   # Component is exported (strong)
    "exported_implicit": 1,    # Component has intent-filter but not explicitly exported
    "not_exported": 0,         # Component is not exported
    "unknown": 0,              # Exposure status unknown
}

DATAFLOW_SCORES = {
    "taint_path_with_propagation": 2,  # Taint path with ≥2 propagation steps (source→...→sink)
    "taint_path_direct": 1,            # Taint path with only source→sink (no intermediate steps)
    "semgrep_source_sink": 1,          # Semgrep heuristic source+sink in same file
    "semgrep_source_only": 0,          # Only source found, no sink
    "semgrep_sink_only": 0,            # Only sink found, no source
    "no_dataflow": 0,                  # No data-flow evidence
}

GUARD_SCORES = {
    "not_seen": 2,           # No guard found → vulnerability is unmitigated
    "seen_not_proven": 1,    # Guard-like code exists but not proven effective
    "heuristic": 1,          # Heuristic evidence of guard (not formally evaluated)
    "proven": 0,             # Guard proven effective (fail-closed) → vulnerability suppressed
    "not_evaluated": 0,      # Guard not evaluated (analysis incomplete)
    "unknown": 0,            # Guard status unknown
}

COMPLETENESS_SCORES = {
    "complete": 2,           # Analysis completed without errors/timeouts
    "degraded": 1,           # Some stages degraded but core evidence available
    "incomplete": 0,         # Analysis incomplete (errors, timeouts, or missing)
    "unknown": 0,            # Completeness unknown
}


def score_exposure(finding: dict[str, Any]) -> tuple[int, str]:
    """Score the exposure dimension: is the entry point actually reachable?

    Evidence sources:
      - entry.component_exported (intent-redirect)
      - entry.exported_browsable (deeplink-webview)
      - manifest_facts (if available)

    Returns (score, rationale).
    """
    entry = finding.get("entry") or {}

    # Intent-redirect: component_exported is the key indicator
    if entry.get("component_exported"):
        return (2, "component_exported=true")

    # Deeplink-webview: exported_browsable is the key indicator
    if entry.get("exported_browsable"):
        return (2, "exported_browsable=true")

    # Check evidence_chain for export-related info
    chain = finding.get("evidence_chain") or []
    for step in chain:
        if step.get("step") == "discovery":
            desc = step.get("description", "")
            if "exported" in desc.lower() or "browsable" in desc.lower():
                return (1, "exported mentioned in discovery chain")

    # Check extensions.intent_redirect
    extensions = finding.get("extensions") or {}
    ir_ext = extensions.get("intent_redirect") or {}
    if ir_ext.get("entry_component_exported"):
        return (2, "extension:entry_component_exported=true")

    # Check source/sink display for export info
    source = finding.get("source") or {}
    source_display = source.get("display") or {}
    if isinstance(source_display, dict) and source_display.get("path"):
        # Has source location but no explicit export info
        return (1, "source location present but export status unknown")

    return (0, "no exposure evidence")


def score_dataflow(finding: dict[str, Any]) -> tuple[int, str]:
    """Score the data-flow witness dimension: is there evidence of source→sink flow?

    Evidence sources:
      - taint_path (automated taint path)
      - path_nodes (structured propagation steps)
      - evidence_level (static_taint_path vs heuristic)
      - evidence_type

    Returns (score, rationale).
    """
    evidence_level = finding.get("evidence_level", "")
    taint_path = finding.get("taint_path") or []
    path_nodes = finding.get("path_nodes") or []

    # Strong: automated taint path with propagation steps
    if evidence_level == "static_taint_path" and taint_path:
        # Distinguish between direct (source→sink) and propagated paths
        if len(taint_path) >= 3:
            return (2, f"taint path with {len(taint_path)} propagation steps")
        elif len(taint_path) >= 2:
            # Check if path_nodes have intermediate steps beyond source→sink
            if path_nodes and len(path_nodes) > 2:
                return (2, f"taint path with {len(path_nodes)} PathElement nodes")
            elif path_nodes and len(path_nodes) == 2:
                # Direct source→sink (2 nodes) — still a taint path, but minimal
                # Check if path_nodes contain actual API calls (not just assignment)
                statements = [n.get("statement", "") for n in path_nodes]
                has_intermediate = any(
                    "virtualinvoke" in s and "getIntent" not in s and "startActivity" not in s
                    for s in statements
                )
                if has_intermediate:
                    return (2, "taint path with intermediate API calls")
                return (1, "taint path: direct source→sink (2 steps)")
            return (1, f"taint path: {len(taint_path)} steps")

    # Partial: heuristic source+sink in same file
    if evidence_level in ("static_heuristic_no_taint_path", "static_heuristic"):
        if taint_path and len(taint_path) == 2:
            return (1, "heuristic: co-located source+sink pair")
        return (0, "heuristic: no taint path")

    # Source-only or sink-only
    if evidence_level in ("static_heuristic_no_taint_path_source_only",
                          "static_heuristic_no_taint_path_sink_only"):
        return (0, f"heuristic: {evidence_level.split('_')[-1]} only")

    # LLM analysis (legacy label)
    if evidence_level == "static_llm_analysis":
        return (0, "LLM analysis: no automated taint path")

    # LLM semantic analysis: LLM read Jimple + Callgraph and produced a
    # taint trace, but there is no automated (tool-confirmed) taint path.
    # The LLM's trace is a semantic inference, not a formal proof.
    # taint_score=0 (no machine proof) but the finding has semantic value
    # and is graded as needs_review by the verdict rules.
    if evidence_level == "llm_semantic_analysis":
        return (0, "LLM semantic: taint trace from Jimple+Callgraph, no automated path")

    # Callgraph-verified LLM trace (DEC-028): The LLM's method signature
    # chain has been verified against the structural CallGraph. This confirms
    # method reachability (caller→callee) but NOT data flow. It is stronger
    # than llm_semantic_analysis (which has no structural verification) but
    # weaker than an automated taint path (which proves actual data flow).
    # dataflow=1 (partial): structural reachability confirmed, but no
    # taint propagation proof.
    # HOWEVER: if sink_match_level is "none", the trace endpoint is not a
    # scenario-defined danger API.  dataflow=0 because the trace does not
    # reach the expected sink — the graph edges are correct but the endpoint
    # is semantically irrelevant (e.g. Log.d() instead of WebView.loadUrl()).
    if evidence_level == "callgraph_verified_llm":
        callgraph_verification = finding.get("callgraph_verification") or {}
        sink_match_level = callgraph_verification.get("sink_match_level")
        if sink_match_level == "none":
            return (0, "callgraph-verified LLM trace: graph edges confirmed but endpoint is not a scenario sink")
        return (1, "callgraph-verified LLM trace: method reachability confirmed by CHA callgraph")

    # CHA reachability-confirmed heuristic (symmetric to callgraph_verified_llm):
    # The scenario's source→sink pair has been confirmed reachable in the CHA
    # callgraph by BFS. This is the same type of evidence as callgraph_verified_llm
    # (method reachability, not data flow). dataflow=1 (partial).
    if evidence_level == "cha_reachable":
        return (1, "CHA callgraph reachability: source→sink path confirmed by BFS")

    # No data-flow evidence
    return (0, "no data-flow evidence")


def score_guard(finding: dict[str, Any]) -> tuple[int, str]:
    """Score the guard dimension: is the vulnerability unmitigated?

    Higher score = less protection = more severe finding.
    score=2 means no guard (vulnerability is unmitigated).
    score=0 means guard proven effective (vulnerability is suppressed).

    Returns (score, rationale).
    """
    guard = finding.get("guard") or {}
    guard_status = guard.get("status") or "unknown"

    if guard_status == "not_seen":
        proof_obligations = guard.get("proof_obligations") or {}
        if proof_obligations:
            satisfied = sum(1 for v in proof_obligations.values() if v is True)
            total = len(proof_obligations)
            if satisfied == total:
                return (2, f"guard not seen, all {total} proof obligations satisfied")
            elif satisfied > 0:
                return (2, f"guard not seen, {satisfied}/{total} proof obligations satisfied")
            return (2, "guard not seen, proof obligations not satisfied")
        return (2, "guard not seen")

    if guard_status in ("seen_not_proven", "heuristic"):
        proof_obligations = guard.get("proof_obligations") or {}
        if proof_obligations:
            satisfied = sum(1 for v in proof_obligations.values() if v is True)
            total = len(proof_obligations)
            # Guard seen but not proven effective → partial evidence
            return (1, f"guard seen but not proven ({satisfied}/{total} obligations satisfied)")
        return (1, f"guard status: {guard_status}")

    if guard_status == "proven":
        return (0, "guard proven effective (fail-closed)")

    if guard_status == "not_evaluated":
        return (0, "guard not evaluated (analysis incomplete)")

    return (0, f"guard status: {guard_status}")


def score_completeness(finding: dict[str, Any]) -> tuple[int, str]:
    """Score the analysis completeness dimension: was the analysis fully completed?

    Evidence sources:
      - evidence_level (static_incomplete → incomplete)
      - zero_path_reason (solver_exception/oom/timeout → incomplete)
      - partial_results (solver interrupted but some paths found → degraded)
      - coverage_gaps (errors, timeouts)
      - guard status (not_evaluated → incomplete)

    Returns (score, rationale).
    """
    evidence_level = finding.get("evidence_level", "")
    coverage_gaps = finding.get("coverage_gaps") or []
    guard = finding.get("guard") or {}
    guard_status = guard.get("status") or ""
    zero_path_reason = finding.get("zero_path_reason") or ""
    termination_state = finding.get("termination_state")
    process_exit_code = finding.get("process_exit_code")
    process_signal = finding.get("process_signal")
    process_failed = bool(
        finding.get("process_failed")
        or (isinstance(process_exit_code, int) and process_exit_code != 0)
        or process_signal
    )

    # Incomplete analysis
    if evidence_level == "static_incomplete":
        return (0, "analysis incomplete")

    # A successful termination state does not erase an abnormal process exit,
    # and exit 137 alone is not enough to relabel the failure as OOM.
    if process_failed:
        return (0, "analysis incomplete: process failed")

    if termination_state not in (None, "Success") and not (
        finding.get("partial_results") and finding.get("taint_path")
    ):
        return (0, f"analysis incomplete: termination state {termination_state}")

    # Solver exception / OOM — analysis was interrupted, results are unreliable.
    # "0 leaks" after AIOOBE is NOT a true negative — the solver crashed.
    if zero_path_reason in ("taint_solver_exception", "analysis_oom"):
        return (0, "analysis incomplete: solver exception")

    # Timeout — analysis was interrupted
    if zero_path_reason.endswith("_timeout"):
        return (0, "analysis incomplete: solver timeout")

    # Partial FlowDroid results: TerminationState != Success but some paths
    # were found (e.g., DataFlowOutOfMemory with partial results in XML).
    # These paths are real but the analysis didn't cover the full search space.
    if finding.get("partial_results"):
        return (1, "degraded: partial analysis results (solver interrupted)")

    # Completeness is not solely a termination-state property.  Even a normal
    # solver run cannot close the evidence chain until the guard was evaluated.
    if guard_status == "not_evaluated":
        return (0, "guard not evaluated")

    # Coverage gaps with critical errors (including solver_exception keyword)
    critical_gaps = [
        g for g in coverage_gaps
        if any(kw in g.lower() for kw in (
            "timeout", "oom", "failed", "unavailable", "incomplete",
            "solver exception",
        ))
    ]
    if critical_gaps:
        return (1, f"degraded: {len(critical_gaps)} critical coverage gap(s)")

    # Non-critical coverage gaps
    if coverage_gaps:
        return (1, f"degraded: {len(coverage_gaps)} coverage gap(s)")

    # Full analysis: taint path + guard evaluated
    if evidence_level == "static_taint_path" and guard_status in ("proven", "not_seen", "seen_not_proven"):
        return (2, "complete: taint path + guard evaluated")

    # Heuristic analysis with guard
    if evidence_level in ("static_heuristic_no_taint_path", "static_heuristic") and guard_status in ("heuristic", "seen_not_proven"):
        return (1, "degraded: heuristic evidence + guard partially evaluated")

    # LLM analysis
    if evidence_level == "static_llm_analysis":
        return (1, "degraded: LLM analysis only")

    # LLM semantic analysis: LLM read Jimple+Callgraph, produced taint trace
    if evidence_level == "llm_semantic_analysis":
        return (1, "degraded: LLM semantic analysis (no automated taint path)")

    # Callgraph-verified LLM trace (DEC-028): LLM's method signature chain
    # verified against the structural CallGraph. The analysis is degraded
    # because there is no automated taint path, but the callgraph verification
    # provides structural evidence that the LLM's claimed method calls are
    # possible.
    if evidence_level == "callgraph_verified_llm":
        return (1, "degraded: callgraph-verified LLM analysis (no automated taint path)")

    # CHA reachability-confirmed heuristic (symmetric to callgraph_verified_llm)
    if evidence_level == "cha_reachable":
        return (1, "degraded: CHA reachability confirmed (no automated taint path)")

    # Default
    if evidence_level == "static_taint_path":
        return (2, "complete: taint path available")

    return (1, "analysis status unknown")


# ─── Non-taint evidence dimensions (config/pattern/structural/manifest) ───

# These scenarios have no source→sink data flow to score.  Their findings are
# evidenced by a manifest configuration precondition plus a code review
# (semgrep pattern hit, optionally confirmed by an LLM).  We reuse the same
# 0-2 dimension scale and the same guard/completeness dimensions, but replace
# exposure+dataflow with config_precondition+code_review.

def score_config_precondition(finding: dict[str, Any]) -> tuple[int, str]:
    """Score the config precondition: is the vulnerable configuration present?

    Evidence sources (strongest first):
      - source.engine_anchor prefixed "manifest:" → a manifest-derived fact
      - entry carries a configuration flag (e.g. cleartext, debuggable)
      - evidence_chain config_precondition step description

    Returns (score, rationale).
    """
    source = finding.get("source") or {}
    engine_anchor = source.get("engine_anchor")

    if isinstance(engine_anchor, str) and engine_anchor.startswith("manifest:"):
        return (2, "manifest config precondition present")

    entry = finding.get("entry") or {}
    if isinstance(entry, dict):
        for key, value in entry.items():
            if key != "package" and value:
                return (2, f"config precondition present: {key}")

    return (0, "no config precondition evidence")


def score_code_review(finding: dict[str, Any]) -> tuple[int, str]:
    """Score the code review dimension: is the vulnerable pattern confirmed?

    Evidence sources:
      - semgrep rule hit (rule_id on source/sink display) → partial (1)
      - LLM semantic confirmation (llm_confirmed / evidence chain) → full (2)

    Returns (score, rationale).
    """
    llm_confirmed = bool(
        finding.get("llm_confirmed")
        or finding.get("llm_semantic_confirmed")
    )

    source = finding.get("source") or {}
    sink = finding.get("sink") or {}
    source_rule = (source.get("display") or {}).get("rule_id") or ""
    sink_rule = (sink.get("display") or {}).get("rule_id") or ""

    semgrep_hit = bool(source_rule or sink_rule)

    if semgrep_hit and llm_confirmed:
        return (2, "semgrep pattern hit + LLM confirmed")
    if semgrep_hit:
        return (1, "semgrep pattern hit (LLM not run/unconfirmed)")
    if llm_confirmed:
        return (1, "LLM confirmed (no semgrep pattern hit)")

    return (0, "no code review evidence")


# evidence_levels whose findings use config_precondition + code_review instead
# of exposure + dataflow.
NON_TAINT_EVIDENCE_LEVELS = {
    "static_pattern",
    "static_structural",
    "static_manifest",
    "static_absence",
}


def compute_evidence_dimensions(finding: dict[str, Any]) -> dict[str, Any]:
    """Compute all four evidence dimension scores for a finding.

    Returns a dict with:
      - dimensions: {exposure, dataflow, guard, completeness} → (score, rationale)
      - total_score: sum of all dimension scores (0-8)
      - max_score: 8 (maximum possible)
    """
    exposure_score, exposure_rationale = score_exposure(finding)
    dataflow_score, dataflow_rationale = score_dataflow(finding)
    guard_score, guard_rationale = score_guard(finding)
    completeness_score, completeness_rationale = score_completeness(finding)

    evidence_level = finding.get("evidence_level", "")
    if evidence_level in NON_TAINT_EVIDENCE_LEVELS:
        config_score, config_rationale = score_config_precondition(finding)
        review_score, review_rationale = score_code_review(finding)
        total = config_score + review_score + guard_score + completeness_score
        return {
            "dimensions": {
                "config_precondition": {"score": config_score, "max": 2, "rationale": config_rationale},
                "code_review": {"score": review_score, "max": 2, "rationale": review_rationale},
                "guard": {"score": guard_score, "max": 2, "rationale": guard_rationale},
                "completeness": {"score": completeness_score, "max": 2, "rationale": completeness_rationale},
            },
            "total_score": total,
            "max_score": 8,
        }

    total = exposure_score + dataflow_score + guard_score + completeness_score

    return {
        "dimensions": {
            "exposure": {"score": exposure_score, "max": 2, "rationale": exposure_rationale},
            "dataflow": {"score": dataflow_score, "max": 2, "rationale": dataflow_rationale},
            "guard": {"score": guard_score, "max": 2, "rationale": guard_rationale},
            "completeness": {"score": completeness_score, "max": 2, "rationale": completeness_rationale},
        },
        "total_score": total,
        "max_score": 8,
    }


# ─── Evidence chain builder ───


def build_evidence_chain(
    finding: dict[str, Any],
    *,
    artifact_sha: str = "",
    manifest_facts: dict[str, Any] | None = None,
) -> dict[str, Any]:
    """Build a complete evidence chain for a finding.

    The evidence chain documents:
      - Discovery: which engine(s) found the vulnerability
      - Source: where attacker-controlled data enters
      - Taint path: how data flows from source to sink
      - Sink: the dangerous API call
      - Guard: whether a sanitizer/check blocks the flow
      - Cross-validation: whether other reviewers agree
      - Confidence: overall confidence level

    Returns the finding with `evidence_chain` field added.
    """
    engines = finding.get("engines") or []
    evidence_level = finding.get("evidence_level", "")
    verdict = finding.get("verdict", "")
    source = finding.get("source") or {}
    sink = finding.get("sink") or {}
    guard = finding.get("guard") or {}
    taint_path = finding.get("taint_path") or []
    cross_validation = finding.get("cross_validation") or {}

    # ── Chain step 1: Discovery ──
    discovery_step = {
        "step": "discovery",
        "description": f"Discovered by {engines} engine(s)",
        "engines": engines,
        "evidence_level": evidence_level,
        "timestamp_note": "See run.json for timing",
    }

    # ── Chain step 2: Source ──
    source_display = source.get("display") or {}
    source_step = {
        "step": "source",
        "description": "Attacker-controlled data enters at this point",
        "location": source_display if isinstance(source_display, dict) else None,
        "engine_anchor": source.get("engine_anchor"),
    }

    # ── Chain step 3: Taint propagation ──
    # Build structured path with per-node source context when available
    path_nodes_raw = finding.get("path_nodes") or []
    taint_step = {
        "step": "taint_propagation",
        "description": f"Data flows through {len(taint_path)} intermediate step(s)" if taint_path else "No automated taint path available",
        "path": taint_path if taint_path else [],
        "path_available": bool(taint_path),
    }
    # Add structured per-node source context from path_nodes
    if path_nodes_raw:
        taint_step["path_nodes"] = _build_path_node_context(path_nodes_raw, taint_path)

    # ── Chain step 4: Sink ──
    sink_display = sink.get("display") or {}
    sink_method = sink.get("method_signature") or ""
    sink_step = {
        "step": "sink",
        "description": f"Data reaches dangerous API: {sink_method}" if sink_method else "Data reaches sink location",
        "location": sink_display if isinstance(sink_display, dict) else None,
        "method_signature": sink_method,
        "engine_anchor": sink.get("engine_anchor"),
    }

    # ── Chain step 5: Guard ──
    guard_status = guard.get("status") or "unknown"
    guard_policy = guard.get("policy") or ""
    guard_step = {
        "step": "guard",
        "description": f"Guard status: {guard_status}" + (f" (policy: {guard_policy})" if guard_policy else ""),
        "status": guard_status,
        "policy": guard_policy,
        "llm_description": guard.get("llm_description", ""),
        "proven": guard.get("proven", False),
        "proof_obligations": guard.get("proof_obligations", {}),
    }

    # ── Chain step 6: Cross-validation ──
    cv_judgment = cross_validation.get("judgment") or "not_validated"
    cv_step = {
        "step": "cross_validation",
        "description": f"Cross-validation judgment: {cv_judgment}",
        "judgment": cv_judgment,
        "reasoning": cross_validation.get("reasoning", ""),
        "confidence": cross_validation.get("confidence", ""),
    }

    # ── Build chain ──
    if evidence_level in NON_TAINT_EVIDENCE_LEVELS:
        # Config/pattern/structural/manifest scenarios have no source→sink flow.
        # Replace source/taint/sink with a config precondition + code review.
        engine_anchor = source.get("engine_anchor")
        config_step = {
            "step": "config_precondition",
            "description": "Manifest/configuration precondition for the vulnerability",
            "engine_anchor": engine_anchor,
            "location": source_display if isinstance(source_display, dict) else None,
        }
        source_rule = source_display.get("rule_id") if isinstance(source_display, dict) else ""
        sink_rule = sink_display.get("rule_id") if isinstance(sink_display, dict) else ""
        review_step = {
            "step": "code_review",
            "description": "Semgrep pattern hit reviewed for semantic confirmation",
            "semgrep_rule_id": source_rule or sink_rule,
            "llm_confirmed": bool(
                finding.get("llm_confirmed")
                or finding.get("llm_semantic_confirmed")
            ),
        }
        chain = [discovery_step, config_step, review_step, guard_step, cv_step]
    else:
        chain = [discovery_step, source_step, taint_step, sink_step, guard_step, cv_step]

    # ── Determine overall confidence ──
    confidence = _derive_confidence(evidence_level, guard_status, cv_judgment, engines)

    finding["evidence_chain"] = chain
    finding["confidence"] = confidence
    return finding


def _derive_confidence(
    evidence_level: str,
    guard_status: str,
    cv_judgment: str,
    engines: list[str],
) -> str:
    """Derive overall confidence for a finding based on evidence and validation.

    Note: This function is kept for backward compatibility but the primary
    confidence derivation now uses the multi-dimensional evidence scores.

    Returns: "high" | "medium" | "low"
    """
    # High confidence: taint path + guard evaluated + cross-validation agree
    if evidence_level == "static_taint_path" and guard_status in ("proven", "not_seen") and cv_judgment == "agree":
        return "high"

    # High confidence: taint path + guard evaluated
    if evidence_level == "static_taint_path" and guard_status in ("proven", "not_seen"):
        return "high"

    # Medium confidence: taint path, guard seen but not proven
    if evidence_level == "static_taint_path":
        return "medium"

    # Medium confidence: heuristic with source+sink
    if evidence_level in ("static_heuristic_no_taint_path", "static_manifest"):
        return "medium"

    # Medium confidence: LLM analysis with agree cross-validation
    if evidence_level == "static_llm_analysis" and cv_judgment == "agree":
        return "medium"

    # Low confidence: LLM analysis without agree
    if evidence_level in ("static_llm_analysis", "llm_gap_analysis", "static_heuristic"):
        return "low"

    # Low confidence: LLM semantic analysis (no automated taint path)
    if evidence_level == "llm_semantic_analysis":
        if cv_judgment in ("corroborated", "tool_confirmed"):
            return "medium"
        return "low"

    # Medium confidence: callgraph-verified LLM trace (DEC-028)
    # The LLM's method signatures were verified against the CallGraph,
    # providing structural evidence. This is stronger than llm_semantic_analysis
    # but still not a proven taint path.
    if evidence_level == "callgraph_verified_llm":
        if cv_judgment in ("corroborated", "tool_confirmed"):
            return "high"
        return "medium"

    # CHA reachability-confirmed heuristic (symmetric to callgraph_verified_llm)
    if evidence_level == "cha_reachable":
        if cv_judgment in ("corroborated", "tool_confirmed"):
            return "high"
        return "medium"

    # Low confidence: inconclusive or heuristic_only
    if evidence_level in ("static_incomplete", "static_absence"):
        return "low"

    return "medium"  # default


# ─── Verdict grading ───


def grade_verdict(
    finding: dict[str, Any],
    *,
    ifds_enabled: bool = False,
) -> dict[str, Any]:
    """Grade the verdict for a finding using multi-dimensional evidence scoring.

    Grading rules (DEC-026 / DEC-027 / PLAN-007):

    Four independent evidence dimensions, each scored 0-2:
      - exposure:   is the entry point actually exposed? (exported, browsable)
      - dataflow:   is there a taint path from source to sink?
      - guard:      is the vulnerability unmitigated? (no guard = 2, proven = 0)
      - completeness: was the analysis fully completed?

    Verdict determination — two-tier architecture (PLAN-007, REQ-011):

    Default path (CHA + LLM + verify, no IFDS):
      verdict ∈ {needs_review, info, heuristic_only, not_seen, inconclusive}
      - proven/suppressed are NEVER reachable on the default path
      - guard_assessment (llm_advisory) is stored in finding.extensions but
        does NOT participate in verdict computation (REQ-015)

    IFDS path (--enable-ifds, REQ-008):
      verdict can reach proven/suppressed when evidence_level == "static_taint_path"
      - proven: dataflow=2 (IFDS path), guard=2 (no guard), completeness=2, exposure≥1
      - suppressed: IFDS path + guard proven by formal_evaluator
      - IFDS failure/timeout does NOT downgrade default-path findings

    Key change from DEC-020: "proven" no longer requires ≥2 engines.
    Two engines may share call graph, SDK stubs, or lifecycle modeling
    flaws; counting them as independent evidence is unsound. Instead,
    proven requires independent evidence across all four dimensions.
    """
    evidence_level = finding.get("evidence_level", "")
    current_verdict = finding.get("verdict", "")
    guard = finding.get("guard") or {}
    guard_status = guard.get("status") or ""
    engines = finding.get("engines") or []
    cross_validation = finding.get("cross_validation") or {}
    cv_judgment = cross_validation.get("judgment") or "not_validated"

    # ── Compute multi-dimensional evidence scores ──
    evidence = compute_evidence_dimensions(finding)
    dims = evidence["dimensions"]
    total = evidence["total_score"]

    # Non-taint findings use config_precondition/code_review in place of
    # exposure/dataflow.  Those two names are only consulted on the IFDS path
    # (evidence_level == "static_taint_path"), which always carries the taint
    # dimension names, so default them to 0 here.
    exposure = dims.get("exposure", {}).get("score", 0)
    dataflow = dims.get("dataflow", {}).get("score", 0)
    guard_score = dims["guard"]["score"]
    completeness = dims["completeness"]["score"]

    # ── Two-tier verdict architecture (PLAN-007) ──
    # Determine whether IFDS path is available for this finding.
    # IFDS path = evidence_level == "static_taint_path" (from FlowDroid/AppShark).
    # Default path = all other evidence levels (LLM, callgraph_verified, heuristic).
    has_ifds_path = evidence_level == "static_taint_path"

    # ── Grading logic ──

    # Rule 1: suppressed — IFDS taint path + guard proven effective (fail-closed)
    # Only reachable on the IFDS path (formal_evaluator confirms guard).
    if has_ifds_path and guard_status == "proven":
        graded_verdict = "suppressed"

    # Rule 2: proven — IFDS taint path + all dimensions satisfied
    # Requirements:
    #   - IFDS taint path available (dataflow = 2)
    #   - exposure ≥ 1, guard = 2, completeness = 2
    #   - total ≥ 6
    # Only reachable on the IFDS path.
    elif (
        has_ifds_path
        and dataflow >= 2
        and guard_score >= 2
        and completeness >= 2
        and exposure >= 1
        and total >= 6
    ):
        graded_verdict = "proven"

    # Rule 3: IFDS taint path found but some dimensions weak → needs_review
    # (IFDS path, but not all evidence dimensions are satisfied)
    elif has_ifds_path and dataflow >= 1:
        graded_verdict = "needs_review"

    # ── Default path rules (below this line: NO proven/suppressed) ──

    # Rule 4: heuristic with source+sink → needs_review
    # DEC-028: but preserve actionable_static for pattern-based findings where
    # the API call itself IS the vulnerability (e.g., hardcoded key, ECB mode).
    # Also preserve info/fact verdicts from domain-aware filtering.
    elif evidence_level in ("static_heuristic_no_taint_path", "static_heuristic"):
        if current_verdict in ("actionable_static", "info", "fact"):
            graded_verdict = current_verdict
        else:
            graded_verdict = "needs_review"

    # Rule 5: LLM analysis → needs_review (if agree) or heuristic_only (if disagree)
    elif evidence_level == "static_llm_analysis":
        if cv_judgment == "agree":
            graded_verdict = "needs_review"
        elif cv_judgment == "disagree":
            graded_verdict = "heuristic_only"
        else:
            graded_verdict = "heuristic_only"

    # Rule 6: Gap analysis → heuristic_only (needs independent verification)
    elif evidence_level == "llm_gap_analysis":
        graded_verdict = "heuristic_only"

    # Rule 6a: LLM semantic analysis → needs_review
    # LLM read Jimple + Callgraph and produced a taint trace. No automated
    # tool confirmed the path, but the LLM has semantic evidence.
    elif evidence_level == "llm_semantic_analysis":
        graded_verdict = "needs_review"

    # Rule 6b: Callgraph-verified LLM trace → needs_review (DEC-028)
    # The LLM's method signature chain has been verified against the
    # structural CallGraph. This confirms method reachability but NOT data flow.
    elif evidence_level == "callgraph_verified_llm":
        graded_verdict = "needs_review"

    # Rule 6c: CHA reachability-confirmed heuristic → needs_review
    # Symmetric to callgraph_verified_llm (Rule 6b): both confirm method
    # reachability via the CHA callgraph, not data flow.
    elif evidence_level == "cha_reachable":
        graded_verdict = "needs_review"

    # Rule 7: manifest → preserve domain verdict, else heuristic_only.
    # Manifest configuration findings (e.g. unprotected exported component,
    # task hijacking) carry an actionable_static/info verdict from the
    # scenario's heuristic_verdict_map; only fall back to heuristic_only for
    # unrecognized verdicts.
    elif evidence_level == "static_manifest":
        if current_verdict in ("actionable_static", "info", "fact"):
            graded_verdict = current_verdict
        else:
            graded_verdict = "heuristic_only"

    # Rule 8: pattern-based → needs_review (or preserved domain verdict)
    # DEC-028: preserve actionable_static/info/fact where the API call itself
    # IS the vulnerability (e.g., ECB mode, hardcoded key, trust-all-certs).
    elif evidence_level == "static_pattern":
        if current_verdict in ("actionable_static", "info", "fact"):
            graded_verdict = current_verdict
        else:
            graded_verdict = "needs_review"

    # Rule 8a: structural capability exposure → symmetric to pattern-based.
    # The vulnerability is established by object construction/flags/export,
    # not a data-flow witness. Preserve domain-aware verdicts.
    elif evidence_level == "static_structural":
        if current_verdict in ("actionable_static", "info", "fact"):
            graded_verdict = current_verdict
        else:
            graded_verdict = "needs_review"

    # Rule 9: absence → not_seen
    elif evidence_level == "static_absence":
        graded_verdict = "not_seen"

    # Rule 10: inconclusive stays inconclusive (cannot upgrade)
    elif evidence_level == "static_incomplete":
        graded_verdict = "inconclusive"

    # Keep existing actionable_static verdict if not covered by rules.
    elif current_verdict == "actionable_static":
        graded_verdict = "actionable_static"

    else:
        graded_verdict = current_verdict  # preserve unknown verdicts

    # ── PLAN-007 invariant: default path findings NEVER get proven/suppressed ──
    if not has_ifds_path and graded_verdict in ("proven", "suppressed"):
        # Safety net: downgrade to needs_review if somehow graded above
        graded_verdict = "needs_review"

    # ── Update confidence based on multi-dimensional scores ──
    if total >= 7:
        finding["confidence"] = "high"
    elif total >= 4:
        finding["confidence"] = "medium"
    else:
        finding["confidence"] = "low"

    finding["verdict"] = graded_verdict
    # Add verdict grading metadata with multi-dimensional evidence
    finding["verdict_grading"] = {
        "original_verdict": current_verdict,
        "graded_verdict": graded_verdict,
        "evidence_dimensions": dims,
        "total_score": total,
        "max_score": evidence["max_score"],
        "grading_rules_applied": _applied_rules(
            evidence_level, engines, guard_status, cv_judgment,
            dims, total, graded_verdict,
        ),
    }
    return finding


def _applied_rules(
    evidence_level: str,
    engines: list[str],
    guard_status: str,
    cv_judgment: str,
    dims: dict[str, Any] | None = None,
    total: int | None = None,
    graded_verdict: str | None = None,
) -> list[str]:
    """Return list of grading rule IDs that were applied."""
    rules = []
    if evidence_level == "static_taint_path":
        if guard_status == "proven":
            rules.append("R1: suppressed (guard proven)")
        elif dims and total is not None:
            exposure = dims["exposure"]["score"]
            dataflow = dims["dataflow"]["score"]
            guard_s = dims["guard"]["score"]
            completeness = dims["completeness"]["score"]
            if graded_verdict == "proven":
                rules.append(
                    f"R2: proven (exposure={exposure} dataflow={dataflow} "
                    f"guard={guard_s} completeness={completeness} total={total})"
                )
            else:
                weak_dims = []
                if exposure < 1:
                    weak_dims.append(f"exposure={exposure}")
                if dataflow < 2:
                    weak_dims.append(f"dataflow={dataflow}")
                if guard_s < 2:
                    weak_dims.append(f"guard={guard_s}")
                if completeness < 2:
                    weak_dims.append(f"completeness={completeness}")
                if weak_dims:
                    rules.append(f"R3: needs_review (weak: {', '.join(weak_dims)})")
                else:
                    rules.append(f"R3: needs_review (total={total} < 6)")
        elif guard_status in ("seen_not_proven", "heuristic"):
            rules.append("R3: needs_review (guard seen but not proven)")
        else:
            rules.append("R3: needs_review (single engine)")
    elif evidence_level in ("static_heuristic_no_taint_path", "static_heuristic"):
        rules.append("R4: needs_review (heuristic)")
    elif evidence_level == "static_llm_analysis":
        rules.append(f"R5: llm_analysis (cv={cv_judgment})")
    elif evidence_level == "llm_gap_analysis":
        rules.append("R6: heuristic_only (gap analysis)")
    elif evidence_level == "llm_semantic_analysis":
        rules.append("R6a: needs_review (LLM semantic analysis)")
    elif evidence_level == "callgraph_verified_llm":
        rules.append("R6b: needs_review (callgraph-verified LLM trace)")
    elif evidence_level == "cha_reachable":
        rules.append("R6c: needs_review (CHA reachability-confirmed heuristic)")
    elif evidence_level == "static_manifest":
        rules.append("R7: manifest (config precondition + code review)")
    elif evidence_level == "static_pattern":
        rules.append("R8: pattern (config precondition + code review)")
    elif evidence_level == "static_structural":
        rules.append("R8a: structural (config precondition + code review)")
    elif evidence_level == "static_absence":
        rules.append("R9: not_seen (absence)")
    elif evidence_level == "static_incomplete":
        rules.append("R10: inconclusive")
    return rules


def _build_path_node_context(
    path_nodes: list[dict[str, Any]],
    taint_path: list[str],
) -> list[dict[str, Any]]:
    """Build structured per-node source context for the evidence chain.

    Each node gets a human-readable description with class, method, and
    the Jimple statement, plus a short label summarizing the operation.

    Args:
        path_nodes: Structured PathElement data from FlowDroid
                    (each has statement, method, access_path)
        taint_path: Raw target strings from the taint analysis
    """
    import re as _re

    result: list[dict[str, Any]] = []
    for idx, node in enumerate(path_nodes):
        method_sig = node.get("method", "")
        statement = node.get("statement", "")
        access_path = node.get("access_path", "")

        # Extract class and method name from Jimple signature
        class_name = None
        method_name = None
        short_label = statement  # fallback

        class_match = _re.match(r"<([^:]+):", method_sig)
        if class_match:
            class_name = class_match.group(1)
        method_name_match = _re.search(r"<[^:]+:\s+(.*?)\s+(\w+)\s*\(", method_sig)
        if method_name_match:
            method_name = method_name_match.group(2)

        # Build a short label from the statement
        # e.g. "$r6 = virtualinvoke $r4.<android.net.Uri: ...>" -> "Uri.getQueryParameter()"
        invoke_match = _re.search(
            r"<([\w.]+):\s+\S+\s+(\w+)\(", statement
        )
        if invoke_match:
            invoked_class = invoke_match.group(1)
            invoked_method = invoke_match.group(2)
            # Shorten class name
            short_class = invoked_class.rsplit(".", 1)[-1] if "." in invoked_class else invoked_class
            short_label = f"{short_class}.{invoked_method}()"
        elif "if " in statement:
            short_label = "branch"
        elif "goto" in statement:
            short_label = "goto"
        elif "=" in statement and "invoke" not in statement:
            short_label = "assign"

        result.append({
            "index": idx,
            "class_name": class_name,
            "method_name": method_name,
            "method_signature": method_sig,
            "statement": statement,
            "access_path": access_path,
            "label": short_label,
        })

    return result


# ─── Full pipeline: evidence chain + verdict grading ───


def apply_evidence_chain_and_verdict(
    findings: list[dict[str, Any]],
    *,
    manifest_facts: dict[str, Any] | None = None,
    artifact_sha: str = "",
) -> list[dict[str, Any]]:
    """Apply evidence chain building and verdict grading to all findings.

    This is the main entry point for Spec-007. It:
      1. Builds evidence chains for each finding
      2. Grades verdicts using the five-level system
      3. Does NOT delete any findings (Judge iron rule)

    Returns findings with evidence_chain, confidence, and graded verdict.
    """
    for f in findings:
        build_evidence_chain(f, artifact_sha=artifact_sha, manifest_facts=manifest_facts)
        grade_verdict(f)

    return findings
