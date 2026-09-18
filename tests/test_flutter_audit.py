"""Tests for the Flutter agentic-audit subsystem.

Covers:
  - six_gate.classify  (full classification matrix)
  - flutter_detect     (Flutter / AOT / obfuscation detection from a zip)
  - surface_extract    (string extraction, pub-cache leakage → deps)
  - candidate          (dedup, budget, retry, failure-path, evidence merge)
  - agent_auditor      (hypothesis → verify → refute loop with a scripted LLM)
"""
from __future__ import annotations

import io
import zipfile
from pathlib import Path

import pytest

from ampkit_static.flutter.agent_auditor import (
    AgentAuditor,
    ScriptedLLM,
    SourceIndex,
    extract_json,
    verify_gates,
)
from ampkit_static.flutter.candidate import (
    Budget,
    Candidate,
    CandidateTracker,
    dedup_key,
)
from ampkit_static.flutter.flutter_detect import (
    detect_flutter,
    inspect_snapshot_flags,
)
from ampkit_static.flutter.six_gate import (
    HARDENING,
    MITIGATED,
    NOISE,
    UNKNOWN,
    VULNERABILITY,
    GateResult,
    classify,
)
from ampkit_static.flutter.surface_extract import DartSurface, extract_surface
from ampkit_static.flutter.orchestrate import audit_apk, render_report, write_report
from ampkit_static.flutter.pub_fetcher import PubFetcher, _candidate_urls, _extract_dart_sources
from ampkit_static.flutter.surface_extract import DartDependency


# ────────────────────────────────────────────────────────────
# six_gate
# ────────────────────────────────────────────────────────────

def _g(**gates):
    return {k: v for k, v in gates.items()}


ALL_PASS = _g(
    reachability=GateResult.PASS,
    attacker_control=GateResult.PASS,
    trust_boundary=GateResult.PASS,
    preconditions=GateResult.PASS,
    upstream_filter=GateResult.PASS,
    real_issue=GateResult.PASS,
)


def test_all_pass_is_vulnerability():
    assert classify(ALL_PASS).classification == VULNERABILITY


def test_code_smell_is_noise():
    gates = dict(ALL_PASS, real_issue=GateResult.FAIL)
    assert classify(gates).classification == NOISE


def test_unreachable_is_noise():
    gates = dict(ALL_PASS, reachability=GateResult.FAIL)
    assert classify(gates).classification == NOISE


def test_upstream_filter_is_mitigated():
    gates = dict(ALL_PASS, upstream_filter=GateResult.FAIL)
    assert classify(gates).classification == MITIGATED


def test_upstream_filter_mitigated_even_if_reachability_unknown():
    # cf. F1 deep-link url: reachability partial, but host allowlist backstops it.
    gates = dict(ALL_PASS, upstream_filter=GateResult.FAIL, reachability=GateResult.UNKNOWN)
    assert classify(gates).classification == MITIGATED


@pytest.mark.parametrize(
    "gate",
    ["attacker_control", "trust_boundary", "preconditions"],
)
def test_attacker_trust_precondition_fail_is_hardening(gate):
    gates = dict(ALL_PASS, **{gate: GateResult.FAIL})
    assert classify(gates).classification == HARDENING


def test_reachability_unknown_is_unknown():
    gates = dict(ALL_PASS, reachability=GateResult.UNKNOWN)
    assert classify(gates).classification == UNKNOWN


def test_residual_unknown_demotes_vulnerability_to_unknown():
    gates = dict(ALL_PASS, preconditions=GateResult.UNKNOWN)
    assert classify(gates).classification == UNKNOWN


def test_accepts_string_results():
    # String forms should coerce to the same result as enums.
    assert classify({k: v.value for k, v in ALL_PASS.items()}).classification == VULNERABILITY


def test_missing_gates_default_unknown():
    # Every gate defaults to unknown; reachability unknown → unknown.
    assert classify({}).classification == UNKNOWN


# ────────────────────────────────────────────────────────────
# flutter_detect
# ────────────────────────────────────────────────────────────

def _make_apk(entries: dict[str, bytes]) -> Path:
    buf = io.BytesIO()
    with zipfile.ZipFile(buf, "w") as zf:
        for name, data in entries.items():
            zf.writestr(name, data)
    buf.seek(0)
    p = Path("/tmp/test_flutter.apk")
    p.write_bytes(buf.read())
    return p


def _snapshot(product=True, obfuscate=False, dedup=True) -> bytes:
    flags = []
    if product:
        flags.append(b"product")
    if obfuscate:
        flags.append(b"obfuscate")
    if dedup:
        flags.append(b"dedup_instructions")
    return b"SNAPSHOT\x00" + b",".join(flags) + b"\x00payload"


