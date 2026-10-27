"""Scenario reachability checker — callgraph-first architecture (Plan B).

The current pipeline runs FlowDroid's IFDS taint solver on ALL selected scenarios
in a single monolithic process.  When the solver crashes (OOM, NPE, timeout), the
entire scan loses taint evidence for every scenario — a single-point-of-failure.

This module implements the first step of Plan B: before running the expensive
solver, check which scenarios are *structurally reachable* in the callgraph.
A scenario is "reachable" when the callgraph contains a path from any of its
defined source methods to any of its defined sink methods.

The reachability check is:
  - Pure Python (no subprocess, no JVM)
  - Deterministic (same callgraph + same scenarios → same result)
  - Fast (BFS on an adjacency list, typically <1 second for 8M edges)

This produces a per-scenario triage that drives downstream decisions:

  P0 (reachable):  Source→sink path exists in callgraph.
                    → Run solver with budget (most likely to yield taint paths).

  P1 (partial):    Source or sink is reachable from entry points, but no
                    source→sink path found.
                    → Run solver with reduced budget, or LLM semantic review.

  P2 (unreachable): Neither source nor sink is in the callgraph.
                    → Skip solver entirely.  LLM-only or heuristic verdict.

Key invariant: reachability is NOT taint proof.  It confirms method-level
caller→callee edges, not data flow.  A P0 scenario may still have no taint
path (e.g., data is sanitized before reaching the sink).  A P2 scenario is
not "safe" — it means the callgraph doesn't see the path, possibly due to
reflection, native code, or CHA under-approximation.

Design decisions:
  - BFS depth limit: 20 hops.  In Android apps, source→sink paths are
    typically 2–8 hops.  20 is generous enough to catch multi-layer
    wrappers without making the search quadratic.
  - Fuzzy matching: CHA virtual dispatch resolves to concrete classes.
    The callgraph may have <B.foo()> where the scenario defines <A.foo()>.
    We use the same method-name matching strategy as callgraph_verifier.py.
  - No reflection: CHA callgraph does not include reflective calls.
    Scenarios relying on reflection will appear P2 (unreachable) unless
    the LLM provides semantic evidence.
"""
from __future__ import annotations

import logging
from dataclasses import dataclass
from pathlib import Path
from typing import Any

from ampkit_static.callgraph_verifier import (
    _method_name,
    _short_sig,
    load_callgraph_edges,
)
from ampkit_static.scenario_pack import ScenarioConfig

logger = logging.getLogger("ampkit_static.scenario_reachability")

# Maximum BFS depth for reachability search.
# Android source→sink paths are typically 2–8 hops; 20 is generous.
MAX_BFS_DEPTH = 20


@dataclass
class ScenarioReachability:
    """Reachability result for a single scenario."""

    scenario_id: str
    priority: str  # "P0" | "P1" | "P2"
    reachable: bool  # True if source→sink path exists (P0)
    reachable_sources: list[str]  # Source sigs found in the callgraph
    reachable_sinks: list[str]  # Sink sigs found in the callgraph
    path_hints: list[dict[str, str]]  # [{"source": sig, "sink": sig, "depth": N}]
    unreachable_sources: list[str]  # Source sigs NOT in the callgraph
    unreachable_sinks: list[str]  # Sink sigs NOT in the callgraph
    reason: str  # Human-readable explanation
    has_dataflow_model: bool  # Whether the scenario has sources+sinks defined

    def to_dict(self) -> dict[str, Any]:
        return {
            "scenario_id": self.scenario_id,
            "priority": self.priority,
            "reachable": self.reachable,
            "reachable_sources": self.reachable_sources,
            "reachable_sinks": self.reachable_sinks,
            "path_hints": self.path_hints,
            "unreachable_sources": self.unreachable_sources,
            "unreachable_sinks": self.unreachable_sinks,
            "reason": self.reason,
            "has_dataflow_model": self.has_dataflow_model,
        }


def _sig_in_callgraph(
    sig: str,
    callgraph_edges: dict[str, set[str]],
    callgraph_callees: set[str] | None = None,
) -> bool:
    """Check whether a method signature appears in the callgraph.

    A method is "in the callgraph" if it appears as either a caller or a callee.
    We also check fuzzy matches (method-name only) for CHA virtual dispatch.

    Args:
        sig: Jimple method signature.
        callgraph_edges: Adjacency list (caller → set of callees).
        callgraph_callees: Pre-computed set of all callee signatures
            (for fast reverse lookup).  If None, computed on the fly.
    """
    # Exact match as caller
    if sig in callgraph_edges:
        return True

    # Exact match as callee
    if callgraph_callees is not None:
        if sig in callgraph_callees:
            return True
    else:
        for callees in callgraph_edges.values():
            if sig in callees:
                return True

    # Fuzzy match: method name only (CHA virtual dispatch)
    method_name = _method_name(sig)
    if not method_name or method_name == sig:
        return False

    # Check callers with same method name
    for caller in callgraph_edges:
        if _method_name(caller) == method_name:
            return True

    # Check callees with same method name
    if callgraph_callees is not None:
        for callee_sig in callgraph_callees:
            if _method_name(callee_sig) == method_name:
                return True
    else:
        for callees in callgraph_edges.values():
            for callee in callees:
                if _method_name(callee) == method_name:
                    return True

    return False


