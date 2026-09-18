"""Candidate lifecycle for the Flutter agentic audit.

A "candidate" is a hypothesis that a specific code location is vulnerable,
plus the evidence gathered for/against it. This module owns the lifecycle
mechanics the goal explicitly demands:

  - **候选去重 (dedup)** — the same underlying issue must not be reported ten
    times. Dedup keys on the *code location* (sink class + method + kind), not
    on the hypothesis wording, so two different hypotheses that converge on the
    same sink collapse into one candidate.
  - **预算调度 (budget scheduling)** — a bounded LLM token budget decides how
    many hypotheses we can afford to verify; the tracker accounts spend.
  - **失败重试 (retry)** — a candidate can be retried a bounded number of times,
    and each failure is recorded.
  - **记录失败路径 (failure paths)** — negative results (falsification, dead
    ends, tool errors) are logged so a later run does not start from scratch.
  - **证据合并 (evidence merge)** — evidence from multiple verification tasks is
    merged into one candidate rather than spawning duplicates.
"""
from __future__ import annotations

import hashlib
from dataclasses import dataclass, field
from typing import Any, Callable, Iterable

from .six_gate import AdmissionVerdict, CLASSIFICATIONS


def stable_hash(*parts: str, length: int = 20) -> str:
    """Stable SHA-256-derived hash, matching the repo's ``_stable_hash`` idiom."""
    return hashlib.sha256("\0".join(parts).encode()).hexdigest()[:length]


def dedup_key(sink_class: str, sink_method: str, kind: str, source_class: str = "") -> str:
    """Stable dedup key for a candidate, keyed on the code location.

    The same sink reached from a different source is a *different* issue (a
    different entry point), so source_class is included when known. The sink
    class+method+kind is the primary identity.
    """
    return stable_hash("sink", sink_class, sink_method, kind, "src", source_class)


@dataclass
class Candidate:
    """One vulnerability hypothesis and its accumulated evidence."""

    candidate_id: str
    title: str
    hypothesis: str
    sink_class: str
    sink_method: str
    kind: str
    source_class: str = ""
    pub_host: str = ""  # pub mirror host the sink_class belongs to ("" = first-party)
    status: str = "proposed"  # proposed | verifying | verified | falsified | merged
    verdict: str | None = None  # six_gate classification, once admitted
    admission: dict[str, Any] | None = None
    evidence: dict[str, list[str]] = field(default_factory=dict)
    attempts: int = 0
    failure_paths: list[str] = field(default_factory=list)
    _key: str | None = field(default=None, repr=False)

    @property
    def key(self) -> str:
        if self._key is None:
            self._key = dedup_key(self.sink_class, self.sink_method, self.kind, self.source_class)
        return self._key

    def merge_evidence(self, other: "Candidate") -> None:
        """Merge another candidate's evidence into this one (same dedup key)."""
        for k, v in other.evidence.items():
            bucket = self.evidence.setdefault(k, [])
            for item in v:
                if item not in bucket:
                    bucket.append(item)
        self.failure_paths = sorted(set(self.failure_paths + other.failure_paths))

    def to_dict(self) -> dict[str, Any]:
        return {
            "candidate_id": self.candidate_id,
            "title": self.title,
            "hypothesis": self.hypothesis,
            "sink": {"class": self.sink_class, "method": self.sink_method, "kind": self.kind},
            "source_class": self.source_class,
            "pub_host": self.pub_host,
            "status": self.status,
            "verdict": self.verdict,
            "admission": self.admission,
            "evidence": self.evidence,
            "attempts": self.attempts,
            "failure_paths": self.failure_paths,
            "dedup_key": self.key,
        }


class Budget:
    """A bounded spend counter (tokens) with a hard ceiling."""

    def __init__(self, total: int | None) -> None:
        self.total = total
        self._spent = 0

    def can_afford(self, cost: int) -> bool:
        return self.total is None or self._spent + cost <= self.total

    def spend(self, cost: int) -> bool:
        """Spend ``cost`` if affordable; return False (and don't spend) otherwise."""
        if not self.can_afford(cost):
            return False
        self._spent += cost
        return True

    def spent(self) -> int:
        return self._spent

    def remaining(self) -> int | None:
        return None if self.total is None else max(0, self.total - self._spent)


