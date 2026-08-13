#!/usr/bin/env python3
"""验证方案 D 的三个实验：per-method taint 推理准确率、逐步推理 vs 一次性推理、Jimple 验证可行性。

Usage:
    python3 scripts/verify_plan_d.py --apk-small <path> --apk-medium <path> --apk-large <path>
    python3 scripts/verify_plan_d.py --use-existing  # use cached FlowDroid results
"""
from __future__ import annotations

import argparse
import json
import os
import re
import sys
import time
from pathlib import Path
from typing import Any

# Ensure project root is in path
ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))

from ampkit_static.flowdroid_adapter import (
    find_flowdroid,
    run_flowdroid,
    export_jimple_summary,
    parse_flowdroid_xml,
    parse_flowdroid_stderr,
    normalize_flowdroid_results,
    write_source_sink_files,
)
from ampkit_static.llm_adapter import (
    LLMConfig,
    call_llm,
    build_system_prompt,
)


# ─── APK selection ───

DEFAULT_APKS = {
    "small": ROOT / "prototype/intent-redirect/apks/vulnerable.apk",
    "medium": ROOT / ".tools/flowdroid/FlowDroid-2.15.1/soot-infoflow-android/insecureBank/InsecureBank.apk",
    "large": ROOT / ".tools/flowdroid/FlowDroid-2.15.1/soot-infoflow-integration/testAPKs/ThreadRunnable.apk",
}


# ─── Verification 1: Per-method taint reasoning ───

PER_METHOD_PROMPT = """You are an expert in Android taint analysis. You will be shown the Jimple IR (Soot intermediate representation) of a single method from an Android app.

Your task: Determine how taint flows through this method.

Given:
- The method's Jimple IR below
- The taint source: {source_desc}
- The taint sink: {sink_desc}

Answer in this exact JSON format:
```json
{{
  "taint_entry": "how taint enters this method (e.g., 'parameter 0', 'return value of getIntent()', 'field access this.intent')",
  "taint_exit": "how taint leaves this method (e.g., 'return value', 'argument 0 of startActivity()', 'field write this.data')",
  "taint_propagation": "step-by-step description of how taint value flows from entry to exit within this method",
  "confidence": "high|medium|low",
  "method_complexity": "simple|medium|complex"
}}
```

Method Jimple IR:
```
{jimple_body}
```

Focus ONLY on data flow within this single method. Do not reason about other methods or the full call graph."""


def extract_per_method_ground_truth(taint_paths: list[dict[str, Any]]) -> list[dict[str, Any]]:
    """Extract per-method ground truth from FlowDroid taint paths.

    For each path node, we know:
    - The method containing the taint statement
    - The statement (source or propagation step)
    - The access path (tainted variable)

    We group by method and derive entry/exit points.
    """
    method_facts: dict[str, dict[str, Any]] = {}

    for path in taint_paths:
        source = path.get("source", {})
        sink = path.get("sink", {})
        path_nodes = path.get("path_nodes") or path.get("path", []) or []

        if not path_nodes:
            # Single-method path: source and sink are in the same method
            source_method = source.get("method", "")
            sink_method = sink.get("method", "")
            if source_method == sink_method and source_method:
                if source_method not in method_facts:
                    method_facts[source_method] = {
                        "method": source_method,
                        "taint_entries": [],
                        "taint_exits": [],
                        "source_statements": [],
                        "sink_statements": [],
                    }
                method_facts[source_method]["taint_entries"].append({
                    "statement": source.get("statement", ""),
                    "access_path": source.get("access_path", ""),
                })
                method_facts[source_method]["taint_exits"].append({
                    "statement": sink.get("statement", ""),
                    "access_path": sink.get("access_path", ""),
                })
                method_facts[source_method]["source_statements"].append(source.get("statement", ""))
                method_facts[source_method]["sink_statements"].append(sink.get("statement", ""))
            continue

        # Multi-node path: analyze each node
        for i, node in enumerate(path_nodes):
            method = node.get("method", "")
            if not method:
                continue
            if method not in method_facts:
                method_facts[method] = {
                    "method": method,
                    "taint_entries": [],
                    "taint_exits": [],
                    "source_statements": [],
                    "sink_statements": [],
                }

            stmt = node.get("statement", "")
            access_path = node.get("access_path", "")

            if i == 0:
                # First node: taint entry
                method_facts[method]["taint_entries"].append({
                    "statement": stmt,
                    "access_path": access_path,
                })
                method_facts[method]["source_statements"].append(stmt)
            elif i == len(path_nodes) - 1:
                # Last node: taint exit
                method_facts[method]["taint_exits"].append({
                    "statement": stmt,
                    "access_path": access_path,
                })
                method_facts[method]["sink_statements"].append(stmt)
            else:
                # Middle node: both entry and exit
                # Taint enters from a call and exits via another call
                if "invoke" in stmt and "=" in stmt:
                    # Assignment with invoke: taint enters via return value
                    method_facts[method]["taint_entries"].append({
                        "statement": stmt,
                        "access_path": access_path,
                        "type": "return_value",
                    })
                elif "invoke" in stmt:
                    # Invoke without assignment: taint exits via argument
                    method_facts[method]["taint_exits"].append({
                        "statement": stmt,
                        "access_path": access_path,
                        "type": "argument",
                    })

    return list(method_facts.values())