def _bfs_reachability(
    start_sigs: list[str],
    target_sigs: list[str],
    callgraph_edges: dict[str, set[str]],
    reverse_edges: dict[str, set[str]] | None = None,
    short_sig_index: dict[str, set[str]] | None = None,
    max_depth: int = MAX_BFS_DEPTH,
    max_visited: int = 50_000,
) -> list[dict[str, Any]]:
    """BFS from start signatures to find reachable target signatures.

    Important: In Android callgraphs, source methods (e.g., Intent.getData())
    are CALLEES, not callers. The BFS must start from the CALLERS of the
    source methods, then traverse forward through the callgraph to reach
    the target (sink) methods.

    Strategy:
      1. For each source signature, find its callers via reverse_edges
      2. BFS forward from those callers to find any target (sink) signature
      3. If a source is also a caller (e.g., getIntent()), BFS from it directly

    Returns a list of path hints: [{"source": start_sig, "sink": target_sig, "depth": N}]
    for each target that was reached from any start signature.

    The BFS explores both forward (caller→callee) and uses fuzzy matching
    for CHA virtual dispatch resolution.

    Uses collections.deque for O(1) popleft (vs list.pop(0) which is O(N)).
    Limits visited nodes to max_visited to prevent runaway BFS on huge CHA graphs.
    """
    from collections import deque
    # Build reverse edges if not provided
    if reverse_edges is None:
        reverse_edges: dict[str, set[str]] = {}
        for caller, callees in callgraph_edges.items():
            for callee in callees:
                reverse_edges.setdefault(callee, set()).add(caller)

    # Build short_sig → set of full signatures index for O(1) fuzzy lookup.
    # This avoids O(N) scanning of all callgraph entries on every BFS step.
    if short_sig_index is None:
        short_sig_index: dict[str, set[str]] = {}
        for sig in callgraph_edges:
            ss = _short_sig(sig)
            short_sig_index.setdefault(ss, set()).add(sig)

    # Build a set of target method names for fuzzy matching
    target_set = set(target_sigs)
    target_method_names: dict[str, str] = {}
    for t in target_sigs:
        mn = _method_name(t)
        if mn and mn != t:
            target_method_names[mn] = t

    results: list[dict[str, Any]] = []
    found_targets: set[str] = set()

    for start_sig in start_sigs:
        # Find the starting points for BFS:
        # If the source is a caller (has outgoing edges), start from it directly.
        # If the source is a callee (has callers), start from its callers.
        # This handles both getIntent() (which is a standalone call) and
        # getData() (which is called from within a method).
        bfs_roots: list[tuple[str, int]] = []
        if start_sig in callgraph_edges:
            # Source is a caller — start BFS from it
            bfs_roots.append((start_sig, 0))
        # Also add callers of the source (reverse lookup)
        for caller in reverse_edges.get(start_sig, set()):
            bfs_roots.append((caller, 0))
        # Also add fuzzy callers (same method name)
        start_mn = _method_name(start_sig)
        if start_mn and start_mn != start_sig:
            for caller in reverse_edges:
                if _method_name(caller) == start_mn and caller != start_sig:
                    for rc in reverse_edges.get(caller, set()):
                        bfs_roots.append((rc, 0))

        if not bfs_roots:
            continue

        # BFS from all roots (using deque for O(1) popleft)
        visited: set[str] = set()
        queue: deque[tuple[str, int]] = deque()

        for root, depth in bfs_roots:
            if root not in visited:
                visited.add(root)
                queue.append((root, depth))

        while queue:
            if len(visited) > max_visited:
                break  # Safety limit for huge CHA graphs
            current, depth = queue.popleft()
            if depth >= max_depth:
                continue

            # Get callees of current node (exact match)
            callees = set(callgraph_edges.get(current, set()))

            # Fuzzy match: if current's short sig matches other callers in
            # the callgraph, add their callees too. Use the pre-built index
            # instead of scanning all entries.
            current_short = _short_sig(current)
            for fuzzy_caller in short_sig_index.get(current_short, set()):
                if fuzzy_caller != current:
                    callees |= callgraph_edges.get(fuzzy_caller, set())

            for callee in callees:
                # Check exact target match
                if callee in target_set and callee not in found_targets:
                    found_targets.add(callee)
                    results.append({
                        "source": start_sig,
                        "sink": callee,
                        "depth": depth + 1,
                    })

                # Check fuzzy target match (method name)
                callee_mn = _method_name(callee)
                if callee_mn and callee_mn in target_method_names:
                    matched_target = target_method_names[callee_mn]
                    if matched_target not in found_targets:
                        found_targets.add(matched_target)
                        results.append({
                            "source": start_sig,
                            "sink": matched_target,
                            "depth": depth + 1,
                            "fuzzy": True,
                        })

                # Continue BFS
                if callee not in visited:
                    visited.add(callee)
                    queue.append((callee, depth + 1))

    return results


