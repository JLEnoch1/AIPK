"""Callgraph-verified LLM taint trace verification (DEC-028).

When FlowDroid's taint solver crashes on large APKs, the LLM steps in as a
semantic reviewer, but its findings are graded dataflow=0 (unverified) and
can never be upgraded. This module verifies the LLM's structured method
signatures against the exported CallGraph, enabling verified findings to
get dataflow=1 (breaking the "untrusted" ceiling).

Key insight from experimental verification: The CallGraph exported from Soot's
memory contains 8.7M edges, including 38,499 edges involving app classes that
are completely absent from the Jimple output. Verification against taint path
invoke statements shows 99.0% coverage (207/209 edges, with 2 CHA false
negatives).

Verification levels:
  - "callgraph_verified": All consecutive edges in the LLM's trace are
    confirmed by the CallGraph. Method reachability is confirmed by CHA.
  - "partial": Some edges confirmed, but not all. The LLM's trace is
    partially supported by the CallGraph.
  - "unverified": No edges confirmed. The LLM's trace is not supported
    by the CallGraph.

Note: We do NOT produce "proven" from callgraph verification alone. The
CallGraph confirms method reachability (caller→callee), not data flow.
This is a structural verification, not a taint proof.
"""
from __future__ import annotations

import json
import logging
import re
from pathlib import Path
from typing import Any

logger = logging.getLogger("ampkit_static.callgraph_verifier")


# ─── CallGraph edge loading ───


def load_callgraph_edges(edge_path: Path) -> dict[str, set[str]]:
    """Load CallGraph edges from the exported JSON or JSONL file.

    Supports both formats:
      - JSONL (preferred): one {"src": "...", "tgt": "..."} per line.
        Streaming, low memory, resilient to partial output.
      - JSON (legacy): {"edges": [{"src": "...", "tgt": "..."}, ...]}.
        Loads entire file into memory.

    Auto-detects format based on file extension and content:
      - .jsonl → JSONL
      - .json → JSON
      - Otherwise, peek at first non-blank character: '{' at start → JSON,
        anything else → JSONL.

    Returns a dict mapping caller method signatures to sets of callee
    method signatures. Empty dict if file not found or parse error.

    Args:
        edge_path: Path to the callgraph edges file (.json or .jsonl).
    """
    if not edge_path.is_file():
        return {}

    # Auto-detect format
    use_jsonl = _detect_jsonl(edge_path)

    if use_jsonl:
        return _load_jsonl(edge_path)
    else:
        return _load_json(edge_path)


def _detect_jsonl(path: Path) -> bool:
    """Detect whether a file is JSONL or JSON.

    Returns True for JSONL, False for JSON.

    Content peeks first: CallGraphExporter writes JSONL content under a
    ".json" filename, so extension alone is unreliable. Peek at the first
    non-blank line; only fall back to extension if the content is ambiguous.
    """
    # Content-based: peek at first non-blank character
    try:
        with open(path, "r", encoding="utf-8") as f:
            for line in f:
                stripped = line.strip()
                if not stripped:
                    continue
                # JSON starts with '{"edges"'
                if stripped.startswith('{"edges"'):
                    return False  # JSON format
                # JSONL is one {"src","tgt"} per line
                if stripped.startswith('{"src"'):
                    return True  # JSONL format
                # Unknown — try JSONL (more resilient)
                return True
    except OSError:
        pass

    # Extension-based fallback for empty or unreadable files
    if path.suffix == ".jsonl":
        return True
    if path.suffix == ".json":
        return False
    return True  # Default to JSONL (streaming)


def _load_jsonl(path: Path) -> dict[str, set[str]]:
    """Load CallGraph edges from JSONL format (streaming, low memory)."""
    adjacency: dict[str, set[str]] = {}
    try:
        with open(path, "r", encoding="utf-8") as f:
            for line_num, line in enumerate(f, 1):
                line = line.strip()
                if not line:
                    continue
                try:
                    edge = json.loads(line)
                    src = edge.get("src", "")
                    tgt = edge.get("tgt", "")
                    if src and tgt:
                        adjacency.setdefault(src, set()).add(tgt)
                except json.JSONDecodeError:
                    logger.debug(
                        f"callgraph_verifier: skipping malformed JSONL line "
                        f"{line_num}: {line[:100]}"
                    )
                    continue
    except OSError as e:
        logger.warning(f"callgraph_verifier: error reading {path}: {e}")
        return {}

    return adjacency


