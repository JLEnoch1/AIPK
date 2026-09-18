"""`dex_pack` surface — DEX encryption / packer detection, pure Python.

Serves baseline record **3.1.3 DEX 代码加密程度检测** (polarity `hit_is_safe`:
packed/encrypted = 安全, bare DEX = 风险). It is also the source of the
`W1_dex_unpacked` witness prerequisite and the `G2_packed` degradation trigger —
when this surface reports a shell, the `dex`, `smali` and `taint` surfaces are
`failed` and ~22 records lose their negative-conclusion capability.

Empirical basis — `docs/findings/2026-09-15-...md` §3 R3 (a **retracted**
inference, now a regression guard):

    `libA3AEECD8.so` + `assets/A3AEECD8.dex` looked like a shell. The .dex
    magic was `cf77 4cc7` ≠ `dex\\n035\\0`, i.e. an encrypted blob. But the .so
    contains `com/bun/miitmdid` (MSA OAID SDK — 移动安全联盟匿名设备标识符),
    and `classes.dex`~`classes6.dex` totalled 45 MB of valid DEX. Verdict:
    **not packed**; 默安's 3.1.3「不安全(高)」was correct.

So an encrypted blob in `assets/` is *not* by itself evidence of a shell. The
`msa_oaid` guard below encodes that lesson; without it this surface would
reproduce the exact false positive that was already retracted once.
"""
from __future__ import annotations

import re
import zipfile
from dataclasses import dataclass, field
from pathlib import Path, PurePosixPath
from typing import Any

from ampkit_static.baseline.surfaces import FAILED, SUCCESS, SurfaceResult

__all__ = ["scan_dex_pack", "DexFileInfo", "PackerVerdict", "DEX_MAGICS"]

SURFACE_ID = "dex"  # == baseline-pack.json evidence_surfaces[].id (bug-2: was "dex_pack")

#: ``dex\n035\0`` … ``dex\n039\0``
DEX_MAGICS: tuple[bytes, ...] = (
    bytes.fromhex("6465780a30333500"),
    bytes.fromhex("6465780a30333700"),
    bytes.fromhex("6465780a30333800"),
    bytes.fromhex("6465780a30333900"),
)

#: Known shell / hardening native libraries, by exact file name.
SHELL_SO_NAMES: frozenset[str] = frozenset({
    "libDexHelper.so", "libDexHelper-x86.so",          # 爱加密
    "libsecexe.so", "libsecmain.so", "libsecshell.so",  # 梆梆
    "libjiagu.so", "libjiagu_art.so", "libjiagu_a64.so", "libjiagu_x86.so",  # 360
    "libtup.so", "libtosprotection.so",                 # 腾讯乐固
    "libprotectClass.so",                               # 娜迦
    "libbaiduprotect.so",                               # 百度
    "libnesec.so",                                      # 网易易盾
    "libmobisec.so", "libmobisec_y.so",                 # 阿里聚安全
    "libx3g.so", "libxguardian.so", "libAppGuard.so",
    "libkiwi.so", "libNSaferOnly.so", "libnqshield.so", "libegis.so",
    "libshellx-super.2019.so", "libshella-4.1.0.33.so",
    "libDexHelper-a64.so", "libdexjni.so", "libpreverify1.so",
})

#: Known shell payloads parked in ``assets/``.
SHELL_ASSET_NAMES: frozenset[str] = frozenset({
    "bangcle_classes.jar", "secData0.jar", "secShell.jar", "secexe.jar",
    "ijiami.dat", "ijiami_aarxj", "SProtectShell", "classes0.jar",
    "mp.jar", "o0oooOO0oOo.dat", "tencent_stub", "shellApplication",
    "bangcle_classes.zip", "secNeo.dat", "kiwi.dat", "nqshield.dat",
})

#: ``assets/**.dex`` / ``**.jar`` blobs whose magic is not a DEX magic.
_ENCRYPTED_BLOB_SUFFIXES = frozenset({".dex", ".jar", ".zip", ".dat", ".bin", ".so"})

#: MSA OAID SDK markers — see module docstring (findings §3 R3).
MSA_OAID_MARKERS: tuple[bytes, ...] = (
    b"com/bun/miitmdid", b"com.bun.miitmdid", b"miitmdid", b"OAID",
)

_OAID_SO_RE = re.compile(r"^lib[A-Za-z0-9_]{4,16}\.so$")
_MAX_OAID_SCAN_BYTES = 4 * 1024 * 1024


@dataclass
class DexFileInfo:
    """One ``classes*.dex`` entry."""

    name: str
    size: int
    magic_hex: str
    magic_valid: bool
    dex_version: str

    def to_dict(self) -> dict[str, Any]:
        return {
            "name": self.name, "size": self.size, "magic_hex": self.magic_hex,
            "magic_valid": self.magic_valid, "dex_version": self.dex_version,
        }


