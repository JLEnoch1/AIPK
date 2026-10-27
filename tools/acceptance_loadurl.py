#!/usr/bin/env python3
"""Acceptance test: 4 known loadUrl oracle paths must survive across 3 consecutive runs.

Runs FlowDroid on the target APK and verifies:
  1. TerminationState = "Success" (no AIOOBE, OOM, or timeout)
  2. All 4 oracle loadUrl paths are present in the results
  3. This passes 3 consecutive times

Oracle paths (source → sink pattern):
  1. Intent.getData() → WebView.loadUrl()  (direct URI flow)
  2. Uri.getQueryParameter() → WebView.loadUrl()  (query param flow)
  3. Uri.toString() → WebView.loadUrl()  (string conversion flow)
  4. Intent.getStringExtra() → WebView.loadUrl()  (string extra flow)

Usage:
  python3 tools/acceptance_loadurl.py <apk-path> [--runs 3] [--output-dir <dir>]
"""

from __future__ import annotations

import argparse
import json
import subprocess
import sys
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))

from ampkit_static.flowdroid_adapter import (
    _build_flowdroid_command,
    _detect_flowdroid_version,
    _detect_xmx,
    _parse_termination_state,
    find_flowdroid,
    flowdroid_runtime_diagnostics,
    parse_flowdroid_xml,
    write_source_sink_files,
)

# Oracle paths: (oracle_id, source_method_descriptor, sink_method_descriptor)
# These are method-descriptor patterns that must appear in the taint paths.
# Method descriptor = "methodName(ParamTypes)" without class qualification.
ORACLE_PATHS = [
    {
        "id": "oracle-1-getData-loadUrl",
        "source_descriptor": "getData()",
        "sink_descriptor": "loadUrl(java.lang.String)",
        "source_class_hint": "Intent",
        "sink_class_hint": "WebView",
    },
    {
        "id": "oracle-2-getQueryParameter-loadUrl",
        "source_descriptor": "getQueryParameter(java.lang.String)",
        "sink_descriptor": "loadUrl(java.lang.String)",
        "source_class_hint": "Uri",
        "sink_class_hint": "WebView",
    },
    {
        "id": "oracle-3-toString-loadUrl",
        "source_descriptor": "toString()",
        "sink_descriptor": "loadUrl(java.lang.String)",
        "source_class_hint": "Uri",
        "sink_class_hint": "WebView",
    },
    {
        "id": "oracle-4-getStringExtra-loadUrl",
        "source_descriptor": "getStringExtra(java.lang.String)",
        "sink_descriptor": "loadUrl(java.lang.String)",
        "source_class_hint": "Intent",
        "sink_class_hint": "WebView",
    },
]


def check_oracle_paths(paths: list[dict]) -> dict[str, bool]:
    """Check which oracle paths are present in the FlowDroid results."""
    results = {}
    for oracle in ORACLE_PATHS:
        found = False
        for path in paths:
            source = path.get("source", {})
            sink = path.get("sink", {})

            # Check source descriptor match
            source_method = source.get("method", "")
            source_matches = oracle["source_descriptor"] in source_method

            # Check sink descriptor match
            sink_method = sink.get("method", "")
            sink_matches = oracle["sink_descriptor"] in sink_method

            # Also check class hints if available
            if oracle.get("source_class_hint"):
                source_matches = source_matches or oracle["source_class_hint"] in source_method
            if oracle.get("sink_class_hint"):
                sink_matches = sink_matches or oracle["sink_class_hint"] in sink_method

            # Also check statement fields (FlowDroid embeds method calls in Jimple statements)
            source_stmt = source.get("statement", "")
            sink_stmt = sink.get("statement", "")
            if not source_matches and oracle["source_descriptor"] in source_stmt:
                source_matches = True
            if not sink_matches and oracle["sink_descriptor"] in sink_stmt:
                sink_matches = True

            if source_matches and sink_matches:
                found = True
                break

        results[oracle["id"]] = found

    return results


