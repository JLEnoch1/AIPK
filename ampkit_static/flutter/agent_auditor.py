"""Agentic Flutter audit loop: hypothesis → verify → refute.

The goal of the Flutter agentic audit is *not* to pattern-match against the Dart
surface, but to let a model read the recovered surface + dependency source,
*form hypotheses* about vulnerabilities, and *verify* each hypothesis against
executable evidence before it is admitted. This module implements that loop in a
bounded, reproducible way:

    1. hypothesis generation  — one structured LLM call over the DartSurface.
    2. verification           — each hypothesis becomes deterministic gate checks
                                (executable verification tasks: does the sink
                                exist in the surface? is there an upstream
                                filter? is the entry attacker-reachable?).
    3. refutation (反证)      — an adversarial LLM pass that tries to *disprove*
                                surviving candidates, not just support them.
    4. admission              — six_gate.classify() turns gate results into a
                                vulnerability / hardening / mitigated / noise /
                                unknown verdict, recorded via CandidateTracker.

The LLM is injected behind a tiny ``LLMClient`` protocol so the whole loop is
unit-testable with a scripted fake — no API key required for tests. The real
client reuses ``llm_adapter.call_llm`` unchanged.
"""
from __future__ import annotations

import json
import re
from dataclasses import dataclass, field
from typing import Any, Protocol

from .candidate import Budget, Candidate, CandidateTracker
from .six_gate import AdmissionVerdict, GateAssessment, GateResult, classify
from .surface_extract import DartDependency, DartSurface

# ────────────────────────────────────────────────────────────
# LLM client protocol + real/scripted implementations
# ────────────────────────────────────────────────────────────


class LLMClient(Protocol):
    """Minimal LLM interface: send a prompt, get text back."""

    def complete(self, system: str, user: str) -> str:
        ...


class RealLLM:
    """LLM client backed by ``llm_adapter.call_llm`` (anthropic/openai/…)."""

    def __init__(self, config: Any | None = None) -> None:
        self.config = config

    def complete(self, system: str, user: str) -> str:
        from ampkit_static.llm_adapter import LLMConfig, call_llm

        config = self.config or LLMConfig.from_env()
        result = call_llm(user, config, system_prompt=system)
        # llm_adapter reports success as status "complete" (not "ok"); anything
        # else — "timeout" / "error" / "unavailable" / "disabled" — is a failure.
        if result.get("status") != "complete":
            raise RuntimeError(f"LLM call failed: {result.get('error') or result.get('status')}")
        return result.get("response") or ""


class ScriptedLLM:
    """Deterministic fake that returns a queue of scripted responses.

    Useful for unit tests and for replaying a known audit. Each ``complete``
    call pops the next response; if the queue is exhausted it repeats the last
    one (so a test can drive multi-pass loops with a single tail response).
    """

    def __init__(self, responses: list[str]) -> None:
        self._responses = list(responses)
        self.calls: list[tuple[str, str]] = []

    def complete(self, system: str, user: str) -> str:
        self.calls.append((system, user))
        if len(self._responses) > 1:
            return self._responses.pop(0)
        return self._responses[0] if self._responses else ""


# ────────────────────────────────────────────────────────────
# Structured hypothesis + JSON extraction
# ────────────────────────────────────────────────────────────


@dataclass
class Hypothesis:
    """A vulnerability hypothesis produced by the model."""

    title: str
    hypothesis: str
    sink_class: str
    sink_method: str
    kind: str
    source_class: str = ""
    preliminary_gates: dict[str, str] = field(default_factory=dict)

    @classmethod
    def from_dict(cls, d: dict[str, Any]) -> "Hypothesis":
        return cls(
            title=str(d.get("title", "")),
            hypothesis=str(d.get("hypothesis", "")),
            sink_class=str(d.get("sink_class", "")),
            sink_method=str(d.get("sink_method", "")),
            kind=str(d.get("kind", "")),
            source_class=str(d.get("source_class", "")),
            preliminary_gates={
                k: str(v) for k, v in (d.get("gates") or {}).items()
            },
        )


def extract_json(text: str) -> Any:
    """Extract the first JSON object/array from an LLM response.

    Tolerates markdown code fences and prose around the JSON. Returns None if
    nothing parses.
    """
    # Strip a ```json ... ``` fence if present.
    fenced = re.search(r"```(?:json)?\s*(.*?)```", text, re.DOTALL)
    candidate = fenced.group(1) if fenced else text
    # First brace/bracket to last brace/bracket.
    try:
        return json.loads(candidate)
    except json.JSONDecodeError:
        pass
    for opener, closer in (("{", "}"), ("[", "]")):
        start = candidate.find(opener)
        if start == -1:
            continue
        end = candidate.rfind(closer)
        if end > start:
            try:
                return json.loads(candidate[start : end + 1])
            except json.JSONDecodeError:
                continue
    return None


# ────────────────────────────────────────────────────────────
# Source index + toolbox (the "tools" the agent can call)
# ────────────────────────────────────────────────────────────


