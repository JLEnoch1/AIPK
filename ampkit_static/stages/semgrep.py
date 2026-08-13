"""Semgrep pattern analysis stage — local source/sink anchors.

Extracted from pipeline.py (PLAN-011).
"""
from __future__ import annotations

import json
import os
import re
import time
from pathlib import Path
from typing import Any

from ampkit_static.stages.infra import (
    ROOT,
    SCHEMA_VERSIONS,
    executable,
    run_process,
    sha256_file,
    stable_hash,
    tool_version,
    write_json,
    write_jsonl,
    _log_progress,
)


def load_scenario_pack() -> Any:
    """Load the default scenario pack (lazy, once)."""
    from ampkit_static.scenario_pack import ScenarioPack
    return ScenarioPack.load()

def find_semgrep() -> Path | None:
    return executable(
        [
            os.environ.get("SEMGREP_BIN", ""),
            ROOT / ".tools/semgrep-venv/bin/semgrep",
            "semgrep",
        ]
    )


def derive_scenario_id(check_id: str) -> str:
    """Derive scenario_id from Semgrep rule_id prefix.

    Matches pattern: ampkit.android.{scenario_id}.{kind_suffix}
    Falls back to "android.deeplink-webview" for legacy rules
    without the prefix convention.
    """
    prefix_match = re.search(r"ampkit\.android\.([a-z0-9_-]+)\.", check_id)
    if prefix_match:
        return "android." + prefix_match.group(1)
    return "android.deeplink-webview"


