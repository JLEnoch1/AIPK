#!/usr/bin/env python3
"""Experiment: AIOOBE single-thread vs baseline.

Runs FlowDroid with different JVM configurations to distinguish whether the
AbstractHost.getOrComputeTag AIOOBE is caused by concurrent thread access
(which should be fixed by single-thread mode) or by structural Soot bugs
(SimpleLocalDefs:589, which will persist regardless of thread count).

Experiment configurations:
  A: -XX:ActiveProcessorCount=1 -Xms10g -Xmx10g  (solver single-thread)
  B: -XX:ActiveProcessorCount=1 -Xms10g -Xmx10g -XX:+UseSerialGC  (single-thread + serial GC)
  C: baseline (-Xmx10g only)

Each configuration runs 3 times on the same APK with the same source/sink pair.
Records: exit_code, TerminationState, AIOOBE count/sites, leak count, elapsed_ms, peak_rss_kb.

Usage:
  python3 tools/experiment_aioobe_single_thread.py <apk-path> [--output-dir <dir>]
"""

from __future__ import annotations

import argparse
import json
import os
import subprocess
import sys
import time
from pathlib import Path

# Add project root to path
ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))

from ampkit_static.flowdroid_adapter import (
    _build_flowdroid_command,
    _detect_flowdroid_version,
    _detect_xmx,
    _parse_termination_state,
    find_flowdroid,
    flowdroid_runtime_diagnostics,
    source_sink_definition_inventory,
    write_source_sink_files,
)


def run_experiment(
    apk: Path,
    config_name: str,
    jvm_extra_args: list[str],
    soot_patches_jar: Path | None,
    run_index: int,
    stage_dir: Path,
    timeout_seconds: int = 1800,
) -> dict:
    """Run a single FlowDroid experiment and return results."""
    home, jar, java = find_flowdroid()
    if not home or not jar or not java:
        return {"error": "FlowDroid not found", "config": config_name, "run": run_index}

    platforms_dir = ROOT / ".tools/appshark/config/tools/platforms"
    ss_path, _ = write_source_sink_files(
        stage_dir,
        # Use loadUrl-focused source/sink pair
        scenario_sink_signatures=[
            "<android.webkit.WebView: void loadUrl(java.lang.String)>",
        ],
        scenario_source_signatures=[
            "<android.content.Intent: android.net.Uri getData()>",
            "<android.net.Uri: java.lang.String getQueryParameter(java.lang.String)>",
            "<android.content.Intent: java.lang.String getStringExtra(java.lang.String)>",
        ],
    )

    output_file = stage_dir / "flowdroid_results.xml"
    xmx = _detect_xmx()
    version = _detect_flowdroid_version(home, jar)

    command = _build_flowdroid_command(
        java=java, jar=jar, home=home, apk=apk,
        platforms_dir=platforms_dir, ss_path=ss_path,
        output_file=output_file, timeout_seconds=timeout_seconds,
        xmx=xmx, cgalgo="CHA",
        no_callbacks=True,  # large APK
        jimple_dir=stage_dir / "jimple",
        callgraph_dir=stage_dir / "callgraph",
        jvm_extra_args=jvm_extra_args,
        soot_patches_jar=soot_patches_jar,
    )

    started = time.monotonic()
    try:
        result = subprocess.run(
            command,
            cwd=home,
            capture_output=True,
            text=True,
            timeout=timeout_seconds + 300,  # extra margin for process cleanup
        )
        elapsed_ms = round((time.monotonic() - started) * 1000)
        process_result = {
            "exit_code": result.returncode,
            "stdout": result.stdout,
            "stderr": result.stderr,
            "elapsed_ms": elapsed_ms,
            "timed_out": False,
        }
    except subprocess.TimeoutExpired as e:
        elapsed_ms = round((time.monotonic() - started) * 1000)
        process_result = {
            "exit_code": -1,
            "stdout": e.stdout or "",
            "stderr": e.stderr or "",
            "elapsed_ms": elapsed_ms,
            "timed_out": True,
        }

    # Parse TerminationState
    termination_state = _parse_termination_state(output_file)

    # Get diagnostics
    diagnostics = flowdroid_runtime_diagnostics(
        process_result,
        path_count=0,  # we don't parse paths in this experiment
        termination_state=termination_state,
    )

    # Parse taint paths count from stderr (quick, no XML parsing needed)
    log_text = "\n".join(filter(None, [process_result.get("stdout"), process_result.get("stderr")]))
    leak_count = len([line for line in log_text.splitlines()
                      if "The sink" in line and "was called with values from" in line])

    return {
        "config": config_name,
        "run": run_index,
        "exit_code": process_result["exit_code"],
        "elapsed_ms": process_result["elapsed_ms"],
        "timed_out": process_result["timed_out"],
        "termination_state": termination_state,
        "leak_count": leak_count,
        "solver_exception": diagnostics.get("solver_exception"),
        "oom": diagnostics.get("oom"),
        "result_reliability": diagnostics.get("result_reliability"),
        "aioobe_diagnostics": diagnostics.get("aioobe_diagnostics"),
        "zero_path_reason": diagnostics.get("zero_path_reason"),
        "jvm_args": jvm_extra_args,
        "soot_patches_applied": soot_patches_jar is not None and soot_patches_jar.is_file(),
    }