class SourceIndex:
    """Recovered dependency source, addressable by package name."""

    def __init__(self, sources: dict[str, str] | None = None) -> None:
        self.sources: dict[str, str] = sources or {}

    def get(self, name: str) -> str | None:
        return self.sources.get(name)

    def grep(self, needle: str) -> list[str]:
        """Return the names of source files containing ``needle``."""
        return [name for name, text in self.sources.items() if needle in text]

    def dependency_names(self) -> list[str]:
        return list(self.sources.keys())


class ToolBox:
    """Deterministic tools the agent uses to convert a hypothesis into evidence.

    ``grep_surface`` searches the extracted Dart surface; ``read_dependency``
    reads recovered package source; ``grep_dependencies`` searches all recovered
    source. These are the executable verification tasks a hypothesis is turned
    into.
    """

    def __init__(self, surface: DartSurface, source_index: SourceIndex) -> None:
        self.surface = surface
        self.source_index = source_index

    def list_dependencies(self) -> list[str]:
        return [d.name for d in self.surface.dependencies]

    def grep_surface(self, needle: str) -> list[str]:
        return [s for s in self.surface.string_literals if needle in s]

    def read_dependency(self, name: str) -> str | None:
        return self.source_index.get(name)

    def grep_dependencies(self, needle: str) -> list[str]:
        return self.source_index.grep(needle)


# ────────────────────────────────────────────────────────────
# Deterministic gate verification
# ────────────────────────────────────────────────────────────

# String markers that, when present in a dependency/surface, indicate an
# upstream filter (gate 5) or a code-smell pattern (gate 6). These are
# deliberately conservative defaults; the refutation LLM pass refines them.
_UPSTREAM_FILTER_MARKERS = (
    "allowlist", "whitelist", "blacklist", "blocklist",
    "isAppHost", "writeList", "interceptor", "sanitize",
)

_CODE_SMELL_MARKERS = (
    # Library-internal class names that look dangerous but are just the library.
    "pointycastle", "package:flutter/", "dart:core",
)


def verify_gates(
    hypothesis: Hypothesis,
    toolbox: ToolBox,
) -> dict[str, GateAssessment]:
    """Turn a hypothesis into executable checks and produce gate assessments.

    This is where "把模型假设转化为可执行验证任务" happens: each gate is either
    (a) taken from the model's own preliminary assessment (with evidence recorded)
    or (b) overridden by a deterministic tool result when the tool is decisive.

    The rules here are intentionally conservative: a deterministic *demotion*
    (e.g. a clear upstream filter in the recovered source) overrides the model's
    optimistic guess; a deterministic *confirmation* is only recorded as
    evidence, never as a promotion above the model's claim.
    """
    gates: dict[str, GateAssessment] = {}
    pre = hypothesis.preliminary_gates

    def _result(gate_id: str) -> GateResult:
        raw = pre.get(gate_id, "unknown")
        try:
            return GateResult(str(raw).lower())
        except ValueError:
            return GateResult.UNKNOWN

    # Deterministic evidence available from tools.
    sink_hits = toolbox.grep_surface(hypothesis.sink_method)
    dep_source = toolbox.read_dependency(hypothesis.sink_class) or ""
    dep_grep_filter = toolbox.grep_dependencies(hypothesis.sink_class)

    # Gate 1 (reachability): the sink method must be visible somewhere.
    g1 = _result("reachability")
    if g1 is not GateResult.UNKNOWN:
        # A visible sink is weak positive evidence; absence does not demote
        # (the method may live in first-party machine code we cannot see).
        reach_evidence = [f"sink method '{hypothesis.sink_method}' visible in surface"] if sink_hits else []
    else:
        reach_evidence = []

    # Gate 5 (upstream_filter): a detected filter in recovered source is decisive.
    g5 = _result("upstream_filter")
    filter_evidence: list[str] = []
    if dep_source:
        for marker in _UPSTREAM_FILTER_MARKERS:
            if marker in dep_source:
                filter_evidence.append(f"dependency source contains '{marker}'")
        if filter_evidence and g5 is not GateResult.FAIL:
            # A concrete filter marker demotes "not filtered" to "filtered".
            g5 = GateResult.FAIL

    # Gate 6 (real_issue): library-internal class names are code smell, not issues.
    g6 = _result("real_issue")
    smell_evidence: list[str] = []
    for marker in _CODE_SMELL_MARKERS:
        if marker in hypothesis.sink_class:
            smell_evidence.append(f"sink class '{hypothesis.sink_class}' is a library name ('{marker}')")
    if smell_evidence and g6 is not GateResult.FAIL:
        g6 = GateResult.FAIL

    # Rationale reflects who actually decided each gate:
    #   - attacker_control / trust_boundary / preconditions have no deterministic
    #     tool in this first slice → always model-assessed.
    #   - reachability / upstream_filter / real_issue are "tool-verified" only when
    #     a deterministic tool result was decisive (i.e. there is tool evidence);
    #     when the tool found nothing decisive, the model's claim is carried
    #     through and stays "model-assessed".
    _MODEL_ONLY = ("attacker_control", "trust_boundary", "preconditions")
    for gate_id, result, evidence in (
        ("reachability", g1, reach_evidence),
        ("attacker_control", _result("attacker_control"), []),
        ("trust_boundary", _result("trust_boundary"), []),
        ("preconditions", _result("preconditions"), []),
        ("upstream_filter", g5, filter_evidence),
        ("real_issue", g6, smell_evidence),
    ):
        rationale = "tool-verified" if (evidence and gate_id not in _MODEL_ONLY) else "model-assessed"
        gates[gate_id] = GateAssessment(
            gate=gate_id,
            result=result,
            rationale=rationale,
            evidence=evidence,
        )

    return gates


