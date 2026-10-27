"""FlowDroid adapter — runs FlowDroid as an isolated subprocess for taint analysis.

FlowDroid is the primary taint engine (DEC-020), with AppShark(patched) as secondary.

Key design decisions (v2.15.1-patched):
  - CHA callgraph as primary strategy for large APKs (RTA is NOT an independent
    fallback — it shares SPARK's PAG and memory footprint, so it OOMs too)
  - Accept a completed CHA zero result. CHA over-approximates the callgraph, so
    retrying with a more precise/slower graph cannot add a missing reachable
    path and can turn a valid negative result into a timeout
  - --nocallbacks option for large APKs to reduce callgraph size
  - --timeout/-dt only constrains taint propagation, NOT callgraph construction;
    the adapter uses an external process-level timeout as watchdog
  - JDK 17 required for FlowDroid 2.15.1 (Soot 4.7.1)
  - -Xmx scales with available memory (default 10g, up to 24g on 16g+ hosts)

Patches applied to FlowDroid 2.15.1 source:
  - IFDSSolver.propagate(): null guard for targetVal before getPathLength()
    (fixes NPE when alias solver callback injects null abstraction)
  - FlowInsensitiveSolver.propagate(): same null guard for targetVal
  - FlowInsensitiveSolver.processExit(): null/empty guard for targets before
    iteration (fixes NPE when computeReturnFlowFunction returns null)
  - gcSolver/IFDSSolver.propagate(): same null guard for targetVal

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

# ─── Callgraph algorithm hierarchy ───
# CHA: fastest, least precise. Works on large APKs where SPARK/RTA OOM.
# RTA: shares SPARK's PAG — NOT an independent fallback for OOM scenarios.
# SPARK: most precise, but OOMs on large APKs (336K+ methods, 6 DEX).
# Algorithms after CHA are retained only for process-failure diagnostics; a
# successful CHA run, including zero paths, is terminal.
CGALGO_HIERARCHY = ["CHA", "RTA", "SPARK"]


# ─── Jimple / Callgraph export for LLM consumption ───


def export_jimple_summary(
    jimple_dir: Path,
    *,
    relevant_classes: set[str] | None = None,
    max_bytes: int = 50_000,
) -> str:
    """Export a compact Jimple IR summary for LLM consumption.

    Reads Jimple files from the --writejimplefiles output directory,
    filters to relevant classes, and produces a compact text summary
    showing method bodies with data-flow information.

    Args:
        jimple_dir: Directory containing exported Jimple files.
        relevant_classes: If set, only include these classes (dot-separated names).
            If None, include all classes.
        max_bytes: Maximum output size in bytes.

    Returns:
        Compact Jimple summary text suitable for LLM prompt.
    """
    if not jimple_dir.is_dir():
        return ""

    jimple_files = sorted(jimple_dir.rglob("*.jimple"))
    if not jimple_files:
        return ""

    lines: list[str] = []
    total_bytes = 0

    for jf in jimple_files:
        # Derive class name from path: com/example/Activity.jimple → com.example.Activity
        rel = jf.relative_to(jimple_dir)
        class_name = str(rel.with_suffix("")).replace("/", ".").replace("\\", ".")

        # Filter: only include relevant classes if specified
        if relevant_classes is not None:
            # Also match inner classes (com.example.Activity$Inner)
            base_class = class_name.split("$")[0]
            if class_name not in relevant_classes and base_class not in relevant_classes:
                continue

        try:
            content = jf.read_text(encoding="utf-8", errors="replace")
        except OSError:
            continue

        # Extract method bodies — Jimple format:
        #   public void onCreate(android.os.Bundle)
        #   {
        #       ...
        #   }
        lines.append(f"Class: {class_name}")

        # Parse method boundaries
        method_name = ""
        method_lines: list[str] = []
        in_method = False
        brace_depth = 0

        for raw_line in content.splitlines():
            stripped = raw_line.strip()

            # Detect method signature line (before opening brace)
            if not in_method and stripped and not stripped.startswith("//") and "(" in stripped and "{" not in stripped and not stripped.startswith("class"):
                # Check if this is a method declaration
                if re.match(r"^\s*(public|private|protected|static|abstract|native|synchronized|\s)*\S+\s+\w+\s*\(", stripped):
                    method_name = stripped.rstrip(" {")
                    method_lines = []
                    in_method = False  # wait for opening brace
                    continue

            # Detect opening brace of method body
            if method_name and not in_method and stripped == "{":
                in_method = True
                brace_depth = 1
                continue

            if in_method:
                brace_depth += stripped.count("{") - stripped.count("}")
                if brace_depth <= 0:
                    # Method ended — emit if non-trivial
                    # Filter to only data-flow-relevant statements
                    filtered = _filter_jimple_body(method_lines)
                    if filtered:
                        lines.append(f"  Method: {method_name}")
                        lines.extend(filtered)
                    method_name = ""
                    method_lines = []
                    in_method = False
                    continue

                # Keep only data-flow-relevant Jimple statements
                method_lines.append(stripped)

        lines.append("")  # blank line between classes

        # Check budget
        current = "\n".join(lines)
        if len(current) > max_bytes:
            lines.append("// ... truncated due to budget")
            break

    result = "\n".join(lines)
    if len(result) > max_bytes:
        result = result[:max_bytes] + "\n// ... truncated"
    return result


def _filter_jimple_body(method_lines: list[str]) -> list[str]:
    """Filter Jimple method body to keep only data-flow-relevant statements.

    Keeps: assignments, invokes, if/goto (control flow), returns, field accesses.
    Drops: identity statements ($r0 := @this), label declarations, catch blocks.
    """
    filtered: list[str] = []
    for line in method_lines:
        if not line:
            continue
        # Skip identity assignments (@this, @parameter0, @caughtexception)
        if ":= @" in line:
            continue
        # Skip label declarations (label0:, label1:)
        if re.match(r"^label\d+:$", line):
            continue
        # Skip catch declarations
        if line.startswith("catch "):
            continue
        # Keep invoke statements (virtualinvoke, staticinvoke, specialinvoke, interfaceinvoke)
        if "invoke" in line:
            filtered.append(f"    {line}")
            continue
        # Keep assignments with invokes
        if "=" in line and "invoke" in line:
            filtered.append(f"    {line}")
            continue
        # Keep if/goto (control flow)
        if line.startswith("if ") or line.startswith("goto "):
            filtered.append(f"    {line}")
            continue
        # Keep assignments with field access (r0.<field>)
        if "=" in line and re.search(r"\.\<", line):
            filtered.append(f"    {line}")
            continue
        # Keep return
        if line.startswith("return") or line.startswith("$") and "= null" in line:
            filtered.append(f"    {line}")
            continue
        # Keep assignments that involve source/sink API calls
        if "=" in line and ("getIntent" in line or "getData" in line or "loadUrl" in line
                            or "startActivity" in line or "getStringExtra" in line
                            or "getQueryParameter" in line or "rawQuery" in line):
            filtered.append(f"    {line}")
            continue
    return filtered


def export_callgraph_summary(
    callgraph_dir: Path,
    *,
    max_bytes: int = 20_000,
) -> str:
    """Export a compact Callgraph summary for LLM consumption.

    Reads the serialized Callgraph from the --callgraphdir output directory,
    and produces an adjacency list format showing call relationships.

    Args:
        callgraph_dir: Directory containing serialized Callgraph.
        max_bytes: Maximum output size in bytes.

    Returns:
        Compact Callgraph summary text suitable for LLM prompt.
    """
    if not callgraph_dir.is_dir():
        return ""

    # FlowDroid serializes the callgraph as a Java serialization file.
    # We cannot directly parse it in Python. Instead, we extract call
    # edges from FlowDroid's stdout logs or from the taint path nodes.
    # As a fallback, we look for any text-based callgraph export files.
    cg_files = sorted(callgraph_dir.iterdir()) if callgraph_dir.is_dir() else []
    if not cg_files:
        return ""

    # Try to find a text-based callgraph export
    for cf in cg_files:
        if cf.suffix in (".txt", ".dot", ".json", ".csv"):
            try:
                content = cf.read_text(encoding="utf-8", errors="replace")
                if len(content) > max_bytes:
                    content = content[:max_bytes] + "\n// ... truncated"
                return content
            except OSError:
                continue

    # If no text-based export found, try to parse the serialized CG
    # (Java serialization format — extract readable method signatures)
    try:
        edges = _extract_callgraph_edges_from_serialized(callgraph_dir)
        if edges:
            lines = []
            for caller, callee in edges[:500]:  # limit edges
                lines.append(f"{caller} → {callee}")
            result = "\n".join(lines)
            if len(result) > max_bytes:
                result = result[:max_bytes] + "\n// ... truncated"
            return result
    except Exception:
        pass

    return ""


def _extract_callgraph_edges_from_serialized(
    callgraph_dir: Path,
) -> list[tuple[str, str]]:
    """Extract callgraph edges from FlowDroid's serialized Java object.

    Since FlowDroid uses Java serialization, we extract method signatures
    from the binary file by scanning for Jimple-style method signatures.
    This is a heuristic approach — it works because Java serialization
    preserves string literals in the stream.
    """
    edges: list[tuple[str, str]] = []
    seen = set()

    for cg_file in sorted(callgraph_dir.iterdir()):
        if not cg_file.is_file():
            continue
        try:
            raw = cg_file.read_bytes()
        except OSError:
            continue

        # Extract all Jimple-style method signatures from the binary
        # Pattern: <package.Class: ReturnType method(Args)>
        sig_pattern = rb"<[\w.$]+:\s+[\w$\[\]]+\s+\w+\([^)]*\)>"
        signatures = re.findall(sig_pattern, raw)

        # Convert to readable short form
        short_sigs = []
        for sig_bytes in signatures:
            try:
                sig_str = sig_bytes.decode("utf-8", errors="replace")
            except Exception:
                continue
            # Extract class.method from signature
            m = re.match(r"<([\w.$]+):\s+[\w$\[\]]+\s+(\w+)\(", sig_str)
            if m:
                cls = m.group(1).rsplit(".", 1)[-1]
                method = m.group(2)
                short_sigs.append(f"{cls}.{method}()")

        # Build edges from consecutive signatures (heuristic adjacency)
        for i in range(len(short_sigs) - 1):
            edge = (short_sigs[i], short_sigs[i + 1])
            if edge not in seen:
                seen.add(edge)
                edges.append(edge)

    return edges


def extract_callgraph_from_stdout(
    stderr: str,
    *,
    max_bytes: int = 20_000,
) -> str:
    """Extract callgraph edges from FlowDroid's stderr output.

    FlowDroid logs callgraph construction statistics in stderr.
    We can extract method signatures and call relationships from
    the log output when available.

    Args:
        stderr: FlowDroid's stderr output.
        max_bytes: Maximum output size in bytes.

    Returns:
        Compact Callgraph summary text suitable for LLM prompt.
    """
    if not stderr:
        return ""

    # Extract method signatures from FlowDroid's log output
    # FlowDroid logs edges as: "Edge from <caller> to <callee>"
    # or just lists method signatures in various log messages
    sig_pattern = r"<([\w.$]+):\s+[\w$\[\]]+\s+(\w+)\([^)]*\)>"
    edges: list[tuple[str, str]] = []
    seen = set()

    # Look for explicit edge statements
    edge_pattern = r"Edge from\s+<[^>]+>\s+to\s+<([^>]+)>"
    for m in re.finditer(edge_pattern, stderr):
        callee_sig = m.group(1)
        callee_match = re.match(sig_pattern, callee_sig)
        if callee_match:
            cls = callee_match.group(1).rsplit(".", 1)[-1]
            method = callee_match.group(2)
            edges.append(("?", f"{cls}.{method}()"))

    # Also extract all method signatures as a node list
    nodes: list[str] = []
    for m in re.finditer(sig_pattern, stderr):
        cls = m.group(1).rsplit(".", 1)[-1]
        method = m.group(2)
        node = f"{cls}.{method}()"
        if node not in seen:
            seen.add(node)
            nodes.append(node)

    if not edges and not nodes:
        return ""

    lines = []
    if edges:
        lines.append("Callgraph edges:")
        for caller, callee in edges[:200]:
            lines.append(f"  {caller} → {callee}")
    if nodes:
        lines.append(f"\nReachable methods ({len(nodes)}):")
        for node in nodes[:200]:
            lines.append(f"  {node}")

    result = "\n".join(lines)
    if len(result) > max_bytes:
        result = result[:max_bytes] + "\n// ... truncated"
    return result


def _is_large_apk(apk: Path) -> bool:
    """Determine if an APK is large enough to warrant --nocallbacks.

    Diagnostic evidence (89 MB APK, 7 DEX, 8.76M CG edges, -Xmx10g on 16 GB host):
      - CHA callgraph with callbacks:  319s build, 9779 MB peak heap
      - CHA callgraph without callbacks: 83s build, 9872 MB peak heap
      - Both trigger MemoryWarningSystem; --implicit ALL adds +316 leaks at
        zero extra heap cost (9779 vs 9805 MB), so removing it loses 68% recall
        for no memory savings — the 8.76M-edge CHA callgraph dominates.
      - --nocallbacks actually increases sources (1160→1472) and leaks (463→486)
        because fewer callbacks means each component is analyzed independently
        rather than merged into a mega entry point.

    Thresholds chosen conservatively: 50 MB or 5+ DEX files.
    Below these, callback analysis is fast and preserves precision;
    above, the callback expansion in the CHA callgraph causes memory pressure
    and 4× longer callgraph construction with no recall improvement.
    """
    try:
        apk_size_mb = apk.stat().st_size / (1024 * 1024)
        if apk_size_mb > 50:
            return True
        # Count DEX files inside the APK (zip central directory)
        import zipfile
        with zipfile.ZipFile(str(apk), "r") as zf:
            dex_count = sum(1 for n in zf.namelist() if n.endswith(".dex"))
            if dex_count >= 5:
                return True
    except Exception:
        pass
    return False


def _detect_xmx() -> str:
    """Detect appropriate -Xmx for FlowDroid based on container/host memory.

    In a container, /proc/meminfo reports the *host* memory, not the cgroup
    limit — reading it naively makes a 1 TiB host return "-Xmx24g" while the
    container is capped at 8 GiB, so the IFDS solver gets OOM-killed (SIGKILL)
    mid-taint-analysis. Read the cgroup limit first (cgroup v2 memory.max,
    then v1 memory.limit_in_bytes), and leave headroom below the cap.

    FlowDroid 2.15.1 with Soot 4.7.1 needs more memory for large APKs, but the
    -Xmx must never exceed the container ceiling or the solver is killed.
    """
    total_gb: float | None = None
    try:
        # cgroup v2: a single "max" (unlimited) or byte count.
        v2 = Path("/sys/fs/cgroup/memory.max")
        if v2.is_file():
            raw = v2.read_text(encoding="utf-8").strip()
            if raw and raw != "max":
                total_gb = int(raw) / (1024 ** 3)
        # cgroup v1: byte count (huge value == effectively unlimited).
        if total_gb is None:
            v1 = Path("/sys/fs/cgroup/memory/memory.limit_in_bytes")
            if v1.is_file():
                raw = v1.read_text(encoding="utf-8").strip()
                if raw.isdigit():
                    lim = int(raw)
                    # A limit at/above host RAM is "unlimited" — ignore it.
                    if lim < (1 << 40):
                        total_gb = lim / (1024 ** 3)
    except Exception:
        total_gb = None

    if total_gb is None:
        # No usable cgroup limit — fall back to host memory.
        try:
            import sys
            if sys.platform == "darwin":
                import subprocess
                result = subprocess.run(
                    ["sysctl", "-n", "hw.memsize"],
                    capture_output=True, text=True, timeout=5,
                )
                if result.returncode == 0:
                    total_gb = int(result.stdout.strip()) / (1024 ** 3)
            else:
                with open("/proc/meminfo") as f:
                    for line in f:
                        if line.startswith("MemTotal:"):
                            total_gb = int(line.split()[1]) / (1024 ** 2)
                            break
        except Exception:
            total_gb = None

    if total_gb is None:
        return "6g"  # safe default

    # Leave ~2 GiB headroom for JVM metaspace/threads + the web app + OS.
    heap_gb = total_gb - 2.0
    if heap_gb <= 2.0:
        heap_gb = min(total_gb * 0.75, 2.0)
    heap_gb = max(heap_gb, 1.0)

    if heap_gb >= 20:
        return "24g"
    if heap_gb >= 10:
        return "10g"
    if heap_gb >= 6:
        return "6g"
    if heap_gb >= 4:
        return "4g"
    return f"{int(heap_gb)}g"


def find_flowdroid() -> tuple[Path | None, Path | None, Path | None]:
    """Returns (home, jar, java) for FlowDroid.
    home: FlowDroid installation directory
    jar: soot-infoflow-cmd JAR (or the main JAR with Main-Class)
    java: JDK 17+ path (required for FlowDroid 2.15.1+)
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
    # Prefer cmd jar with dependencies (fat JAR)
    cmd_jars = [j for j in jars if "cmd" in j.name]
    infoflow_jars = [j for j in jars if "infoflow" in j.name and "android" not in j.name]
    all_jars = cmd_jars + infoflow_jars + list(jars)

    jar = all_jars[0].resolve() if all_jars else None

    java = _find_java()
    return home, jar, java


