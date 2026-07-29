"""FlowDroid adapter — runs FlowDroid as an isolated subprocess for taint analysis.

FlowDroid is the primary taint engine (DEC-020), with AppShark(patched) as secondary.
This adapter:
1. Runs FlowDroid as a subprocess (JDK 11+)
2. Passes APK + platform JAR + source/sink definitions
3. Normalizes FlowDroid output to AppShark-compatible format
4. Handles errors/timeout gracefully (never blocks other engines)

Spec-001a: FlowDroid integration (required per DEC-020)
"""

from __future__ import annotations

import json
import os
import re
import shutil
import tempfile
import time
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parent.parent

# ─── FlowDroid source/sink definitions ───

# Android sources (entry points where attacker-controlled data enters)
ANDROID_SOURCES = """\
% Android IPC sources
<android.content.Intent: java.lang.String getStringExtra(java.lang.String)>
<android.content.Intent: java.lang.String[] getStringArrayExtra(java.lang.String)>
<android.content.Intent: android.net.Uri getData()>
<android.content.Intent: android.os.Bundle getExtras()>
<android.os.Bundle: java.lang.String getString(java.lang.String)>
<android.os.Bundle: java.lang.String getString(java.lang.String,java.lang.String)>
<android.net.Uri: java.lang.String toString()>
<android.net.Uri: java.lang.String getScheme()>
<android.net.Uri: java.lang.String getHost()>
<android.net.Uri: java.lang.String getPath()>
<android.net.Uri: java.lang.String getQuery()>
<android.net.Uri$Builder: android.net.Uri$Builder appendQueryParameter(java.lang.String,java.lang.String)>
% HTTP sources
<java.net.URL: java.io.InputStream openStream()>
<java.net.HttpURLConnection: java.io.InputStream getInputStream()>
% Shared preferences
<android.app.Activity: android.content.Intent getIntent()>
% WebView
<android.webkit.WebView: void loadUrl(java.lang.String)>
<android.webkit.WebView: void loadUrl(java.lang.String,java.util.Map)>
<android.webkit.WebView: void loadData(java.lang.String,java.lang.String,java.lang.String)>
<android.webkit.WebView: void loadDataWithBaseURL(java.lang.String,java.lang.String,java.lang.String,java.lang.String,java.lang.String)>
<android.webkit.WebView: void postUrl(java.lang.String,byte[])>
"""

# Android sinks (dangerous API calls where tainted data flows to)
ANDROID_SINKS = """\
% WebView sinks
<android.webkit.WebView: void loadUrl(java.lang.String)>
<android.webkit.WebView: void loadUrl(java.lang.String,java.util.Map)>
<android.webkit.WebView: void loadData(java.lang.String,java.lang.String,java.lang.String)>
<android.webkit.WebView: void loadDataWithBaseURL(java.lang.String,java.lang.String,java.lang.String,java.lang.String,java.lang.String)>
<android.webkit.WebView: void postUrl(java.lang.String,byte[])>
<android.webkit.WebView: void evaluateJavascript(java.lang.String,android.webkit.ValueCallback)>
% Intent sinks
<android.content.Context: void startActivity(android.content.Intent)>
<android.content.Context: void startActivity(android.content.Intent,android.os.Bundle)>
<android.app.Activity: void startActivity(android.content.Intent)>
<android.app.Activity: void startActivityForResult(android.content.Intent,int)>
<android.content.Context: android.content.Intent registerReceiver(android.content.BroadcastReceiver,android.content.IntentFilter)>
<android.content.Context: void sendBroadcast(android.content.Intent)>
<android.content.Context: void sendOrderedBroadcast(android.content.Intent,java.lang.String)>
% Database sinks
<android.database.sqlite.SQLiteDatabase: android.database.Cursor rawQuery(java.lang.String,java.lang.String[])>
<android.database.sqlite.SQLiteDatabase: long insert(java.lang.String,java.lang.String,android.content.ContentValues)>
<android.database.sqlite.SQLiteDatabase: int delete(java.lang.String,java.lang.String,java.lang.String[])>
<android.database.sqlite.SQLiteDatabase: int update(java.lang.String,android.content.ContentValues,java.lang.String,java.lang.String[])>
<android.database.sqlite.SQLiteDatabase: android.database.Cursor query(java.lang.String,java.lang.String[],java.lang.String,java.lang.String[],java.lang.String,java.lang.String,java.lang.String)>
% File sinks
<java.io.FileOutputStream: void <init>(java.lang.String)>
<java.io.FileOutputStream: void <init>(java.io.File)>
<java.io.FileWriter: void <init>(java.lang.String)>
<java.io.FileWriter: void <init>(java.lang.String,boolean)>
% Network sinks
<java.net.URL: void <init>(java.lang.String)>
<java.net.HttpURLConnection: java.io.OutputStream getOutputStream()>
% Logging sinks
<android.util.Log: int i(java.lang.String,java.lang.String)>
<android.util.Log: int d(java.lang.String,java.lang.String)>
<android.util.Log: int e(java.lang.String,java.lang.String)>
<android.util.Log: int w(java.lang.String,java.lang.String)>
<android.util.Log: int v(java.lang.String,java.lang.String)>
% Crypto sinks
<javax.crypto.Cipher: void init(int,java.security.Key)>
% Command execution sinks
<java.lang.Runtime: java.lang.Process exec(java.lang.String)>
<java.lang.Runtime: java.lang.Process exec(java.lang.String[])>
<java.lang.ProcessBuilder: java.lang.Process start()>
"""


