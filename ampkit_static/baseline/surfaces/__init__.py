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

from dataclasses import dataclass, field
from typing import Any, Literal

__all__ = [
    "SurfaceState",
    "SurfaceResult",
    "SUCCESS",
    "FAILED",
    "NOT_APPLICABLE",
]

SUCCESS = "success"
FAILED = "failed"
NOT_APPLICABLE = "not_applicable"

SurfaceState = Literal["success", "failed", "not_applicable"]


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
        """True when this surface may contribute to a *negative* conclusion."""
        return self.state == SUCCESS and not self.truncated

    @property
    def blocks_negative(self) -> bool:
        """True when a negative conclusion is forbidden because of this surface.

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
