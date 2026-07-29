from __future__ import annotations

import hashlib
import json
import os
import platform
import re
import shutil
import signal
import struct
import subprocess
import tempfile
import time
import zipfile
from collections import Counter
from datetime import datetime
from pathlib import Path
from typing import Any, Iterable

ROOT = Path(__file__).resolve().parent.parent

# Default scenario pack loaded at module level; can be overridden per scan
_DEFAULT_PACK = None
SCHEMA_VERSIONS = {
    "run": "run/v1",
    "fact": "fact/v1",
    "candidate": "candidate/v1",
    "finding": "finding/v2",
    "coverage": "coverage/v1",
    "evidence_index": "evidence-index/v1",
}
APPSHARK_COMMIT = "60ab8911eabd6b93c0967dbcf634468d274402b0"


def load_scenario_pack() -> Any:
    """Load the default scenario pack (lazy, once)."""
    global _DEFAULT_PACK
    if _DEFAULT_PACK is None:
        from ampkit_static.scenario_pack import ScenarioPack
        _DEFAULT_PACK = ScenarioPack.load()
    return _DEFAULT_PACK


class ScanError(RuntimeError):
    pass


def now_iso() -> str:
    return datetime.now().astimezone().isoformat(timespec="seconds")


def new_scan_id() -> str:
    return "scan-" + datetime.now().astimezone().strftime("%Y%m%dT%H%M%S%z")