class CandidateTracker:
    """Dedup + budget + retry + failure-log registry for candidates."""

    def __init__(self, budget: Budget | None = None, max_attempts: int = 3) -> None:
        self._by_key: dict[str, Candidate] = {}
        self.budget = budget or Budget(total=None)
        self.max_attempts = max_attempts

    def __len__(self) -> int:
        return len(self._by_key)

    def __iter__(self) -> Iterable[Candidate]:
        return iter(self._by_key.values())

    def add(self, candidate: Candidate, *, merge: bool = True) -> Candidate:
        """Add a candidate, merging into an existing one if the dedup key matches.

        Returns the *canonical* candidate (the existing one when merged).
        """
        existing = self._by_key.get(candidate.key)
        if existing is None:
            self._by_key[candidate.key] = candidate
            return candidate
        if merge:
            existing.merge_evidence(candidate)
            existing.status = _merge_status(existing.status, candidate.status)
        return existing

    def add_hypothesis(
        self,
        title: str,
        hypothesis: str,
        sink_class: str,
        sink_method: str,
        kind: str,
        source_class: str = "",
        pub_host: str = "",
    ) -> Candidate:
        """Convenience: build a fresh candidate and add (or merge) it."""
        cid = "cand_" + dedup_key(sink_class, sink_method, kind, source_class)[:12]
        return self.add(
            Candidate(
                candidate_id=cid,
                title=title,
                hypothesis=hypothesis,
                sink_class=sink_class,
                sink_method=sink_method,
                kind=kind,
                source_class=source_class,
                pub_host=pub_host,
            )
        )

    def admit(self, candidate: Candidate, verdict: AdmissionVerdict) -> None:
        """Record a six-gate admission verdict on a candidate."""
        candidate.admission = verdict.to_dict()
        candidate.verdict = verdict.classification
        candidate.status = "verified" if verdict.classification in (
            "vulnerability",
            "hardening",
            "mitigated",
            "noise",
        ) else "proposed"

    def falsify(self, candidate: Candidate, reason: str) -> None:
        """Mark a candidate falsified and record the failure path (反证)."""
        candidate.status = "falsified"
        candidate.verdict = "noise"
        if reason not in candidate.failure_paths:
            candidate.failure_paths.append(reason)

    def record_failure(self, candidate: Candidate, reason: str) -> None:
        """Record a non-terminal failure path (kept for future runs)."""
        if reason not in candidate.failure_paths:
            candidate.failure_paths.append(reason)

    def can_retry(self, candidate: Candidate) -> bool:
        return candidate.attempts < self.max_attempts

    def retry(self, candidate: Candidate) -> bool:
        """Begin a retry attempt; returns False if the attempt budget is spent."""
        if not self.can_retry(candidate):
            return False
        candidate.attempts += 1
        return True

    def pending(self) -> list[Candidate]:
        return [c for c in self._by_key.values() if c.status in ("proposed", "verifying")]

    def falsified(self) -> list[Candidate]:
        return [c for c in self._by_key.values() if c.status == "falsified"]

    def admitted(self) -> list[Candidate]:
        """Candidates that survived to a real (non-unknown) admission verdict."""
        return [c for c in self._by_key.values() if c.verdict in CLASSIFICATIONS and c.verdict != "unknown"]

    def report(self) -> list[dict[str, Any]]:
        """Flatten admitted candidates for report output (dedup already applied)."""
        return [c.to_dict() for c in self._by_key.values()]


def _merge_status(a: str, b: str) -> str:
    # More "concrete" statuses win.
    order = {"proposed": 0, "verifying": 1, "falsified": 2, "verified": 3, "merged": 4}
    return a if order.get(a, 0) >= order.get(b, 0) else b
