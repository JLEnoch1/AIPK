"""Evidence surfaces for the baseline track.

A *surface* is one independent way of getting facts out of an APK (unzip
enumeration, ELF parsing, DEX header inspection, …). Records in
`baseline-pack.json` declare which surfaces they need; the matrix combines them
under the **asymmetric rule** (§6.7):

    negative conclusion  → every applicable surface must be `success`
    positive hit         → one surface is enough

Hence `SurfaceState` is tri-state, never a bool. Conflating `failed` with
`not_applicable` breaks C5 (a non-Flutter APK must still get a full 37-item
report): `dart_surface` on a Java-only APK is `not_applicable`, and counting
that as `failed` would push every Dart-dependent record to `未检测`.

`scope` is the absence-witness payload (§6.1 / W6_scope_enumerated). Any record
that wants to emit a *negative* conclusion must copy its surfaces' `scope` into
the report so a reader can see exactly what was searched. This is the mechanism
that catches the 默安 3.5.6 failure — it wrote "搜索 crt, 不存在" while
`assets/ag_sdk_cbg_root.cer` sat in the APK; it had searched one extension out
of twelve.
"""
from __future__ import annotations

import re
from collections.abc import Callable, Iterable
from dataclasses import dataclass, field
from typing import TYPE_CHECKING, Any, Literal

if TYPE_CHECKING:  # runtime back-import would close a cycle — see context.py docstring
    from ampkit_static.baseline.context import SampleContext

__all__ = [
    "SurfaceState",
    "SurfaceResult",
    "SUCCESS",
    "FAILED",
    "NOT_APPLICABLE",
    "THIRD_PARTY_MARKER",
    "is_third_party",
    "CONTENT_CLASSES",
    "SurfaceFn",
    "SURFACE_REGISTRY",
    "run_surfaces",
    "check_registry",
]

SUCCESS = "success"
FAILED = "failed"
NOT_APPLICABLE = "not_applicable"

SurfaceState = Literal["success", "failed", "not_applicable"]

#: 内容类词汇表（§6.1 / W6_scope_enumerated）—— **单一事实源**。
#:
#: 面侧自报 `scope["truncated_classes"]` 只能从这里取名；`detectors.SURFACE_COVERS`
#: （面→能力）与 `detectors._SCOPE_CLASS_HINTS`（pack scope 串→类）用的也是同一批
#: 名字。三处必须同源，否则截断信息会在裁决层静默失效：
#: `matrix.py`/`detectors.class_coverage` 的逻辑是「`truncated_classes is None` →
#: 保守整面阻塞；否则只挡列在里面的类」，所以**写错类名比不写更糟** —— 列表非空
#: 绕过了保守分支，而 `klass in truncated_classes` 又永不命中。
#:
#: 曾发生：smali 自报 `smali_literals`、jadx_semgrep 自报 `semgrep_facts`，两者都
#: 不在词汇表里 → 截断的搜索照样支撑负面结论。闭包守护见
#: `tests/test_baseline_vocabulary.py`。
CONTENT_CLASSES: tuple[str, ...] = (
    "zip_entries",       # 文件名级枚举（apk_zip 恒完整）
    "text_content",      # assets/res 文本内容
    "cert_content",      # 证书扩展名全集的内容级检查
    "binary_content",    # 原始二进制字节深检（.so/.dex/.bks blob）—— 期1 无面可提供
    "native_strings",    # .so 字符串/符号提取（elf 面）
    "dex_text",          # DEX 全量文本化（smali 面 = apktool 反编译）
    "dart_strings",      # libapp.so Dart 字符串池（dart_surface 面）
    "dep_source_text",   # pub 依赖恢复源码（pub_deps 面）
    "manifest_config",   # manifest/xmltree 事实（aapt2 面）
    "resource_config",   # NSC/资源 XML（aapt2 面）
    "signature_schemes", # apksigner V1/V2/V3
    "java_source_patterns",  # JADX+Semgrep facts（jadx_semgrep 面）
)

#: ownership 标注协议 "third_party:<prefix>"（§6.6 标注而非过滤）的单一事实源。
#: 生产方 smali_ownership.classify_path_ownership；消费方 detectors（透传）、
#: matrix._ownership_notes、report 章节② ownership gate。住在词汇层是因为
#: 生产方在最下游 —— 常量放 detectors 会让 surface 反向 import（环）。
THIRD_PARTY_MARKER = "third_party:"