def normalize_semgrep(raw: dict[str, Any], artifact_sha: str) -> list[dict[str, Any]]:
    facts = []
    for item in raw.get("results", []):
        check_id = str(item.get("check_id", ""))
        kind = "other"
        if check_id.endswith(".source"):
            kind = "source"
        elif check_id.endswith(".sink"):
            kind = "sink"
        elif ".guard-" in check_id:
            kind = "guard"
        elif check_id.endswith(".hardcoded-key"):
            kind = "hardcoded-key"
        elif check_id.endswith(".hardcoded-aes-key"):
            kind = "hardcoded-key"
        elif check_id.endswith(".plaintext-credential"):
            kind = "plaintext-credential"
        elif check_id.endswith(".log-sensitive"):
            kind = "log-sensitive"
        elif check_id.endswith(".sql-concat"):
            kind = "sql-concat"
        elif check_id.endswith(".webview-ssl-bypass"):
            kind = "ssl-bypass"
        elif check_id.endswith(".http-communication"):
            kind = "http-communication"
        elif check_id.endswith(".js-injection"):
            kind = "js-injection"
        elif check_id.endswith(".js-enabled"):
            kind = "js-enabled"
        elif check_id.endswith(".source") and "provider-risk" in check_id:
            kind = "source"
        elif check_id.endswith(".sink") and "provider-risk" in check_id:
            kind = "sink"
        elif check_id.endswith(".unprotected-export"):
            kind = "unprotected-export"
        # ─── Layer A: Manifest Attack Surface ───
        elif check_id.endswith(".network-security-config"):
            kind = "network-security-config"
        # ─── Layer B: ICC ───
        elif check_id.endswith(".guard-package"):
            kind = "guard"
        elif check_id.endswith(".guard-immutable"):
            kind = "guard"
        elif check_id.endswith(".guard"):
            kind = "guard"
        # ─── Layer D: WebView Security ───
        elif check_id.endswith(".file-access"):
            kind = "file-access"
        elif check_id.endswith(".universal-file-access"):
            kind = "universal-file-access"
        elif check_id.endswith(".url-bypass"):
            kind = "url-bypass"
        elif check_id.endswith(".mixed-content"):
            kind = "mixed-content"
        # ─── Layer E: Cryptography ───
        elif check_id.endswith(".hardcoded-rsa-key"):
            kind = "hardcoded-rsa-key"
        elif check_id.endswith(".weak-algorithm"):
            kind = "weak-algorithm"
        elif check_id.endswith(".ecb-mode"):
            kind = "ecb-mode"
        elif check_id.endswith(".hardcoded-iv"):
            kind = "hardcoded-iv"
        elif check_id.endswith(".insecure-random"):
            kind = "insecure-random"
        elif check_id.endswith(".weak-key-derivation"):
            kind = "weak-key-derivation"
        # ─── Layer F: Network Security ───
        elif check_id.endswith(".trust-all-certs"):
            kind = "trust-all-certs"
        elif check_id.endswith(".allow-all-hostname"):
            kind = "allow-all-hostname"
        elif check_id.endswith(".hardcoded-http-endpoint"):
            kind = "hardcoded-http-endpoint"
        elif check_id.endswith(".certificate-pinning"):
            kind = "certificate-pinning"
        # ─── Layer G: Data Storage ───
        elif check_id.endswith(".world-readable"):
            kind = "world-readable"
        elif check_id.endswith(".world-writable"):
            kind = "world-writable"
        elif check_id.endswith(".external-storage-write"):
            kind = "external-storage-write"
        elif check_id.endswith(".external-storage-sensitive"):
            kind = "external-storage-sensitive"
        elif check_id.endswith(".external-database"):
            kind = "external-database"
        elif check_id.endswith(".db-hardcoded-password"):
            kind = "db-hardcoded-password"
        elif check_id.endswith(".crash-report-sensitive"):
            kind = "crash-report-sensitive"
        # ─── Layer I: Runtime Protection ───
        elif check_id.endswith(".root-detection"):
            kind = "root-detection"
        elif check_id.endswith(".debug-detection"):
            kind = "debug-detection"
        elif check_id.endswith(".flag-secure"):
            kind = "flag-secure"
        elif check_id.endswith(".biometric-fallback"):
            kind = "biometric-fallback"
        elif check_id.endswith(".emulator-detection"):
            kind = "emulator-detection"
        # ─── Layer J: Third-Party SDK ───
        elif check_id.endswith(".sdk-fingerprint"):
            kind = "sdk-fingerprint"
        elif check_id.endswith(".sdk-data-collection"):
            kind = "sdk-data-collection"
        elif check_id.endswith(".sdk-hardcoded-key"):
            kind = "sdk-hardcoded-key"
        # ─── Layer K: Privacy ───
        elif check_id.endswith(".device-fingerprint"):
            kind = "device-fingerprint"
        elif check_id.endswith(".excessive-data-collection"):
            kind = "excessive-data-collection"
        elif check_id.endswith(".contacts-access"):
            kind = "contacts-access"
        elif check_id.endswith(".sms-access"):
            kind = "sms-access"
        elif check_id.endswith(".location-access"):
            kind = "location-access"
        scenario_id = derive_scenario_id(check_id)
        path = item.get("path")
        if path:
            normalized_path = str(path).replace("\\", "/")
            if "/sources/" in normalized_path:
                path = normalized_path.split("/sources/", 1)[1]
        start = item.get("start") or {}
        anchor = {
            "engine": "semgrep",
            "rule_id": check_id,
            "path": path,
            "line": start.get("line"),
            "column": start.get("col"),
        }
        facts.append(
            {
                "schema_version": SCHEMA_VERSIONS["fact"],
                "fact_id": "fact_" + stable_hash(
                    artifact_sha, check_id, str(path), str(start.get("line"))
                ),
                "kind": kind,
                "rule_id": check_id,
                "scenario_id": scenario_id,
                "anchor": anchor,
                "evidence_ref": "stage/semgrep/results.json",
                "coverage_ref": "coverage.json",
            }
        )
    return facts


