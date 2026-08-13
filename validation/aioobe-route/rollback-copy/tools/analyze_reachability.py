#!/usr/bin/env python3
"""Analyze reachability vs solver results from existing scan output.

This tool reads an existing scan output directory and produces a comparison
between the callgraph reachability (P0/P1/P2) and the actual solver outcomes.

Usage:
  python3 tools/analyze_reachability.py <scan-output-dir>

Or analyze multiple scans:
  python3 tools/analyze_reachability.py out/scan-1 out/scan-2 out/scan-3
"""
from __future__ import annotations

import json
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))


def analyze_scan_output(scan_dir: Path) -> dict | None:
    """Analyze a single scan output directory."""
    # Load scan result
    scan_json = scan_dir / "scan.json"
    if not scan_json.is_file():
        # Try to find the scan result
        candidates = list(scan_dir.glob("*.json"))
        for c in candidates:
            try:
                data = json.loads(c.read_text(encoding="utf-8"))
                if "findings" in data:
                    scan_json = c
                    break
            except (json.JSONDecodeError, OSError):
                continue

    if not scan_json.is_file():
        return None

    scan_data = json.loads(scan_json.read_text(encoding="utf-8"))

    # Load reachability data
    reachability_path = scan_dir / "stage/scenario-reachability.json"
    reachability_data = {}
    if reachability_path.is_file():
        reachability_data = json.loads(
            reachability_path.read_text(encoding="utf-8")
        )

    # Load FlowDroid results
    flowdroid_status = "unknown"
    flowdroid_path_count = 0
    for stage in scan_data.get("stages", []):
        if stage.get("stage") == "flowdroid":
            flowdroid_status = stage.get("status", "unknown")
            flowdroid_path_count = stage.get("path_count", 0)
            break

    # Build per-scenario comparison
    findings = scan_data.get("findings", [])
    findings_map = {f["scenario_id"]: f for f in findings}

    comparisons = []
    for sc_reach in reachability_data.get("scenarios", []):
        sid = sc_reach["scenario_id"]
        finding = findings_map.get(sid, {})
        evidence_level = finding.get("evidence_level", "")
        solver_had_path = evidence_level in (
            "static_taint_path",
            "callgraph_verified_llm",
        )
        verdict = finding.get("verdict", "not_seen")

        comparisons.append({
            "scenario_id": sid,
            "priority": sc_reach["priority"],
            "reachable": sc_reach["reachable"],
            "path_hints": len(sc_reach.get("path_hints", [])),
            "solver_had_path": solver_had_path,
            "evidence_level": evidence_level,
            "verdict": verdict,
            "category": _categorize(sc_reach["priority"], solver_had_path),
        })

    # Also add scenarios that have findings but no reachability data
    for sid, finding in findings_map.items():
        if not any(c["scenario_id"] == sid for c in comparisons):
            evidence_level = finding.get("evidence_level", "")
            solver_had_path = evidence_level in (
                "static_taint_path",
                "callgraph_verified_llm",
            )
            comparisons.append({
                "scenario_id": sid,
                "priority": "unknown",
                "reachable": False,
                "path_hints": 0,
                "solver_had_path": solver_had_path,
                "evidence_level": evidence_level,
                "verdict": finding.get("verdict", "not_seen"),
                "category": _categorize("unknown", solver_had_path),
            })

    return {
        "scan_dir": str(scan_dir),
        "artifact": scan_data.get("artifact", {}),
        "flowdroid_status": flowdroid_status,
        "flowdroid_path_count": flowdroid_path_count,
        "reachability_summary": reachability_data.get("summary", {}),
        "comparisons": comparisons,
    }


def _categorize(priority: str, solver_had_path: bool) -> str:
    """Categorize the reachability-solver relationship."""
    if priority == "P0" and solver_had_path:
        return "TP"  # True Positive: reachability correctly predicted solver path
    elif priority == "P0" and not solver_had_path:
        return "FP"  # False Positive: reachability said path exists, solver didn't find it
        # (This is expected — callgraph over-approximates, sanitization/guard may block)
    elif priority != "P0" and solver_had_path:
        return "FN"  # False Negative: callgraph missed the path — BAD
    else:
        return "TN"  # True Negative: no reachability, no solver path


