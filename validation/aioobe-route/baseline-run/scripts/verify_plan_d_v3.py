#!/usr/bin/env python3
"""验证方案 D — 使用现有 FlowDroid 结果 + JADX Java 源码运行三个验证实验。

Strategy:
  - Ground truth: FlowDroid taint paths (from production APK)
  - LLM input: JADX decompiled Java source (preserves original class names)
  - Per-method: extract method body from Java source, ask LLM about taint entry/exit
  - Step-by-step: give LLM each method along the call chain progressively
  - Verification: check LLM claims against Java source statements

Usage:
    python3 scripts/verify_plan_d_v3.py
    python3 scripts/verify_plan_d_v3.py --only v1
    python3 scripts/verify_plan_d_v3.py --only v2
    python3 scripts/verify_plan_d_v3.py --only v3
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

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))

from ampkit_static.llm_adapter import LLMConfig, call_llm

# ─── Data sources ───

PROD_RESULTS = ROOT / "evidence/scan-prod-testing/stage/android.deeplink-webview/flowdroid/results.json"
PROD_JADX_DIR = ROOT / ".ampkit-cache/jadx/b015a54963e94509d1d2/sources"

FIXTURE_RESULTS = ROOT / "tmp/intent-redirect-vulnerable-full/stage/android.deeplink-webview/flowdroid/results.json"
FIXTURE_JADX_DIR = ROOT / ".ampkit-cache/jadx/31f580c4ccba0bb4aa82/sources"


# ─── Java source extraction ───

def extract_java_for_method(jadx_dir: Path, method_sig: str) -> str:
    """Extract the Java method body for a method from JADX decompiled source.

    method_sig format: <package.Class: ReturnType method(Args)>
    """
    # Parse class name from method signature
    sig_match = re.match(r"<([\w.$]+):\s+[\w$\[\]']+?\s+(\w+)\(", method_sig)
    if not sig_match:
        return ""
    class_name = sig_match.group(1)
    method_name = sig_match.group(2)

    # Find the Java file
    class_path = class_name.replace(".", "/") + ".java"
    java_file = jadx_dir / class_path

    if not java_file.is_file():
        # Try inner class
        base_class = class_name.split("$")[0]
        base_path = base_class.replace(".", "/") + ".java"
        java_file = jadx_dir / base_path

    if not java_file.is_file():
        return ""

    try:
        content = java_file.read_text(encoding="utf-8", errors="replace")
    except OSError:
        return ""

    # Extract the specific method body
    lines = content.splitlines()
    method_lines = []
    found = False
    brace_depth = 0

    for i, line in enumerate(lines):
        stripped = line.strip()

        if not found:
            # Look for method declaration
            if method_name in stripped and "(" in stripped:
                # Check if this is a method declaration (not a comment or string)
                if not stripped.startswith("//") and not stripped.startswith("*"):
                    # Check for method signature pattern
                    if re.search(r"\b" + re.escape(method_name) + r"\s*\(", stripped):
                        found = True
                        # Include preceding annotations
                        start = i
                        while start > 0 and (lines[start-1].strip().startswith("@") or lines[start-1].strip().startswith("//")):
                            start -= 1
                        method_lines = [lines[j].rstrip() for j in range(start, i+1)]
                        brace_depth = stripped.count("{") - stripped.count("}")
                        if brace_depth > 0:
                            continue
                        elif brace_depth == 0 and "{" in stripped:
                            # Method body ended on same line
                            break
        else:
            method_lines.append(line.rstrip())
            brace_depth += stripped.count("{") - stripped.count("}")
            if brace_depth <= 0:
                break

    return "\n".join(method_lines) if method_lines else content[:3000]


# ─── Ground truth extraction ───

def extract_per_method_ground_truth(taint_paths: list[dict]) -> list[dict]:
    """Extract per-method ground truth from FlowDroid taint paths."""
    method_facts: dict[str, dict] = {}

    for path in taint_paths:
        source = path.get("source", {})
        sink = path.get("sink", {})
        path_nodes = path.get("path", [])

        if not path_nodes:
            source_method = source.get("method", "")
            sink_method = sink.get("method", "")
            if source_method == sink_method and source_method:
                if source_method not in method_facts:
                    method_facts[source_method] = {"method": source_method, "entries": [], "exits": []}
                method_facts[source_method]["entries"].append({
                    "statement": source.get("statement", ""),
                    "access_path": source.get("access_path", ""),
                    "type": _classify_entry(source.get("statement", "")),
                })
                method_facts[source_method]["exits"].append({
                    "statement": sink.get("statement", ""),
                    "access_path": sink.get("access_path", ""),
                    "type": _classify_exit(sink.get("statement", "")),
                })
            continue

        for i, node in enumerate(path_nodes):
            method = node.get("method", "")
            if not method:
                continue
            if method not in method_facts:
                method_facts[method] = {"method": method, "entries": [], "exits": []}

            stmt = node.get("statement", "")
            ap = node.get("access_path", "")

            if i == 0:
                method_facts[method]["entries"].append({
                    "statement": stmt, "access_path": ap,
                    "type": _classify_entry(stmt),
                })
            if i == len(path_nodes) - 1:
                method_facts[method]["exits"].append({
                    "statement": stmt, "access_path": ap,
                    "type": _classify_exit(stmt),
                })
            if 0 < i < len(path_nodes) - 1:
                if "=" in stmt and "invoke" in stmt:
                    method_facts[method]["entries"].append({
                        "statement": stmt, "access_path": ap, "type": "return_value",
                    })
                if "invoke" in stmt:
                    method_facts[method]["exits"].append({
                        "statement": stmt, "access_path": ap, "type": "argument",
                    })

    return list(method_facts.values())


def _classify_entry(stmt: str) -> str:
    s = stmt.lower()
    if "getintent" in s: return "getintent_return"
    if "getextras" in s: return "bundle_return"
    if "getstringextra" in s: return "string_extra_return"
    if "getdata" in s: return "uri_getdata_return"
    if "=" in s and "invoke" in s: return "return_value"
    if "@parameter" in s: return "parameter"
    if "this.<" in s: return "field_read"
    return "unknown"


def _classify_exit(stmt: str) -> str:
    s = stmt.lower()
    if "startactivity" in s: return "startactivity_argument"
    if "loadurl" in s: return "loadurl_argument"
    if "rawquery" in s: return "rawquery_argument"
    if "invoke" in s and not ("=" in s): return "invoke_argument"
    if "return" in s: return "return_value"
    if "=" in s and "this.<" in s: return "field_write"
    return "unknown"


# ─── Verification 1: Per-method taint reasoning ───

PER_METHOD_PROMPT = """You are an expert in Android taint analysis. You will be shown the Java source code of a single method from an Android app.