def is_third_party(ownership: str) -> bool:
    return str(ownership).startswith(THIRD_PARTY_MARKER)


# ── 字面量匹配机制（B3/2.1.5 词边界语义）—— 词汇层单一事实源 ────────────────
#
# 生产方 smali_ownership（A 域 const-string 匹配）；rev8/R3 起 elf 面
# （anti-debug 串提取）复用同一分类规则：纯标识符 token 走 `\b` 词边界
# （`DES`⊂`DESCRIPTION`、`frida`⊂`blackfriday` 是子串噪音，两真样本普查实锤，
# docs/findings/2026-09-22-b3-substring-audit.md + N18）；含标点/路径 token
# 保持子串语义（它们在目标载体里就以子串形态出现，属合法命中）。
# 分类规则若与消费方各自演化，词边界防线会单面失效 —— 故住词汇层（N1 同款）。

#: 纯标识符 token 判定（B3）：fullmatch → `\b` 词边界；否则子串。
_IDENTIFIER_TOKEN_RE = re.compile(r"[A-Za-z_][A-Za-z0-9_]*")


def _compile(alternatives: list[str]) -> re.Pattern[str] | None:
    unique = sorted(set(a for a in alternatives if len(a) >= 3))
    if not unique:
        return None
    return re.compile("|".join(re.escape(a) for a in unique))


def _compile_bounded(alternatives: list[str]) -> re.Pattern[str] | None:
    unique = sorted(set(a for a in alternatives if len(a) >= 3))
    if not unique:
        return None
    unique.sort(key=len, reverse=True)   # 长 token 优先（\b 守护下顺序不敏感，稳健而已）
    return re.compile("|".join(rf"\b{re.escape(a)}\b" for a in unique))


@dataclass
class SurfaceResult:
    """One surface's outcome.

    Attributes:
        surface_id: matches `evidence_surfaces[].id` in baseline-pack.json.
        state: tri-state. `failed` means applicable-but-broken (blocks negative
            conclusions); `not_applicable` means it does not apply to this
            sample (does not block anything).
        facts: the evidence. Structure is surface-specific and consumed by
            `matrix.py`, never by the report layer directly.
        scope: what was actually searched — the absence-witness payload. Must be
            populated even on `failed`, so the report can say *why* a negative
            conclusion is unavailable.
        errors: human-readable diagnostics, surfaced in the report's
            未检测或无法确定原因 field.
        truncated: set when a cap was hit. **Never truncate silently** — a
            truncated search cannot support a negative conclusion.
    """

    surface_id: str
    state: SurfaceState = SUCCESS
    facts: dict[str, Any] = field(default_factory=dict)
    scope: dict[str, Any] = field(default_factory=dict)
    errors: list[str] = field(default_factory=list)
    truncated: bool = False

    @property
    def usable(self) -> bool:
        """True when this surface may contribute to a *negative* conclusion.

        保守默认（面级）。matrix 的 gate A 用**内容类**细分（scope 里的
        `truncated_classes`；面→能力表单一事实源在 `detectors.SURFACE_COVERS`）：
        截断只挡被截断的类，不相关类的负面结论不受阻 —— 面级 truncated
        一刀切是 §6.7 否决的「全部必需」的温和复现（如 URL 命中上限挡凭据负面）。
        """
        return self.state == SUCCESS and not self.truncated

    @property
    def blocks_negative(self) -> bool:
        """True when a negative conclusion is forbidden because of this surface.

        保守默认（面级）；matrix 按内容类细分（见 `usable` docstring）。
        `not_applicable` deliberately does not block — see module docstring.
        """
        return self.state == FAILED or self.truncated

    @staticmethod
    def not_applicable(surface_id: str, reason: str) -> "SurfaceResult":
        return SurfaceResult(
            surface_id=surface_id,
            state=NOT_APPLICABLE,
            errors=[reason],
            scope={"applicable": False, "reason": reason},
        )

    @staticmethod
    def failed(surface_id: str, reason: str, **scope: Any) -> "SurfaceResult":
        return SurfaceResult(
            surface_id=surface_id,
            state=FAILED,
            errors=[reason],
            scope={"applicable": True, "reason": reason, **scope},
        )

    def to_dict(self) -> dict[str, Any]:
        return {
            "surface_id": self.surface_id,
            "state": self.state,
            "facts": self.facts,
            "scope": self.scope,
            "errors": list(self.errors),
            "truncated": self.truncated,
        }


