"""`elf` surface — ELF symbol/section inspection, pure Python (`struct`).

Implements **动作7** from `docs/findings/2026-09-15-...md` §5 and serves three
baseline records:

  * **3.1.5 Native 层代码加固检测** (`artifact`, polarity `hit_is_safe`) — is
    the `.so` stripped / packed / obfuscated?
  * **3.7.5 未使用编译器堆栈保护技术** (`not_applicable` on Flutter) — the
    decisive fact is *what kind of binary this is*. gpcclient's `libapp.so` had
    exactly 5 symbols, all `_kDart*Snapshot*` ⇒ a Dart AOT snapshot container,
    not a C/C++ compilation product ⇒ stack canaries do not apply. `libflutter.so`
    had 457 symbols and also no `stack_chk`. 默安 reported「不安全(低)」— a
    *method* error, not a finding. External basis: MASTG-TEST-0229 ("The Flutter
    framework does not use stack canaries because of the way Dart mitigates
    buffer overflows") and flutter.dev/reference/security-false-positives
    (MobSF flags any `_chk`-suffixed function, which Dart never emits).
  * **3.1.6 Native 层动态调试检测** (`presence`, polarity `hit_is_safe`) —
    ptrace / TracerPid / `/proc/self/*` anti-debug indicators.

Snapshot *flags* (`product` / `obfuscate` / `dedup_instructions`) are **not**
parsed here — that is `dart_surface`'s job and
`flutter.flutter_detect.inspect_snapshot_flags()` is the authoritative
implementation (DEC-034 read-only reuse). This module contributes the
symbol-based container test only, which keeps slice 1 free of any import into
the `flutter` package.

Why a hand-rolled parser instead of `pyelftools`: slice 1 is specified as
zero-external-dependency (§14), and the required subset is ~150 lines.
"""
from __future__ import annotations

import re
import struct
import zipfile
from dataclasses import dataclass, field
from pathlib import Path, PurePosixPath
from typing import Any

from ampkit_static.baseline.surfaces import (
    FAILED,
    SUCCESS,
    SurfaceResult,
    _compile,
    _compile_bounded,
    _IDENTIFIER_TOKEN_RE,
)

__all__ = ["scan_elf", "inspect_elf_blob", "ElfFacts", "STACK_CHK_SYMBOLS"]

SURFACE_ID = "elf"

ELF_MAGIC = b"\x7fELF"

_SHT_SYMTAB = 2
_SHT_STRTAB = 3
_SHT_DYNSYM = 11
_SHT_DYNAMIC = 6

_PT_LOAD = 1
_PT_GNU_STACK = 0x6474E551
_PT_GNU_RELRO = 0x6474E552
_PF_X = 0x1

_ET_DYN = 3

_DT_BIND_NOW = 24
_DT_FLAGS = 30
_DT_FLAGS_1 = 0x6FFFFFFB
_DF_BIND_NOW = 0x8
_DF_1_NOW = 0x1

#: 3.7.5 — the canary runtime symbols a real C/C++ build imports.
STACK_CHK_SYMBOLS: frozenset[str] = frozenset({
    "__stack_chk_fail", "__stack_chk_guard", "__stack_chk_fail_local",
})

#: Symbols whose presence marks a Dart AOT snapshot container.
DART_SNAPSHOT_PREFIX = "_kDart"
_DART_SNAPSHOT_MARKERS: frozenset[str] = frozenset({
    "_kDartIsolateSnapshotInstructions", "_kDartIsolateSnapshotData",
    "_kDartVmSnapshotData", "_kDartVmSnapshotInstructions",
    "_kDartSnapshotBuildId",
})
#: A `.so` with at most this many symbols, all `_kDart*`, is a snapshot container.
_DART_CONTAINER_MAX_SYMBOLS = 16