def _find_java() -> Path | None:
    """Find JDK 17+ for running FlowDroid 2.15.1+.

    FlowDroid 2.15.1 requires JDK 17 (Soot 4.7.1 compiled with --release 17).
    We prefer JDK 17 explicitly, then fall back to JDK 11 for older versions.
    """
    # FlowDroid 2.15.1+ needs JDK 17
    jdk17_candidates = [
        os.environ.get("FLOWDROID_JAVA", ""),
        "/opt/homebrew/opt/openjdk@17/bin/java",
        "/usr/lib/jvm/java-17-openjdk-arm64/bin/java",
        "/usr/lib/jvm/java-17-openjdk-amd64/bin/java",
    ]
    for candidate in jdk17_candidates:
        if not candidate:
            continue
        path = Path(candidate).expanduser()
        if path.is_file() and os.access(path, os.X_OK):
            return path.resolve()

    # Fallback: JDK 11 (for FlowDroid 2.9.0)
    jdk11_candidates = [
        os.environ.get("APPSHARK_JAVA", ""),
        "/opt/homebrew/opt/openjdk@11/bin/java",
    ]
    for candidate in jdk11_candidates:
        if not candidate:
            continue
        path = Path(candidate).expanduser()
        if path.is_file() and os.access(path, os.X_OK):
            return path.resolve()

    # Last resort: system java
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
    scenario_source_signatures: list[str] | None = None,
    extra_sources: list[dict[str, Any]] | None = None,
    extra_sinks: list[dict[str, Any]] | None = None,
) -> tuple[Path, Path]:
    """Write FlowDroid source/sink definition files in PermissionMethod format.
    Each line is a Soot method signature followed by -> _SOURCE_ or -> _SINK_.

    Args:
        extra_sources: LLM-discovered sources to append (from LLM->FlowDroid feedback).
            Each dict has: method_signature, evidence, scenario_id.
        extra_sinks: LLM-discovered sinks to append (from LLM->FlowDroid feedback).
            Each dict has: method_signature, evidence, scenario_id.

    Returns (sourcesandsinks_path,) -- FlowDroid expects a single combined file."""
    stage_dir = stage_dir.resolve()
    stage_dir.mkdir(parents=True, exist_ok=True)
    ss_path = stage_dir / "SourcesAndSinks.txt"

    lines = []

    # Sources
    default_source_signatures = [
        "<android.content.Intent: java.lang.String getStringExtra(java.lang.String)>",
        "<android.content.Intent: java.lang.String[] getStringArrayExtra(java.lang.String)>",
        "<android.content.Intent: android.net.Uri getData()>",
        "<android.content.Intent: android.os.Bundle getExtras()>",
        "<android.os.Bundle: java.lang.String getString(java.lang.String)>",
        "<android.os.Bundle: java.lang.String getString(java.lang.String,java.lang.String)>",
        "<android.net.Uri: java.lang.String toString()>",
        "<android.net.Uri: java.lang.String getScheme()>",
        "<android.net.Uri: java.lang.String getHost()>",
        "<android.net.Uri: java.lang.String getPath()>",
        "<android.net.Uri: java.lang.String getQuery()>",
        "<android.net.Uri: java.lang.String getQueryParameter(java.lang.String)>",
        "<android.app.Activity: android.content.Intent getIntent()>",
        "<android.content.Intent: java.lang.String getAction()>",
        "<android.content.Intent: java.lang.String getType()>",
        "<android.content.Intent: android.os.Parcelable getParcelableExtra(java.lang.String)>",
    ]
    requested_sources = (
        default_source_signatures
        if scenario_source_signatures is None
        else scenario_source_signatures
    )
    normalized_sources: list[str] = []
    for signature in requested_sources:
        normalized = re.sub(r",\s+", ",", signature.strip())
        if normalized and normalized not in normalized_sources:
            normalized_sources.append(normalized)
    # Append LLM-discovered sources
    for src in (extra_sources or []):
        sig = src.get("method_signature", "").strip()
        if sig:
            normalized = re.sub(r",\s+", ",", sig)
            if normalized and normalized not in normalized_sources:
                normalized_sources.append(normalized)
                lines.append(f"% LLM-discovered source: {src.get('evidence', 'semantic analysis')}")
    for sig in normalized_sources:
        lines.append(f"{sig} -> _SOURCE_")

    # Sinks
    sink_signatures = [
        "<android.webkit.WebView: void loadUrl(java.lang.String)>",
        "<android.webkit.WebView: void loadUrl(java.lang.String,java.util.Map)>",
        "<android.webkit.WebView: void loadData(java.lang.String,java.lang.String,java.lang.String)>",
        "<android.webkit.WebView: void loadDataWithBaseURL(java.lang.String,java.lang.String,java.lang.String,java.lang.String,java.lang.String)>",
        "<android.webkit.WebView: void evaluateJavascript(java.lang.String,android.webkit.ValueCallback)>",
        "<android.content.Context: void startActivity(android.content.Intent)>",
        "<android.content.Context: void startActivity(android.content.Intent,android.os.Bundle)>",
        "<android.app.Activity: void startActivity(android.content.Intent)>",
        "<android.app.Activity: void startActivityForResult(android.content.Intent,int)>",
        "<android.database.sqlite.SQLiteDatabase: android.database.Cursor rawQuery(java.lang.String,java.lang.String[])>",
        "<android.util.Log: int i(java.lang.String,java.lang.String)>",
        "<android.util.Log: int d(java.lang.String,java.lang.String)>",
        "<android.util.Log: int e(java.lang.String,java.lang.String)>",
        "<java.lang.Runtime: java.lang.Process exec(java.lang.String)>",
        "<java.lang.ProcessBuilder: java.lang.Process start()>",
    ]
    # A scenario-selected run must not analyze every generic sink. On real
    # applications, the cross-product of unrelated sources and sinks can make
    # taint propagation time out after source/sink lookup has already succeeded.
    # Passing None preserves the broad standalone/default behavior; passing a
    # list restricts FlowDroid to exactly those selected scenario sinks.
    requested_sinks = (
        sink_signatures
        if scenario_sink_signatures is None
        else scenario_sink_signatures
    )
    normalized_sinks: list[str] = []
    for signature in requested_sinks:
        normalized = re.sub(r",\s+", ",", signature.strip())
        if normalized and normalized not in normalized_sinks:
            normalized_sinks.append(normalized)
    # Append LLM-discovered sinks
    for snk in (extra_sinks or []):
        sig = snk.get("method_signature", "").strip()
        if sig:
            normalized = re.sub(r",\s+", ",", sig)
            if normalized and normalized not in normalized_sinks:
                normalized_sinks.append(normalized)
                lines.append(f"% LLM-discovered sink: {snk.get('evidence', 'semantic analysis')}")
    for sig in normalized_sinks:
        lines.append(f"{sig} -> _SINK_")

    ss_path.write_text("\n".join(lines) + "\n", encoding="utf-8")
    return ss_path, ss_path  # FlowDroid uses single file for sources+sinks


def source_sink_definition_inventory(ss_path: Path) -> dict[str, Any]:
    """Summarize configured definitions without treating them as APK matches."""
    lines = [
        line.strip()
        for line in ss_path.read_text(encoding="utf-8").splitlines()
        if line.strip() and not line.lstrip().startswith("%")
    ]
    sources = [line.split(" -> ", 1)[0] for line in lines if line.endswith("_SOURCE_")]
    sinks = [line.split(" -> ", 1)[0] for line in lines if line.endswith("_SINK_")]
    framework_prefixes = ("<android.", "<java.", "<javax.")
    return {
        "source_count": len(sources),
        "sink_count": len(sinks),
        "framework_api_source_count": sum(
            signature.startswith(framework_prefixes) for signature in sources
        ),
        "framework_api_sink_count": sum(
            signature.startswith(framework_prefixes) for signature in sinks
        ),
        "custom_source_count": sum(
            not signature.startswith(framework_prefixes) for signature in sources
        ),
        "custom_sink_count": sum(
            not signature.startswith(framework_prefixes) for signature in sinks
        ),
        "sources": sources,
        "sinks": sinks,
    }


