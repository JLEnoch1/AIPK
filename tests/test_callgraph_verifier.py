"""Unit tests for callgraph_verifier.py (DEC-028).

Tests the CallGraph edge loading, signature utilities, and LLM trace
verification against mock CallGraph data.
"""
from __future__ import annotations

import json
import tempfile
from pathlib import Path

import pytest

from ampkit_static.callgraph_verifier import (
    _method_name,
    _short_sig,
    _verify_callgraph_edge,
    _verify_jimple_flow,
    _verify_sink_match,
    load_callgraph_edges,
    verify_llm_trace,
)


# ─── Test data ───

MOCK_CALLGRAPH_EDGES = {
    # Source method calls intermediate
    "<com.example.A: void onCreate(android.os.Bundle)>": {
        "<com.example.A: void processData(android.net.Uri)>",
        "<com.example.B: void fetchData(android.content.Intent)>",
        "<android.app.Activity: void onCreate(android.os.Bundle)>",
    },
    # Intermediate calls another intermediate
    "<com.example.A: void processData(android.net.Uri)>": {
        "<com.example.A: void loadWebView(android.webkit.WebView,java.lang.String)>",
        "<android.net.Uri: java.lang.String toString()>",
    },
    # Intermediate calls sink
    "<com.example.A: void loadWebView(android.webkit.WebView,java.lang.String)>": {
        "<android.webkit.WebView: void loadUrl(java.lang.String)>",
    },
    # CHA virtual dispatch: interface vs concrete implementation
    "<com.example.I: void foo()>": {
        "<com.example.B: void foo()>",
    },
    # Unrelated method
    "<com.example.C: void bar()>": {
        "<com.example.C: void baz()>",
    },
}


# ─── _short_sig() tests ───


class TestShortSig:
    def test_standard_jimple_signature(self):
        sig = "<com.example.A: void onCreate(android.os.Bundle)>"
        assert _short_sig(sig) == "com.example.A.onCreate"

    def test_with_return_type(self):
        sig = "<android.net.Uri: java.lang.String toString()>"
        assert _short_sig(sig) == "android.net.Uri.toString"

    def test_with_array_return_type(self):
        sig = "<java.lang.String: java.lang.String[] split(java.lang.String)>"
        assert _short_sig(sig) == "java.lang.String.split"

    def test_with_multiple_params(self):
        sig = "<com.example.A: void loadWebView(android.webkit.WebView,java.lang.String)>"
        assert _short_sig(sig) == "com.example.A.loadWebView"

    def test_empty_string(self):
        assert _short_sig("") == ""

    def test_non_jimple_signature(self):
        assert _short_sig("void foo()") == "void foo()"

    def test_inner_class(self):
        sig = "<com.example.A$Inner: void run()>"
        assert _short_sig(sig) == "com.example.A$Inner.run"


# ─── _method_name() tests ───


class TestMethodName:
    def test_standard_jimple_signature(self):
        sig = "<com.example.A: void onCreate(android.os.Bundle)>"
        assert _method_name(sig) == "onCreate"

    def test_with_return_type(self):
        sig = "<android.net.Uri: java.lang.String toString()>"
        assert _method_name(sig) == "toString"

    def test_empty_string(self):
        assert _method_name("") == ""

    def test_non_jimple_signature(self):
        assert _method_name("void foo()") == "void foo()"


# ─── load_callgraph_edges() tests ───


