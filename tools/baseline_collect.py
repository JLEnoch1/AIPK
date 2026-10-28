#!/usr/bin/env python3
"""Baseline data collection for Plan A/B comparison.

Runs the full pipeline on fixture APKs and collects:
  - Per-stage timing (preflight, manifest, jadx, semgrep, appshark, flowdroid)
  - FlowDroid solver status (success, crash, timeout, zero-path)
  - Per-scenario recall (taint paths found, verdict)
  - Callgraph reachability (P0/P1/P2 triage from scenario_reachability.py)

Usage:
  python3 tools/baseline_collect.py [--output-dir /tmp/baseline-results]

Output:
  baseline-results/
    summary.json           — aggregate metrics across all APKs
    per-apk/
      <sha256>.json        — per-APK detailed results
    comparison/
      reachability-vs-solver.json  — P0/P1/P2 vs actual solver outcomes
"""
from __future__ import annotations

import json
import sys
import time
from pathlib import Path

# Add project root to path
ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))


# ─── Fixture APKs ───

FIXTURES = {
    "deeplink-webview": {
        "vulnerable": ROOT / "prototype/falsification-001/apks/vulnerable.apk",
        "safe": ROOT / "prototype/falsification-001/apks/safe.apk",
        "guard-ignored": ROOT / "prototype/falsification-001/apks/guard-ignored.apk",
        "guard-wrong-branch": ROOT / "prototype/falsification-001/apks/guard-wrong-branch.apk",
    },
    "intent-redirect": {
        "vulnerable": ROOT / "prototype/intent-redirect/apks/vulnerable.apk",
        "safe": ROOT / "prototype/intent-redirect/apks/safe.apk",
        "guard-ignored": ROOT / "prototype/intent-redirect/apks/guard-ignored.apk",
        "wrong-branch": ROOT / "prototype/intent-redirect/apks/wrong-branch.apk",
        "attacker-allowlist": ROOT / "prototype/intent-redirect/apks/attacker-allowlist.apk",
    },
}


def collect_apk_baseline(
    apk_path: Path,
    profile: str = "static-m2",
    output_dir: Path | None = None,
) -> dict:
    """Run pipeline on a single APK and collect baseline metrics.

    Returns a dict with:
      - apk: path, sha256, size
      - timing: per-stage elapsed_ms
      - flowdroid: status, coverage, path_count, solver diagnostics
      - reachability: P0/P1/P2 triage from scenario_reachability.py
      - findings: per-scenario verdicts and evidence levels
    """
    from ampkit_static.pipeline import scan_apk
    from ampkit_static.stages.infra import cache_root

    if not apk_path.is_file():
        return {"error": f"APK not found: {apk_path}"}

    scan_output = output_dir or (ROOT / f".baseline-temp/{apk_path.stem}")
    if scan_output.exists():
        import shutil
        shutil.rmtree(scan_output)

    start = time.monotonic()
    try:
        result = scan_apk(
            apk=apk_path,
            output=scan_output,
            profile=profile,
            cache_dir=cache_root(),
            use_cache=True,
            always_deep=False,
            inject_fault=None,
            appshark_timeout_seconds=300,
            flowdroid_timeout_seconds=1800,
            llm_enabled=False,
        )
    except Exception as e:
        return {"error": str(e), "apk": str(apk_path)}
    elapsed = round((time.monotonic() - start) * 1000)

    # Extract metrics from result
    metrics = {
        "apk": {
            "path": str(apk_path),
            "name": apk_path.name,
            "sha256": result.get("artifact", {}).get("sha256", ""),
            "size_bytes": apk_path.stat().st_size,
        },
        "total_elapsed_ms": elapsed,
        "timing": {},
        "flowdroid": {},
        "reachability": {},
        "findings": {},
    }

    # Per-stage timing
    for stage in result.get("stages", []):
        stage_name = stage.get("stage", "unknown")
        metrics["timing"][stage_name] = stage.get("elapsed_ms", 0)

    # FlowDroid status
    for stage in result.get("stages", []):
        if stage.get("stage") == "flowdroid":
            metrics["flowdroid"] = {
                "status": stage.get("status"),
                "coverage": stage.get("coverage"),
                "path_count": stage.get("path_count", 0),
                "diagnostics": stage.get("diagnostics", {}),
            }
            break

    # Reachability data (from scenario-reachability.json)
    reachability_path = scan_output / "stage/scenario-reachability.json"
    if reachability_path.is_file():
        metrics["reachability"] = json.loads(
            reachability_path.read_text(encoding="utf-8")
        )

    # Per-scenario findings
    for finding in result.get("findings", []):
        scenario_id = finding.get("scenario_id", "unknown")
        metrics["findings"][scenario_id] = {
            "verdict": finding.get("verdict"),
            "evidence_level": finding.get("evidence_level"),
            "confidence": finding.get("confidence"),
        }

    return metrics


