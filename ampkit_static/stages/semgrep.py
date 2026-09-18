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


# ── Explicit rule → (scenario_id, kind) mapping ──────────────────────────
# Semgrep rule ids follow `ampkit.android.{prefix}.{suffix}`, but {prefix} is
# NOT always the scenario-pack scenario_id. Several scenario families fan out
# into fine-grained rule prefixes (crypto-*, storage-*, privacy-*, runtime-*,
# sdk-*, network-*, provider-sql-*) that must collapse back onto a single
# scenario, and a few rules carry a cross-scenario kind (biometric-fallback
# lives under config-risk; sdk-hardcoded-key under code-security). The old
# derive_scenario_id() regex + endswith chain guessed these and silently
# dropped whole scenarios (e.g. android.crypto-risk got 0 findings while its
# six crypto-* rules all fired). This table is the single source of truth;
# a consistency test (tests/test_semgrep_rule_map.py) guards it against drift.
RULE_ID_MAP: dict[str, tuple[str, str]] = {
    # ── Cryptography: fine-grained prefixes → android.crypto-risk ──
    "ampkit.android.crypto-ecb.ecb-mode": ("android.crypto-risk", "ecb-mode"),
    "ampkit.android.crypto-hardcoded-iv.hardcoded-iv": ("android.crypto-risk", "hardcoded-iv"),
    "ampkit.android.crypto-hardcoded-rsa.hardcoded-rsa-key": ("android.crypto-risk", "hardcoded-rsa-key"),
    "ampkit.android.crypto-insecure-random.insecure-random": ("android.crypto-risk", "insecure-random"),
    "ampkit.android.crypto-insecure-random.random-non-security": ("android.crypto-risk", "insecure-random"),
    # weak-algorithm is split by *purpose* (weak-cipher / md5-password /
    # md5-checksum); each maps to the parent kind `weak-algorithm`, with the
    # purpose carried separately (see _purpose_for) so judge_heuristic can
    # grade them differently.
    "ampkit.android.crypto-weak-algo.weak-cipher": ("android.crypto-risk", "weak-algorithm"),
    "ampkit.android.crypto-weak-algo.md5-password": ("android.crypto-risk", "weak-algorithm"),
    "ampkit.android.crypto-weak-algo.md5-checksum": ("android.crypto-risk", "weak-algorithm"),
    "ampkit.android.crypto-weak-algo.weak-algorithm": ("android.crypto-risk", "weak-algorithm"),
    "ampkit.android.crypto-weak-kdf.weak-key-derivation": ("android.crypto-risk", "weak-key-derivation"),
    # ── Network: fine-grained prefixes → android.network-risk ──
    "ampkit.android.network-trust-all.trust-all-certs": ("android.network-risk", "trust-all-certs"),
    "ampkit.android.network-hostname-verifier.allow-all-hostname": ("android.network-risk", "allow-all-hostname"),
    "ampkit.android.network-hardcoded-endpoint.hardcoded-http-endpoint": ("android.network-risk", "hardcoded-http-endpoint"),
    # ── Privacy: fine-grained prefixes → android.privacy-risk ──
    "ampkit.android.privacy-fingerprint.device-fingerprint": ("android.privacy-risk", "device-fingerprint"),
    "ampkit.android.privacy-excessive-collection.excessive-data-collection": ("android.privacy-risk", "excessive-data-collection"),
    "ampkit.android.privacy-sensitive-api.contacts-access": ("android.privacy-risk", "contacts-access"),
    "ampkit.android.privacy-sensitive-api.sms-access": ("android.privacy-risk", "sms-access"),
    "ampkit.android.privacy-sensitive-api.location-access": ("android.privacy-risk", "location-access"),
    # ── Runtime: fine-grained prefixes → android.runtime-protection ──
    "ampkit.android.runtime-root.root-detection": ("android.runtime-protection", "root-detection"),
    "ampkit.android.runtime-debug.debug-detection": ("android.runtime-protection", "debug-detection"),
    "ampkit.android.runtime-screenshot.flag-secure": ("android.runtime-protection", "flag-secure"),
    "ampkit.android.runtime-emulator.emulator-detection": ("android.runtime-protection", "emulator-detection"),
    # ── SDK: fine-grained prefixes → android.sdk-risk ──
    "ampkit.android.sdk-vulnerable.sdk-fingerprint": ("android.sdk-risk", "sdk-fingerprint"),
    "ampkit.android.sdk-data-collection.sdk-data-collection": ("android.sdk-risk", "sdk-data-collection"),
    # ── Storage: fine-grained prefixes → android.storage-risk ──
    "ampkit.android.storage-world-mode.world-readable": ("android.storage-risk", "world-readable"),
    "ampkit.android.storage-world-mode.world-writable": ("android.storage-risk", "world-writable"),
    "ampkit.android.storage-external-sensitive.external-storage-write": ("android.storage-risk", "external-storage-write"),
    "ampkit.android.storage-external-sensitive.external-storage-sensitive": ("android.storage-risk", "external-storage-sensitive"),
    "ampkit.android.storage-external-db.external-database": ("android.storage-risk", "external-database"),
    "ampkit.android.storage-db-hardcoded-pass.db-hardcoded-password": ("android.storage-risk", "db-hardcoded-password"),
    "ampkit.android.storage-crash-report.crash-report-sensitive": ("android.storage-risk", "crash-report-sensitive"),
    # ── Provider SQL: projection/sortorder anchors → android.provider-sql ──
    "ampkit.android.provider-sql-projection.source": ("android.provider-sql", "source"),
    "ampkit.android.provider-sql-projection.sink": ("android.provider-sql", "sink"),
    "ampkit.android.provider-sql-sortorder.source": ("android.provider-sql", "source"),
    "ampkit.android.provider-sql-sortorder.sink": ("android.provider-sql", "sink"),
    # ── Cross-scenario kind placement (verdict_map is authoritative) ──
    "ampkit.android.runtime-biometric.biometric-fallback": ("android.config-risk", "biometric-fallback"),
    "ampkit.android.sdk-hardcoded-key.sdk-hardcoded-key": ("android.code-security", "sdk-hardcoded-key"),
    # ── kind-merge fixes (endswith-chain ordering bugs) ──
    "ampkit.android.code-security.hardcoded-aes-key": ("android.code-security", "hardcoded-aes-key"),
    # ── url-bypass: the .sink is the vulnerability; .source/.guard are
    #    auxiliary (they fall back to source/guard kinds not in verdict_map,
    #    so they never produce findings but stay in facts for context). ──
    "ampkit.android.webview-risk.url-bypass.sink": ("android.webview-risk", "url-bypass"),
}