def test_detect_flutter_aot_unobfuscated(tmp_path):
    apk = tmp_path / "app.apk"
    with zipfile.ZipFile(apk, "w") as zf:
        zf.writestr("lib/arm64-v8a/libapp.so", b"\x7fELF" + _snapshot())
        zf.writestr("lib/arm64-v8a/libflutter.so", b"\x7fELF")
        zf.writestr("assets/flutter_assets/isolate_snapshot_data", _snapshot())
        zf.writestr("assets/flutter_assets/kernel_blob.bin", b"")  # not JIT, AOT wins
    target = detect_flutter(apk)
    assert target.is_flutter
    assert target.is_aot
    assert not target.is_obfuscated
    assert "arm64-v8a" in target.abis
    assert target.analyzable
    assert target.snapshot_flags["product"] is True
    assert target.snapshot_flags["obfuscate"] is False


def test_detect_flutter_obfuscated(tmp_path):
    apk = tmp_path / "app.apk"
    with zipfile.ZipFile(apk, "w") as zf:
        zf.writestr("lib/arm64-v8a/libapp.so", b"\x7fELF")
        zf.writestr("lib/arm64-v8a/libflutter.so", b"\x7fELF")
        zf.writestr("assets/flutter_assets/isolate_snapshot_data", _snapshot(obfuscate=True))
    target = detect_flutter(apk)
    assert target.is_obfuscated


def test_detect_not_flutter(tmp_path):
    apk = tmp_path / "app.apk"
    with zipfile.ZipFile(apk, "w") as zf:
        zf.writestr("classes.dex", b"dex")
    assert not detect_flutter(apk).is_flutter


def test_inspect_snapshot_flags():
    assert inspect_snapshot_flags(b"product,dedup_instructions") == {
        "product": True,
        "obfuscate": False,
        "dedup_instructions": True,
    }


# ────────────────────────────────────────────────────────────
# surface_extract
# ────────────────────────────────────────────────────────────

def test_extract_surface_recovers_deps_urls_channels():
    blob = (
        b"\x00" + b"http://pub.cai-inc.com/api/v1 "
        b"package:flutter_official_webview/webview_interceptor.dart "
        b"com.example/native_channel "
        b"file:///Users/x/.pub-cache/hosted/pub.cai-inc.com/http-0.13.5/lib/src/base_client.dart "
        b"file:///Users/x/.pub-cache/hosted/pub.cai-inc.com/http-0.13.5/lib/src/response.dart "
        b"\x00"
    )
    surface = extract_surface(blob)
    assert any("pub.cai-inc.com" in u for u in surface.urls)
    assert any("flutter_official_webview" in p for p in surface.package_paths)
    assert "com.example/native_channel" in surface.method_channels
    deps = {(d.name, d.version, d.pub_host) for d in surface.dependencies}
    assert ("http", "0.13.5", "pub.cai-inc.com") in deps
    # dedup: two leaked paths for the same dep → one dependency entry
    assert sum(1 for d in surface.dependencies if d.name == "http") == 1


def test_surface_merge_dedups():
    a = extract_surface(b"http://a.example " + b"package:x/a.dart ")
    b = extract_surface(b"http://a.example " + b"http://b.example ")
    merged = a.merge(b)
    assert merged.urls.count("http://a.example") == 1
    assert "http://b.example" in merged.urls


# ────────────────────────────────────────────────────────────
# candidate
# ────────────────────────────────────────────────────────────

def test_dedup_key_is_location_based():
    # Same sink, different wording → same key.
    assert dedup_key("WebView", "loadUrl", "deeplink") == dedup_key("WebView", "loadUrl", "deeplink")
    # Different source → different key.
    assert dedup_key("WebView", "loadUrl", "deeplink", "A") != dedup_key("WebView", "loadUrl", "deeplink", "B")


def test_tracker_merges_duplicate_candidates():
    tracker = CandidateTracker()
    a = tracker.add_hypothesis("h1", "open redirect", "WebView", "loadUrl", "deeplink", "A")
    b = tracker.add_hypothesis("h2", "open redirect (alt)", "WebView", "loadUrl", "deeplink", "A")
    assert len(tracker) == 1
    assert a is b  # merged into the canonical candidate


def test_tracker_budget():
    budget = Budget(total=100)
    assert budget.spend(40)
    assert budget.spend(40)
    assert not budget.spend(40)  # would exceed 100
    assert budget.spent() == 80
    assert budget.remaining() == 20


def test_tracker_budget_unbounded():
    budget = Budget(total=None)
    assert budget.spend(10**9)
    assert budget.remaining() is None


def test_tracker_retry_and_failure_paths():
    tracker = CandidateTracker(max_attempts=2)
    c = tracker.add_hypothesis("h", "x", "C", "m", "k")
    tracker.record_failure(c, "tool timeout")
    assert tracker.can_retry(c)
    assert tracker.retry(c)
    assert tracker.retry(c)
    assert not tracker.retry(c)  # attempts budget exhausted
    assert c.attempts == 2
    assert "tool timeout" in c.failure_paths


