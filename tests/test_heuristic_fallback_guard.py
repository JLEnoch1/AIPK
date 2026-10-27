"""Tests for formal guard evaluation in judge()'s heuristic-fallback branch.

On the default CHA path (no --enable-ifds), taint_required scenario findings
are produced by the heuristic-fallback branch of judge().  That branch used to
hardcode ``guard.status = "heuristic"``, so a provably guarded app (fail-closed
https+host allowlist) and a completely unguarded app produced byte-identical
guard evidence — the formal DeeplinkWebViewGuardEvaluator only ever ran on the
IFDS path.

The fix resolves the JADX display source from the semgrep anchor and calls
evaluate_guard() when a formal evaluator is registered for the scenario.

Test matrix (应命中 / 不应命中 / 异常输入):
  应命中   — provable allowlist guard → status=proven via formal_evaluator
  不应命中 — unguarded sink → not_seen; scenario without a registered
             evaluator → legacy heuristic status (behavior unchanged)
  异常输入 — sources=None, dangling anchor path, non-Java junk source:
             never crash, fall back to legacy heuristic/not_seen
"""
from __future__ import annotations

from pathlib import Path

from ampkit_static.pipeline import judge
from ampkit_static.scenario_pack import ScenarioPack

# Mirrors prototype/falsification-001/fixtures/safe: fail-closed allowlist
# (https scheme + fixed host, early return on rejection, sink after guard).
GUARDED_JAVA = '''package p;

import android.net.Uri;
import android.webkit.WebView;

public class Main {
    private static final String ALLOWED_SCHEME = "https";
    private static final String ALLOWED_HOST = "allowed.invalid";

    void run(String url, WebView w) {
        Uri candidate = Uri.parse(url);
        boolean allowed = ALLOWED_SCHEME.equals(candidate.getScheme())
                && ALLOWED_HOST.equals(candidate.getHost());
        if (!allowed) {
            return;
        }
        w.loadUrl(url);
    }
}
'''

# Mirrors prototype/falsification-001/fixtures/vulnerable: no validation at all.
UNGUARDED_JAVA = '''package p;

import android.webkit.WebView;

public class Main {
    void run(String url, WebView w) {
        w.loadUrl(url);
    }
}
'''


def _run_judge(
    tmp_path: Path,
    java_text: str | None,
    *,
    scenario_id: str = "android.deeplink-webview",
    rel: str = "p/Main.java",
    anchor_path: str | None = None,
    sources_root: Path | None = "...",  # type: ignore[assignment]
):
    """Drive judge() down the heuristic-fallback branch and return its output.

    sources_root="..." (sentinel) means tmp_path; None means "no JADX tree".
    """
    scenario = ScenarioPack.load().scenario(scenario_id)
    if java_text is not None:
        src = tmp_path / rel
        src.parent.mkdir(parents=True, exist_ok=True)
        src.write_text(java_text, encoding="utf-8")
    root = tmp_path if sources_root == "..." else sources_root
    anchor = rel if anchor_path is None else anchor_path
    facts = [
        {"scenario_id": scenario_id, "kind": "source", "rule_id": "r.source",
         "anchor": {"path": anchor, "line": 3, "engine": "semgrep"}},
        {"scenario_id": scenario_id, "kind": "sink", "rule_id": "r.sink",
         "anchor": {"path": anchor, "line": 9, "engine": "semgrep"}},
    ]
    manifest = {"facts": {"package": "p", "exported_browsable": True}}
    return judge(
        "a" * 64, "p", manifest, facts,
        {"status": "not_run", "errors": []},  # appshark never runs on default path
        [],                                    # no taint paths (default CHA path)
        root, True, scenario,
    )


# ─── 应命中: provable guard is formally proven ───


def test_provable_allowlist_guard_is_formally_proven(tmp_path: Path) -> None:
    findings, guard_traces = _run_judge(tmp_path, GUARDED_JAVA)
    assert len(findings) == 1
    guard = findings[0]["guard"]
    assert guard["status"] == "proven"
    assert guard["proven"] is True
    assert guard["assessment_method"] == "formal_evaluator"
    assert all(guard["proof_obligations"].values())
    # Guard trace recorded so the pipeline copies the source into evidence.
    assert guard_traces and guard_traces[0]["status"] == "proven"
    assert guard_traces[0]["path_identity"]


def test_unguarded_sink_guard_is_not_seen(tmp_path: Path) -> None:
    """不应命中 (guard): no validation in source → not_seen, never 'proven'."""
    findings, guard_traces = _run_judge(tmp_path, UNGUARDED_JAVA)
    guard = findings[0]["guard"]
    assert guard["status"] == "not_seen"
    assert guard["proven"] is False
    assert guard["assessment_method"] == "formal_evaluator"
    assert guard_traces and guard_traces[0]["status"] == "not_seen"


# ─── 不应命中: evaluator must not fire where it doesn't belong ───


def test_scenario_without_evaluator_keeps_legacy_heuristic(tmp_path: Path) -> None:
    """injection-command has no registered evaluator → behavior unchanged."""
    findings, guard_traces = _run_judge(
        tmp_path, UNGUARDED_JAVA, scenario_id="android.injection-command"
    )
    assert findings[0]["guard"] == {
        "status": "heuristic", "policy": "android.injection-command"
    }
    assert guard_traces == []


def test_guard_never_upgrades_verdict_on_default_path(tmp_path: Path) -> None:
    """PLAN-007 invariant: proven guard does not create proven/suppressed here."""
    findings, _ = _run_judge(tmp_path, GUARDED_JAVA)
    assert findings[0]["verdict"] == "needs_review"


# ─── 异常输入: degrade to legacy status, never crash ───


def test_sources_none_keeps_legacy_heuristic(tmp_path: Path) -> None:
    findings, guard_traces = _run_judge(
        tmp_path, GUARDED_JAVA, sources_root=None
    )
    assert findings[0]["guard"] == {
        "status": "heuristic", "policy": "android.deeplink-webview"
    }
    assert guard_traces == []


def test_dangling_anchor_path_keeps_legacy_heuristic(tmp_path: Path) -> None:
    findings, guard_traces = _run_judge(
        tmp_path, GUARDED_JAVA, anchor_path="p/DoesNotExist.java"
    )
    assert findings[0]["guard"]["status"] == "heuristic"
    assert guard_traces == []


def test_junk_source_file_does_not_crash(tmp_path: Path) -> None:
    findings, _ = _run_judge(tmp_path, "\x00\xff not java ((( @@@")
    guard = findings[0]["guard"]
    # No loadUrl sink in junk → evaluator reports not_seen, no exception.
    assert guard["status"] == "not_seen"
    assert guard["proven"] is False


def test_empty_source_file_does_not_crash(tmp_path: Path) -> None:
    findings, _ = _run_judge(tmp_path, "")
    assert findings[0]["guard"]["status"] == "not_seen"