def resolve_rule(check_id: str, fallback_kind: str) -> tuple[str, str]:
    """Resolve a Semgrep rule id to its (scenario_id, kind).

    Explicit mapping wins; unknown rule ids fall back to the prefix regex
    (derive_scenario_id) plus the caller's suffix-derived kind, so a newly
    added rule degrades to a best-effort guess instead of being dropped.
    """
    # Semgrep reports check_id with a leading namespace (e.g.
    # "rules.semgrep.ampkit.android.crypto-ecb.ecb-mode"), while the pack and
    # RULE_ID_MAP use the bare "ampkit.android.…" form. Normalize before lookup.
    key = check_id
    if "ampkit.android." in key:
        key = key[key.index("ampkit.android."):]
    mapped = RULE_ID_MAP.get(key)
    if mapped is not None:
        return mapped
    return derive_scenario_id(check_id), fallback_kind


# ── Purpose sub-key (weak-algorithm / insecure-random split by *use*) ─────
# A few rule families are split by *purpose* rather than by API: the same
# underlying call (MessageDigest MD5 / new Random()) is a vulnerability in one
# context and benign in another.  The rule id's last segment carries that
# purpose; judge_heuristic grades `kind + "." + purpose` instead of `kind`.
# The legacy id that names the parent kind itself (e.g. .weak-algorithm) maps
# to "" so it falls back to the parent verdict.
_PURPOSE_SUFFIXES: dict[str, str] = {
    "ampkit.android.crypto-weak-algo.weak-cipher": "weak-cipher",
    "ampkit.android.crypto-weak-algo.md5-password": "md5-password",
    "ampkit.android.crypto-weak-algo.md5-checksum": "md5-checksum",
    "ampkit.android.crypto-insecure-random.random-non-security": "random-non-security",
}


def purpose_for(check_id: str) -> str:
    """Return the purpose sub-key for a purpose-split rule, else ""."""
    key = check_id
    if "ampkit.android." in key:
        key = key[key.index("ampkit.android."):]
    return _PURPOSE_SUFFIXES.get(key, "")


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
        scenario_id, kind = resolve_rule(check_id, kind)
        purpose = purpose_for(check_id)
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
                "purpose": purpose,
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
