"""CHA Callgraph Edge Exporter — standalone callgraph construction + edge serialization.

This module provides a self-contained function to build a CHA callgraph for an APK
and serialize the edges to JSONL. It is decoupled from:
  - Jimple export (which runs in a separate FlowDroid process with -wj flag)
  - IFDS taint solver (which is opt-in via --enable-ifds)

Key invariant (PLAN-001):
  - Edge export is the PRIMARY output of callgraph construction.
  - Jimple export is OPTIONAL and independent.
  - If edge export succeeds, scan status = complete, regardless of Jimple.

Why a separate module (not flowdroid_adapter.py):
  - flowdroid_adapter.py is 2897 lines and handles the full FlowDroid lifecycle
    (callgraph + IFDS solver + fallback chain + classification). CHA export is
    a simpler, single-purpose operation that should not be buried in that file.
  - The new default pipeline path is CHA+LLM+verify; flowdroid_adapter's IFDS
    logic becomes the opt-in --enable-ifds path. Separating concerns early.

Output format: JSONL
  Each line is a JSON object: {"src": "<method_sig>", "tgt": "<method_sig>"}
  JSONL is preferred over JSON because:
    - Incremental write: no need to hold all edges in memory
    - Streaming read: callgraph_verifier can parse line-by-line
    - Resilient: partial output from a crashed process is still parseable
    - Append-friendly: new edges can be added without rewriting the whole file
"""

from __future__ import annotations

import json
import logging
import os
import subprocess
import time
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parent.parent

logger = logging.getLogger("ampkit_static.cha_exporter")


# ─── Main entry point ───