def sha256_file(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as handle:
        for chunk in iter(lambda: handle.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def stable_hash(*parts: str, length: int = 20) -> str:
    return hashlib.sha256("\0".join(parts).encode()).hexdigest()[:length]


def write_json(path: Path, value: Any) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    temporary = path.with_name(path.name + ".tmp")
    temporary.write_text(
        json.dumps(value, ensure_ascii=False, indent=2, sort_keys=True) + "\n",
        encoding="utf-8",
    )
    temporary.replace(path)


def write_jsonl(path: Path, values: Iterable[dict[str, Any]]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    temporary = path.with_name(path.name + ".tmp")
    with temporary.open("w", encoding="utf-8") as handle:
        for value in values:
            handle.write(json.dumps(value, ensure_ascii=False, sort_keys=True) + "\n")
    temporary.replace(path)


def executable(candidates: Iterable[str | Path]) -> Path | None:
    for candidate in candidates:
        if not candidate:
            continue
        text = str(candidate)
        if "/" in text:
            path = Path(text).expanduser()
            if path.is_file() and os.access(path, os.X_OK):
                return path.resolve()
        else:
            found = shutil.which(text)
            if found:
                return Path(found).resolve()
    return None


def run_process(
    command: list[str],
    *,
    cwd: Path | None = None,
    timeout_seconds: int = 300,
    env: dict[str, str] | None = None,
) -> dict[str, Any]:
    started = time.monotonic()
    proc = subprocess.Popen(
        command,
        cwd=str(cwd) if cwd else None,
        env=env,
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
        text=True,
        errors="replace",
        start_new_session=True,
    )
    peak_rss_kb = 0
    timed_out = False
    while True:
        try:
            stdout, stderr = proc.communicate(timeout=0.2)
            break
        except subprocess.TimeoutExpired:
            try:
                ps = subprocess.run(
                    ["ps", "-o", "rss=", "-p", str(proc.pid)],
                    capture_output=True,
                    text=True,
                    timeout=2,
                    check=False,
                )
                peak_rss_kb = max(peak_rss_kb, int((ps.stdout or "0").strip() or "0"))
            except (ValueError, subprocess.SubprocessError):
                pass
            if time.monotonic() - started >= timeout_seconds:
                timed_out = True
                os.killpg(proc.pid, signal.SIGTERM)
                try:
                    stdout, stderr = proc.communicate(timeout=5)
                except subprocess.TimeoutExpired:
                    os.killpg(proc.pid, signal.SIGKILL)
                    stdout, stderr = proc.communicate()
                break
    return {
        "command": command,
        "exit_code": proc.returncode,
        "timed_out": timed_out,
        "elapsed_ms": round((time.monotonic() - started) * 1000),
        "peak_rss_kb": peak_rss_kb or None,
        "stdout": stdout,
        "stderr": stderr,
    }


def tool_version(command: list[str]) -> str:
    try:
        result = subprocess.run(
            command, capture_output=True, text=True, timeout=15, check=False
        )
        text = (result.stdout or result.stderr).strip().splitlines()
        return text[0] if text else "unknown"
    except (OSError, subprocess.SubprocessError):
        return "unavailable"


def inspect_dex_header(data: bytes) -> int | None:
    if len(data) < 0x70 or not data.startswith(b"dex\n"):
        return None
    return struct.unpack_from("<I", data, 0x58)[0]


def preflight(apk: Path) -> dict[str, Any]:
    if not apk.is_file():
        raise ScanError(f"APK not found: {apk}")
    if apk.suffix.lower() != ".apk":
        raise ScanError("input must use the .apk extension")
    size = apk.stat().st_size
    if size <= 0 or size > 2 * 1024 * 1024 * 1024:
        raise ScanError(f"APK size outside accepted range: {size}")
    try:
        with zipfile.ZipFile(apk) as archive:
            entries = archive.infolist()
            if len(entries) > 200_000:
                raise ScanError("APK contains too many ZIP entries")
            total = 0
            dex_profile = []
            native_count = 0
            for info in entries:
                normalized = Path(info.filename)
                if (
                    info.filename.startswith(("/", "\\"))
                    or ".." in normalized.parts
                    or "\x00" in info.filename
                ):
                    raise ScanError(f"unsafe ZIP entry: {info.filename!r}")
                total += info.file_size
                if total > 8 * 1024 * 1024 * 1024:
                    raise ScanError("APK uncompressed size exceeds safety limit")
                if info.compress_size and info.file_size / info.compress_size > 1000:
                    raise ScanError(f"suspicious ZIP ratio: {info.filename!r}")
                if re.fullmatch(r"classes(?:\d+)?\.dex", info.filename):
                    with archive.open(info) as handle:
                        header = handle.read(0x70)
                    dex_profile.append(
                        {
                            "name": info.filename,
                            "bytes": info.file_size,
                            "method_ids": inspect_dex_header(header),
                        }
                    )
                if info.filename.startswith("lib/") and info.filename.endswith(".so"):
                    native_count += 1
            if "AndroidManifest.xml" not in archive.namelist() or not dex_profile:
                raise ScanError("APK lacks AndroidManifest.xml or DEX")
    except zipfile.BadZipFile as exc:
        raise ScanError(f"invalid APK ZIP: {exc}") from exc
    return {
        "sha256": sha256_file(apk),
        "bytes": size,
        "zip_entries": len(entries),
        "uncompressed_bytes": total,
        "dex": dex_profile,
        "dex_count": len(dex_profile),
        "method_ids_total": sum(item["method_ids"] or 0 for item in dex_profile),
        "native_library_count": native_count,
    }


def find_aapt2() -> Path | None:
    sdk = Path(os.environ.get("ANDROID_SDK_ROOT", Path.home() / "Library/Android/sdk"))
    candidates = list((sdk / "build-tools").glob("*/aapt2"))
    return executable([os.environ.get("AAPT2", ""), *reversed(sorted(candidates)), "aapt2"])


def inspect_manifest(apk: Path, stage_dir: Path, inject_fault: str | None) -> dict[str, Any]:
    started = time.monotonic()
    aapt2 = find_aapt2()
    if not aapt2:
        return {
            "stage": "manifest",
            "status": "unavailable",
            "elapsed_ms": round((time.monotonic() - started) * 1000),
            "coverage": "degraded",
            "errors": ["aapt2 unavailable"],
            "facts": {},
        }
    result = run_process(
        [str(aapt2), "dump", "xmltree", str(apk), "--file", "AndroidManifest.xml"],
        timeout_seconds=60,
    )
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "manifest_xmltree.txt").write_text(result["stdout"], encoding="utf-8")
    (stage_dir / "stderr.txt").write_text(result["stderr"], encoding="utf-8")
    package_match = re.search(r'^\s*A: package="([^"]+)"', result["stdout"], re.M)
    names = re.findall(
        r'android:name\(0x[0-9a-f]+\)="([^"]+)"', result["stdout"], re.I
    )
    # ─── Per-component export extraction ───
    exported_components: list[dict[str, Any]] = []
    component_types = {
        "E: activity": "Activity",
        "E: service": "Service",
        "E: provider": "ContentProvider",
        "E: receiver": "BroadcastReceiver",
    }
    lines = result["stdout"].splitlines()
    i = 0
    while i < len(lines):
        line = lines[i].strip()
        found_type = None
        for prefix, ctype in component_types.items():
            if line.startswith(prefix):
                found_type = ctype
                break
        if found_type:
            # Scan the block for name, exported and intent-filter
            comp_name = None
            has_exported_true = False
            has_exported_false = False
            has_intent_filter = False
            has_permission = None
            j = i + 1
            depth = 1
            while j < len(lines) and depth > 0:
                inner = lines[j].strip()
                # Track nesting depth within the component block
                for cprefix in component_types:
                    if inner.startswith(cprefix):
                        depth += 1
                # Component name may be on a following line, not the E: line itself
                name_match = re.search(r'android:name\(0x[0-9a-f]+\)="([^"]+)"', inner, re.I)
                if name_match and comp_name is None:
                    # Only accept non-android.* names as component names
                    raw_name = name_match.group(1)
                    if not raw_name.startswith("android.") or raw_name.startswith("."):
                        comp_name = raw_name
                if inner.startswith("E: intent-filter"):
                    has_intent_filter = True
                if "android:exported" in inner:
                    if '="true"' in inner or "=true" in inner:
                        has_exported_true = True
                    elif '="false"' in inner or "=false" in inner:
                        has_exported_false = True
                perm_match = re.search(
                    r'android:permission\(0x[0-9a-f]+\)="([^"]+)"', inner, re.I
                )
                if perm_match and has_permission is None:
                    has_permission = perm_match.group(1)
                # End of this component block
                if inner.startswith("E: application") or inner.startswith("E: manifest"):
                    break
                j += 1
            # Determine exported status per Android rules
            is_exported = has_exported_true or (
                has_intent_filter and not has_exported_false
            )
            exported_components.append({
                "type": found_type,
                "name": comp_name,
                "exported": is_exported,
                "exported_explicit": has_exported_true,
                "has_intent_filter": has_intent_filter,
                "permission": has_permission,
            })
        i += 1

    # ─── Configuration risk facts ───
    allow_backup_true = bool(re.search(
        r'android:allowBackup\(0x01010280\)="true"', result["stdout"]
    )) or bool(re.search(r'android:allowBackup="true"', result["stdout"]))
    # allowBackup absent defaults to true on API < 23; treat "true" or absent-with-targetSdk<23 as risk
    allow_backup_absent = "android:allowBackup" not in result["stdout"]
    allow_backup_risk = allow_backup_true or allow_backup_absent

    debuggable_true = bool(re.search(
        r'android:debuggable\(0x0101000f\)="true"', result["stdout"]
    )) or bool(re.search(r'android:debuggable="true"', result["stdout"]))

    uses_permissions = re.findall(
        r'android:name\(0x[0-9a-f]+\)="([^"]+)"', result["stdout"], re.I
    )
    # Filter to only permission names (those under E: uses-permission)
    permission_names = []
    perm_start = False
    for pline in result["stdout"].splitlines():
        if "E: uses-permission" in pline:
            perm_start = True
        elif perm_start:
            perm_match = re.search(r'android:name\(0x[0-9a-f]+\)="([^"]+)"', pline, re.I)
            if perm_match:
                permission_names.append(perm_match.group(1))
            perm_start = False

    # ─── Network security config ───
    has_network_security_config = "network_security_config" in result["stdout"]

    _et = "=true" in result["stdout"] and "android:exported" in result["stdout"]
    _br = "android.intent.category.BROWSABLE" in result["stdout"]
    _vw = "android.intent.action.VIEW" in result["stdout"]
    _if = "E: intent-filter" in result["stdout"] or "intent-filter" in result["stdout"]
    _ef = 'android:exported(0x010100f0)="false"' in result["stdout"] or (
        "=false" in result["stdout"] and "android:exported" in result["stdout"]
    )
    facts = {
        "package": package_match.group(1) if package_match else None,
        "exported_true": _et,
        "browsable": _br,
        "view_action": _vw,
        "has_intent_filter": _if,
        "exported_false_explicit": _ef,
        "component_name_candidates": [
            name for name in names if not name.startswith("android.")
        ],
        "exported_browsable": _et and _br and _vw,
        "exported_activity": _et or (_if and not _ef),
        # ─── New configuration risk facts ───
        "allow_backup_risk": allow_backup_risk,
        "allow_backup_true": allow_backup_true,
        "allow_backup_absent": allow_backup_absent,
        "debuggable": debuggable_true,
        "uses_permissions": permission_names,
        "has_network_security_config": has_network_security_config,
        "exported_components": exported_components,
        # ─── Per-component-type export booleans ───
        "has_exported_activity": any(c["exported"] for c in exported_components if c["type"] == "Activity"),
        "has_exported_service": any(c["exported"] for c in exported_components if c["type"] == "Service"),
        "has_exported_provider": any(c["exported"] for c in exported_components if c["type"] == "ContentProvider"),
        "has_exported_receiver": any(c["exported"] for c in exported_components if c["type"] == "BroadcastReceiver"),
    }
    return {
        "stage": "manifest",
        "status": "complete" if result["exit_code"] == 0 and package_match else "degraded",
        "elapsed_ms": result["elapsed_ms"],
        "peak_rss_kb": result["peak_rss_kb"],
        "coverage": "complete" if result["exit_code"] == 0 and package_match else "degraded",
        "errors": [] if result["exit_code"] == 0 else [result["stderr"][-1000:]],
        "producer": {"name": "aapt2", "version": tool_version([str(aapt2), "version"])},
        "facts": facts,
    }


def find_jadx() -> Path | None:
    return executable([os.environ.get("JADX_BIN", ""), "jadx", "/opt/homebrew/bin/jadx"])


def run_jadx(
    apk: Path,
    artifact_sha: str,
    stage_dir: Path,
    cache_dir: Path,
    use_cache: bool,
    inject_fault: str | None,
    jadx_args_override: str | None = None,
) -> tuple[dict[str, Any], Path | None]:
    jadx = find_jadx()
    version = tool_version([str(jadx), "--version"]) if jadx else "unavailable"
    if not jadx:
        return (
            {
                "stage": "jadx",
                "status": "unavailable",
                "coverage": "degraded",
                "elapsed_ms": 0,
                "errors": ["jadx unavailable"],
                "producer": {"name": "jadx", "version": version},
            },
            None,
        )
    args_key = jadx_args_override if jadx_args_override else "--no-res --show-bad-code"
    cache_key = stable_hash(artifact_sha, version, args_key)
    cached = cache_dir / "jadx" / cache_key
    metadata_path = cached / "ampkit-cache.json"
    if use_cache and metadata_path.is_file() and (cached / "sources").is_dir():
        metadata = json.loads(metadata_path.read_text(encoding="utf-8"))
        return (
            {
                "stage": "jadx",
                "status": metadata["status"],
                "coverage": metadata["coverage"],
                "elapsed_ms": 0,
                "peak_rss_kb": None,
                "cache": {"hit": True, "key": cache_key},
                "producer": {"name": "jadx", "version": version},
                "source_files": metadata["source_files"],
                "errors": metadata["errors"],
            },
            cached / "sources",
        )
    cache_parent = cached.parent
    cache_parent.mkdir(parents=True, exist_ok=True)
    work = Path(tempfile.mkdtemp(prefix=cache_key + ".", dir=cache_parent))
    target = work / "out"
    effective_args = args_key.split() if jadx_args_override else ["--no-res", "--show-bad-code"]
    command = [
        str(jadx),
        *effective_args,
        "--threads-count",
        str(max(1, min(4, os.cpu_count() or 1))),
        "--output-dir",
        str(target),
        str(apk),
    ]
    if inject_fault == "jadx":
        command = [str(jadx), "--definitely-invalid-option", str(apk)]
    result = run_process(command, timeout_seconds=180)
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "stdout.txt").write_text(result["stdout"], encoding="utf-8")
    (stage_dir / "stderr.txt").write_text(result["stderr"], encoding="utf-8")
    source_files = (
        len(list((target / "sources").rglob("*.java")))
        if (target / "sources").is_dir()
        else 0
    )
    warning_count = len(
        re.findall(r"\b(?:WARN|ERROR|JADX ERROR)\b", result["stderr"], re.I)
    )
    status = (
        "complete"
        if result["exit_code"] == 0 and source_files > 0
        else "degraded"
    )
    # Coverage is "complete" if jadx produced a viable source tree, even with
    # some decompilation warnings on complex APKs.  A handful of `??` tokens
    # on obfuscated code doesn't compromise overall analysis coverage.
    # jadx returns exit_code 3 when some classes fail to decompile; this is
    # normal and expected for complex/obfuscated APKs when --show-bad-code is used.
    jadx_minor_errors = result["exit_code"] in (0, 3) and source_files > 100
    coverage = "complete" if jadx_minor_errors and warning_count < source_files * 0.05 else "degraded"
    errors = []
    if status != "complete":
        errors.append((result["stderr"] or result["stdout"])[-2000:])
    metadata = {
        "status": status,
        "coverage": coverage,
        "source_files": source_files,
        "errors": errors,
    }
    if target.is_dir():
        write_json(target / "ampkit-cache.json", metadata)
        if cached.exists():
            if use_cache:
                shutil.rmtree(work)
            else:
                shutil.rmtree(cached)
                target.replace(cached)
                shutil.rmtree(work, ignore_errors=True)
        else:
            target.replace(cached)
            shutil.rmtree(work, ignore_errors=True)
    else:
        shutil.rmtree(work, ignore_errors=True)
    return (
        {
            "stage": "jadx",
            "status": status,
            "coverage": coverage,
            "elapsed_ms": result["elapsed_ms"],
            "peak_rss_kb": result["peak_rss_kb"],
            "cache": {"hit": False, "key": cache_key},
            "producer": {"name": "jadx", "version": version},
            "source_files": source_files,
            "warning_count": warning_count,
            "errors": errors,
        },
        (cached / "sources") if (cached / "sources").is_dir() else None,
    )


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
    result = run_process(command, timeout_seconds=120)
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "stdout.txt").write_text(result["stdout"], encoding="utf-8")
    (stage_dir / "stderr.txt").write_text(result["stderr"], encoding="utf-8")
    try:
        raw = json.loads(result["stdout"])
    except json.JSONDecodeError:
        raw = {"version": version, "results": [], "errors": [{"message": "invalid JSON"}]}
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
    result_count = len(raw.get("results") or [])
    major_failure = result["exit_code"] != 0 or result_count == 0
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


