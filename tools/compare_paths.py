#!/usr/bin/env python3
"""PLAN-010: Old vs New pipeline comparison framework.

Runs the same APK through both paths and produces a structured diff report:
  - Default path (CHA + LLM + verify): ampkit scan <apk> --profile static-m2
  - IFDS path (legacy): ampkit scan <apk> --profile static-m2 --enable-ifds

Usage:
  python tools/compare_paths.py <apk> [--output-dir out/compare] [--profile static-m2] [--llm]

Produces:
  <output-dir>/
    default/          ← default path output
    ifds/             ← IFDS path output
    comparison.json   ← structured diff report
    comparison.md     ← human-readable diff summary
"""
from __future__ import annotations

import argparse
import json
import subprocess
import sys
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent


def run_scan(apk: Path, output_dir: Path, profile: str, enable_ifds: bool, llm: bool) -> dict:
    """Run ampkit scan and return result metadata."""
    output_dir.mkdir(parents=True, exist_ok=True)

    cmd = [
        sys.executable, "-m", "ampkit_static.cli",
        "scan",
        str(apk),
        "--profile", profile,
        "--output", str(output_dir),
    ]
    if enable_ifds:
        cmd.append("--enable-ifds")
    if llm:
        cmd.append("--llm")

    label = "IFDS" if enable_ifds else "CHA"
    print(f"[compare] Running {label} path: {' '.join(cmd)}", file=sys.stderr)

    start = time.monotonic()
    result = subprocess.run(cmd, capture_output=True, text=True, timeout=3600)
    elapsed = time.monotonic() - start

    return {
        "path": label,
        "returncode": result.returncode,
        "elapsed_seconds": round(elapsed, 1),
        "stdout": result.stdout[-2000:] if result.stdout else "",
        "stderr": result.stderr[-2000:] if result.stderr else "",
    }


def extract_findings(output_dir: Path) -> dict:
    """Extract findings summary from a scan output directory."""
    # Try known output file names in priority order
    report_json = None
    for name in ("findings.json", "report.json"):
        candidate = output_dir / name
        if candidate.is_file():
            report_json = candidate
            break

    # Fallback: search recursively
    if not report_json:
        for p in output_dir.rglob("findings.json"):
            report_json = p
            break

    if not report_json or not report_json.is_file():
        return {"findings": [], "count": 0, "error": "no findings.json found"}

    try:
        data = json.loads(report_json.read_text(encoding="utf-8"))
    except (json.JSONDecodeError, OSError) as e:
        return {"findings": [], "count": 0, "error": str(e)}

    # Handle both dict and list formats
    if isinstance(data, list):
        findings = data
    else:
        findings = data.get("findings") or []
    summary = []
    for f in findings:
        summary.append({
            "scenario_id": f.get("scenario_id"),
            "verdict": f.get("verdict"),
            "evidence_level": f.get("evidence_level"),
            "confidence": f.get("confidence"),
            "engines": f.get("engines", []),
            "has_taint_path": bool(f.get("taint_path")),
            "source_method": (f.get("source") or {}).get("method_signature", ""),
            "sink_method": (f.get("sink") or {}).get("method_signature", ""),
        })

    return {
        "findings": summary,
        "count": len(summary),
    }


def compare_results(default: dict, ifds: dict) -> dict:
    """Compare default path vs IFDS path results."""
    default_findings = {(f["scenario_id"], f.get("source_method", ""), f.get("sink_method", "")): f for f in default.get("findings", [])}
    ifds_findings = {(f["scenario_id"], f.get("source_method", ""), f.get("sink_method", "")): f for f in ifds.get("findings", [])}

    all_keys = sorted(set(default_findings.keys()) | set(ifds_findings.keys()))

    diffs = []
    for key in all_keys:
        scenario_id, src, snk = key
        d = default_findings.get(key)
        i = ifds_findings.get(key)

        if d and not i:
            diffs.append({"scenario_id": scenario_id, "status": "default_only", "default_verdict": d["verdict"], "ifds_verdict": None})
        elif i and not d:
            diffs.append({"scenario_id": scenario_id, "status": "ifds_only", "default_verdict": None, "ifds_verdict": i["verdict"]})
        elif d and i:
            if d["verdict"] != i["verdict"]:
                diffs.append({
                    "scenario_id": scenario_id,
                    "status": "verdict_diff",
                    "default_verdict": d["verdict"],
                    "ifds_verdict": i["verdict"],
                    "default_evidence": d["evidence_level"],
                    "ifds_evidence": i["evidence_level"],
                })
            elif d["evidence_level"] != i["evidence_level"]:
                diffs.append({
                    "scenario_id": scenario_id,
                    "status": "evidence_diff",
                    "default_verdict": d["verdict"],
                    "ifds_verdict": i["verdict"],
                    "default_evidence": d["evidence_level"],
                    "ifds_evidence": i["evidence_level"],
                })

    verdict_dist_default = {}
    for f in default.get("findings", []):
        v = f["verdict"]
        verdict_dist_default[v] = verdict_dist_default.get(v, 0) + 1

    verdict_dist_ifds = {}
    for f in ifds.get("findings", []):
        v = f["verdict"]
        verdict_dist_ifds[v] = verdict_dist_ifds.get(v, 0) + 1

    return {
        "default_count": len(default_findings),
        "ifds_count": len(ifds_findings),
        "common_count": len(set(default_findings.keys()) & set(ifds_findings.keys())),
        "diffs": diffs,
        "diff_count": len(diffs),
        "verdict_distribution": {
            "default": verdict_dist_default,
            "ifds": verdict_dist_ifds,
        },
    }


