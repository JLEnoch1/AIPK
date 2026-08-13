"""Graph integrity gate — validates CHA callgraph completeness before downstream analysis.

When the CHA callgraph is incomplete (e.g., too few edges, missing entry points),
downstream analysis (LLM semantic review, callgraph verification) would produce
unreliable results. This module acts as a quality gate:

  pass → proceed to LLM/callgraph verification
  fail → scan status = incomplete, no LLM analysis

Entry coverage metric:
  - Count the APK's exported components from manifest
  - Count how many have at least one incoming callgraph edge
  - Coverage = (components with edges) / (total exported components)
  - Threshold: ≥80% (frozen initial value, adjustable per REQ-007)

Additional checks:
  - Minimum edge count: ≥1 (empty callgraph is always fail)
  - Edge file exists and is non-empty JSONL

PLAN-004 (REQ-004): Graph integrity gate — fail → incomplete, no LLM.
"""
from __future__ import annotations

import json
import logging
from pathlib import Path
from typing import Any

logger = logging.getLogger("ampkit_static.graph_gate")

# Default entry coverage threshold (PLAN-004 TBD: frozen at 80%)
DEFAULT_ENTRY_COVERAGE_THRESHOLD = 0.80


def check_graph_gate(
    callgraph_edges_path: Path,
    manifest_facts: dict[str, Any] | None = None,
    *,
    entry_coverage_threshold: float = DEFAULT_ENTRY_COVERAGE_THRESHOLD,
) -> GraphGateResult:
    """Check callgraph integrity gate.

    Args:
        callgraph_edges_path: Path to callgraph_edges.jsonl from cha_exporter.
        manifest_facts: Manifest analysis facts (exported_components list).
        entry_coverage_threshold: Minimum fraction of exported components
            that must have incoming callgraph edges (default: 0.80).

    Returns:
        GraphGateResult with pass/fail, metrics, and rationale.
    """
    from ampkit_static.cha_exporter import _count_jsonl_lines

    metrics: dict[str, Any] = {}
    failures: list[str] = []

    # ── Check 1: Edge file exists and is non-empty ──
    if not callgraph_edges_path.is_file():
        return GraphGateResult(
            passed=False,
            metrics={"edge_count": 0, "entry_coverage": 0.0},
            failures=["callgraph edge file does not exist"],
        )

    edge_count = _count_jsonl_lines(callgraph_edges_path)
    metrics["edge_count"] = edge_count

    if edge_count == 0:
        return GraphGateResult(
            passed=False,
            metrics=metrics,
            failures=["callgraph has 0 edges (empty file)"],
        )

    # ── Check 2: Entry coverage ──
    # Load edge adjacency to check which methods appear
    if manifest_facts:
        exported_components = manifest_facts.get("exported_components") or []
        component_names: set[str] = set()
        for comp in exported_components:
            name = str(comp.get("name") or "").strip()
            if name:
                pkg = str(manifest_facts.get("package") or "").strip()
                if name.startswith(".") and pkg:
                    name = pkg + name
                elif "." not in name and pkg:
                    name = pkg + "." + name
                component_names.add(name)

        if component_names:
            # Check which components have edges in the callgraph
            # A component "has edges" if any method in that component appears
            # as a caller in the callgraph edges.
            components_with_edges = 0
            total_components = len(component_names)

            # Load method signatures from callgraph edges
            caller_classes: set[str] = set()
            try:
                with open(callgraph_edges_path, "r", encoding="utf-8") as f:
                    for line in f:
                        line = line.strip()
                        if not line:
                            continue
                        try:
                            edge = json.loads(line)
                            src = edge.get("src", "")
                            if src and src.startswith("<") and ":" in src:
                                class_name = src[1:src.index(":")].strip()
                                caller_classes.add(class_name)
                        except json.JSONDecodeError:
                            continue
            except OSError:
                return GraphGateResult(
                    passed=False,
                    metrics=metrics,
                    failures=["error reading callgraph edge file"],
                )

            # Match components to callgraph classes
            for comp_name in component_names:
                # Exact match or inner class match
                if comp_name in caller_classes:
                    components_with_edges += 1
                else:
                    # Check inner classes: com.example.A → com.example.A$Inner
                    has_inner = any(
                        cls.startswith(comp_name + "$")
                        for cls in caller_classes
                    )
                    if has_inner:
                        components_with_edges += 1

            entry_coverage = components_with_edges / total_components
            metrics["total_exported_components"] = total_components
            metrics["components_with_edges"] = components_with_edges
            metrics["entry_coverage"] = round(entry_coverage, 3)

            if entry_coverage < entry_coverage_threshold:
                failures.append(
                    f"entry coverage {entry_coverage:.0%} < threshold "
                    f"{entry_coverage_threshold:.0%} "
                    f"({components_with_edges}/{total_components} components have edges)"
                )
        else:
            # No exported components in manifest — skip entry coverage check
            metrics["entry_coverage"] = 1.0  # vacuously true
    else:
        # No manifest facts — skip entry coverage check
        metrics["entry_coverage"] = 1.0  # vacuously true

    passed = len(failures) == 0
    return GraphGateResult(
        passed=passed,
        metrics=metrics,
        failures=failures,
    )


class GraphGateResult:
    """Result of the graph integrity gate check.

    Attributes:
        passed: True if all checks pass.
        metrics: Dict of computed metrics (edge_count, entry_coverage, etc.).
        failures: List of failure descriptions (empty if passed).
    """

    __slots__ = ("passed", "metrics", "failures")

    def __init__(
        self,
        passed: bool,
        metrics: dict[str, Any],
        failures: list[str],
    ):
        self.passed = passed
        self.metrics = metrics
        self.failures = failures

    def to_dict(self) -> dict[str, Any]:
        return {
            "gate": "graph_integrity",
            "passed": self.passed,
            "metrics": self.metrics,
            "failures": self.failures,
        }