def _parse_aioobe_stack_traces(log_text: str) -> list[dict[str, Any]]:
    """Parse ArrayIndexOutOfBoundsException stack traces from FlowDroid logs.

    Extracts structured AIOOBE information: which Soot method triggered the
    exception, the exception message, and how many text occurrences each
    site had.

    Known AIOOBE sites in Soot 4.7.1:
      1. AbstractHost.getOrComputeTag:186 — concurrent tag list modification
      2. SimpleLocalDefs.init:589 — local type inference array index OOB

    Uses a two-pass approach to handle real JDK 17+ stack traces where
    non-Soot frames (e.g., ArrayList.add) appear between the exception
    header and the target Soot frame.

    Important caveats on counting:
    - `text_occurrence_count` counts how many AIOOBE header lines map to
      this site. The same underlying exception may appear multiple times
      in log text (e.g., as "Exception in thread", "Caused by", and
      worker exception wrappers), so this is a TEXT occurrence count, not
      a deduplicated exception instance count.
    - `root_cause_site` is the first Soot frame in the stack (the method
      that actually threw or triggered the AIOOBE).
    - `wrapper_sites` lists subsequent Soot frames in the same stack that
      caught/rethrew the exception (e.g., IFDSSolver, DefaultPathBuilder).
    - Scanning stops at the next exception header line to avoid crossing
      stack boundaries and misattributing wrapper frames as root causes.

    Returns a list of dicts sorted by text_occurrence_count descending.
    """
    lines = log_text.split("\n")
    aioobe_sites: dict[str, dict[str, Any]] = {}

    # ── Pass 1: find all AIOOBE exception header line indices ──
    # Matches both forms:
    #   "java.lang.ArrayIndexOutOfBoundsException: <msg>"
    #   "Exception in thread "FlowDroid" java.lang.ArrayIndexOutOfBoundsException: <msg>"
    header_re = re.compile(
        r"(?:Exception in thread\s+\"[^\"]+\"\s+)?"
        r"java\.lang\.ArrayIndexOutOfBoundsException(?:\s*:\s*(.*))?",
    )
    # Also detect other exception headers to use as scan boundaries
    any_exception_re = re.compile(
        r"^(?:Exception in thread\s+\"[^\"]+\"\s+)?"
        r"(?:java|javax|org|com|net)\.\w+(\.\w+)*Exception"
    )
    exception_starts: list[tuple[int, str]] = []  # (line_idx, message)
    exception_boundary_lines: set[int] = set()  # lines where ANY exception starts
    for i, line in enumerate(lines):
        m = header_re.search(line.strip())
        if m:
            message = (m.group(1) or "").strip()
            exception_starts.append((i, message))
            exception_boundary_lines.add(i)
        elif any_exception_re.search(line.strip()):
            # Non-AIOOBE exception headers also serve as boundaries
            exception_boundary_lines.add(i)

    # ── Pass 2: for each AIOOBE, scan frames until next exception boundary ──
    soot_frame_re = re.compile(
        r"at\s+soot\.([\w\$]+(?:\.[\w\$]+)*)\.([\w\$]+)\((\w+\.java):(\d+)\)"
    )
    for exc_idx, exc_message in exception_starts:
        start_line, message = exc_idx, exc_message
        found_root_cause = False
        root_key: str | None = None
        wrapper_sites: list[str] = []
        # Scan until the next exception boundary line, up to 30 frames
        scan_end = min(start_line + 31, len(lines))
        for j in range(start_line + 1, scan_end):
            # Stop at next exception header — don't cross stack boundaries
            if j in exception_boundary_lines:
                break
            line_text = lines[j]
            fm = soot_frame_re.search(line_text)
            if fm:
                soot_class = fm.group(1)   # e.g., "tagkit" or "toolkits.scalar"
                soot_method = fm.group(2)  # e.g., "getOrComputeTag"
                java_file = fm.group(3)    # e.g., "AbstractHost.java"
                line_no = fm.group(4)      # e.g., "186"
                site_key = f"{soot_class}.{soot_method}:{line_no}"
                if not found_root_cause:
                    # First Soot frame = root cause
                    if site_key not in aioobe_sites:
                        aioobe_sites[site_key] = {
                            "site": site_key,
                            "class": soot_class,
                            "method": soot_method,
                            "file": java_file,
                            "line": int(line_no),
                            "exception": "ArrayIndexOutOfBoundsException",
                            "message": message,
                            "text_occurrence_count": 0,
                            "wrapper_sites": [],
                        }
                    aioobe_sites[site_key]["text_occurrence_count"] += 1
                    found_root_cause = True
                    root_key = site_key
                else:
                    # Subsequent Soot frames = wrappers (IFDSSolver, PathBuilder, etc.)
                    wrapper_sites.append(site_key)
        # Record wrapper sites on the root cause entry
        if root_key and wrapper_sites:
            # Merge with existing wrapper_sites (deduplicate)
            existing = set(aioobe_sites[root_key].get("wrapper_sites") or [])
            existing.update(wrapper_sites)
            aioobe_sites[root_key]["wrapper_sites"] = sorted(existing)

        # If no Soot frame found, still record the AIOOBE occurrence
        if not found_root_cause:
            site_key = "_unknown_"
            if site_key not in aioobe_sites:
                aioobe_sites[site_key] = {
                    "site": site_key,
                    "class": "",
                    "method": "",
                    "file": "",
                    "line": 0,
                    "exception": "ArrayIndexOutOfBoundsException",
                    "message": message,
                    "text_occurrence_count": 0,
                    "wrapper_sites": [],
                }
            aioobe_sites[site_key]["text_occurrence_count"] += 1

    for item in aioobe_sites.values():
        item["failure_phase"] = _failure_phase_for_aioobe_site(item)

    # Sort by text_occurrence_count descending
    return sorted(aioobe_sites.values(), key=lambda x: x["text_occurrence_count"], reverse=True)


def _failure_phase_for_aioobe_site(site: dict[str, Any]) -> str:
    """Map an AIOOBE stack to the pipeline phase that can change its fallback.

    The first Soot frame is the root cause and ``wrapper_sites`` records the
    remainder of the same stack.  Matching the complete stack is important:
    ``SimpleLocalDefs`` is wrapped by ``LocalSplitter`` and
    ``constructCallgraph``, while worker failures are wrapped by the IFDS
    solver.  The phases deliberately describe recovery boundaries rather than
    Java packages.
    """
    frames = "\n".join(
        [str(site.get("site") or ""), *(site.get("wrapper_sites") or [])]
    ).lower()
    if any(marker in frames for marker in (
        "callback", "calculatecallbacks", "callbackanalyzer",
    )):
        return "callback"
    if any(marker in frames for marker in (
        "simplelocaldefs", "localsplitter", "constructcallgraph", "patchcode",
    )):
        return "callgraph_local_splitter"
    if any(marker in frames for marker in (
        "ifdssolver", "infosolver", "solver.", "pathbuilder", "worker",
    )):
        return "solver_worker"
    return "unknown"


def _failure_phases(aioobe_diagnostics: list[dict[str, Any]]) -> list[str]:
    """Return distinct actionable phases in stable pipeline order."""
    present = {
        str(item.get("failure_phase") or "unknown")
        for item in aioobe_diagnostics
    }
    order = ("callback", "callgraph_local_splitter", "solver_worker", "unknown")
    return [phase for phase in order if phase in present]


def _failure_phase_from_log(log_text: str, *, solver_exception: bool) -> str | None:
    """Classify non-AIOOBE failures from their complete log context."""
    lower = log_text.lower()
    if any(marker in lower for marker in (
        "callback analysis failed", "callback analyzer failed",
        "exception during callback", "calculatecallbacks",
    )):
        return "callback"
    if any(marker in lower for marker in (
        "simplelocaldefs", "localsplitter", "abstractinfoflow.constructcallgraph",
    )):
        return "callgraph_local_splitter"
    if solver_exception and any(marker in lower for marker in (
        "worker thread execution failed", "ifdssolver", "countingthreadpoolexecutor",
        "threadpoolexecutor.runworker", "pathbuilder", "exception during data flow analysis",
    )):
        return "solver_worker"
    return "unknown" if solver_exception else None


def _fallback_policy(diagnostics: dict[str, Any]) -> dict[str, bool]:
    """Choose retries that can actually change the failing execution path."""
    phases = set(diagnostics.get("failure_phases") or [])
    if "callgraph_local_splitter" in phases:
        # LocalSplitter runs inside constructCallgraph for both full solver and
        # callgraph-only modes. Same-CHA and nocallbacks retries do not bypass it.
        return {"retry_same_cha": False, "use_nocallbacks": False}
    if "callback" in phases:
        # Removing callbacks changes this path; repeating identical CHA does not.
        return {"retry_same_cha": False, "use_nocallbacks": True}
    # Solver-worker races may be non-deterministic and can benefit from the
    # existing size-reducing degradation. Unknown failures retain old behavior.
    return {"retry_same_cha": True, "use_nocallbacks": True}


def _parse_termination_state(xml_path: Path) -> str | None:
    """Parse TerminationState from FlowDroid XML output.

    The root element <DataFlowResults> has a TerminationState attribute:
      - "Success" — analysis completed normally
      - "DataFlowOutOfMemory" — OOM during data flow analysis
      - "DataFlowTimeout" — timeout during data flow analysis
      - Other values may exist for different error conditions

    Returns None if the XML file doesn't exist or can't be parsed.
    """
    if not xml_path.is_file():
        return None
    try:
        import xml.etree.ElementTree as ET
        tree = ET.parse(xml_path)
        root = tree.getroot()
        return root.get("TerminationState")
    except ET.ParseError:
        return None


def _classify_flowdroid_result(
    paths: list,
    term_state: str | None,
    diagnostics: dict,
) -> tuple[str, str]:
    """Single classification point for FlowDroid result status/coverage.

    This replaces the previous pattern where early-return blocks hard-coded
    status="complete" whenever paths > 0, bypassing TerminationState checks.
    Now all return paths use this function to ensure consistent classification.

    Returns (status, coverage):
      - ("complete", "complete")  — analysis completed normally (TerminationState=Success,
                                    no exceptions). This includes zero-path true negatives.
      - ("partial", "incomplete") — paths found but analysis was interrupted
                                    (TerminationState != Success, or solver_exception/OOM)
      - ("error", "incomplete")   — no paths and analysis failed/interrupted

    Args:
        paths: list of normalized taint path dicts (may be empty)
        term_state: TerminationState from XML (None if unavailable)
        diagnostics: dict from flowdroid_runtime_diagnostics()
    """
    has_paths = bool(paths)
    # When term_state is None (XML not written or missing attribute), we
    # can't confirm Success but also can't confirm failure. If there are
    # no other error indicators, we treat it as complete — matching the
    # historical behavior for older FlowDroid versions that don't set
    # TerminationState, and for cases where the XML wasn't generated.
    #
    # However, if result_reliability is "error" (e.g., exit_code != 0,
    # process crash) or "partial" (solver interrupted), the analysis did
    # NOT complete normally and we must not classify as complete.
    # This fixes the bug where exit_code=1 + result_reliability="error"
    # was still classified as ("complete", "complete").
    reliability = diagnostics.get("result_reliability")
    solver_ok = (
        (term_state is None or term_state == "Success")
        and not diagnostics.get("solver_exception")
        and not diagnostics.get("oom")
        and not diagnostics.get("timed_out")
        and reliability in (None, "complete")  # "error"/"partial" → not ok
    )
    if solver_ok:
        # Analysis completed normally — true negative (0 paths) or true positive
        return ("complete", "complete")
    elif has_paths:
        # Paths exist but analysis was interrupted — partial result
        return ("partial", "incomplete")
    else:
        # No paths and analysis did not complete successfully
        return ("error", "incomplete")