def extract_jimple_for_method(jimple_dir: Path, method_sig: str) -> str:
    """Extract the Jimple body for a specific method from Jimple files.

    method_sig format: <package.Class: ReturnType method(Args)>
    """
    # Parse method signature to find class
    sig_match = re.match(r"<([\w.$]+):\s+[\w$\[\]]+\s+(\w+)\([^)]*\)>", method_sig)
    if not sig_match:
        return ""

    class_name = sig_match.group(1)
    method_name = sig_match.group(2)

    # Find Jimple file for this class
    class_path = class_name.replace(".", "/") + ".jimple"
    jimple_file = jimple_dir / class_path

    if not jimple_file.is_file():
        # Try with inner class
        base_class = class_name.split("$")[0]
        base_path = base_class.replace(".", "/") + ".jimple"
        jimple_file = jimple_dir / base_path
        if not jimple_file.is_file():
            # Search by filename
            candidates = list(jimple_dir.rglob("*.jimple"))
            for c in candidates:
                if class_name.split(".")[-1] in c.stem:
                    jimple_file = c
                    break
            if not jimple_file.is_file():
                return ""

    try:
        content = jimple_file.read_text(encoding="utf-8", errors="replace")
    except OSError:
        return ""

    # Extract the specific method body
    lines = content.splitlines()
    method_start = -1
    brace_depth = 0
    method_lines = []
    found_method = False

    for i, line in enumerate(lines):
        stripped = line.strip()

        if not found_method:
            # Look for method signature
            if method_name in stripped and "(" in stripped:
                # Check if this looks like a method declaration
                if re.match(r"^\s*(public|private|protected|static|abstract|native|synchronized|\s)*\S+\s+" + re.escape(method_name) + r"\s*\(", stripped):
                    method_start = i
                    found_method = True
                    # Include the signature line
                    method_lines.append(stripped)
                    continue
        else:
            method_lines.append(stripped)
            brace_depth += stripped.count("{") - stripped.count("}")
            if "{" in stripped and brace_depth == 1:
                # Opening brace of method body
                pass
            if brace_depth <= 0 and "{" in "".join(method_lines):
                # Method body ended
                break

    return "\n".join(method_lines) if method_lines else content[:2000]


def run_verification_1(
    apk_results: dict[str, Any],
    jimple_dir: Path,
    config: LLMConfig,
) -> dict[str, Any]:
    """验证 1: Per-method taint reasoning accuracy.

    For each method in the taint path, ask LLM to identify taint entry/exit.
    Compare with ground truth from FlowDroid.
    """
    print("\n" + "=" * 80)
    print("验证 1: Per-method taint 推理准确率")
    print("=" * 80)

    taint_paths = apk_results.get("taint_paths", [])
    if not taint_paths:
        print("  ⚠ No taint paths found — cannot run verification 1")
        return {"status": "no_ground_truth", "accuracy": None}

    # Extract per-method ground truth
    method_facts = extract_per_method_ground_truth(taint_paths)
    print(f"  Ground truth: {len(method_facts)} methods with taint facts")

    if not method_facts:
        print("  ⚠ No per-method facts extracted")
        return {"status": "no_method_facts", "accuracy": None}

    # Run LLM on each method
    results = []
    for mf in method_facts[:20]:  # limit to 20 methods
        method_sig = mf["method"]
        jimple_body = extract_jimple_for_method(jimple_dir, method_sig)

        if not jimple_body:
            print(f"  ⚠ No Jimple for {method_sig}")
            results.append({
                "method": method_sig,
                "status": "no_jimple",
                "correct": None,
            })
            continue

        # Build source/sink description for context
        source_desc = "; ".join(
            s.get("statement", "") for s in mf["taint_entries"][:3]
        ) or "unknown source"
        sink_desc = "; ".join(
            s.get("statement", "") for s in mf["taint_exits"][:3]
        ) or "unknown sink"

        # Build prompt
        prompt = PER_METHOD_PROMPT.format(
            source_desc=source_desc,
            sink_desc=sink_desc,
            jimple_body=jimple_body[:4000],  # limit context
        )

        # Call LLM
        llm_result = call_llm(
            prompt,
            config,
            system_prompt="You are an expert Android taint analyst. Respond with valid JSON only.",
            timeout_seconds=120,
        )

        if llm_result.get("status") != "complete":
            print(f"  ⚠ LLM error for {method_sig}: {llm_result.get('error', 'unknown')}")
            results.append({
                "method": method_sig,
                "status": "llm_error",
                "error": llm_result.get("error", ""),
                "correct": None,
            })
            continue

        # Parse LLM response
        response_text = llm_result.get("response", "")
        llm_analysis = _parse_json_response(response_text)

        # Compare with ground truth
        comparison = _compare_per_method(llm_analysis, mf)

        results.append({
            "method": method_sig,
            "status": "complete",
            "llm_analysis": llm_analysis,
            "ground_truth": mf,
            "comparison": comparison,
            "correct": comparison["overall_correct"],
            "complexity": llm_analysis.get("method_complexity", "unknown"),
        })

        print(f"  ✓ {method_sig}: {'✅' if comparison['overall_correct'] else '❌'} "
              f"(entry: {'✅' if comparison['entry_correct'] else '❌'}, "
              f"exit: {'✅' if comparison['exit_correct'] else '❌'})")

    # Compute accuracy
    completed = [r for r in results if r["status"] == "complete"]
    if not completed:
        return {"status": "no_completed", "accuracy": None, "results": results}

    correct_count = sum(1 for r in completed if r["correct"])
    accuracy = correct_count / len(completed) if completed else 0

    # Per-complexity accuracy
    by_complexity = {}
    for r in completed:
        c = r.get("complexity", "unknown")
        if c not in by_complexity:
            by_complexity[c] = {"correct": 0, "total": 0}
        by_complexity[c]["total"] += 1
        if r["correct"]:
            by_complexity[c]["correct"] += 1

    verdict = "GO" if accuracy >= 0.70 else "NO-GO" if accuracy < 0.50 else "MARGINAL"

    print(f"\n  📊 Per-method accuracy: {accuracy:.1%} ({correct_count}/{len(completed)})")
    for c, stats in by_complexity.items():
        ca = stats["correct"] / stats["total"] if stats["total"] else 0
        print(f"    {c}: {ca:.1%} ({stats['correct']}/{stats['total']})")
    print(f"  🏁 Verdict: {verdict}")

    return {
        "status": "complete",
        "accuracy": accuracy,
        "by_complexity": by_complexity,
        "verdict": verdict,
        "results": results,
    }