def main():
    parser = argparse.ArgumentParser(description="AIOOBE single-thread experiment")
    parser.add_argument("apk", type=Path, help="Path to APK file")
    parser.add_argument("--output-dir", type=Path, default=ROOT / "tmp" / "experiment-aioobe",
                        help="Output directory for results")
    parser.add_argument("--runs", type=int, default=3, help="Number of runs per config")
    parser.add_argument("--timeout", type=int, default=1800, help="Timeout per run (seconds)")
    parser.add_argument("--no-patches", action="store_true",
                        help="Skip Soot patches (test baseline without patches)")
    args = parser.parse_args()

    apk = args.apk.resolve()
    if not apk.is_file():
        print(f"Error: APK not found: {apk}")
        sys.exit(1)

    output_dir = args.output_dir.resolve()
    output_dir.mkdir(parents=True, exist_ok=True)

    # Check for Soot patches
    soot_patches_jar = ROOT / "tools" / "soot-patches.jar"
    if args.no_patches or not soot_patches_jar.is_file():
        soot_patches_jar = None

    configs = [
        ("A-single-thread", ["-XX:ActiveProcessorCount=1", "-Xms10g"]),
        ("B-single-thread-serial-gc", ["-XX:ActiveProcessorCount=1", "-Xms10g", "-XX:+UseSerialGC"]),
        ("C-baseline", []),
    ]

    all_results = []
    for config_name, jvm_args in configs:
        for run_idx in range(1, args.runs + 1):
            print(f"\n{'='*60}")
            print(f"Config: {config_name} | Run {run_idx}/{args.runs}")
            print(f"JVM args: {jvm_args or '(none)'}")
            print(f"Soot patches: {'yes' if soot_patches_jar else 'no'}")
            print(f"{'='*60}")

            stage_dir = output_dir / f"{config_name}" / f"run-{run_idx}"
            stage_dir.mkdir(parents=True, exist_ok=True)

            result = run_experiment(
                apk=apk,
                config_name=config_name,
                jvm_extra_args=jvm_args,
                soot_patches_jar=soot_patches_jar,
                run_index=run_idx,
                stage_dir=stage_dir,
                timeout_seconds=args.timeout,
            )

            # Print summary
            print(f"\nResult:")
            print(f"  exit_code:     {result['exit_code']}")
            print(f"  termination:   {result.get('termination_state', 'N/A')}")
            print(f"  reliability:   {result.get('result_reliability', 'N/A')}")
            print(f"  solver_exc:    {result.get('solver_exception', 'N/A')}")
            print(f"  oom:           {result.get('oom', 'N/A')}")
            print(f"  leaks:         {result.get('leak_count', 0)}")
            print(f"  elapsed_ms:    {result.get('elapsed_ms', 0)}")
            aioobes = result.get("aioobe_diagnostics", [])
            if aioobes:
                print(f"  AIOOBE sites:")
                for a in aioobes:
                    print(f"    {a['site']}: {a['message']} (x{a['count']})")
            else:
                print(f"  AIOOBE sites:  none")

            all_results.append(result)

    # Write summary
    report_path = output_dir / "experiment_report.json"
    report = {
        "apk": str(apk),
        "apk_size_mb": round(apk.stat().st_size / 1024 / 1024, 1),
        "soot_patches_applied": soot_patches_jar is not None and soot_patches_jar.is_file(),
        "runs_per_config": args.runs,
        "results": all_results,
    }
    report_path.write_text(json.dumps(report, indent=2, ensure_ascii=False), encoding="utf-8")
    print(f"\nReport written to: {report_path}")

    # Print aggregate summary
    print(f"\n{'='*60}")
    print(f"AGGREGATE SUMMARY")
    print(f"{'='*60}")
    for config_name, _ in configs:
        config_results = [r for r in all_results if r["config"] == config_name]
        aioobe_count = sum(len(r.get("aioobe_diagnostics", [])) for r in config_results)
        solver_exc_count = sum(1 for r in config_results if r.get("solver_exception"))
        success_count = sum(1 for r in config_results if r.get("termination_state") == "Success")
        avg_leaks = sum(r.get("leak_count", 0) for r in config_results) / len(config_results)
        avg_elapsed = sum(r.get("elapsed_ms", 0) for r in config_results) / len(config_results)
        print(f"\n{config_name}:")
        print(f"  Success/Total: {success_count}/{len(config_results)}")
        print(f"  Solver exc:    {solver_exc_count}/{len(config_results)}")
        print(f"  AIOOBE sites:  {aioobe_count}")
        print(f"  Avg leaks:     {avg_leaks:.1f}")
        print(f"  Avg elapsed:   {avg_elapsed/1000:.0f}s")


if __name__ == "__main__":
    main()