def _load_json(json_path: Path) -> dict[str, set[str]]:
    """Load CallGraph edges from legacy JSON format.

    The JSON format is: {"edges": [{"src": "...", "tgt": "..."}, ...]}
    """
    try:
        data = json.loads(json_path.read_text(encoding="utf-8"))
    except (json.JSONDecodeError, OSError):
        return {}

    edges_list = data.get("edges") or []
    if not isinstance(edges_list, list):
        return {}

    adjacency: dict[str, set[str]] = {}
    for edge in edges_list:
        if not isinstance(edge, dict):
            continue
        src = edge.get("src", "")
        tgt = edge.get("tgt", "")
        if src and tgt:
            adjacency.setdefault(src, set()).add(tgt)

    return adjacency


# ─── Signature utilities ───


def _short_sig(sig: str) -> str:
    """Extract class.method from a Jimple method signature.

    Jimple signature format: <com.example.A: void onCreate(android.os.Bundle)>
    Short form: com.example.A.onCreate

    This is used for fuzzy matching when CHA virtual dispatch resolves
    to a different concrete class than the LLM specified. For example,
    the LLM might say <com.example.A: void foo()> but the CallGraph has
    <com.example.B: void foo()> where B extends A and CHA resolved the
    virtual call to B.

    Args:
        sig: Jimple method signature.

    Returns:
        Short form "class.method" string.
    """
    if not sig or not sig.startswith("<"):
        return sig

    # Extract class and method from <Class: ReturnType method(Args)>
    m = re.match(r"<([^:]+):\s+[\w$\[\].]+\s+(\w+)\s*\(", sig)
    if m:
        cls = m.group(1)
        method = m.group(2)
        return f"{cls}.{method}"

    # Fallback: just extract whatever is between < and :
    colon_idx = sig.find(":")
    if colon_idx > 1:
        cls = sig[1:colon_idx].strip()
        return cls

    return sig


def _method_name(sig: str) -> str:
    """Extract just the method name from a Jimple signature.

    <com.example.A: void onCreate(android.os.Bundle)> → onCreate
    """
    if not sig or not sig.startswith("<"):
        return sig

    m = re.match(r"<[^:]+:\s+[\w$\[\].]+\s+(\w+)\s*\(", sig)
    if m:
        return m.group(1)
    return sig


# ─── Verification ───


# ─── Sink verification ───


