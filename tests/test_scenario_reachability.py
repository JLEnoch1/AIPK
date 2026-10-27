"""Unit tests for scenario_reachability.py — callgraph-first architecture (Plan B).

Tests cover:
  - P0: source→sink reachable via callgraph
  - P1: partial reachability (source or sink in callgraph, but no path)
  - P2: neither source nor sink in callgraph
  - Multi-hop paths (BFS depth > 1)
  - Fuzzy matching (CHA virtual dispatch)
  - Multiple sources/sinks per scenario
  - Scenarios without dataflow models
  - BFS depth limit
  - Empty callgraph
  - summarize_reachability() aggregation
  - solver_scenario_filter() decision logic
"""
from __future__ import annotations

import json
import tempfile
from pathlib import Path

import pytest

from ampkit_static.callgraph_verifier import load_callgraph_edges
from ampkit_static.scenario_pack import ScenarioConfig
from ampkit_static.scenario_reachability import (
    ScenarioReachability,
    _bfs_reachability,
    _sig_in_callgraph,
    check_scenario_reachability,
    check_scenario_reachability_from_file,
    solver_scenario_filter,
    summarize_reachability,
)


# ─── Helpers ───


def _make_scenario(
    scenario_id: str = "test.scenario",
    sources: list[str] | None = None,
    sinks: list[str] | None = None,
) -> ScenarioConfig:
    """Create a minimal ScenarioConfig for testing."""
    raw = {
        "scenario_id": scenario_id,
        "title": f"Test scenario {scenario_id}",
        "dataflow": {
            "sources": sources or [],
            "sinks": sinks or [],
        },
    }
    return ScenarioConfig(raw)


def _simple_callgraph() -> dict[str, set[str]]:
    """A simple callgraph for testing:

    A.getSource() → B.process() → C.danger()
    A.getSource() → D.helper() → C.danger()
    E.unrelated() → F.other()
    """
    return {
        "<A: void getSource()>": {
            "<B: void process()>",
            "<D: void helper()>",
        },
        "<B: void process()>": {
            "<C: void danger()>",
        },
        "<D: void helper()>": {
            "<C: void danger()>",
        },
        "<E: void unrelated()>": {
            "<F: void other()>",
        },
    }


# ─── _sig_in_callgraph tests ───


class TestSigInCallgraph:
    def test_exact_match_as_caller(self):
        cg = _simple_callgraph()
        assert _sig_in_callgraph("<A: void getSource()>", cg) is True

    def test_exact_match_as_callee(self):
        cg = _simple_callgraph()
        assert _sig_in_callgraph("<C: void danger()>", cg) is True

    def test_not_in_callgraph(self):
        cg = _simple_callgraph()
        assert _sig_in_callgraph("<X: void missing()>", cg) is False

    def test_fuzzy_match_method_name_as_caller(self):
        """CHA may resolve to a different concrete class."""
        cg = {"<B: void process()>": {"<C: void danger()>"}}
        # A.process() has the same method name as B.process()
        assert _sig_in_callgraph("<A: void process()>", cg) is True

    def test_fuzzy_match_method_name_as_callee(self):
        cg = {"<X: void foo()>": {"<C: void danger()>"}}
        # D.danger() has the same method name as C.danger()
        assert _sig_in_callgraph("<D: void danger()>", cg) is True

    def test_precomputed_callees_set(self):
        cg = _simple_callgraph()
        all_callees = set()
        for callees in cg.values():
            all_callees.update(callees)
        assert _sig_in_callgraph("<C: void danger()>", cg, all_callees) is True
        assert _sig_in_callgraph("<X: void missing()>", cg, all_callees) is False


# ─── _bfs_reachability tests ───