def test_tracker_falsify_records_path():
    tracker = CandidateTracker()
    c = tracker.add_hypothesis("h", "x", "C", "m", "k")
    tracker.falsify(c, "dead parameter, never used")
    assert c.status == "falsified"
    assert "dead parameter, never used" in c.failure_paths
    assert c in tracker.falsified()


# ────────────────────────────────────────────────────────────
# agent_auditor
# ────────────────────────────────────────────────────────────

def test_extract_json_handles_fence_and_prose():
    assert extract_json('prefix ```json\n{"a": 1}\n``` suffix') == {"a": 1}
    assert extract_json('text [1,2,3] tail') == [1, 2, 3]
    assert extract_json("no json here") is None


def _hypothesis_response(**gate_overrides):
    import json

    gates = {
        "reachability": "pass",
        "attacker_control": "pass",
        "trust_boundary": "pass",
        "preconditions": "pass",
        "upstream_filter": "unknown",
        "real_issue": "pass",
    }
    gates.update(gate_overrides)
    return json.dumps(
        [
            {
                "title": "Deep-link open redirect",
                "hypothesis": "arbitrary URL loaded into WebView",
                "sink_class": "flutter_official_webview",
                "sink_method": "loadUrl",
                "kind": "deeplink-webview",
                "source_class": "zcy://app/client",
                "gates": gates,
            }
        ]
    )


def test_audit_loop_filters_and_refutes(tmp_path):
    # Surface with a filter marker in the recovered dependency → the deterministic
    # verify pass sees "allowlist" → gate 5 FAIL → classify → mitigated (a note,
    # not a vulnerability; cf. F1 deep-link host-allowlist backstop).
    surface = DartSurface(
        string_literals=["loadUrl", "zcy://app/client?url=X", "com.example/channel"],
        urls=["http://evil.example"],
    )
    source_index = SourceIndex(
        {
            "flutter_official_webview": (
                "class WebView { void loadUrl(String url) {} }\n"
                "bool isAppHost(String host) => allowlist.contains(host);\n"
            )
        }
    )
    # Scripted responses: first = hypotheses, second = refutation (unused, since
    # mitigated candidates are not refuted).
    llm = ScriptedLLM(
        [
            _hypothesis_response(),
            '{"refuted": true, "reason": "host allowlist blocks non-whitelisted URLs"}',
        ]
    )
    auditor = AgentAuditor(surface, source_index, llm)
    candidates = auditor.audit()

    # Admitted as a *mitigated* note (real issue, but upstream filter blocks it) —
    # NOT falsified, and NOT a vulnerability.
    assert len(candidates) == 1
    cand = candidates[0]
    assert cand.verdict == MITIGATED
    assert cand.status == "verified"
    assert cand.admission["gates"]["upstream_filter"]["result"] == "fail"


def test_verify_gates_detects_upstream_filter():
    from ampkit_static.flutter.agent_auditor import Hypothesis, ToolBox

    surface = DartSurface(string_literals=["loadUrl"])
    idx = SourceIndex({"pkg": "void loadUrl(){} allowlist"})
    hyp = Hypothesis(
        title="t", hypothesis="h", sink_class="pkg", sink_method="loadUrl", kind="k",
        preliminary_gates={"upstream_filter": "pass", "reachability": "pass"},
    )
    gates = verify_gates(hyp, ToolBox(surface, idx))
    assert gates["upstream_filter"].result is GateResult.FAIL
    assert any("allowlist" in e for e in gates["upstream_filter"].evidence)


def test_verify_gates_detects_library_class_smell():
    from ampkit_static.flutter.agent_auditor import Hypothesis, ToolBox

    surface = DartSurface()
    idx = SourceIndex({})
    hyp = Hypothesis(
        title="t", hypothesis="h", sink_class="pointycastle_ECBBlockCipher",
        sink_method="process", kind="crypto",
        preliminary_gates={"real_issue": "pass"},
    )
    gates = verify_gates(hyp, ToolBox(surface, idx))
    assert gates["real_issue"].result is GateResult.FAIL


def test_audit_loop_vulnerability_admitted_when_clean(tmp_path):
    # A hypothesis that positively asserts NOT filtered (upstream_filter=pass)
    # and no filter marker in source → clean vulnerability admission.
    surface = DartSurface(
        string_literals=["loadUrl", "zcy://app/client?url=X"],
        urls=["http://evil.example"],
    )
    source_index = SourceIndex({"flutter_official_webview": "void loadUrl(String u){}"})
    llm = ScriptedLLM(
        [
            _hypothesis_response(upstream_filter="pass"),
            '{"refuted": false, "reason": "no upstream filter found"}',
        ]
    )
    auditor = AgentAuditor(surface, source_index, llm)
    candidates = auditor.audit()

    assert len(candidates) == 1
    assert candidates[0].verdict == VULNERABILITY
    assert candidates[0].status == "verified"


