"""Sample context for the baseline track — resolved once, read-only everywhere.

Knowledge owned here (design doc §3.1, `docs/design-baseline-compliance.md`):

* APK identity (sha256) — the truth key for fixtures (E2E-02) and caches.
* Toolchain resolution — DEC-032 chain, via `find_tools`.
* Flutter detection — the **single** call site of `detect_flutter()`:
  §6.8 requires one source for the `not_applicable` tri-state, so no surface
  may call it again.
* Scan-cache probe (E1/R12) — baseline never runs jadx/semgrep itself; it
  reuses `ampkit scan` artifacts matched by APK sha256. A cache for a
  *different* APK is worse than none (silent misattribution), so sha mismatch
  ⇒ treated as missing.
* workdir — shared heavy artifacts (apktool tree, pub sources), keyed for
  byte-identical re-runs (验收门 4).

Why a standalone module: `SampleContext` is consumed by every surface; defining
it inside `runner.py` would create a surfaces↔runner import cycle. This module
is the DAG cut point (design §11.3 rule 1).

⚠️ Import discipline: surface modules must import this module under
`if TYPE_CHECKING:` only — `context` imports `surfaces.apk_zip` (for `Limits`)
at runtime, so a runtime back-import would close a cycle.
"""
from __future__ import annotations

import hashlib
import json
import os
from dataclasses import dataclass, field
from pathlib import Path

from ampkit_static.baseline.find_tools import describe_toolchain
from ampkit_static.baseline.surfaces.apk_zip import DEFAULT_LIMITS, Limits
from ampkit_static.flutter.flutter_detect import FlutterTarget, detect_flutter
from ampkit_static.stages.infra import ROOT, cache_root

__all__ = [
    "BaselineError",
    "Toolchain",
    "ScanCacheProbe",
    "SampleContext",
    "build_context",
    "probe_scan_cache",
    "resolve_toolchain",
]


class BaselineError(Exception):
    """User-input-level failure — the only exception type allowed to reach the CLI.

    The CLI catches this and exits 2. Everything below `build_context` is
    error-as-data (SurfaceResult tri-state); see design doc §5.
    """


# ── Toolchain ────────────────────────────────────────────────────────────────

@dataclass(frozen=True)
class Toolchain:
    """Snapshot of DEC-032 tool resolution.

    Missing tools stay in the table as `None` — the report's 工具输出摘要 field
    must show them as unavailable, never silently omit them.
    """

    paths: dict[str, Path | None]
    versions: dict[str, str]

    def get(self, tool: str) -> Path | None:
        return self.paths.get(tool)

    def missing_reason(self, tool: str) -> str | None:
        """Surface helper: `None` when the tool is available, else the failure
        reason to put into `SurfaceResult.failed` (error-as-data — surfaces
        never raise for missing tools, they degrade to `failed`, which blocks
        negative conclusions per §6.7)."""
        if self.paths.get(tool) is not None:
            return None
        return (
            f"{tool} unavailable — searched {tool.upper()}_BIN env, deploy .tools/, "
            f"SDK roots (ANDROID_HOME/ANDROID_SDK_ROOT), PATH (DEC-032)"
        )


def resolve_toolchain() -> Toolchain:
    described = describe_toolchain()
    return Toolchain(
        paths={
            name: (Path(entry["path"]) if entry["status"] == "available" and entry["path"] else None)
            for name, entry in described.items()
        },
        versions={name: entry["version"] for name, entry in described.items()},
    )


# ── Scan-cache probe (E1/R12) ────────────────────────────────────────────────

_CACHE_MISS_HINT = (
    "jadx_semgrep 面不可用：未找到本 APK（sha256 匹配）的 ampkit scan 产物。"
    "先跑 `ampkit scan <apk>`，或用 --cache-dir 指向其输出目录（E1/R12）。"
    "其他取证面的正面命中不受阻塞（§6.7 非对称规则）。"
)


@dataclass(frozen=True)
class ScanCacheProbe:
    """Where `ampkit scan` left this APK's artifacts, if anywhere."""

    found: bool
    scan_output: Path | None
    semgrep_results: Path | None
    jadx_sources: Path | None
    hint: str

    @staticmethod
    def missing(hint: str = _CACHE_MISS_HINT) -> "ScanCacheProbe":
        return ScanCacheProbe(False, None, None, None, hint)


def _output_roots() -> list[Path]:
    """Scan-output roots, same externalization as cli.py `_output_root()`."""
    roots: list[Path] = []
    env = os.environ.get("AMPKIT_OUTPUT_ROOT")
    if env:
        roots.append(Path(env).expanduser())
    roots.append(Path.home() / ".ampkit" / "out")
    return roots


def _jadx_sources(scan_dir: Path) -> Path | None:
    """Resolve the JADX source tree of one scan output via its cache key."""
    completion = scan_dir / "stage/jadx/completion.json"
    if completion.is_file():
        try:
            meta = json.loads(completion.read_text(encoding="utf-8"))
        except (OSError, json.JSONDecodeError):
            meta = {}
        key = (meta.get("cache") or {}).get("key")
        if key:
            sources = cache_root() / "jadx" / str(key) / "sources"
            if sources.is_dir():
                return sources
    local = scan_dir / "stage/jadx/sources"
    return local if local.is_dir() else None