def _parse_json_response(text: str) -> dict[str, Any]:
    """Parse JSON from LLM response."""
    # Try markdown code fences
    fence_match = re.search(r"```(?:json)?\s*\n(.*?)\n```", text, re.S)
    if fence_match:
        text = fence_match.group(1)

    try:
        return json.loads(text)
    except json.JSONDecodeError:
        # Try to find { ... } block
        brace_match = re.search(r"\{[\s\S]*\}", text)
        if brace_match:
            try:
                return json.loads(brace_match.group())
            except json.JSONDecodeError:
                pass
    return {"raw_response": text}


def _compare_per_method(llm: dict[str, Any], ground_truth: dict[str, Any]) -> dict[str, Any]:
    """Compare LLM per-method analysis with ground truth."""
    entry_correct = False
    exit_correct = False

    llm_entry = str(llm.get("taint_entry", "")).lower()
    llm_exit = str(llm.get("taint_exit", "")).lower()

    # Check entry: does LLM's description match the ground truth statements?
    for gt_entry in ground_truth.get("taint_entries", []):
        stmt = gt_entry.get("statement", "").lower()
        access_path = gt_entry.get("access_path", "").lower()

        # Check if LLM mentions the correct entry mechanism
        if any(kw in llm_entry for kw in ["getintent", "parameter", "return value", "field"]):
            if "getintent" in stmt and "getintent" in llm_entry:
                entry_correct = True
            elif "parameter" in llm_entry and "@parameter" in stmt:
                entry_correct = True
            elif "return" in llm_entry and "=" in stmt and "invoke" in stmt:
                entry_correct = True
            elif "field" in llm_entry and ("this." in stmt or "field" in access_path):
                entry_correct = True
            # Fuzzy: if LLM mentions the same variable name
            elif access_path and access_path.replace("$", "") in llm_entry:
                entry_correct = True

    # Check exit: does LLM's description match the ground truth statements?
    for gt_exit in ground_truth.get("taint_exits", []):
        stmt = gt_exit.get("statement", "").lower()
        access_path = gt_exit.get("access_path", "").lower()

        if any(kw in llm_exit for kw in ["startactivity", "loadurl", "argument", "return", "field"]):
            if "startactivity" in stmt and "startactivity" in llm_exit:
                exit_correct = True
            elif "loadurl" in stmt and "loadurl" in llm_exit:
                exit_correct = True
            elif "argument" in llm_exit and "invoke" in stmt:
                exit_correct = True
            elif "return" in llm_exit and "return" in stmt:
                exit_correct = True
            elif "field" in llm_exit and ("this." in stmt or "field" in access_path):
                exit_correct = True
            elif access_path and access_path.replace("$", "") in llm_exit:
                exit_correct = True

    # Also check if the LLM's propagation description mentions the correct variables
    propagation_relevant = False
    llm_prop = str(llm.get("taint_propagation", "")).lower()
    for gt_entry in ground_truth.get("taint_entries", []):
        access_path = gt_entry.get("access_path", "").lower().replace("$", "")
        if access_path and access_path in llm_prop:
            propagation_relevant = True
            break

    # Overall: entry OR exit correct (partial credit for getting one right)
    overall_correct = entry_correct or exit_correct
    # Strong correct: both entry AND exit correct
    both_correct = entry_correct and exit_correct

    return {
        "entry_correct": entry_correct,
        "exit_correct": exit_correct,
        "both_correct": both_correct,
        "overall_correct": overall_correct,
        "propagation_relevant": propagation_relevant,
    }