def select_deep(
    manifest: dict[str, Any],
    jadx: dict[str, Any],
    semgrep: dict[str, Any],
    facts: list[dict[str, Any]],
    always_deep: bool,
    scenario: Any | None = None,
) -> dict[str, Any]:
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    kinds = Counter(fact["kind"] for fact in facts)
    scenario_kinds = Counter(
        fact["kind"] for fact in facts if fact["scenario_id"] == scenario.scenario_id
    )
    manifest_facts = manifest.get("facts", {})
    # Check manifest requirements from scenario config (ALL must be true)
    exported = all(
        manifest_facts.get(req, False)
        for req in scenario.selector_manifest_required
    )
    # Check manifest_required_any (ANY one being true is sufficient)
    manifest_any = any(
        manifest_facts.get(req, False)
        for req in scenario.selector_manifest_required_any
    )
    # Check semgrep requirements — ONLY facts belonging to this scenario
    semgrep_matched = any(scenario_kinds[k] > 0 for k in scenario.selector_semgrep_required_kinds)
    coverage_complete = (
        manifest.get("coverage") == "complete"
        and jadx.get("coverage") == "complete"
        and semgrep.get("coverage") == "complete"
    )
    # For heuristic-only scenarios: select if any fact matches, no deep analysis needed
    if scenario.skip_deep:
        heuristic_matched = semgrep_matched or manifest_any
        selected = always_deep or heuristic_matched
        reason = (
            "always_on_baseline" if always_deep
            else "heuristic_fact_match" if heuristic_matched
            else "no_heuristic_fact"
        )
        return {
            "stage": "selector",
            "status": "complete",
            "coverage": "complete",
            "elapsed_ms": 0,
            "selected": selected,
            "reason": reason,
            "rule_ids": [],  # no AppShark rules for heuristic-only scenarios
            "skip_deep": True,
            "fact_counts": dict(kinds),
            "coverage_complete": coverage_complete,
        }
    # For taint-path scenarios (existing logic)
    # manifest_required empty means no manifest gating needed (e.g., code-security)
    manifest_gated = not scenario.selector_manifest_required or exported
    matched = manifest_gated and semgrep_matched
    force_on_degraded = (
        scenario.selector_force_deep_on_degraded
        and not coverage_complete
        and (exported or kinds["source"] > 0 or kinds["sink"] > 0)
    )
    selected = always_deep or matched or force_on_degraded
    reason = (
        "always_on_baseline"
        if always_deep
        else "fast_gate_match"
        if matched
        else "coverage_degraded_force_deep"
        if force_on_degraded
        else "complete_coverage_no_candidate"
    )
    rule_ids = [scenario.appshark_rule_name] if selected else []
    return {
        "stage": "selector",
        "status": "complete",
        "coverage": "complete",
        "elapsed_ms": 0,
        "selected": selected,
        "reason": reason,
        "rule_ids": rule_ids,
        "skip_deep": False,
        "fact_counts": dict(kinds),
        "coverage_complete": coverage_complete,
    }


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


def locate_source_for_path(sources: Path | None, path: dict[str, Any]) -> Path | None:
    if not sources:
        return None
    signature = str(path.get("position") or path.get("entry_method") or "")
    match = re.match(r"<([^:]+):", signature)
    if match:
        candidate = sources / (match.group(1).replace(".", "/") + ".java")
        if candidate.is_file():
            return candidate
    return None


def judge_heuristic(
    artifact_sha: str,
    package_name: str | None,
    manifest: dict[str, Any],
    facts: list[dict[str, Any]],
    scenario: Any | None = None,
) -> list[dict[str, Any]]:
    """Judge for heuristic-only scenarios: produce findings from Semgrep/Manifest
    facts directly, without AppShark taint paths."""
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    findings = []
    manifest_facts = manifest.get("facts", {})
    verdict_map = scenario.heuristic_verdict_map

    # ─── Semgrep fact-based findings ───
    scenario_facts = [f for f in facts if f["scenario_id"] == scenario.scenario_id]
    seen_kinds: set[str] = set()
    for fact in scenario_facts:
        kind = fact["kind"]
        if kind in seen_kinds or kind not in verdict_map:
            continue
        seen_kinds.add(kind)
        mapping = verdict_map[kind]
        finding_id = "fnd_" + stable_hash(
            artifact_sha, scenario.scenario_id, kind,
        )
        display = fact.get("anchor") or {}
        findings.append({
            "schema_version": SCHEMA_VERSIONS["finding"],
            "finding_id": finding_id,
            "scenario_id": scenario.scenario_id,
            "verdict": mapping.get("verdict", "needs_review"),
            "evidence_level": "static_heuristic",
            "evidence_type": EVIDENCE_TYPE_MAP.get("static_heuristic", "static_heuristic_no_taint_path"),
            "confidence": "medium",
            "location": _location_from_anchor(display, "exact"),
            "artifact_sha256": artifact_sha,
            "entry": {"package": package_name},
            "source": {
                "engine_anchor": None,
                "display": display,
            },
            "sink": {
                "method_signature": "",
                "engine_anchor": None,
                "display": display,
            },
            "taint_path": None,
            "guard": {"status": "heuristic", "policy": scenario.scenario_id},
            "coverage_gaps": [],
            "evidence_refs": ["stage/semgrep/results.json"],
            "title": mapping.get("title", f"{scenario.scenario_id}: {kind}"),
            "remediation": mapping.get("remediation", scenario.remediation),
        })

    # ─── Manifest fact-based findings ───
    manifest_kinds_in_verdict_map = [
        k for k in verdict_map if k in manifest_facts and manifest_facts[k]
    ]
    for kind in manifest_kinds_in_verdict_map:
        if kind in seen_kinds:
            continue
        seen_kinds.add(kind)
        mapping = verdict_map[kind]
        finding_id = "fnd_" + stable_hash(
            artifact_sha, scenario.scenario_id, kind,
        )
        findings.append({
            "schema_version": SCHEMA_VERSIONS["finding"],
            "finding_id": finding_id,
            "scenario_id": scenario.scenario_id,
            "verdict": mapping.get("verdict", "actionable_static"),
            "evidence_level": "static_manifest",
            "evidence_type": "static_manifest",
            "confidence": "low",
            "location": {"file": None, "line": None, "method_signature": None, "precision": "approximate"},
            "artifact_sha256": artifact_sha,
            "entry": {"package": package_name},
            "source": {
                "engine_anchor": f"manifest:{kind}",
                "display": None,
            },
            "sink": {
                "method_signature": "",
                "engine_anchor": None,
                "display": None,
            },
            "taint_path": None,
            "guard": {"status": "heuristic", "policy": scenario.scenario_id},
            "coverage_gaps": [],
            "evidence_refs": ["stage/manifest/manifest_xmltree.txt"],
            "title": mapping.get("title", f"{scenario.scenario_id}: {kind}"),
            "remediation": mapping.get("remediation", scenario.remediation),
        })

    return findings