def check_scenario_reachability(
    callgraph_edges: dict[str, set[str]],
    scenarios: list[ScenarioConfig],
    *,
    max_depth: int = MAX_BFS_DEPTH,
) -> list[ScenarioReachability]:
    """Check callgraph reachability for each scenario.

    For each scenario, determines whether its defined source methods can reach
    its defined sink methods through the callgraph.  This is a structural
    (caller→callee) check, NOT a taint proof.

    Args:
        callgraph_edges: Adjacency list from load_callgraph_edges().
            Maps caller method signatures to sets of callee method signatures.
        scenarios: List of ScenarioConfig objects to check.
        max_depth: Maximum BFS depth (default: 20).

    Returns:
        List of ScenarioReachability objects, one per scenario.
        Scenarios without dataflow models (no sources+sinks) get P2 with
        reachable=False, has_dataflow_model=False.
    """
    # Pre-compute the set of all callee signatures for fast reverse lookup.
    # This avoids O(N) scanning of all edges for every signature check.
    all_callees: set[str] = set()
    # Also build reverse edges (callee → set of callers) for BFS root discovery.
    # Source methods are callees, so BFS must start from their callers.
    reverse_edges: dict[str, set[str]] = {}
    # Build short_sig → set of full signatures index for O(1) fuzzy lookup in BFS.
    short_sig_index: dict[str, set[str]] = {}
    for caller, callees in callgraph_edges.items():
        all_callees.update(callees)
        ss = _short_sig(caller)
        short_sig_index.setdefault(ss, set()).add(caller)
        for callee in callees:
            reverse_edges.setdefault(callee, set()).add(caller)

    results: list[ScenarioReachability] = []

    for scenario in scenarios:
        sources = scenario.flowdroid_source_signatures
        sinks = scenario.flowdroid_sink_signatures

        # Scenarios without dataflow models are always P2
        if not sources and not sinks:
            results.append(ScenarioReachability(
                scenario_id=scenario.scenario_id,
                priority="P2",
                reachable=False,
                reachable_sources=[],
                reachable_sinks=[],
                path_hints=[],
                unreachable_sources=[],
                unreachable_sinks=[],
                reason="no dataflow model (no sources/sinks defined)",
                has_dataflow_model=False,
            ))
            continue

        # Check which sources and sinks are present in the callgraph
        reachable_sources = [
            s for s in sources
            if _sig_in_callgraph(s, callgraph_edges, all_callees)
        ]
        unreachable_sources = [s for s in sources if s not in reachable_sources]

        reachable_sinks = [
            s for s in sinks
            if _sig_in_callgraph(s, callgraph_edges, all_callees)
        ]
        unreachable_sinks = [s for s in sinks if s not in reachable_sinks]

        # BFS from sources to sinks (using reverse edges for source caller discovery)
        path_hints = _bfs_reachability(
            reachable_sources,
            sinks,
            callgraph_edges,
            reverse_edges=reverse_edges,
            short_sig_index=short_sig_index,
            max_depth=max_depth,
        )

        # Determine priority
        if path_hints:
            priority = "P0"
            reachable = True
            reason = (
                f"source→sink reachable: {len(path_hints)} path(s) found "
                f"(depths: {', '.join(str(h['depth']) for h in path_hints[:5])})"
            )
            # Update reachable_sinks with those actually reached
            reached_sink_sigs = {h["sink"] for h in path_hints}
            reachable_sinks = [s for s in sinks if s in reached_sink_sigs]
            unreachable_sinks = [s for s in sinks if s not in reached_sink_sigs]
        elif reachable_sources or reachable_sinks:
            priority = "P1"
            reachable = False
            parts = []
            if reachable_sources:
                parts.append(f"{len(reachable_sources)}/{len(sources)} sources in callgraph")
            if reachable_sinks:
                parts.append(f"{len(reachable_sinks)}/{len(sinks)} sinks in callgraph")
            reason = f"partial reachability: {'; '.join(parts)} — no source→sink path"
        else:
            priority = "P2"
            reachable = False
            reason = "neither sources nor sinks found in callgraph"

        results.append(ScenarioReachability(
            scenario_id=scenario.scenario_id,
            priority=priority,
            reachable=reachable,
            reachable_sources=reachable_sources,
            reachable_sinks=reachable_sinks,
            path_hints=path_hints,
            unreachable_sources=unreachable_sources,
            unreachable_sinks=unreachable_sinks,
            reason=reason,
            has_dataflow_model=True,
        ))

        logger.debug(
            f"scenario {scenario.scenario_id}: priority={priority}, "
            f"sources={len(reachable_sources)}/{len(sources)}, "
            f"sinks={len(reachable_sinks)}/{len(sinks)}, "
            f"paths={len(path_hints)}"
        )

    return results


