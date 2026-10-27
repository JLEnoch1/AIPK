"""Dart analysis-surface extraction from a Flutter AOT snapshot.

For an AOT Flutter APK the first-party Dart business logic exists only as
machine code in ``libapp.so`` — there is no JADX-decompilable source. But an
*un-obfuscated* snapshot still leaks a rich, string-based analysis surface:

  - ``package:`` import paths (which packages the app depends on),
  - class / method identifiers (Dart symbol names survive un-obfuscated builds),
  - string literals: URLs, hosts, secrets-looking constants, method-channel names,
  - ``file:///.../.pub-cache/hosted/<host>/<name>-<version>/lib/...`` paths that
    leak the *exact* dependency versions and pub host (see
    [[flutter-aot-source-recovery]]).

This module is a *recall* layer: it enumerates the surface conservatively so the
downstream agentic auditor has something to form hypotheses about. Precision
(the decision that a string is actually a vuln) belongs to the six-gate layer,
not here.
"""
from __future__ import annotations

import re
from dataclasses import dataclass, field
from pathlib import Path
from typing import Any


# Minimum run length for a "string" extracted from raw bytes. Lower => more
# noise; higher => miss short channel names / hosts.
MIN_STRING_LEN = 4

# A printable ASCII string run (mirrors `strings`' default charset, without the
# subprocess dependency).
_STRING_RE = re.compile(rb"[\x20-\x7e]{%d,}" % MIN_STRING_LEN)

# URL-ish string. Keep broad (recall over precision).
_URL_RE = re.compile(r"https?://[^\s\"'<>]{4,}")

# package: import / reference. Dart uses package:<name>/<path>.dart.
_PACKAGE_RE = re.compile(r"\bpackage:[A-Za-z0-9_]+(?:/[A-Za-z0-9_./-]+)?")

# pub-cache path leakage, e.g.
# file:///Users/x/.pub-cache/hosted/pub.flutter-io.cn/http-0.13.5/lib/src/base_client.dart
_PUB_CACHE_RE = re.compile(
    r"file:///[^\s\"']*?\.pub-cache/hosted/([A-Za-z0-9_.:-]+)/([A-Za-z0-9_]+)-([0-9][A-Za-z0-9.+-]*)"
)

# Method-channel names are string literals of the form "com.example/channel".
# We extract candidates, not certainties — the agent verifies the surrounding
# MethodChannel(...) call. Keep it permissive (two segments split by "/").
_CHANNEL_RE = re.compile(r"\b[A-Za-z][A-Za-z0-9_.]{1,63}/[A-Za-z][A-Za-z0-9_./-]{1,63}\b")


@dataclass
class DartDependency:
    """A dependency recovered from a leaked pub-cache path."""

    name: str
    version: str
    pub_host: str
    leaked_path: str

    def to_dict(self) -> dict[str, Any]:
        return {
            "name": self.name,
            "version": self.version,
            "pub_host": self.pub_host,
            "leaked_path": self.leaked_path,
        }


@dataclass
class DartSurface:
    """The string-based analysis surface of one Flutter AOT snapshot."""

    package_paths: list[str] = field(default_factory=list)
    urls: list[str] = field(default_factory=list)
    method_channels: list[str] = field(default_factory=list)
    string_literals: list[str] = field(default_factory=list)
    pub_cache_leaks: list[str] = field(default_factory=list)
    dependencies: list[DartDependency] = field(default_factory=list)

    def to_dict(self) -> dict[str, Any]:
        return {
            "package_paths": list(self.package_paths),
            "urls": list(self.urls),
            "method_channels": list(self.method_channels),
            "string_literals": list(self.string_literals),
            "pub_cache_leaks": list(self.pub_cache_leaks),
            "dependencies": [d.to_dict() for d in self.dependencies],
        }

    def merge(self, other: "DartSurface") -> "DartSurface":
        """Combine two surfaces (e.g. two ABI variants of libapp.so), deduping."""
        return DartSurface(
            package_paths=_dedup(self.package_paths, other.package_paths),
            urls=_dedup(self.urls, other.urls),
            method_channels=_dedup(self.method_channels, other.method_channels),
            string_literals=_dedup(self.string_literals, other.string_literals),
            pub_cache_leaks=_dedup(self.pub_cache_leaks, other.pub_cache_leaks),
            dependencies=_dedup_deps(self.dependencies, other.dependencies),
        )


def _dedup(a: list[str], b: list[str]) -> list[str]:
    seen: set[str] = set()
    out: list[str] = []
    for item in a + b:
        if item not in seen:
            seen.add(item)
            out.append(item)
    return out


def _dedup_deps(a: list[DartDependency], b: list[DartDependency]) -> list[DartDependency]:
    seen: set[tuple[str, str, str]] = set()
    out: list[DartDependency] = []
    for dep in a + b:
        key = (dep.name, dep.version, dep.pub_host)
        if key not in seen:
            seen.add(key)
            out.append(dep)
    return out


def extract_strings(data: bytes, min_len: int = MIN_STRING_LEN) -> list[str]:
    """Extract printable ASCII runs from raw bytes (pure-Python ``strings``)."""
    return [m.group(0).decode("latin-1") for m in _STRING_RE.finditer(data)]


def extract_surface(libapp_bytes: bytes) -> DartSurface:
    """Build a DartSurface from a ``libapp.so`` (or AOT snapshot) byte blob.

    Pure, deterministic, and offline — designed to be unit-tested against
    synthetic blobs whose string content is known.
    """
    strings = extract_strings(libapp_bytes)

    surface = DartSurface()
    surface.string_literals = strings
    surface.package_paths = sorted(set(_PACKAGE_RE.findall("\n".join(strings))))
    # finditer (not search) — a single string run can contain multiple URLs.
    surface.urls = sorted(set(m.group(0) for s in strings for m in _URL_RE.finditer(s)))

    # Method-channel candidates: require the segment join to look channel-like
    # and, to cut obvious false positives, keep only strings with a known
    # channel-ish shape. We stay permissive and let the agent verify.
    channel_candidates: list[str] = []
    for s in strings:
        for m in _CHANNEL_RE.finditer(s):
            channel_candidates.append(m.group(0))
    surface.method_channels = sorted(set(channel_candidates))

    # pub-cache leakage → dependency list.
    leaks: list[str] = []
    deps: list[DartDependency] = []
    for s in strings:
        for m in _PUB_CACHE_RE.finditer(s):
            leak = m.group(0)
            if leak not in leaks:
                leaks.append(leak)
            dep = DartDependency(
                name=m.group(2),
                version=m.group(3),
                pub_host=m.group(1),
                leaked_path=leak,
            )
            if (dep.name, dep.version, dep.pub_host) not in {
                (d.name, d.version, d.pub_host) for d in deps
            }:
                deps.append(dep)
    surface.pub_cache_leaks = leaks
    surface.dependencies = deps

    return surface


def extract_surface_from_file(path: Path) -> DartSurface:
    """Read a ``libapp.so`` file from disk and extract its Dart surface."""
    return extract_surface(path.read_bytes())