@dataclass
class PackerVerdict:
    """3.1.3 outcome.

    ``packed`` is a *protection* fact: under `hit_is_safe` polarity, packed →
    安全, not packed → 风险. Do not invert this in the matrix layer.
    """

    packed: bool
    confidence: str            # high | medium | low
    reasons: list[str] = field(default_factory=list)
    shell_indicators: list[str] = field(default_factory=list)
    encrypted_blobs: list[dict[str, Any]] = field(default_factory=list)
    guards_triggered: list[str] = field(default_factory=list)

    def to_dict(self) -> dict[str, Any]:
        return {
            "packed": self.packed, "confidence": self.confidence,
            "reasons": list(self.reasons),
            "shell_indicators": list(self.shell_indicators),
            "encrypted_blobs": list(self.encrypted_blobs),
            "guards_triggered": list(self.guards_triggered),
        }


def _magic_info(blob: bytes) -> tuple[str, bool, str]:
    head = blob[:8]
    magic_hex = head.hex()
    for magic in DEX_MAGICS:
        if head == magic:
            return magic_hex, True, head[4:7].decode("ascii", "replace")
    return magic_hex, False, ""


def _stem_matches_oaid(blob_name: str, so_names: list[str]) -> str | None:
    """Find a ``lib<stem>.so`` sibling for ``assets/<stem>.dex``.

    ``so_names`` are ZIP paths (``lib/arm64-v8a/libX.so``), so the regex has to
    run against the basename, not the full path.
    """
    stem = PurePosixPath(blob_name).stem
    if not stem:
        return None
    for so_name in so_names:
        base = PurePosixPath(so_name).name
        if not _OAID_SO_RE.match(base):
            continue
        if base[:-3].removeprefix("lib") == stem:
            return so_name
    return None


