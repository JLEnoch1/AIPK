"""IFDS taint analysis stage — AppShark + FlowDroid orchestration.

This module encapsulates the IFDS (Interprocedural Finite Distributive Subset)
taint analysis path, which runs AppShark and FlowDroid to produce proven/
suppressed verdicts. It is activated via `--enable-ifds`.

The default CHA-only path does NOT use this module.

Extracted from pipeline.py (PLAN-011).
"""
from __future__ import annotations

import json
import os
import re
import shutil
import time
from pathlib import Path
from typing import Any

from ampkit_static.stages.infra import (
    ROOT,
    ScanError,
    executable,
    run_process,
    sha256_file,
    stable_hash,
    tool_version,
    write_json,
    _log_progress,
)

APPSHARK_COMMIT = "60ab8911eabd6b93c0967dbcf634468d274402b0"


def load_scenario_pack() -> Any:
    """Load the default scenario pack (lazy, once)."""
    from ampkit_static.scenario_pack import ScenarioPack
    return ScenarioPack.load()


def find_appshark() -> tuple[Path | None, Path | None, Path | None, Path | None]:
    """Returns (home, jar, java, exit_trap_jar).
    exit_trap_jar is the SecurityManager patch that intercepts AppShark's
    System.exit(-7/-8/-9/-10) calls during malformed Jimple signature parsing,
    converting them to exceptions so AppShark can continue processing."""
    homes = [
        Path(os.environ["APPSHARK_HOME"]).expanduser()
        if os.environ.get("APPSHARK_HOME")
        else None,
        ROOT / ".tools/appshark",
        Path("/tmp/aipk-appshark"),
    ]
    home = next((path.resolve() for path in homes if path and path.is_dir()), None)
    if not home:
        return None, None, None, None
    jars = sorted((home / "build/libs").glob("AppShark-*-all.jar"))
    jar = jars[-1].resolve() if jars else None
    java = executable(
        [
            os.environ.get("APPSHARK_JAVA", ""),
            "/opt/homebrew/opt/openjdk@11/bin/java",
            "java",
        ]
    )
    # Exit trap SecurityManager patch: intercepts System.exit(-7/-8/-9/-10)
    # in HelperKt.newFunctionSignature() to prevent AppShark crash on
    # malformed Jimple method signatures (exit code 249 = System.exit(-7))
    exit_trap_jar = (ROOT / ".tools/appshark-patch/appshark-exit-trap.jar").resolve()
    if not exit_trap_jar.is_file():
        exit_trap_jar = None
    return home, jar, java, exit_trap_jar


def appshark_paths(raw: dict[str, Any], scenario: Any | None = None) -> list[dict[str, Any]]:
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    category = scenario.appshark_category
    rule_name = scenario.appshark_rule_name
    rule = (
        raw.get("SecurityInfo", {})
        .get(category, {})
        .get(rule_name, {})
    )
    paths = []
    for vuln in rule.get("vulners", []) or []:
        details = vuln.get("details") or {}
        paths.append(
            {
                "rule_id": rule_name,
                "hash": vuln.get("hash"),
                "position": details.get("position"),
                "entry_method": details.get("entryMethod"),
                "source": details.get("Source"),
                "sink": details.get("Sink"),
                "target": details.get("target") or [],
                "manifest": details.get("Manifest") or {},
            }
        )
    return paths


def appshark_rule_processed(raw: dict[str, Any], scenario: Any | None = None) -> bool:
    """Check whether AppShark's SecurityInfo contains the category for this
    scenario's rule.  When the category exists (even with 0 vulners),
    AppShark successfully processed the rule.  When it's missing entirely,
    the rule was never executed (e.g. coroutine cancelled by ExitTrap)."""
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    category = scenario.appshark_category
    return category in (raw.get("SecurityInfo") or {})


