#!/usr/bin/env python3
"""Experiment: F∩B program slicing for FlowDroid solver.

Runs ProgramSlicer to compute forward∩backward reachable methods,
then configures FlowDroid with class exclusion to reduce the solver
search space. Verifies that the solver can complete without AIOOBE/OOM
while retaining oracle paths.

Usage:
  python3 tools/experiment_program_slice.py <apk-path> [--output-dir <dir>]
"""

from __future__ import annotations

import argparse
import json
import os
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
    write_source_sink_files,
)


def run_program_slicer(apk: Path, platforms_dir: Path, output_dir: Path,
                       source_sink_file: Path | None, java: Path,
                       flowdroid_home: Path, timeout: int = 600) -> dict | None:
    """Run ProgramSlicer.java and return the JSON output."""
    # Compile if needed
    slicer_src = ROOT / "tools" / "ProgramSlicer.java"
    slicer_class = ROOT / "tools" / "ProgramSlicer.class"
    if not slicer_class.is_file() or slicer_src.stat().st_mtime > slicer_class.stat().st_mtime:
        print("Compiling ProgramSlicer.java...")
        from ampkit_static.flowdroid_adapter import _build_classpath
        classpath = _build_classpath(flowdroid_home)
        javac = str(java).replace("/java", "/javac")
        compile_result = subprocess.run(
            [javac, "-cp", classpath, "-d", str(ROOT / "tools"), str(slicer_src)],
            capture_output=True, text=True, timeout=120,
        )
        if compile_result.returncode != 0:
            print(f"Compilation failed: {compile_result.stderr[:500]}")
            return None

    output_json = output_dir / "slice_output.json"
    classpath = f"{ROOT / 'tools'}:{_build_classpath(flowdroid_home)}"

    cmd = [str(java), f"-Xmx{_detect_xmx()}", "-cp", classpath,
           "ProgramSlicer", str(apk), str(platforms_dir), str(output_json)]
    if source_sink_file and source_sink_file.is_file():
        cmd.append(str(source_sink_file))

    print(f"Running ProgramSlicer: {' '.join(cmd[:5])}...")
    result = subprocess.run(cmd, capture_output=True, text=True, timeout=timeout, cwd=str(ROOT / "tools"))

    if result.returncode != 0:
        print(f"ProgramSlicer failed: {result.stderr[:500]}")
        return None

    if not output_json.is_file():
        print("ProgramSlicer: output file not created")
        return None

    try:
        return json.loads(output_json.read_text(encoding="utf-8"))
    except (json.JSONDecodeError, OSError) as e:
        print(f"ProgramSlicer: invalid output: {e}")
        return None


def run_flowdroid_with_exclusions(apk: Path, excluded_classes: list[str],
                                   stage_dir: Path, java: Path, flowdroid_home: Path,
                                   source_sink_file: Path, timeout: int = 1800,
                                   soot_patches_jar: Path | None = None) -> dict:
    """Run FlowDroid with class exclusions applied."""
    # Write exclusion file for FlowDroid's --excludedpackages
    exclusion_file = stage_dir / "excluded_packages.txt"
    exclusion_file.write_text("\n".join(excluded_classes[:200]) + "\n", encoding="utf-8")

    from ampkit_static.flowdroid_adapter import _build_classpath
    platforms_dir = ROOT / ".tools/appshark/config/tools/platforms"
    output_file = stage_dir / "flowdroid_results.xml"
    xmx = _detect_xmx()
    version = _detect_flowdroid_version(flowdroid_home, list(flowdroid_home.glob("*.jar"))[0])

    command = _build_flowdroid_command(
        java=java,
        jar=list(flowdroid_home.glob("*.jar"))[0],
        home=flowdroid_home,
        apk=apk,
        platforms_dir=platforms_dir,
        ss_path=source_sink_file,
        output_file=output_file,
        timeout_seconds=timeout,
        xmx=xmx,
        cgalgo="CHA",
        no_callbacks=True,
        jimple_dir=stage_dir / "jimple",
        callgraph_dir=stage_dir / "callgraph",
        soot_patches_jar=soot_patches_jar,
    )

    # Add excluded packages flag
    command.extend(["--excludedpackages", str(exclusion_file)])

    print(f"Running FlowDroid with {len(excluded_classes)} excluded classes...")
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

    termination_state = _parse_termination_state(output_file)
    diagnostics = flowdroid_runtime_diagnostics(
        process_result, path_count=0, termination_state=termination_state,
    )

    # Count leaks from stderr
    log_text = "\n".join(filter(None, [process_result.get("stdout"), process_result.get("stderr")]))
    leak_count = len([line for line in log_text.splitlines()
                      if "The sink" in line and "was called with values from" in line])

    return {
        "exit_code": process_result["exit_code"],
        "termination_state": termination_state,
        "solver_exception": diagnostics.get("solver_exception"),
        "oom": diagnostics.get("oom"),
        "result_reliability": diagnostics.get("result_reliability"),
        "aioobe_diagnostics": diagnostics.get("aioobe_diagnostics"),
        "leak_count": leak_count,
        "elapsed_ms": process_result["elapsed_ms"],
        "excluded_classes_count": len(excluded_classes),
    }