def scan_dex_pack(apk: Path) -> SurfaceResult:
    """Inspect DEX validity and packer indicators.

    Never extracts to disk; reads at most the first 8 bytes of each DEX plus a
    bounded slice of any ``lib*.so`` needed for the OAID guard.
    """
    apk = Path(apk)
    if not apk.is_file():
        return SurfaceResult.failed(SURFACE_ID, f"APK not found: {apk}")
    try:
        archive = zipfile.ZipFile(apk)
    except (zipfile.BadZipFile, OSError) as exc:
        return SurfaceResult.failed(SURFACE_ID, f"not a readable ZIP: {exc}")

    with archive:
        try:
            infos = [i for i in archive.infolist() if not i.is_dir()]
        except (zipfile.BadZipFile, OSError) as exc:
            return SurfaceResult.failed(SURFACE_ID, f"central directory unreadable: {exc}")

        names = [i.filename for i in infos]
        so_names = [n for n in names if n.startswith("lib/") and n.endswith(".so")]
        by_name = {i.filename: i for i in infos}

        # ── classes*.dex headers ──
        dex_infos: list[DexFileInfo] = []
        for name in sorted(n for n in names if re.fullmatch(r"classes\d*\.dex", PurePosixPath(n).name)):
            info = by_name[name]
            try:
                with archive.open(info, "r") as handle:
                    head = handle.read(8)
            except (zipfile.BadZipFile, OSError):
                dex_infos.append(DexFileInfo(name, info.file_size, "", False, ""))
                continue
            magic_hex, valid, version = _magic_info(head)
            dex_infos.append(DexFileInfo(name, info.file_size, magic_hex, valid, version))

        # ── hard indicators ──
        shell_indicators: list[str] = []
        for so_name in so_names:
            base = PurePosixPath(so_name).name
            if base in SHELL_SO_NAMES:
                shell_indicators.append(f"shell_so:{so_name}")
        for name in names:
            base = PurePosixPath(name).name
            if base in SHELL_ASSET_NAMES:
                shell_indicators.append(f"shell_asset:{name}")

        # ── soft indicators: encrypted blobs masquerading as DEX/JAR ──
        encrypted_blobs: list[dict[str, Any]] = []
        for name in names:
            path = PurePosixPath(name)
            if path.suffix.lower() not in _ENCRYPTED_BLOB_SUFFIXES:
                continue
            if re.fullmatch(r"classes\d*\.dex", path.name):
                continue  # already classified above
            if not (name.startswith("assets/") or name.startswith("res/")):
                continue
            info = by_name[name]
            try:
                with archive.open(info, "r") as handle:
                    head = handle.read(8)
            except (zipfile.BadZipFile, OSError):
                continue
            _, valid, _ = _magic_info(head)
            if valid:
                continue
            # A real .so has the ELF magic; anything else that is not a DEX and
            # not a ZIP/JAR is an opaque blob worth reporting.
            kind = "opaque_blob"
            if head[:4] == b"\x7fELF":
                kind = "elf"
            elif head[:2] == b"PK":
                kind = "zip_container"
            encrypted_blobs.append({
                "path": name, "size": info.file_size,
                "magic_hex": head.hex(), "kind": kind,
            })

        # ── guards ──
        guards: list[str] = []
        opaque_non_elf = [
            b for b in encrypted_blobs
            if b["kind"] == "opaque_blob" and b["path"].startswith("assets/")
        ]
        if opaque_non_elf:
            for blob in opaque_non_elf:
                sibling = _stem_matches_oaid(blob["path"], so_names)
                if sibling is None:
                    continue
                try:
                    with archive.open(by_name[sibling], "r") as handle:
                        payload = handle.read(_MAX_OAID_SCAN_BYTES)
                except (zipfile.BadZipFile, OSError):
                    continue
                if any(marker in payload for marker in MSA_OAID_MARKERS):
                    guards.append(f"msa_oaid:{blob['path']}+{sibling}")
                    blob["guard"] = "msa_oaid"
                    blob["kind"] = "msa_oaid_sdk_payload"

        # ── verdict ──
        reasons: list[str] = []
        all_dex_valid = bool(dex_infos) and all(d.magic_valid for d in dex_infos)
        invalid_dex = [d.name for d in dex_infos if not d.magic_valid]
        total_dex_bytes = sum(d.size for d in dex_infos)

        if shell_indicators:
            verdict = PackerVerdict(
                packed=True, confidence="high",
                reasons=[f"known shell artifact: {s}" for s in shell_indicators],
                shell_indicators=shell_indicators,
                encrypted_blobs=encrypted_blobs, guards_triggered=guards,
            )
        elif invalid_dex:
            verdict = PackerVerdict(
                packed=True, confidence="high",
                reasons=[f"classes*.dex with non-DEX magic: {', '.join(invalid_dex)}"],
                encrypted_blobs=encrypted_blobs, guards_triggered=guards,
            )
        elif not dex_infos:
            verdict = PackerVerdict(
                packed=True, confidence="medium",
                reasons=["no top-level classes*.dex — DEX likely relocated by a shell"],
                encrypted_blobs=encrypted_blobs, guards_triggered=guards,
            )
        else:
            unresolved = [
                b for b in opaque_non_elf
                if b.get("kind") != "msa_oaid_sdk_payload"
            ]
            if unresolved and not all_dex_valid:
                verdict = PackerVerdict(
                    packed=True, confidence="medium",
                    reasons=[f"unexplained encrypted blob: {b['path']}" for b in unresolved],
                    encrypted_blobs=encrypted_blobs, guards_triggered=guards,
                )
            elif unresolved:
                # Valid multi-DEX plus an unexplained blob: report for human
                # review rather than flipping the verdict either way.
                verdict = PackerVerdict(
                    packed=False, confidence="low",
                    reasons=[
                        f"classes*.dex all valid ({len(dex_infos)} files, "
                        f"{total_dex_bytes} bytes) but unexplained encrypted "
                        f"blobs remain: {', '.join(b['path'] for b in unresolved)}"
                    ],
                    encrypted_blobs=encrypted_blobs, guards_triggered=guards,
                )
            else:
                reasons = [
                    f"classes*.dex all carry valid DEX magic "
                    f"({len(dex_infos)} files, {total_dex_bytes} bytes)",
                    "no known shell .so / asset artifacts",
                ]
                if guards:
                    reasons.append(
                        "encrypted blob explained by MSA OAID SDK guard: "
                        + ", ".join(guards)
                    )
                verdict = PackerVerdict(
                    packed=False, confidence="high", reasons=reasons,
                    encrypted_blobs=encrypted_blobs, guards_triggered=guards,
                )

        scope = {
            "applicable": True,
            "apk_path": str(apk),
            "dex_files_examined": len(dex_infos),
            "dex_magic_set": [m.hex() for m in DEX_MAGICS],
            "entries_examined": len(infos),
            "shell_so_name_list_size": len(SHELL_SO_NAMES),
            "shell_asset_name_list_size": len(SHELL_ASSET_NAMES),
            "so_files_seen": len(so_names),
            "oaid_scan_cap_bytes": _MAX_OAID_SCAN_BYTES,
        }
        return SurfaceResult(
            surface_id=SURFACE_ID,
            state=SUCCESS,
            facts={
                "verdict": verdict.to_dict(),
                "packed": verdict.packed,
                "confidence": verdict.confidence,
                "dex_files": [d.to_dict() for d in dex_infos],
                "total_dex_bytes": total_dex_bytes,
                "invalid_dex": invalid_dex,
            },
            scope=scope,
        )
