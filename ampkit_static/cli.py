#!/usr/bin/env python3
from __future__ import annotations

import argparse
import sys
from pathlib import Path

if __package__ in (None, ""):
    sys.path.insert(0, str(Path(__file__).resolve().parent.parent))

from ampkit_static.pipeline import ScanError, scan_apk


def build_parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser(prog="ampkit")
    subparsers = parser.add_subparsers(dest="command", required=True)
    scan = subparsers.add_parser("scan", help="scan one authorized Android APK")
    scan.add_argument("apk", type=Path)
    scan.add_argument("--profile", default="static-m0", choices=["static-m0", "static-m1"])
    scan.add_argument("--output", type=Path, required=True)
    scan.add_argument("--cache-dir", type=Path)
    scan.add_argument("--no-cache", action="store_true")
    scan.add_argument("--always-deep", action="store_true", help=argparse.SUPPRESS)
    scan.add_argument(
        "--inject-fault",
        choices=["jadx", "semgrep", "appshark-timeout", "appshark-corrupt", "oom"],
        help=argparse.SUPPRESS,
    )
    scan.add_argument("--appshark-timeout", type=int, default=240)
    scan.add_argument("--jadx-args", type=str, default=None,
                      help=argparse.SUPPRESS)
    return parser


def main() -> int:
    args = build_parser().parse_args()
    if args.command != "scan":
        return 2
    try:
        summary = scan_apk(
            apk=args.apk,
            output=args.output,
            profile=args.profile,
            cache_dir=args.cache_dir,
            use_cache=not args.no_cache,
            always_deep=args.always_deep,
            inject_fault=args.inject_fault,
            appshark_timeout_seconds=args.appshark_timeout,
            jadx_args_override=args.jadx_args,
        )
    except ScanError as exc:
        print(f"AMPKIT input/tooling error: {exc}", file=sys.stderr)
        return 2
    print(
        f"scan_id={summary['scan_id']} state={summary['state']} "
        f"actionable={summary['verdict_counts'].get('actionable_static', 0)} "
        f"report={summary['report']}"
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
