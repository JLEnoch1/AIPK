"""Six-gate candidate admission model for the Flutter agentic audit.

This module encodes the *candidate admission standard* — the difference between
"a pattern/source-sink hit" and "a finding a maintainer will accept". A
candidate only becomes a reported vulnerability after it survives six gates.
Each gate is a specific question, and every gate carries a machine-readable
verdict plus human rationale so a report can show *why* a candidate was kept,
demoted, or dropped.

The six gates (from the empirical gpcclient 4.80.1 analysis, which reduced
dozens of pattern hits to 2 hardening items + 1 info):

    1. reachability     — is there a real source→sink connection?
    2. attacker_control — is the input externally controllable?
    3. trust_boundary   — does it cross an external→sensitive-sink boundary?
    4. preconditions    — are preconditions realistic (not root/adb/MITM/physical)?
    5. upstream_filter  — is it NOT already filtered upstream (sanitizer/allowlist)?
    6. real_issue       — is it a real issue (not dead config / library class /
                          dead parameter)?

Final classification (deterministic, order matters):

    noise        — gate 6 fails (code smell) or gate 1 fails (unreachable)
    mitigated    — gate 5 fails (an upstream filter already blocks the path)
    hardening    — gates 2/3/4 fail (real issue, but not attacker-controlled /
                   no trust boundary / unrealistic preconditions)
    vulnerability— all six gates pass
    unknown      — reachability unresolved or evidence too thin to decide

This mirrors the documented conclusion口径: 六关全过 = 漏洞; 「攻击者控制」或
「信任边界」或「前置条件」不过 = 加固项; 「可达性」或「代码味道」不过 = 噪音。
"""
from __future__ import annotations

from dataclasses import dataclass, field
from enum import Enum
from typing import Any


class GateResult(str, Enum):
    """Result of a single gate. PASS means the vulnerability-promoting
    property holds (e.g. input *is* attacker controlled, the path *is*
    reachable, the code *is* a real issue)."""

    PASS = "pass"
    FAIL = "fail"
    UNKNOWN = "unknown"


# Gate identifiers in evaluation order.
GATE_IDS: tuple[str, ...] = (
    "reachability",
    "attacker_control",
    "trust_boundary",
    "preconditions",
    "upstream_filter",
    "real_issue",
)

# Short human questions per gate, kept in sync with the goal's own framing.
GATE_QUESTIONS: dict[str, str] = {
    "reachability": "这个候选点是否可达？",
    "attacker_control": "攻击者是否能控制输入？",
    "trust_boundary": "是否跨越了真实信任边界？",
    "preconditions": "是否需要不现实的前置条件？",
    "upstream_filter": "是否已经被上游逻辑过滤？",
    "real_issue": "是否只是一个代码味道，而不是安全问题？",
}

# Final classifications.
VULNERABILITY = "vulnerability"
HARDENING = "hardening"
MITIGATED = "mitigated"
NOISE = "noise"
UNKNOWN = "unknown"

CLASSIFICATIONS: tuple[str, ...] = (
    VULNERABILITY,
    HARDENING,
    MITIGATED,
    NOISE,
    UNKNOWN,
)


@dataclass
class GateAssessment:
    """Assessment of a single gate."""

    gate: str
    result: GateResult
    rationale: str = ""
    evidence: list[str] = field(default_factory=list)

    def to_dict(self) -> dict[str, Any]:
        return {
            "gate": self.gate,
            "result": self.result.value,
            "rationale": self.rationale,
            "evidence": list(self.evidence),
        }


@dataclass
class AdmissionVerdict:
    """Full six-gate admission outcome for one candidate."""

    classification: str
    gates: dict[str, GateAssessment]
    reasoning: str = ""

    def gate(self, gate_id: str) -> GateResult:
        return self.gates[gate_id].result

    def passed(self, gate_id: str) -> bool:
        return self.gates[gate_id].result is GateResult.PASS

    def to_dict(self) -> dict[str, Any]:
        return {
            "classification": self.classification,
            "reasoning": self.reasoning,
            "gates": {g: a.to_dict() for g, a in self.gates.items()},
        }


def _normalize_gates(gates: dict[str, GateResult | str]) -> dict[str, GateResult]:
    """Coerce a caller-supplied gate map into canonical GateResult values."""
    normalized: dict[str, GateResult] = {}
    for gate_id in GATE_IDS:
        raw = gates.get(gate_id, GateResult.UNKNOWN)
        if isinstance(raw, GateResult):
            normalized[gate_id] = raw
        else:
            normalized[gate_id] = GateResult(str(raw).lower())
    return normalized


def classify(
    gates: dict[str, GateResult | str],
    assessments: dict[str, GateAssessment] | None = None,
    reasoning: str = "",
) -> AdmissionVerdict:
    """Classify a candidate from its six gate results.

    ``gates`` maps gate_id -> GateResult (or the string "pass"/"fail"/"unknown").
    ``assessments`` optionally carries per-gate rationale/evidence; when omitted
    bare assessments are synthesized. The classification is deterministic and
    independent of which gates were provided — every gate defaults to UNKNOWN.
    """
    g = _normalize_gates(gates)
    full: dict[str, GateAssessment] = {}
    for gate_id in GATE_IDS:
        if assessments and gate_id in assessments:
            full[gate_id] = assessments[gate_id]
        else:
            full[gate_id] = GateAssessment(gate=gate_id, result=g[gate_id])

    # Order of checks encodes the empirical priority. Comments cite the
    # gpcclient finding that motivated each branch.
    if g["real_issue"] is GateResult.FAIL:
        # Dead config / library class name / dead parameter — a code smell.
        return AdmissionVerdict(NOISE, full, reasoning or "code smell: not a real issue")

    if g["upstream_filter"] is GateResult.FAIL:
        # An upstream sanitizer/allowlist/permission gate already blocks it.
        # (cf. F1 deep-link `url` → Flutter host allowlist.)
        return AdmissionVerdict(MITIGATED, full, reasoning or "upstream filter blocks the path")

    if g["reachability"] is GateResult.FAIL:
        return AdmissionVerdict(NOISE, full, reasoning or "source→sink path not reachable")

    if (
        g["attacker_control"] is GateResult.FAIL
        or g["trust_boundary"] is GateResult.FAIL
        or g["preconditions"] is GateResult.FAIL
    ):
        # Real issue, but not exploitable under the current threat model.
        # (cf. F2 SSL proceed → trusted-only URL; F3 webview debugging → adb.)
        return AdmissionVerdict(HARDENING, full, reasoning or "real issue but not attacker-exploitable")

    if g["reachability"] is GateResult.UNKNOWN:
        # Cannot claim a vulnerability without a reachability witness.
        return AdmissionVerdict(UNKNOWN, full, reasoning or "reachability unresolved")

    unknown_count = sum(1 for gate_id in GATE_IDS if g[gate_id] is GateResult.UNKNOWN)
    if unknown_count > 0:
        # Any residual unknown on a "vulnerability" path weakens the claim.
        return AdmissionVerdict(UNKNOWN, full, reasoning or f"{unknown_count} gate(s) unresolved")

    return AdmissionVerdict(VULNERABILITY, full, reasoning or "all six gates passed")


def all_pass(gates: dict[str, GateResult | str]) -> bool:
    """Convenience: true iff every gate is PASS (fully-proven vulnerability)."""
    return all(v is GateResult.PASS for v in _normalize_gates(gates).values())
