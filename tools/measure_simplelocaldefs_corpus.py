#!/usr/bin/env python3
"""Compare SimpleLocalDefs trigger rates in full-solver and callgraph-only logs.

The input is a JSON list of records.  Each record contains an APK/sample name,
the mode (``full_solver`` or ``callgraph_only``), and a FlowDroid stderr/log
path.  This script intentionally reports sample counts and representativeness;
repeated scenario runs of one APK are not independent corpus samples.
"""

from __future__ import annotations

import argparse
import json
from collections import defaultdict
from pathlib import Path
from typing import Any

from ampkit_static.flowdroid_adapter import flowdroid_runtime_diagnostics


def analyze(records: list[dict[str, Any]]) -> dict[str, Any]:
    rows: list[dict[str, Any]] = []
    by_mode: dict[str, dict[str, int]] = defaultdict(
        lambda: {"samples": 0, "simplelocaldefs": 0, "aioobe": 0}
    )
    for record in records:
        log_path = Path(record["log"])
        text = log_path.read_text(encoding="utf-8", errors="replace")
        diagnostics = flowdroid_runtime_diagnostics(
            {
                "stdout": "",
                "stderr": text,
                "timed_out": bool(record.get("timed_out")),
                "exit_code": record.get("exit_code", 0),
                "peak_rss_kb": record.get("peak_rss_kb"),
            },
            path_count=int(record.get("path_count", 0)),
            termination_state=record.get("termination_state"),
        )
        sites = diagnostics["aioobe_diagnostics"]
        triggered = any("SimpleLocalDefs" in str(site.get("file")) for site in sites)
        mode = str(record["mode"])
        by_mode[mode]["samples"] += 1
        by_mode[mode]["simplelocaldefs"] += int(triggered)
        by_mode[mode]["aioobe"] += int(bool(sites))
        rows.append({
            "sample": record["sample"],
            "mode": mode,
            "log": str(log_path.resolve()),
            "simplelocaldefs_triggered": triggered,
            "failure_phase": diagnostics["failure_phase"],
            "failure_phases": diagnostics["failure_phases"],
            "exit_code": diagnostics["exit_code"],
            "signal": diagnostics["signal"],
            "oom_confirmed": diagnostics["oom_confirmed"],
        })

    summary: dict[str, Any] = {}
    for mode, counts in sorted(by_mode.items()):
        denominator = counts["samples"]
        summary[mode] = {
            **counts,
            "simplelocaldefs_trigger_rate": (
                counts["simplelocaldefs"] / denominator if denominator else None
            ),
        }
    unique_samples = sorted({str(row["sample"]) for row in rows})
    modes_by_sample: dict[str, set[str]] = defaultdict(set)
    for row in rows:
        modes_by_sample[str(row["sample"])].add(str(row["mode"]))
    paired_samples = sorted(
        sample for sample, modes in modes_by_sample.items()
        if {"full_solver", "callgraph_only"}.issubset(modes)
    )
    return {
        "rows": rows,
        "summary": summary,
        "unique_sample_count": len(unique_samples),
        "paired_sample_count": len(paired_samples),
        "paired_samples": paired_samples,
        "representative_gate": {
            "status": "measured" if paired_samples else "unmeasured",
            "reason": (
                "at least one APK has paired full_solver/callgraph_only evidence"
                if paired_samples else
                "no APK has paired full_solver/callgraph_only evidence"
            ),
        },
    }


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("manifest", type=Path)
    parser.add_argument("--output", type=Path)
    args = parser.parse_args()
    records = json.loads(args.manifest.read_text(encoding="utf-8"))
    report = analyze(records)
    rendered = json.dumps(report, ensure_ascii=False, indent=2) + "\n"
    if args.output:
        args.output.parent.mkdir(parents=True, exist_ok=True)
        args.output.write_text(rendered, encoding="utf-8")
    print(rendered, end="")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
