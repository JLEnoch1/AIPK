#!/usr/bin/env python3
from __future__ import annotations

import argparse
import os
import sys
from datetime import datetime
from pathlib import Path

if __package__ in (None, ""):
    sys.path.insert(0, str(Path(__file__).resolve().parent.parent))

from ampkit_static.pipeline import ScanError, scan_apk
from ampkit_static.stages.infra import cache_root


def _output_root() -> Path:
    """Root for scan output directories, externalized from the source tree.

    Respects $AMPKIT_OUTPUT_ROOT; otherwise defaults to ~/.ampkit/out so scan
    artifacts never land inside the repo.
    """
    root = os.environ.get("AMPKIT_OUTPUT_ROOT")
    if root:
        return Path(root).expanduser().resolve()
    return (Path.home() / ".ampkit" / "out").resolve()


def _resolve_output(apk: Path, output: Path | None) -> Path:
    """Resolve a scan output directory.

    * None          -> <output-root>/<apk-stem>-<timestamp>
    * absolute path -> used as-is
    * relative path -> placed under <output-root> (decouples from repo cwd)
    """
    if output is None:
        stamp = datetime.now().strftime("%Y%m%d-%H%M%S")
        return _output_root() / f"{apk.stem}-{stamp}"
    output = Path(output)
    return output if output.is_absolute() else _output_root() / output


def build_parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser(prog="ampkit")
    subparsers = parser.add_subparsers(dest="command", required=True)
    scan = subparsers.add_parser("scan", help="scan one authorized Android APK")
    scan.add_argument("apk", type=Path)
    scan.add_argument("--profile", default="static-m0", choices=["static-m0", "static-m1", "static-m2"])
    scan.add_argument(
        "--output", type=Path, default=None,
        help="scan output directory (default: $AMPKIT_OUTPUT_ROOT/<apk>-<ts>, "
             "falling back to ~/.ampkit/out/<apk>-<ts>); a relative path is "
             "placed under the output root, not the repo cwd",
    )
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

    # Flutter agentic audit subcommand.
    flutter = subparsers.add_parser(
        "scan-flutter", help="audit a Flutter AOT APK (agentic, six-gate admission)"
    )
    flutter.add_argument("apk", type=Path)
    flutter.add_argument(
        "--output", type=Path, default=None,
        help="report output directory (same externalization rules as "
             "`scan --output`)",
    )
    flutter.add_argument(
        "--fetch-deps", action="store_true", default=False,
        help="attempt to recover dependency source from pub mirrors (offline-safe; "
             "failures degrade to surface-only analysis)",
    )
    flutter.add_argument("--no-refute", action="store_true", default=False,
                         help="skip the adversarial refutation pass")
    flutter.add_argument(
        "--native", action="store_true", default=False,
        help="also audit the native plugin (MethodChannel) layer; runs JADX on the "
             "APK and aligns Dart channel names with Java/Kotlin handlers",
    )
    flutter.add_argument("--cache-dir", type=Path, default=None,
                         help="JADX cache directory (default: $AMPKIT_CACHE_ROOT, "
                              "else <repo>/.ampkit-cache)")

    # Baseline compliance subcommand (DEC-034) — fully independent track:
    # own pack (baseline-pack.json), own five-tier value domain, own report.
    # Never touches scenario-pack or the is_security filter (A7/C4).
    baseline = subparsers.add_parser(
        "baseline", help="37-item compliance baseline matrix (DEC-034, independent track)"
    )
    baseline.add_argument("apk", type=Path)
    baseline.add_argument(
        "--output", type=Path, default=None,
        help="report output directory (same externalization rules as `scan --output`)",
    )
    baseline.add_argument("--pack", type=Path, default=None,
                          help="baseline-pack.json path (default: repo root)")
    baseline.add_argument("--cache-dir", type=Path, default=None,
                          help="hint: ampkit scan output dir to reuse JADX/Semgrep "
                               "artifacts from (E1/R12; matched by APK sha256)")
    baseline.add_argument("--no-fetch-deps", action="store_true", default=False,
                          help="offline run: skip pub mirror fetch (G4 degradation)")
    return parser


def _run_flutter(args) -> int:
    from ampkit_static.flutter import audit_apk, write_report
    from ampkit_static.flutter.pub_fetcher import PubFetcher

    fetcher = PubFetcher() if args.fetch_deps else None
    args.output = _resolve_output(args.apk, args.output)

    jadx_sources = None
    if args.native:
        jadx_sources = _run_jadx_for_native(args)

    try:
        result = audit_apk(
            args.apk,
            dep_fetcher=fetcher,
            refute=not args.no_refute,
            jadx_sources=jadx_sources,
        )
    except Exception as exc:  # noqa: BLE001 — surface any audit error cleanly
        print(f"AMPKIT flutter audit error: {exc}", file=sys.stderr)
        return 2
    path = write_report(result, args.output)
    summary = result.summary()
    print(
        f"is_flutter={summary['is_flutter']} aot={summary['is_aot']} "
        f"obfuscated={summary['is_obfuscated']} "
        f"vulns={summary['candidates'].get('vulnerability', 0)} "
        f"hardening={summary['candidates'].get('hardening', 0)} "
        f"report={path}"
    )
    return 0


def _run_jadx_for_native(args):
    """Decompile the APK with JADX for native-plugin analysis.

    Returns the JADX sources root, or None if JADX is unavailable or fails.
    A None return degrades the audit to Dart-surface-only (never a crash).
    """
    import hashlib

    from ampkit_static.stages.jadx import run_jadx

    cache_dir = (args.cache_dir or cache_root()).resolve()
    artifact_sha = hashlib.sha256(args.apk.read_bytes()).hexdigest()
    stage_dir = args.output / "stage" / "jadx"
    jadx, sources = run_jadx(
        args.apk,
        artifact_sha,
        stage_dir,
        cache_dir,
        use_cache=True,
        inject_fault=None,
    )
    if sources is None or jadx.get("coverage") == "degraded":
        print("AMPKIT flutter: JADX native source unavailable, native layer skipped", file=sys.stderr)
        return None
    return sources


def _run_baseline(args) -> int:
    """ampkit baseline — 37-item compliance matrix (DEC-034).

    Independent track: own pack, own five-tier value domain, own report.
    Only BaselineError (user-input level) surfaces here; every tool failure
    is tri-state data inside the matrix (design doc §5).
    """
    from ampkit_static.baseline import BaselineError, run_baseline

    args.output = _resolve_output(args.apk, args.output)
    try:
        summary = run_baseline(
            args.apk,
            args.output,
            pack_path=args.pack,
            cache_dir=args.cache_dir,
            fetch_deps=not args.no_fetch_deps,
        )
    except BaselineError as exc:
        print(f"AMPKIT baseline input error: {exc}", file=sys.stderr)
        return 2
    counts = summary["counts"]
    print(
        f"baseline pack_rev={summary['pack_revision']} "
        f"covered={counts['covered']} 未检测={counts['未检测']} proxy={counts['proxy']} "
        f"not_applicable={counts['not_applicable']} floor={counts['floor']} "
        f"report={summary['artifacts']['markdown']}"
    )
    return 0


def main() -> int:
    args = build_parser().parse_args()
    if args.command == "scan-flutter":
        return _run_flutter(args)
    if args.command == "baseline":
        return _run_baseline(args)
    if args.command != "scan":
        return 2
    output = _resolve_output(args.apk, args.output)
    try:
        summary = scan_apk(
            apk=args.apk,
            output=output,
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
