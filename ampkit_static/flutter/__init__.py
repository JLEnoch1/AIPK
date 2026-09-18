"""Flutter AOT analysis subsystem for AIPK.

Flutter AOT APKs keep their Dart business logic in ``lib/<abi>/libapp.so``
(native machine code), which the Java-centric pipeline (JADX / Semgrep /
FlowDroid / AppShark) never sees. This subpackage adds the Flutter path:

  flutter_detect   — detect Flutter / AOT / obfuscation from the APK + snapshot.
  surface_extract  — extract the string-based Dart analysis surface from libapp.so
                     (package paths, URLs, method channels, pub-cache leak → deps).
  six_gate         — candidate admission standard: six gates, deterministic verdict.
  candidate        — dedup / budget / retry / failure-path / evidence merge.
  agent_auditor    — agentic loop: LLM hypotheses → executable verification →
                     adversarial refutation → six-gate admission.
  native_channel   — MethodChannel handler extraction from JADX source, Dart↔native
                     channel alignment, handler-internal taint tracing.
  native_auditor   — native-bridge evidence → six-gate candidates (reuses the
                     deeplink-webview guard evaluator for upstream_filter).
  orchestrate      — end-to-end audit_apk() + maintainer-grade report.

Typical use (standalone):

    from ampkit_static.flutter import audit_apk, render_report
    result = audit_apk(Path("app.apk"))   # requires LLM configured for the
                                          # agentic hypothesis/refute steps
    print(render_report(result))
"""
from __future__ import annotations

from .agent_auditor import AgentAuditor, RealLLM, SourceIndex
from .candidate import Budget, Candidate, CandidateTracker
from .flutter_detect import FlutterTarget, detect_flutter, inspect_snapshot_flags
from .native_auditor import audit_native_plugins
from .native_channel import NativeHandler, TaintPath, align_channels, find_native_handlers, trace_handler_taint
from .orchestrate import AuditResult, audit_apk, render_report, write_report
from .pub_fetcher import PubFetcher
from .six_gate import (
    CLASSIFICATIONS,
    AdmissionVerdict,
    GateAssessment,
    GateResult,
    classify,
)
from .surface_extract import DartDependency, DartSurface, extract_surface

__all__ = [
    "AdmissionVerdict",
    "AgentAuditor",
    "AuditResult",
    "Budget",
    "Candidate",
    "CandidateTracker",
    "CLASSIFICATIONS",
    "DartDependency",
    "DartSurface",
    "FlutterTarget",
    "GateAssessment",
    "GateResult",
    "NativeHandler",
    "PubFetcher",
    "RealLLM",
    "SourceIndex",
    "TaintPath",
    "align_channels",
    "audit_apk",
    "audit_native_plugins",
    "classify",
    "detect_flutter",
    "extract_surface",
    "find_native_handlers",
    "inspect_snapshot_flags",
    "render_report",
    "trace_handler_taint",
    "write_report",
]