Your task: Determine how taint flows through this method.

Context:
- The taint source: {source_desc}
- The taint sink: {sink_desc}

Method Java source code:
```java
{method_body}
```

Analyze the data flow within this method. Answer in this exact JSON format:
```json
{{
  "taint_entry": "how taint enters this method (e.g., 'return value of getIntent()', 'method parameter 0', 'field access this.intent')",
  "taint_exit": "how taint leaves this method (e.g., 'argument 0 of startActivity()', 'return value', 'field write this.data')",
  "taint_propagation": "step-by-step description of how taint value flows from entry to exit within this method",
  "confidence": "high|medium|low",
  "method_complexity": "simple|medium|complex"
}}
```

Focus ONLY on data flow within this single method."""


def run_verification_1(
    taint_paths: list[dict],
    jadx_dir: Path,
    config: LLMConfig,
    max_methods: int = 20,
) -> dict[str, Any]:
    """验证 1: Per-method taint reasoning accuracy."""
    print("\n" + "=" * 80)
    print("验证 1: Per-method taint 推理准确率")
    print("=" * 80)

    method_facts = extract_per_method_ground_truth(taint_paths)
    print(f"  Ground truth: {len(method_facts)} methods with taint facts")

    # Select diverse methods
    selected = []
    seen_methods = set()
    for mf in method_facts:
        if mf["method"] not in seen_methods and len(selected) < max_methods:
            seen_methods.add(mf["method"])
            selected.append(mf)

    print(f"  Selected {len(selected)} unique methods for testing")

    results = []
    for mf in selected:
        method_sig = mf["method"]
        method_body = extract_java_for_method(jadx_dir, method_sig)

        if not method_body:
            print(f"  ⚠ No Java source for {method_sig[:60]}")
            results.append({"method": method_sig, "status": "no_source", "correct": None})
            continue

        # Build context
        source_desc = "; ".join(
            f"{e['type']}: {e['statement'][:80]}" for e in mf["entries"][:3]
        ) or "unknown source"
        sink_desc = "; ".join(
            f"{e['type']}: {e['statement'][:80]}" for e in mf["exits"][:3]
        ) or "unknown sink"

        prompt = PER_METHOD_PROMPT.format(
            source_desc=source_desc,
            sink_desc=sink_desc,
            method_body=method_body[:4000],
        )

        llm_result = call_llm(
            prompt, config,
            system_prompt="You are an expert Android taint analyst. Respond with valid JSON only.",
            timeout_seconds=120,
        )

        if llm_result.get("status") != "complete":
            print(f"  ⚠ LLM error for {method_sig[:60]}: {llm_result.get('error', '')[:50]}")
            results.append({"method": method_sig, "status": "llm_error", "correct": None})
            continue

        response_text = llm_result.get("response", "")
        llm_analysis = _parse_json_response(response_text)
        comparison = _compare_per_method(llm_analysis, mf)

        results.append({
            "method": method_sig,
            "status": "complete",
            "llm_analysis": llm_analysis,
            "ground_truth": mf,
            "comparison": comparison,
            "correct": comparison["overall_correct"],
            "both_correct": comparison["both_correct"],
            "complexity": llm_analysis.get("method_complexity", "unknown"),
            "method_body_preview": method_body[:200],
        })

        symbol = "✅" if comparison["both_correct"] else "🔶" if comparison["overall_correct"] else "❌"
        print(f"  {symbol} {method_sig[:60]}")
        print(f"     entry: {'✅' if comparison['entry_correct'] else '❌'} "
              f"exit: {'✅' if comparison['exit_correct'] else '❌'} "
              f"complexity: {llm_analysis.get('method_complexity', '?')}")

    # Compute accuracy
    completed = [r for r in results if r["status"] == "complete"]
    if not completed:
        return {"status": "no_completed", "accuracy": None, "verdict": "NO-GO"}

    correct = sum(1 for r in completed if r["correct"])
    both_correct = sum(1 for r in completed if r.get("both_correct"))
    accuracy = correct / len(completed)
    strict_accuracy = both_correct / len(completed)

    by_complexity = {}
    for r in completed:
        c = r.get("complexity", "unknown")
        if c not in by_complexity:
            by_complexity[c] = {"correct": 0, "total": 0}
        by_complexity[c]["total"] += 1
        if r["correct"]:
            by_complexity[c]["correct"] += 1

    verdict = "GO" if accuracy >= 0.70 else "NO-GO" if accuracy < 0.50 else "MARGINAL"

    print(f"\n  📊 Per-method accuracy (any correct): {accuracy:.1%} ({correct}/{len(completed)})")
    print(f"  📊 Per-method accuracy (both correct): {strict_accuracy:.1%} ({both_correct}/{len(completed)})")
    for c, stats in sorted(by_complexity.items()):
        ca = stats["correct"] / stats["total"] if stats["total"] else 0
        print(f"    {c}: {ca:.1%} ({stats['correct']}/{stats['total']})")
    print(f"  🏁 Verdict: {verdict}")

    return {
        "status": "complete",
        "accuracy": accuracy,
        "strict_accuracy": strict_accuracy,
        "by_complexity": by_complexity,
        "verdict": verdict,
        "results": results,
    }


# ─── Verification 2: Step-by-step vs one-shot ───

ONESHOT_PROMPT = """You are an expert Android taint analyst. Given the Java source code of relevant methods, determine whether tainted data can flow from the source to the sink.