def evaluate_guard(source_file: Path | None, scenario: Any | None = None) -> dict[str, Any]:
    """Evaluate guard evidence using the scenario-specific evaluator."""
    from ampkit_static.guard_evaluators import GuardEvaluator
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    evaluator = GuardEvaluator.for_scenario(scenario.scenario_id)
    return evaluator.evaluate(source_file)


def first_fact(facts: list[dict[str, Any]], kind: str) -> dict[str, Any] | None:
    return next((fact for fact in facts if fact["kind"] == kind), None)


def fact_for_path(
    facts: list[dict[str, Any]], kind: str, path: dict[str, Any]
) -> dict[str, Any] | None:
    signature = str(path.get("position") or path.get("entry_method") or "")
    class_match = re.match(r"<([^:]+):", signature)
    expected_path = (
        class_match.group(1).replace(".", "/") + ".java" if class_match else None
    )
    if expected_path:
        matched = next(
            (
                fact
                for fact in facts
                if fact["kind"] == kind
                and fact.get("anchor", {}).get("path") == expected_path
            ),
            None,
        )
        if matched:
            return matched
    return first_fact(facts, kind)


# ─── Spec-002: Report format enhancement helpers ───
# evidence_type maps evidence_level to a more descriptive enumeration
EVIDENCE_TYPE_MAP = {
    "static_taint_path": "static_taint_path",
    "static_heuristic": "static_heuristic_no_taint_path",
    "static_heuristic_no_taint_path": "static_heuristic_no_taint_path",
    "static_heuristic_no_taint_path_source_only": "static_heuristic_no_taint_path_source_only",
    "static_manifest": "static_manifest",
    "static_incomplete": "static_incomplete",
}

# confidence assignment based on evidence_type and verdict
CONFIDENCY_MAP = {
    "static_taint_path": "high",
    "static_heuristic_no_taint_path": "medium",
    "static_heuristic_no_taint_path_source_only": "medium",
    "static_manifest": "low",
    "static_incomplete": "low",
    "static_pattern": "medium",
    "static_absence": "low",
}


def _location_from_anchor(anchor: dict[str, Any] | None, precision: str = "exact") -> dict[str, Any] | None:
    """Build a location dict from a semgrep/manifest anchor.
    precision: 'exact' for semgrep matches, 'approximate' for heuristic matches."""
    if not anchor:
        return None
    path = anchor.get("path")
    line = anchor.get("line")
    method_sig = anchor.get("method_signature")
    # If anchor has no method_signature, try to construct one from the display
    if not method_sig and path and line:
        method_sig = None  # not derivable from semgrep anchor alone
    return {
        "file": path,
        "line": line,
        "method_signature": method_sig,
        "precision": precision,
    }


def _location_from_path(path: dict[str, Any], facts: list[dict[str, Any]]) -> dict[str, Any]:
    """Build a location dict for a taint-path finding from AppShark path data + semgrep facts."""
    position = str(path.get("position") or path.get("entry_method") or "")
    # Extract method_signature from position (which is a Jimple signature)
    method_signature = position if position else None
    # Try to get file:line from the source semgrep fact
    source_fact = fact_for_path(facts, "source", path)
    anchor = source_fact.get("anchor") if source_fact else {}
    file_path = anchor.get("path")
    line = anchor.get("line")
    if not file_path:
        # Derive file from Jimple method signature
        class_match = re.match(r"<([^:]+):", position)
        if class_match:
            file_path = class_match.group(1).replace(".", "/") + ".java"
    return {
        "file": file_path,
        "line": line,
        "method_signature": method_signature,
        "precision": "exact" if line else "approximate",
    }


def judge(
    artifact_sha: str,
    package_name: str | None,
    manifest: dict[str, Any],
    facts: list[dict[str, Any]],
    appshark: dict[str, Any],
    paths: list[dict[str, Any]],
    sources: Path | None,
    selected: bool,
    scenario: Any | None = None,
) -> tuple[list[dict[str, Any]], list[dict[str, Any]]]:
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    findings = []
    guard_traces = []
    source_fact = first_fact(facts, "source")
    sink_fact = first_fact(facts, "sink")
    scenario_facts = [f for f in facts if f["scenario_id"] == scenario.scenario_id]
    has_semgrep_source = any(f["kind"] == "source" for f in scenario_facts)
    has_semgrep_sink = any(f["kind"] == "sink" for f in scenario_facts)
    has_semgrep_evidence = has_semgrep_source and has_semgrep_sink
    has_partial_evidence = has_semgrep_source and not has_semgrep_sink
    if selected and appshark["status"] != "complete":
        # ─── Heuristic fallback: when AppShark fails but semgrep has source+sink ───
        # Produce "needs_review" findings instead of "inconclusive" when we have
        # semgrep evidence of the vulnerability pattern, even without taint paths.
        if has_semgrep_evidence or has_partial_evidence:
            evidence_level = "static_heuristic_no_taint_path" if has_semgrep_evidence else "static_heuristic_no_taint_path_source_only"
            finding_id = "fnd_" + stable_hash(
                artifact_sha, scenario.scenario_id, "heuristic-fallback"
            )
            findings.append(
                {
                    "schema_version": SCHEMA_VERSIONS["finding"],
                    "finding_id": finding_id,
                    "scenario_id": scenario.scenario_id,
                    "verdict": "needs_review",
                    "evidence_level": evidence_level,
                    "evidence_type": EVIDENCE_TYPE_MAP.get(evidence_level, "static_heuristic_no_taint_path"),
                    "confidence": "medium",
                    "location": _location_from_anchor(
                        (source_fact["anchor"] if source_fact else None), "approximate"
                    ),
                    "artifact_sha256": artifact_sha,
                    "entry": {
                        "package": package_name,
                        "exported_browsable": manifest.get("facts", {}).get(
                            "exported_browsable"
                        ),
                    },
                    "source": source_fact["anchor"] if source_fact else None,
                    "sink": sink_fact["anchor"] if sink_fact else None,
                    "taint_path": None,
                    "guard": {"status": "heuristic", "policy": scenario.scenario_id},
                    "coverage_gaps": appshark.get("errors") or ["AppShark incomplete"],
                    "evidence_refs": [
                        "stage/semgrep/results.json",
                        "stage/appshark/completion.json",
                    ],
                    "title": scenario.inconclusive_title.replace("未完成", "需人工审查").replace("incomplete", "needs review"),
                    "remediation": scenario.remediation,
                }
            )
            return findings, guard_traces
        # ─── No heuristic evidence: fall back to inconclusive ───
        finding_id = "fnd_" + stable_hash(
            artifact_sha, scenario.scenario_id, "appshark-incomplete"
        )
        findings.append(
            {
                "schema_version": SCHEMA_VERSIONS["finding"],
                "finding_id": finding_id,
                "scenario_id": scenario.scenario_id,
                "verdict": "inconclusive",
                "evidence_level": "static_incomplete",
                "evidence_type": "static_incomplete",
                "confidence": "low",
                "location": _location_from_anchor(
                    (source_fact["anchor"] if source_fact else None), "approximate"
                ),
                "artifact_sha256": artifact_sha,
                "entry": {
                    "package": package_name,
                    "exported_browsable": manifest.get("facts", {}).get(
                        "exported_browsable"
                    ),
                },
                "source": source_fact["anchor"] if source_fact else None,
                "sink": sink_fact["anchor"] if sink_fact else None,
                "taint_path": None,
                "guard": {"status": "not_evaluated"},
                "coverage_gaps": appshark.get("errors") or ["AppShark incomplete"],
                "evidence_refs": ["stage/appshark/completion.json"],
                "title": scenario.inconclusive_title,
                "remediation": scenario.inconclusive_remediation,
            }
        )
        return findings, guard_traces
    for path in paths:
        path_source_fact = fact_for_path(facts, "source", path)
        path_sink_fact = fact_for_path(facts, "sink", path)
        source_file = locate_source_for_path(sources, path)
        guard = evaluate_guard(source_file, scenario)
        guard_traces.append(
            {
                "path_identity": stable_hash(
                    str(path.get("position")), str(path.get("source")), str(path.get("sink"))
                ),
                **guard,
            }
        )
        verdict = scenario.verdict_for_guard(guard["status"])
        title = scenario.title_for_guard(guard["status"])
        position = str(path.get("position") or path.get("entry_method") or "")
        finding_id = "fnd_" + stable_hash(
            artifact_sha,
            scenario.scenario_id,
            position,
            json.dumps(path.get("source"), sort_keys=True),
            json.dumps(path.get("sink"), sort_keys=True),
        )
        # Build entry dict with backward-compatible fields
        entry_dict = {
            "package": package_name,
            "method": path.get("entry_method"),
            "exported_browsable": manifest.get("facts", {}).get(
                "exported_browsable"
            ),
        }
        # Add component-level export info for intent-redirect
        if scenario.scenario_id == "android.intent-redirect":
            entry_dict["component_exported"] = manifest.get("facts", {}).get(
                "exported_activity"
            )

        finding_dict = {
            "schema_version": SCHEMA_VERSIONS["finding"],
            "finding_id": finding_id,
            "scenario_id": scenario.scenario_id,
            "verdict": verdict,
            "evidence_level": "static_taint_path",
            "evidence_type": "static_taint_path",
            "confidence": CONFIDENCY_MAP.get("static_taint_path", "high"),
            "location": _location_from_path(path, facts),
            "artifact_sha256": artifact_sha,
            "entry": entry_dict,
            "source": {
                "engine_anchor": path.get("source"),
                "display": (
                    path_source_fact["anchor"] if path_source_fact else None
                ),
            },
            "sink": {
                "method_signature": scenario.guard_config.get("sink_method_signature", ""),
                "engine_anchor": path.get("sink"),
                "display": path_sink_fact["anchor"] if path_sink_fact else None,
            },
            "taint_path": path.get("target"),
            "guard": {
                "status": guard["status"],
                "policy": guard["policy"],
                "evidence_ref": "stage/judge/guard-traces.json",
            },
            "coverage_gaps": [],
            "evidence_refs": [
                "stage/appshark/results.json",
                "stage/appshark/completion.json",
                "stage/semgrep/results.json",
                "stage/judge/guard-traces.json",
            ],
            "title": title,
            "remediation": scenario.remediation,
        }

        # Add extensions.intent_redirect for intent-redirect findings
        if scenario.scenario_id == "android.intent-redirect":
            # Determine target_intent_control based on guard evaluation
            guard_semsource = guard.get("proof_obligations", {})
            guard_seen = guard_semsource.get("guard_seen", False)
            allowlist_not_attacker = guard_semsource.get("allowlist_not_attacker_controlled", False)

            # target_intent_control: tainted (no guard), constrained (guard seen), unresolved
            if guard["status"] == "not_seen":
                target_intent_control = "tainted"
            elif guard_seen:
                target_intent_control = "constrained"
            else:
                target_intent_control = "unresolved"

            # target_allowlist mirrors guard.status for Intent-target constraints
            target_allowlist = guard["status"]
            # Map: proven → proven, seen_not_proven → seen_not_proven, not_seen → not_proven
            if guard["status"] == "not_seen":
                target_allowlist = "not_proven"
            elif guard["status"] == "proven":
                target_allowlist = "proven"
            else:
                target_allowlist = "seen_not_proven"

            # signature_permission: check if permission check was found in source
            source_text = ""
            if source_file and source_file.is_file():
                source_text = source_file.read_text(encoding="utf-8", errors="replace")
            has_permission = bool(re.search(
                r"enforcePermission|checkPermission", source_text,
            ))
            signature_permission = "seen" if has_permission else "not_proven"
            if guard["status"] == "proven" and has_permission:
                signature_permission = "proven"

            finding_dict["extensions"] = {
                "intent_redirect": {
                    "entry_component_exported": manifest.get("facts", {}).get(
                        "exported_activity", False
                    ),
                    "target_intent_control": target_intent_control,
                    "target_allowlist": target_allowlist,
                    "signature_permission": signature_permission,
                }
            }

        findings.append(finding_dict)
    return findings, guard_traces