class TestBfsReachability:
    def test_direct_path(self):
        """Source calls sink directly."""
        cg = {"<A: void src()>": {"<B: void sink()>"}}
        results = _bfs_reachability(
            ["<A: void src()>"],
            ["<B: void sink()>"],
            cg,
        )
        assert len(results) == 1
        assert results[0]["source"] == "<A: void src()>"
        assert results[0]["sink"] == "<B: void sink()>"
        assert results[0]["depth"] == 1

    def test_two_hop_path(self):
        """Source → intermediate → sink."""
        cg = {
            "<A: void src()>": {"<B: void mid()>"},
            "<B: void mid()>": {"<C: void sink()>"},
        }
        results = _bfs_reachability(
            ["<A: void src()>"],
            ["<C: void sink()>"],
            cg,
        )
        assert len(results) == 1
        assert results[0]["depth"] == 2

    def test_multi_hop_path(self):
        """4-hop path."""
        cg = {
            "<A: void src()>": {"<B: void m1()>"},
            "<B: void m1()>": {"<C: void m2()>"},
            "<C: void m2()>": {"<D: void m3()>"},
            "<D: void m3()>": {"<E: void sink()>"},
        }
        results = _bfs_reachability(
            ["<A: void src()>"],
            ["<E: void sink()>"],
            cg,
        )
        assert len(results) == 1
        assert results[0]["depth"] == 4

    def test_no_path(self):
        """Source and sink both in callgraph, but no path between them."""
        cg = {
            "<A: void src()>": {"<B: void other()>"},
            "<C: void unrelated()>": {"<D: void sink()>"},
        }
        results = _bfs_reachability(
            ["<A: void src()>"],
            ["<D: void sink()>"],
            cg,
        )
        assert len(results) == 0

    def test_multiple_paths(self):
        """Multiple paths from source to sink."""
        cg = _simple_callgraph()
        results = _bfs_reachability(
            ["<A: void getSource()>"],
            ["<C: void danger()>"],
            cg,
        )
        # Should find at least one path (A→B→C or A→D→C)
        assert len(results) >= 1
        assert all(r["sink"] == "<C: void danger()>" for r in results)

    def test_fuzzy_target_match(self):
        """Sink method name matches but class differs (CHA virtual dispatch)."""
        cg = {"<A: void src()>": {"<B: void loadUrl()>"}}
        # Scenario defines WebView.loadUrl, callgraph has B.loadUrl
        results = _bfs_reachability(
            ["<A: void src()>"],
            ["<android.webkit.WebView: void loadUrl(java.lang.String)>"],
            cg,
        )
        assert len(results) >= 1
        assert results[0].get("fuzzy") is True

    def test_depth_limit(self):
        """Path longer than max_depth should not be found."""
        cg = {
            "<A: void src()>": {"<B: void m1()>"},
            "<B: void m1()>": {"<C: void m2()>"},
            "<C: void m2()>": {"<D: void sink()>"},
        }
        # With max_depth=2, cannot reach D.sink from A.src (needs 3 hops)
        results = _bfs_reachability(
            ["<A: void src()>"],
            ["<D: void sink()>"],
            cg,
            max_depth=2,
        )
        assert len(results) == 0

    def test_multiple_sources(self):
        """Multiple sources, one can reach the sink."""
        cg = {
            "<A: void src1()>": {"<C: void sink()>"},
            "<B: void src2()>": {"<D: void other()>"},
        }
        results = _bfs_reachability(
            ["<A: void src1()>", "<B: void src2()>"],
            ["<C: void sink()>"],
            cg,
        )
        assert len(results) == 1
        assert results[0]["source"] == "<A: void src1()>"


# ─── check_scenario_reachability tests ───