def probe_scan_cache(
    apk_sha256: str,
    *,
    cache_dir: Path | None = None,
    extra_roots: list[Path] | None = None,
) -> ScanCacheProbe:
    """Find the newest `ampkit scan` output whose `run.json.artifact.sha256`
    matches this APK.

    Search order: explicit `cache_dir` hint (short-circuits on match — a hint
    is a user statement, not a candidate) → `extra_roots` (tests) →
    $AMPKIT_OUTPUT_ROOT → ~/.ampkit/out (newest mtime wins). Layouts handled:
    the root itself is a scan dir, `<root>/<scan-dir>`, `<root>/<batch>/<scan-dir>`.
    """
    hinted: list[Path] = []
    if cache_dir is not None:
        hinted.append(Path(cache_dir))
    search: list[Path] = list(extra_roots or [])
    search.extend(_output_roots())

    def _scan_dirs(root: Path) -> list[Path]:
        if (root / "run.json").is_file():
            return [root]
        if not root.is_dir():
            return []
        found = [p.parent for p in root.glob("*/run.json")]
        found += [p.parent for p in root.glob("*/*/run.json")]
        return found

    def _sha_matches(scan_dir: Path) -> bool:
        try:
            meta = json.loads((scan_dir / "run.json").read_text(encoding="utf-8"))
        except (OSError, json.JSONDecodeError):
            return False
        return (meta.get("artifact") or {}).get("sha256") == apk_sha256

    best: tuple[float, Path] | None = None  # (mtime, scan_dir)
    for root in hinted:
        for scan_dir in _scan_dirs(root):
            if _sha_matches(scan_dir):
                best = (float("inf"), scan_dir)  # hint wins over any mtime
                break
        if best is not None:
            break
    if best is None:
        for root in search:
            for scan_dir in _scan_dirs(root):
                if not _sha_matches(scan_dir):
                    continue
                mtime = (scan_dir / "run.json").stat().st_mtime
                if best is None or mtime > best[0]:
                    best = (mtime, scan_dir)

    if best is None:
        return ScanCacheProbe.missing()
    scan_dir = best[1]
    semgrep = scan_dir / "stage/semgrep/results.json"
    jadx = _jadx_sources(scan_dir)
    if not semgrep.is_file() and jadx is None:
        return ScanCacheProbe.missing(
            f"找到 scan 输出 {scan_dir} 但 stage 产物缺失（semgrep/jadx 均不可读）"
        )
    return ScanCacheProbe(
        found=True,
        scan_output=scan_dir,
        semgrep_results=semgrep if semgrep.is_file() else None,
        jadx_sources=jadx,
        hint="",
    )


# ── SampleContext ────────────────────────────────────────────────────────────

@dataclass(frozen=True)
class SampleContext:
    """Everything a surface may need, resolved exactly once per run.

    Frozen by design: surfaces receive this read-only; a surface that mutates
    shared state would break run-to-run reproducibility (验收门 4).

    `scan_specs` carries pack literal lists per surface (判据注入, R10①/D19):
    the runner collects them from the pack; a scanning surface matches them as
    anonymous strings and never learns which record they belong to. The
    literal→record join happens in detectors (criteria knowledge stays there).
    """

    apk: Path
    apk_sha256: str
    tools: Toolchain
    flutter: FlutterTarget
    scan_cache: ScanCacheProbe
    workdir: Path
    limits: Limits = DEFAULT_LIMITS
    fetch_deps: bool = True
    scan_specs: dict[str, frozenset[str]] = field(default_factory=dict)


def _sha256_of(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as handle:
        for chunk in iter(lambda: handle.read(1024 * 1024), b""):
            digest.update(chunk)
    return digest.hexdigest()


def build_context(
    apk: Path,
    output: Path,
    *,
    cache_dir: Path | None = None,
    fetch_deps: bool = True,
    scan_specs: dict[str, frozenset[str]] | None = None,
) -> SampleContext:
    """The only place user-input errors raise (`BaselineError`).

    Below this line every failure is data: tools missing → `Toolchain.paths`
    None; scan cache missing → `ScanCacheProbe.found=False`; surface crashes →
    contained by `run_surfaces`. Design doc §5, one convergence point each.
    """
    apk = Path(apk)
    if not apk.is_file():
        raise BaselineError(f"APK not found: {apk}")
    output = Path(output)
    workdir = output / "stage"
    try:
        workdir.mkdir(parents=True, exist_ok=True)
    except OSError as exc:
        raise BaselineError(f"output directory not writable: {output} ({exc})") from exc
    apk_sha256 = _sha256_of(apk)
    return SampleContext(
        apk=apk,
        apk_sha256=apk_sha256,
        tools=resolve_toolchain(),
        flutter=detect_flutter(apk),
        scan_cache=probe_scan_cache(apk_sha256, cache_dir=cache_dir),
        workdir=workdir,
        fetch_deps=fetch_deps,
        scan_specs=dict(scan_specs or {}),
    )