def find_flowdroid() -> tuple[Path | None, Path | None, Path | None]:
    """Returns (home, jar, java) for FlowDroid.
    home: FlowDroid installation directory
    jar: soot-infoflow-cmd JAR (or the main JAR with Main-Class)
    java: JDK 11+ path
    """
    homes = [
        Path(os.environ.get("FLOWDROID_HOME", "")).expanduser() if os.environ.get("FLOWDROID_HOME") else None,
        ROOT / ".tools/flowdroid",
        Path("/tmp/aipk-flowdroid"),
    ]
    home = next((path.resolve() for path in homes if path and path.is_dir()), None)
    if not home:
        return None, None, None

    # Find the main JAR — prefer soot-infoflow-cmd (has CLI), fall back to soot-infoflow
    jars = sorted(
        (home / "lib").glob("*.jar") if (home / "lib").is_dir()
        else home.glob("*.jar")
    )
    # Prefer cmd jar
    cmd_jars = [j for j in jars if "cmd" in j.name]
    infoflow_jars = [j for j in jars if "infoflow" in j.name and "android" not in j.name]
    all_jars = cmd_jars + infoflow_jars + list(jars)

    jar = all_jars[0].resolve() if all_jars else None

    java = _find_java()
    return home, jar, java


def _find_java() -> Path | None:
    """Find JDK 11+ for running FlowDroid."""
    candidates = [
        os.environ.get("APPSHARK_JAVA", ""),
        "/opt/homebrew/opt/openjdk@11/bin/java",
        "/opt/homebrew/opt/openjdk@17/bin/java",
        "java",
    ]
    for candidate in candidates:
        if not candidate:
            continue
        path = Path(candidate).expanduser()
        if path.is_file() and os.access(path, os.X_OK):
            return path.resolve()
    # Fallback to shutil.which
    found = shutil.which("java")
    return Path(found).resolve() if found else None


def _build_classpath(home: Path) -> str:
    """Build the Java classpath for FlowDroid, including all JARs."""
    jar_dirs = [home]
    if (home / "lib").is_dir():
        jar_dirs.append(home / "lib")
    jars = []
    for d in jar_dirs:
        jars.extend(str(j) for j in d.glob("*.jar"))
    return ":".join(jars)


def write_source_sink_files(
    stage_dir: Path,
    scenario_sink_signatures: list[str] | None = None,
) -> tuple[Path, Path]:
    """Write FlowDroid source/sink definition files.
    Returns (sources_path, sinks_path)."""
    stage_dir.mkdir(parents=True, exist_ok=True)
    sources_path = stage_dir / "Sources.txt"
    sinks_path = stage_dir / "Sinks.txt"

    sources_content = ANDROID_SOURCES
    sinks_content = ANDROID_SINKS

    # Add scenario-specific sink signatures
    if scenario_sink_signatures:
        for sig in scenario_sink_signatures:
            if sig and sig not in sinks_content:
                sinks_content += f"{sig}\n"

    sources_path.write_text(sources_content, encoding="utf-8")
    sinks_path.write_text(sinks_content, encoding="utf-8")
    return sources_path, sinks_path


def normalize_flowdroid_results(
    raw_results: list[dict[str, Any]],
    artifact_sha: str,
    scenario_id: str,
) -> list[dict[str, Any]]:
    """Normalize FlowDroid taint path results to AppShark-compatible format.
    FlowDroid results are a list of data flow paths, each with source/sink info."""
    paths = []
    for result in raw_results:
        source = result.get("source", {})
        sink = result.get("sink", {})
        source_method = source.get("method", "")
        sink_method = sink.get("method", "")
        # Build path in AppShark-compatible format
        path_steps = []
        for step in result.get("path", []):
            step_method = step.get("method", "")
            step_access_path = step.get("access_path", "")
            if step_method:
                path_steps.append(f"{step_method}->{step_access_path}")

        paths.append({
            "rule_id": f"FlowDroid/{scenario_id}",
            "hash": None,
            "position": source_method,
            "entry_method": source_method,
            "source": [source_method, source.get("access_path", "")],
            "sink": [sink_method, sink.get("access_path", "")],
            "target": path_steps,
            "manifest": {},
            "engine": "FlowDroid",
        })
    return paths