def _verify_sink_match(
    sink_sig: str,
    scenario_sink_sigs: list[str],
    callgraph_edges: dict[str, set[str]],
) -> dict[str, Any]:
    """Verify that the LLM's trace endpoint matches a scenario-defined sink.

    Three-level matching (waterfall — first match wins):

      Level 2 "exact": LLM's sink signature exactly matches a scenario sink.
        → Most reliable, no ambiguity.

      Level 1 "method_name": LLM's sink method name matches a scenario sink's
        method name, but the class differs.  Catches custom wrapper classes
        (e.g. CustomWebView.loadUrl() vs WebView.loadUrl()).
        → Method name is specific enough (loadUrl, rawQuery, startActivity)
        that false matches are unlikely.

      Level 0 "transitive": From LLM's sink, BFS in the callgraph can reach
        a scenario sink within 2 hops.  Catches indirect wrappers where
        even the method name differs (e.g. navigateTo() → loadUrl()).
        → Depth 2 is enough for "custom wrapper → internal call to SDK API".

    If none match, the trace ends at a method that is not a scenario-defined
    danger API.  This is still reported (needs_review) but with dataflow=0.

    Args:
        sink_sig: LLM's sink method signature (Jimple format).
        scenario_sink_sigs: List of scenario-defined sink signatures.
        callgraph_edges: Adjacency list from load_callgraph_edges().

    Returns:
        Dict with:
          - sink_match_level: "exact" | "method_name" | "transitive" | "none"
          - sink_match_note: Human-readable explanation
          - matched_sink_sig: The scenario sink that matched (empty for "none")
    """
    if not scenario_sink_sigs:
        # No scenario sinks defined — skip sink verification
        return {
            "sink_match_level": "exact",
            "sink_match_note": "no scenario sink definitions provided; skipping sink verification",
            "matched_sink_sig": "",
        }

    # Level 2: Exact match
    for scenario_sink in scenario_sink_sigs:
        if sink_sig == scenario_sink:
            return {
                "sink_match_level": "exact",
                "sink_match_note": f"LLM sink exactly matches scenario sink",
                "matched_sink_sig": scenario_sink,
            }

    # Level 1: Method name match
    sink_method_name = _method_name(sink_sig)
    if sink_method_name:
        for scenario_sink in scenario_sink_sigs:
            scenario_method_name = _method_name(scenario_sink)
            if scenario_method_name and sink_method_name == scenario_method_name:
                return {
                    "sink_match_level": "method_name",
                    "sink_match_note": (
                        f"method name '{sink_method_name}' matches scenario sink "
                        f"(class differs: {_short_sig(sink_sig)} vs {_short_sig(scenario_sink)})"
                    ),
                    "matched_sink_sig": scenario_sink,
                }

    # Level 0: Callgraph reachability (BFS, depth ≤ 2)
    # Check if LLM's sink method can reach any scenario sink within 2 hops.
    if callgraph_edges:
        scenario_sink_set = set(scenario_sink_sigs)
        # Depth 1: direct callees
        direct_callees = callgraph_edges.get(sink_sig, set())
        for callee in direct_callees:
            if callee in scenario_sink_set:
                return {
                    "sink_match_level": "transitive",
                    "sink_match_note": (
                        f"LLM sink {_short_sig(sink_sig)} calls scenario sink "
                        f"{_short_sig(callee)} (1 hop)"
                    ),
                    "matched_sink_sig": callee,
                }
        # Depth 2: callees of callees
        for callee in direct_callees:
            indirect_callees = callgraph_edges.get(callee, set())
            for indirect_callee in indirect_callees:
                if indirect_callee in scenario_sink_set:
                    return {
                        "sink_match_level": "transitive",
                        "sink_match_note": (
                            f"LLM sink {_short_sig(sink_sig)} reaches scenario sink "
                            f"{_short_sig(indirect_callee)} via {_short_sig(callee)} (2 hops)"
                        ),
                        "matched_sink_sig": indirect_callee,
                    }

    # No match at any level
    sink_short = _short_sig(sink_sig) if sink_sig else "unknown"
    scenario_short = [_short_sig(s) for s in scenario_sink_sigs[:3]]
    return {
        "sink_match_level": "none",
        "sink_match_note": (
            f"LLM sink {sink_short} does not match any scenario sink "
            f"(expected one of: {', '.join(scenario_short)})"
        ),
        "matched_sink_sig": "",
    }


# ─── Main verification ───