#: 3.1.6 — native anti-debug indicators.
ANTI_DEBUG_SYMBOLS: frozenset[str] = frozenset({
    "ptrace", "fork", "waitpid", "wait", "inotify_init", "inotify_add_watch",
    "syscall", "__system_property_get", "dladdr", "dl_iterate_phdr", "mprotect",
    "sigaction", "kill", "getppid",
})
ANTI_DEBUG_STRINGS: tuple[str, ...] = (
    "TracerPid", "/proc/self/status", "/proc/self/mem", "/proc/self/maps",
    "/proc/self/task", "/proc/self/cmdline",
    "/proc/sys/kernel/yama/ptrace_scope", "PTRACE_TRACEME", "kern.boottime",
    "anti-debug", "antidbg", "sysctl",
    # rev8/R2 frida 族（D-A2-5/N26 指令级 xref 实锤：libtiny_magic.so
    # strstr(栈缓冲,"frida") 检测例程 = 活体反 frida 防护）。裸词 frida 走 \b
    # 词边界（N18：blackfriday TLD/日历 Friday 子串假阳教训，evidence-grep-
    # hygiene 铁律2）。⚠️ 三落点耦合：本清单（elf 提取）+ pack 3.1.6
    # detectors.strings（rev8）+ detectors.ANTI_DEBUG_INTENT（smali 门禁
    # detectors.py:272）——单动一处无效（R2 红基线实证）。
    "frida", "frida-server", "frida-agent", "frida-gadget",
    "gum-js-loop", "linjector", "re.frida.server",
)

#: rev8/R3：anti-debug 串**直接正则匹配**，取代旧「枚举全部串再子串过滤
#: （limit=20000）」。旧 count-cap 静默截断（libhigh_available_android.so
#: TracerPid@位次 39,957 活体漏检，N3/N13；byte-cap 落 error 而 count-cap
#: 无信号，违反 never-truncate-silently）。直匹配后字节帽内不存在枚举上限
#: ——截断面从机制上消除；byte-cap（48MB）error signaling 原样保留。
#: 分类规则复用词汇层（B3 同构）：纯标识符 token（TracerPid/sysctl/frida/
#: linjector…）走 \b 词边界；路径/标点 token（/proc/…、anti-debug、
#: re.frida.server、frida-server…）保持子串。
_AD_IDENT_TOKENS = [s for s in ANTI_DEBUG_STRINGS if _IDENTIFIER_TOKEN_RE.fullmatch(s)]
_AD_SUBSTR_TOKENS = [s for s in ANTI_DEBUG_STRINGS if not _IDENTIFIER_TOKEN_RE.fullmatch(s)]


def _as_bytes_pattern(pat: re.Pattern[str] | None) -> re.Pattern[bytes] | None:
    """词汇层 str 模式 → bytes 载体等价迁移（token 全 ASCII，import 期 fail-fast）。
    bytes 模式下 \\b/\\w 只认 ASCII —— 与旧 `_strings` 可打印 run 语义同构
    （0x80+ 字节即 run 分隔符），词边界防线不因载体迁移走样。"""
    if pat is None:
        return None
    return re.compile(pat.pattern.encode("ascii"))


_ANTI_DEBUG_BOUNDED_RE = _as_bytes_pattern(_compile_bounded(_AD_IDENT_TOKENS))
_ANTI_DEBUG_SUBSTR_RE = _as_bytes_pattern(_compile(_AD_SUBSTR_TOKENS))

#: Per-`.so` read cap. gpcclient's `libapp.so` is 37 MB.
_MAX_SO_BYTES = 96 * 1024 * 1024
_MAX_STRINGS_SCAN_BYTES = 48 * 1024 * 1024
_MAX_SYMBOLS_KEPT = 4000