# ─── Verification 2: Step-by-step vs one-shot reasoning ───

ONESHOT_PROMPT = """You are an expert Android taint analyst. Given the complete Jimple IR and Callgraph of an app, determine whether tainted data can flow from the source to the sink.

Source: {source_desc}
Sink: {sink_desc}

Complete Jimple IR (relevant methods):
```
{jimple_summary}
```

Callgraph:
```
{callgraph_summary}
```

Answer in this exact JSON format:
```json
{{
  "taint_reachable": true/false,
  "taint_trace": [
    {{"method": "method_signature", "taint_variable": "variable_name", "statement": "key_statement"}}
  ],
  "confidence": "high|medium|low",
  "reasoning": "brief explanation of how taint flows from source to sink"
}}
```

Provide the COMPLETE taint trace from source to sink, including every intermediate method call."""


STEPBYSTEP_PROMPT = """You are an expert Android taint analyst. You are tracing taint propagation STEP BY STEP through a method call chain.

Current taint state:
- Tainted variable: {taint_var}
- Current method: {current_method}
- How taint entered this method: {taint_entry}

Method Jimple IR:
```
{jimple_body}
```

Based on the taint state and this method's Jimple, determine:
1. How does taint propagate through this method?
2. Where does taint exit this method (which method call carries the taint forward)?

Answer in this exact JSON format:
```json
{{
  "taint_propagation": "how taint moves through this method",
  "taint_exit": "how taint leaves this method (e.g., 'argument 0 of startActivity()')",
  "next_taint_var": "the variable carrying taint into the next method",
  "next_method": "the next method in the call chain (if known from Jimple)",
  "confidence": "high|medium|low"
}}
```"""


def run_verification_2(
    apk_results: dict[str, Any],
    jimple_dir: Path,
    callgraph_summary: str,
    config: LLMConfig,
) -> dict[str, Any]:
    """验证 2: Step-by-step vs one-shot reasoning comparison."""
    print("\n" + "=" * 80)
    print("验证 2: 逐步推理 vs 一次性推理的质量差异")
    print("=" * 80)

    taint_paths = apk_results.get("taint_paths", [])
    if not taint_paths:
        print("  ⚠ No taint paths found — cannot run verification 2")
        return {"status": "no_ground_truth", "verdict": None}

    # Pick the first taint path as the test case
    test_path = taint_paths[0]
    source = test_path.get("source", {})
    sink = test_path.get("sink", {})
    path_nodes = test_path.get("path_nodes") or test_path.get("path", []) or []

    source_desc = f"{source.get('statement', '')} in {source.get('method', '')}"
    sink_desc = f"{sink.get('statement', '')} in {sink.get('method', '')}"

    print(f"  Test path: {source_desc} → {sink_desc}")
    print(f"  Path nodes: {len(path_nodes)}")

    # Get Jimple summary for the relevant methods
    jimple_summary = export_jimple_summary(jimple_dir, max_bytes=30_000)

    # ── Approach B: One-shot ──
    print("\n  📝 Running Approach B (one-shot)...")
    oneshot_prompt = ONESHOT_PROMPT.format(
        source_desc=source_desc,
        sink_desc=sink_desc,
        jimple_summary=jimple_summary[:20000],
        callgraph_summary=callgraph_summary[:10000],
    )

    oneshot_result = call_llm(
        oneshot_prompt,
        config,
        system_prompt="You are an expert Android taint analyst. Respond with valid JSON only.",
        timeout_seconds=180,
    )

    oneshot_analysis = None
    if oneshot_result.get("status") == "complete":
        oneshot_analysis = _parse_json_response(oneshot_result.get("response", ""))
        print(f"    ✓ One-shot complete: reachable={oneshot_analysis.get('taint_reachable')}, "
              f"trace_length={len(oneshot_analysis.get('taint_trace', []))}")
    else:
        print(f"    ⚠ One-shot error: {oneshot_result.get('error', 'unknown')}")

    # ── Approach D: Step-by-step ──
    print("\n  📝 Running Approach D (step-by-step)...")
    step_results = []
    taint_var = source.get("access_path", "$r0")
    current_method = source.get("method", "")

    # Get the methods in the taint path
    methods_in_path = []
    for node in path_nodes:
        method = node.get("method", "")
        if method and method not in [m["method"] for m in methods_in_path]:
            methods_in_path.append({
                "method": method,
                "statement": node.get("statement", ""),
                "access_path": node.get("access_path", ""),
            })

    if not methods_in_path:
        methods_in_path = [{
            "method": source.get("method", ""),
            "statement": source.get("statement", ""),
            "access_path": source.get("access_path", ""),
        }]

    for i, method_info in enumerate(methods_in_path[:10]):  # limit to 10 steps
        method_sig = method_info["method"]
        jimple_body = extract_jimple_for_method(jimple_dir, method_sig)

        if not jimple_body:
            print(f"    ⚠ No Jimple for step {i+1}: {method_sig}")
            step_results.append({
                "step": i,
                "method": method_sig,
                "status": "no_jimple",
            })
            continue

        step_prompt = STEPBYSTEP_PROMPT.format(
            taint_var=taint_var,
            current_method=method_sig,
            taint_entry=method_info.get("statement", "unknown"),
            jimple_body=jimple_body[:3000],
        )

        step_result = call_llm(
            step_prompt,
            config,
            system_prompt="You are an expert Android taint analyst. Respond with valid JSON only.",
            timeout_seconds=60,
        )

        if step_result.get("status") == "complete":
            step_analysis = _parse_json_response(step_result.get("response", ""))
            taint_var = step_analysis.get("next_taint_var", taint_var)
            step_results.append({
                "step": i,
                "method": method_sig,
                "status": "complete",
                "analysis": step_analysis,
            })
            print(f"    ✓ Step {i+1}: {method_sig} → exit={step_analysis.get('taint_exit', '?')}")
        else:
            print(f"    ⚠ Step {i+1} error: {step_result.get('error', 'unknown')}")
            step_results.append({
                "step": i,
                "method": method_sig,
                "status": "llm_error",
            })

    # ── Compare results ──
    oneshot_score = _score_trace(oneshot_analysis, path_nodes) if oneshot_analysis else 0
    stepbystep_score = _score_step_results(step_results, path_nodes)

    diff = stepbystep_score - oneshot_score

    verdict = "GO" if diff >= 0.15 else "NO-GO" if diff < 0.10 else "MARGINAL"

    print(f"\n  📊 One-shot trace accuracy: {oneshot_score:.1%}")
    print(f"  📊 Step-by-step trace accuracy: {stepbystep_score:.1%}")
    print(f"  📊 Difference: {diff:+.1%}")
    print(f"  🏁 Verdict: {verdict}")

    return {
        "status": "complete",
        "oneshot_score": oneshot_score,
        "stepbystep_score": stepbystep_score,
        "difference": diff,
        "verdict": verdict,
        "oneshot_analysis": oneshot_analysis,
        "step_results": step_results,
    }


