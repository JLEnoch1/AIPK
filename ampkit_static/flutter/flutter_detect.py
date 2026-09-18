"""Flutter APK detection and Dart snapshot flag inspection.

The AIPK pipeline is Java-centric (JADX / Semgrep / FlowDroid / AppShark) and is
*blind* to Flutter apps: a Flutter AOT APK compiles its Dart business logic to
native machine code in ``lib/<abi>/libapp.so``, which no Java decompiler reads.
Before any Flutter analysis can run we must:

  1. detect that the APK is Flutter (and whether it is AOT or JIT),
  2. determine whether the Dart snapshot is obfuscated — because the whole
     "recover first-party Dart surface from ``libapp.so``" approach only works
     when ``obfuscate`` is absent (see [[flutter-aot-source-recovery]]).

This module is pure logic over the APK's zip entry list and raw bytes; it has no
subprocess or network dependencies, so it is fully unit-testable with synthetic
APKs.
"""
from __future__ import annotations

from dataclasses import dataclass, field
from pathlib import Path
from typing import Any
from zipfile import ZipFile

# Canonical markers of a Flutter app inside an APK.
FLUTTER_ENGINE = "libflutter.so"
FLUTTER_APP = "libapp.so"
FLUTTER_ASSETS = "flutter_assets/"

# AOT vs JIT snapshots. A release (AOT) build ships machine-code snapshots;
# a debug/JIT build ships a Dart kernel blob instead.
AOT_ASSETS = ("isolate_snapshot_data", "snapshot_blob.bin", "vm_snapshot_data")
JIT_ASSETS = ("kernel_blob.bin",)

# Dart snapshot flags. When these appear in the AOT snapshot header, they tell
# us how the snapshot was compiled. ``obfuscate`` present => names/strings are
# mangled and the surface-extraction approach degrades to symbols-only.
SNAPSHOT_FLAG_NAMES = ("product", "obfuscate", "dedup_instructions")


@dataclass
class FlutterTarget:
    """What we know about a Flutter APK before any surface extraction."""

    is_flutter: bool = False
    is_aot: bool = False
    is_obfuscated: bool = False
    abis: list[str] = field(default_factory=list)
    libapp_paths: list[str] = field(default_factory=list)
    flutter_assets: list[str] = field(default_factory=list)
    snapshot_flags: dict[str, bool] = field(default_factory=dict)
    package: str | None = None

    @property
    def analyzable(self) -> bool:
        """Whether the Dart surface is worth extracting (Flutter + AOT)."""
        return self.is_flutter and self.is_aot

    def to_dict(self) -> dict[str, Any]:
        return {
            "is_flutter": self.is_flutter,
            "is_aot": self.is_aot,
            "is_obfuscated": self.is_obfuscated,
            "abis": list(self.abis),
            "libapp_paths": list(self.libapp_paths),
            "flutter_assets": list(self.flutter_assets),
            "snapshot_flags": dict(self.snapshot_flags),
            "package": self.package,
        }


def _looks_like_abi(path: str) -> str | None:
    """Return the ABI name for a ``lib/<abi>/...`` entry, else None."""
    for abi in ("arm64-v8a", "armeabi-v7a", "x86_64", "x86", "armeabi"):
        prefix = f"lib/{abi}/"
        if path.startswith(prefix):
            return abi
    return None


def detect_flutter(apk: Path) -> FlutterTarget:
    """Inspect an APK and classify it as Flutter AOT / JIT / not-Flutter.

    Reads only the zip central directory (namelist) plus the bytes of the AOT
    snapshot asset needed for flag inspection — cheap enough to run as the very
    first stage, before any heavy tooling.
    """
    target = FlutterTarget()
    with ZipFile(apk) as archive:
        names = archive.namelist()

        libapp_paths: list[str] = []
        engine_seen = False
        abis: set[str] = set()
        for name in names:
            base = name.rsplit("/", 1)[-1]
            if base == FLUTTER_APP:
                libapp_paths.append(name)
                abi = _looks_like_abi(name)
                if abi:
                    abis.add(abi)
            elif base == FLUTTER_ENGINE:
                engine_seen = True

        flutter_assets = [n for n in names if n.startswith("assets/" + FLUTTER_ASSETS)]

        target.is_flutter = bool(libapp_paths) and engine_seen
        target.libapp_paths = libapp_paths
        target.abis = sorted(abis)
        target.flutter_assets = flutter_assets

        # AOT iff an isolate/vm snapshot is present; JIT iff a kernel blob is.
        asset_bases = {n.rsplit("/", 1)[-1] for n in flutter_assets}
        target.is_aot = any(a in asset_bases for a in AOT_ASSETS) or (
            not any(a in asset_bases for a in JIT_ASSETS) and bool(libapp_paths)
        )

        # Snapshot flags live in the AOT snapshot blob. Prefer the asset inside
        # flutter_assets; fall back to the first libapp.so (strings leak there).
        if target.is_aot:
            blob = _read_first(archive, flutter_assets, AOT_ASSETS)
            if blob is None and libapp_paths:
                blob = archive.read(libapp_paths[0])
            target.snapshot_flags = inspect_snapshot_flags(blob or b"")
            target.is_obfuscated = target.snapshot_flags.get("obfuscate", False)

    return target


def _read_first(archive: ZipFile, flutter_assets: list[str], wanted: tuple[str, ...]) -> bytes | None:
    """Read the bytes of the first flutter_asset whose basename is in ``wanted``."""
    wanted_set = set(wanted)
    for name in flutter_assets:
        if name.rsplit("/", 1)[-1] in wanted_set:
            return archive.read(name)
    return None


def inspect_snapshot_flags(blob: bytes) -> dict[str, bool]:
    """Scan a Dart snapshot blob for known compile flags.

    These are ASCII strings in the snapshot header. A release build carries
    ``product`` and ``dedup_instructions``; a build compiled with
    ``--obfuscate`` additionally carries ``obfuscate`` (which mangles Dart
    identifiers and defeats symbol-based surface extraction).
    """
    text = blob.decode("latin-1", errors="ignore")
    return {flag: (flag in text) for flag in SNAPSHOT_FLAG_NAMES}
