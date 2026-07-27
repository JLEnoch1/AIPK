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
    "finding": "finding/v1",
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
    facts = {
        "package": package_match.group(1) if package_match else None,
        "exported_true": "=true" in result["stdout"]
        and "android:exported" in result["stdout"],
        "browsable": "android.intent.category.BROWSABLE" in result["stdout"],
        "view_action": "android.intent.action.VIEW" in result["stdout"],
        "has_intent_filter": "E: intent-filter" in result["stdout"]
        or "intent-filter" in result["stdout"],
        "exported_false_explicit": 'android:exported(0x010100f0)="false"' in result["stdout"]
        or "=false" in result["stdout"] and "android:exported" in result["stdout"],
        "component_name_candidates": [
            name for name in names if not name.startswith("android.")
        ],
    }
    facts["exported_browsable"] = all(
        (facts["exported_true"], facts["browsable"], facts["view_action"])
    )
    # exported_activity: true when android:exported="true" explicitly set,
    # OR when has intent-filter without explicit android:exported="false"
    # (Android implicit-export rule for activities with intent-filters)
    facts["exported_activity"] = facts["exported_true"] or (
        facts["has_intent_filter"] and not facts["exported_false_explicit"]
    )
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
    coverage = "complete" if status == "complete" and warning_count == 0 else "degraded"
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
    prefix_match = re.match(r"ampkit\.android\.([a-z0-9_-]+)\.", check_id)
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
        "--no-gitignore",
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
    parse_errors = raw.get("errors") or []
    status = "complete" if result["exit_code"] == 0 and not parse_errors else "degraded"
    coverage = "complete" if status == "complete" else "degraded"
    facts = normalize_semgrep(raw, artifact_sha)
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
    manifest_facts = manifest.get("facts", {})
    # Check manifest requirements from scenario config
    exported = all(
        manifest_facts.get(req, False)
        for req in scenario.selector_manifest_required
    )
    # Check semgrep requirements from scenario config
    semgrep_matched = all(kinds[k] > 0 for k in scenario.selector_semgrep_required_kinds)
    coverage_complete = (
        manifest.get("coverage") == "complete"
        and jadx.get("coverage") == "complete"
        and semgrep.get("coverage") == "complete"
    )
    matched = exported and semgrep_matched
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
    return {
        "stage": "selector",
        "status": "complete",
        "coverage": "complete",
        "elapsed_ms": 0,
        "selected": selected,
        "reason": reason,
        "rule_ids": [scenario.appshark_rule_name] if selected else [],
        "fact_counts": dict(kinds),
        "coverage_complete": coverage_complete,
    }


def find_appshark() -> tuple[Path | None, Path | None, Path | None]:
    homes = [
        Path(os.environ["APPSHARK_HOME"]).expanduser()
        if os.environ.get("APPSHARK_HOME")
        else None,
        ROOT / ".tools/appshark",
        Path("/tmp/aipk-appshark"),
    ]
    home = next((path.resolve() for path in homes if path and path.is_dir()), None)
    if not home:
        return None, None, None
    jars = sorted((home / "build/libs").glob("AppShark-*-all.jar"))
    jar = jars[-1].resolve() if jars else None
    java = executable(
        [
            os.environ.get("APPSHARK_JAVA", ""),
            "/opt/homebrew/opt/openjdk@11/bin/java",
            "java",
        ]
    )
    return home, jar, java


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
    home, jar, java = find_appshark()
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
    jvm_xmx = "-Xmx8m" if inject_fault == "oom" else "-Xmx4g"
    before_main_mtime = (home / "main").stat().st_mtime_ns if (home / "main").exists() else 0
    result = run_process(
        [str(java), jvm_xmx, "-jar", str(jar), str(config_path)],
        cwd=home,
        timeout_seconds=effective_timeout,
    )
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
    if selected and appshark["status"] != "complete":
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
                "artifact_sha256": artifact_sha,
                "entry": {
                    "package": package_name,
                    "exported_browsable": manifest.get("facts", {}).get(
                        "exported_browsable"
                    ),
                },
                "source": source_fact["anchor"] if source_fact else None,
                "sink": sink_fact["anchor"] if sink_fact else None,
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
                display = (finding.get("sink") or {}).get("display") or {}
                lines.extend(
                    [
                        f"### {finding['finding_id']} · {finding['verdict']}",
                        "",
                        finding["title"],
                        "",
                        f"- 展示位置：`{display.get('path', 'unavailable')}:{display.get('line', '-')}`",
                        f"- Guard：`{finding['guard']['status']}`",
                        f"- 修复：{finding['remediation']}",
                        "",
                    ]
                )
    else:
        for finding in findings:
            display = (finding.get("sink") or {}).get("display") or {}
            lines.extend(
                [
                    f"### {finding['finding_id']} · {finding['verdict']}",
                    "",
                    finding["title"],
                    "",
                    f"- 展示位置：`{display.get('path', 'unavailable')}:{display.get('line', '-')}`",
                    f"- Guard：`{finding['guard']['status']}`",
                    f"- 修复：{finding['remediation']}",
                    "",
                ]
            )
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
        if selector["selected"]:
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

    # ─── Phase 3: Per-scenario judge using combined AppShark results ───
    for scenario_id in active_scenario_ids:
        sc = pack.scenario(scenario_id)
        selector = selector_results[scenario_id]
        sc_dir = output / "stage" / sc.scenario_id

        if selector["selected"] and first_selected_scenario and selected_rule_names:
            # Extract per-scenario paths from combined AppShark results
            paths = appshark_paths(appshark_combined_raw, sc)
            # Build the appshark stage dict for this scenario
            appshark_stage = {
                "stage": "appshark",
                "status": appshark_combined_result.get("status", "complete"),
                "coverage": appshark_combined_result.get("coverage", "complete"),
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
        if appshark_stage["coverage"] in ("degraded", "incomplete"):
            all_coverage_gaps.append({
                "stage": sc.scenario_id + "/appshark",
                "errors": appshark_stage.get("errors") or [],
            })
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