def flowdroid_runtime_diagnostics(
    result: dict[str, Any],
    *,
    path_count: int,
    definition_inventory: dict[str, Any] | None = None,
    termination_state: str | None = None,
) -> dict[str, Any]:
    """Extract source/sink lookup and callgraph facts from FlowDroid logs.

    Args:
        termination_state: Parsed from FlowDroid XML output's root element
            attribute. When None, not available (XML not written or not yet parsed).
            Known values: "Success", "DataFlowOutOfMemory", "DataFlowTimeout".
    """
    log_text = "\n".join(
        str(result.get(name) or "") for name in ("stdout", "stderr")
    )

    def last_pair(pattern: str) -> tuple[int | None, int | None]:
        matches = re.findall(pattern, log_text, flags=re.I)
        if not matches:
            return None, None
        left, right = matches[-1]
        return int(left), int(right)

    configured_sources, configured_sinks = last_pair(
        r"SourceSinkManager with\s+(\d+)\s+sources,\s+(\d+)\s+sinks"
    )
    matched_sources, matched_sinks = last_pair(
        r"Source lookup done,\s*found\s+(\d+)\s+sources and\s+(\d+)\s+sinks"
    )
    edge_matches = re.findall(r"Callgraph has\s+(\d+)\s+edges", log_text, flags=re.I)
    component_matches = re.findall(
        r"Creating Android entry point for\s+(\d+)\s+components",
        log_text,
        flags=re.I,
    )

    # "FlowDroid timeout watcher terminated" is the normal watcher shutdown
    # message and must not be interpreted as a timeout.
    timed_out = bool(result.get("timed_out")) or bool(
        re.search(
            r"(data flow analysis.*timed out|timeout reached|"
            r"terminating (?:the )?analysis due to timeout)",
            log_text,
            re.I,
        )
    )
    oom_text_evidence = bool(re.search(
        r"(OutOfMemoryError|Running out of memory|Java heap space|GC overhead limit exceeded|"
        r"Cannot reserve enough space for object heap|Killed process .* out of memory)",
        log_text,
        re.I,
    ))
    oom = oom_text_evidence
    type_error = (
        "TypePromotionUseVisitor" in log_text
        or "failed to handle" in log_text
    )
    analysis_started = "Starting Taint Analysis" in log_text
    solver_exception = bool(
        re.search(
            r"(Exception during data flow analysis|"
            r"There were exceptions during IFDS analysis|"
            r"The data flow analysis has failed|"
            r"Worker thread execution failed|"
            r"ArrayIndexOutOfBoundsException)",
            log_text,
            re.I,
        )
    )

    # ── Parse AIOOBE diagnostics from stack traces ──
    # Extract structured information about ArrayIndexOutOfBoundsException
    # occurrences: which Soot method triggered it, and how many times.
    aioobe_diagnostics = _parse_aioobe_stack_traces(log_text)
    failure_phases = _failure_phases(aioobe_diagnostics)
    contextual_failure_phase = _failure_phase_from_log(
        log_text, solver_exception=solver_exception,
    )
    if (
        contextual_failure_phase
        and contextual_failure_phase not in failure_phases
        and not (failure_phases and contextual_failure_phase == "unknown")
    ):
        failure_phases.append(contextual_failure_phase)

    # ── Derive TerminationState-derived flags ──
    # TerminationState comes from the XML root element. When it indicates
    # a non-Success termination, it provides authoritative evidence that
    # the analysis was incomplete.
    if termination_state and termination_state != "Success":
        if termination_state == "DataFlowOutOfMemory":
            oom = True
        elif termination_state == "DataFlowTimeout":
            timed_out = True
        # Any non-Success TerminationState implies the solver did not
        # complete normally. Mark as solver_exception for downstream
        # classification (but don't override an already-True value).
        if termination_state not in ("DataFlowOutOfMemory", "DataFlowTimeout"):
            solver_exception = True

    # ── Compute result_reliability ──
    # "complete"  — analysis ran to completion with Success termination
    # "partial"   — analysis was interrupted but may have partial results
    # "error"     — analysis failed completely (process crash, no output)
    if termination_state == "Success" and not solver_exception and not oom and not timed_out:
        result_reliability = "complete"
    elif solver_exception or oom or timed_out or (termination_state is not None and termination_state != "Success"):
        result_reliability = "partial"
    elif result.get("exit_code", -1) != 0:
        result_reliability = "error"
    else:
        # No XML (TerminationState unavailable), no exceptions, exit 0
        # — assume complete unless other evidence contradicts
        result_reliability = "complete"

    zero_path_reason: str | None = None
    if path_count == 0:
        if oom:
            zero_path_reason = "analysis_oom"
        elif solver_exception:
            zero_path_reason = "taint_solver_exception"
        elif matched_sources == 0:
            zero_path_reason = "no_runtime_sources_matched"
        elif matched_sinks == 0:
            zero_path_reason = "no_runtime_sinks_matched"
        elif timed_out:
            if matched_sources is not None and matched_sinks is not None:
                zero_path_reason = "taint_propagation_timeout"
            elif "Starting Taint Analysis" in log_text:
                zero_path_reason = "source_sink_lookup_or_solver_timeout"
            else:
                zero_path_reason = "callgraph_construction_timeout"
        elif result.get("exit_code", -1) != 0:
            zero_path_reason = "flowdroid_process_failed"
        elif matched_sources is not None and matched_sinks is not None:
            zero_path_reason = "no_source_to_sink_flow_found"
        elif type_error and not analysis_started:
            # TypePromotionUseVisitor only contributes to zero_path_reason
            # if it prevented the analysis from starting at all. If the
            # analysis started and completed, type_error is just a warning.
            zero_path_reason = "callgraph_type_error"
        else:
            zero_path_reason = "source_sink_lookup_not_observed"

    exit_code = result.get("exit_code")
    process_signal = result.get("signal")
    if process_signal is None and isinstance(exit_code, int) and exit_code < 0:
        process_signal = -exit_code
    external_memory_evidence = {
        "peak_rss_kb": result.get("peak_rss_kb"),
        "memory_limit_kb": result.get("memory_limit_kb"),
        "oom_kill_observed": bool(result.get("oom_kill_observed")),
    }
    # Exit 137 is frequently produced by ``sh`` for SIGKILL, but can also be
    # returned explicitly.  Claim OOM only when logs, TerminationState, an
    # observed OOM kill, or measured memory-vs-limit evidence corroborates it.
    peak_rss_kb = external_memory_evidence["peak_rss_kb"]
    memory_limit_kb = external_memory_evidence["memory_limit_kb"]
    near_memory_limit = bool(
        isinstance(peak_rss_kb, (int, float))
        and isinstance(memory_limit_kb, (int, float))
        and memory_limit_kb > 0
        and peak_rss_kb >= memory_limit_kb * 0.95
    )
    oom_evidence = {
        "text": oom_text_evidence,
        "termination_state": termination_state == "DataFlowOutOfMemory",
        "external_oom_kill": external_memory_evidence["oom_kill_observed"],
        "near_memory_limit": near_memory_limit,
    }
    oom_confirmed = any(oom_evidence.values())

    return {
        "definition_inventory": definition_inventory or {},
        "configured_source_count": configured_sources,
        "configured_sink_count": configured_sinks,
        "runtime_source_count": matched_sources,
        "runtime_sink_count": matched_sinks,
        "callgraph_edge_count": int(edge_matches[-1]) if edge_matches else None,
        "entrypoint_component_count": (
            int(component_matches[-1]) if component_matches else None
        ),
        "analysis_started": analysis_started,
        "exit_code": exit_code,
        "signal": process_signal,
        "signal_name": result.get("signal_name"),
        "exit_137_only": exit_code == 137 and not oom_confirmed,
        "oom_text_evidence": oom_text_evidence,
        "external_memory_evidence": external_memory_evidence,
        "oom_evidence": oom_evidence,
        "oom_confirmed": oom_confirmed,
        "timed_out": timed_out,
        "oom": oom,
        "type_error": type_error,
        "solver_exception": solver_exception,
        "zero_path_reason": zero_path_reason,
        "termination_state": termination_state,
        "result_reliability": result_reliability,
        "aioobe_diagnostics": aioobe_diagnostics,
        "failure_phases": failure_phases,
        "failure_phase": failure_phases[0] if len(failure_phases) == 1 else (
            "mixed" if failure_phases else None
        ),
    }


def normalize_flowdroid_results(
    raw_results: list[dict[str, Any]],
    artifact_sha: str,
    scenario_id: str,
) -> list[dict[str, Any]]:
    """Normalize FlowDroid taint path results to AppShark-compatible format.

    Each raw result now has a populated "path" field (from TaintPath/PathElement),
    so the target field contains the actual taint propagation steps.
    The target format matches AppShark's convention: Jimple statement strings
    like "<ClassName: ReturnType method(ArgType)>->$local_var".
    """
    paths = []
    for result in raw_results:
        source = result.get("source", {})
        sink = result.get("sink", {})
        source_method = source.get("method", "")
        sink_method = sink.get("method", "")

        # Build target from TaintPath PathElements.
        # Each PathElement has (statement, method, access_path).
        # AppShark's target format is "<method_sig>->$access_path",
        # so we build that from the PathElement fields.
        target_steps = []
        for step in result.get("path", []):
            step_method = step.get("method", "")
            step_access_path = step.get("access_path", "")
            if step_method and step_access_path:
                target_steps.append(f"{step_method}->{step_access_path}")
            elif step_method:
                target_steps.append(step_method)
            elif step.get("statement"):
                target_steps.append(step["statement"])

        paths.append({
            "rule_id": f"FlowDroid/{scenario_id}",
            "hash": None,
            "position": source_method,
            "entry_method": source_method,
            "source": [
                source.get("statement", ""),
                source_method,
                source.get("access_path", ""),
            ],
            "sink": [
                sink.get("statement", ""),
                sink_method,
                sink.get("access_path", ""),
            ],
            "source_statement": source.get("statement", ""),
            "sink_statement": sink.get("statement", ""),
            "target": target_steps or [
                source.get("statement", ""),
                sink.get("statement", ""),
            ],
            "path_nodes": result.get("path", []),  # preserve structured PathElement data
            "manifest": {},
            "engine": "FlowDroid",
        })
    return paths


def _method_descriptors(sig: str) -> set[str]:
    """Extract all method descriptors from a JVM-style string.

    ``<pkg.Class: RetType methodName(ParamType)>`` → ``{"methodName(ParamType)"}``
    This collapses the class hierarchy so that a concrete subclass like
    ``JumpActivity`` matches the base-class signature ``Activity``.
    Returns all distinct descriptors found, because the string may contain
    multiple method references (e.g. the enclosing method and the invoked API).
    """
    return set(re.findall(r"(\w+)\(([^)]*)\)", sig))


def path_matches_source_sink_model(
    path: dict[str, Any],
    source_signatures: list[str],
    sink_signatures: list[str],
) -> bool:
    """Route a shared FlowDroid result to exactly one scenario model.

    Sink-only routing is incorrect when scenarios share APIs such as
    ``startActivity`` or ``rawQuery``.  Match both endpoints against the
    versioned per-scenario model so an Intent.parseUri flow is not mislabeled
    as sensitive-data leakage merely because both end in startActivity.

    The matching uses two strategies:

    1. **Substring match** (original): compact-JSON substring search against
       the full path payload.  Works for AppShark paths whose class names
       match the configured signatures exactly.
    2. **Method-descriptor match** (new): extracts ``methodName(ParamType)``
       from both the path endpoint and the configured signature.  This
       handles FlowDroid paths where the concrete subclass (e.g.
       ``JumpActivity``) differs from the base-class signature (e.g.
       ``Activity``), because ``getIntent()`` and ``startActivity(Intent)``
       are the same regardless of the declaring class.
    """
    def compact(value: Any) -> str:
        return re.sub(r"\s+", "", json.dumps(value, ensure_ascii=False, sort_keys=True))

    source_haystack = compact({
        "position": path.get("position"),
        "entry_method": path.get("entry_method"),
        "source": path.get("source"),
        "source_statement": path.get("source_statement"),
        "first_path_node": (path.get("path_nodes") or [None])[0],
    })
    sink_haystack = compact({
        "sink": path.get("sink"),
        "sink_statement": path.get("sink_statement"),
        "last_path_node": (path.get("path_nodes") or [None])[-1],
    })

    # Strategy 1: substring match (original)
    source_match = any(compact(signature).strip('"') in source_haystack for signature in source_signatures)
    sink_match = any(compact(signature).strip('"') in sink_haystack for signature in sink_signatures)
    if source_match and sink_match:
        return True

    # Strategy 2: method-descriptor match (handles concrete subclass vs base class)
    source_descs = _method_descriptors(source_haystack)
    sink_descs = _method_descriptors(sink_haystack)
    if source_descs and sink_descs:
        source_desc_match = any(
            _method_descriptors(compact(sig).strip('"')) & source_descs
            for sig in source_signatures
        )
        sink_desc_match = any(
            _method_descriptors(compact(sig).strip('"')) & sink_descs
            for sig in sink_signatures
        )
        if source_desc_match and sink_desc_match:
            return True

    return False


def parse_flowdroid_stderr(stderr: str) -> list[dict[str, Any]]:
    """Parse taint paths from FlowDroid's stderr output.

    FlowDroid logs each taint path to stderr in real-time, even when the
    XML output file is never written (e.g., OOM or crash mid-analysis).
    This function extracts those paths as a fallback when the XML file is
    unavailable.

    The stderr format (from FlowDroid 2.9.0 through 2.15.1) is::

        The sink <sink_stmt> in method <sink_method> was called with values from the following sources:
        - <source_stmt> in method <source_method>
            on Path:
             -> <method_sig>
                 -> <jimple_stmt>
             -> <method_sig>
                 -> <jimple_stmt>

    Returns the same format as parse_flowdroid_xml().
    """
    if not stderr:
        return []

    # Strip the [main] INFO ... prefix from each line
    def strip_prefix(line: str) -> str:
        m = re.match(r"^\[.*?\]\s+INFO\s+\S+\s*-\s*", line.strip())
        return m.group(0).replace(m.group(0), "") if m else line.strip()

    # Actually, just strip everything up to " - " for INFO lines
    def clean(line: str) -> str:
        s = line.strip()
        idx = s.find(" - ")
        if idx >= 0 and s.startswith("["):
            return s[idx + 3:].strip()
        return s

    lines = [clean(line) for line in stderr.splitlines()]

    results: list[dict[str, Any]] = []
    i = 0
    while i < len(lines):
        line = lines[i]

        # Detect sink header: "The sink <stmt> in method <method> was called with values from the following sources:"
        sink_match = re.match(
            r"The sink (.+?) in method (<[^>]+>) was called with values from the following sources:",
            line,
        )
        if not sink_match:
            i += 1
            continue

        sink_statement = sink_match.group(1).strip()
        sink_method = sink_match.group(2).strip()

        # Now parse one or more source blocks, each starting with "- <stmt> in method <method>"
        i += 1
        while i < len(lines):
            line = lines[i]

            # Detect source header: "- <stmt> in method <method>"
            source_match = re.match(
                r"-\s+(.+?) in method (<[^>]+>)",
                line,
            )
            if not source_match:
                # Either we hit a new sink header or end of data
                break

            source_statement = source_match.group(1).strip()
            source_method = source_match.group(2).strip()

            # Parse path elements after "on Path:"
            path_elements: list[dict[str, str]] = []
            i += 1

            # Skip "on Path:" line
            if i < len(lines) and "on Path:" in lines[i]:
                i += 1

            # Parse path elements: " -> <method_sig>" followed by " -> <jimple_stmt>"
            while i < len(lines):
                pline = lines[i]

                # Method line: " -> <method_signature>"
                method_m = re.match(r"->\s*(<[^>]+>)", pline)
                if method_m:
                    method_sig = method_m.group(1)
                    i += 1
                    # Statement line: " -> <jimple_statement>"
                    stmt = ""
                    if i < len(lines):
                        stmt_m = re.match(r"->\s*(.+)", lines[i])
                        if stmt_m:
                            stmt = stmt_m.group(1).strip()
                            i += 1
                    path_elements.append({
                        "method": method_sig,
                        "statement": stmt,
                        "access_path": "",
                    })
                    continue

                # Check if next source or sink starts
                if re.match(r"-\s+.+? in method <", pline):
                    break
                if re.match(r"The sink .+? in method <", pline):
                    break
                # Skip empty or unrecognized lines
                i += 1

            results.append({
                "source": {
                    "statement": source_statement,
                    "method": source_method,
                    "access_path": "",
                },
                "sink": {
                    "statement": sink_statement,
                    "method": sink_method,
                    "access_path": "",
                },
                "path": path_elements,
            })

            # Continue to next source block for the same sink
            # (don't increment i — the loop will check the next line)

    return results