class TestLoadCallgraphEdges:
    def test_load_valid_json(self, tmp_path):
        edges = [
            {"src": "<A: void foo()>", "tgt": "<B: void bar()>"},
            {"src": "<A: void foo()>", "tgt": "<C: void baz()>"},
            {"src": "<B: void bar()>", "tgt": "<C: void baz()>"},
        ]
        json_path = tmp_path / "callgraph_edges.json"
        json_path.write_text(json.dumps({"edges": edges}))

        result = load_callgraph_edges(json_path)
        assert "<A: void foo()>" in result
        assert "<B: void bar()>" in result["<A: void foo()>"]
        assert "<C: void baz()>" in result["<A: void foo()>"]
        assert len(result) == 2  # A and B are callers

    def test_load_nonexistent_file(self):
        result = load_callgraph_edges(Path("/nonexistent/file.json"))
        assert result == {}

    def test_load_invalid_json(self, tmp_path):
        json_path = tmp_path / "bad.json"
        json_path.write_text("not json")
        result = load_callgraph_edges(json_path)
        assert result == {}

    def test_load_empty_edges(self, tmp_path):
        json_path = tmp_path / "empty.json"
        json_path.write_text(json.dumps({"edges": []}))
        result = load_callgraph_edges(json_path)
        assert result == {}

    def test_load_with_missing_fields(self, tmp_path):
        edges = [
            {"src": "<A: void foo()>", "tgt": "<B: void bar()>"},
            {"src": "", "tgt": "<C: void baz()>"},  # empty src
            {"src": "<D: void qux()>", "tgt": ""},  # empty tgt
            {"not_an_edge": True},  # missing fields
        ]
        json_path = tmp_path / "partial.json"
        json_path.write_text(json.dumps({"edges": edges}))

        result = load_callgraph_edges(json_path)
        assert len(result) == 1  # Only the valid edge
        assert "<B: void bar()>" in result["<A: void foo()>"]


class TestLoadCallgraphEdgesJsonl:
    """Tests for JSONL format support in load_callgraph_edges()."""

    def test_load_valid_jsonl(self, tmp_path):
        lines = [
            '{"src": "<A: void foo()>", "tgt": "<B: void bar()>"}',
            '{"src": "<A: void foo()>", "tgt": "<C: void baz()>"}',
            '{"src": "<B: void bar()>", "tgt": "<C: void baz()>"}',
        ]
        jsonl_path = tmp_path / "callgraph_edges.jsonl"
        jsonl_path.write_text("\n".join(lines) + "\n")

        result = load_callgraph_edges(jsonl_path)
        assert "<A: void foo()>" in result
        assert "<B: void bar()>" in result["<A: void foo()>"]
        assert "<C: void baz()>" in result["<A: void foo()>"]
        assert len(result) == 2  # A and B are callers

    def test_load_jsonl_with_blank_lines(self, tmp_path):
        lines = [
            '{"src": "<A: void foo()>", "tgt": "<B: void bar()>"}',
            '',
            '  ',
            '{"src": "<B: void bar()>", "tgt": "<C: void baz()>"}',
        ]
        jsonl_path = tmp_path / "callgraph_edges.jsonl"
        jsonl_path.write_text("\n".join(lines) + "\n")

        result = load_callgraph_edges(jsonl_path)
        assert len(result) == 2

    def test_load_jsonl_with_malformed_lines(self, tmp_path):
        lines = [
            '{"src": "<A: void foo()>", "tgt": "<B: void bar()>"}',
            'not json',
            '{"src": "<C: void baz()>", "tgt": "<D: void qux()>"}',
        ]
        jsonl_path = tmp_path / "callgraph_edges.jsonl"
        jsonl_path.write_text("\n".join(lines) + "\n")

        result = load_callgraph_edges(jsonl_path)
        assert len(result) == 2  # Malformed line skipped
        assert "<B: void bar()>" in result["<A: void foo()>"]
        assert "<D: void qux()>" in result["<C: void baz()>"]

    def test_load_jsonl_empty_file(self, tmp_path):
        jsonl_path = tmp_path / "empty.jsonl"
        jsonl_path.write_text("")
        result = load_callgraph_edges(jsonl_path)
        assert result == {}

    def test_auto_detect_jsonl_by_extension(self, tmp_path):
        lines = ['{"src": "<A: void foo()>", "tgt": "<B: void bar()>"}']
        jsonl_path = tmp_path / "edges.jsonl"
        jsonl_path.write_text("\n".join(lines) + "\n")
        result = load_callgraph_edges(jsonl_path)
        assert len(result) == 1

    def test_auto_detect_json_by_extension(self, tmp_path):
        json_path = tmp_path / "edges.json"
        json_path.write_text(json.dumps({"edges": [
            {"src": "<A: void foo()>", "tgt": "<B: void bar()>"}
        ]}))
        result = load_callgraph_edges(json_path)
        assert len(result) == 1

    def test_auto_detect_json_by_content(self, tmp_path):
        """File without .json/.jsonl extension: detect JSON by leading {"edges"."""
        edge_path = tmp_path / "edges.dat"
        edge_path.write_text(json.dumps({"edges": [
            {"src": "<A: void foo()>", "tgt": "<B: void bar()>"}
        ]}))
        result = load_callgraph_edges(edge_path)
        assert len(result) == 1

    def test_auto_detect_jsonl_by_content(self, tmp_path):
        """File without .json/.jsonl extension: detect JSONL by leading {"src"."""
        edge_path = tmp_path / "edges.dat"
        edge_path.write_text('{"src": "<A: void foo()>", "tgt": "<B: void bar()>"}\n')
        result = load_callgraph_edges(edge_path)
        assert len(result) == 1

    def test_jsonl_with_empty_fields(self, tmp_path):
        lines = [
            '{"src": "<A: void foo()>", "tgt": "<B: void bar()>"}',
            '{"src": "", "tgt": "<C: void baz()>"}',
            '{"src": "<D: void qux()>", "tgt": ""}',
        ]
        jsonl_path = tmp_path / "edges.jsonl"
        jsonl_path.write_text("\n".join(lines) + "\n")
        result = load_callgraph_edges(jsonl_path)
        assert len(result) == 1  # Only the first edge is valid