def compare_reachability_vs_solver(baseline_results: list[dict]) -> dict:
    """Compare P0/P1/P2 reachability against actual solver outcomes.

    For each scenario in each APK:
      - Was it P0/P1/P2 in the reachability check?
      - Did the solver find a taint path?
      - Did the solver crash/timeout?

    This validates whether reachability correctly predicts solver success.
    """
    comparisons = []
    for result in baseline_results:
        if "error" in result:
            continue
        apk_name = result["apk"]["name"]
        reachability = result.get("reachability", {})
        flowdroid = result.get("flowdroid", {})
        findings = result.get("findings", {})

        for sc_reach in reachability.get("scenarios", []):
            scenario_id = sc_reach["scenario_id"]
            priority = sc_reach["priority"]
            reachable = sc_reach["reachable"]

            # Check if solver found a taint path for this scenario
            finding = findings.get(scenario_id, {})
            solver_had_path = finding.get("evidence_level") in (
                "static_taint_path",
                "callgraph_verified_llm",
            )
            solver_verdict = finding.get("verdict", "not_seen")

            comparisons.append({
                "apk": apk_name,
                "scenario_id": scenario_id,
                "reachability_priority": priority,
                "reachability_reachable": reachable,
                "solver_had_path": solver_had_path,
                "solver_verdict": solver_verdict,
                "match": (
                    (priority == "P0" and solver_had_path)
                    or (priority != "P0" and not solver_had_path)
                ),
            })

    # Summarize
    total = len(comparisons)
    matches = sum(1 for c in comparisons if c["match"])
    p0_with_path = sum(1 for c in comparisons if c["reachability_priority"] == "P0" and c["solver_had_path"])
    p0_without_path = sum(1 for c in comparisons if c["reachability_priority"] == "P0" and not c["solver_had_path"])
    not_p0_with_path = sum(1 for c in comparisons if c["reachability_priority"] != "P0" and c["solver_had_path"])

    return {
        "total": total,
        "matches": matches,
        "match_rate": round(matches / total, 3) if total else 0,
        "p0_with_solver_path": p0_with_path,
        "p0_without_solver_path": p0_without_path,
        "not_p0_with_solver_path": not_p0_with_path,
        "details": comparisons,
        "interpretation": {
            "p0_with_solver_path": "P0 scenarios where solver also found taint path (true positive reachability)",
            "p0_without_solver_path": "P0 scenarios where solver did NOT find taint path (reachability over-approximation — expected, sanitization/guard)",
            "not_p0_with_solver_path": "Non-P0 scenarios where solver found taint path (reachability false negative — BAD, callgraph missed the path)",
        },
    }


def main():
    import argparse

    parser = argparse.ArgumentParser(description="Collect baseline data for Plan A/B comparison")
    parser.add_argument("--output-dir", type=Path, default=Path("/tmp/baseline-results"))
    parser.add_argument("--profile", default="static-m2", help="Scenario profile to use")
    parser.add_argument("--dry-run", action="store_true", help="Only show what would be scanned")
    args = parser.parse_args()

    output_dir = args.output_dir
    output_dir.mkdir(parents=True, exist_ok=True)

    # Collect all APK paths
    all_apks = []
    for group, apks in FIXTURES.items():
        for variant, path in apks.items():
            if path.is_file():
                all_apks.append((group, variant, path))

    print(f"Found {len(all_apks)} fixture APKs:")
    for group, variant, path in all_apks:
        print(f"  {group}/{variant}: {path.name} ({path.stat().st_size} bytes)")

    if args.dry_run:
        print("\nDry run — not executing scans.")
        return

    # Run baseline collection
    results = []
    for group, variant, path in all_apks:
        print(f"\n{'='*60}")
        print(f"Scanning: {group}/{variant} ({path.name})")
        print(f"{'='*60}")
        apk_output = output_dir / "per-apk" / path.stem
        metrics = collect_apk_baseline(path, profile=args.profile, output_dir=apk_output)
        results.append(metrics)

        # Quick summary
        if "error" in metrics:
            print(f"  ERROR: {metrics['error']}")
        else:
            fd = metrics.get("flowdroid", {})
            reach = metrics.get("reachability", {}).get("summary", {})
            print(f"  FlowDroid: {fd.get('status', '?')}, paths={fd.get('path_count', 0)}")
            print(f"  Reachability: P0={reach.get('p0_count', 0)}, P1={reach.get('p1_count', 0)}, P2={reach.get('p2_count', 0)}")

    # Save per-APK results
    per_apk_dir = output_dir / "per-apk"
    per_apk_dir.mkdir(parents=True, exist_ok=True)
    for metrics in results:
        if "error" in metrics:
            continue
        sha = metrics["apk"]["sha256"][:12]
        (per_apk_dir / f"{sha}.json").write_text(
            json.dumps(metrics, indent=2, ensure_ascii=False),
            encoding="utf-8",
        )

    # Compare reachability vs solver
    comparison = compare_reachability_vs_solver(results)
    comparison_dir = output_dir / "comparison"
    comparison_dir.mkdir(parents=True, exist_ok=True)
    (comparison_dir / "reachability-vs-solver.json").write_text(
        json.dumps(comparison, indent=2, ensure_ascii=False),
        encoding="utf-8",
    )

    # Summary
    summary = {
        "total_apks": len(all_apks),
        "successful_scans": len([r for r in results if "error" not in r]),
        "failed_scans": len([r for r in results if "error" in r]),
        "comparison": {
            "total_scenarios": comparison["total"],
            "match_rate": comparison["match_rate"],
            "p0_with_solver_path": comparison["p0_with_solver_path"],
            "p0_without_solver_path": comparison["p0_without_solver_path"],
            "not_p0_with_solver_path": comparison["not_p0_with_solver_path"],
        },
    }
    (output_dir / "summary.json").write_text(
        json.dumps(summary, indent=2, ensure_ascii=False),
        encoding="utf-8",
    )

    print(f"\n{'='*60}")
    print("BASELINE SUMMARY")
    print(f"{'='*60}")
    print(f"APKs scanned: {summary['successful_scans']}/{summary['total_apks']}")
    print(f"Reachability vs Solver match rate: {comparison['match_rate']:.1%}")
    print(f"  P0 with solver path: {comparison['p0_with_solver_path']} (true positive reachability)")
    print(f"  P0 without solver path: {comparison['p0_without_solver_path']} (over-approximation, expected)")
    print(f"  Non-P0 with solver path: {comparison['not_p0_with_solver_path']} (false negative, BAD)")
    print(f"\nResults saved to: {output_dir}")


if __name__ == "__main__":
    main()
