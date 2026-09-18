"""dart_surface — 薄封装，只读复用 flutter/surface_extract + flutter_detect。

⚠️ 只读契约（IT-11）：`flutter/*` 一行不改；本面只做 zip 读取 + 调用 +
事实整形。`detect_flutter` 的唯一调用点在 context.build_context（§6.8
not_applicable 的单一来源），本面只消费 `ctx.flutter`。

FACTS CONTRACT (design §3.3):
    snapshot_flags: {obfuscate: bool, …}   （W2/G1 输入，镜像 ctx.flutter）
    package_paths / urls / method_channels / pub_cache_leaks: [str]（capped）
    dependencies: [DartDependency.to_dict]（capped；pub_deps 面的输入）
    literal_matches: {literal: [{"loc": "lib/<abi>/libapp.so", "domain": "string"}]}
    string_count: int

退化（§6.3 G1）：obfuscate=true → 本面 failed（附原因）；非 Flutter →
not_applicable（不是 failed，C5/完成标准 12）。
"""
from __future__ import annotations

import re
import zipfile
from typing import TYPE_CHECKING, Any

from ampkit_static.baseline.surfaces import FAILED, SurfaceResult

if TYPE_CHECKING:  # runtime import 会成环，见 context.py 纪律
    from ampkit_static.baseline.context import SampleContext

from ampkit_static.flutter.surface_extract import DartSurface, extract_surface

SURFACE_ID = "dart_surface"

__all__ = ["scan_dart_surface", "merged_dart_surface", "SURFACE_ID"]

_MAX_LIST = 500
_MAX_MATCHES_PER_LITERAL = 10
_MAX_STRING_BLOB_BYTES = 96 * 1024 * 1024

#: (apk_sha256) → merged DartSurface。extract 是 APK 字节的确定性纯函数，
#: memo 只为 pub_deps 面免二次提取（37MB strings 两遍 ≈ 数秒）；不影响可重放。
_SURFACE_MEMO: dict[str, DartSurface | None] = {}


def merged_dart_surface(ctx: "SampleContext") -> DartSurface | None:
    """全部 ABI 的 libapp.so 字符串面合并（deterministic；失败返回 None）。"""
    if ctx.apk_sha256 in _SURFACE_MEMO:
        return _SURFACE_MEMO[ctx.apk_sha256]
    merged: DartSurface | None = None
    try:
        with zipfile.ZipFile(ctx.apk) as archive:
            for libapp_path in sorted(ctx.flutter.libapp_paths):
                try:
                    blob = archive.read(libapp_path)
                except (KeyError, RuntimeError, OSError):
                    continue
                surface = extract_surface(blob)
                merged = surface if merged is None else merged.merge(surface)
    except (zipfile.BadZipFile, OSError):
        merged = None
    _SURFACE_MEMO[ctx.apk_sha256] = merged
    return merged


def _match_literals(surface: DartSurface, literals: frozenset[str] | set[str],
                    ) -> tuple[dict[str, list[dict[str, str]]], bool]:
    """A 域（字符串内容）匹配：单次交替 regex 扫全字符串池。"""
    if not literals:
        return {}, False
    forms = {lit: re.escape(lit) for lit in sorted(literals) if len(lit) >= 4}
    if not forms:
        return {}, False
    pattern = re.compile("|".join(forms.values()))
    escaped_to_literal = {v: k for k, v in forms.items()}
    blob = "\n".join(surface.string_literals)
    truncated = len(blob.encode("utf-8", "replace")) > _MAX_STRING_BLOB_BYTES
    if truncated:
        blob = blob[:_MAX_STRING_BLOB_BYTES]
    matches: dict[str, list[dict[str, str]]] = {}
    for hit in pattern.finditer(blob):
        literal = escaped_to_literal.get(hit.group(0))
        if not literal:
            continue
        bucket = matches.setdefault(literal, [])
        if len(bucket) < _MAX_MATCHES_PER_LITERAL:
            bucket.append({"loc": "libapp.so string pool", "domain": "string"})
    return matches, truncated


def scan_dart_surface(ctx: "SampleContext") -> SurfaceResult:
    if not ctx.flutter.is_flutter or not ctx.flutter.is_aot:
        return SurfaceResult.not_applicable(
            SURFACE_ID, "detect_flutter: is_flutter/is_aot = False（§6.8，非 Flutter 样本）")
    flags = dict(ctx.flutter.snapshot_flags or {})
    if flags.get("obfuscate"):
        return SurfaceResult(
            surface_id=SURFACE_ID, state=FAILED,
            facts={"snapshot_flags": flags},
            scope={"applicable": True, "reason": "obfuscate=true"},
            errors=["Dart 混淆开启（G1）：字符串池不可信，Dart 面退化 —— "
                    "相关记录负面结论按 §6.7 降未检测，正面命中不受阻"],
        )
    surface = merged_dart_surface(ctx)
    if surface is None:
        return SurfaceResult.failed(
            SURFACE_ID, "libapp.so 提取失败（zip 损坏或路径缺失）",
            snapshot_flags=flags)
    literals = set(ctx.scan_specs.get(SURFACE_ID, frozenset()))
    matches, truncated = _match_literals(surface, literals)
    facts: dict[str, Any] = {
        "snapshot_flags": flags,
        "package_paths": surface.package_paths[:_MAX_LIST],
        "urls": surface.urls[:_MAX_LIST],
        "method_channels": surface.method_channels[:200],
        "pub_cache_leaks": surface.pub_cache_leaks[:200],
        "dependencies": [d.to_dict() for d in surface.dependencies[:100]],
        "literal_matches": matches,
        "string_count": len(surface.string_literals),
    }
    return SurfaceResult(
        surface_id=SURFACE_ID,
        facts=facts,
        scope={
            "applicable": True,
            "abis": list(ctx.flutter.abis),
            "libapp_paths": list(ctx.flutter.libapp_paths),
            "literals_searched": len(literals),
            "string_count": len(surface.string_literals),
            "truncated_classes": (["dart_strings"] if truncated else []),
        },
        truncated=truncated,
    )