def test_audit_loop_unknown_stays_unrefuted_but_tracked(tmp_path):
    # upstream_filter unknown → classify → unknown → refute pass runs and does
    # not falsify (model says "refuted": false), candidate remains unknown.
    surface = DartSurface(string_literals=["loadUrl"])
    source_index = SourceIndex({})
    llm = ScriptedLLM([_hypothesis_response(), '{"refuted": false, "reason": "n/a"}'])
    auditor = AgentAuditor(surface, source_index, llm)
    candidates = auditor.audit()

    assert len(auditor.tracker) == 1
    cand = next(iter(auditor.tracker))
    assert cand.verdict == UNKNOWN
    # unknown is not admitted (report only surfaces actionable/decided findings).
    assert candidates == []


# ────────────────────────────────────────────────────────────
# orchestrate (end-to-end)
# ────────────────────────────────────────────────────────────

def _make_flutter_apk(tmp_path, obfuscate=False):
    apk = tmp_path / "flutter.apk"
    snapshot = _snapshot(obfuscate=obfuscate)
    libapp = (
        b"\x7fELF"
        b"loadUrl http://evil.example/steal zcy://app/client?url=X "
        b"com.example/native_channel "
    )
    with zipfile.ZipFile(apk, "w") as zf:
        zf.writestr("lib/arm64-v8a/libapp.so", libapp)
        zf.writestr("lib/arm64-v8a/libflutter.so", b"\x7fELF")
        zf.writestr("assets/flutter_assets/isolate_snapshot_data", snapshot)
    return apk


def test_audit_apk_end_to_end(tmp_path):
    apk = _make_flutter_apk(tmp_path)
    # upstream_filter=pass + no filter marker → clean vulnerability admission.
    llm = ScriptedLLM(
        [_hypothesis_response(upstream_filter="pass"), '{"refuted": false, "reason": "n/a"}']
    )
    result = audit_apk(apk, llm)

    assert result.target.analyzable
    assert any("evil.example" in u for u in result.surface.urls)
    assert "com.example/native_channel" in result.surface.method_channels
    assert len(result.tracker) == 1
    summary = result.summary()
    assert summary["is_flutter"] is True
    assert summary["candidates"]["vulnerability"] == 1


def test_audit_apk_skips_non_flutter(tmp_path):
    apk = tmp_path / "plain.apk"
    with zipfile.ZipFile(apk, "w") as zf:
        zf.writestr("classes.dex", b"dex")
    result = audit_apk(apk, ScriptedLLM([]))
    assert not result.target.analyzable
    assert result.candidates == []


def test_render_report_and_write(tmp_path):
    apk = _make_flutter_apk(tmp_path)
    llm = ScriptedLLM(
        [_hypothesis_response(upstream_filter="pass"), '{"refuted": false, "reason": "n/a"}']
    )
    result = audit_apk(apk, llm)

    report = render_report(result)
    assert "Flutter 静态审计报告" in report
    assert "六关判定" in report
    assert "[已确认漏洞]" in report

    out = tmp_path / "out"
    path = write_report(result, out)
    assert path.is_file()
    assert (out / "findings.json").is_file()


# ────────────────────────────────────────────────────────────
# pub_fetcher (offline: URL construction + tar extraction only)
# ────────────────────────────────────────────────────────────

def test_candidate_urls_prefers_leaked_host():
    urls = _candidate_urls("http", "0.13.5", "pub.cai-inc.com")
    assert urls[0].startswith("https://pub.cai-inc.com/packages/http/versions/0.13.5")
    # falls back to public mirrors after the leaked host
    assert any("pub.dev" in u for u in urls)


def test_extract_dart_sources_filters_lib_only():
    import io
    import tarfile

    buf = io.BytesIO()
    with tarfile.open(fileobj=buf, mode="w:gz") as tar:
        def add(name, content):
            info = tarfile.TarInfo(name=name)
            data = content.encode()
            info.size = len(data)
            tar.addfile(info, io.BytesIO(data))

        add("http-0.13.5/lib/src/client.dart", "class Client {}")
        add("http-0.13.5/lib/http.dart", "library http;")
        add("http-0.13.5/test/client_test.dart", "SHOULD BE SKIPPED")
        add("http-0.13.5/README.md", "SKIP")
    buf.seek(0)

    text = _extract_dart_sources(buf.read())
    assert "class Client {}" in text
    assert "library http;" in text
    assert "SHOULD BE SKIPPED" not in text
    assert "SKIP" not in text