@dataclass
class ElfFacts:
    """One `.so` file's facts."""

    path: str
    abi: str
    size: int
    parsed: bool = False
    elf_class: int = 0                 # 32 | 64
    little_endian: bool = True
    elf_type: str = ""
    machine: str = ""
    is_pie: bool = False
    section_count: int = 0
    has_symtab: bool = False
    has_dynsym: bool = False
    symbol_count: int = 0
    symbol_names: list[str] = field(default_factory=list)
    is_stripped: bool = False
    is_dart_snapshot_container: bool = False
    dart_marker_symbols: list[str] = field(default_factory=list)
    has_stack_chk: bool = False
    stack_chk_symbols: list[str] = field(default_factory=list)
    nx_enabled: bool = False
    relro: str = "none"                # none | partial | full
    anti_debug_symbols: list[str] = field(default_factory=list)
    anti_debug_strings: list[str] = field(default_factory=list)
    errors: list[str] = field(default_factory=list)

    def to_dict(self) -> dict[str, Any]:
        return {
            "path": self.path, "abi": self.abi, "size": self.size,
            "parsed": self.parsed, "elf_class": self.elf_class,
            "elf_type": self.elf_type, "machine": self.machine,
            "is_pie": self.is_pie, "section_count": self.section_count,
            "has_symtab": self.has_symtab, "has_dynsym": self.has_dynsym,
            "symbol_count": self.symbol_count,
            "is_stripped": self.is_stripped,
            "is_dart_snapshot_container": self.is_dart_snapshot_container,
            "dart_marker_symbols": self.dart_marker_symbols,
            "has_stack_chk": self.has_stack_chk,
            "stack_chk_symbols": self.stack_chk_symbols,
            "nx_enabled": self.nx_enabled, "relro": self.relro,
            "anti_debug_symbols": self.anti_debug_symbols,
            "anti_debug_strings": self.anti_debug_strings,
            "errors": self.errors,
            # symbol_names is deliberately omitted from the dict: it can be
            # thousands of entries and the report only needs the derived facts.
            "symbol_names_sample": self.symbol_names[:20],
        }


_MACHINES = {0x28: "ARM", 0xB7: "AArch64", 0x03: "x86", 0x3E: "x86-64", 0xF3: "RISC-V"}


def _strings(blob: bytes, min_run: int = 6, limit: int = 4000) -> list[str]:
    """Printable ASCII runs.

    ⚠️ rev8/R3 后 anti-debug 提取不再经过本函数（直接正则匹配，见
    ``_ANTI_DEBUG_BOUNDED_RE``/``_ANTI_DEBUG_SUBSTR_RE``）——旧调用形态
    ``_strings(scan, limit=20000)`` 的 count-cap 会静默截断（TracerPid@39,957
    活体漏检，N3/N13）。保留本函数仅供诊断/人工取证复用；生产路径禁用
    count-cap 语义（never-truncate-silently）。
    """
    out: list[str] = []
    run = bytearray()
    for byte in blob:
        if 0x20 <= byte < 0x7F:
            run.append(byte)
        else:
            if len(run) >= min_run:
                out.append(run.decode("ascii", "replace"))
                if len(out) >= limit:
                    return out
            run.clear()
    if len(run) >= min_run:
        out.append(run.decode("ascii", "replace"))
    return out