def export(
    apk: Path,
    stage_dir: Path,
    *,
    flowdroid_home: Path | None = None,
    platforms_dir: Path | None = None,
    source_sink_file: Path | None = None,
    timeout_seconds: int = 600,
) -> ChaExportResult:
    """Build CHA callgraph for an APK and serialize edges to JSONL.

    This invokes CallGraphExporter.java as a subprocess. The Java program
    uses FlowDroid's SetupApplication API to build the CHA callgraph and
    writes edges incrementally to a JSONL file.

    The edge export is independent of Jimple export. If this function
    succeeds (edges > 0), the scan status should be "complete" even if
    a separate Jimple export step fails.

    Args:
        apk: Path to the APK file.
        stage_dir: Directory to store the callgraph output. The JSONL file
            will be written to stage_dir/callgraph_edges.jsonl.
        flowdroid_home: FlowDroid installation directory. If None, uses
            find_flowdroid() from flowdroid_adapter.
        platforms_dir: Android platforms directory. If None, uses the
            default path from AppShark's config.
        source_sink_file: Path to the SourcesAndSinks.txt file. If provided,
            only edges involving source/sink methods are exported.
        timeout_seconds: Process-level timeout in seconds (default: 600).

    Returns:
        ChaExportResult with status, edge_count, path, elapsed_ms, and stderr.
    """
    from ampkit_static.flowdroid_adapter import find_flowdroid, _build_classpath, _detect_xmx

    started = time.monotonic()

    # Locate FlowDroid
    if flowdroid_home is None:
        home, jar, java = find_flowdroid()
    else:
        home = flowdroid_home
        _, jar, java = find_flowdroid()

    if not home or not jar or not java:
        return ChaExportResult(
            status="unavailable",
            edge_count=0,
            path=None,
            elapsed_ms=int((time.monotonic() - started) * 1000),
            stderr="FlowDroid home/JAR or JDK 17+ unavailable",
        )

    # Find Android platforms directory
    if platforms_dir is None:
        platforms_dir = ROOT / ".tools/appshark/config/tools/platforms"

    if not platforms_dir or not platforms_dir.is_dir():
        return ChaExportResult(
            status="unavailable",
            edge_count=0,
            path=None,
            elapsed_ms=int((time.monotonic() - started) * 1000),
            stderr="Android platforms directory not found",
        )

    # Locate and compile CallGraphExporter.java
    exporter_status = _compile_exporter(home, java)
    if exporter_status.error:
        return ChaExportResult(
            status="unavailable",
            edge_count=0,
            path=None,
            elapsed_ms=int((time.monotonic() - started) * 1000),
            stderr=exporter_status.error,
        )

    # Ensure output directory exists
    stage_dir.mkdir(parents=True, exist_ok=True)
    output_jsonl = stage_dir / "callgraph_edges.jsonl"

    # Skip if already exported (cache)
    if output_jsonl.is_file():
        existing_count = _count_jsonl_lines(output_jsonl)
        if existing_count > 0:
            logger.info(f"CHA exporter: using cached {output_jsonl} ({existing_count} edges)")
            return ChaExportResult(
                status="complete",
                edge_count=existing_count,
                path=output_jsonl,
                elapsed_ms=0,
                stderr="",
                cached=True,
            )
        else:
            logger.warning(f"CHA exporter: cached file is empty, re-exporting")
            output_jsonl.unlink(missing_ok=True)

    # Build the Java command
    classpath = f"{ROOT / 'tools'}:{_build_classpath(home)}"
    command = [
        str(java),
        f"-Xmx{_detect_xmx()}",
        "-cp", classpath,
        "CallGraphExporter",
        str(apk),
        str(platforms_dir),
        str(output_jsonl),
    ]
    if source_sink_file and source_sink_file.is_file():
        command.extend(["--source-sink", str(source_sink_file)])

    # Run the exporter
    logger.info(f"CHA exporter: running CallGraphExporter (timeout={timeout_seconds}s)")
    logger.debug(f"CHA exporter: command = {' '.join(command)}")
    logger.debug(f"CHA exporter: output = {output_jsonl}")
    try:
        result = subprocess.run(
            command,
            cwd=str(ROOT / "tools"),
            capture_output=True,
            text=True,
            timeout=timeout_seconds,
        )
        elapsed_ms = int((time.monotonic() - started) * 1000)
        stderr = (result.stderr or "")[:2000]
        stdout = (result.stdout or "")[:2000]

        # Save full logs for debugging
        try:
            (stage_dir / "stdout.txt").write_text(result.stdout or "", encoding="utf-8")
            (stage_dir / "stderr.txt").write_text(result.stderr or "", encoding="utf-8")
        except OSError:
            pass

        if result.returncode != 0:
            logger.warning(
                f"CHA exporter: process failed (exit={result.returncode}): "
                f"{stderr[:500]}"
            )
            return ChaExportResult(
                status="error",
                edge_count=0,
                path=None,
                elapsed_ms=elapsed_ms,
                stderr=stderr,
            )

        if not output_jsonl.is_file():
            logger.warning(
                f"CHA exporter: output file not created (exit={result.returncode}, "
                f"stdout={stdout[:200]}, stderr={stderr[:200]})"
            )
            return ChaExportResult(
                status="error",
                edge_count=0,
                path=None,
                elapsed_ms=elapsed_ms,
                stderr="CallGraphExporter exited 0 but no output file created",
            )

        # Validate and count edges
        edge_count = _count_jsonl_lines(output_jsonl)
        if edge_count == 0:
            logger.warning("CHA exporter: output file is empty (0 edges)")
            return ChaExportResult(
                status="empty",
                edge_count=0,
                path=output_jsonl,
                elapsed_ms=elapsed_ms,
                stderr=stderr,
            )

        logger.info(f"CHA exporter: exported {edge_count} edges to {output_jsonl}")
        return ChaExportResult(
            status="complete",
            edge_count=edge_count,
            path=output_jsonl,
            elapsed_ms=elapsed_ms,
            stderr=stderr,
        )

    except subprocess.TimeoutExpired:
        elapsed_ms = int((time.monotonic() - started) * 1000)
        logger.warning(f"CHA exporter: timed out after {timeout_seconds}s")
        return ChaExportResult(
            status="timeout",
            edge_count=0,
            path=None,
            elapsed_ms=elapsed_ms,
            stderr=f"Process timed out after {timeout_seconds}s",
        )

    except Exception as e:
        elapsed_ms = int((time.monotonic() - started) * 1000)
        logger.warning(f"CHA exporter: unexpected error: {e}")
        return ChaExportResult(
            status="error",
            edge_count=0,
            path=None,
            elapsed_ms=elapsed_ms,
            stderr=str(e),
        )


# ─── Result type ───