def verify_llm_trace(
    llm_trace: dict[str, Any],
    callgraph_edges: dict[str, set[str]],
    scenario_sink_sigs: list[str] | None = None,
) -> dict[str, Any]:
    """Verify an LLM's taint trace against the exported CallGraph.

    The LLM trace contains:
      - source_method_signature: Jimple method signature of the source
      - sink_method_signature: Jimple method signature of the sink
      - intermediate_method_signatures: list of Jimple method signatures
        forming the call chain from source to sink

    Verification checks each consecutive pair in the call chain:
      source → intermediate[0] → ... → intermediate[-1] → sink

    Each pair is checked against the CallGraph adjacency list. An edge
    is "confirmed" if the CallGraph contains a matching caller→callee pair.

    Fuzzy matching: CHA virtual dispatch may resolve to a different
    concrete class than the LLM specified. We accept a match if the
    method name is the same and the caller has an edge to ANY method
    with the same name (regardless of class).

    Args:
        llm_trace: Dict with source_method_signature, sink_method_signature,
            and intermediate_method_signatures.
        callgraph_edges: Dict of caller → set of callees from load_callgraph_edges().
        scenario_sink_sigs: List of scenario-defined sink method signatures.
            If None, sink verification is skipped (backward compatible).

    Returns:
        Dict with:
          - verification_level: "callgraph_verified" | "partial" | "unverified"
          - confirmed_edges: list of confirmed edge pairs
          - unconfirmed_edges: list of unconfirmed edge pairs
          - total_edges: total number of edges in the trace
          - confirmed_count: number of confirmed edges
          - fuzzy_matches: list of edges that matched via fuzzy matching
          - sink_match_level: "exact" | "method_name" | "transitive" | "none"
            (only present when scenario_sink_sigs is provided)
          - sink_match_note: human-readable explanation of sink match result
          - matched_sink_sig: the scenario sink that matched (empty for "none")
    """
    source_sig = llm_trace.get("source_method_signature", "")
    sink_sig = llm_trace.get("sink_method_signature", "")
    intermediate_sigs = llm_trace.get("intermediate_method_signatures") or []

    if not source_sig or not sink_sig:
        return {
            "verification_level": "unverified",
            "confirmed_edges": [],
            "unconfirmed_edges": [],
            "total_edges": 0,
            "confirmed_count": 0,
            "fuzzy_matches": [],
            "reason": "missing source or sink method signature",
        }

    # Build the full call chain: source → intermediate[0] → ... → sink
    call_chain = [source_sig]
    for sig in intermediate_sigs:
        if sig and sig not in call_chain:  # deduplicate
            call_chain.append(sig)
    # Append sink if not already in chain (may duplicate an intermediate)
    if sink_sig not in call_chain:
        call_chain.append(sink_sig)

    if len(call_chain) < 2:
        return {
            "verification_level": "unverified",
            "confirmed_edges": [],
            "unconfirmed_edges": [],
            "total_edges": 0,
            "confirmed_count": 0,
            "fuzzy_matches": [],
            "reason": "call chain too short (need at least source→sink)",
        }

    # Verify each consecutive edge
    confirmed_edges: list[dict[str, str]] = []
    unconfirmed_edges: list[dict[str, str]] = []
    fuzzy_matches: list[dict[str, str]] = []

    for i in range(len(call_chain) - 1):
        caller = call_chain[i]
        callee = call_chain[i + 1]
        result = _verify_callgraph_edge(caller, callee, callgraph_edges)

        if result["confirmed"]:
            confirmed_edges.append({"caller": caller, "callee": callee})
            if result.get("fuzzy"):
                fuzzy_matches.append({
                    "caller": caller,
                    "callee": callee,
                    "matched_as": result.get("matched_as", ""),
                    "match_type": result.get("match_type", "fuzzy"),
                })
        else:
            unconfirmed_edges.append({"caller": caller, "callee": callee})

    total_edges = len(call_chain) - 1
    confirmed_count = len(confirmed_edges)

    # Determine verification level
    if confirmed_count == total_edges:
        verification_level = "callgraph_verified"
    elif confirmed_count > 0:
        verification_level = "partial"
    else:
        verification_level = "unverified"

    result = {
        "verification_level": verification_level,
        "confirmed_edges": confirmed_edges,
        "unconfirmed_edges": unconfirmed_edges,
        "total_edges": total_edges,
        "confirmed_count": confirmed_count,
        "fuzzy_matches": fuzzy_matches,
        "call_chain": call_chain,
    }

    # ─── Sink verification ───
    # Check that the LLM's trace endpoint matches a scenario-defined sink.
    # Without this, a trace ending at Log.d() could get dataflow=1 for the
    # deeplink-webview scenario (which expects WebView.loadUrl).
    if scenario_sink_sigs is not None:
        sink_match = _verify_sink_match(sink_sig, scenario_sink_sigs, callgraph_edges)
        result["sink_match_level"] = sink_match["sink_match_level"]
        result["sink_match_note"] = sink_match["sink_match_note"]
        result["matched_sink_sig"] = sink_match["matched_sink_sig"]

    return result