def _score_trace(analysis: dict[str, Any], ground_truth_nodes: list[dict[str, Any]]) -> float:
    """Score a taint trace against ground truth.

    Returns a score from 0 to 1 based on how many ground truth nodes
    are covered by the trace.
    """
    if not analysis or not ground_truth_nodes:
        return 0.0

    trace = analysis.get("taint_trace", [])
    if not trace:
        # Check if taint_reachable is correct
        if len(ground_truth_nodes) > 0:
            return 0.3 if analysis.get("taint_reachable") else 0.0
        return 0.5

    # Check how many ground truth nodes are covered
    gt_methods = set()
    for node in ground_truth_nodes:
        method = node.get("method", "")
        if method:
            # Extract short method name
            m = re.search(r"(\w+)\(", method)
            if m:
                gt_methods.add(m.group(1))

    if not gt_methods:
        return 0.5

    covered = 0
    for step in trace:
        step_method = str(step.get("method", ""))
        for gt_m in gt_methods:
            if gt_m in step_method:
                covered += 1
                break

    return covered / len(gt_methods)


def _score_step_results(step_results: list[dict[str, Any]], ground_truth_nodes: list[dict[str, Any]]) -> float:
    """Score step-by-step results against ground truth."""
    if not step_results or not ground_truth_nodes:
        return 0.0

    completed = [r for r in step_results if r.get("status") == "complete"]
    if not completed:
        return 0.0

    # For each step, check if the LLM identified the correct exit
    correct_exits = 0
    total = len(completed)

    for i, step in enumerate(completed):
        analysis = step.get("analysis", {})
        gt_node_idx = step.get("step", i)

        if gt_node_idx < len(ground_truth_nodes):
            gt_node = ground_truth_nodes[gt_node_idx]
            gt_stmt = gt_node.get("statement", "").lower()
            llm_exit = str(analysis.get("taint_exit", "")).lower()

            # Check if LLM's exit matches ground truth
            if any(kw in llm_exit for kw in gt_stmt.split() if len(kw) > 4):
                correct_exits += 1
            elif "startactivity" in gt_stmt and "startactivity" in llm_exit:
                correct_exits += 1
            elif "loadurl" in gt_stmt and "loadurl" in llm_exit:
                correct_exits += 1
            elif "getintent" in gt_stmt and ("getintent" in llm_exit or "return" in llm_exit):
                correct_exits += 1

    return correct_exits / total if total else 0.0


# ─── Verification 3: Jimple statement verification ───