# ────────────────────────────────────────────────────────────
# The auditor
# ────────────────────────────────────────────────────────────

_HYPOTHESIS_SYSTEM_PROMPT = (
    "You are a static security auditor for Flutter AOT Android apps. "
    "Given a Dart analysis surface (strings, URLs, method channels, dependencies), "
    "propose vulnerability hypotheses. Output ONLY a JSON array of objects, each: "
    '{"title","hypothesis","sink_class","sink_method","kind","source_class","gates":{'
    '"reachability","attacker_control","trust_boundary","preconditions",'
    '"upstream_filter","real_issue"}} where each gate value is "pass"/"fail"/"unknown".'
)

_REFUTE_SYSTEM_PROMPT = (
    "You are an adversarial security reviewer. Your job is to REFUTE the given "
    "vulnerability candidate using the evidence, not to confirm it. "
    "Output ONLY a JSON object: "
    '{"refuted": true|false, "reason": "..."}. '
    "Default to refuted=true if the evidence is insufficient to prove exploitability."
)


class AgentAuditor:
    """Orchestrates hypothesis → verify → refute → admit for a Dart surface."""

    def __init__(
        self,
        surface: DartSurface,
        source_index: SourceIndex,
        llm: LLMClient,
        tracker: CandidateTracker | None = None,
        *,
        refute: bool = True,
    ) -> None:
        self.surface = surface
        self.source_index = source_index
        self.toolbox = ToolBox(surface, source_index)
        self.llm = llm
        self.tracker = tracker if tracker is not None else CandidateTracker()
        self.refute_enabled = refute

    # -- hypothesis generation --
    def generate_hypotheses(self) -> list[Hypothesis]:
        prompt = json.dumps(
            {
                "dependencies": [d.to_dict() for d in self.surface.dependencies],
                "urls": self.surface.urls[:200],
                "method_channels": self.surface.method_channels[:200],
                "package_paths": self.surface.package_paths[:200],
            },
            ensure_ascii=False,
        )
        raw = self.llm.complete(_HYPOTHESIS_SYSTEM_PROMPT, prompt)
        data = extract_json(raw)
        if isinstance(data, dict):
            data = data.get("hypotheses") or data.get("findings") or []
        if not isinstance(data, list):
            return []
        return [Hypothesis.from_dict(d) for d in data if isinstance(d, dict)]

    # -- verification --
    def verify(self, hypothesis: Hypothesis) -> Candidate:
        gates = verify_gates(hypothesis, self.toolbox)
        verdict = classify(
            {g: a.result for g, a in gates.items()},
            assessments=gates,
        )
        pub_host = self._pub_host_for(hypothesis.sink_class)
        cand = self.tracker.add_hypothesis(
            title=hypothesis.title,
            hypothesis=hypothesis.hypothesis,
            sink_class=hypothesis.sink_class,
            sink_method=hypothesis.sink_method,
            kind=hypothesis.kind,
            source_class=hypothesis.source_class,
            pub_host=pub_host,
        )
        self.tracker.admit(cand, verdict)
        return cand

    def _pub_host_for(self, sink_class: str) -> str:
        """Map a sink class back to its pub mirror host ("" if first-party)."""
        for dep in self.surface.dependencies:
            if dep.name and dep.name in sink_class:
                return dep.pub_host
        return ""

    # -- refutation (反证) --
    def refute(self, candidate: Candidate) -> bool:
        """Ask an adversarial prompt to disprove ``candidate``. Returns True if refuted."""
        if not self.refute_enabled:
            return False
        prompt = json.dumps(candidate.to_dict(), ensure_ascii=False)
        raw = self.llm.complete(_REFUTE_SYSTEM_PROMPT, prompt)
        data = extract_json(raw)
        if not isinstance(data, dict):
            return False
        refuted = bool(data.get("refuted", False))
        if refuted:
            self.tracker.falsify(candidate, str(data.get("reason", "adversarial refutation")))
        return refuted

    # -- top-level loop --
    def audit(self) -> list[Candidate]:
        hypotheses = self.generate_hypotheses()
        for h in hypotheses:
            candidate = self.verify(h)
            # Only refute survivors worth the spend (skip already-noise).
            if candidate.verdict in ("vulnerability", "hardening", "unknown"):
                self.refute(candidate)
        return self.tracker.admitted()