def run_semgrep(
    sources: Path | None,
    artifact_sha: str,
    stage_dir: Path,
    cache_dir: Path,
    use_cache: bool,
    inject_fault: str | None,
    scenario_pack: Any | None = None,
) -> tuple[dict[str, Any], list[dict[str, Any]]]:
    semgrep = find_semgrep()
    version = tool_version([str(semgrep), "--version"]) if semgrep else "unavailable"
    # Collect all Semgrep rule file paths from the scenario pack
    if scenario_pack is None:
        scenario_pack = load_scenario_pack()
    rule_paths: list[Path] = []
    rule_shas: list[str] = []
    for sid in scenario_pack.all_scenario_ids():
        sc = scenario_pack.scenario(sid)
        rule_path = ROOT / sc.semgrep_rules
        if rule_path.is_file():
            if rule_path not in rule_paths:
                rule_paths.append(rule_path)
                rule_shas.append(sha256_file(rule_path))
    # Fallback: use the default rule file if pack has no entries
    if not rule_paths:
        default_rule = ROOT / "rules/semgrep/static-m0.yml"
        if default_rule.is_file():
            rule_paths = [default_rule]
            rule_shas = [sha256_file(default_rule)]
    if not semgrep or not sources:
        reason = "semgrep unavailable" if not semgrep else "JADX source tree unavailable"
        return (
            {
                "stage": "semgrep",
                "status": "unavailable",
                "coverage": "degraded",
                "elapsed_ms": 0,
                "errors": [reason],
                "producer": {"name": "semgrep", "version": version},
            },
            [],
        )
    # Cache key must include hashes of ALL rule files
    combined_rule_sha = stable_hash(*rule_shas)
    cache_key = stable_hash(artifact_sha, version, combined_rule_sha)
    cache_file = cache_dir / "semgrep" / cache_key / "results.json"
    if use_cache and cache_file.is_file():
        raw = json.loads(cache_file.read_text(encoding="utf-8"))
        stage_dir.mkdir(parents=True, exist_ok=True)
        write_json(stage_dir / "results.json", raw)
        facts = normalize_semgrep(raw, artifact_sha)
        return (
            {
                "stage": "semgrep",
                "status": "complete",
                "coverage": "complete",
                "elapsed_ms": 0,
                "peak_rss_kb": None,
                "cache": {"hit": True, "key": cache_key},
                "producer": {"name": "semgrep", "version": version},
                "fact_count": len(facts),
                "errors": [],
            },
            facts,
        )
    # Combine all rule files into one Semgrep invocation (--config accepts comma-separated paths)
    config_arg = ",".join(str(rp) for rp in rule_paths)
    command = [
        str(semgrep),
        "scan",
        "--metrics=off",
        "--disable-version-check",
        "--json",
        "--no-git-ignore",
        "--config",
        config_arg,
        str(sources),
    ]
    if inject_fault == "semgrep":
        invalid_rule = ROOT / "rules/semgrep/invalid.yml"
        command[command.index(config_arg)] = str(invalid_rule)
    # Static M2 runs ~100 rules over large decompiled applications.  The M0
    # 120-second ceiling truncated healthy scans before Semgrep could emit its
    # final JSON document (for example, 27k Java files), turning every negative
    # result into an inconclusive gap.
    result = run_process(command, timeout_seconds=600)
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "stdout.txt").write_text(result["stdout"], encoding="utf-8")
    (stage_dir / "stderr.txt").write_text(result["stderr"], encoding="utf-8")
    try:
        raw = json.loads(result["stdout"])
    except json.JSONDecodeError:
        message = "semgrep timed out before emitting JSON" if result["timed_out"] else "invalid JSON"
        raw = {"version": version, "results": [], "errors": [{"message": message}]}
    write_json(stage_dir / "results.json", raw)
    facts = normalize_semgrep(raw, artifact_sha)
    parse_errors = raw.get("errors") or []
    parse_error_count = len(parse_errors)
    # semgrep JSON: paths = {"scanned": [...], "skipped": [...]}
    paths_field = raw.get("paths") or {}
    scanned_file_count = len(paths_field.get("scanned", [])) if isinstance(paths_field, dict) else 0
    # Coverage is "complete" if semgrep finished with results, even with minor
    # parse errors on a few jadx-produced files.  Parse errors on `??` tokens
    # are expected for complex APKs and don't compromise analysis quality when
    # the overwhelming majority of files were parsed (>= 95% or < 5% errors).
    # A successful Semgrep run with zero matches is a complete negative result,
    # not a tooling failure.  Treating it as degraded prevents trustworthy
    # per-item `not_seen` conclusions on safe APKs.
    major_failure = result["exit_code"] != 0
    parse_errors_minor = (
        scanned_file_count > 0
        and parse_error_count < scanned_file_count * 0.05
    )
    status = "complete" if not major_failure and (not parse_errors or parse_errors_minor) else "degraded"
    coverage = "complete" if status == "complete" else "degraded"
    if status == "complete" and use_cache:
        write_json(cache_file, raw)
    return (
        {
            "stage": "semgrep",
            "status": status,
            "coverage": coverage,
            "elapsed_ms": result["elapsed_ms"],
            "peak_rss_kb": result["peak_rss_kb"],
            "cache": {"hit": False, "key": cache_key},
            "producer": {"name": "semgrep", "version": version},
            "fact_count": len(facts),
            "parse_error_count": len(parse_errors),
            "errors": parse_errors,
        },
        facts,
    )