def print_analysis(results: list[dict]) -> None:
    """Print a human-readable analysis."""
    all_comparisons = []
    for r in results:
        all_comparisons.extend(r["comparisons"])

    # Counts
    tp = sum(1 for c in all_comparisons if c["category"] == "TP")
    fp = sum(1 for c in all_comparisons if c["category"] == "FP")
    fn = sum(1 for c in all_comparisons if c["category"] == "FN")
    tn = sum(1 for c in all_comparisons if c["category"] == "TN")
    total = len(all_comparisons)

    print(f"\n{'='*70}")
    print("REACHABILITY vs SOLVER ANALYSIS")
    print(f"{'='*70}")
    print(f"Total scenarios analyzed: {total}")
    print()

    # Confusion matrix
    print("Confusion Matrix (reachability = test, solver = ground truth):")
    print(f"  TP (P0 + solver path):     {tp:3d}  — reachability correctly predicted path")
    print(f"  FP (P0 + no solver path):   {fp:3d}  — over-approximation (expected, sanitization)")
    print(f"  FN (non-P0 + solver path):  {fn:3d}  — MISSED by callgraph (BAD)")
    print(f"  TN (non-P0 + no solver):    {tn:3d}  — correctly no path")
    print()

    # Per-scan details
    for r in results:
        print(f"--- {r['scan_dir']} ---")
        print(f"  FlowDroid: {r['flowdroid_status']}, paths={r['flowdroid_path_count']}")
        summary = r.get("reachability_summary", {})
        print(f"  Reachability: P0={summary.get('p0_count', 0)}, P1={summary.get('p1_count', 0)}, P2={summary.get('p2_count', 0)}")
        for c in r["comparisons"]:
            flag = "⚠️" if c["category"] == "FN" else "  "
            print(f"  {flag} {c['scenario_id']:45s} pri={c['priority']} solver={'path' if c['solver_had_path'] else 'no-path':8s} cat={c['category']}")
        print()

    # Decision guidance
    print(f"{'='*70}")
    print("DECISION GUIDANCE")
    print(f"{'='*70}")
    if fn == 0:
        print("✅ No false negatives — callgraph reachability never misses a solver path.")
        print("   Plan B is safe to adopt: P2 scenarios can safely skip the solver.")
    else:
        print(f"⚠️  {fn} false negative(s) — callgraph missed paths that the solver found.")
        print("   These scenarios MUST keep solver coverage. Plan B needs callgraph improvement")
        print("   before P2 scenarios can safely skip the solver.")
        # List the FN scenarios
        fn_scenarios = set()
        for c in all_comparisons:
            if c["category"] == "FN":
                fn_scenarios.add(c["scenario_id"])
        print(f"   FN scenarios: {', '.join(sorted(fn_scenarios))}")

    if fp > 0:
        print(f"ℹ️  {fp} false positive(s) — P0 scenarios where solver found no path.")
        print("   This is expected: callgraph over-approximates (no sanitization/guard analysis).")
        print("   P0 correctly identifies 'worth running the solver' even if no taint path exists.")


def main():
    if len(sys.argv) < 2:
        print("Usage: python3 tools/analyze_reachability.py <scan-output-dir> [...]")
        print("  Analyze existing scan outputs for reachability vs solver comparison.")
        sys.exit(1)

    results = []
    for path_str in sys.argv[1:]:
        scan_dir = Path(path_str)
        if not scan_dir.is_dir():
            print(f"Warning: {scan_dir} is not a directory, skipping")
            continue
        r = analyze_scan_output(scan_dir)
        if r:
            results.append(r)
        else:
            print(f"Warning: no scan data found in {scan_dir}")

    if not results:
        print("No scan results found. Run 'ampkit scan' first, then analyze the output directory.")
        sys.exit(1)

    print_analysis(results)


if __name__ == "__main__":
    main()
