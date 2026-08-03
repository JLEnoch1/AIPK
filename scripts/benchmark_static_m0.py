#!/usr/bin/env python3
from __future__ import annotations

import argparse
import json
import os
import platform
import shutil
import subprocess
import tempfile
from datetime import datetime
from pathlib import Path

from evidence_manifest import finalize

ROOT = Path(__file__).resolve().parent.parent


def percentile_nearest_rank(values: list[int], percentile: float) -> int | None:
    if not values:
        return None
    ordered = sorted(values)
    index = max(0, min(len(ordered) - 1, int((percentile * len(ordered) + 0.999999)) - 1))
    return ordered[index]


def resolve_fixture(name: str) -> Path:
    if name != "FIX-STD-001":
        raise SystemExit(f"unsupported performance fixture: {name}")
    override = os.environ.get("AMPKIT_FIX_STD_APK")
    path = Path(
        override
        or "/Users/zcy/Downloads/1__prod__ONLINE__testing_main_20260421__20260422174319.apk"
    )
    if not path.is_file():
        raise SystemExit(
            "FIX-STD-001 is unavailable; set AMPKIT_FIX_STD_APK to an authorized APK"
        )
    return path.resolve()


def read_json(path: Path):
    return json.loads(path.read_text(encoding="utf-8"))


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--fixture", required=True)
    parser.add_argument("--cold-runs", type=int, default=5)
    parser.add_argument("--warm-runs", type=int, default=5)
    parser.add_argument("--pilot", action="store_true")
    parser.add_argument("--profile", default="static-m0", choices=["static-m0", "static-m1"])
    args = parser.parse_args()
    profile = args.profile
    apk = resolve_fixture(args.fixture)
    run_id = "perf-" + datetime.now().astimezone().strftime("%Y%m%dT%H%M%S%z")
    evidence = ROOT / "evidence/perf" / run_id
    evidence.mkdir(parents=True)
    shared_warm_cache = Path(tempfile.mkdtemp(prefix="ampkit-warm-cache-"))
    records = []
    requested = [("cold", args.cold_runs), ("warm", args.warm_runs)]
    try:
        for mode, count in requested:
            for index in range(1, count + 1):
                cache = (
                    Path(tempfile.mkdtemp(prefix=f"ampkit-cold-{index}-"))
                    if mode == "cold"
                    else shared_warm_cache
                )
                output = evidence / "scans" / f"{mode}-{index}"
                command = [
                    str(ROOT / "ampkit"),
                    "scan",
                    str(apk),
                    "--profile",
                    profile,
                    "--output",
                    str(output),
                    "--cache-dir",
                    str(cache),
                    "--always-deep",
                    "--appshark-timeout",
                    "240",
                ]
                proc = subprocess.run(command, cwd=ROOT, capture_output=True, text=True)
                run = read_json(output / "run.json") if (output / "run.json").is_file() else {}
                appshark = next(
                    (
                        stage
                        for stage in run.get("stages", [])
                        if stage.get("stage") == "appshark"
                    ),
                    {},
                )
                record = {
                    "mode": mode,
                    "iteration": index,
                    "exit_code": proc.returncode,
                    "state": run.get("state"),
                    "partial_elapsed_ms": run.get("timing", {}).get(
                        "partial_elapsed_ms"
                    ),
                    "total_elapsed_ms": run.get("timing", {}).get(
                        "total_elapsed_ms"
                    ),
                    "appshark_status": appshark.get("status"),
                    "appshark_process_count": appshark.get("process_start_count"),
                    "peak_rss_kb_by_stage": {
                        stage.get("stage"): stage.get("peak_rss_kb")
                        for stage in run.get("stages", [])
                        if stage.get("peak_rss_kb") is not None
                    },
                    "output": str(output.relative_to(ROOT)),
                }
                records.append(record)
                print(json.dumps(record, ensure_ascii=False), flush=True)
                if mode == "cold":
                    shutil.rmtree(cache, ignore_errors=True)
                if args.pilot and (
                    proc.returncode != 0 or appshark.get("status") != "complete"
                ):
                    break
            if args.pilot and records and records[-1]["appshark_status"] != "complete":
                break
    finally:
        shutil.rmtree(shared_warm_cache, ignore_errors=True)
    cold = [record for record in records if record["mode"] == "cold"]
    warm = [record for record in records if record["mode"] == "warm"]
    cold_partial = [record["partial_elapsed_ms"] for record in cold if record["partial_elapsed_ms"] is not None]
    cold_total = [record["total_elapsed_ms"] for record in cold if record["total_elapsed_ms"] is not None]
    warm_partial = [record["partial_elapsed_ms"] for record in warm if record["partial_elapsed_ms"] is not None]
    warm_total = [record["total_elapsed_ms"] for record in warm if record["total_elapsed_ms"] is not None]
    enough_runs = len(cold) >= 5 and len(warm) >= 5
    all_appshark_complete = all(
        record["exit_code"] == 0
        and record["appshark_status"] == "complete"
        for record in records
    )
    cold_partial_p95 = percentile_nearest_rank(cold_partial, 0.95)
    cold_total_p95 = percentile_nearest_rank(cold_total, 0.95)
    targets = {
        "cold_partial_p95_le_90000": cold_partial_p95 is not None
        and cold_partial_p95 <= 90_000,
        "cold_full_p95_le_300000": cold_total_p95 is not None
        and cold_total_p95 <= 300_000,
        "five_cold_and_five_warm": enough_runs,
        "all_appshark_runs_complete": all_appshark_complete,
    }
    profile = {}
    if records and (ROOT / records[0]["output"] / "run.json").is_file():
        profile = read_json(ROOT / records[0]["output"] / "run.json").get("artifact", {})
    metrics = {
        "schema_version": "static-m0-benchmark/v1",
        "run_id": run_id,
        "profile": profile,
        "fixture": args.fixture,
        "fixture_profile": profile,
        "host": {
            "platform": platform.platform(),
            "machine": platform.machine(),
            "cpu_count": os.cpu_count(),
            "python": platform.python_version(),
        },
        "method": {
            "cold_cache": "fresh empty stage cache per iteration",
            "warm_cache": "one shared stage cache across warm iterations",
            "percentile": "nearest-rank",
            "deep_mode": "always-on AppShark to prevent a fast-gate skip from proving full latency",
        },
        "runs": records,
        "summary": {
            "cold_partial_p95_ms": cold_partial_p95,
            "cold_full_p95_ms": cold_total_p95,
            "warm_partial_p95_ms": percentile_nearest_rank(warm_partial, 0.95),
            "warm_full_p95_ms": percentile_nearest_rank(warm_total, 0.95),
        },
        "targets": targets,
        "status": "PASS" if all(targets.values()) else "FAIL",
    }
    (evidence / "metrics.json").write_text(
        json.dumps(metrics, ensure_ascii=False, indent=2, sort_keys=True) + "\n",
        encoding="utf-8",
    )
    finalize(
        evidence,
        "SCN-STATIC-001 representative-APK latency benchmark",
        [
            "./scripts/benchmark_static_m0.sh",
            "--fixture",
            args.fixture,
            "--cold-runs",
            str(args.cold_runs),
            "--warm-runs",
            str(args.warm_runs),
        ],
        metrics["status"],
    )
    print(json.dumps(metrics["summary"], ensure_ascii=False, indent=2))
    print(f"status={metrics['status']} evidence={evidence}")
    return 0 if metrics["status"] == "PASS" else 1


if __name__ == "__main__":
    raise SystemExit(main())