def run_verification_3(
    v1_results: dict[str, Any],
    jimple_dir: Path,
) -> dict[str, Any]:
    """验证 3: Jimple statement verification feasibility.

    Write verification functions that check LLM per-method output
    against Jimple statements. See how many LLM errors are caught.
    """
    print("\n" + "=" * 80)
    print("验证 3: Jimple 语句验证的可行性")
    print("=" * 80)

    v1_method_results = v1_results.get("results", [])
    completed = [r for r in v1_method_results if r.get("status") == "complete"]

    if not completed:
        print("  ⚠ No completed verification 1 results — cannot run verification 3")
        return {"status": "no_v1_results", "verdict": None}

    # For each method, run verification functions
    llm_errors = 0
    errors_caught = 0
    total_methods = len(completed)

    verification_results = []

    for r in completed:
        method_sig = r.get("method", "")
        llm_analysis = r.get("llm_analysis", {})
        ground_truth = r.get("ground_truth", {})
        comparison = r.get("comparison", {})

        # Get Jimple for this method
        jimple_body = extract_jimple_for_method(jimple_dir, method_sig)

        # Run verification checks
        checks = _verify_jimple_statements(llm_analysis, jimple_body, ground_truth)

        # Count errors and catches
        is_correct = comparison.get("overall_correct", False)
        if not is_correct:
            llm_errors += 1
            if any(c.get("caught") for c in checks):
                errors_caught += 1

        verification_results.append({
            "method": method_sig,
            "is_correct": is_correct,
            "checks": checks,
            "any_caught": any(c.get("caught") for c in checks),
        })

        check_summary = ", ".join(
            f"{c['name']}: {'🔴caught' if c.get('caught') else '🟢'}"
            for c in checks
        )
        print(f"  {'✅' if is_correct else '❌'} {method_sig}: {check_summary}")

    # Compute catch rate
    catch_rate = errors_caught / llm_errors if llm_errors else 0
    verdict = "GO" if catch_rate >= 0.60 else "NO-GO" if catch_rate < 0.30 else "MARGINAL"

    print(f"\n  📊 LLM errors: {llm_errors}/{total_methods}")
    print(f"  📊 Errors caught by verification: {errors_caught}/{llm_errors} ({catch_rate:.1%})")
    print(f"  🏁 Verdict: {verdict}")

    return {
        "status": "complete",
        "llm_errors": llm_errors,
        "errors_caught": errors_caught,
        "catch_rate": catch_rate,
        "verdict": verdict,
        "verification_results": verification_results,
    }


def _verify_jimple_statements(
    llm_analysis: dict[str, Any],
    jimple_body: str,
    ground_truth: dict[str, Any],
) -> list[dict[str, Any]]:
    """Run verification functions on LLM output against Jimple.

    Returns a list of check results, each with:
    - name: check name
    - passed: whether the check passed (LLM output is consistent with Jimple)
    - caught: whether the check caught an LLM error (LLM output is wrong AND check detected it)
    """
    checks = []
    llm_entry = str(llm_analysis.get("taint_entry", "")).lower()
    llm_exit = str(llm_analysis.get("taint_exit", "")).lower()
    jimple_lower = jimple_body.lower() if jimple_body else ""

    # Check 1: LLM says "taint from parameter N" → verify @parameterN exists in Jimple
    param_match = re.search(r"parameter\s*(\d+)", llm_entry)
    if param_match:
        param_idx = param_match.group(1)
        has_param = f"@parameter{param_idx}" in jimple_lower
        gt_has_param = any(
            "@parameter" in e.get("statement", "").lower()
            for e in ground_truth.get("taint_entries", [])
        )
        checks.append({
            "name": "parameter_exists",
            "llm_claim": f"parameter {param_idx}",
            "jimple_has": has_param,
            "gt_has": gt_has_param,
            "passed": has_param,
            "caught": (not has_param) and (not gt_has_param or has_param != gt_has_param),
        })

    # Check 2: LLM says "taint from return value of X()" → verify X() is called in Jimple
    return_match = re.search(r"return value of\s+(\w+)", llm_entry)
    if return_match:
        method_name = return_match.group(1).lower()
        has_invoke = method_name in jimple_lower and "invoke" in jimple_lower
        gt_has_invoke = any(
            method_name in e.get("statement", "").lower()
            for e in ground_truth.get("taint_entries", [])
        )
        checks.append({
            "name": "invoke_exists",
            "llm_claim": f"return of {method_name}()",
            "jimple_has": has_invoke,
            "gt_has": gt_has_invoke,
            "passed": has_invoke,
            "caught": (not has_invoke) and (not gt_has_invoke or has_invoke != gt_has_invoke),
        })

    # Check 3: LLM says "taint exits via startActivity()" → verify startActivity in Jimple
    if "startactivity" in llm_exit:
        has_startactivity = "startactivity" in jimple_lower
        gt_has_startactivity = any(
            "startactivity" in e.get("statement", "").lower()
            for e in ground_truth.get("taint_exits", [])
        )
        checks.append({
            "name": "startactivity_exists",
            "llm_claim": "startActivity exit",
            "jimple_has": has_startactivity,
            "gt_has": gt_has_startactivity,
            "passed": has_startactivity,
            "caught": (not has_startactivity) and (gt_has_startactivity != has_startactivity),
        })

    # Check 4: LLM says "taint exits via loadUrl()" → verify loadUrl in Jimple
    if "loadurl" in llm_exit:
        has_loadurl = "loadurl" in jimple_lower
        gt_has_loadurl = any(
            "loadurl" in e.get("statement", "").lower()
            for e in ground_truth.get("taint_exits", [])
        )
        checks.append({
            "name": "loadurl_exists",
            "llm_claim": "loadUrl exit",
            "jimple_has": has_loadurl,
            "gt_has": gt_has_loadurl,
            "passed": has_loadurl,
            "caught": (not has_loadurl) and (gt_has_loadurl != has_loadurl),
        })

    # Check 5: LLM mentions a variable → verify it exists in Jimple
    for var_name in re.findall(r"\$(r\d+|i\d+|l\d+|b\d+|d\d+|z\d+)", llm_entry + " " + llm_exit):
        has_var = var_name in jimple_lower
        checks.append({
            "name": f"variable_{var_name}",
            "llm_claim": f"variable {var_name}",
            "jimple_has": has_var,
            "passed": has_var,
            "caught": not has_var,
        })

    # Check 6: LLM says "taint from field" → verify field access in Jimple
    if "field" in llm_entry or "this." in llm_entry:
        has_field = "this.<" in jimple_lower or "getfield" in jimple_lower
        gt_has_field = any(
            "this.<" in e.get("statement", "").lower() or "field" in e.get("access_path", "").lower()
            for e in ground_truth.get("taint_entries", [])
        )
        checks.append({
            "name": "field_access",
            "llm_claim": "field access entry",
            "jimple_has": has_field,
            "gt_has": gt_has_field,
            "passed": has_field,
            "caught": (not has_field) and (gt_has_field != has_field),
        })

    # Check 7: Return value consistency — if LLM says "return value", check Jimple has return
    if "return" in llm_exit:
        has_return = "return" in jimple_lower
        gt_has_return = any(
            "return" in e.get("statement", "").lower()
            for e in ground_truth.get("taint_exits", [])
        )
        checks.append({
            "name": "return_statement",
            "llm_claim": "return value exit",
            "jimple_has": has_return,
            "gt_has": gt_has_return,
            "passed": has_return,
            "caught": (not has_return) and (gt_has_return != has_return),
        })

    return checks