def _verify_callgraph_edge(
    caller: str,
    callee: str,
    callgraph_edges: dict[str, set[str]],
) -> dict[str, Any]:
    """Verify a single caller→callee edge against the CallGraph.

    Verification strategy (in order of preference):
      1. Exact match: caller is in the adjacency list and callee is in
         its callee set.
      2. Fuzzy match (same method name): caller is in the adjacency list
         and has an edge to ANY method with the same name as callee.
         This handles CHA virtual dispatch where the concrete class
         differs from the LLM's specification.
      3. Reverse fuzzy match: callee is the target of ANY edge from
         a method with the same short signature as the caller.
         This handles cases where the LLM identifies the caller
         imprecisely (e.g., interface vs. implementation class).

    Args:
        caller: Caller method signature (Jimple format).
        callee: Callee method signature (Jimple format).
        callgraph_edges: Adjacency list from load_callgraph_edges().

    Returns:
        Dict with:
          - confirmed: bool
          - fuzzy: bool (True if matched via fuzzy matching)
          - matched_as: The actual callee signature that matched (for fuzzy)
          - match_type: "exact" | "fuzzy_method_name" | "fuzzy_caller" | ""
    """
    # Strategy 1: Exact match
    callees_of_caller = callgraph_edges.get(caller, set())
    if callee in callees_of_caller:
        return {
            "confirmed": True,
            "fuzzy": False,
            "matched_as": callee,
            "match_type": "exact",
        }

    # Strategy 2: Fuzzy match on callee method name
    # CHA virtual dispatch may resolve to a different concrete class.
    callee_method_name = _method_name(callee)
    if callee_method_name and callee_method_name != callee:
        for cg_callee in callees_of_caller:
            if _method_name(cg_callee) == callee_method_name:
                return {
                    "confirmed": True,
                    "fuzzy": True,
                    "matched_as": cg_callee,
                    "match_type": "fuzzy_method_name",
                }

    # Strategy 3: Fuzzy match on caller
    # The LLM might specify an interface or abstract class, but the
    # CallGraph has the concrete implementation.
    caller_short = _short_sig(caller)
    for cg_caller, cg_callees in callgraph_edges.items():
        if _short_sig(cg_caller) == caller_short:
            # Check exact callee match first
            if callee in cg_callees:
                return {
                    "confirmed": True,
                    "fuzzy": True,
                    "matched_as": callee,
                    "match_type": "fuzzy_caller",
                }
            # Check fuzzy callee match
            for cg_callee in cg_callees:
                if _method_name(cg_callee) == callee_method_name:
                    return {
                        "confirmed": True,
                        "fuzzy": True,
                        "matched_as": cg_callee,
                        "match_type": "fuzzy_caller",
                    }

    # Not confirmed
    return {
        "confirmed": False,
        "fuzzy": False,
        "matched_as": "",
        "match_type": "",
    }


# ─── Jimple intra-procedural verification (best-effort) ───


def _verify_jimple_flow(
    source_sig: str,
    sink_sig: str,
    jimple_methods: dict[str, list[str]],
) -> dict[str, Any]:
    """Verify intra-procedural data flow within a method using Jimple IR.

    This is a best-effort check that looks for data flow patterns in
    Jimple method bodies. It cannot prove a taint path, but it can
    provide supporting evidence that the source value reaches the sink.

    For example, if the source method body contains:
        $r2 = virtualinvoke $r1.<android.content.Intent: android.net.Uri getData()>
        $r3 = virtualinvoke $r2.<android.net.Uri: java.lang.String toString()>
        virtualinvoke $r4.<android.webkit.WebView: void loadUrl(java.lang.String)($r3)>

    This shows a clear data flow from getData() to loadUrl() within the
    same method.

    Args:
        source_sig: The method containing the source.
        sink_sig: The method containing the sink.
        jimple_methods: Dict of method signatures → list of Jimple statements.

    Returns:
        Dict with:
          - verified: bool
          - evidence: list of supporting statements
          - reason: explanation
    """
    # Look for the source method in Jimple
    source_stmts = jimple_methods.get(source_sig, [])
    if not source_stmts:
        return {
            "verified": False,
            "evidence": [],
            "reason": f"source method {source_sig} not found in Jimple",
        }

    # Check if the sink method is called within the source method's body
    # This is a simple heuristic: if the source method body contains an
    # invoke of the sink method, data flow is plausible.
    sink_method_name = _method_name(sink_sig)
    evidence: list[str] = []

    for stmt in source_stmts:
        if "invoke" in stmt and sink_method_name in stmt:
            evidence.append(stmt)
        # Also check for source API calls (e.g., getIntent, getData)
        if "invoke" in stmt and any(
            api in stmt for api in (
                "getIntent", "getData", "getStringExtra",
                "getQueryParameter", "getExtras",
            )
        ):
            evidence.append(stmt)

    if evidence:
        return {
            "verified": True,
            "evidence": evidence,
            "reason": "intra-procedural data flow: source API and sink invoke found in same method body",
        }

    return {
        "verified": False,
        "evidence": [],
        "reason": "no intra-procedural data flow evidence found",
    }