# ─── _verify_callgraph_edge() tests ───


class TestVerifyCallgraphEdge:
    def test_exact_match(self):
        result = _verify_callgraph_edge(
            "<com.example.A: void onCreate(android.os.Bundle)>",
            "<com.example.A: void processData(android.net.Uri)>",
            MOCK_CALLGRAPH_EDGES,
        )
        assert result["confirmed"] is True
        assert result["fuzzy"] is False
        assert result["match_type"] == "exact"

    def test_no_match(self):
        result = _verify_callgraph_edge(
            "<com.example.A: void onCreate(android.os.Bundle)>",
            "<com.example.Z: void nonexistent()>",
            MOCK_CALLGRAPH_EDGES,
        )
        assert result["confirmed"] is False

    def test_fuzzy_method_name_match(self):
        # LLM says <com.example.A: void foo()> but CG has
        # <com.example.B: void foo()> as a callee of <com.example.I: void foo()>
        result = _verify_callgraph_edge(
            "<com.example.I: void foo()>",
            "<com.example.A: void foo()>",
            MOCK_CALLGRAPH_EDGES,
        )
        assert result["confirmed"] is True
        assert result["fuzzy"] is True
        assert result["match_type"] == "fuzzy_method_name"
        assert result["matched_as"] == "<com.example.B: void foo()>"

    def test_unknown_caller(self):
        result = _verify_callgraph_edge(
            "<com.example.Z: void unknown()>",
            "<com.example.A: void processData(android.net.Uri)>",
            MOCK_CALLGRAPH_EDGES,
        )
        assert result["confirmed"] is False


# ─── verify_llm_trace() tests ───