# ─── Main orchestrator ───

def run_flowdroid_for_apk(
    apk_path: Path,
    label: str,
    output_dir: Path,
) -> dict[str, Any]:
    """Run FlowDroid on an APK and return results with Jimple output."""
    print(f"\n  🔬 Running FlowDroid on {label} APK: {apk_path.name}")

    from ampkit_static.pipeline import sha256_file, new_scan_id

    artifact_sha = sha256_file(apk_path)
    stage_dir = output_dir / f"flowdroid-{label}"
    cache_dir = output_dir / ".cache"

    stage_result, taint_paths = run_flowdroid(
        apk=apk_path,
        artifact_sha=artifact_sha,
        expected_package=None,
        stage_dir=stage_dir,
        cache_dir=cache_dir,
        use_cache=True,
        selected=True,
        timeout_seconds=600,
        inject_fault=None,
        callgraph_only=False,  # Full taint analysis
    )

    jimple_dir = stage_dir / "jimple"

    # Get callgraph summary from stderr
    callgraph_summary = ""
    stderr_file = stage_dir / "stderr.txt"
    if stderr_file.is_file():
        from ampkit_static.flowdroid_adapter import extract_callgraph_from_stdout
        callgraph_summary = extract_callgraph_from_stdout(
            stderr_file.read_text(encoding="utf-8", errors="replace"),
            max_bytes=20_000,
        )

    result = {
        "label": label,
        "apk": str(apk_path),
        "artifact_sha": artifact_sha,
        "stage_result": stage_result,
        "taint_paths": taint_paths,
        "jimple_dir": str(jimple_dir),
        "callgraph_summary": callgraph_summary,
        "path_count": len(taint_paths),
    }

    # Save results
    result_file = stage_dir / "verify_results.json"
    result_file.parent.mkdir(parents=True, exist_ok=True)
    result_file.write_text(
        json.dumps(result, indent=2, ensure_ascii=False, default=str),
        encoding="utf-8",
    )

    print(f"    Path count: {len(taint_paths)}")
    print(f"    Jimple dir: {jimple_dir}")
    print(f"    Status: {stage_result.get('status')}")

    return result