def run_flowdroid(
    apk: Path,
    artifact_sha: str,
    expected_package: str | None,
    stage_dir: Path,
    cache_dir: Path,
    use_cache: bool,
    selected: bool,
    timeout_seconds: int,
    inject_fault: str | None,
    scenario_sink_signatures: list[str] | None = None,
    scenario_id: str = "android.deeplink-webview",
) -> tuple[dict[str, Any], list[dict[str, Any]]]:
    """Run FlowDroid taint analysis on an APK.

    Returns (stage_result, taint_paths) where taint_paths are in
    AppShark-compatible format for downstream judge() processing.
    """
    if not selected:
        return (
            {
                "stage": "flowdroid",
                "status": "skipped",
                "coverage": "not_applicable",
                "elapsed_ms": 0,
                "errors": [],
            },
            [],
        )

    home, jar, java = find_flowdroid()
    if not home or not jar or not java:
        return (
            {
                "stage": "flowdroid",
                "status": "unavailable",
                "coverage": "incomplete",
                "elapsed_ms": 0,
                "errors": ["FlowDroid home/JAR or JDK 11+ unavailable"],
                "producer": {"name": "FlowDroid", "version": "unknown"},
            },
            [],
        )

    # Find Android platform JAR
    appshark_home = ROOT / ".tools/appshark"
    platforms_dir = appshark_home / "config/tools/platforms"
    android_jar = platforms_dir / "android.jar"
    if not android_jar.is_file():
        # Try to find the highest API level
        platform_jars = sorted(platforms_dir.glob("android-*/android.jar"))
        if platform_jars:
            android_jar = platform_jars[-1]
        else:
            return (
                {
                    "stage": "flowdroid",
                    "status": "unavailable",
                    "coverage": "incomplete",
                    "elapsed_ms": 0,
                    "errors": ["Android platform JAR not found"],
                },
                [],
            )

    # Write source/sink files
    sources_path, sinks_path = write_source_sink_files(
        stage_dir, scenario_sink_signatures
    )

    # Build output directory
    output_dir = stage_dir / "output"
    output_dir.mkdir(parents=True, exist_ok=True)

    # Build classpath
    classpath = _build_classpath(home)

    # Build FlowDroid command
    # FlowDroid CLI: soot-infoflow-cmd provides Main class
    # If no cmd jar, use the main infoflow jar with SetupApplication
    main_class = "soot.jimple.infoflow.cmd.MainClass"
    command = [
        str(java),
        "-Xmx4g",
        "-classpath", classpath,
        main_class,
        "-a", str(apk.resolve()),
        "-p", str(android_jar),
        "-s", str(sources_path),
        "-t", str(sinks_path),
        "-o", str(output_dir),
        # FlowDroid configuration per spec
        "--pathagnosticaliasing", "false",
        "--taintanalysisenabled", "true",
        "--mergedexfiles", "true",
        "--analyzeannotations", "false",
        "--timeout", str(timeout_seconds),
        "--sysflow", "false",
        "--staticdispatch", "false",
        "--noexceptions", "false",
        "--implicit", "true",
        "--enablearraysize", "false",
        "--enablereflection", "true",
    ]

    # Run FlowDroid
    from ampkit_static.pipeline import run_process, write_json
    started = time.monotonic()
    effective_timeout = 1 if inject_fault == "flowdroid-timeout" else timeout_seconds
    result = run_process(command, cwd=home, timeout_seconds=effective_timeout)

    # Parse results
    raw_paths: list[dict[str, Any]] = []
    results_file = output_dir / "results.json"
    if results_file.is_file():
        try:
            raw_data = json.loads(results_file.read_text(encoding="utf-8"))
            raw_paths = raw_data if isinstance(raw_data, list) else raw_data.get("results", [])
        except json.JSONDecodeError:
            pass

    # Normalize to AppShark-compatible format
    paths = normalize_flowdroid_results(raw_paths, artifact_sha, scenario_id)

    # Determine completion status
    complete = (
        not result["timed_out"]
        and result["exit_code"] == 0
        and (len(paths) > 0 or results_file.is_file())
    )

    errors = []
    if result["timed_out"]:
        errors.append(f"FlowDroid exceeded {effective_timeout}s timeout")
    if result["exit_code"] != 0 and not result["timed_out"]:
        errors.append(f"FlowDroid exited with code {result['exit_code']}")

    # Write stage output
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "stdout.txt").write_text(result["stdout"], encoding="utf-8")
    (stage_dir / "stderr.txt").write_text(result["stderr"], encoding="utf-8")
    write_json(stage_dir / "results.json", {"paths": raw_paths, "normalized_count": len(paths)})

    return (
        {
            "stage": "flowdroid",
            "status": "complete" if complete else "inconclusive",
            "coverage": "complete" if complete else "incomplete",
            "elapsed_ms": result["elapsed_ms"],
            "peak_rss_kb": result["peak_rss_kb"],
            "cache": {"hit": False},
            "path_count": len(paths),
            "errors": errors,
            "producer": {
                "name": "FlowDroid",
                "version": "2.9.0",
                "jar_sha256": None,
                "jdk": None,
            },
        },
        paths,
    )