class TestVerifyLlmTrace:
    def test_full_trace_verified(self):
        """Full trace from source → intermediate → sink, all edges confirmed."""
        llm_trace = {
            "source_method_signature": "<com.example.A: void onCreate(android.os.Bundle)>",
            "sink_method_signature": "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            "intermediate_method_signatures": [
                "<com.example.A: void processData(android.net.Uri)>",
                "<com.example.A: void loadWebView(android.webkit.WebView,java.lang.String)>",
            ],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES)
        assert result["verification_level"] == "callgraph_verified"
        assert result["total_edges"] == 3  # source→inter1, inter1→inter2, inter2→sink
        assert result["confirmed_count"] == 3
        assert len(result["unconfirmed_edges"]) == 0

    def test_direct_source_to_sink_verified(self):
        """Direct source→sink edge (no intermediates)."""
        llm_trace = {
            "source_method_signature": "<com.example.A: void onCreate(android.os.Bundle)>",
            "sink_method_signature": "<com.example.A: void processData(android.net.Uri)>",
            "intermediate_method_signatures": [],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES)
        assert result["verification_level"] == "callgraph_verified"
        assert result["total_edges"] == 1
        assert result["confirmed_count"] == 1

    def test_partial_trace(self):
        """Some edges confirmed, but not all."""
        llm_trace = {
            "source_method_signature": "<com.example.A: void onCreate(android.os.Bundle)>",
            "sink_method_signature": "<com.example.Z: void nonexistent()>",
            "intermediate_method_signatures": [
                "<com.example.A: void processData(android.net.Uri)>",
            ],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES)
        assert result["verification_level"] == "partial"
        assert result["confirmed_count"] == 1  # source→intermediate confirmed
        assert len(result["unconfirmed_edges"]) == 1  # intermediate→sink not found

    def test_unverified_trace(self):
        """No edges confirmed at all."""
        llm_trace = {
            "source_method_signature": "<com.example.Z: void unknown()>",
            "sink_method_signature": "<com.example.Z: void nonexistent()>",
            "intermediate_method_signatures": [],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES)
        assert result["verification_level"] == "unverified"
        assert result["confirmed_count"] == 0

    def test_missing_source(self):
        """Missing source_method_signature → unverified."""
        llm_trace = {
            "source_method_signature": "",
            "sink_method_signature": "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            "intermediate_method_signatures": [],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES)
        assert result["verification_level"] == "unverified"
        assert "missing source or sink" in result["reason"]

    def test_missing_sink(self):
        """Missing sink_method_signature → unverified."""
        llm_trace = {
            "source_method_signature": "<com.example.A: void onCreate(android.os.Bundle)>",
            "sink_method_signature": "",
            "intermediate_method_signatures": [],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES)
        assert result["verification_level"] == "unverified"

    def test_fuzzy_match_cha_dispatch(self):
        """LLM specifies callee with different class, but CG has same method name via CHA dispatch.

        The LLM says <com.example.I: void foo()> calls <com.example.A: void foo()>,
        but the CG has <com.example.I: void foo()> calling <com.example.B: void foo()>.
        This is a fuzzy match because the method name is the same but the class differs.
        """
        llm_trace = {
            "source_method_signature": "<com.example.I: void foo()>",
            "sink_method_signature": "<com.example.A: void foo()>",  # LLM says A, CG has B
            "intermediate_method_signatures": [],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES)
        assert result["verification_level"] == "callgraph_verified"
        assert len(result["fuzzy_matches"]) == 1

    def test_empty_callgraph_edges(self):
        """Empty callgraph → all traces unverified."""
        llm_trace = {
            "source_method_signature": "<com.example.A: void onCreate(android.os.Bundle)>",
            "sink_method_signature": "<com.example.B: void foo()>",
            "intermediate_method_signatures": [],
        }
        result = verify_llm_trace(llm_trace, {})
        assert result["verification_level"] == "unverified"

    def test_dedup_intermediate_signatures(self):
        """Duplicate intermediate signatures are deduplicated."""
        llm_trace = {
            "source_method_signature": "<com.example.A: void onCreate(android.os.Bundle)>",
            "sink_method_signature": "<com.example.A: void processData(android.net.Uri)>",
            "intermediate_method_signatures": [
                "<com.example.A: void processData(android.net.Uri)>",  # same as sink
            ],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES)
        # The call chain should be: source → sink (deduped)
        assert result["verification_level"] == "callgraph_verified"


# ─── _verify_jimple_flow() tests ───


class TestVerifyJimpleFlow:
    def test_intra_procedural_flow_found(self):
        """Source method body contains both source API and sink invoke."""
        jimple_methods = {
            "<com.example.A: void onCreate(android.os.Bundle)>": [
                "$r2 = virtualinvoke $r1.<android.content.Intent: android.net.Uri getData()>",
                "virtualinvoke $r4.<android.webkit.WebView: void loadUrl(java.lang.String)>($r3)",
            ],
        }
        result = _verify_jimple_flow(
            "<com.example.A: void onCreate(android.os.Bundle)>",
            "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            jimple_methods,
        )
        assert result["verified"] is True

    def test_no_intra_procedural_flow(self):
        """No data flow evidence in the method body."""
        jimple_methods = {
            "<com.example.A: void onCreate(android.os.Bundle)>": [
                "$r0 := @this",
                "return",
            ],
        }
        result = _verify_jimple_flow(
            "<com.example.A: void onCreate(android.os.Bundle)>",
            "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            jimple_methods,
        )
        assert result["verified"] is False

    def test_method_not_in_jimple(self):
        """Source method not found in Jimple."""
        result = _verify_jimple_flow(
            "<com.example.Z: void unknown()>",
            "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            {},
        )
        assert result["verified"] is False


# ─── Evidence chain integration tests ───


class TestEvidenceChainIntegration:
    """Test that callgraph_verified_llm evidence level is properly scored."""

    def test_callgraph_verified_llm_dataflow_score(self):
        """callgraph_verified_llm should get dataflow=1."""
        from ampkit_static.evidence_chain import score_dataflow
        finding = {
            "evidence_level": "callgraph_verified_llm",
            "taint_path": [],
        }
        score, rationale = score_dataflow(finding)
        assert score == 1
        assert "callgraph-verified" in rationale

    def test_callgraph_verified_llm_completeness_score(self):
        """callgraph_verified_llm should get completeness=1."""
        from ampkit_static.evidence_chain import score_completeness
        finding = {
            "evidence_level": "callgraph_verified_llm",
            "coverage_gaps": [],
            "guard": {},
        }
        score, rationale = score_completeness(finding)
        assert score == 1
        assert "callgraph-verified" in rationale

    def test_callgraph_verified_llm_verdict(self):
        """callgraph_verified_llm should get verdict=needs_review."""
        from ampkit_static.evidence_chain import grade_verdict
        finding = {
            "evidence_level": "callgraph_verified_llm",
            "verdict": "needs_review",
            "guard": {"status": "not_seen"},
            "engines": ["llm"],
            "cross_validation": {},
        }
        graded = grade_verdict(finding)
        assert graded["verdict"] == "needs_review"

    def test_callgraph_verified_llm_confidence(self):
        """callgraph_verified_llm should get confidence=medium."""
        from ampkit_static.evidence_chain import _derive_confidence
        confidence = _derive_confidence(
            "callgraph_verified_llm", "not_seen", "not_validated", ["llm"]
        )
        assert confidence == "medium"

    def test_callgraph_verified_llm_not_demoted_by_dec028(self):
        """callgraph_verified_llm should NOT be demoted by DEC-028."""
        # Simulate the DEC-028 demotion logic from pipeline.py
        flowdroid_was_callgraph_only = True
        finding = {
            "evidence_level": "callgraph_verified_llm",
            "verdict": "needs_review",
            "scenario_id": "android.deeplink-webview",
        }
        # The check from pipeline.py:
        if (
            flowdroid_was_callgraph_only
            and finding.get("evidence_level") in ("llm_semantic_analysis", "callgraph_verified_llm")
        ):
            pass  # Preserve verdict
        else:
            finding["verdict"] = "info"
        assert finding["verdict"] == "needs_review"

    def test_llm_semantic_analysis_still_dataflow_zero(self):
        """llm_semantic_analysis should still get dataflow=0 (unchanged)."""
        from ampkit_static.evidence_chain import score_dataflow
        finding = {
            "evidence_level": "llm_semantic_analysis",
            "taint_path": [],
        }
        score, rationale = score_dataflow(finding)
        assert score == 0

    def test_applied_rules_includes_r6b(self):
        """callgraph_verified_llm should produce R6b in applied rules."""
        from ampkit_static.evidence_chain import _applied_rules
        rules = _applied_rules(
            "callgraph_verified_llm", ["llm"], "not_seen", "not_validated"
        )
        assert any("R6b" in r for r in rules)


# ─── Sink verification tests ───

# Scenario sinks for deeplink-webview
DL_WEBVIEW_SINKS = [
    "<android.webkit.WebView: void loadUrl(java.lang.String)>",
    "<android.webkit.WebView: void loadUrl(java.lang.String,java.util.Map)>",
]

# Callgraph with custom wrapper class
SINK_TEST_CG_EDGES = {
    "<com.example.CustomWebView: void loadUrl(java.lang.String)>": {
        "<android.webkit.WebView: void loadUrl(java.lang.String)>",
    },
    "<com.example.CustomWebView: void navigateTo(java.lang.String)>": {
        "<com.example.CustomWebView: void loadUrl(java.lang.String)>",
    },
    "<com.example.A: void onCreate(android.os.Bundle)>": {
        "<com.example.A: void processData(android.net.Uri)>",
        "<android.util.Log: int d(java.lang.String,java.lang.String)>",
    },
}


class TestVerifySinkMatch:
    """Test the 3-level sink matching logic."""

    def test_exact_match(self):
        """LLM's sink exactly matches a scenario sink."""
        result = _verify_sink_match(
            "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            DL_WEBVIEW_SINKS,
            SINK_TEST_CG_EDGES,
        )
        assert result["sink_match_level"] == "exact"
        assert result["matched_sink_sig"] == "<android.webkit.WebView: void loadUrl(java.lang.String)>"

    def test_method_name_match_custom_wrapper(self):
        """CustomWebView.loadUrl() matches WebView.loadUrl() by method name."""
        result = _verify_sink_match(
            "<com.example.CustomWebView: void loadUrl(java.lang.String)>",
            DL_WEBVIEW_SINKS,
            SINK_TEST_CG_EDGES,
        )
        assert result["sink_match_level"] == "method_name"
        assert "loadUrl" in result["sink_match_note"]
        assert result["matched_sink_sig"] == "<android.webkit.WebView: void loadUrl(java.lang.String)>"

    def test_transitive_match_indirect_wrapper(self):
        """CustomWebView.navigateTo() → loadUrl() → WebView.loadUrl() (2 hops)."""
        result = _verify_sink_match(
            "<com.example.CustomWebView: void navigateTo(java.lang.String)>",
            DL_WEBVIEW_SINKS,
            SINK_TEST_CG_EDGES,
        )
        assert result["sink_match_level"] == "transitive"
        assert "2 hops" in result["sink_match_note"]
        assert result["matched_sink_sig"] == "<android.webkit.WebView: void loadUrl(java.lang.String)>"

    def test_transitive_match_1_hop(self):
        """CustomWebView.loadUrl() directly calls WebView.loadUrl() (1 hop)."""
        # This should match via method_name first (level 1), not transitive (level 0).
        # But if we use a method name that doesn't match, transitive kicks in.
        # Let's test with a custom class that has a different method name.
        cg = {
            "<com.example.Wrapper: void showPage(java.lang.String)>": {
                "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            },
        }
        result = _verify_sink_match(
            "<com.example.Wrapper: void showPage(java.lang.String)>",
            DL_WEBVIEW_SINKS,
            cg,
        )
        assert result["sink_match_level"] == "transitive"
        assert "1 hop" in result["sink_match_note"]

    def test_no_match_unrelated_sink(self):
        """Log.d() does not match any scenario sink for deeplink-webview."""
        result = _verify_sink_match(
            "<android.util.Log: int d(java.lang.String,java.lang.String)>",
            DL_WEBVIEW_SINKS,
            SINK_TEST_CG_EDGES,
        )
        assert result["sink_match_level"] == "none"
        assert result["matched_sink_sig"] == ""

    def test_no_match_empty_callgraph(self):
        """Empty callgraph: method_name still works, but transitive doesn't."""
        # A method with matching name should still get method_name match
        result = _verify_sink_match(
            "<com.example.CustomWebView: void loadUrl(java.lang.String)>",
            DL_WEBVIEW_SINKS,
            {},  # empty callgraph
        )
        assert result["sink_match_level"] == "method_name"

    def test_no_match_no_callgraph_no_method_name(self):
        """Empty callgraph AND no method name match → none."""
        result = _verify_sink_match(
            "<com.example.Wrapper: void showPage(java.lang.String)>",
            DL_WEBVIEW_SINKS,
            {},
        )
        assert result["sink_match_level"] == "none"

    def test_no_scenario_sinks_skips_verification(self):
        """No scenario sinks defined → skip sink verification (returns exact)."""
        result = _verify_sink_match(
            "<android.util.Log: int d(java.lang.String,java.lang.String)>",
            [],  # empty scenario sinks
            SINK_TEST_CG_EDGES,
        )
        assert result["sink_match_level"] == "exact"
        assert "skipping" in result["sink_match_note"]


class TestVerifyLlmTraceWithSinkMatch:
    """Test verify_llm_trace() with scenario_sink_sigs parameter."""

    def test_verified_with_exact_sink(self):
        """Full trace verified + sink matches exactly."""
        llm_trace = {
            "source_method_signature": "<com.example.A: void onCreate(android.os.Bundle)>",
            "sink_method_signature": "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            "intermediate_method_signatures": [
                "<com.example.A: void processData(android.net.Uri)>",
                "<com.example.A: void loadWebView(android.webkit.WebView,java.lang.String)>",
            ],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES, scenario_sink_sigs=DL_WEBVIEW_SINKS)
        assert result["verification_level"] == "callgraph_verified"
        assert result["sink_match_level"] == "exact"

    def test_verified_with_wrong_sink(self):
        """Full trace verified but sink doesn't match scenario → sink_match_level=none."""
        llm_trace = {
            "source_method_signature": "<com.example.A: void onCreate(android.os.Bundle)>",
            "sink_method_signature": "<android.util.Log: int d(java.lang.String,java.lang.String)>",
            "intermediate_method_signatures": [],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES, scenario_sink_sigs=DL_WEBVIEW_SINKS)
        assert result["verification_level"] == "unverified"  # edge not in callgraph
        assert result["sink_match_level"] == "none"

    def test_no_scenario_sinks_backward_compatible(self):
        """Without scenario_sink_sigs, no sink match fields in result (backward compatible)."""
        llm_trace = {
            "source_method_signature": "<com.example.A: void onCreate(android.os.Bundle)>",
            "sink_method_signature": "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            "intermediate_method_signatures": [
                "<com.example.A: void processData(android.net.Uri)>",
                "<com.example.A: void loadWebView(android.webkit.WebView,java.lang.String)>",
            ],
        }
        result = verify_llm_trace(llm_trace, MOCK_CALLGRAPH_EDGES)
        assert result["verification_level"] == "callgraph_verified"
        assert "sink_match_level" not in result  # backward compatible

    def test_method_name_match_sink_in_result(self):
        """Custom wrapper class sink gets method_name match."""
        llm_trace = {
            "source_method_signature": "<com.example.A: void onCreate(android.os.Bundle)>",
            "sink_method_signature": "<com.example.CustomWebView: void loadUrl(java.lang.String)>",
            "intermediate_method_signatures": [],
        }
        # Build a callgraph with this edge
        cg = {
            "<com.example.A: void onCreate(android.os.Bundle)>": {
                "<com.example.CustomWebView: void loadUrl(java.lang.String)>",
            },
        }
        result = verify_llm_trace(llm_trace, cg, scenario_sink_sigs=DL_WEBVIEW_SINKS)
        assert result["verification_level"] == "callgraph_verified"
        assert result["sink_match_level"] == "method_name"


