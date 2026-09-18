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
3.1.2b/3.7.6, apktool for the smali surface).
"""
from __future__ import annotations

import os
from pathlib import Path

from ampkit_static.stages.infra import ROOT, executable, tool_version

__all__ = [
    "find_aapt2",
    "find_apkid",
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
    """Deploy-tree candidates: ``.tools/bin/<b>`` then ``.tools/<prefix>-*/…``."""
    out: list[Path] = [ROOT / ".tools/bin" / binary]
    if versioned_prefix:
        for path in sorted(ROOT.glob(f".tools/{versioned_prefix}-*/bin/{binary}")):
            out.append(path)
        for path in sorted(ROOT.glob(f".tools/{versioned_prefix}-*/{binary}")):
            out.append(path)
    return out


# ── Finders ─────────────────────────────────────────────────────────────────

def find_aapt2() -> Path | None:
    """aapt2 — manifest/xmltree/resources dump (3.4.3, 3.4.6, 3.5.4, 3.7.1a, 3.7.2)."""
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
    """apksigner — signature scheme V1/V2/V3 (3.1.2b, 3.7.6)."""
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


def find_apkid() -> Path | None:
    """APKiD — packer / obfuscator fingerprint (3.1.3, 3.1.5)."""
    return executable(
        [
            os.environ.get("APKID_BIN", ""),
            ROOT / ".tools/apkid-venv/bin/apkid",
            *_deploy_tree("apkid", "apkid"),
            "apkid",
        ]
    )


# ── Reporting ───────────────────────────────────────────────────────────────

_FINDERS = {
    "aapt2": (find_aapt2, ["aapt2", "version"]),
    "apksigner": (find_apksigner, ["apksigner", "version"]),
    "apktool": (find_apktool, ["apktool", "--version"]),
    "apkid": (find_apkid, ["apkid", "--version"]),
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