# ── Registry & scheduled execution (design §3.3) ─────────────────────────────

SurfaceFn = Callable[["SampleContext"], SurfaceResult]


def _build_registry() -> dict[str, SurfaceFn]:
    """Implemented surfaces, keyed by baseline-pack `evidence_surfaces[].id`.

    Keys MUST equal the pack ids — the historical `"dex_pack"` vs `"dex"` drift
    (bug-2) would make the matrix silently drop a surface. `check_registry`
    guards this at startup.

    Later phases grow this table only (taint → 期2, semantic → 期3); runner and
    matrix need no changes (AD-7). Slice-1 functions keep their `(apk, …)`
    signatures — adapters here, tests untouched (AD-8).
    """
    from ampkit_static.baseline.surfaces import (
        aapt2_nsc, apk_zip, apksigner, dart_surface, dex_pack, elf,
        jadx_semgrep, pub_deps, semantic, smali_ownership, taint,
    )

    return {
        "apk_zip": lambda ctx: apk_zip.scan_apk_zip(ctx.apk, ctx.limits),
        "dex": lambda ctx: dex_pack.scan_dex_pack(ctx.apk),
        "elf": lambda ctx: elf.scan_elf(ctx.apk),
        "aapt2": aapt2_nsc.scan_aapt2,
        "apksigner": apksigner.scan_apksigner,
        "smali": smali_ownership.scan_smali,
        "dart_surface": dart_surface.scan_dart_surface,
        "pub_deps": pub_deps.scan_pub_deps,
        "jadx_semgrep": jadx_semgrep.scan_jadx_semgrep,
        "taint": taint.scan_taint,
        "semantic": semantic.scan_semantic,
    }


SURFACE_REGISTRY: dict[str, SurfaceFn] = _build_registry()


def check_registry(declared_ids: Iterable[str]) -> None:
    """Startup drift guard: every *implemented* surface must be declared in the
    pack. Declared-but-unimplemented ids are legal (later phases) — the runner
    filters those out before calling `run_surfaces`."""
    unknown = set(SURFACE_REGISTRY) - set(declared_ids)
    if unknown:
        raise ValueError(
            "SURFACE_REGISTRY keys not declared in baseline-pack evidence_surfaces: "
            f"{sorted(unknown)} — surface_id must match the pack id exactly"
        )


def run_surfaces(
    surface_ids: Iterable[str],
    ctx: "SampleContext",
    *,
    on_surface: Callable[[str, str], None] | None = None,
) -> dict[str, SurfaceResult]:
    """Run each requested surface exactly once.

    This is the track's **only catch-all** (design §5): an unexpected exception
    in a surface becomes a `failed` result — it must never kill the 37-item run.
    `failed` (not a silent skip) also covers unregistered ids, so the matrix
    always sees a tri-state for every surface a record declared.

    `on_surface(surface_id, phase)` is an optional progress observer (phase:
    "start" | "done"). Observation only — it never affects results, and an
    exception raised by the observer is swallowed so it cannot kill the run.
    """
    results: dict[str, SurfaceResult] = {}

    def _notify(surface_id: str, phase: str) -> None:
        if on_surface is None:
            return
        try:
            on_surface(surface_id, phase)
        except Exception:  # noqa: BLE001 — observer must never kill the run
            pass

    for surface_id in dict.fromkeys(surface_ids):  # dedupe, keep request order
        _notify(surface_id, "start")
        fn = SURFACE_REGISTRY.get(surface_id)
        if fn is None:
            results[surface_id] = SurfaceResult.failed(
                surface_id, f"surface '{surface_id}' is not implemented in this build"
            )
            _notify(surface_id, "done")
            continue
        try:
            results[surface_id] = fn(ctx)
        except Exception as exc:  # noqa: BLE001 — containment point, see design §5
            import traceback

            traceback.print_exc()
            results[surface_id] = SurfaceResult.failed(surface_id, f"internal error: {exc!r}")
        _notify(surface_id, "done")
    return results