class ChaExportResult:
    """Result of CHA callgraph edge export.

    Attributes:
        status: "complete" | "error" | "timeout" | "unavailable" | "empty"
        edge_count: Number of edges in the output JSONL file.
        path: Path to the output JSONL file (None if export failed).
        elapsed_ms: Wall-clock time in milliseconds.
        stderr: Captured stderr from the CallGraphExporter process (truncated).
        cached: True if result was served from cache.
    """

    __slots__ = ("status", "edge_count", "path", "elapsed_ms", "stderr", "cached")

    def __init__(
        self,
        status: str,
        edge_count: int,
        path: Path | None,
        elapsed_ms: int,
        stderr: str,
        cached: bool = False,
    ):
        self.status = status
        self.edge_count = edge_count
        self.path = path
        self.elapsed_ms = elapsed_ms
        self.stderr = stderr
        self.cached = cached

    def is_complete(self) -> bool:
        """True if edges were successfully exported (edge_count > 0)."""
        return self.status == "complete" and self.edge_count > 0

    def to_dict(self) -> dict[str, Any]:
        return {
            "stage": "cha_export",
            "status": self.status,
            "edge_count": self.edge_count,
            "path": str(self.path) if self.path else None,
            "elapsed_ms": self.elapsed_ms,
            "cached": self.cached,
        }


# ─── Helpers ───


class _CompileStatus:
    """Result of CallGraphExporter.java compilation check."""
    __slots__ = ("error",)

    def __init__(self, error: str = ""):
        self.error = error


def _compile_exporter(home: Path, java: Path) -> _CompileStatus:
    """Compile CallGraphExporter.java if not already compiled.

    Returns _CompileStatus with empty error on success, or error message on failure.
    """
    from ampkit_static.flowdroid_adapter import _build_classpath

    exporter_src = ROOT / "tools/CallGraphExporter.java"
    if not exporter_src.is_file():
        return _CompileStatus(f"CallGraphExporter.java not found at {exporter_src}")

    exporter_class = ROOT / "tools/CallGraphExporter.class"
    if exporter_class.is_file() and exporter_src.stat().st_mtime <= exporter_class.stat().st_mtime:
        # Already compiled and up-to-date
        return _CompileStatus()

    logger.info("CHA exporter: compiling CallGraphExporter.java")
    classpath = _build_classpath(home)

    # Find javac
    javac = str(java).replace("/java", "/javac")
    if not Path(javac).is_file():
        javac_parent = Path(java).parent
        javac_path = javac_parent / "javac"
        if javac_path.is_file():
            javac = str(javac_path)
        else:
            return _CompileStatus("javac not found — cannot compile CallGraphExporter")

    compile_cmd = [javac, "-cp", classpath, "-d", str(ROOT / "tools"), str(exporter_src)]
    try:
        result = subprocess.run(
            compile_cmd,
            capture_output=True, text=True, timeout=120,
        )
        if result.returncode != 0:
            return _CompileStatus(f"javac failed: {result.stderr[:500]}")
    except (subprocess.TimeoutExpired, FileNotFoundError) as e:
        return _CompileStatus(f"javac error: {e}")

    return _CompileStatus()


def _count_jsonl_lines(path: Path) -> int:
    """Count non-empty lines in a JSONL file (fast, no JSON parsing)."""
    count = 0
    try:
        with open(path, "r", encoding="utf-8") as f:
            for line in f:
                if line.strip():
                    count += 1
    except OSError:
        return 0
    return count


def load_callgraph_edges_jsonl(jsonl_path: Path) -> dict[str, set[str]]:
    """Load CallGraph edges from a JSONL file into an adjacency list.

    Each line is a JSON object: {"src": "...", "tgt": "..."}

    Returns a dict mapping caller method signatures to sets of callee
    method signatures. Empty dict if file not found or parse error.
    """
    if not jsonl_path.is_file():
        return {}

    adjacency: dict[str, set[str]] = {}
    try:
        with open(jsonl_path, "r", encoding="utf-8") as f:
            for line_num, line in enumerate(f, 1):
                line = line.strip()
                if not line:
                    continue
                try:
                    edge = json.loads(line)
                    src = edge.get("src", "")
                    tgt = edge.get("tgt", "")
                    if src and tgt:
                        adjacency.setdefault(src, set()).add(tgt)
                except json.JSONDecodeError:
                    logger.debug(
                        f"CHA exporter: skipping malformed JSONL line {line_num}: "
                        f"{line[:100]}"
                    )
                    continue
    except OSError as e:
        logger.warning(f"CHA exporter: error reading {jsonl_path}: {e}")
        return {}

    return adjacency