def inspect_elf_blob(path: str, abi: str, blob: bytes) -> ElfFacts:
    """Parse one ELF image. Never raises; problems land in ``errors``."""
    facts = ElfFacts(path=path, abi=abi, size=len(blob))
    if not blob.startswith(ELF_MAGIC):
        facts.errors.append("not an ELF image (bad magic)")
        return facts
    if len(blob) < 64:
        facts.errors.append("ELF header truncated")
        return facts

    facts.elf_class = 64 if blob[4] == 2 else 32
    facts.little_endian = blob[5] == 1
    endian = "<" if facts.little_endian else ">"
    is64 = facts.elf_class == 64

    try:
        if is64:
            (e_type, e_machine, _e_version, _e_entry, e_phoff, e_shoff,
             _e_flags, _e_ehsize, e_phentsize, e_phnum,
             e_shentsize, e_shnum, e_shstrndx) = struct.unpack_from(
                endian + "HHIQQQIHHHHHH", blob, 16)
        else:
            (e_type, e_machine, _e_version, _e_entry, e_phoff, e_shoff,
             _e_flags, _e_ehsize, e_phentsize, e_phnum,
             e_shentsize, e_shnum, e_shstrndx) = struct.unpack_from(
                endian + "HHIIIIIHHHHHH", blob, 16)
    except struct.error as exc:
        facts.errors.append(f"ELF header unpack failed: {exc}")
        return facts

    facts.parsed = True
    facts.elf_type = {1: "REL", 2: "EXEC", 3: "DYN", 4: "CORE"}.get(e_type, f"type_{e_type}")
    facts.machine = _MACHINES.get(e_machine, f"machine_{e_machine}")
    facts.is_pie = (e_type == _ET_DYN)

    # ── program headers: NX / RELRO ──
    has_gnu_stack = False
    stack_executable = False
    has_relro = False
    ph_fmt = endian + ("IIQQQQQQ" if is64 else "IIIIIIII")
    for index in range(e_phnum):
        offset = e_phoff + index * e_phentsize
        try:
            fields = struct.unpack_from(ph_fmt, blob, offset)
        except struct.error:
            break
        if is64:
            p_type, p_flags = fields[0], fields[1]
        else:
            p_type, p_flags = fields[0], fields[6]
        if p_type == _PT_GNU_STACK:
            has_gnu_stack = True
            stack_executable = bool(p_flags & _PF_X)
        elif p_type == _PT_GNU_RELRO:
            has_relro = True
    facts.nx_enabled = has_gnu_stack and not stack_executable
    facts.relro = "partial" if has_relro else "none"

    # ── section headers ──
    sh_fmt = endian + ("IIQQQQIIQQ" if is64 else "IIIIIIIIII")
    sections: list[tuple[int, int, int, int, int]] = []  # type,offset,size,link,entsize
    if e_shoff and e_shnum:
        for index in range(e_shnum):
            offset = e_shoff + index * e_shentsize
            try:
                fields = struct.unpack_from(sh_fmt, blob, offset)
            except struct.error:
                facts.errors.append("section header table truncated")
                break
            if is64:
                sh_type, sh_offset, sh_size, sh_link, sh_entsize = (
                    fields[1], fields[4], fields[5], fields[6], fields[9])
            else:
                sh_type, sh_offset, sh_size, sh_link, sh_entsize = (
                    fields[1], fields[4], fields[5], fields[6], fields[9])
            sections.append((sh_type, sh_offset, sh_size, sh_link, sh_entsize))
    facts.section_count = len(sections)
    facts.has_symtab = any(s[0] == _SHT_SYMTAB for s in sections)
    facts.has_dynsym = any(s[0] == _SHT_DYNSYM for s in sections)
    facts.is_stripped = not facts.has_symtab

    # ── Full RELRO from .dynamic ──
    for sh_type, sh_offset, sh_size, _sh_link, sh_entsize in sections:
        if sh_type != _SHT_DYNAMIC or sh_entsize == 0:
            continue
        entry_size = sh_entsize
        count = min(sh_size // entry_size, 4096)
        for index in range(count):
            base = sh_offset + index * entry_size
            try:
                if is64:
                    d_tag, d_val = struct.unpack_from(endian + "qQ", blob, base)
                else:
                    d_tag, d_val = struct.unpack_from(endian + "iI", blob, base)
            except struct.error:
                break
            if d_tag == 0:
                break
            if d_tag == _DT_BIND_NOW:
                facts.relro = "full" if has_relro else facts.relro
            elif d_tag == _DT_FLAGS and (d_val & _DF_BIND_NOW):
                facts.relro = "full" if has_relro else facts.relro
            elif d_tag == _DT_FLAGS_1 and (d_val & _DF_1_NOW):
                facts.relro = "full" if has_relro else facts.relro
        break

    # ── symbols ──
    names: list[str] = []
    for sh_type, sh_offset, sh_size, sh_link, sh_entsize in sections:
        if sh_type not in (_SHT_SYMTAB, _SHT_DYNSYM):
            continue
        if sh_link >= len(sections):
            continue
        str_type, str_offset, str_size, _l, _e = sections[sh_link]
        if str_type != _SHT_STRTAB:
            continue
        strtab = blob[str_offset:str_offset + str_size]
        entry = sh_entsize or (24 if is64 else 16)
        if entry <= 0:
            continue
        sym_fmt = endian + ("IBBHQQ" if is64 else "IIIBBH")
        for base in range(sh_offset, sh_offset + sh_size, entry):
            try:
                fields = struct.unpack_from(sym_fmt, blob, base)
            except struct.error:
                break
            st_name = fields[0]
            if st_name <= 0 or st_name >= len(strtab):
                continue
            end = strtab.find(b"\x00", st_name)
            if end == -1:
                end = len(strtab)
            name = strtab[st_name:end].decode("utf-8", "replace")
            if name:
                names.append(name)
            if len(names) >= _MAX_SYMBOLS_KEPT:
                facts.errors.append(
                    f"symbol list capped at {_MAX_SYMBOLS_KEPT} — negative "
                    "conclusions on symbol absence are NOT supported"
                )
                break
        if len(names) >= _MAX_SYMBOLS_KEPT:
            break

    unique = sorted(set(names))
    facts.symbol_names = unique
    facts.symbol_count = len(unique)
    facts.dart_marker_symbols = [n for n in unique if n in _DART_SNAPSHOT_MARKERS]
    facts.stack_chk_symbols = [n for n in unique if n in STACK_CHK_SYMBOLS]
    facts.has_stack_chk = bool(facts.stack_chk_symbols)
    facts.anti_debug_symbols = [n for n in unique if n in ANTI_DEBUG_SYMBOLS]

    # 3.1.5 / 3.7.5: Dart AOT snapshot container test (动作7).
    facts.is_dart_snapshot_container = (
        0 < facts.symbol_count <= _DART_CONTAINER_MAX_SYMBOLS
        and all(n.startswith(DART_SNAPSHOT_PREFIX) for n in unique)
    )

    # ── anti-debug strings (direct pattern scan, rev8/R3 — no count-cap) ──
    scan = blob[:_MAX_STRINGS_SCAN_BYTES]
    if len(blob) > len(scan):
        facts.errors.append(
            f"strings scan capped at {_MAX_STRINGS_SCAN_BYTES} bytes of {len(blob)}"
        )
    else:
        found: set[str] = set()
        if _ANTI_DEBUG_BOUNDED_RE is not None:
            found.update(m.group().decode("ascii") for m in _ANTI_DEBUG_BOUNDED_RE.finditer(scan))
        if _ANTI_DEBUG_SUBSTR_RE is not None:
            found.update(m.group().decode("ascii") for m in _ANTI_DEBUG_SUBSTR_RE.finditer(scan))
        facts.anti_debug_strings = sorted(found)
    return facts


def scan_elf(apk: Path) -> SurfaceResult:
    """Inspect every ``lib/<abi>/*.so`` in the APK."""
    apk = Path(apk)
    if not apk.is_file():
        return SurfaceResult.failed(SURFACE_ID, f"APK not found: {apk}")
    try:
        archive = zipfile.ZipFile(apk)
    except (zipfile.BadZipFile, OSError) as exc:
        return SurfaceResult.failed(SURFACE_ID, f"not a readable ZIP: {exc}")

    with archive:
        try:
            infos = [
                i for i in archive.infolist()
                if not i.is_dir() and i.filename.startswith("lib/")
                and i.filename.endswith(".so")
            ]
        except (zipfile.BadZipFile, OSError) as exc:
            return SurfaceResult.failed(SURFACE_ID, f"central directory unreadable: {exc}")

        if not infos:
            return SurfaceResult.not_applicable(
                SURFACE_ID, "APK contains no lib/<abi>/*.so native libraries"
            )

        results: list[ElfFacts] = []
        oversize: list[str] = []
        unreadable: list[str] = []
        truncated = False

        for info in infos:
            parts = info.filename.split("/")
            abi = parts[1] if len(parts) >= 3 else "unknown"
            if info.file_size > _MAX_SO_BYTES:
                oversize.append(info.filename)
                truncated = True
                continue
            try:
                with archive.open(info, "r") as handle:
                    blob = handle.read(_MAX_SO_BYTES + 1)
            except (zipfile.BadZipFile, OSError):
                unreadable.append(info.filename)
                continue
            if len(blob) > _MAX_SO_BYTES:
                oversize.append(info.filename)
                truncated = True
                continue
            results.append(inspect_elf_blob(info.filename, abi, blob))

        if not results:
            return SurfaceResult(
                surface_id=SURFACE_ID, state=FAILED,
                errors=[f"no .so could be read (oversize={len(oversize)}, "
                        f"unreadable={len(unreadable)})"],
                scope={"applicable": True, "so_entries": len(infos)},
                truncated=True,
            )

        abis = sorted({r.abi for r in results})
        dart_containers = [r.path for r in results if r.is_dart_snapshot_container]
        any_parse_failed = [r.path for r in results if not r.parsed]

        scope = {
            "applicable": True,
            "apk_path": str(apk),
            "so_entries": len(infos),
            "so_parsed": len([r for r in results if r.parsed]),
            "abis": abis,
            "all_abis_parsed": not any_parse_failed and not oversize and not unreadable,
            "max_so_bytes": _MAX_SO_BYTES,
            "strings_scan_cap_bytes": _MAX_STRINGS_SCAN_BYTES,
            "symbol_cap": _MAX_SYMBOLS_KEPT,
            "stack_chk_symbol_set": sorted(STACK_CHK_SYMBOLS),
            "dart_marker_set": sorted(_DART_SNAPSHOT_MARKERS),
            "anti_debug_symbol_list_size": len(ANTI_DEBUG_SYMBOLS),
            "anti_debug_string_list_size": len(ANTI_DEBUG_STRINGS),
        }
        if oversize:
            scope["oversize"] = oversize[:20]
        if unreadable:
            scope["unreadable"] = unreadable[:20]
        if any_parse_failed:
            scope["parse_failed"] = any_parse_failed[:20]

        errors: list[str] = []
        for result in results:
            errors.extend(f"{result.path}: {e}" for e in result.errors)
        if oversize:
            errors.append(f"{len(oversize)} .so skipped as oversize")
        if unreadable:
            errors.append(f"{len(unreadable)} .so unreadable")
        if truncated:
            errors.append(
                "ELF inspection truncated — W3_all_abi_parsed is NOT satisfied"
            )

        return SurfaceResult(
            surface_id=SURFACE_ID,
            # A partial parse is still `success` for the libraries that did
            # parse; `scope.all_abis_parsed` tells the matrix whether a
            # *negative* conclusion (W3) is admissible.
            state=SUCCESS,
            facts={
                "libraries": [r.to_dict() for r in results],
                "abis": abis,
                "dart_snapshot_containers": dart_containers,
                "has_dart_snapshot_container": bool(dart_containers),
                "libs_with_stack_chk": [r.path for r in results if r.has_stack_chk],
                "libs_without_stack_chk": [
                    r.path for r in results
                    if not r.has_stack_chk and not r.is_dart_snapshot_container
                ],
                "anti_debug_hits": [
                    {"path": r.path, "symbols": r.anti_debug_symbols,
                     "strings": r.anti_debug_strings}
                    for r in results if r.anti_debug_symbols or r.anti_debug_strings
                ],
                "stripped_libs": [r.path for r in results if r.is_stripped],
                "all_abis_parsed": scope["all_abis_parsed"],
            },
            scope=scope,
            errors=errors,
            truncated=truncated,
        )