def main():
    parser = argparse.ArgumentParser(description="Verify Plan D experiments")
    parser.add_argument("--apk-small", type=Path, default=DEFAULT_APKS["small"])
    parser.add_argument("--apk-medium", type=Path, default=DEFAULT_APKS["medium"])
    parser.add_argument("--apk-large", type=Path, default=DEFAULT_APKS["large"])
    parser.add_argument("--output-dir", type=Path, default=ROOT / "output" / "verify-plan-d")
    parser.add_argument("--use-existing", action="store_true", help="Use existing FlowDroid results")
    parser.add_argument("--skip-flowdroid", action="store_true", help="Skip FlowDroid runs, use cached results")
    parser.add_argument("--only", choices=["v1", "v2", "v3"], help="Run only one verification")
    args = parser.parse_args()

    output_dir = args.output_dir
    output_dir.mkdir(parents=True, exist_ok=True)

    # Load LLM config
    config = LLMConfig.from_env()
    config.timeout = 180  # 3 minutes per LLM call
    print(f"LLM config: api={config.api}, model={config.model}")

    # ── Step 1: Run FlowDroid or load existing results ──
    apk_results = {}

    if not args.skip_flowdroid:
        for label, apk_path in [("small", args.apk_small), ("medium", args.apk_medium), ("large", args.apk_large)]:
            if not apk_path.is_file():
                print(f"  ⚠ APK not found: {apk_path}")
                continue
            result = run_flowdroid_for_apk(apk_path, label, output_dir)
            apk_results[label] = result
    else:
        # Try to load existing results
        for label in ["small", "medium", "large"]:
            result_file = output_dir / f"flowdroid-{label}" / "verify_results.json"
            if result_file.is_file():
                try:
                    result = json.loads(result_file.read_text(encoding="utf-8"))
                    # Convert taint_paths back if needed
                    apk_results[label] = result
                    print(f"  ✓ Loaded existing results for {label}")
                except (json.JSONDecodeError, OSError) as e:
                    print(f"  ⚠ Failed to load {label}: {e}")

    # Use the APK with the most taint paths for the verification experiments
    best_label = None
    best_count = 0
    for label, result in apk_results.items():
        count = result.get("path_count", 0)
        if count > best_count:
            best_count = count
            best_label = label

    if not best_label:
        print("\n  ❌ No APK with taint paths found. Cannot run verification experiments.")
        return 1

    best_result = apk_results[best_label]
    jimple_dir = Path(best_result["jimple_dir"])
    callgraph_summary = best_result.get("callgraph_summary", "")

    print(f"\n  📋 Using {best_label} APK for verification (path_count={best_count})")

    # ── Step 2: Run verification experiments ──
    all_results = {}

    # Verification 1
    if args.only in (None, "v1"):
        v1 = run_verification_1(best_result, jimple_dir, config)
        all_results["v1"] = v1

    # Verification 2
    if args.only in (None, "v2"):
        v2 = run_verification_2(best_result, jimple_dir, callgraph_summary, config)
        all_results["v2"] = v2

    # Verification 3
    if args.only in (None, "v3"):
        v3 = run_verification_3(
            all_results.get("v1", {"results": []}),
            jimple_dir,
        )
        all_results["v3"] = v3

    # ── Save final results ──
    final_file = output_dir / "verify_plan_d_results.json"
    final_file.write_text(
        json.dumps(all_results, indent=2, ensure_ascii=False, default=str),
        encoding="utf-8",
    )

    # ── Print summary ──
    print("\n" + "=" * 80)
    print("📊 方案 D 验证结果总结")
    print("=" * 80)

    if "v1" in all_results:
        v1 = all_results["v1"]
        acc = v1.get("accuracy", 0)
        print(f"  验证 1 (per-method 准确率): {acc:.1%} — {v1.get('verdict', 'N/A')}")
        print(f"    Go/No-Go: {'✅ Go' if acc >= 0.70 else '❌ No-Go' if acc < 0.50 else '⚠️ Marginal'}")

    if "v2" in all_results:
        v2 = all_results["v2"]
        diff = v2.get("difference", 0)
        print(f"  验证 2 (逐步 vs 一次性): {diff:+.1%} — {v2.get('verdict', 'N/A')}")
        print(f"    Go/No-Go: {'✅ Go' if diff >= 0.15 else '❌ No-Go' if diff < 0.10 else '⚠️ Marginal'}")

    if "v3" in all_results:
        v3 = all_results["v3"]
        cr = v3.get("catch_rate", 0)
        print(f"  验证 3 (Jimple 验证捕捉率): {cr:.1%} — {v3.get('verdict', 'N/A')}")
        print(f"    Go/No-Go: {'✅ Go' if cr >= 0.60 else '❌ No-Go' if cr < 0.30 else '⚠️ Marginal'}")

    # Overall verdict
    all_go = all(
        r.get("verdict") == "GO"
        for r in all_results.values()
        if r.get("verdict")
    )
    any_no_go = any(
        r.get("verdict") == "NO-GO"
        for r in all_results.values()
        if r.get("verdict")
    )

    if all_go:
        print("\n  🟢 总体: 方案 D 可行，建议推进实施")
    elif any_no_go:
        print("\n  🔴 总体: 方案 D 不可行，建议回到方案 A 或 B")
    else:
        print("\n  🟡 总体: 方案 D 部分可行，需要优化后重新验证")

    print(f"\n  📁 Full results saved to: {final_file}")

    return 0


if __name__ == "__main__":
    sys.exit(main())