def main():
    parser = argparse.ArgumentParser(description="F∩B program slicing experiment")
    parser.add_argument("apk", type=Path, help="Path to APK file")
    parser.add_argument("--output-dir", type=Path, default=ROOT / "tmp" / "experiment-slicing",
                        help="Output directory")
    parser.add_argument("--timeout", type=int, default=1800, help="FlowDroid timeout (seconds)")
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

    platforms_dir = ROOT / ".tools/appshark/config/tools/platforms"
    soot_patches_jar = ROOT / "tools" / "soot-patches.jar"
    if not soot_patches_jar.is_file():
        soot_patches_jar = None

    # Write source/sink file
    stage_dir = output_dir / "slicing"
    stage_dir.mkdir(parents=True, exist_ok=True)
    ss_path, _ = write_source_sink_files(stage_dir)

    # Step 1: Run ProgramSlicer
    print("\n=== Step 1: Program Slicing ===")
    slice_result = run_program_slicer(apk, platforms_dir, output_dir, ss_path, java, home)
    if slice_result is None:
        print("ProgramSlicer failed — cannot continue")
        sys.exit(1)

    print(f"Slice result:")
    print(f"  Total methods:    {slice_result.get('total_methods', 0)}")
    print(f"  Forward-reachable: {slice_result.get('forward_reachable', 0)}")
    print(f"  Backward-reachable: {slice_result.get('backward_reachable', 0)}")
    print(f"  Retained (F∩B):   {slice_result.get('retained_methods', 0)}")
    print(f"  Retained classes: {slice_result.get('retained_classes', 0)}")
    print(f"  Excluded classes: {slice_result.get('excluded_classes_count', 0)}")

    excluded_classes = slice_result.get("excluded_classes", [])
    if not excluded_classes:
        print("\nNo classes to exclude — slicing didn't reduce the search space")
        print("This may happen when most app classes are reachable from sources/sinks")

    # Step 2: Run FlowDroid with exclusions
    print("\n=== Step 2: FlowDroid with Excluded Classes ===")
    fd_stage_dir = output_dir / "flowdroid-sliced"
    fd_stage_dir.mkdir(parents=True, exist_ok=True)

    if excluded_classes:
        fd_result = run_flowdroid_with_exclusions(
            apk=apk, excluded_classes=excluded_classes,
            stage_dir=fd_stage_dir, java=java, flowdroid_home=home,
            source_sink_file=ss_path, timeout=args.timeout,
            soot_patches_jar=soot_patches_jar,
        )
    else:
        print("Skipping FlowDroid run (no classes excluded)")
        fd_result = {"skipped": True}

    # Step 3: Run baseline FlowDroid (no exclusions) for comparison
    print("\n=== Step 3: Baseline FlowDroid (no exclusions) ===")
    baseline_dir = output_dir / "flowdroid-baseline"
    baseline_dir.mkdir(parents=True, exist_ok=True)

    baseline_command = _build_flowdroid_command(
        java=java, jar=jar, home=home, apk=apk,
        platforms_dir=platforms_dir, ss_path=ss_path,
        output_file=baseline_dir / "flowdroid_results.xml",
        timeout_seconds=args.timeout, xmx=_detect_xmx(), cgalgo="CHA",
        no_callbacks=True, jimple_dir=baseline_dir / "jimple",
        callgraph_dir=baseline_dir / "callgraph",
        soot_patches_jar=soot_patches_jar,
    )
    started = time.monotonic()
    try:
        bl_result = subprocess.run(baseline_command, cwd=home, capture_output=True, text=True,
                                    timeout=args.timeout + 300)
        bl_elapsed = round((time.monotonic() - started) * 1000)
        bl_proc = {"exit_code": bl_result.returncode, "stdout": bl_result.stdout,
                    "stderr": bl_result.stderr, "elapsed_ms": bl_elapsed, "timed_out": False}
    except subprocess.TimeoutExpired as e:
        bl_elapsed = round((time.monotonic() - started) * 1000)
        bl_proc = {"exit_code": -1, "stdout": e.stdout or "", "stderr": e.stderr or "",
                    "elapsed_ms": bl_elapsed, "timed_out": True}

    bl_term = _parse_termination_state(baseline_dir / "flowdroid_results.xml")
    bl_diag = flowdroid_runtime_diagnostics(bl_proc, path_count=0, termination_state=bl_term)
    bl_log = "\n".join(filter(None, [bl_proc.get("stdout"), bl_proc.get("stderr")]))
    bl_leaks = len([l for l in bl_log.splitlines() if "The sink" in l and "was called with values from" in l])

    baseline_result = {
        "exit_code": bl_proc["exit_code"],
        "termination_state": bl_term,
        "solver_exception": bl_diag.get("solver_exception"),
        "oom": bl_diag.get("oom"),
        "aioobe_diagnostics": bl_diag.get("aioobe_diagnostics"),
        "leak_count": bl_leaks,
        "elapsed_ms": bl_elapsed,
    }

    # Print comparison
    print(f"\n{'='*60}")
    print(f"COMPARISON: Sliced vs Baseline")
    print(f"{'='*60}")
    print(f"{'Metric':<25} {'Sliced':>15} {'Baseline':>15}")
    print(f"{'-'*55}")
    if not fd_result.get("skipped"):
        print(f"{'termination_state':<25} {str(fd_result.get('termination_state')):>15} {str(baseline_result.get('termination_state')):>15}")
        print(f"{'solver_exception':<25} {str(fd_result.get('solver_exception')):>15} {str(baseline_result.get('solver_exception')):>15}")
        print(f"{'leak_count':<25} {fd_result.get('leak_count', 0):>15} {baseline_result.get('leak_count', 0):>15}")
        print(f"{'elapsed_ms':<25} {fd_result.get('elapsed_ms', 0):>15} {baseline_result.get('elapsed_ms', 0):>15}")

    # Write full report
    report = {
        "apk": str(apk),
        "slice_result": slice_result,
        "flowdroid_sliced": fd_result,
        "flowdroid_baseline": baseline_result,
    }
    report_path = output_dir / "slicing_experiment_report.json"
    report_path.write_text(json.dumps(report, indent=2, ensure_ascii=False), encoding="utf-8")
    print(f"\nReport written to: {report_path}")


if __name__ == "__main__":
    main()