def format_comparison_md(comparison: dict, run_meta: dict) -> str:
    """Format comparison as human-readable markdown."""
    lines = ["# PLAN-010: Pipeline Comparison Report\n"]

    lines.append("## Run Metadata\n")
    lines.append(f"| Path | Return Code | Elapsed (s) |")
    lines.append(f"|------|-------------|-------------|")
    for path in ["CHA", "IFDS"]:
        meta = run_meta.get(path, {})
        lines.append(f"| {path} | {meta.get('returncode', '?')} | {meta.get('elapsed_seconds', '?')} |")

    lines.append("\n## Finding Counts\n")
    lines.append(f"- Default (CHA) findings: {comparison['default_count']}")
    lines.append(f"- IFDS findings: {comparison['ifds_count']}")
    lines.append(f"- Common findings: {comparison['common_count']}")
    lines.append(f"- Diffs: {comparison['diff_count']}")

    lines.append("\n## Verdict Distribution\n")
    lines.append("| Verdict | Default (CHA) | IFDS |")
    lines.append("|---------|---------------|------|")
    all_verdicts = sorted(set(list(comparison["verdict_distribution"]["default"].keys()) + list(comparison["verdict_distribution"]["ifds"].keys())))
    for v in all_verdicts:
        d = comparison["verdict_distribution"]["default"].get(v, 0)
        i = comparison["verdict_distribution"]["ifds"].get(v, 0)
        lines.append(f"| {v} | {d} | {i} |")

    if comparison["diffs"]:
        lines.append("\n## Diffs\n")
        for diff in comparison["diffs"]:
            status = diff["status"]
            scenario = diff["scenario_id"]
            if status == "default_only":
                lines.append(f"- **{scenario}**: default only ({diff['default_verdict']})")
            elif status == "ifds_only":
                lines.append(f"- **{scenario}**: IFDS only ({diff['ifds_verdict']})")
            elif status == "verdict_diff":
                lines.append(f"- **{scenario}**: verdict differs — CHA={diff['default_verdict']} vs IFDS={diff['ifds_verdict']}")
            elif status == "evidence_diff":
                lines.append(f"- **{scenario}**: evidence differs — CHA={diff['default_evidence']} vs IFDS={diff['ifds_evidence']} (verdict same)")

    return "\n".join(lines)


def main():
    parser = argparse.ArgumentParser(description="PLAN-010: Compare CHA vs IFDS pipeline paths")
    parser.add_argument("apk", type=Path, help="APK file to scan")
    parser.add_argument("--output-dir", type=Path, default=Path("out/compare"), help="Output directory")
    parser.add_argument("--profile", default="static-m0", help="Scenario profile (default: static-m0 for faster comparison)")
    parser.add_argument("--llm", action="store_true", help="Enable LLM semantic review")
    args = parser.parse_args()

    apk = args.apk.resolve()
    output_dir = args.output_dir.resolve()
    default_dir = output_dir / "default"
    ifds_dir = output_dir / "ifds"

    # Run both paths
    default_meta = run_scan(apk, default_dir, args.profile, enable_ifds=False, llm=args.llm)
    ifds_meta = run_scan(apk, ifds_dir, args.profile, enable_ifds=True, llm=args.llm)

    run_meta = {"CHA": default_meta, "IFDS": ifds_meta}

    # Extract findings
    default_findings = extract_findings(default_dir)
    ifds_findings = extract_findings(ifds_dir)

    # Compare
    comparison = compare_results(default_findings, ifds_findings)

    # Write outputs
    output_dir.mkdir(parents=True, exist_ok=True)
    comparison_with_meta = {"run_meta": run_meta, **comparison}
    (output_dir / "comparison.json").write_text(
        json.dumps(comparison_with_meta, indent=2, ensure_ascii=False),
        encoding="utf-8",
    )
    (output_dir / "comparison.md").write_text(
        format_comparison_md(comparison, run_meta),
        encoding="utf-8",
    )

    # Print summary
    print(format_comparison_md(comparison, run_meta))

    # Exit code: 0 if no verdict regressions (IFDS path finds something that default doesn't)
    # Known design difference: CHA default path never produces proven/suppressed/actionable_static
    # because it doesn't run the IFDS taint solver. These are NOT regressions — they are the
    # expected trade-off of the CHA-only path. Only flag as regression if IFDS finds something
    # that the CHA path SHOULD have detected but didn't (i.e., the scenario was reachable in CHA
    # but still got a lower verdict than expected).
    KNOWN_CHA_LIMITATIONS = {"info", "heuristic_only", "not_seen"}
    ifds_only_high = sum(
        1 for d in comparison["diffs"]
        if d["status"] == "ifds_only"
        and d.get("ifds_verdict") in ("proven", "suppressed")
        # Only flag if CHA found nothing at all for this scenario (not even a heuristic)
        and d.get("default_verdict") is None
    )
    # Also check verdict downgrade: both paths found the scenario but CHA verdict is lower
    verdict_downgrades = [
        d for d in comparison["diffs"]
        if d["status"] == "verdict_diff"
        and d.get("default_verdict") in KNOWN_CHA_LIMITATIONS
        and d.get("ifds_verdict") in ("proven", "suppressed")
    ]
    regressions = ifds_only_high + len(verdict_downgrades)
    if regressions > 0:
        print(f"\n⚠️  WARNING: {regressions} findings have IFDS-only proven/suppressed verdicts")
        print(f"   (This is expected by design — CHA path requires --enable-ifds for taint path proofs)")
        print(f"   Use --enable-ifds for scenarios that need proven/suppressed verdicts")
        sys.exit(1)
    else:
        print("\n✅ No unexpected regressions detected")
        print("   Note: CHA path cannot produce proven/suppressed verdicts by design (use --enable-ifds)")
        sys.exit(0)


if __name__ == "__main__":
    main()