Source: {source_desc}
Sink: {sink_desc}

Java source code:
```java
{source_code}
```

Answer in this exact JSON format:
```json
{{
  "taint_reachable": true/false,
  "taint_trace": [
    {{"class": "ClassName", "method": "methodName", "taint_variable": "variableName", "operation": "key operation"}}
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

Method Java source code:
```java
{method_body}
```

Based on the taint state and this method's source code, determine:
1. How does taint propagate through this method?
2. Where does taint exit this method (which method call carries the taint forward)?

Answer in this exact JSON format:
```json
{{
  "taint_propagation": "how taint moves through this method",
  "taint_exit": "how taint leaves this method (e.g., 'argument 0 of startActivity()')",
  "next_taint_var": "the variable carrying taint into the next method",
  "next_method": "the next method in the call chain (if known from the source code)",
  "confidence": "high|medium|low"
}}
```"""


def run_verification_2(
    taint_paths: list[dict],
    jadx_dir: Path,
    config: LLMConfig,
) -> dict[str, Any]:
    """验证 2: Step-by-step vs one-shot reasoning comparison."""
    print("\n" + "=" * 80)
    print("验证 2: 逐步推理 vs 一次性推理的质量差异")
    print("=" * 80)

    # Select paths with 3+ nodes
    complex_paths = [p for p in taint_paths if len(p.get("path", [])) >= 3]
    if not complex_paths:
        print("  ⚠ No multi-method paths found")
        return {"status": "no_complex_paths", "verdict": None}

    # Pick up to 3 diverse paths
    test_paths = []
    seen_sources = set()
    for p in complex_paths:
        src = p.get("source", {}).get("method", "")
        if src not in seen_sources and len(test_paths) < 3:
            seen_sources.add(src)
            test_paths.append(p)

    print(f"  Testing with {len(test_paths)} multi-method paths")

    oneshot_scores = []
    stepbystep_scores = []

    for pi, test_path in enumerate(test_paths):
        source = test_path.get("source", {})
        sink = test_path.get("sink", {})
        path_nodes = test_path.get("path", [])

        source_desc = f"{source.get('statement', '')} in {source.get('method', '')}"
        sink_desc = f"{sink.get('statement', '')} in {sink.get('method', '')}"
        print(f"\n  Path {pi+1}: {len(path_nodes)} nodes")

        # Collect Java source for all methods in the path
        source_parts = []
        methods_in_path = []
        for node in path_nodes:
            method = node.get("method", "")
            if method not in methods_in_path:
                methods_in_path.append(method)
                java_body = extract_java_for_method(jadx_dir, method)
                if java_body:
                    source_parts.append(f"// {method}\n{java_body[:2000]}")

        source_code = "\n\n".join(source_parts)

        # ── Approach B: One-shot ──
        print(f"    Running one-shot...")
        oneshot_prompt = ONESHOT_PROMPT.format(
            source_desc=source_desc,
            sink_desc=sink_desc,
            source_code=source_code[:15000],
        )

        oneshot_result = call_llm(
            oneshot_prompt, config,
            system_prompt="You are an expert Android taint analyst. Respond with valid JSON only.",
            timeout_seconds=180,
        )

        oneshot_score = 0
        if oneshot_result.get("status") == "complete":
            oneshot_analysis = _parse_json_response(oneshot_result.get("response", ""))
            oneshot_score = _score_trace(oneshot_analysis, path_nodes)
            print(f"    One-shot: reachable={oneshot_analysis.get('taint_reachable')}, "
                  f"trace_len={len(oneshot_analysis.get('taint_trace', []))}, "
                  f"score={oneshot_score:.1%}")
        else:
            print(f"    One-shot error: {oneshot_result.get('error', '')[:50]}")

        # ── Approach D: Step-by-step ──
        print(f"    Running step-by-step...")
        step_results = []
        taint_var = source.get("access_path", "") or "$r0"

        method_nodes = {}
        for node in path_nodes:
            method = node.get("method", "")
            if method not in method_nodes:
                method_nodes[method] = []
            method_nodes[method].append(node)

        for mi, (method, nodes) in enumerate(method_nodes.items()):
            java_body = extract_java_for_method(jadx_dir, method)
            if not java_body:
                step_results.append({"step": mi, "method": method, "status": "no_source"})
                continue

            taint_entry = nodes[0].get("statement", "unknown") if nodes else "unknown"

            step_prompt = STEPBYSTEP_PROMPT.format(
                taint_var=taint_var,
                current_method=method,
                taint_entry=taint_entry,
                method_body=java_body[:3000],
            )

            step_result = call_llm(
                step_prompt, config,
                system_prompt="You are an expert Android taint analyst. Respond with valid JSON only.",
                timeout_seconds=60,
            )

            if step_result.get("status") == "complete":
                step_analysis = _parse_json_response(step_result.get("response", ""))
                taint_var = step_analysis.get("next_taint_var", taint_var)
                step_results.append({
                    "step": mi, "method": method, "status": "complete",
                    "analysis": step_analysis,
                })
                print(f"    Step {mi+1}: {method[:50]} → exit={step_analysis.get('taint_exit', '?')[:40]}")
            else:
                step_results.append({"step": mi, "method": method, "status": "llm_error"})

        stepbystep_score = _score_step_results(step_results, path_nodes)
        oneshot_scores.append(oneshot_score)
        stepbystep_scores.append(stepbystep_score)
        print(f"    Scores: one-shot={oneshot_score:.1%}, step-by-step={stepbystep_score:.1%}")

    # Aggregate
    avg_oneshot = sum(oneshot_scores) / len(oneshot_scores) if oneshot_scores else 0
    avg_stepbystep = sum(stepbystep_scores) / len(stepbystep_scores) if stepbystep_scores else 0
    diff = avg_stepbystep - avg_oneshot

    verdict = "GO" if diff >= 0.15 else "NO-GO" if diff < 0.10 else "MARGINAL"

    print(f"\n  📊 Avg one-shot: {avg_oneshot:.1%}")
    print(f"  📊 Avg step-by-step: {avg_stepbystep:.1%}")
    print(f"  📊 Difference: {diff:+.1%}")
    print(f"  🏁 Verdict: {verdict}")

    return {
        "status": "complete",
        "oneshot_scores": oneshot_scores,
        "stepbystep_scores": stepbystep_scores,
        "avg_oneshot": avg_oneshot,
        "avg_stepbystep": avg_stepbystep,
        "difference": diff,
        "verdict": verdict,
    }


# ─── Verification 3: Jimple/Java statement verification ───

def run_verification_3(
    v1_results: dict[str, Any],
    jadx_dir: Path,
) -> dict[str, Any]:
    """验证 3: Statement verification feasibility."""
    print("\n" + "=" * 80)
    print("验证 3: Java 语句验证的可行性")
    print("=" * 80)

    v1_method_results = v1_results.get("results", [])
    completed = [r for r in v1_method_results if r.get("status") == "complete"]

    if not completed:
        print("  ⚠ No completed v1 results")
        return {"status": "no_v1_results", "verdict": None}

    llm_errors = 0
    errors_caught = 0
    verification_results = []

    for r in completed:
        method_sig = r.get("method", "")
        llm_analysis = r.get("llm_analysis", {})
        ground_truth = r.get("ground_truth", {})
        comparison = r.get("comparison", {})

        method_body = extract_java_for_method(jadx_dir, method_sig)
        checks = _verify_statements(llm_analysis, method_body, ground_truth)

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
        ) if checks else "no checks"
        symbol = "✅" if is_correct else "❌"
        print(f"  {symbol} {method_sig[:60]}: {check_summary}")

    catch_rate = errors_caught / llm_errors if llm_errors else 0
    verdict = "GO" if catch_rate >= 0.60 else "NO-GO" if catch_rate < 0.30 else "MARGINAL"

    print(f"\n  📊 LLM errors: {llm_errors}/{len(completed)}")
    print(f"  📊 Errors caught: {errors_caught}/{llm_errors} ({catch_rate:.1%})")
    print(f"  🏁 Verdict: {verdict}")

    return {
        "status": "complete",
        "llm_errors": llm_errors,
        "errors_caught": errors_caught,
        "catch_rate": catch_rate,
        "verdict": verdict,
        "verification_results": verification_results,
    }


def _verify_statements(
    llm_analysis: dict[str, Any],
    method_body: str,
    ground_truth: dict[str, Any],
) -> list[dict[str, Any]]:
    """Run verification checks on LLM output against Java source."""
    checks = []
    llm_entry = str(llm_analysis.get("taint_entry", "")).lower()
    llm_exit = str(llm_analysis.get("taint_exit", "")).lower()
    src_lower = method_body.lower() if method_body else ""

    # Check 1: getIntent claim → verify in source
    if "getintent" in llm_entry:
        has = "getintent" in src_lower
        gt_has = any("getintent" in e.get("statement", "").lower() for e in ground_truth.get("entries", []))
        checks.append({
            "name": "getintent_exists",
            "llm_claim": "getIntent entry",
            "source_has": has,
            "gt_has": gt_has,
            "passed": has,
            "caught": not has and (gt_has != has),
        })

    # Check 2: startActivity claim → verify in source
    if "startactivity" in llm_exit:
        has = "startactivity" in src_lower
        gt_has = any("startactivity" in e.get("statement", "").lower() for e in ground_truth.get("exits", []))
        checks.append({
            "name": "startactivity_exists",
            "llm_claim": "startActivity exit",
            "source_has": has,
            "gt_has": gt_has,
            "passed": has,
            "caught": not has and (gt_has != has),
        })

    # Check 3: loadUrl claim → verify in source
    if "loadurl" in llm_exit:
        has = "loadurl" in src_lower
        gt_has = any("loadurl" in e.get("statement", "").lower() for e in ground_truth.get("exits", []))
        checks.append({
            "name": "loadurl_exists",
            "llm_claim": "loadUrl exit",
            "source_has": has,
            "gt_has": gt_has,
            "passed": has,
            "caught": not has and (gt_has != has),
        })

    # Check 4: Parameter claim → verify in source
    param_match = re.search(r"parameter\s*(\d+)", llm_entry)
    if param_match:
        param_idx = int(param_match.group(1))
        # Check if the method has that many parameters
        has_param = src_lower.count("@parameter") > param_idx or f"param{param_idx}" in src_lower
        # In Java, check method signature for parameter count
        method_sig_match = re.search(r'\(([^)]*)\)\s*\{', src_lower)
        if method_sig_match:
            params = [p.strip() for p in method_sig_match.group(1).split(",") if p.strip()]
            has_param = len(params) > param_idx
        gt_has = any("@parameter" in e.get("statement", "").lower() for e in ground_truth.get("entries", []))
        checks.append({
            "name": "parameter_exists",
            "llm_claim": f"parameter {param_idx}",
            "source_has": has_param,
            "gt_has": gt_has,
            "passed": has_param,
            "caught": not has_param and (gt_has != has_param),
        })

    # Check 5: Return value claim → verify in source
    if "return" in llm_exit:
        has_return = "return " in src_lower or "return;" in src_lower
        gt_has = any("return" in e.get("statement", "").lower() for e in ground_truth.get("exits", []))
        checks.append({
            "name": "return_statement",
            "llm_claim": "return value exit",
            "source_has": has_return,
            "gt_has": gt_has,
            "passed": has_return,
            "caught": not has_return and (gt_has != has_return),
        })

    # Check 6: Field access claim → verify in source
    if "field" in llm_entry or "this." in llm_entry:
        has_field = "this." in src_lower
        gt_has = any("this.<" in e.get("statement", "").lower() for e in ground_truth.get("entries", []))
        checks.append({
            "name": "field_access",
            "llm_claim": "field access entry",
            "source_has": has_field,
            "gt_has": gt_has,
            "passed": has_field,
            "caught": not has_field and (gt_has != has_field),
        })

    # Check 7: Variable name consistency
    # Extract Java variable names from LLM output
    for var_name in re.findall(r"\b(\w+)\s*=", llm_entry + " " + llm_exit):
        if len(var_name) > 2 and var_name not in ("the", "this", "via", "into", "from"):
            has_var = var_name in src_lower
            if not has_var:
                checks.append({
                    "name": f"variable_{var_name}",
                    "llm_claim": f"variable {var_name}",
                    "source_has": False,
                    "passed": False,
                    "caught": True,
                })

    return checks


# ─── Shared utilities ───

def _parse_json_response(text: str) -> dict[str, Any]:
    fence_match = re.search(r"```(?:json)?\s*\n(.*?)\n```", text, re.S)
    if fence_match:
        text = fence_match.group(1)
    try:
        return json.loads(text)
    except json.JSONDecodeError:
        brace_match = re.search(r"\{[\s\S]*\}", text)
        if brace_match:
            try:
                return json.loads(brace_match.group())
            except json.JSONDecodeError:
                pass
    return {"raw_response": text}


def _compare_per_method(llm: dict[str, Any], ground_truth: dict[str, Any]) -> dict[str, Any]:
    """Compare LLM per-method analysis with ground truth."""
    llm_entry = str(llm.get("taint_entry", "")).lower()
    llm_exit = str(llm.get("taint_exit", "")).lower()

    entry_correct = False
    exit_correct = False

    for gt_entry in ground_truth.get("entries", []):
        entry_type = gt_entry.get("type", "").lower()
        if entry_type == "getintent_return" and "getintent" in llm_entry:
            entry_correct = True
        elif entry_type == "bundle_return" and ("getextras" in llm_entry or "bundle" in llm_entry):
            entry_correct = True
        elif entry_type == "string_extra_return" and ("getstringextra" in llm_entry or "extra" in llm_entry):
            entry_correct = True
        elif entry_type == "return_value" and ("return" in llm_entry or "invoke" in llm_entry):
            entry_correct = True
        elif entry_type == "parameter" and "parameter" in llm_entry:
            entry_correct = True
        elif entry_type == "field_read" and ("field" in llm_entry or "this." in llm_entry):
            entry_correct = True
        elif entry_type == "uri_getdata_return" and ("getdata" in llm_entry or "uri" in llm_entry):
            entry_correct = True
        # Generic: if LLM mentions the right API name
        if not entry_correct:
            stmt = gt_entry.get("statement", "").lower()
            for kw in ["getintent", "getextras", "getdata", "getstringextra", "getqueryparameter"]:
                if kw in stmt and kw in llm_entry:
                    entry_correct = True
                    break

    for gt_exit in ground_truth.get("exits", []):
        exit_type = gt_exit.get("type", "").lower()
        if exit_type == "startactivity_argument" and "startactivity" in llm_exit:
            exit_correct = True
        elif exit_type == "loadurl_argument" and "loadurl" in llm_exit:
            exit_correct = True
        elif exit_type == "invoke_argument" and ("argument" in llm_exit or "invoke" in llm_exit or "startactivity" in llm_exit):
            exit_correct = True
        elif exit_type == "return_value" and "return" in llm_exit:
            exit_correct = True
        elif exit_type == "field_write" and ("field" in llm_exit or "this." in llm_exit):
            exit_correct = True
        # Generic: if LLM mentions the right API name
        if not exit_correct:
            stmt = gt_exit.get("statement", "").lower()
            for kw in ["startactivity", "loadurl", "rawquery", "startservice", "sendbroadcast"]:
                if kw in stmt and kw in llm_exit:
                    exit_correct = True
                    break

    overall_correct = entry_correct or exit_correct
    both_correct = entry_correct and exit_correct

    return {
        "entry_correct": entry_correct,
        "exit_correct": exit_correct,
        "both_correct": both_correct,
        "overall_correct": overall_correct,
    }


def _score_trace(analysis: dict[str, Any], ground_truth_nodes: list[dict]) -> float:
    """Score a taint trace against ground truth. Returns 0.0 to 1.0."""
    if not analysis or not ground_truth_nodes:
        return 0.0
    trace = analysis.get("taint_trace", [])
    if not trace:
        return 0.3 if analysis.get("taint_reachable") else 0.0

    # Extract unique method names from ground truth
    gt_methods = set()
    for node in ground_truth_nodes:
        method = node.get("method", "")
        m = re.search(r"(\w+)\(", method)
        if m:
            gt_methods.add(m.group(1).lower())

    if not gt_methods:
        return 0.5

    # Count how many unique ground truth methods are covered by the trace
    covered = set()
    for step in trace:
        step_method = str(step.get("method", "")).lower()
        step_class = str(step.get("class", "")).lower()
        for gt_m in gt_methods:
            if gt_m in step_method or gt_m in step_class:
                covered.add(gt_m)
                break

    return min(1.0, len(covered) / len(gt_methods))


def _score_step_results(step_results: list[dict], ground_truth_nodes: list[dict]) -> float:
    """Score step-by-step results against ground truth. Returns 0.0 to 1.0.

    For each step, check if the LLM correctly identified the taint exit mechanism.
    A step is correct if the exit matches the corresponding ground truth node.
    """
    completed = [r for r in step_results if r.get("status") == "complete"]
    if not completed:
        return 0.0

    correct = 0
    total = len(completed)

    for step in completed:
        analysis = step.get("analysis", {})
        llm_exit = str(analysis.get("taint_exit", "")).lower()
        llm_next = str(analysis.get("next_method", "")).lower()

        # Check if the exit matches any ground truth node
        step_matched = False
        for node in ground_truth_nodes:
            gt_stmt = node.get("statement", "").lower()

            # Strategy 1: Match standard API names
            for kw in ["startactivity", "loadurl", "getintent", "getextras",
                        "getstringextra", "startservice", "sendbroadcast",
                        "getdata", "getparcelableextra"]:
                if kw in llm_exit and kw in gt_stmt:
                    step_matched = True
                    break
            if step_matched:
                break

            # Strategy 2: Match method names from Jimple statements
            # Extract method name from the Jimple statement: "virtualinvoke $r5.<...f: int a(...)>"
            # → method name is "a"
            jimple_method_match = re.search(r"<[\w.$]+:\s+[\w$\[\]']+?\s+(\w+)\(", gt_stmt)
            if jimple_method_match:
                gt_method_name = jimple_method_match.group(1).lower()
                if gt_method_name in llm_exit and len(gt_method_name) > 1:
                    step_matched = True
                    break

            # Strategy 3: Match class name from Jimple statements
            jimple_class_match = re.search(r"<([\w.$]+):\s+", gt_stmt)
            if jimple_class_match:
                gt_class_short = jimple_class_match.group(1).split(".")[-1].lower()
                if gt_class_short in llm_exit and len(gt_class_short) > 1:
                    step_matched = True
                    break

        if step_matched:
            correct += 1

    return min(1.0, correct / total) if total else 0.0


# ─── Main ───

def main():
    parser = argparse.ArgumentParser(description="Verify Plan D experiments")
    parser.add_argument("--only", choices=["v1", "v2", "v3"], help="Run only one verification")
    parser.add_argument("--output-dir", type=Path, default=ROOT / "output" / "verify-plan-d")
    args = parser.parse_args()

    output_dir = args.output_dir
    output_dir.mkdir(parents=True, exist_ok=True)

    config = LLMConfig.from_env()
    config.timeout = 180
    print(f"LLM config: api={config.api}, model={config.model}")

    # Load production results
    if PROD_RESULTS.is_file():
        with open(PROD_RESULTS, encoding="utf-8") as f:
            prod_data = json.load(f)
        taint_paths = prod_data.get("paths", [])
        jadx_dir = PROD_JADX_DIR
        print(f"Loaded {len(taint_paths)} paths from production APK")
        print(f"JADX dir: {jadx_dir} ({'exists' if jadx_dir.is_dir() else 'MISSING'})")
    else:
        print("❌ No FlowDroid results found")
        return 1

    # Run verifications
    all_results = {}

    if args.only in (None, "v1"):
        v1 = run_verification_1(taint_paths, jadx_dir, config)
        all_results["v1"] = v1

    if args.only in (None, "v2"):
        v2 = run_verification_2(taint_paths, jadx_dir, config)
        all_results["v2"] = v2

    if args.only in (None, "v3"):
        v3 = run_verification_3(all_results.get("v1", {"results": []}), jadx_dir)
        all_results["v3"] = v3

    # Save results
    final_file = output_dir / "verify_plan_d_results.json"
    final_file.write_text(
        json.dumps(all_results, indent=2, ensure_ascii=False, default=str),
        encoding="utf-8",
    )

    # Summary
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
        print(f"  验证 3 (验证捕捉率): {cr:.1%} — {v3.get('verdict', 'N/A')}")
        print(f"    Go/No-Go: {'✅ Go' if cr >= 0.60 else '❌ No-Go' if cr < 0.30 else '⚠️ Marginal'}")

    print(f"\n  📁 Results: {final_file}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
