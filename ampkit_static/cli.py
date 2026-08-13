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
    scan.add_argument("--profile", default="static-m0", choices=["static-m0", "static-m1", "static-m2"])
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
    scan.add_argument("--flowdroid-timeout", type=int, default=1800,
                      help="FlowDroid timeout in seconds (default: 1800)")
    scan.add_argument("--jadx-args", type=str, default=None,
                      help=argparse.SUPPRESS)
    scan.add_argument("--llm", action="store_true", default=False,
                      help="enable LLM analysis engine (requires API key)")
    scan.add_argument("--no-llm", action="store_true", default=False,
                      help="disable LLM analysis engine")
    scan.add_argument("--llm-model", type=str, default=None,
                      help="LLM model to use (default: glm-5.1)")
    scan.add_argument("--llm-api", type=str, default=None,
                      choices=["anthropic", "openai", "openai-compatible"],
                      help="LLM API provider")
    scan.add_argument("--enable-ifds", action="store_true", default=False,
                      help="enable IFDS taint solver (FlowDroid + AppShark); "
                           "default: CHA callgraph + LLM + verify")
    scan.add_argument("--resume", action="store_true", default=False,
                      help="resume from existing output directory (skip completed stages)")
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
            flowdroid_timeout_seconds=args.flowdroid_timeout,
            jadx_args_override=args.jadx_args,
            llm_enabled=args.llm and not args.no_llm,
            llm_model=args.llm_model,
            llm_api=args.llm_api,
            enable_ifds=args.enable_ifds,
            resume=args.resume,
        )
    except ScanError as exc:
        print(f"AMPKIT input/tooling error: {exc}", file=sys.stderr)
        return 2
    print(
        f"scan_id={summary['scan_id']} state={summary['state']} "
        f"actionable={summary['actionable_count']} "
        f"report={summary['report']}"
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