class TestEvidenceChainSinkMatch:
    """Test that sink_match_level=none downgrades dataflow to 0."""

    def test_callgraph_verified_llm_sink_match_none_dataflow_zero(self):
        """sink_match_level=none → dataflow=0 (not 1)."""
        from ampkit_static.evidence_chain import score_dataflow
        finding = {
            "evidence_level": "callgraph_verified_llm",
            "taint_path": [],
            "callgraph_verification": {
                "sink_match_level": "none",
                "sink_match_note": "LLM sink does not match scenario sink",
            },
        }
        score, rationale = score_dataflow(finding)
        assert score == 0
        assert "not a scenario sink" in rationale

    def test_callgraph_verified_llm_sink_match_exact_dataflow_one(self):
        """sink_match_level=exact → dataflow=1 (unchanged)."""
        from ampkit_static.evidence_chain import score_dataflow
        finding = {
            "evidence_level": "callgraph_verified_llm",
            "taint_path": [],
            "callgraph_verification": {
                "sink_match_level": "exact",
                "sink_match_note": "LLM sink exactly matches scenario sink",
            },
        }
        score, rationale = score_dataflow(finding)
        assert score == 1

    def test_callgraph_verified_llm_sink_match_method_name_dataflow_one(self):
        """sink_match_level=method_name → dataflow=1."""
        from ampkit_static.evidence_chain import score_dataflow
        finding = {
            "evidence_level": "callgraph_verified_llm",
            "taint_path": [],
            "callgraph_verification": {
                "sink_match_level": "method_name",
                "sink_match_note": "method name matches",
            },
        }
        score, rationale = score_dataflow(finding)
        assert score == 1

    def test_callgraph_verified_llm_sink_match_transitive_dataflow_one(self):
        """sink_match_level=transitive → dataflow=1."""
        from ampkit_static.evidence_chain import score_dataflow
        finding = {
            "evidence_level": "callgraph_verified_llm",
            "taint_path": [],
            "callgraph_verification": {
                "sink_match_level": "transitive",
                "sink_match_note": "LLM sink reaches scenario sink via 2 hops",
            },
        }
        score, rationale = score_dataflow(finding)
        assert score == 1

    def test_callgraph_verified_llm_no_sink_match_field_dataflow_one(self):
        """No sink_match_level in callgraph_verification → dataflow=1 (backward compatible)."""
        from ampkit_static.evidence_chain import score_dataflow
        finding = {
            "evidence_level": "callgraph_verified_llm",
            "taint_path": [],
            "callgraph_verification": {},  # no sink_match_level
        }
        score, rationale = score_dataflow(finding)
        assert score == 1

    # ── cha_reachable (symmetric to callgraph_verified_llm) ──

    def test_cha_reachable_dataflow_score_is_1(self) -> None:
        """CHA reachability confirms source→sink path in callgraph → dataflow=1."""
        from ampkit_static.evidence_chain import score_dataflow
        finding = {
            "evidence_level": "cha_reachable",
            "taint_path": [],
        }
        score, rationale = score_dataflow(finding)
        assert score == 1
        assert "CHA" in rationale or "BFS" in rationale

    def test_cha_reachable_completeness_is_1(self) -> None:
        """CHA reachability is degraded (no automated taint path) → completeness=1."""
        from ampkit_static.evidence_chain import score_completeness
        finding = {
            "evidence_level": "cha_reachable",
        }
        score, rationale = score_completeness(finding)
        assert score == 1

    def test_cha_reachable_verdict_is_needs_review(self) -> None:
        """CHA reachability → verdict=needs_review (Rule 6c)."""
        from ampkit_static.evidence_chain import grade_verdict
        finding = {
            "evidence_level": "cha_reachable",
            "verdict": "info",
            "guard": {"status": "not_seen"},
        }
        graded = grade_verdict(finding)
        assert graded["verdict"] == "needs_review"

    def test_cha_reachable_confidence_is_medium(self) -> None:
        """CHA reachability → confidence=medium (structural evidence, no taint path)."""
        from ampkit_static.evidence_chain import _derive_confidence
        assert _derive_confidence("cha_reachable", "not_seen", "unconfirmed", []) == "medium"

    def test_cha_reachable_applied_rules_includes_R6c(self) -> None:
        """Rule 6c label appears in applied_rules."""
        from ampkit_static.evidence_chain import _applied_rules
        rules = _applied_rules("cha_reachable", [], "not_seen", "unconfirmed")
        assert any("R6c" in r for r in rules)

    def test_cha_reachable_symmetric_with_callgraph_verified_llm(self) -> None:
        """Both evidence levels produce the same dataflow and verdict."""
        from ampkit_static.evidence_chain import score_dataflow, grade_verdict
        for el in ("cha_reachable", "callgraph_verified_llm"):
            finding = {
                "evidence_level": el,
                "verdict": "info",
                "taint_path": [],
                "guard": {"status": "not_seen"},
            }
            if el == "callgraph_verified_llm":
                finding["callgraph_verification"] = {}
            df_score, _ = score_dataflow(finding)
            graded = grade_verdict(finding)
            assert df_score == 1, f"{el}: expected dataflow=1"
            assert graded["verdict"] == "needs_review", f"{el}: expected needs_review"
