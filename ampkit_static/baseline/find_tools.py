"""Toolchain resolution for the baseline track — DEC-032 compliant.

Every external binary used by a baseline surface must be resolved through this
module. The convention (CLAUDE.md Known Issue #0 / DEC-032) is:

    ``*_BIN`` env var → deploy tree ``.tools/...`` → SDK root (env-declared)
    → ``PATH`` → macOS dev fallback

⚠️ Do **not** hardcode a bare platform path — e.g. the per-user macOS Android
SDK ``build-tools/<ver>/aapt2`` form used by the findings repro. That is
exactly what broke the Linux deploy in DEC-032 (`find_jadx()` returning None →
0 source files → 13 scenarios all `inconclusive`). The SDK-root candidates
below are derived from ``ANDROID_HOME`` / ``ANDROID_SDK_ROOT``, i.e.
env-declared, not hardcoded. The R1 guard test greps this module's raw source
for the forbidden literal, so it must not appear even inside docstrings.

Canonical pattern being mirrored: `stages/jadx.py::find_jadx()`.

Slice-1 note: `apk_zip`, `dex_pack` and `elf` are **pure Python** and need none
of these binaries. This module exists first because requirement R1 makes it a
prerequisite for every later surface (aapt2 for 3.5.4/3.7.2, apksigner for
3.7.6, apktool for the smali surface). APKiD was cut (B3) — packer detection
runs off DEX magic + apktool failure instead (dual-source, §4 `dex` surface).
"""
from __future__ import annotations

import os
from pathlib import Path

from ampkit_static.stages.infra import ROOT, executable, tool_version

__all__ = [
    "find_aapt2",
    "find_apksigner",
    "find_apktool",
    "describe_toolchain",
    "android_sdk_roots",
]


# ── Android SDK roots (env-declared, never hardcoded) ────────────────────────

def android_sdk_roots() -> list[Path]:
    """SDK roots declared via ANDROID_HOME / ANDROID_SDK_ROOT."""
    roots: list[Path] = []
    for var in ("ANDROID_HOME", "ANDROID_SDK_ROOT"):
        value = os.environ.get(var, "").strip()
        if value:
            path = Path(value).expanduser()
            if path.is_dir() and path not in roots:
                roots.append(path)
    return roots


def _version_key(text: str) -> tuple[int, ...]:
    """Sort key for build-tools directory names ('37.0.0' > '9.0.0')."""
    parts: list[int] = []
    for chunk in text.split("."):
        digits = ""
        for char in chunk:
            if char.isdigit():
                digits += char
            else:
                break
        parts.append(int(digits) if digits else 0)
    return tuple(parts) or (0,)


def _build_tools_candidates(binary: str) -> list[Path]:
    """Highest-version-first ``$SDK/build-tools/<ver>/<binary>`` candidates."""
    out: list[Path] = []
    for root in android_sdk_roots():
        build_tools = root / "build-tools"
        if not build_tools.is_dir():
            continue
        try:
            versions = [p for p in build_tools.iterdir() if p.is_dir()]
        except OSError:
            continue
        for version in sorted(versions, key=lambda p: _version_key(p.name), reverse=True):
            out.append(version / binary)
    return out


def _deploy_tree(binary: str, versioned_prefix: str | None = None) -> list[Path]:
    """Deploy-tree candidates: ``.tools/bin/<b>`` then ``.tools/<prefix>-*/…``.

    M3 修复（2026-10-28 结构治理轮）：版本目录按**数值降序**（最高版优先）。
    旧实现 sorted() 字典序升序 → ``executable()`` 取第一个存在者，令
    apktool-2.9.3 压过 apktool-3.0.2（'2'<'3'），与轴2 漂移事故同款形态；
    2.10.x 类版本字典序还会排在 2.9.x 之前。排序键复用同文件
    ``_version_key``（与 ``_build_tools_candidates`` 同源，勿另造轮子）。
    """
    out: list[Path] = [ROOT / ".tools/bin" / binary]
    if versioned_prefix:
        prefix_tag = versioned_prefix + "-"

        def _version_of(path: Path) -> tuple[int, ...]:
            # 版本号位于 .tools 下的目录段（apktool-3.0.2/apktool、
            # android-build-tools-37.0.0/bin/aapt2）；取带前缀的那一段解析。
            for part in path.parts:
                if part.startswith(prefix_tag):
                    return _version_key(part[len(prefix_tag):])
            return (0,)

        for pattern in (
            f".tools/{versioned_prefix}-*/bin/{binary}",
            f".tools/{versioned_prefix}-*/{binary}",
        ):
            out.extend(sorted(ROOT.glob(pattern), key=_version_of, reverse=True))
    return out


# ── Finders ─────────────────────────────────────────────────────────────────

def find_aapt2() -> Path | None:
    """aapt2 — manifest/xmltree/resources dump (3.4.3, 3.4.6, 3.5.4, 3.7.1, 3.7.2)."""
    return executable(
        [
            os.environ.get("AAPT2_BIN", ""),
            *_deploy_tree("aapt2", "android-build-tools"),
            *_build_tools_candidates("aapt2"),
            "aapt2",
            "/opt/homebrew/bin/aapt2",
        ]
    )


def find_apksigner() -> Path | None:
    """apksigner — signature scheme V1/V2/V3 (3.7.6)."""
    return executable(
        [
            os.environ.get("APKSIGNER_BIN", ""),
            *_deploy_tree("apksigner", "android-build-tools"),
            *_build_tools_candidates("apksigner"),
            "apksigner",
            "/opt/homebrew/bin/apksigner",
        ]
    )


def find_apktool() -> Path | None:
    """apktool — smali surface (归属包分析 / new-instance 死代码引用图)."""
    return executable(
        [
            os.environ.get("APKTOOL_BIN", ""),
            *_deploy_tree("apktool", "apktool"),
            "apktool",
            "/opt/homebrew/bin/apktool",
        ]
    )


# ── Reporting ───────────────────────────────────────────────────────────────

_FINDERS = {
    "aapt2": (find_aapt2, ["aapt2", "version"]),
    "apksigner": (find_apksigner, ["apksigner", "version"]),
    "apktool": (find_apktool, ["apktool", "--version"]),
}


def describe_toolchain() -> dict[str, dict[str, str]]:
    """Resolve every baseline tool once, for the report's 工具输出摘要 field.

    A missing tool is reported as ``unavailable`` — never silently ignored. The
    surfaces that need it must then mark themselves ``failed`` (not
    ``not_applicable``), which blocks any negative conclusion for the records
    that depend on them (§6.7).
    """
    report: dict[str, dict[str, str]] = {}
    for name, (finder, version_argv) in _FINDERS.items():
        path = finder()
        if path is None:
            report[name] = {"status": "unavailable", "path": "", "version": "unavailable"}
        else:
            argv = [str(path)] + version_argv[1:]
            report[name] = {
                "status": "available",
                "path": str(path),
                "version": tool_version(argv),
            }
    return report