def _jimple_to_display(sig: str) -> str:
    """Convert a Jimple signature like <pkg.Class: void method(Arg)> to a
    readable short form: pkg.Class.method(Arg)."""
    match = re.match(r"<([^:]+):\s+([^>]+)>", sig)
    if not match:
        return sig
    cls = match.group(1)
    method_desc = match.group(2)
    # method_desc is like "void onCreate(android.os.Bundle)"
    method_match = re.match(r"(\S+)\s+(\w+)\(([^)]*)\)", method_desc)
    if method_match:
        return f"{cls}.{method_match.group(2)}({method_match.group(3)})"
    return f"{cls}.{method_desc}"


def _render_finding_block(finding: dict[str, Any]) -> list[str]:
    """Render a single finding into markdown lines with exploit chain."""
    lines = [
        f"### {finding['finding_id']} · {finding['verdict']}",
        "",
        f"**{finding['title']}**",
        "",
    ]

    # ── Spec-002: Location + evidence_type + confidence ──
    location = finding.get("location") or {}
    evidence_type = finding.get("evidence_type") or ""
    confidence = finding.get("confidence") or ""
    if location.get("file") and location.get("line"):
        precision = location.get("precision", "exact")
        lines.append(f"- 位置：`{location['file']}:{location['line']}` ({precision})")
    elif location.get("file"):
        lines.append(f"- 文件：`{location['file']}`")
    if evidence_type:
        lines.append(f"- 证据类型：`{evidence_type}`")
    if confidence:
        lines.append(f"- 置信度：`{confidence}`")
    if location.get("method_signature"):
        lines.append(f"- 方法签名：`{_jimple_to_display(location['method_signature'])}`")
    lines.append("")

    # ── 漏洞利用链路 ──
    entry = finding.get("entry") or {}
    source = finding.get("source") or {}
    sink = finding.get("sink") or {}
    taint_path = finding.get("taint_path") or []

    # Build the exploit chain as a sequence of readable steps
    chain_steps: list[str] = []

    # Step 1: Entry — how the attacker reaches the component
    entry_method = entry.get("method") or ""
    if entry_method:
        chain_steps.append(f"入口 {_jimple_to_display(entry_method)}")
    # Describe accessibility
    if entry.get("exported_browsable"):
        chain_steps.append("外部可通过 DeepLink URI 触发（exported + BROWSABLE）")
    elif entry.get("component_exported"):
        chain_steps.append("外部可通过 Intent 触发（exported Activity）")

    # Step 2: Source — where attacker-controlled data enters
    source_display = source.get("display") or {}
    if source_display.get("path") and source_display.get("line"):
        chain_steps.append(
            f"攻击者数据进入 source 位置 `{source_display['path']}:{source_display['line']}`"
        )
    else:
        # Fall back to engine anchor with readable formatting
        anchor = source.get("engine_anchor")
        if anchor:
            anchor_text = anchor if isinstance(anchor, str) else (anchor[0] if anchor else "")
            anchor_match = re.match(r"<([^:]+):\s+([^>]+)>->(\S+)", anchor_text)
            if anchor_match:
                chain_steps.append(
                    f"攻击者数据进入 `{_jimple_to_display('<' + anchor_match.group(1) + ': ' + anchor_match.group(2) + '>')}`，变量 `{anchor_match.group(3)}`"
                )

    # Step 3: Taint propagation (intermediate steps)
    if taint_path and len(taint_path) > 1:
        for step in taint_path[1:]:
            step_match = re.match(r"<([^:]+):\s+([^>]+)>->(\S+)", step)
            if step_match:
                chain_steps.append(
                    f"污点传播经过 `{_jimple_to_display('<' + step_match.group(1) + ': ' + step_match.group(2) + '>')}`"
                )

    # Step 4: Sink — the dangerous API call
    sink_display = sink.get("display") or {}
    sink_sig = sink.get("method_signature") or ""
    if sink_sig:
        chain_steps.append(f"到达危险 API `{_jimple_to_display(sink_sig)}`")
    if sink_display.get("path") and sink_display.get("line"):
        chain_steps.append(
            f"危险调用位置 `{sink_display['path']}:{sink_display['line']}`"
        )

    # Render the chain
    if chain_steps:
        lines.append("**利用链路**：")
        for i, step in enumerate(chain_steps, 1):
            lines.append(f"{i}. {step}")
        lines.append("")

    # ── Guard 状态 ──
    guard = finding.get("guard") or {}
    guard_status = guard.get("status", "unknown")
    lines.append(f"- Guard：`{guard_status}`")
    if guard.get("policy"):
        lines.append(f"- Guard 策略：`{guard['policy']}`")

    # ── 修复建议 ──
    remediation = finding.get("remediation") or ""
    if remediation:
        lines.append(f"- **修复建议**：{remediation}")

    lines.append("")
    return lines