class TestCheckScenarioReachability:
    def test_p0_reachable(self):
        """Source→sink path exists in callgraph → P0."""
        cg = _simple_callgraph()
        scenario = _make_scenario(
            sources=["<A: void getSource()>"],
            sinks=["<C: void danger()>"],
        )
        results = check_scenario_reachability(cg, [scenario])
        assert len(results) == 1
        r = results[0]
        assert r.priority == "P0"
        assert r.reachable is True
        assert len(r.path_hints) >= 1
        assert r.has_dataflow_model is True

    def test_p1_partial_source_only(self):
        """Source is in callgraph, but sink is not → P1."""
        cg = {"<A: void src()>": {"<B: void other()>"}}
        scenario = _make_scenario(
            sources=["<A: void src()>"],
            sinks=["<Z: void missing()>"],
        )
        results = check_scenario_reachability(cg, [scenario])
        r = results[0]
        assert r.priority == "P1"
        assert r.reachable is False
        assert "<A: void src()>" in r.reachable_sources
        assert "<Z: void missing()>" in r.unreachable_sinks

    def test_p1_partial_sink_only(self):
        """Sink is in callgraph, but no source→sink path → P1."""
        cg = {"<X: void foo()>": {"<C: void sink()>"}}
        scenario = _make_scenario(
            sources=["<A: void src()>"],
            sinks=["<C: void sink()>"],
        )
        results = check_scenario_reachability(cg, [scenario])
        r = results[0]
        assert r.priority == "P1"
        assert r.reachable is False

    def test_p2_unreachable(self):
        """Neither source nor sink in callgraph → P2."""
        cg = {"<X: void foo()>": {"<Y: void bar()>"}}
        scenario = _make_scenario(
            sources=["<A: void src()>"],
            sinks=["<Z: void sink()>"],
        )
        results = check_scenario_reachability(cg, [scenario])
        r = results[0]
        assert r.priority == "P2"
        assert r.reachable is False
        assert "<A: void src()>" in r.unreachable_sources
        assert "<Z: void sink()>" in r.unreachable_sinks

    def test_no_dataflow_model(self):
        """Scenario without sources/sinks → P2, has_dataflow_model=False."""
        cg = _simple_callgraph()
        scenario = _make_scenario(sources=[], sinks=[])
        results = check_scenario_reachability(cg, [scenario])
        r = results[0]
        assert r.priority == "P2"
        assert r.has_dataflow_model is False
        assert "no dataflow model" in r.reason

    def test_multiple_sources_sinks(self):
        """Scenario with multiple sources and sinks."""
        cg = _simple_callgraph()
        scenario = _make_scenario(
            sources=["<A: void getSource()>", "<X: void missing()>"],
            sinks=["<C: void danger()>", "<Z: void notfound()>"],
        )
        results = check_scenario_reachability(cg, [scenario])
        r = results[0]
        assert r.priority == "P0"
        assert "<A: void getSource()>" in r.reachable_sources
        assert "<X: void missing()>" in r.unreachable_sources
        assert "<C: void danger()>" in r.reachable_sinks
        assert "<Z: void notfound()>" in r.unreachable_sinks

    def test_multiple_scenarios(self):
        """Multiple scenarios with different reachability."""
        cg = _simple_callgraph()
        scenarios = [
            _make_scenario(
                "test.p0",
                sources=["<A: void getSource()>"],
                sinks=["<C: void danger()>"],
            ),
            _make_scenario(
                "test.p1",
                sources=["<A: void getSource()>"],
                sinks=["<Z: void missing()>"],
            ),
            _make_scenario(
                "test.p2",
                sources=["<X: void missing()>"],
                sinks=["<Z: void also_missing()>"],
            ),
            _make_scenario(
                "test.no-model",
                sources=[],
                sinks=[],
            ),
        ]
        results = check_scenario_reachability(cg, scenarios)
        assert len(results) == 4
        assert results[0].priority == "P0"
        assert results[1].priority == "P1"
        assert results[2].priority == "P2"
        assert results[3].priority == "P2"
        assert results[3].has_dataflow_model is False

    def test_to_dict(self):
        """ScenarioReachability.to_dict() produces a valid dict."""
        cg = _simple_callgraph()
        scenario = _make_scenario(
            sources=["<A: void getSource()>"],
            sinks=["<C: void danger()>"],
        )
        results = check_scenario_reachability(cg, [scenario])
        d = results[0].to_dict()
        assert isinstance(d, dict)
        assert d["priority"] == "P0"
        assert d["reachable"] is True
        assert "path_hints" in d

    def test_empty_callgraph(self):
        """Empty callgraph → all scenarios P2."""
        scenario = _make_scenario(
            sources=["<A: void src()>"],
            sinks=["<B: void sink()>"],
        )
        results = check_scenario_reachability({}, [scenario])
        assert results[0].priority == "P2"

    def test_cha_virtual_dispatch(self):
        """CHA resolves to concrete class, scenario defines abstract class.

        Scenario says: <android.webkit.WebView: void loadUrl(java.lang.String)>
        Callgraph has: <com.example.CustomWebView: void loadUrl(java.lang.String)>
        """
        cg = {
            "<A: void src()>": {
                "<com.example.CustomWebView: void loadUrl(java.lang.String)>",
            },
        }
        scenario = _make_scenario(
            sources=["<A: void src()>"],
            sinks=["<android.webkit.WebView: void loadUrl(java.lang.String)>"],
        )
        results = check_scenario_reachability(cg, [scenario])
        # Should find the path via fuzzy matching
        r = results[0]
        assert r.priority == "P0", f"Expected P0, got {r.priority}: {r.reason}"
        assert r.reachable is True

    def test_source_as_callee(self):
        """Source is a callee (not a caller) — BFS must start from its caller.

        This is the typical Android pattern: Intent.getData() is called
        from within a method, and the method also calls WebView.loadUrl().

        Callgraph:
          onCreate() → getData()
          onCreate() → loadUrl()

        Scenario: source=getData(), sink=loadUrl()
        Expected: P0 (onCreate calls both source and sink)
        """
        cg = {
            "<dev.example.MainActivity: void onCreate(android.os.Bundle)>": {
                "<android.content.Intent: android.net.Uri getData()>",
                "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            },
        }
        scenario = _make_scenario(
            sources=["<android.content.Intent: android.net.Uri getData()>"],
            sinks=["<android.webkit.WebView: void loadUrl(java.lang.String)>"],
        )
        results = check_scenario_reachability(cg, [scenario])
        r = results[0]
        assert r.priority == "P0", f"Expected P0, got {r.priority}: {r.reason}"
        assert r.reachable is True
        assert len(r.path_hints) >= 1

    def test_source_as_callee_with_intermediate(self):
        """Source callee → intermediate → sink callee.

        Callgraph:
          onCreate() → getData()
          onCreate() → processUri()
          processUri() → loadUrl()

        Scenario: source=getData(), sink=loadUrl()
        Expected: P0 (onCreate → getData() and onCreate → processUri() → loadUrl())
        """
        cg = {
            "<dev.example.MainActivity: void onCreate(android.os.Bundle)>": {
                "<android.content.Intent: android.net.Uri getData()>",
                "<dev.example.Utils: void processUri()>",
            },
            "<dev.example.Utils: void processUri()>": {
                "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            },
        }
        scenario = _make_scenario(
            sources=["<android.content.Intent: android.net.Uri getData()>"],
            sinks=["<android.webkit.WebView: void loadUrl(java.lang.String)>"],
        )
        results = check_scenario_reachability(cg, [scenario])
        r = results[0]
        assert r.priority == "P0", f"Expected P0, got {r.priority}: {r.reason}"
        assert r.reachable is True


# ─── check_scenario_reachability_from_file tests ───


class TestCheckScenarioReachabilityFromFile:
    def test_load_from_json(self):
        """Load callgraph from JSON file and check reachability."""
        cg_data = {
            "edges": [
                {"src": "<A: void src()>", "tgt": "<B: void sink()>"},
            ]
        }
        with tempfile.NamedTemporaryFile(
            mode="w", suffix=".json", delete=False
        ) as f:
            json.dump(cg_data, f)
            f.flush()
            cg_path = Path(f.name)

        try:
            scenario = _make_scenario(
                sources=["<A: void src()>"],
                sinks=["<B: void sink()>"],
            )
            results = check_scenario_reachability_from_file(cg_path, [scenario])
            assert results[0].priority == "P0"
        finally:
            cg_path.unlink()

    def test_missing_file(self):
        """Missing callgraph file → all scenarios P2."""
        scenario = _make_scenario(
            sources=["<A: void src()>"],
            sinks=["<B: void sink()>"],
        )
        results = check_scenario_reachability_from_file(
            Path("/nonexistent/callgraph_edges.json"), [scenario]
        )
        assert results[0].priority == "P2"
        assert "callgraph not available" in results[0].reason


# ─── summarize_reachability tests ───


class TestSummarizeReachability:
    def test_mixed_priorities(self):
        results = [
            ScenarioReachability(
                scenario_id="s1",
                priority="P0",
                reachable=True,
                reachable_sources=["<A: void src()>"],
                reachable_sinks=["<B: void sink()>"],
                path_hints=[{"source": "<A: void src()>", "sink": "<B: void sink()>", "depth": 1}],
                unreachable_sources=[],
                unreachable_sinks=[],
                reason="reachable",
                has_dataflow_model=True,
            ),
            ScenarioReachability(
                scenario_id="s2",
                priority="P1",
                reachable=False,
                reachable_sources=["<A: void src()>"],
                reachable_sinks=[],
                path_hints=[],
                unreachable_sources=[],
                unreachable_sinks=["<Z: void sink()>"],
                reason="partial",
                has_dataflow_model=True,
            ),
            ScenarioReachability(
                scenario_id="s3",
                priority="P2",
                reachable=False,
                reachable_sources=[],
                reachable_sinks=[],
                path_hints=[],
                unreachable_sources=["<X: void src()>"],
                unreachable_sinks=["<Z: void sink()>"],
                reason="unreachable",
                has_dataflow_model=True,
            ),
        ]
        summary = summarize_reachability(results)
        assert summary["total"] == 3
        assert summary["p0_count"] == 1
        assert summary["p1_count"] == 1
        assert summary["p2_count"] == 1
        assert summary["p0_scenario_ids"] == ["s1"]
        assert summary["p1_scenario_ids"] == ["s2"]
        assert summary["p2_scenario_ids"] == ["s3"]
        assert "s1" in summary["solver_candidates"]
        assert "s2" in summary["solver_candidates"]
        assert "s3" not in summary["solver_candidates"]

    def test_empty_results(self):
        summary = summarize_reachability([])
        assert summary["total"] == 0
        assert summary["p0_count"] == 0


# ─── solver_scenario_filter tests ───


class TestSolverScenarioFilter:
    def test_filter_actions(self):
        results = [
            ScenarioReachability(
                scenario_id="p0",
                priority="P0",
                reachable=True,
                reachable_sources=["<A: void src()>"],
                reachable_sinks=["<B: void sink()>"],
                path_hints=[],
                unreachable_sources=[],
                unreachable_sinks=[],
                reason="reachable",
                has_dataflow_model=True,
            ),
            ScenarioReachability(
                scenario_id="p1",
                priority="P1",
                reachable=False,
                reachable_sources=["<A: void src()>"],
                reachable_sinks=[],
                path_hints=[],
                unreachable_sources=[],
                unreachable_sinks=["<Z: void sink()>"],
                reason="partial",
                has_dataflow_model=True,
            ),
            ScenarioReachability(
                scenario_id="p2",
                priority="P2",
                reachable=False,
                reachable_sources=[],
                reachable_sinks=[],
                path_hints=[],
                unreachable_sources=["<X: void src()>"],
                unreachable_sinks=["<Z: void sink()>"],
                reason="unreachable",
                has_dataflow_model=True,
            ),
            ScenarioReachability(
                scenario_id="nomodel",
                priority="P2",
                reachable=False,
                reachable_sources=[],
                reachable_sinks=[],
                path_hints=[],
                unreachable_sources=[],
                unreachable_sinks=[],
                reason="no dataflow model",
                has_dataflow_model=False,
            ),
        ]
        actions = solver_scenario_filter(results, ["p0", "p1", "p2", "nomodel"])
        assert actions["p0"] == "run_full"
        assert actions["p1"] == "run_reduced"
        assert actions["p2"] == "skip"
        assert actions["nomodel"] == "no_dataflow_model"

    def test_missing_scenario_defaults_to_full(self):
        """Scenario not in reachability results → default to run_full."""
        actions = solver_scenario_filter([], ["unknown"])
        assert actions["unknown"] == "run_full"

    def test_partial_selection(self):
        """Only some scenarios are selected."""
        results = [
            ScenarioReachability(
                scenario_id="s1",
                priority="P0",
                reachable=True,
                reachable_sources=[],
                reachable_sinks=[],
                path_hints=[],
                unreachable_sources=[],
                unreachable_sinks=[],
                reason="reachable",
                has_dataflow_model=True,
            ),
            ScenarioReachability(
                scenario_id="s2",
                priority="P2",
                reachable=False,
                reachable_sources=[],
                reachable_sinks=[],
                path_hints=[],
                unreachable_sources=[],
                unreachable_sinks=[],
                reason="unreachable",
                has_dataflow_model=True,
            ),
        ]
        actions = solver_scenario_filter(results, ["s1"])
        assert "s1" in actions
        assert "s2" not in actions