def parse_flowdroid_xml(xml_path: Path) -> list[dict[str, Any]]:
    """Parse FlowDroid's XML output format into a list of result dicts.

    Each <Result> has one <Sink> and potentially multiple <Source> elements.
    Each <Source> has its own <TaintPath> with <PathElement> children that
    describe the actual taint propagation from that source to the sink.

    Per the goal priority, each <Source> independently generates one result,
    so a Result with N sources produces N result dicts.
    """
    import xml.etree.ElementTree as ET
    try:
        tree = ET.parse(xml_path)
    except ET.ParseError:
        return []

    root = tree.getroot()
    results = []
    for result_elem in root.iter("Result"):
        sink_elem = result_elem.find("Sink")
        if sink_elem is None:
            continue
        sink_statement = sink_elem.get("Statement", "")
        sink_method = sink_elem.get("Method", "")
        sink_ap_elem = sink_elem.find("AccessPath")
        sink_access_path = sink_ap_elem.get("Value", "") if sink_ap_elem is not None else ""

        sink_info = {
            "statement": sink_statement,
            "method": sink_method,
            "access_path": sink_access_path,
        }

        sources_elem = result_elem.find("Sources")
        if sources_elem is None:
            continue

        for source_elem in sources_elem.iter("Source"):
            source_statement = source_elem.get("Statement", "")
            source_method = source_elem.get("Method", "")
            source_ap_elem = source_elem.find("AccessPath")
            source_access_path = source_ap_elem.get("Value", "") if source_ap_elem is not None else ""

            source_info = {
                "statement": source_statement,
                "method": source_method,
                "access_path": source_access_path,
            }

            # Parse the TaintPath within this Source
            path_elements = []
            taint_path_elem = source_elem.find("TaintPath")
            if taint_path_elem is not None:
                for pe in taint_path_elem.iter("PathElement"):
                    pe_statement = pe.get("Statement", "")
                    pe_method = pe.get("Method", "")
                    pe_ap_elem = pe.find("AccessPath")
                    pe_access_path = pe_ap_elem.get("Value", "") if pe_ap_elem is not None else ""
                    path_elements.append({
                        "statement": pe_statement,
                        "method": pe_method,
                        "access_path": pe_access_path,
                    })

            results.append({
                "source": source_info,
                "sink": sink_info,
                "path": path_elements,
            })
    return results


def _detect_flowdroid_version(home: Path, jar: Path) -> str:
    """Detect FlowDroid version from VERSION file, JAR filename, or directory name."""
    # Try VERSION file first (most reliable)
    version_file = home / "VERSION"
    if version_file.is_file():
        ver = version_file.read_text(encoding="utf-8").strip()
        if ver and re.match(r"\d+\.\d+", ver):
            return ver
    # Try version from filename
    name = jar.name
    version_match = re.search(r"(\d+\.\d+\.\d+)", name)
    if version_match:
        return version_match.group(1)
    # Try from parent directory
    for parent in [jar.parent, jar.parent.parent]:
        parent_name = parent.name
        version_match = re.search(r"(\d+\.\d+\.\d+)", parent_name)
        if version_match:
            return version_match.group(1)
    return "unknown"