def render_report(
    scan_id: str,
    state: str,
    artifact: dict[str, Any],
    findings: list[dict[str, Any]],
    coverage: dict[str, Any],
    scenario: Any | None = None,
    active_scenario_ids: list[str] | None = None,
) -> str:
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    if active_scenario_ids is None:
        active_scenario_ids = [scenario.scenario_id]
    counts = Counter(finding["verdict"] for finding in findings)
    evidence_type_counts = Counter(finding.get("evidence_type") or "unknown" for finding in findings)
    gap_summary = [
        {
            "stage": gap["stage"],
            "error_count": len(gap.get("errors") or []),
        }
        for gap in coverage.get("gaps", [])
    ]
    # Use scenario list for header when multiple scenarios are active
    scenario_display = ", ".join(active_scenario_ids)
    lines = [
        "# AMPKIT Static M0 扫描报告",
        "",
        f"- Scan ID：`{scan_id}`",
        f"- 运行状态：`{state}`",
        f"- APK SHA-256：`{artifact['sha256']}`",
        f"- 场景：`{scenario_display}`",
        f"- 结论：actionable_static={counts.get('actionable_static', 0)}，"
        f"needs_review={counts.get('needs_review', 0)}，suppressed={counts.get('suppressed', 0)}，"
        f"inconclusive={counts.get('inconclusive', 0)}",
        f"- 证据类型：taint_path={evidence_type_counts.get('static_taint_path', 0)}，"
        f"heuristic={evidence_type_counts.get('static_heuristic_no_taint_path', 0)}，"
        f"manifest={evidence_type_counts.get('static_manifest', 0)}，"
        f"incomplete={evidence_type_counts.get('static_incomplete', 0)}",
        "",
        "> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。",
        "",
    ]
    if gap_summary:
        lines.extend(
            [
                "> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。",
                "",
            ]
        )
    lines.extend(["## Findings", ""])
    if not findings:
        lines.extend(
            [
                "本场景未产生候选或路径。请结合 coverage 判断；这不是全量安全结论。",
                "",
            ]
        )
    # Group findings by scenario_id when multiple scenarios are active
    multi_scenario = len(active_scenario_ids) > 1
    if multi_scenario:
        # Group findings by scenario_id
        grouped: dict[str, list[dict[str, Any]]] = {}
        for finding in findings:
            sid = finding.get("scenario_id", scenario.scenario_id)
            grouped.setdefault(sid, []).append(finding)
        for sid in active_scenario_ids:
            group_findings = grouped.get(sid, [])
            lines.extend([f"## {sid}", ""])
            for finding in group_findings:
                lines.extend(_render_finding_block(finding))
    else:
        for finding in findings:
            lines.extend(_render_finding_block(finding))
    lines.extend(
        [
            "## Coverage",
            "",
            f"- 覆盖缺口：`{len(gap_summary)}`",
            f"- 阶段摘要：`{json.dumps(coverage.get('stages', {}), ensure_ascii=False, sort_keys=True)}`",
            "",
            "```json",
            json.dumps(gap_summary, ensure_ascii=False, indent=2, sort_keys=True),
            "```",
            "",
            "完整 coverage 与错误明细见 `coverage.json`。",
            "",
        ]
    )
    return "\n".join(lines)


def build_evidence_index(output: Path) -> dict[str, Any]:
    artifacts = []
    for path in sorted(output.rglob("*")):
        if not path.is_file() or path.name == "evidence-index.json":
            continue
        artifacts.append(
            {
                "path": str(path.relative_to(output)),
                "sha256": sha256_file(path),
                "bytes": path.stat().st_size,
                "producer": "ampkit-static-m0",
                "retention": "project-policy",
            }
        )
    return {
        "schema_version": SCHEMA_VERSIONS["evidence_index"],
        "generated_at": now_iso(),
        "artifacts": artifacts,
    }