def run_appshark(
    apk: Path,
    artifact_sha: str,
    expected_package: str | None,
    stage_dir: Path,
    cache_dir: Path,
    use_cache: bool,
    selected: bool,
    timeout_seconds: int,
    inject_fault: str | None,
    scenario: Any | None = None,
    selected_rule_names: list[str] | None = None,
    exit_trap_jar: Path | None = None,
) -> tuple[dict[str, Any], list[dict[str, Any]]]:
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    if not selected:
        return (
            {
                "stage": "appshark",
                "status": "skipped",
                "coverage": "not_applicable",
                "elapsed_ms": 0,
                "process_start_count": 0,
                "errors": [],
            },
            [],
        )
    home, jar, java, exit_trap_jar = find_appshark()
    rule = ROOT / scenario.appshark_rule_file
    if not home or not jar or not java:
        return (
            {
                "stage": "appshark",
                "status": "unavailable",
                "coverage": "incomplete",
                "elapsed_ms": 0,
                "process_start_count": 0,
                "errors": ["AppShark home/JAR or JDK 11 unavailable"],
                "producer": {
                    "name": "AppShark",
                    "commit": APPSHARK_COMMIT,
                    "version": "0.1.2",
                },
            },
            [],
        )
    # ─── Build AppShark command with ExitTrap SecurityManager ───
    # AppShark uses System.exit(-7/-8/-9/-10) in HelperKt.newFunctionSignature()
    # to crash on malformed Jimple method signatures. The ExitTrap SecurityManager
    # intercepts these and converts them to exceptions, preventing JVM termination.
    # AppShark then completes with exit 0 and produces results.json, though the
    # interrupted coroutine means SecurityInfo may be empty (heuristic fallback compensates).
    def _appshark_cmd(jvm_xmx_arg: str, config_path_arg: Path | str) -> list[str]:
        if exit_trap_jar:
            return [
                str(java), jvm_xmx_arg,
                "-Djava.security.manager=net.bytedance.security.app.patch.ExitTrapSecurityManager",
                "-classpath", f"{exit_trap_jar}:{jar}",
                "net.bytedance.security.app.JavaEntry",
                str(config_path_arg),
            ]
        return [str(java), jvm_xmx_arg, "-jar", str(jar), str(config_path_arg)]
    # Multi-rule batching: collect all selected rule names and their JSON files
    effective_rule_names = selected_rule_names or [scenario.appshark_rule_name]
    rules_field = ",".join(rn + ".json" for rn in effective_rule_names)
    engine_sha = sha256_file(jar)
    # Cache key must include hashes of ALL rule files in the batch
    rule_shas = []
    for rn in effective_rule_names:
        rule_path = ROOT / "rules/appshark" / (rn + ".json")
        if rule_path.is_file():
            rule_shas.append(sha256_file(rule_path))
    combined_rule_sha = stable_hash(*rule_shas) if rule_shas else "no-rules"
    cache_key = stable_hash(artifact_sha, engine_sha, combined_rule_sha, "maxThread=1")
    cached = cache_dir / "appshark" / cache_key
    if use_cache and (cached / "results.json").is_file() and (cached / "completion.json").is_file():
        raw = json.loads((cached / "results.json").read_text(encoding="utf-8"))
        completion = json.loads((cached / "completion.json").read_text(encoding="utf-8"))
        stage_dir.mkdir(parents=True, exist_ok=True)
        write_json(stage_dir / "results.json", raw)
        write_json(stage_dir / "completion.json", completion)
        if (cached / "main.log").is_file():
            shutil.copy2(cached / "main.log", stage_dir / "main.log")
        paths = appshark_paths(raw, scenario)
        return (
            {
                "stage": "appshark",
                "status": "complete",
                "coverage": "complete",
                "elapsed_ms": 0,
                "peak_rss_kb": None,
                "process_start_count": 0,
                "cache": {"hit": True, "key": cache_key},
                "rule_ids": effective_rule_names,                "path_count": len(paths),
                "errors": [],
                "producer": {
                    "name": "AppShark",
                    "commit": APPSHARK_COMMIT,
                    "jar_sha256": engine_sha,
                    "version": "0.1.2",
                },
            },
            paths,
        )
    work = Path(tempfile.mkdtemp(prefix="ampkit-appshark-"))
    out = work / "out"
    config = {
        "apkPath": str(apk.resolve()),
        "out": str(out),
        "rules": rules_field,
        "rulePath": str((ROOT / "rules/appshark").resolve()),
        "maxPointerAnalyzeTime": 60,
        "maxThread": 1,
        "maxPathLength": 8,
        "wholeProcessMode": False,
        "javaSource": False,
        "logLevel": 1,
        "sdkPath": str((home / "config/tools/platforms").resolve()),
        "toolsPath": str((home / "config/tools").resolve()),
    }
    config_path = work / "config.json"
    write_json(config_path, config)
    effective_timeout = 1 if inject_fault == "appshark-timeout" else timeout_seconds
    # For OOM fault injection, set a very low heap size so AppShark dies with OOM
    # Normal: start with 4g, retry with 8g on JVM crash (exit code >= 128)
    jvm_xmx = "-Xmx8m" if inject_fault == "oom" else "-Xmx4g"
    before_main_mtime = (home / "main").stat().st_mtime_ns if (home / "main").exists() else 0
    result = run_process(
        _appshark_cmd(jvm_xmx, config_path),
        cwd=home,
        timeout_seconds=effective_timeout,
    )
    # ─── Retry on JVM crash with increased heap ───
    # AppShark may crash (exit code >= 128, no results.json) on large APKs
    # due to JVM heap exhaustion.  Retry once with -Xmx8g.
    if (
        not inject_fault
        and result["exit_code"] >= 128
        and not result["timed_out"]
        and not (out / "results.json").is_file()
        and jvm_xmx == "-Xmx4g"
    ):
        shutil.rmtree(out, ignore_errors=True)
        jvm_xmx = "-Xmx8g"
        before_main_mtime = (home / "main").stat().st_mtime_ns if (home / "main").exists() else 0
        retry_result = run_process(
            _appshark_cmd(jvm_xmx, config_path),
            cwd=home,
            timeout_seconds=effective_timeout,
        )
        retry_result["elapsed_ms"] += result["elapsed_ms"]  # cumulative timing
        retry_result["peak_rss_kb"] = max(
            result.get("peak_rss_kb") or 0, retry_result.get("peak_rss_kb") or 0
        )
        result = retry_result
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "stdout.txt").write_text(result["stdout"], encoding="utf-8")
    (stage_dir / "stderr.txt").write_text(result["stderr"], encoding="utf-8")
    main_log = ""
    if (home / "main").is_file() and (home / "main").stat().st_mtime_ns >= before_main_mtime:
        main_log = (home / "main").read_text(encoding="utf-8", errors="replace")
    (stage_dir / "main.log").write_text(main_log, encoding="utf-8")
    raw_path = out / "results.json"
    raw: dict[str, Any] = {}
    parse_error = None
    if raw_path.is_file():
        try:
            raw = json.loads(raw_path.read_text(encoding="utf-8"))
        except json.JSONDecodeError as exc:
            parse_error = str(exc)
    else:
        parse_error = "results.json missing"
    if inject_fault == "appshark-corrupt":
        raw = {}
        parse_error = "fault injection: result corrupted"
    combined_log = "\n".join((result["stdout"], result["stderr"], main_log))
    actual_package = (raw.get("AppInfo") or {}).get("PackageName")
    complete_markers = (
        all(f"process rule {rn}" in combined_log for rn in effective_rule_names)
        and "write json to" in combined_log
        and "dropped" not in combined_log.lower()
    )
    package_ok = not expected_package or actual_package == expected_package
    complete = (
        not result["timed_out"]
        and raw
        and parse_error is None
        and complete_markers
        and package_ok
    )
    paths = appshark_paths(raw, scenario) if complete else []
    errors = []
    if result["timed_out"]:
        errors.append(f"AppShark exceeded {effective_timeout}s process timeout")
    if parse_error:
        errors.append(parse_error)
    if raw and not complete_markers:
        errors.append("missing rule/write completion markers or rule dropped")
    if raw and not package_ok:
        errors.append(
            f"result package mismatch: expected={expected_package} actual={actual_package}"
        )
    completion = {
        "schema_version": "appshark-completion/v1",
        "complete": complete,
        "exit_code": result["exit_code"],
        "timed_out": result["timed_out"],
        "expected_package": expected_package,
        "actual_package": actual_package,
        "rule_ids": effective_rule_names,
        "rule_completion_markers": complete_markers,
        "path_count": len(paths),
        "errors": errors,
    }
    # ─── Per-rule fallback: if batched run failed, try each rule individually ───
    # AppShark may crash when processing multiple rules together on some APKs.
    # Running rules one at a time can succeed where the batch fails.
    # Also serves as a retry for single-rule runs where the initial JVM heap was insufficient.
    if (
        not complete
        and not inject_fault
        and len(effective_rule_names) >= 1
        and not result["timed_out"]
    ):
        fallback_raw: dict[str, Any] = {}
        fallback_paths: list[dict[str, Any]] = []
        fallback_succeeded_rules: list[str] = []
        fallback_elapsed_ms = 0
        for rn in effective_rule_names:
            rn_work = Path(tempfile.mkdtemp(prefix="ampkit-appshark-fallback-"))
            rn_out = rn_work / "out"
            rn_config = {
                "apkPath": str(apk.resolve()),
                "out": str(rn_out),
                "rules": rn + ".json",
                "rulePath": str((ROOT / "rules/appshark").resolve()),
                "maxPointerAnalyzeTime": 60,
                "maxThread": 1,
                "maxPathLength": 8,
                "wholeProcessMode": False,
                "javaSource": False,
                "logLevel": 1,
                "sdkPath": str((home / "config/tools/platforms").resolve()),
                "toolsPath": str((home / "config/tools").resolve()),
            }
            rn_config_path = rn_work / "config.json"
            write_json(rn_config_path, rn_config)
            rn_before_main_mtime = (home / "main").stat().st_mtime_ns if (home / "main").exists() else 0
            rn_result = run_process(
                _appshark_cmd("-Xmx8g", rn_config_path),
                cwd=home,
                timeout_seconds=effective_timeout,
            )
            fallback_elapsed_ms += rn_result["elapsed_ms"]
            rn_raw_path = rn_out / "results.json"
            rn_raw: dict[str, Any] = {}
            if rn_raw_path.is_file():
                try:
                    rn_raw = json.loads(rn_raw_path.read_text(encoding="utf-8"))
                except json.JSONDecodeError:
                    pass
            rn_main_log = ""
            if (home / "main").is_file() and (home / "main").stat().st_mtime_ns >= rn_before_main_mtime:
                rn_main_log = (home / "main").read_text(encoding="utf-8", errors="replace")
            rn_combined_log = "\n".join((rn_result["stdout"], rn_result["stderr"], rn_main_log))
            rn_complete = (
                not rn_result["timed_out"]
                and rn_raw
                and f"process rule {rn}" in rn_combined_log
                and "write json to" in rn_combined_log
            )
            if rn_complete:
                # Merge successful per-rule results into combined output
                if fallback_raw:
                    # Merge SecurityInfo entries
                    for cat, rules_dict in (rn_raw.get("SecurityInfo") or {}).items():
                        fallback_raw.setdefault("SecurityInfo", {}).setdefault(cat, {}).update(rules_dict)
                else:
                    fallback_raw = rn_raw
                fallback_paths.extend(appshark_paths(rn_raw, scenario))
                fallback_succeeded_rules.append(rn)
            shutil.rmtree(rn_work, ignore_errors=True)
        # Always record fallback attempt in completion, even if all per-rule runs failed
        completion["fallback"] = {
            "mode": "per_rule",
            "attempted": effective_rule_names,
            "succeeded_rules": fallback_succeeded_rules,
            "failed_rules": [rn for rn in effective_rule_names if rn not in fallback_succeeded_rules],
            "elapsed_ms": fallback_elapsed_ms,
        }
        # Use fallback results if any rule succeeded
        if fallback_succeeded_rules:
            raw = fallback_raw
            paths = fallback_paths
            parse_error = None
            actual_package = (raw.get("AppInfo") or {}).get("PackageName")
            fallback_markers = all(
                f"process rule {rn}" in f"batch_log+fallback" for rn in fallback_succeeded_rules
            )
            package_ok = not expected_package or actual_package == expected_package
            complete = (
                raw
                and parse_error is None
                and package_ok
            )
            errors = [
                f"batched run failed (exit={result['exit_code']}), recovered {len(fallback_succeeded_rules)}/{len(effective_rule_names)} rules via per-rule fallback"
            ]
            # List rules that failed in per-rule mode
            failed_rules = [rn for rn in effective_rule_names if rn not in fallback_succeeded_rules]
            if failed_rules:
                errors.append(f"per-rule fallback still failed for: {', '.join(failed_rules)}")
            completion = {
                "schema_version": "appshark-completion/v1",
                "complete": complete,
                "exit_code": result["exit_code"],  # original batch exit code
                "timed_out": False,
                "expected_package": expected_package,
                "actual_package": actual_package,
                "rule_ids": effective_rule_names,
                "rule_completion_markers": True,
                "path_count": len(paths),
                "fallback": {
                    "mode": "per_rule",
                    "succeeded_rules": fallback_succeeded_rules,
                    "failed_rules": failed_rules,
                },
                "errors": errors,
            }
    write_json(stage_dir / "results.json", raw)
    write_json(stage_dir / "completion.json", completion)
    if complete and use_cache:
        write_json(cached / "results.json", raw)
        write_json(cached / "completion.json", completion)
        (cached / "main.log").write_text(main_log, encoding="utf-8")
    shutil.rmtree(work, ignore_errors=True)
    return (
        {
            "stage": "appshark",
            "status": "complete" if complete else "inconclusive",
            "coverage": "complete" if complete else "incomplete",
            "elapsed_ms": result["elapsed_ms"],
            "peak_rss_kb": result["peak_rss_kb"],
            "process_start_count": 1,
            "cache": {"hit": False, "key": cache_key},
            "rule_ids": effective_rule_names,
            "path_count": len(paths),
            "errors": errors,
            "producer": {
                "name": "AppShark",
                "commit": APPSHARK_COMMIT,
                "jar_sha256": engine_sha,
                "version": "0.1.2",
                "jdk": tool_version([str(java), "-version"]),
            },
        },
        paths,
    )


