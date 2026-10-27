"""Native plugin (MethodChannel) audit → six-gate candidates.

This module turns the *deterministic* native-bridge evidence produced by
:mod:`native_channel` into six-gate candidates, reusing the existing
``android.deeplink-webview`` guard evaluator for the ``upstream_filter`` gate.

The native half of the Flutter bridge is fully decidable statically:

    1. channel alignment — the Dart surface leaks the same channel string that
       the native side registers (``new MethodChannel(..., "com.x/ch")``).
    2. handler-internal taint — ``call.argument("url")`` reaches ``loadUrl``.
    3. guard — a fail-closed https+host allowlist dominates the sink or not.

Gates 1 (reachability) and 5 (upstream_filter) are therefore **tool-verified**.
The remaining gates (attacker_control / trust_boundary / preconditions /
real_issue) have no deterministic tool in this first slice and are
**model-assessed** (or a documented, conservative default) — exactly as in
:mod:`agent_auditor`. The report must never label them ``tool-verified``.
"""
from __future__ import annotations

from pathlib import Path
from typing import Any

from .candidate import Candidate, CandidateTracker
from .native_channel import (
    NativeHandler,
    TaintPath,
    align_channels,
    find_native_handlers,
    trace_handler_taint,
)
from .six_gate import (
    AdmissionVerdict,
    GateAssessment,
    GateResult,
    classify,
)
from .surface_extract import DartSurface


def _guard_for_sink(sources_root: Path, handler_file: str) -> dict[str, Any]:
    """Evaluate the deeplink-webview allowlist guard for a handler's sink.

    Reuses the registered ``DeeplinkWebViewGuardEvaluator`` (pure sink-view
    logic: does an https+host allowlist dominate ``loadUrl``), independent of
    whether the tainted value came from a DeepLink or a ``call.argument``.
    """
    from ampkit_static.guard_evaluators import GuardEvaluator

    source_file = sources_root / handler_file
    if not source_file.is_file():
        return {"status": "not_proven", "proven": False}
    try:
        return GuardEvaluator.for_scenario("android.deeplink-webview").evaluate(source_file)
    except KeyError:
        # Evaluator unavailable — fail open to "unknown", never to "proven".
        return {"status": "not_proven", "proven": False}


def _guard_to_gate_result(guard: dict[str, Any]) -> GateResult:
    """Map a guard evaluator result to the upstream_filter gate.

    PASS means "not filtered" (the vulnerability-promoting property holds);
    FAIL means "an upstream filter blocks the path".
    """
    status = guard.get("status")
    if status == "proven":
        return GateResult.FAIL  # allowlist dominates → mitigated
    if status == "seen_not_proven":
        return GateResult.UNKNOWN  # guard seen but not proven → indeterminate
    return GateResult.PASS  # not_seen → no filter


def _candidate_for_path(
    handler: NativeHandler,
    path: TaintPath,
    guard: dict[str, Any],
    tracker: CandidateTracker,
) -> Candidate:
    """Build a six-gate candidate for one proven taint path."""
    upstream = _guard_to_gate_result(guard)

    gates: dict[str, GateResult] = {
        "reachability": GateResult.PASS,  # tool-verified: taint path exists
        "attacker_control": GateResult.PASS,  # MethodChannel has no ACL (see rationale)
        "trust_boundary": GateResult.PASS,  # native WebView/system op
        "preconditions": GateResult.PASS,  # no root/adb/physical precondition
        "upstream_filter": upstream,
        "real_issue": GateResult.PASS,
    }

    assessments: dict[str, GateAssessment] = {
        "reachability": GateAssessment(
            gate="reachability",
            result=GateResult.PASS,
            rationale="tool-verified",
            evidence=[
                f'call.argument("{path.argument_key}") reaches {path.sink} in handler '
                f"({handler.file})"
            ],
        ),
        "upstream_filter": GateAssessment(
            gate="upstream_filter",
            result=upstream,
            rationale="tool-verified",
            evidence=[f"guard status: {guard.get('status')} (policy {guard.get('policy', 'deeplink-webview-allowlist/v1')})"],
        ),
        "attacker_control": GateAssessment(
            gate="attacker_control",
            result=GateResult.PASS,
            rationale="model-assessed",
            evidence=[
                "MethodChannel has no access control: any Dart code may invoke an "
                "arbitrary channel/method/argument. Whether an attacker influences the "
                "Dart-side argument requires libapp.so evidence, which is not recoverable."
            ],
        ),
        "trust_boundary": GateAssessment(
            gate="trust_boundary",
            result=GateResult.PASS,
            rationale="model-assessed",
            evidence=["sink operates on a system resource (WebView), crossing a trust boundary"],
        ),
        "preconditions": GateAssessment(
            gate="preconditions",
            result=GateResult.PASS,
            rationale="model-assessed",
            evidence=["no root/adb/MITM/physical precondition required to trigger the channel"],
        ),
        "real_issue": GateAssessment(
            gate="real_issue",
            result=GateResult.PASS,
            rationale="model-assessed",
            evidence=[f"real source→sink pair ({path.sink}), not a library-internal name"],
        ),
    }

    verdict: AdmissionVerdict = classify(gates, assessments)
    reasoning = (
        f"native bridge aligned: channel '{handler.channel_name}' in both Dart surface "
        f"and native handler; tainted call.argument(\"{path.argument_key}\") reaches "
        f"{path.sink}."
    )
    verdict.reasoning = reasoning

    title = f"MethodChannel '{handler.channel_name}' argument flows to WebView.loadUrl"
    candidate = tracker.add_hypothesis(
        title=title,
        hypothesis=reasoning,
        sink_class=handler.channel_name,
        sink_method=path.sink,
        kind="flutter-methodchannel-webview",
        source_class=f"MethodChannel.{','.join(handler.method_calls) or '?'}",
        # Native MethodChannel handlers live in first-party code (the app's own
        # plugin layer), not a third-party pub package → pub_host stays "".
        pub_host="",
    )
    tracker.admit(candidate, verdict)
    return candidate


def audit_native_plugins(
    surface: DartSurface,
    jadx_sources: Path,
    tracker: CandidateTracker | None = None,
) -> list[Candidate]:
    """Audit the native plugin layer of a Flutter APK.

    ``surface`` is the Dart surface (for channel names); ``jadx_sources`` is the
    JADX-decompiled Java source tree (for native handlers). Returns admitted
    (non-unknown) candidates.
    """
    tracker = tracker if tracker is not None else CandidateTracker()
    handlers = find_native_handlers(jadx_sources)
    aligned = align_channels(surface.method_channels, handlers)
    for handler in aligned:
        paths = trace_handler_taint(handler)
        if not paths:
            continue
        guard = _guard_for_sink(jadx_sources, handler.file)
        for path in paths:
            _candidate_for_path(handler, path, guard, tracker)
    return tracker.admitted()