def _build_flowdroid_command(
    java: Path,
    jar: Path,
    home: Path,
    apk: Path,
    platforms_dir: Path,
    ss_path: Path,
    output_file: Path,
    timeout_seconds: int,
    xmx: str,
    cgalgo: str,
    *,
    no_callbacks: bool = False,
    one_component_at_a_time: bool = False,
    jimple_dir: Path | None = None,
    callgraph_dir: Path | None = None,
    callgraph_only: bool = False,
    jvm_extra_args: list[str] | None = None,
    soot_patches_jar: Path | None = None,
) -> list[str]:
    """Build a FlowDroid command with the specified callgraph algorithm.

    Args:
        cgalgo: "CHA", "RTA", or "SPARK"
        no_callbacks: skip callback analysis for large APKs (reduces callgraph size)
        one_component_at_a_time: analyze one Android component at a time
            (reduces solver complexity, may avoid IFDS solver NPE)
        jimple_dir: if set, export Jimple IR to this directory (--writejimplefiles)
        callgraph_dir: if set, serialize Callgraph to this directory (--callgraphdir)
        callgraph_only: if True, only build callgraph + export Jimple, skip taint
            propagation. Uses -x (--callgraphonly) flag. Removes -cp, -dt, and
            --implicit flags since they are taint-propagation-specific.
        jvm_extra_args: additional JVM flags to insert before -Xmx (e.g.,
            -XX:ActiveProcessorCount=1 for single-threaded solver experiments).
        soot_patches_jar: path to a JAR with patched Soot classes. When
            provided, the patches JAR is prepended to the classpath so its
            classes override the bundled Soot classes (e.g., the
            AbstractHost.getOrComputeTag synchronization fix). This replaces
            the old -Xbootclasspath/p mechanism which is not supported on
            JDK 9+. A -Xlog:class+load=info flag is added so the patch
            loading can be verified from stderr logs.
    """
    # Build JVM arguments list (before the main class or -jar)
    jvm_args: list[str] = []

    # Classpath-first patch loading: when soot-patches.jar is present, we
    # must use -cp (not -jar) so the patches JAR can override bundled Soot
    # classes. The -Xbootclasspath/p mechanism was removed in JDK 9+ and
    # causes JVM exit on JDK 17+.
    use_patches = soot_patches_jar and soot_patches_jar.is_file()
    if use_patches:
        # Add class-load logging ONLY when AMPKIT_VERIFY_SOOT_PATCH=1 is set.
        # This produces 986+ lines / 88KB+ of output even for --help, which
        # is wasteful for production scans. The verification is a one-time
        # check; once confirmed, the classpath-first mechanism is reliable.
        if os.environ.get("AMPKIT_VERIFY_SOOT_PATCH") == "1":
            jvm_args.extend(["-Xlog:class+load=info"])

    # Extra JVM arguments (for experiments: single-thread, fixed heap, etc.)
    if jvm_extra_args:
        jvm_args.extend(jvm_extra_args)

    # Build the command. When soot-patches.jar is present, we MUST use
    # -cp mode (not -jar) because -jar ignores -cp and only uses the
    # JAR's own Class-Path manifest. By prepending the patches JAR to
    # the classpath, Java loads patched classes before the originals.
    main_class = "soot.jimple.infoflow.cmd.MainClass"
    cmd_jar = next(
        (j for j in home.glob("*.jar") if "cmd" in j.name and "dependencies" in j.name),
        None,
    )
    if use_patches:
        # Always use -cp mode when patches are present, regardless of
        # whether a fat JAR is available. Prepend patches JAR to classpath.
        base_cp = _build_classpath(home)
        if cmd_jar:
            # Include the fat JAR in the classpath (it's still needed for
            # all the FlowDroid/Soot dependencies).
            classpath = f"{soot_patches_jar}:{cmd_jar}"
            # Also include any other JARs from lib/ (some setups need them)
            lib_dir = home / "lib"
            if lib_dir.is_dir():
                lib_jars = ":".join(str(j) for j in lib_dir.glob("*.jar"))
                if lib_jars:
                    classpath = f"{soot_patches_jar}:{cmd_jar}:{lib_jars}"
        else:
            classpath = f"{soot_patches_jar}:{base_cp}"
        command = [
            str(java),
            *jvm_args,
            f"-Xmx{xmx}",
            "-classpath", classpath,
            main_class,
        ]
    elif cmd_jar:
        command = [
            str(java),
            *jvm_args,
            f"-Xmx{xmx}",
            "-jar", str(cmd_jar),
        ]
    else:
        classpath = _build_classpath(home)
        command = [
            str(java),
            *jvm_args,
            f"-Xmx{xmx}",
            "-classpath", classpath,
            main_class,
        ]
    command.extend([
        "-a", str(apk.resolve()),
        "-p", str(platforms_dir),
        "-s", str(ss_path),
        "-o", str(output_file),
    ])
    if callgraph_only:
        # Only build callgraph + export Jimple, skip taint propagation.
        # -x: --callgraphonly — build callgraph then terminate.
        # -r: --enablereflection — still useful for callgraph accuracy.
        command.extend([
            "-x",  # --callgraphonly
            "-r",  # --enablereflection
            "--cgalgo", cgalgo,
        ])
    else:
        # Full taint propagation mode
        command.extend([
            "-cp",  # compute taint propagation paths
            "--implicit", "ALL",
            "-r",  # --enablereflection
            "-ne",  # --noexceptions
            "-dt", str(timeout_seconds),
            "--cgalgo", cgalgo,
        ])
    if no_callbacks:
        command.append("--nocallbacks")
    if one_component_at_a_time:
        command.append("--onecomponentatatime")
    # Export Soot intermediate products for LLM consumption
    # -wj: enable Jimple file writing. FlowDroid ignores the argument value;
    #   Soot writes to "sootOutput/" in the working directory (the -home flag).
    #   After FlowDroid completes, run_flowdroid() moves sootOutput/ → jimple_dir.
    # -d: NOT a FlowDroid option; Soot's -d flag is not passed through.
    # -cf: callback serialization (setCallbacksFile), NOT callgraph export.
    #   Callgraph edges are extracted from FlowDroid's stderr via
    #   extract_callgraph_from_stdout() instead.
    if jimple_dir:
        command.extend(["-wj", str(jimple_dir)])
    return command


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
    scenario_source_signatures: list[str] | None = None,
    scenario_id: str = "android.deeplink-webview",
    callgraph_only: bool = False,
) -> tuple[dict[str, Any], list[dict[str, Any]]]:
    """Run FlowDroid on an APK.

    When callgraph_only=True, only builds the callgraph and exports Jimple IR,
    skipping taint propagation entirely. This is the recommended mode when LLM
    reads Jimple + Callgraph to produce taint traces (the IFDS solver's 2-step
    direct paths provide no additional value over LLM's semantic analysis, and
    the solver crashes on large APKs).

    When callgraph_only=False, runs the full IFDS taint solver with CHA-first
    strategy and fallback chain. This is kept for backward compatibility.

    Strategy: CHA-first, with later algorithms only after process failure.
    CHA is the only callgraph algorithm that reliably completes on large APKs
    (336K+ methods, 6 DEX). RTA shares SPARK's PAG and OOMs alongside it.
    A completed CHA zero result is accepted because CHA's conservative
    callgraph is a superset; a more precise graph cannot add reachability.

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
                "errors": ["FlowDroid home/JAR or JDK 17+ unavailable"],
                "producer": {"name": "FlowDroid", "version": "unknown"},
            },
            [],
        )

    # Find Android platforms directory
    appshark_home = ROOT / ".tools/appshark"
    platforms_dir = appshark_home / "config/tools/platforms"
    if not platforms_dir.is_dir():
        return (
            {
                "stage": "flowdroid",
                "status": "unavailable",
                "coverage": "incomplete",
                "elapsed_ms": 0,
                "errors": ["Android platforms directory not found"],
            },
            [],
        )

    # Write source/sink files
    ss_path, _ = write_source_sink_files(
        stage_dir,
        scenario_sink_signatures,
        scenario_source_signatures,
    )
    definition_inventory = source_sink_definition_inventory(ss_path)

    stage_dir = stage_dir.resolve()
    output_file = stage_dir / "flowdroid_results.xml"

    from ampkit_static.pipeline import run_process, write_json
    import logging
    logger = logging.getLogger("ampkit_static.flowdroid")

    # Detect FlowDroid version and set parameters
    version = _detect_flowdroid_version(home, jar)
    xmx = _detect_xmx()
    effective_timeout = 1 if inject_fault == "flowdroid-timeout" else timeout_seconds

    # Auto-detect Soot patches JAR for classpath-first override.
    # The patches JAR is prepended to the classpath in _build_flowdroid_command()
    # so its classes (e.g., AbstractHost) override the bundled Soot versions.
    # Note: the old -Xbootclasspath/p mechanism was removed in JDK 9+.
    soot_patches_jar = ROOT / "tools" / "soot-patches.jar"
    soot_patch_status: dict[str, Any] = {
        "soot_patch_expected": soot_patches_jar.is_file(),
        "soot_patch_loaded": False,
        "soot_patch_source": None,
    }
    if soot_patches_jar.is_file():
        # Verify the patches JAR contains the expected class. This is a
        # lightweight check (no JVM subprocess) that catches corrupt or
        # empty JARs. The classpath-first loading mechanism is reliable
        # on JDK 9+ — no JVM smoke test needed.
        try:
            import zipfile
            with zipfile.ZipFile(soot_patches_jar) as zf:
                has_abstract_host = any(
                    n == "soot/tagkit/AbstractHost.class"
                    for n in zf.namelist()
                )
            if has_abstract_host:
                logger.info(f"FlowDroid: using Soot patches from {soot_patches_jar}")
                soot_patch_status["soot_patch_loaded"] = True
                soot_patch_status["soot_patch_source"] = str(soot_patches_jar)
            else:
                logger.warning(
                    "FlowDroid: soot-patches.jar found but does not contain "
                    "soot.tagkit.AbstractHost — disabling patches"
                )
                soot_patches_jar = None
        except (zipfile.BadZipFile, OSError) as e:
            logger.warning(
                f"FlowDroid: soot-patches.jar not readable ({e}) "
                f"— disabling patches"
            )
            soot_patches_jar = None
    else:
        soot_patches_jar = None

    # ── Callgraph-only mode: build callgraph + Jimple, skip taint propagation ──
    if callgraph_only:
        logger.info(f"FlowDroid: callgraph-only mode (CHA, xmx={xmx})")
        # Clean stale sootOutput from previous run
        stale_soot_output = home / "sootOutput"
        if stale_soot_output.is_dir():
            shutil.rmtree(stale_soot_output, ignore_errors=True)
        # Build command with -x (callgraphonly) flag
        command = _build_flowdroid_command(
            java=java, jar=jar, home=home, apk=apk,
            platforms_dir=platforms_dir, ss_path=ss_path,
            output_file=output_file, timeout_seconds=effective_timeout,
            xmx=xmx, cgalgo="CHA",
            jimple_dir=stage_dir / "jimple",
            callgraph_only=True,
            soot_patches_jar=soot_patches_jar,
        )
        result = run_process(command, cwd=home, timeout_seconds=effective_timeout)
        # Move Jimple output from sootOutput/ to stage_dir/jimple/
        _move_soot_output_to_jimple(home, stage_dir)
        # Write stage output (no taint paths)
        _write_stage_output(
            stage_dir, result, [], [], "CHA", version, xmx,
            diagnostics={
                "callgraph_only": True,
                "attempts": [{"algorithm": "CHA", "outcome": "callgraph_only"}],
            },
        )
        # Collect diagnostics
        diagnostics = flowdroid_runtime_diagnostics(
            result, path_count=0, definition_inventory=definition_inventory,
        )
        diagnostics["callgraph_only"] = True
        diagnostics["attempts"] = [{
            "algorithm": "CHA",
            "outcome": "callgraph_only",
            "exit_code": diagnostics["exit_code"],
            "signal": diagnostics["signal"],
            "oom_confirmed": diagnostics["oom_confirmed"],
            "failure_phase": diagnostics["failure_phase"],
            "failure_phases": diagnostics["failure_phases"],
        }]
        diagnostics["soot_patch_status"] = soot_patch_status
        # Classify via single exit point — same logic as the normal taint path.
        # Without this, exit_code=1 / JVM crash / timeout would still produce
        # ("complete", "complete"), causing false-success for callgraph-first entry.
        status, coverage = _classify_flowdroid_result(
            [],  # callgraph-only never produces taint paths
            diagnostics.get("termination_state"),
            diagnostics,
        )
        # Update attempt outcome based on classification
        if status != "complete":
            diagnostics["attempts"][0]["outcome"] = f"callgraph_only_{status}"
        return (
            {
                "stage": "flowdroid",
                "status": status,
                "coverage": coverage,
                "elapsed_ms": result.get("elapsed_ms", 0),
                "peak_rss_kb": result.get("peak_rss_kb", 0),
                "cache": {"hit": False},
                "path_count": 0,
                "diagnostics": diagnostics,
                "errors": [],
                "producer": {
                    "name": "FlowDroid",
                    "version": version,
                    "jar_sha256": None,
                    "jdk": str(java),
                    "cgalgo": "CHA",
                    "xmx": xmx,
                    "callgraph_only": True,
                },
            },
            [],  # No taint paths — LLM reads Jimple + Callgraph instead
        )

    # ── CHA-first callgraph strategy ──
    # CHA is fastest and most scalable. A successful zero result is terminal;
    # only process/tool failures may advance to a different algorithm.
    cgalgo_used = "CHA"
    # Auto-detect large APKs and enable --nocallbacks to reduce memory pressure.
    # See _is_large_apk() for the diagnostic evidence (89 MB APK, 8.76M CG edges).
    # --nocallbacks reduces CG construction from 319s→83s and avoids the callback
    # expansion that inflates the CHA callgraph. It does NOT reduce peak heap
    # (the IFDS solver dominates regardless), but it cuts wall-clock time 3-4×
    # and increases leak recall (463→486 on the 89 MB APK) because independent
    # component analysis finds more source-sink connections than the merged entry.
    no_callbacks = _is_large_apk(apk)
    if no_callbacks:
        logger.info(
            f"FlowDroid: large APK detected ({apk.stat().st_size / 1024 / 1024:.0f} MB) "
            f"— enabling --nocallbacks to reduce memory pressure"
        )
    all_errors: list[str] = []
    attempt_records: list[dict[str, Any]] = []
    result: dict[str, Any] = {}
    started = time.monotonic()

    for attempt_idx, cgalgo in enumerate(CGALGO_HIERARCHY):
        # Check if we have enough time remaining
        elapsed_so_far = time.monotonic() - started
        remaining = effective_timeout - elapsed_so_far
        if remaining < 60:
            all_errors.append(f"Insufficient time for {cgalgo} attempt (remaining: {remaining:.0f}s)")
            break

        # For CHA, use the full timeout. For subsequent attempts, use remaining time.
        attempt_timeout = int(remaining) if attempt_idx > 0 else effective_timeout

        # Build command
        cgalgo_used = cgalgo
        command = _build_flowdroid_command(
            java=java,
            jar=jar,
            home=home,
            apk=apk,
            platforms_dir=platforms_dir,
            ss_path=ss_path,
            output_file=output_file,
            timeout_seconds=effective_timeout,  # -dt for taint propagation
            xmx=xmx,
            cgalgo=cgalgo,
            no_callbacks=no_callbacks,
            jimple_dir=stage_dir / "jimple",
            callgraph_dir=stage_dir / "callgraph",
            soot_patches_jar=soot_patches_jar,
        )

        # Clean output from previous attempt
        if output_file.is_file():
            output_file.unlink()
        # Clean stale sootOutput from previous run (Soot writes Jimple here)
        stale_soot_output = home / "sootOutput"
        if stale_soot_output.is_dir():
            shutil.rmtree(stale_soot_output, ignore_errors=True)

        logger.info(f"FlowDroid attempt {attempt_idx + 1}: cgalgo={cgalgo}, timeout={attempt_timeout}s, xmx={xmx}")
        result = run_process(command, cwd=home, timeout_seconds=attempt_timeout)
        attempt_diagnostics = flowdroid_runtime_diagnostics(
            result,
            path_count=0,
            definition_inventory=definition_inventory,
        )
        attempt_record = {
            "algorithm": cgalgo + ("+NoCallbacks" if no_callbacks else ""),
            "elapsed_ms": result.get("elapsed_ms", 0),
            "exit_code": result.get("exit_code"),
            "timed_out": attempt_diagnostics["timed_out"],
            "oom": attempt_diagnostics["oom"],
            "type_error": attempt_diagnostics["type_error"],
            "solver_exception": attempt_diagnostics["solver_exception"],
            "failure_phase": attempt_diagnostics["failure_phase"],
            "failure_phases": attempt_diagnostics["failure_phases"],
            "signal": attempt_diagnostics["signal"],
            "oom_confirmed": attempt_diagnostics["oom_confirmed"],
            "runtime_source_count": attempt_diagnostics["runtime_source_count"],
            "runtime_sink_count": attempt_diagnostics["runtime_sink_count"],
            "callgraph_edge_count": attempt_diagnostics["callgraph_edge_count"],
            "zero_path_reason": attempt_diagnostics["zero_path_reason"],
            "no_callbacks": no_callbacks,
            "outcome": "pending",
        }
        attempt_records.append(attempt_record)

        # Check for success
        # Note: type_error (TypePromotionUseVisitor) is a Soot warning from
        # obfuscated third-party libraries (fastjson, gms). It does NOT prevent
        # FlowDroid from producing valid taint results — the solver continues
        # and can complete successfully despite type derivation warnings.
        if (
            not result["timed_out"]
            and result["exit_code"] == 0
            and not attempt_diagnostics["solver_exception"]
            and not attempt_diagnostics["oom"]
        ):
            # Parse results
            raw_paths: list[dict[str, Any]] = []
            if output_file.is_file():
                raw_paths = parse_flowdroid_xml(output_file)

            # Fallback: if XML unavailable, parse stderr for taint paths.
            # FlowDroid logs taint paths to stderr in real-time, even when
            # the XML file is never written (e.g., OOM or crash mid-analysis).
            if not raw_paths and result.get("stderr"):
                raw_paths = parse_flowdroid_stderr(result["stderr"])
                if raw_paths:
                    logger.info(
                        f"FlowDroid: recovered {len(raw_paths)} paths from stderr "
                        f"(XML file not available)"
                    )

            if raw_paths:
                # Found taint paths — classify based on TerminationState
                cgalgo_used = cgalgo
                paths = normalize_flowdroid_results(raw_paths, artifact_sha, scenario_id)
                attempt_record["outcome"] = "paths_found"
                attempt_record["zero_path_reason"] = None
                # Parse TerminationState from XML for authoritative completion check
                term_state = _parse_termination_state(output_file)
                diagnostics = flowdroid_runtime_diagnostics(
                    result,
                    path_count=len(paths),
                    definition_inventory=definition_inventory,
                    termination_state=term_state,
                )
                # Mark type_error as a non-fatal warning in diagnostics
                if attempt_diagnostics.get("type_error"):
                    diagnostics["type_error_warning"] = True
                diagnostics["attempts"] = attempt_records
                diagnostics["soot_patch_status"] = soot_patch_status
                # Classify via single exit point — handles TerminationState != Success
                status, coverage = _classify_flowdroid_result(
                    paths, term_state, diagnostics,
                )
                # Mark partial results for downstream evidence_chain
                if status == "partial":
                    diagnostics["partial_results"] = True
                    diagnostics["partial_results_note"] = (
                        f"Analysis terminated with TerminationState={term_state} "
                        f"but {len(paths)} taint path(s) were recovered"
                    )
                _write_stage_output(
                    stage_dir, result, raw_paths, paths, cgalgo_used, version, xmx,
                    diagnostics,
                )
                _move_soot_output_to_jimple(home, stage_dir)
                return (
                    {
                        "stage": "flowdroid",
                        "status": status,
                        "coverage": coverage,
                        "elapsed_ms": result["elapsed_ms"],
                        "peak_rss_kb": result["peak_rss_kb"],
                        "cache": {"hit": False},
                        "path_count": len(paths),
                        "diagnostics": diagnostics,
                        "errors": all_errors,
                        "producer": {
                            "name": "FlowDroid",
                            "version": version,
                            "jar_sha256": None,
                            "jdk": str(java),
                            "cgalgo": cgalgo_used,
                            "xmx": xmx,
                        },
                    },
                    paths,
                )
            else:
                # No taint paths found. CHA is an over-approximation of the
                # callgraph, so a more precise algorithm cannot add a reachable
                # path. Preserve this complete negative result instead of
                # replacing it with a later RTA/SPARK timeout.
                cgalgo_used = cgalgo
                attempt_record["outcome"] = "complete_no_paths"
                logger.info(
                    f"FlowDroid {cgalgo}: complete with no taint paths"
                )
                break

        # Check for OOM — if we hit OOM, upgrading to more precise algorithms won't help
        stderr = result.get("stderr", "")
        if "OutOfMemoryError" in stderr or "Triggering memory warning" in stderr:
            attempt_record["outcome"] = "oom"
            all_errors.append(f"{cgalgo}: OOM detected")
            logger.warning(f"FlowDroid {cgalgo}: OOM, skipping remaining algorithms")
            break

        # TypePromotionUseVisitor is a Soot warning, not a fatal error.
        # Obfuscated third-party libraries (fastjson, gms) commonly trigger
        # type derivation failures that do not affect the host APK's taint
        # results. Log as warning, do NOT break the algorithm loop — the
        # success check above already handles the result properly.
        if "TypePromotionUseVisitor" in stderr or "failed to handle" in stderr:
            if attempt_record["outcome"] == "pending":
                attempt_record["outcome"] = "type_derivation_warning"
            all_errors.append(f"{cgalgo}: type derivation warning (non-fatal)")
            logger.warning(f"FlowDroid {cgalgo}: type derivation warning — continuing")

        # FlowDroid can exit 0 after an IFDS worker exception. Treat the logs,
        # not only the process code, as authoritative for analysis completion.
        # When the IFDS solver has an internal bug (NPE, ArrayIndexOutOfBounds),
        # upgrading to a more precise callgraph algorithm (RTA/SPARK) cannot fix
        # it — the solver code is the same regardless of the callgraph. Break out
        # of the algorithm loop and let the nocallbacks fallback handle it.
        if attempt_diagnostics["solver_exception"]:
            attempt_record["outcome"] = "solver_exception"
            all_errors.append(f"{cgalgo}: taint solver exception")
            logger.warning(
                f"FlowDroid {cgalgo}: taint solver exception, breaking to fallback"
            )

            # ── CHA solver_exception retry ──
            # ArrayIndexOutOfBoundsException in Soot's IFDS solver is
            # non-deterministic: the same APK with the same parameters may
            # succeed on one run and fail on another. Retry CHA once before
            # falling back to the degraded nocallbacks mode.
            fallback_policy = _fallback_policy(attempt_diagnostics)
            attempt_record["fallback_policy"] = fallback_policy
            if (
                cgalgo == "CHA"
                and not attempt_diagnostics["oom"]
                and fallback_policy["retry_same_cha"]
                and not any(r.get("algorithm") == "CHA-retry" for r in attempt_records)
            ):
                elapsed_so_far = time.monotonic() - started
                remaining = effective_timeout - elapsed_so_far
                if remaining >= 300:  # at least 5 minutes remaining
                    logger.info(
                        "FlowDroid: CHA solver_exception — retrying CHA once "
                        "(AIOOBE is non-deterministic)"
                    )
                    if output_file.is_file():
                        output_file.unlink()
                    command = _build_flowdroid_command(
                        java=java, jar=jar, home=home, apk=apk,
                        platforms_dir=platforms_dir, ss_path=ss_path,
                        output_file=output_file,
                        timeout_seconds=effective_timeout,
                        xmx=xmx, cgalgo="CHA",
                        jimple_dir=stage_dir / "jimple",
                        callgraph_dir=stage_dir / "callgraph",
                        soot_patches_jar=soot_patches_jar,
                    )
                    result = run_process(
                        command, cwd=home,
                        timeout_seconds=int(remaining),
                    )
                    retry_diagnostics = flowdroid_runtime_diagnostics(
                        result,
                        path_count=0,
                        definition_inventory=definition_inventory,
                    )
                    retry_record = {
                        "algorithm": "CHA-retry",
                        "elapsed_ms": result.get("elapsed_ms", 0),
                        "exit_code": result.get("exit_code"),
                        "timed_out": retry_diagnostics["timed_out"],
                        "oom": retry_diagnostics["oom"],
                        "type_error": retry_diagnostics["type_error"],
                        "solver_exception": retry_diagnostics["solver_exception"],
                        "failure_phase": retry_diagnostics["failure_phase"],
                        "failure_phases": retry_diagnostics["failure_phases"],
                        "signal": retry_diagnostics["signal"],
                        "oom_confirmed": retry_diagnostics["oom_confirmed"],
                        "runtime_source_count": retry_diagnostics["runtime_source_count"],
                        "runtime_sink_count": retry_diagnostics["runtime_sink_count"],
                        "callgraph_edge_count": retry_diagnostics["callgraph_edge_count"],
                        "zero_path_reason": retry_diagnostics["zero_path_reason"],
                        "outcome": "pending",
                    }
                    attempt_records.append(retry_record)

                    # Check if retry succeeded
                    if (
                        not result["timed_out"]
                        and result["exit_code"] == 0
                        and not retry_diagnostics["solver_exception"]
                        and not retry_diagnostics["oom"]
                    ):
                        raw_paths: list[dict[str, Any]] = []
                        if output_file.is_file():
                            raw_paths = parse_flowdroid_xml(output_file)
                        if not raw_paths and result.get("stderr"):
                            raw_paths = parse_flowdroid_stderr(result["stderr"])
                            if raw_paths:
                                logger.info(
                                    f"FlowDroid CHA-retry: recovered {len(raw_paths)} "
                                    f"paths from stderr"
                                )
                        if raw_paths:
                            paths = normalize_flowdroid_results(
                                raw_paths, artifact_sha, scenario_id,
                            )
                            retry_record["outcome"] = "paths_found"
                            retry_record["zero_path_reason"] = None
                            cgalgo_used = "CHA-retry"
                            term_state = _parse_termination_state(output_file)
                            diagnostics = flowdroid_runtime_diagnostics(
                                result,
                                path_count=len(paths),
                                definition_inventory=definition_inventory,
                                termination_state=term_state,
                            )
                            if retry_diagnostics.get("type_error"):
                                diagnostics["type_error_warning"] = True
                            diagnostics["attempts"] = attempt_records
                            diagnostics["soot_patch_status"] = soot_patch_status
                            # Classify via single exit point
                            status, coverage = _classify_flowdroid_result(
                                paths, term_state, diagnostics,
                            )
                            if status == "partial":
                                diagnostics["partial_results"] = True
                                diagnostics["partial_results_note"] = (
                                    f"Analysis terminated with TerminationState={term_state} "
                                    f"but {len(paths)} taint path(s) were recovered"
                                )
                            _write_stage_output(
                                stage_dir, result, raw_paths, paths,
                                cgalgo_used, version, xmx, diagnostics,
                            )
                            _move_soot_output_to_jimple(home, stage_dir)
                            return (
                                {
                                    "stage": "flowdroid",
                                    "status": status,
                                    "coverage": coverage,
                                    "elapsed_ms": result["elapsed_ms"],
                                    "peak_rss_kb": result.get("peak_rss_kb", 0),
                                    "cache": {"hit": False},
                                    "path_count": len(paths),
                                    "diagnostics": diagnostics,
                                    "errors": all_errors,
                                    "producer": {
                                        "name": "FlowDroid",
                                        "version": version,
                                        "jar_sha256": None,
                                        "jdk": str(java),
                                        "cgalgo": cgalgo_used,
                                        "xmx": xmx,
                                    },
                                },
                                paths,
                            )
                        else:
                            retry_record["outcome"] = "complete_no_paths"
                            logger.info("FlowDroid CHA-retry: complete with no taint paths")
                    else:
                        retry_record["outcome"] = "failed"
                        if retry_diagnostics["solver_exception"]:
                            all_errors.append("CHA-retry: solver exception")
                        elif result["timed_out"]:
                            all_errors.append("CHA-retry: timed out")
                        elif retry_diagnostics["oom"]:
                            all_errors.append("CHA-retry: OOM")
                        else:
                            all_errors.append("CHA-retry: failed")

            break

        # Timeout or other error
        if result["timed_out"]:
            attempt_record["outcome"] = "timeout"
            all_errors.append(f"{cgalgo}: timed out after {attempt_timeout}s")
            logger.warning(f"FlowDroid {cgalgo}: timed out")
        else:
            attempt_record["outcome"] = "process_error"
            all_errors.append(f"{cgalgo}: exit code {result['exit_code']}")
            logger.warning(f"FlowDroid {cgalgo}: exit code {result['exit_code']}")

    # ── Solver-exception fallback: CHA + nocallbacks + onecomponentatatime ──
    # FlowDroid 2.15.1-patched includes null guards in propagate() and
    # processExit() that prevent the targetVal=null and targets=null NPEs.
    # However, other solver exceptions (e.g., ArrayIndexOutOfBoundsException
    # from Soot's SimpleLocalDefs) can still occur on complex APKs. Skipping
    # callbacks and analyzing one component at a time can reduce the IFDS
    # problem size, at the cost of missing cross-component flows.
    # Skip this fallback if --nocallbacks was already used (large APK auto-detect
    # or a previous attempt). Add onecomponentatatime as the extra downgrade.
    _already_no_callbacks = any(
        r.get("no_callbacks") or "NoCallbacks" in r.get("algorithm", "")
        for r in attempt_records
    )
    _last_fallback_policy = (
        _fallback_policy(attempt_diagnostics) if attempt_records else {
            "retry_same_cha": True, "use_nocallbacks": True,
        }
    )
    if (
        all(
            r.get("solver_exception") or r.get("outcome") == "timeout"
            for r in attempt_records
        )
        and not _already_no_callbacks
        and _last_fallback_policy["use_nocallbacks"]
    ):
        elapsed_so_far = time.monotonic() - started
        remaining = effective_timeout - elapsed_so_far
        if remaining >= 60:
            logger.info("FlowDroid: solver-exception fallback — CHA + nocallbacks + onecomponentatatime")
            command = _build_flowdroid_command(
                java=java, jar=jar, home=home, apk=apk,
                platforms_dir=platforms_dir, ss_path=ss_path,
                output_file=output_file, timeout_seconds=effective_timeout,
                xmx=xmx, cgalgo="CHA", no_callbacks=True,
                one_component_at_a_time=True,
                jimple_dir=stage_dir / "jimple",
                callgraph_dir=stage_dir / "callgraph",
                soot_patches_jar=soot_patches_jar,
            )
            if output_file.is_file():
                output_file.unlink()
            result = run_process(command, cwd=home, timeout_seconds=int(remaining))
            cgalgo_used = "CHA+NoCallbacks+OneComponent"
            fallback_diagnostics = flowdroid_runtime_diagnostics(
                result,
                path_count=0,
                definition_inventory=definition_inventory,
            )
            fallback_record = {
                "algorithm": cgalgo_used,
                "elapsed_ms": result.get("elapsed_ms", 0),
                "exit_code": result.get("exit_code"),
                "timed_out": fallback_diagnostics["timed_out"],
                "oom": fallback_diagnostics["oom"],
                "type_error": fallback_diagnostics["type_error"],
                "solver_exception": fallback_diagnostics["solver_exception"],
                "failure_phase": fallback_diagnostics["failure_phase"],
                "failure_phases": fallback_diagnostics["failure_phases"],
                "signal": fallback_diagnostics["signal"],
                "oom_confirmed": fallback_diagnostics["oom_confirmed"],
                "runtime_source_count": fallback_diagnostics["runtime_source_count"],
                "runtime_sink_count": fallback_diagnostics["runtime_sink_count"],
                "callgraph_edge_count": fallback_diagnostics["callgraph_edge_count"],
                "zero_path_reason": fallback_diagnostics["zero_path_reason"],
                "no_callbacks": True,
                "outcome": "pending",
            }
            attempt_records.append(fallback_record)

            # Check for success
            # Note: type_error is a non-fatal Soot warning, see main loop comment.
            if (
                not result["timed_out"]
                and result.get("exit_code") == 0
                and not fallback_diagnostics["solver_exception"]
                and not fallback_diagnostics["oom"]
            ):
                if output_file.is_file():
                    raw_paths = parse_flowdroid_xml(output_file)
                else:
                    raw_paths = []
                # Fallback: parse stderr for taint paths when XML unavailable
                if not raw_paths and result.get("stderr"):
                    raw_paths = parse_flowdroid_stderr(result["stderr"])
                    if raw_paths:
                        logger.info(
                            f"FlowDroid: recovered {len(raw_paths)} paths from stderr "
                            f"(fallback attempt, XML file not available)"
                        )
                if raw_paths:
                    paths = normalize_flowdroid_results(raw_paths, artifact_sha, scenario_id)
                    fallback_record["outcome"] = "paths_found"
                    fallback_record["zero_path_reason"] = None
                    term_state = _parse_termination_state(output_file)
                    diagnostics = flowdroid_runtime_diagnostics(
                        result,
                        path_count=len(paths),
                        definition_inventory=definition_inventory,
                        termination_state=term_state,
                    )
                    if fallback_diagnostics.get("type_error"):
                        diagnostics["type_error_warning"] = True
                    diagnostics["attempts"] = attempt_records
                    diagnostics["soot_patch_status"] = soot_patch_status
                    # Classify via single exit point
                    status, coverage = _classify_flowdroid_result(
                        paths, term_state, diagnostics,
                    )
                    if status == "partial":
                        diagnostics["partial_results"] = True
                        diagnostics["partial_results_note"] = (
                            f"Analysis terminated with TerminationState={term_state} "
                            f"but {len(paths)} taint path(s) were recovered"
                        )
                    _write_stage_output(
                        stage_dir, result, raw_paths, paths, cgalgo_used, version, xmx,
                        diagnostics,
                    )
                    _move_soot_output_to_jimple(home, stage_dir)
                    return (
                        {
                            "stage": "flowdroid",
                            "status": status,
                            "coverage": coverage,
                            "elapsed_ms": result["elapsed_ms"],
                            "peak_rss_kb": result.get("peak_rss_kb", 0),
                            "cache": {"hit": False},
                            "path_count": len(paths),
                            "diagnostics": diagnostics,
                            "errors": all_errors,
                            "producer": {
                                "name": "FlowDroid",
                                "version": version,
                                "jar_sha256": None,
                                "jdk": str(java),
                                "cgalgo": cgalgo_used,
                                "xmx": xmx,
                            },
                        },
                        paths,
                    )
                else:
                    fallback_record["outcome"] = "complete_no_paths"
                    logger.info("FlowDroid CHA+NoCallbacks+OneComponent: complete with no taint paths")
            else:
                fallback_record["outcome"] = "failed"
                if fallback_diagnostics["solver_exception"]:
                    all_errors.append("CHA+NoCallbacks+OneComponent: solver exception")
                elif result["timed_out"]:
                    all_errors.append("CHA+NoCallbacks+OneComponent: timed out")
                else:
                    all_errors.append("CHA+NoCallbacks+OneComponent: failed")

    # ── Legacy fallback: CHA + nocallbacks (for timeout/OOM scenarios) ──
    # Re-check attempt_records — the solver-exception fallback above may have
    # already added a NoCallbacks attempt.
    _already_no_callbacks_now = any(
        r.get("no_callbacks") or "NoCallbacks" in r.get("algorithm", "")
        for r in attempt_records
    )
    if cgalgo_used != "CHA" or result.get("timed_out") or result.get("exit_code", -1) != 0:
        # Skip if we already tried --nocallbacks (large APK auto-detect or
        # solver-exception fallback above)
        if not _already_no_callbacks_now and _last_fallback_policy["use_nocallbacks"]:
            elapsed_so_far = time.monotonic() - started
            remaining = effective_timeout - elapsed_so_far
            if remaining >= 60:
                logger.info("FlowDroid: last resort — CHA with --nocallbacks")
                command = _build_flowdroid_command(
                    java=java, jar=jar, home=home, apk=apk,
                    platforms_dir=platforms_dir, ss_path=ss_path,
                    output_file=output_file, timeout_seconds=effective_timeout,
                    xmx=xmx, cgalgo="CHA", no_callbacks=True,
                    jimple_dir=stage_dir / "jimple",
                    callgraph_dir=stage_dir / "callgraph",
                    soot_patches_jar=soot_patches_jar,
                )
                if output_file.is_file():
                    output_file.unlink()
                result = run_process(command, cwd=home, timeout_seconds=int(remaining))
                cgalgo_used = "CHA+NoCallbacks"
                fallback_diagnostics = flowdroid_runtime_diagnostics(
                    result,
                    path_count=0,
                    definition_inventory=definition_inventory,
                )
                attempt_records.append({
                    "algorithm": cgalgo_used,
                    "elapsed_ms": result.get("elapsed_ms", 0),
                    "exit_code": result.get("exit_code"),
                    "timed_out": fallback_diagnostics["timed_out"],
                    "oom": fallback_diagnostics["oom"],
                    "type_error": fallback_diagnostics["type_error"],
                    "solver_exception": fallback_diagnostics["solver_exception"],
                    "failure_phase": fallback_diagnostics["failure_phase"],
                    "failure_phases": fallback_diagnostics["failure_phases"],
                    "signal": fallback_diagnostics["signal"],
                    "oom_confirmed": fallback_diagnostics["oom_confirmed"],
                    "runtime_source_count": fallback_diagnostics["runtime_source_count"],
                    "runtime_sink_count": fallback_diagnostics["runtime_sink_count"],
                    "callgraph_edge_count": fallback_diagnostics["callgraph_edge_count"],
                    "zero_path_reason": fallback_diagnostics["zero_path_reason"],
                    "no_callbacks": True,
                    "outcome": (
                        "complete"
                        if not fallback_diagnostics["timed_out"]
                        and not fallback_diagnostics["solver_exception"]
                        and result.get("exit_code") == 0
                        else "failed"
                    ),
                })
                if result["timed_out"] or result["exit_code"] != 0:
                    all_errors.append("CHA+NoCallbacks: failed")

    # ── Final result ──
    raw_paths: list[dict[str, Any]] = []
    if output_file.is_file():
        raw_paths = parse_flowdroid_xml(output_file)

    # Fallback: parse stderr for taint paths when XML unavailable.
    # This is the last resort — if no attempt produced an XML file,
    # we can still recover taint paths from FlowDroid's stderr logs.
    recovered_from_stderr = False
    if not raw_paths and result.get("stderr"):
        raw_paths = parse_flowdroid_stderr(result["stderr"])
        if raw_paths:
            recovered_from_stderr = True
            logger.info(
                f"FlowDroid: recovered {len(raw_paths)} paths from stderr "
                f"(final fallback, XML file not available)"
            )

    paths = normalize_flowdroid_results(raw_paths, artifact_sha, scenario_id)

    # Parse TerminationState from the XML output.
    # This is the authoritative indicator of whether the analysis completed
    # normally. Known values: "Success", "DataFlowOutOfMemory",
    # "DataFlowTimeout". When the solver crashes (AIOOBE), the XML may
    # not be written at all, in which case TerminationState is None.
    termination_state = _parse_termination_state(output_file)

    diagnostics = flowdroid_runtime_diagnostics(
        result,
        path_count=len(paths),
        definition_inventory=definition_inventory,
        termination_state=termination_state,
    )
    diagnostics["attempts"] = attempt_records
    diagnostics["soot_patch_status"] = soot_patch_status

    # Mark stderr recovery in diagnostics
    if recovered_from_stderr:
        diagnostics["recovered_from_stderr"] = True
        diagnostics["recovery_note"] = (
            "Taint paths recovered from stderr logs because "
            "XML output was not written (analysis may have been "
            "interrupted by OOM or crash)"
        )

    # Mark partial results: when TerminationState != Success but we have
    # taint paths, these are partial results from an interrupted analysis.
    if termination_state is not None and termination_state != "Success" and len(paths) > 0:
        diagnostics["partial_results"] = True
        diagnostics["partial_results_note"] = (
            f"Analysis terminated with TerminationState={termination_state} "
            f"but {len(paths)} taint path(s) were recovered"
        )

    # Classify via single exit point — consistent with early-return blocks.
    # This replaces the previous inline `complete` flag logic.
    status, coverage = _classify_flowdroid_result(
        paths, termination_state, diagnostics,
    )

    _write_stage_output(
        stage_dir, result, raw_paths, paths, cgalgo_used, version, xmx,
        diagnostics,
    )

    # ── Post-process: move Soot's sootOutput/ → stage_dir/jimple/ ──
    _move_soot_output_to_jimple(home, stage_dir)

    return (
        {
            "stage": "flowdroid",
            "status": status,
            "coverage": coverage,
            "elapsed_ms": result["elapsed_ms"],
            "peak_rss_kb": result.get("peak_rss_kb", 0),
            "cache": {"hit": False},
            "path_count": len(paths),
            "diagnostics": diagnostics,
            "errors": all_errors,
            "producer": {
                "name": "FlowDroid",
                "version": version,
                "jar_sha256": None,
                "jdk": str(java),
                "cgalgo": cgalgo_used,
                "xmx": xmx,
            },
        },
        paths,
    )


def _move_soot_output_to_jimple(home: Path, stage_dir: Path) -> None:
    """Move Soot's sootOutput/ directory to stage_dir/jimple/.

    Soot writes Jimple files to "sootOutput/" in the working directory
    (FlowDroid's -home flag). The -wj flag enables writing, but the
    -d flag (Soot's output dir) is not passed through by FlowDroid.
    Move the output to the expected location for LLM consumption.
    """
    jimple_dest = stage_dir / "jimple"
    soot_output_dir = home / "sootOutput"
    if soot_output_dir.is_dir() and any(soot_output_dir.rglob("*.jimple")):
        jimple_dest.mkdir(parents=True, exist_ok=True)
        for jf in soot_output_dir.rglob("*.jimple"):
            dest = jimple_dest / jf.relative_to(soot_output_dir)
            dest.parent.mkdir(parents=True, exist_ok=True)
            shutil.move(str(jf), str(dest))
        import logging as _logging
        _logging.getLogger("ampkit_static.flowdroid").info(
            f"FlowDroid: moved Jimple output from {soot_output_dir} → {jimple_dest}"
        )


def _write_stage_output(
    stage_dir: Path,
    result: dict[str, Any],
    raw_paths: list[dict[str, Any]],
    paths: list[dict[str, Any]],
    cgalgo: str,
    version: str,
    xmx: str,
    diagnostics: dict[str, Any] | None = None,
) -> None:
    """Write FlowDroid stage output files."""
    from ampkit_static.pipeline import write_json
    stage_dir.mkdir(parents=True, exist_ok=True)
    (stage_dir / "stdout.txt").write_text(result.get("stdout", ""), encoding="utf-8")
    (stage_dir / "stderr.txt").write_text(result.get("stderr", ""), encoding="utf-8")
    write_json(stage_dir / "results.json", {
        "paths": raw_paths,
        "normalized_count": len(paths),
        "elapsed_ms": result.get("elapsed_ms", 0),
        "cgalgo": cgalgo,
        "version": version,
        "xmx": xmx,
        "diagnostics": diagnostics or {},
    })
    # Verify Jimple output was written (Soot writes during transformation,
    # before taint analysis, so it should exist even if solver fails).
    import logging as _logging
    _logger = _logging.getLogger("ampkit_static.flowdroid")
    jimple_dir = stage_dir / "jimple"
    if jimple_dir.is_dir():
        jimple_count = sum(1 for _ in jimple_dir.rglob("*.jimple"))
        if jimple_count:
            _logger.info(f"FlowDroid: Jimple output written — {jimple_count} files in {jimple_dir}")
        else:
            _logger.warning(f"FlowDroid: Jimple directory exists but is empty — {jimple_dir}")
    else:
        _logger.warning("FlowDroid: Jimple directory not created — Soot may not have written output files")


# ─── CallGraph edge export for LLM trace verification (DEC-028) ───


def export_callgraph_edges(
    apk: Path,
    stage_dir: Path,
    *,
    flowdroid_home: Path | None = None,
    platforms_dir: Path | None = None,
    source_sink_file: Path | None = None,
    timeout_seconds: int = 600,
) -> Path | None:
    """Export CallGraph edges from Soot's memory to JSON for LLM trace verification.

    This runs the CallGraphExporter Java program as a separate subprocess.
    The Java program uses FlowDroid's SetupApplication API to build the
    callgraph and export edges involving source/sink methods to JSON.

    The exported JSON is used by callgraph_verifier.py to verify LLM's
    structured method signatures against the CallGraph.

    Why a separate Java program: FlowDroid's -jar mode doesn't support adding
    classes to the classpath. We can't inject a SceneTransformer into FlowDroid's
    CLI. A separate Java program that calls FlowDroid's API is the cleanest
    approach.

    Args:
        apk: Path to the APK file.
        stage_dir: Directory to store the callgraph output. The JSON file
            will be written to stage_dir/callgraph_edges.json.
        flowdroid_home: FlowDroid installation directory. If None, uses
            find_flowdroid() to locate it.
        platforms_dir: Android platforms directory. If None, uses the
            default path from AppShark's config.
        source_sink_file: Path to the SourcesAndSinks.txt file. If provided,
            only edges involving source/sink methods are exported.
        timeout_seconds: Process-level timeout in seconds (default: 600).

    Returns:
        Path to the exported JSON file, or None if export failed.
    """
    # Locate FlowDroid
    if flowdroid_home is None:
        home, jar, java = find_flowdroid()
    else:
        home = flowdroid_home
        _, jar, java = find_flowdroid()

    if not home or not jar or not java:
        import logging as _logging
        _logging.getLogger("ampkit_static.flowdroid").warning(
            "CallGraphExporter: FlowDroid not available — skipping callgraph export"
        )
        return None

    # Find Android platforms directory
    if platforms_dir is None:
        platforms_dir = ROOT / ".tools/appshark/config/tools/platforms"

    if not platforms_dir or not platforms_dir.is_dir():
        import logging as _logging
        _logging.getLogger("ampkit_static.flowdroid").warning(
            "CallGraphExporter: platforms directory not found — skipping callgraph export"
        )
        return None

    # Locate the CallGraphExporter.java source
    exporter_src = ROOT / "tools/CallGraphExporter.java"
    if not exporter_src.is_file():
        import logging as _logging
        _logging.getLogger("ampkit_static.flowdroid").warning(
            f"CallGraphExporter: source not found at {exporter_src} — skipping"
        )
        return None

    # Compile CallGraphExporter.java if not already compiled
    exporter_class = ROOT / "tools/CallGraphExporter.class"
    if not exporter_class.is_file() or exporter_src.stat().st_mtime > exporter_class.stat().st_mtime:
        import logging as _logging
        _logging.getLogger("ampkit_static.flowdroid").info(
            "CallGraphExporter: compiling Java source"
        )
        # Build classpath from FlowDroid's JARs
        classpath = _build_classpath(home)
        compile_cmd = [
            str(java).replace("java", "javac"),
            "-cp", classpath,
            "-d", str(ROOT / "tools"),
            str(exporter_src),
        ]
        # Find javac
        javac = str(java).replace("/java", "/javac")
        if not Path(javac).is_file():
            # Try to find javac in the same directory
            javac_parent = Path(java).parent
            javac_path = javac_parent / "javac"
            if javac_path.is_file():
                javac = str(javac_path)
            else:
                _logging.getLogger("ampkit_static.flowdroid").warning(
                    "CallGraphExporter: javac not found — skipping compilation"
                )
                return None

        compile_cmd = [javac, "-cp", classpath, "-d", str(ROOT / "tools"), str(exporter_src)]
        try:
            import subprocess
            compile_result = subprocess.run(
                compile_cmd,
                capture_output=True, text=True, timeout=120,
            )
            if compile_result.returncode != 0:
                _logging.getLogger("ampkit_static.flowdroid").warning(
                    f"CallGraphExporter: compilation failed: {compile_result.stderr[:500]}"
                )
                return None
        except (subprocess.TimeoutExpired, FileNotFoundError) as e:
            _logging.getLogger("ampkit_static.flowdroid").warning(
                f"CallGraphExporter: compilation error: {e}"
            )
            return None

    # Ensure output directory exists
    stage_dir.mkdir(parents=True, exist_ok=True)
    output_json = stage_dir / "callgraph_edges.json"

    # Skip if already exported (cache)
    if output_json.is_file():
        import logging as _logging
        _logging.getLogger("ampkit_static.flowdroid").info(
            f"CallGraphExporter: using cached {output_json}"
        )
        return output_json

    # Build the Java command
    classpath = f"{ROOT / 'tools'}:{_build_classpath(home)}"
    command = [
        str(java),
        f"-Xmx{_detect_xmx()}",
        "-cp", classpath,
        "CallGraphExporter",
        str(apk),
        str(platforms_dir),
        str(output_json),
    ]
    if source_sink_file and source_sink_file.is_file():
        command.append(str(source_sink_file))

    # Run the exporter
    import logging as _logging
    _logger = _logging.getLogger("ampkit_static.flowdroid")
    _logger.info(f"CallGraphExporter: running with timeout={timeout_seconds}s")

    try:
        from ampkit_static.pipeline import run_process
        result = run_process(command, cwd=str(ROOT / "tools"), timeout_seconds=timeout_seconds)

        if result.get("exit_code") != 0:
            _logger.warning(
                f"CallGraphExporter: process failed (exit={result.get('exit_code')}): "
                f"{(result.get('stderr') or '')[:500]}"
            )
            return None

        if not output_json.is_file():
            _logger.warning("CallGraphExporter: output file not created")
            return None

        # Validate the output. CallGraphExporter writes JSONL by default
        # (one {"src","tgt"} per line); json.loads on a JSONL file raises
        # "Extra data: line 2 column 1" even though the export succeeded.
        # Count edges line-by-line instead, so a valid JSONL export is not
        # discarded (the downstream callgraph_verifier.load_callgraph_edges
        # also parses JSONL).
        try:
            edge_count = 0
            with output_json.open("r", encoding="utf-8") as f:
                for line in f:
                    line = line.strip()
                    if not line:
                        continue
                    try:
                        obj = json.loads(line)
                    except json.JSONDecodeError:
                        # Not JSONL — maybe legacy {"edges": [...]}. Fall back
                        # to whole-file parse for the count only.
                        obj = None
                        break
                    if obj and obj.get("src") and obj.get("tgt"):
                        edge_count += 1
            if edge_count == 0:
                # Legacy JSON format ({"edges": [...]}) — recount from that.
                try:
                    data = json.loads(output_json.read_text(encoding="utf-8"))
                    edge_count = len(data.get("edges", []))
                except (json.JSONDecodeError, OSError):
                    edge_count = 0
            _logger.info(f"CallGraphExporter: exported {edge_count} edges to {output_json}")
        except (json.JSONDecodeError, OSError) as e:
            _logger.warning(f"CallGraphExporter: invalid output JSON: {e}")
            return None

        return output_json

    except Exception as e:
        _logger.warning(f"CallGraphExporter: unexpected error: {e}")
        return None