def check_scenario_reachability_from_file(
    callgraph_json_path: Path,
    scenarios: list[ScenarioConfig],
    *,
    max_depth: int = MAX_BFS_DEPTH,
) -> list[ScenarioReachability]:
    """Convenience wrapper: load callgraph from JSON, then check reachability.

    Args:
        callgraph_json_path: Path to callgraph_edges.jsonl (or .json).
        scenarios: List of ScenarioConfig objects.
        max_depth: Maximum BFS depth.

    Returns:
        List of ScenarioReachability objects.
    """
    callgraph_edges = load_callgraph_edges(Path(callgraph_json_path))
    if not callgraph_edges:
        logger.warning(
            f"callgraph edges empty or not found at {callgraph_json_path}; "
            f"all scenarios will be P2"
        )
        return [
            ScenarioReachability(
                scenario_id=sc.scenario_id,
                priority="P2",
                reachable=False,
                reachable_sources=[],
                reachable_sinks=[],
                path_hints=[],
                unreachable_sources=sc.flowdroid_source_signatures,
                unreachable_sinks=sc.flowdroid_sink_signatures,
                reason="callgraph not available",
                has_dataflow_model=bool(
                    sc.flowdroid_source_signatures or sc.flowdroid_sink_signatures
                ),
            )
            for sc in scenarios
        ]

    return check_scenario_reachability(
        callgraph_edges,
        scenarios,
        max_depth=max_depth,
    )


# ─── Aggregate helpers ───


def summarize_reachability(
    results: list[ScenarioReachability],
) -> dict[str, Any]:
    """Produce a summary of scenario reachability results.

    Returns a dict with:
      - total: total number of scenarios
      - p0_count: number of P0 scenarios (source→sink reachable)
      - p1_count: number of P1 scenarios (partial reachability)
      - p2_count: number of P2 scenarios (unreachable)
      - p0_scenario_ids: list of P0 scenario IDs
      - p1_scenario_ids: list of P1 scenario IDs
      - p2_scenario_ids: list of P2 scenario IDs
      - solver_candidates: scenarios that should get solver budget (P0 + P1)
    """
    p0 = [r for r in results if r.priority == "P0"]
    p1 = [r for r in results if r.priority == "P1"]
    p2 = [r for r in results if r.priority == "P2"]

    return {
        "total": len(results),
        "p0_count": len(p0),
        "p1_count": len(p1),
        "p2_count": len(p2),
        "p0_scenario_ids": [r.scenario_id for r in p0],
        "p1_scenario_ids": [r.scenario_id for r in p1],
        "p2_scenario_ids": [r.scenario_id for r in p2],
        "solver_candidates": [r.scenario_id for r in p0 + p1],
    }


# ─── Path hint for pipeline integration ───


def solver_scenario_filter(
    reachability_results: list[ScenarioReachability],
    selected_scenario_ids: list[str],
) -> dict[str, str]:
    """Determine per-scenario solver budget allocation based on reachability.

    Returns a dict mapping scenario_id → solver_action:
      - "run_full": P0 scenario — run solver with full budget
      - "run_reduced": P1 scenario — run solver with reduced budget
      - "skip": P2 scenario — skip solver, use LLM/heuristic only
      - "no_dataflow_model": scenario has no sources/sinks

    This is the bridge between the reachability check and the pipeline's
    solver decision logic.
    """
    reachability_map = {r.scenario_id: r for r in reachability_results}
    result: dict[str, str] = {}

    for scenario_id in selected_scenario_ids:
        r = reachability_map.get(scenario_id)
        if r is None:
            # Scenario not in reachability results — default to full run
            result[scenario_id] = "run_full"
            continue

        if not r.has_dataflow_model:
            result[scenario_id] = "no_dataflow_model"
        elif r.priority == "P0":
            result[scenario_id] = "run_full"
        elif r.priority == "P1":
            result[scenario_id] = "run_reduced"
        else:
            result[scenario_id] = "skip"

    return result