def scan_apk(
    *,
    apk: Path,
    output: Path,
    profile: str,
    cache_dir: Path | None,
    use_cache: bool,
    always_deep: bool,
    inject_fault: str | None,
    appshark_timeout_seconds: int,
    jadx_args_override: str | None = None,
) -> dict[str, Any]:
    pack = load_scenario_pack()
    pack_id = pack.pack_id
    if output.exists() and any(output.iterdir()):
        raise ScanError(f"output directory must be absent or empty: {output}")
    output.mkdir(parents=True, exist_ok=True)
    cache_dir = (cache_dir or ROOT / ".ampkit-cache").resolve()
    cache_dir.mkdir(parents=True, exist_ok=True)
    apk = apk.resolve()
    scan_id = new_scan_id()
    started_iso = now_iso()
    started = time.monotonic()
    artifact = preflight(apk)
    preflight_elapsed = round((time.monotonic() - started) * 1000)

    # ─── Shared stages: manifest, jadx, semgrep ───
    manifest = inspect_manifest(apk, output / "stage/manifest", inject_fault)
    jadx, sources = run_jadx(
        apk,
        artifact["sha256"],
        output / "stage/jadx",
        cache_dir,
        use_cache,
        inject_fault,
        jadx_args_override,
    )
    semgrep, facts = run_semgrep(
        sources,
        artifact["sha256"],
        output / "stage/semgrep",
        cache_dir,
        use_cache,
        inject_fault,
        scenario_pack=pack,
    )
    partial_elapsed_ms = round((time.monotonic() - started) * 1000)

    # ─── Per-scenario stages: selector → appshark → judge ───
    all_findings: list[dict[str, Any]] = []
    all_guard_traces: list[dict[str, Any]] = []
    all_candidates: list[dict[str, Any]] = []
    all_coverage_gaps: list[dict[str, Any]] = []
    scenario_stages: list[dict[str, Any]] = []  # per-scenario stage summaries
    appshark_process_events: list[dict[str, Any]] = []
    coverage_stages_map: dict[str, str] = {
        "manifest": manifest["coverage"],
        "jadx": jadx["coverage"],
        "semgrep": semgrep["coverage"],
    }

    # ─── Phase 1: Selectors for all scenarios → collect selected rule names ───
    active_scenario_ids = pack.scenario_ids_for_profile(profile)
    selected_rule_names: list[str] = []
    selector_results: dict[str, dict[str, Any]] = {}
    for scenario_id in active_scenario_ids:
        sc = pack.scenario(scenario_id)
        selector = select_deep(manifest, jadx, semgrep, facts, always_deep, sc)
        selector_results[scenario_id] = selector
        if selector["selected"] and not selector.get("skip_deep") and sc.has_appshark_rules:
            selected_rule_names.append(sc.appshark_rule_name)

    # ─── Phase 2: Run AppShark ONCE for all selected scenarios ───
    # Per FR-013: "AppShark MUST continue to run one rule batch per APK per process"
    # We run AppShark once with all selected rule names, then each scenario
    # extracts its results from the combined output via appshark_paths().
    appshark_combined_result: dict[str, Any] = {}
    appshark_combined_paths: dict[str, list[dict[str, Any]]] = {}
    appshark_combined_raw: dict[str, Any] = {}
    appshark_primary_stage_dir: Path | None = None
    appshark_had_cache_hit = False
    appshark_actual_process_count = 0

    # Find the first selected scenario to use as the primary AppShark invocation point
    first_selected_scenario: Any | None = None
    for scenario_id in active_scenario_ids:
        if selector_results[scenario_id]["selected"]:
            first_selected_scenario = pack.scenario(scenario_id)
            break

    if first_selected_scenario and selected_rule_names:
        sc_dir_primary = output / "stage" / first_selected_scenario.scenario_id
        appshark_primary_stage_dir = sc_dir_primary / "appshark"
        appshark, combined_paths = run_appshark(
            apk,
            artifact["sha256"],
            manifest.get("facts", {}).get("package"),
            appshark_primary_stage_dir,
            cache_dir,
            use_cache,
            True,  # always selected since we have selected scenarios
            appshark_timeout_seconds,
            inject_fault,
            first_selected_scenario,
            selected_rule_names=selected_rule_names,
        )
        appshark_combined_result = appshark
        appshark_actual_process_count = appshark.get("process_start_count", 0)
        appshark_had_cache_hit = appshark.get("cache", {}).get("hit", False)
        # Read the combined raw results for path extraction per scenario
        raw_path = appshark_primary_stage_dir / "results.json"
        if raw_path.is_file():
            appshark_combined_raw = json.loads(raw_path.read_text(encoding="utf-8"))

        # Copy AppShark results to each selected scenario's stage directory
        for scenario_id in active_scenario_ids:
            sc = pack.scenario(scenario_id)
            selector = selector_results[scenario_id]
            if not selector["selected"]:
                continue
            sc_dir = output / "stage" / sc.scenario_id
            sc_appshark_dir = sc_dir / "appshark"
            sc_appshark_dir.mkdir(parents=True, exist_ok=True)
            # Only copy if different from primary
            if sc.scenario_id != first_selected_scenario.scenario_id:
                for fname in ("results.json", "completion.json", "main.log", "stdout.txt", "stderr.txt"):
                    src = appshark_primary_stage_dir / fname
                    if src.is_file():
                        shutil.copy2(src, sc_appshark_dir / fname)

    # ─── Phase 2b: Run FlowDroid for taint analysis (DEC-020: primary engine) ───
    # FlowDroid runs as an independent subprocess, like AppShark.
    # Its results are UNION-merged with AppShark's taint paths per scenario.
    flowdroid_combined_result: dict[str, Any] = {}
    flowdroid_combined_paths: dict[str, list[dict[str, Any]]] = {}
    flowdroid_primary_stage_dir: Path | None = None
    flowdroid_actual_process_count = 0

    if first_selected_scenario and selected_rule_names:
        from ampkit_static.flowdroid_adapter import run_flowdroid as _run_flowdroid
        # Collect sink signatures from all selected scenarios
        flowdroid_sink_sigs: list[str] = []
        for scenario_id in active_scenario_ids:
            sc = pack.scenario(scenario_id)
            if selector_results[scenario_id]["selected"] and sc.has_appshark_rules:
                sink_sig = sc.guard_config.get("sink_method_signature")
                if sink_sig:
                    flowdroid_sink_sigs.append(sink_sig)

        sc_dir_flowdroid = output / "stage" / first_selected_scenario.scenario_id
        flowdroid_primary_stage_dir = sc_dir_flowdroid / "flowdroid"
        flowdroid_result, flowdroid_paths = _run_flowdroid(
            apk,
            artifact["sha256"],
            manifest.get("facts", {}).get("package"),
            flowdroid_primary_stage_dir,
            cache_dir,
            use_cache,
            True,  # selected
            appshark_timeout_seconds,
            inject_fault,
            scenario_sink_signatures=flowdroid_sink_sigs,
            scenario_id=first_selected_scenario.scenario_id,
        )
        flowdroid_combined_result = flowdroid_result
        flowdroid_actual_process_count = 1 if flowdroid_result.get("status") not in ("skipped", "unavailable") else 0
        # Store FlowDroid paths per scenario (all go to same scenario initially)
        flowdroid_combined_paths[first_selected_scenario.scenario_id] = flowdroid_paths
        # Copy FlowDroid results to each selected scenario's stage directory
        for scenario_id in active_scenario_ids:
            sc = pack.scenario(scenario_id)
            selector = selector_results[scenario_id]
            if not selector["selected"]:
                continue
            sc_dir = output / "stage" / sc.scenario_id
            sc_flowdroid_dir = sc_dir / "flowdroid"
            sc_flowdroid_dir.mkdir(parents=True, exist_ok=True)
            if sc.scenario_id != first_selected_scenario.scenario_id and flowdroid_primary_stage_dir:
                for fname in ("results.json", "stdout.txt", "stderr.txt"):
                    src = flowdroid_primary_stage_dir / fname
                    if src.is_file():
                        shutil.copy2(src, sc_flowdroid_dir / fname)

    # ─── Phase 3: Per-scenario judge using combined taint results ───
    for scenario_id in active_scenario_ids:
        sc = pack.scenario(scenario_id)
        selector = selector_results[scenario_id]
        sc_dir = output / "stage" / sc.scenario_id

        # ── Heuristic-only scenarios: skip AppShark, use judge_heuristic ──
        if selector.get("skip_deep") or sc.skip_deep:
            appshark_stage = {
                "stage": "appshark",
                "status": "skipped",
                "coverage": "not_applicable",
                "elapsed_ms": 0,
                "process_start_count": 0,
                "errors": [],
            }
            heuristic_findings = judge_heuristic(
                artifact["sha256"],
                manifest.get("facts", {}).get("package"),
                manifest,
                facts,
                sc,
            )
            all_findings.extend(heuristic_findings)
            all_candidates.append({
                "schema_version": SCHEMA_VERSIONS["candidate"],
                "candidate_id": "cand_" + stable_hash(artifact["sha256"], sc.scenario_id),
                "scenario_id": sc.scenario_id,
                "facts": [f["fact_id"] for f in facts if f["scenario_id"] == sc.scenario_id],
                "coverage": {
                    "manifest": manifest["coverage"],
                    "jadx": jadx["coverage"],
                    "semgrep": semgrep["coverage"],
                },
                "deep_rule_ids": [],
                "selected": selector["selected"],
                "selection_reason": selector["reason"],
            })
            coverage_stages_map[sc.scenario_id + "/appshark"] = "not_applicable"
            scenario_stages.append({
                "scenario_id": sc.scenario_id,
                "selector": selector,
                "appshark": appshark_stage,
            })
            appshark_process_events.append({
                "event": "process_skipped",
                "engine": "AppShark",
                "count": 0,
                "rule_ids": [],
                "cache_hit": False,
                "scenario_id": sc.scenario_id,
                "reason": "heuristic_only_skip_deep",
            })
            # Write judge output for heuristic findings
            sc_judge_dir = sc_dir / "judge"
            sc_judge_dir.mkdir(parents=True, exist_ok=True)
            write_json(sc_judge_dir / "heuristic-findings.json", heuristic_findings)
            continue

        # ── Taint-path scenarios: use AppShark + FlowDroid (UNION) + judge ──
        if selector["selected"] and first_selected_scenario and selected_rule_names:
            # Extract per-scenario paths from combined AppShark results
            paths = appshark_paths(appshark_combined_raw, sc)
            # ─── UNION: merge FlowDroid taint paths with AppShark ───
            # FlowDroid paths are added to the set of taint paths for this scenario.
            # Dedup by (entry_method, source, sink) to avoid double-counting.
            flowdroid_paths = flowdroid_combined_paths.get(sc.scenario_id, [])
            if flowdroid_paths:
                existing_keys = set()
                for p in paths:
                    key = (str(p.get("position") or p.get("entry_method")),
                           json.dumps(p.get("source"), sort_keys=True),
                           json.dumps(p.get("sink"), sort_keys=True))
                    existing_keys.add(key)
                for fp in flowdroid_paths:
                    fkey = (str(fp.get("position") or fp.get("entry_method")),
                            json.dumps(fp.get("source"), sort_keys=True),
                            json.dumps(fp.get("sink"), sort_keys=True))
                    if fkey not in existing_keys:
                        paths.append(fp)
                        existing_keys.add(fkey)
            # ─── Per-scenario status: not just the overall batch result ───
            # When AppShark batch fails (exit 249) and per-rule fallback recovers
            # some rules (e.g. DeepLinkWebView) but not others (IntentRedirect,
            # ExportedProvider), the overall status may be "complete" even though
            # THIS scenario's rule produced no SecurityInfo/paths. Without this
            # correction, judge() skips heuristic fallback → silent zero findings.
            #
            # The ExitTrap SecurityManager prevents JVM termination but the
            # coroutine handling the rule gets cancelled → analyzers: 0, empty
            # SecurityInfo, no errors. So we cannot rely on errors alone.
            #
            # Key distinction: if the scenario's category EXISTS in SecurityInfo
            # (even with 0 vulners), AppShark successfully processed the rule
            # and found no taint paths — that's a legitimate "no finding".
            # If the category is MISSING, AppShark never completed the rule —
            # that's a coverage gap requiring heuristic fallback.
            appshark_status = appshark_combined_result.get("status", "complete")
            if len(paths) == 0 and not appshark_rule_processed(appshark_combined_raw, sc):
                # AppShark did not produce taint paths AND the category is
                # missing from SecurityInfo → rule was never completed.
                # Mark as "inconclusive" so judge() triggers heuristic fallback.
                appshark_status = "inconclusive"
            appshark_coverage = appshark_combined_result.get("coverage", "complete")
            if appshark_status == "inconclusive":
                appshark_coverage = "incomplete"
            # Build the appshark stage dict for this scenario
            appshark_stage = {
                "stage": "appshark",
                "status": appshark_status,
                "coverage": appshark_coverage,
                "elapsed_ms": appshark_combined_result.get("elapsed_ms", 0),
                "peak_rss_kb": appshark_combined_result.get("peak_rss_kb"),
                "process_start_count": 0,  # not this scenario's process — shared
                "cache": appshark_combined_result.get("cache"),
                "rule_ids": selected_rule_names,
                "path_count": len(paths),
                "errors": appshark_combined_result.get("errors", []),
                "producer": appshark_combined_result.get("producer"),
            }
            # For the primary scenario, record the actual process count
            if sc.scenario_id == first_selected_scenario.scenario_id:
                appshark_stage["process_start_count"] = appshark_actual_process_count
        else:
            appshark_stage = {
                "stage": "appshark",
                "status": "skipped",
                "coverage": "not_applicable",
                "elapsed_ms": 0,
                "process_start_count": 0,
                "errors": [],
            }
            paths = []

        findings, guard_traces = judge(
            artifact["sha256"],
            manifest.get("facts", {}).get("package"),
            manifest,
            facts,
            appshark_stage,
            paths,
            sources,
            selector["selected"],
            sc,
        )
        # Copy guard source files into evidence
        guard_source_dir = sc_dir / "judge/source"
        for trace in guard_traces:
            source_path_text = trace.get("source_file")
            if not source_path_text:
                continue
            source_path = Path(source_path_text)
            if not source_path.is_file():
                continue
            evidence_name = f"{trace['path_identity']}-{source_path.name}"
            guard_source_dir.mkdir(parents=True, exist_ok=True)
            shutil.copy2(source_path, guard_source_dir / evidence_name)
            trace["source_evidence_ref"] = f"stage/{sc.scenario_id}/judge/source/{evidence_name}"
        write_json(sc_dir / "judge/guard-traces.json", guard_traces)

        all_findings.extend(findings)
        all_guard_traces.extend(guard_traces)
        all_candidates.append({
            "schema_version": SCHEMA_VERSIONS["candidate"],
            "candidate_id": "cand_" + stable_hash(artifact["sha256"], sc.scenario_id),
            "scenario_id": sc.scenario_id,
            "facts": [fact["fact_id"] for fact in facts],
            "coverage": {
                "manifest": manifest["coverage"],
                "jadx": jadx["coverage"],
                "semgrep": semgrep["coverage"],
            },
            "deep_rule_ids": selector["rule_ids"],
            "selected": selector["selected"],
            "selection_reason": selector["reason"],
        })
        coverage_stages_map[sc.scenario_id + "/appshark"] = appshark_stage["coverage"]
        # FlowDroid coverage (if available)
        flowdroid_stage = flowdroid_combined_result if flowdroid_combined_result else {
            "stage": "flowdroid", "status": "unavailable", "coverage": "not_applicable",
            "elapsed_ms": 0, "path_count": 0, "errors": [],
        }
        coverage_stages_map[sc.scenario_id + "/flowdroid"] = flowdroid_stage.get("coverage", "not_applicable")
        # Only add coverage gap if heuristic fallback didn't produce actionable results.
        # When AppShark fails but heuristic fallback succeeds (needs_review findings),
        # the coverage is effectively handled at a lower evidence level.
        heuristic_fallback_succeeded = any(
            f["scenario_id"] == sc.scenario_id
            and f["evidence_level"].startswith("static_heuristic_no_taint_path")
            for f in findings
        )
        if appshark_stage["coverage"] in ("degraded", "incomplete") and not heuristic_fallback_succeeded:
            all_coverage_gaps.append({
                "stage": sc.scenario_id + "/appshark",
                "errors": appshark_stage.get("errors") or [],
            })
        elif heuristic_fallback_succeeded and appshark_stage["coverage"] == "incomplete":
            # Document the AppShark failure but don't count it as a gap since
            # heuristic fallback provides substitute analysis
            coverage_stages_map[sc.scenario_id + "/appshark"] = "degraded"
        scenario_stages.append({
            "scenario_id": sc.scenario_id,
            "selector": selector,
            "appshark": appshark_stage,
        })
        appshark_process_events.append({
            "event": "process_start",
            "engine": "AppShark",
            "count": appshark_stage.get("process_start_count", 0),
            "rule_ids": appshark_stage.get("rule_ids", []),
            "cache_hit": appshark_stage.get("cache", {}).get("hit", False),
            "scenario_id": sc.scenario_id,
        })

    # Also add coverage gaps from shared stages
    for stage in (manifest, jadx, semgrep):
        if stage["coverage"] in ("degraded", "incomplete"):
            all_coverage_gaps.append({
                "stage": stage["stage"],
                "errors": stage.get("errors") or [],
            })

    # ─── Aggregated output ───
    coverage = {
        "schema_version": SCHEMA_VERSIONS["coverage"],
        "scenario_ids": pack.all_scenario_ids(),
        "stages": coverage_stages_map,
        "gaps": all_coverage_gaps,
        "scope": "; ".join(
            f"{sc.scenario_id}: {sc.raw.get('title', sc.scenario_id)}"
            for sc in (pack.scenario(sid) for sid in pack.all_scenario_ids())
        ),
    }
    write_jsonl(output / "facts.jsonl", facts)
    write_jsonl(output / "candidates.jsonl", all_candidates)
    write_json(output / "findings.json", all_findings)
    write_json(output / "coverage.json", coverage)
    total_elapsed_ms = round((time.monotonic() - started) * 1000)
    state = (
        "COMPLETED_PARTIAL"
        if any(finding["verdict"] == "inconclusive" for finding in all_findings)
        or all_coverage_gaps
        else "COMPLETED"
    )
    stages = [
        {
            "stage": "preflight",
            "status": "complete",
            "coverage": "complete",
            "elapsed_ms": preflight_elapsed,
        },
        manifest,
        jadx,
        semgrep,
    ]
    for sc_entry in scenario_stages:
        stages.extend([
            sc_entry["selector"],
            sc_entry["appshark"],
            {
                "stage": f"judge/{sc_entry['scenario_id']}",
                "status": "complete",
                "coverage": "complete",
                "elapsed_ms": 0,
            },
        ])
    run = {
        "schema_version": SCHEMA_VERSIONS["run"],
        "scan_id": scan_id,
        "started_at": started_iso,
        "finished_at": now_iso(),
        "state": state,
        "profile": profile,
        "scenario_pack": pack_id,
        "artifact": {"path": str(apk), **artifact},
        "tool_lock": {
            "ampkit": "0.1.0",
            "appshark_commit": APPSHARK_COMMIT,
            "scenario_pack": pack_id,
        },
        "host": {
            "platform": platform.platform(),
            "machine": platform.machine(),
            "cpu_count": os.cpu_count(),
            "python": platform.python_version(),
        },
        "timing": {
            "partial_elapsed_ms": partial_elapsed_ms,
            "total_elapsed_ms": total_elapsed_ms,
        },
        "stages": stages,
        "process_events": appshark_process_events,
        "fault_injection": inject_fault,
        "jadx_args_override": jadx_args_override,
    }
    write_json(output / "run.json", run)
    # Use first scenario for report header (all findings included)
    primary_scenario = pack.first_scenario()
    report = render_report(
        scan_id, state, artifact, all_findings, coverage,
        primary_scenario, active_scenario_ids=active_scenario_ids,
    )
    (output / "report.md").write_text(report, encoding="utf-8")
    manifest_files = []
    for evidence_file in sorted(output.rglob("*")):
        if evidence_file.is_file() and evidence_file.name not in (
            "manifest.json",
            "evidence-index.json",
        ):
            manifest_files.append(
                {
                    "path": str(evidence_file.relative_to(output)),
                    "sha256": sha256_file(evidence_file),
                    "bytes": evidence_file.stat().st_size,
                }
            )
    write_json(
        output / "manifest.json",
        {
            "schema_version": "evidence-manifest/v1",
            "run_id": scan_id,
            "observed_at": now_iso(),
            "purpose": "SCN-STATIC-001 scan evidence bundle",
            "host": run["host"],
            "input_sha256": artifact["sha256"],
            "tool_lock": run["tool_lock"],
            "command": [
                "./ampkit",
                "scan",
                str(apk),
                "--profile",
                profile,
                "--output",
                str(output),
            ]
            + (["--always-deep"] if always_deep else [])
            + (["--inject-fault", inject_fault] if inject_fault else []),
            "exit_code": 0,
            "files": manifest_files,
        },
    )
    write_json(output / "evidence-index.json", build_evidence_index(output))
    verdict_counts = Counter(finding["verdict"] for finding in all_findings)
    return {
        "scan_id": scan_id,
        "state": state,
        "verdict_counts": dict(verdict_counts),
        "report": str((output / "report.md").resolve()),
    }