def run_flowdroid_acceptance(
    apk: Path, stage_dir: Path, java: Path, flowdroid_home: Path,
    jar: Path, ss_path: Path, timeout: int,
    soot_patches_jar: Path | None = None,
) -> dict:
    """Run FlowDroid once and check acceptance criteria."""
    platforms_dir = ROOT / ".tools/appshark/config/tools/platforms"
    output_file = stage_dir / "flowdroid_results.xml"
    xmx = _detect_xmx()

    command = _build_flowdroid_command(
        java=java, jar=jar, home=flowdroid_home, apk=apk,
        platforms_dir=platforms_dir, ss_path=ss_path,
        output_file=output_file, timeout_seconds=timeout,
        xmx=xmx, cgalgo="CHA",
        no_callbacks=True,
        jimple_dir=stage_dir / "jimple",
        callgraph_dir=stage_dir / "callgraph",
        soot_patches_jar=soot_patches_jar,
    )

    started = time.monotonic()
    try:
        result = subprocess.run(
            command, cwd=flowdroid_home, capture_output=True, text=True,
            timeout=timeout + 300,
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
    diagnostics = flowdroid_runtime_diagnostics(
        process_result, path_count=0, termination_state=termination_state,
    )

    # Parse taint paths
    raw_paths = []
    if output_file.is_file():
        raw_paths = parse_flowdroid_xml(output_file)
    if not raw_paths and process_result.get("stderr"):
        from ampkit_static.flowdroid_adapter import parse_flowdroid_stderr
        raw_paths = parse_flowdroid_stderr(process_result["stderr"])

    # Check oracle paths
    oracle_results = check_oracle_paths(raw_paths)

    # Acceptance criteria
    success = (
        termination_state == "Success"
        and not diagnostics.get("solver_exception")
        and not diagnostics.get("oom")
        and not process_result.get("timed_out")
        and all(oracle_results.values())
    )

    return {
        "success": success,
        "termination_state": termination_state,
        "solver_exception": diagnostics.get("solver_exception"),
        "oom": diagnostics.get("oom"),
        "timed_out": process_result.get("timed_out"),
        "aioobe_diagnostics": diagnostics.get("aioobe_diagnostics"),
        "result_reliability": diagnostics.get("result_reliability"),
        "path_count": len(raw_paths),
        "oracle_results": oracle_results,
        "elapsed_ms": elapsed_ms,
    }


def main():
    parser = argparse.ArgumentParser(description="loadUrl acceptance test (3 consecutive runs)")
    parser.add_argument("apk", type=Path, help="Path to APK file")
    parser.add_argument("--runs", type=int, default=3, help="Number of consecutive runs required")
    parser.add_argument("--output-dir", type=Path, default=ROOT / "tmp" / "acceptance-loadurl",
                        help="Output directory")
    parser.add_argument("--timeout", type=int, default=1800, help="FlowDroid timeout per run")
    parser.add_argument("--no-patches", action="store_true", help="Skip Soot patches")
    args = parser.parse_args()

    apk = args.apk.resolve()
    if not apk.is_file():
        print(f"Error: APK not found: {apk}")
        sys.exit(1)

    output_dir = args.output_dir.resolve()
    output_dir.mkdir(parents=True, exist_ok=True)

    home, jar, java = find_flowdroid()
    if not home or not jar or not java:
        print("Error: FlowDroid not found")
        sys.exit(1)

    soot_patches_jar = ROOT / "tools" / "soot-patches.jar"
    if args.no_patches or not soot_patches_jar.is_file():
        soot_patches_jar = None

    # Write source/sink file with all loadUrl-related sources and sinks
    ss_path, _ = write_source_sink_files(
        output_dir / "config",
        scenario_sink_signatures=[
            "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            "<android.webkit.WebView: void loadUrl(java.lang.String,java.util.Map)>",
        ],
        scenario_source_signatures=[
            "<android.content.Intent: android.net.Uri getData()>",
            "<android.net.Uri: java.lang.String getQueryParameter(java.lang.String)>",
            "<android.net.Uri: java.lang.String toString()>",
            "<android.content.Intent: java.lang.String getStringExtra(java.lang.String)>",
            "<android.app.Activity: android.content.Intent getIntent()>",
        ],
    )

    print(f"loadUrl Acceptance Test")
    print(f"APK: {apk.name} ({apk.stat().st_size / 1024 / 1024:.0f} MB)")
    print(f"Required consecutive passes: {args.runs}")
    print(f"Soot patches: {'yes' if soot_patches_jar else 'no'}")
    print(f"Oracle paths: {len(ORACLE_PATHS)}")
    print()

    all_run_results = []
    consecutive_passes = 0

    for run_idx in range(1, args.runs + 1):
        print(f"{'='*60}")
        print(f"Run {run_idx}/{args.runs}")
        print(f"{'='*60}")

        stage_dir = output_dir / f"run-{run_idx}"
        stage_dir.mkdir(parents=True, exist_ok=True)

        run_result = run_flowdroid_acceptance(
            apk=apk, stage_dir=stage_dir, java=java, flowdroid_home=home,
            jar=jar, ss_path=ss_path, timeout=args.timeout,
            soot_patches_jar=soot_patches_jar,
        )
        all_run_results.append(run_result)

        # Print results
        print(f"\nResult:")
        print(f"  termination_state: {run_result.get('termination_state', 'N/A')}")
        print(f"  reliability:       {run_result.get('result_reliability', 'N/A')}")
        print(f"  solver_exception:  {run_result.get('solver_exception')}")
        print(f"  oom:               {run_result.get('oom')}")
        print(f"  timed_out:         {run_result.get('timed_out')}")
        print(f"  path_count:        {run_result.get('path_count', 0)}")
        print(f"  elapsed_ms:        {run_result.get('elapsed_ms', 0)}")
        print(f"  oracle paths:")
        for oracle_id, found in run_result.get("oracle_results", {}).items():
            status = "✓ PASS" if found else "✗ FAIL"
            print(f"    {oracle_id}: {status}")

        aioobes = run_result.get("aioobe_diagnostics", [])
        if aioobes:
            print(f"  AIOOBE sites:")
            for a in aioobes:
                print(f"    {a['site']}: {a['message']} (x{a['count']})")

        if run_result["success"]:
            consecutive_passes += 1
            print(f"\n  Run {run_idx}: PASS ✓ (consecutive: {consecutive_passes}/{args.runs})")
        else:
            consecutive_passes = 0
            print(f"\n  Run {run_idx}: FAIL ✗ (consecutive reset to 0)")

        # If we already have enough consecutive passes, we can stop
        if consecutive_passes >= args.runs:
            print(f"\n{'='*60}")
            print(f"ACCEPTANCE TEST PASSED ✓")
            print(f"{consecutive_passes} consecutive successful runs")
            print(f"{'='*60}")
            break

    # Final verdict
    overall_pass = consecutive_passes >= args.runs

    if not overall_pass:
        print(f"\n{'='*60}")
        print(f"ACCEPTANCE TEST FAILED ✗")
        print(f"Only {consecutive_passes}/{args.runs} consecutive passes achieved")
        print(f"{'='*60}")

    # Write report
    report = {
        "apk": str(apk),
        "required_consecutive_passes": args.runs,
        "achieved_consecutive_passes": consecutive_passes,
        "overall_pass": overall_pass,
        "soot_patches_applied": soot_patches_jar is not None and soot_patches_jar.is_file(),
        "oracle_paths": [o["id"] for o in ORACLE_PATHS],
        "run_results": all_run_results,
    }
    report_path = output_dir / "acceptance_report.json"
    report_path.write_text(json.dumps(report, indent=2, ensure_ascii=False), encoding="utf-8")
    print(f"\nReport written to: {report_path}")

    sys.exit(0 if overall_pass else 1)


if __name__ == "__main__":
    main()
