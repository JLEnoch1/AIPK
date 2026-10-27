"""Unit tests for cha_exporter.py (PLAN-001).

Tests the CHA exporter's Python-side logic: result type, JSONL loading,
line counting, and format detection. Does NOT require a real APK or
FlowDroid installation (those are integration tests).
"""
from __future__ import annotations

import json
import tempfile
from pathlib import Path

import pytest

from ampkit_static.cha_exporter import (
    ChaExportResult,
    _count_jsonl_lines,
    load_callgraph_edges_jsonl,
)
from ampkit_static.callgraph_verifier import load_callgraph_edges


# ─── ChaExportResult tests ───


class TestChaExportResult:
    def test_is_complete_when_complete(self):
        r = ChaExportResult(status="complete", edge_count=42, path=Path("/tmp/edges.jsonl"),
                            elapsed_ms=1000, stderr="")
        assert r.is_complete()

    def test_is_complete_zero_edges(self):
        r = ChaExportResult(status="complete", edge_count=0, path=Path("/tmp/edges.jsonl"),
                            elapsed_ms=1000, stderr="")
        assert not r.is_complete()  # 0 edges → not complete

    def test_is_complete_error(self):
        r = ChaExportResult(status="error", edge_count=0, path=None,
                            elapsed_ms=500, stderr="boom")
        assert not r.is_complete()

    def test_is_complete_timeout(self):
        r = ChaExportResult(status="timeout", edge_count=0, path=None,
                            elapsed_ms=60000, stderr="timeout")
        assert not r.is_complete()

    def test_is_complete_empty(self):
        r = ChaExportResult(status="empty", edge_count=0, path=Path("/tmp/edges.jsonl"),
                            elapsed_ms=1000, stderr="")
        assert not r.is_complete()

    def test_to_dict(self):
        r = ChaExportResult(status="complete", edge_count=10, path=Path("/tmp/edges.jsonl"),
                            elapsed_ms=2000, stderr="", cached=True)
        d = r.to_dict()
        assert d["stage"] == "cha_export"
        assert d["status"] == "complete"
        assert d["edge_count"] == 10
        assert d["cached"] is True

    def test_to_dict_no_path(self):
        r = ChaExportResult(status="error", edge_count=0, path=None,
                            elapsed_ms=100, stderr="fail")
        d = r.to_dict()
        assert d["path"] is None


# ─── _count_jsonl_lines tests ───


class TestCountJsonlLines:
    def test_count_lines(self, tmp_path):
        p = tmp_path / "edges.jsonl"
        p.write_text('{"src":"A","tgt":"B"}\n{"src":"C","tgt":"D"}\n')
        assert _count_jsonl_lines(p) == 2

    def test_count_with_blank_lines(self, tmp_path):
        p = tmp_path / "edges.jsonl"
        p.write_text('{"src":"A","tgt":"B"}\n\n  \n{"src":"C","tgt":"D"}\n')
        assert _count_jsonl_lines(p) == 2

    def test_count_empty_file(self, tmp_path):
        p = tmp_path / "edges.jsonl"
        p.write_text("")
        assert _count_jsonl_lines(p) == 0

    def test_count_nonexistent_file(self):
        assert _count_jsonl_lines(Path("/nonexistent/file.jsonl")) == 0


# ─── load_callgraph_edges_jsonl tests ───


class TestLoadCallgraphEdgesJsonl:
    def test_load_valid_jsonl(self, tmp_path):
        lines = [
            '{"src": "<A: void foo()>", "tgt": "<B: void bar()>"}',
            '{"src": "<A: void foo()>", "tgt": "<C: void baz()>"}',
            '{"src": "<B: void bar()>", "tgt": "<C: void baz()>"}',
        ]
        p = tmp_path / "edges.jsonl"
        p.write_text("\n".join(lines) + "\n")

        result = load_callgraph_edges_jsonl(p)
        assert "<A: void foo()>" in result
        assert "<B: void bar()>" in result["<A: void foo()>"]
        assert "<C: void baz()>" in result["<A: void foo()>"]
        assert len(result) == 2

    def test_load_empty_jsonl(self, tmp_path):
        p = tmp_path / "empty.jsonl"
        p.write_text("")
        result = load_callgraph_edges_jsonl(p)
        assert result == {}

    def test_load_nonexistent(self):
        result = load_callgraph_edges_jsonl(Path("/nonexistent/file.jsonl"))
        assert result == {}

    def test_malformed_lines_skipped(self, tmp_path):
        lines = [
            '{"src": "<A: void foo()>", "tgt": "<B: void bar()>"}',
            'this is not json',
            '{"src": "<C: void baz()>", "tgt": "<D: void qux()>"}',
        ]
        p = tmp_path / "edges.jsonl"
        p.write_text("\n".join(lines) + "\n")

        result = load_callgraph_edges_jsonl(p)
        assert len(result) == 2
        assert "<D: void qux()>" in result["<C: void baz()>"]

    def test_empty_src_tgt_skipped(self, tmp_path):
        lines = [
            '{"src": "", "tgt": "<B: void bar()>"}',
            '{"src": "<A: void foo()>", "tgt": ""}',
            '{"src": "<C: void baz()>", "tgt": "<D: void qux()>"}',
        ]
        p = tmp_path / "edges.jsonl"
        p.write_text("\n".join(lines) + "\n")

        result = load_callgraph_edges_jsonl(p)
        assert len(result) == 1

    def test_large_file_streaming(self, tmp_path):
        """Verify that JSONL loading works for large files (streaming, no full load)."""
        p = tmp_path / "large.jsonl"
        # Write 1000 edges
        with open(p, "w") as f:
            for i in range(1000):
                f.write(f'{{"src": "<Class{i}: void m()>", "tgt": "<Class{i+1}: void n()>"}}\n')

        result = load_callgraph_edges_jsonl(p)
        assert len(result) == 1000
        assert "<Class0: void m()>" in result
        assert "<Class1000: void n()>" not in result  # no outgoing edges for last


# ─── Cross-format compatibility tests ───


class TestCrossFormatCompat:
    """Verify that load_callgraph_edges from callgraph_verifier produces
    identical results whether reading JSON or JSONL."""

    EDGES = [
        {"src": "<com.example.A: void onCreate(android.os.Bundle)>",
         "tgt": "<com.example.A: void processData(android.net.Uri)>"},
        {"src": "<com.example.A: void processData(android.net.Uri)>",
         "tgt": "<android.webkit.WebView: void loadUrl(java.lang.String)>"},
        {"src": "<com.example.B: void fetchData(android.content.Intent)>",
         "tgt": "<android.content.Intent: android.net.Uri getData()>"},
    ]

    def test_json_and_jsonl_produce_same_adjacency(self, tmp_path):
        # Write JSON format
        json_path = tmp_path / "edges.json"
        json_path.write_text(json.dumps({"edges": self.EDGES}))

        # Write JSONL format
        jsonl_path = tmp_path / "edges.jsonl"
        with open(jsonl_path, "w") as f:
            for edge in self.EDGES:
                f.write(json.dumps(edge) + "\n")

        json_result = load_callgraph_edges(json_path)
        jsonl_result = load_callgraph_edges(jsonl_path)

        # Both should produce the same adjacency list
        assert set(json_result.keys()) == set(jsonl_result.keys())
        for key in json_result:
            assert json_result[key] == jsonl_result[key]
