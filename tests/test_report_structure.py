from __future__ import annotations

from pathlib import Path

from ampkit_static.pipeline import render_report
from ampkit_static.report_fields import (
    code_locations_for,
    enrich_findings_for_report,
    remediation_steps_for,
    report_fields_for,
)
from scripts.render_html_report import render_html_report


def sample_finding() -> dict:
    return {
        "finding_id": "fnd_report_contract",
        "title": "外部数据用于命令执行 — 可能允许命令注入",
        "scenario_id": "android.injection-command",
        "verdict": "needs_review",
        "evidence_type": "static_heuristic_no_taint_path",
        "confidence": "medium",
        "location": {
            "file": "pkg/CommandActivity.java",
            "line": 6,
            "method_signature": "<pkg.CommandActivity: void run(java.lang.String)>",
            "precision": "exact",
        },
        "source": {
            "display": {
                "path": "pkg/CommandActivity.java",
                "line": 4,
                "method_signature": "<pkg.CommandActivity: void run(java.lang.String)>",
            },
            "engine_anchor": "<pkg.CommandActivity: void run(java.lang.String)>->input",
        },
        "sink": {
            "display": {
                "path": "pkg/CommandActivity.java",
                "line": 6,
            },
            "method_signature": "<java.lang.Runtime: java.lang.Process exec(java.lang.String)>",
        },
        "taint_path": [
            "<pkg.CommandActivity: void run(java.lang.String)>->input",
            "<java.lang.Runtime: java.lang.Process exec(java.lang.String)>",
        ],
        "taint_path_mapped": [
            {
                "source_file": "pkg/CommandActivity.java",
                "line_number": 4,
                "method_signature": "<pkg.CommandActivity: void run(java.lang.String)>",
                "precision": "statement",
                "statement": "command = input",
            },
            {
                "source_file": "pkg/CommandActivity.java",
                "line_number": 6,
                "method_signature": "<pkg.CommandActivity: void run(java.lang.String)>",
                "precision": "statement",
                "statement": "runtime.exec(command)",
            },
        ],
        "guard": {"status": "not_seen", "policy": "command-allowlist/v1"},
        "remediation": "对命令输入进行白名单验证；避免使用 shell 命令执行。",
        "evidence_refs": ["stage/semgrep/results.json"],
    }


def write_source(root: Path) -> None:
    source = root / "pkg/CommandActivity.java"
    source.parent.mkdir(parents=True)
    source.write_text(
        "\n".join(
            [
                "package pkg;",
                "class CommandActivity {",
                "  void run(String input) {",
                "    String command = input;",
                "    Runtime runtime = Runtime.getRuntime();",
                "    runtime.exec(command);",
                "  }",
                "}",
            ]
        ),
        encoding="utf-8",
    )


def test_report_fields_cover_required_per_finding_contract() -> None:
    finding = sample_finding()
    fields = report_fields_for(finding)

    assert fields["finding_id"] == finding["finding_id"]
    assert fields["title"] == finding["title"]
    assert fields["severity"] == "High"
    assert fields["owasp_mobile_top_10"][0]["id"] == "M4"
    assert fields["description"]
    assert fields["impact"]
    assert len(fields["evidence"]["code_locations"]) >= 2
    assert len(fields["evidence"]["api_trace"]) >= 2
    assert fields["evidence"]["runtime_screenshots"] == []
    assert len(fields["remediation_steps"]) >= 4
    assert fields["cvss"]["base_score"] == 8.4
    assert fields["cvss"]["vector"].startswith("CVSS:3.1/")


def test_non_vulnerability_records_are_informational_and_not_scored() -> None:
    finding = sample_finding()
    finding["verdict"] = "inconclusive"
    fields = report_fields_for(finding)

    assert fields["severity"] == "Info"
    assert fields["cvss"]["base_score"] == 0.0
    assert fields["cvss"]["vector"] is None


def test_report_contract_supports_all_five_severity_levels() -> None:
    for expected in ("Critical", "High", "Medium", "Low", "Info"):
        finding = sample_finding()
        finding["severity"] = expected
        assert report_fields_for(finding)["severity"] == expected


def test_enrichment_materializes_report_contract_in_finding_json() -> None:
    finding = sample_finding()

    result = enrich_findings_for_report([finding])

    assert result[0] is finding
    assert finding["report"]["finding_id"] == "fnd_report_contract"
    assert finding["report"]["evidence"]["api_trace"]
    assert finding["report"]["remediation_steps"]
    assert finding["report"]["cvss"]["base_score"] == 8.4


def test_markdown_report_renders_all_seven_sections(tmp_path: Path) -> None:
    finding = sample_finding()
    finding["verdict"] = "actionable_static"  # 准入：强证据
    enrich_findings_for_report([finding])
    write_source(tmp_path)

    report = render_report(
        "scan-report-contract",
        "COMPLETED",
        {"sha256": "a" * 64},
        [finding],
        {"stages": {}, "gaps": []},
        active_scenario_ids=["android.injection-command"],
        source_root=tmp_path,
    )

    assert "### fnd_report_contract · 外部数据用于命令执行" in report
    assert "高危=1" in report
    assert "**危险等级**：`高危`" in report
    assert "**结论口径**：`确认`" in report
    assert "OWASP" not in report  # OWASP 映射不进入报告
    assert "#### 描述与影响" in report
    assert "#### 证据" in report
    assert "runtime.exec(command);" in report
    assert "Source → Sink 数据流代码定位" in report
    assert "`pkg/CommandActivity.java:4`" in report
    assert "`runtime.exec(command)`" in report
    assert "##### API 追踪" in report
    assert "##### 运行时截图" in report
    assert "#### 修复建议" in report
    assert "#### CVSS 评分" in report
    assert "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H" in report


def test_html_report_renders_all_seven_sections_and_embeds_screenshot(
    tmp_path: Path,
) -> None:
    import json

    finding = sample_finding()
    finding["verdict"] = "actionable_static"  # 准入：强证据
    finding["runtime_screenshots"] = ["runtime/evidence.png"]
    screenshot = tmp_path / "runtime/evidence.png"
    screenshot.parent.mkdir(parents=True)
    screenshot.write_bytes(b"\x89PNG\r\n\x1a\n")
    write_source(tmp_path)

    bundle = tmp_path / "bundle"
    bundle.mkdir()
    (bundle / "findings.json").write_text(
        json.dumps([finding], ensure_ascii=False), encoding="utf-8"
    )
    (bundle / "run.json").write_text(
        json.dumps(
            {
                "scan_id": "s1",
                "state": "COMPLETED",
                "artifact": {"name": "a.apk", "sha256": "a" * 64, "bytes": 1000},
                "profile": "static-m2",
            }
        ),
        encoding="utf-8",
    )
    (bundle / "coverage.json").write_text(
        json.dumps(
            {
                "detection_items": {
                    "item_count": 70,
                    "resolved_count": 60,
                    "result_counts": {"hit": 1, "not_seen": 0},
                }
            }
        ),
        encoding="utf-8",
    )

    rendered = render_html_report(bundle, source_root=tmp_path)

    assert "Finding ID · fnd_report_contract" in rendered
    assert "严重 (Critical)" not in rendered
    assert "Critical" not in rendered
    assert "🔴 高危" in rendered
    assert "OWASP" not in rendered  # OWASP 映射不进入报告
    assert "描述与影响" in rendered
    assert "<h4>证据</h4>" in rendered
    assert "<h5>代码片段</h5>" in rendered
    assert "<h5>API 追踪</h5>" in rendered
    assert "Source → Sink" in rendered
    assert "pkg/CommandActivity.java:4" in rendered
    assert "<h5>运行时截图</h5>" in rendered
    assert "<h4>修复建议</h4>" in rendered
    assert "<h4>CVSS 评分</h4>" in rendered


# ──────────────────────────────────────────────────────────────────────
# Remediation differentiation tests
# ──────────────────────────────────────────────────────────────────────


def _make_finding(**overrides) -> dict:
    """Build a minimal finding dict for remediation_steps_for() tests."""
    base = {
        "scenario_id": "android.injection-command",
        "verdict": "needs_review",
        "evidence_level": "static_heuristic",
        "kind": "source",
        "title": "命令注入",
        "remediation": "对命令输入进行白名单验证；避免使用 shell 命令执行。",
    }
    base.update(overrides)
    return base


class TestRemediationPrefixByEvidenceLevel:
    """Different evidence_level → different first step (prefix)."""

    def test_taint_path_prefix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            evidence_level="static_taint_path",
            remediation="使用 setPackage 限定目标组件。",
        ))
        assert steps[0] == "沿污点路径逐节点确认数据流入口、传播节点和出口。"

    def test_callgraph_verified_llm_prefix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            evidence_level="callgraph_verified_llm",
            remediation="限定目标组件。",
        ))
        assert steps[0] == "确认 LLM 标注且经调用图验证的方法签名可达路径。"

    def test_llm_semantic_prefix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            evidence_level="llm_semantic_analysis",
            remediation="限定目标组件。",
        ))
        assert steps[0] == "确认 LLM 语义分析标注的风险方法及其调用上下文。"

    def test_static_manifest_prefix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            evidence_level="static_manifest",
            remediation="设置 allowBackup=false。",
        ))
        assert steps[0] == "确认 Manifest 中受影响组件及其导出状态。"

    def test_static_incomplete_prefix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            evidence_level="static_incomplete",
            verdict="inconclusive",
            remediation="修复工具链。",
        ))
        assert steps[0] == "工具链未完成完整分析，以下为基于现有证据的临时建议。"

    def test_static_heuristic_source_prefix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            evidence_level="static_heuristic",
            kind="source",
            remediation="限定目标组件。",
        ))
        assert "source" in steps[0]
        assert "Semgrep" in steps[0]

    def test_static_heuristic_sink_prefix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            evidence_level="static_heuristic",
            kind="sink",
            remediation="限定目标组件。",
        ))
        assert "sink" in steps[0]
        assert "Semgrep" in steps[0]

    def test_static_heuristic_no_taint_path_prefix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            evidence_level="static_heuristic_no_taint_path",
            kind="source",
            remediation="限定目标组件。",
        ))
        assert "Semgrep" in steps[0]

    def test_unknown_evidence_level_default_prefix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            evidence_level="unknown_level",
            remediation="限定目标组件。",
        ))
        assert steps[0] == "确认报告中标注的风险位置和受影响业务路径。"


class TestRemediationSuffixByVerdict:
    """Different verdict → different last step(s) (suffix)."""

    def test_proven_suffix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            verdict="proven",
            evidence_level="static_taint_path",
            remediation="限定目标组件。",
        ))
        assert steps[-1] == "实现 Guard 并通过形式化验证器证明其有效（fail-closed）。"

    def test_suppressed_suffix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            verdict="suppressed",
            evidence_level="static_taint_path",
            remediation="限定目标组件。",
        ))
        assert "Guard 证明" in steps[-1]
        assert "proven" in steps[-1]

    def test_needs_review_suffix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            verdict="needs_review",
            remediation="限定目标组件。",
        ))
        assert "重新构建 APK" in steps[-1]
        assert "AMPKIT" in steps[-1]

    def test_info_no_suffix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            verdict="info",
            remediation="限定目标组件。",
        ))
        # info should have no verification suffix — only prefix + core steps
        assert len(steps) == 2  # prefix + core remediation step
        assert "验证" not in steps[-1]
        assert "重扫" not in steps[-1]

    def test_not_seen_no_suffix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            verdict="not_seen",
            remediation="限定目标组件。",
        ))
        assert len(steps) == 2

    def test_inconclusive_suffix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            verdict="inconclusive",
            evidence_level="static_incomplete",
            remediation="修复工具链。",
        ))
        assert "修复工具链" in steps[-1]
        assert "重扫" in steps[-1]

    def test_heuristic_only_suffix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            verdict="heuristic_only",
            remediation="限定目标组件。",
        ))
        assert "IFDS" in steps[-1]

    def test_actionable_static_suffix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            verdict="actionable_static",
            evidence_level="static_manifest",
            remediation="设置 exported=false。",
        ))
        assert "重新构建 APK" in steps[-1]


class TestRemediationUmbrellaFallback:
    """Umbrella scenarios with placeholder remediation get scenario-specific steps."""

    def test_code_security_umbrella(self) -> None:
        steps = remediation_steps_for(_make_finding(
            scenario_id="android.code-security",
            remediation="按具体风险类型整改。",
        ))
        # Should NOT contain the placeholder; should have actionable advice
        core_steps = steps[1:-1]  # skip prefix and suffix
        assert any("密钥" in s or "加密" in s for s in core_steps)

    def test_injection_command_umbrella(self) -> None:
        steps = remediation_steps_for(_make_finding(
            scenario_id="android.injection-command",
            remediation="按具体风险类型整改。",
        ))
        core_steps = steps[1:-1]
        assert any("白名单" in s or "命令" in s for s in core_steps)

    def test_injection_sql_umbrella(self) -> None:
        steps = remediation_steps_for(_make_finding(
            scenario_id="android.injection-sql",
            remediation="按具体风险类型整改。",
        ))
        core_steps = steps[1:-1]
        assert any("参数化查询" in s for s in core_steps)

    def test_manifest_attack_umbrella(self) -> None:
        steps = remediation_steps_for(_make_finding(
            scenario_id="android.manifest-attack",
            remediation="按具体 Manifest 攻击面风险整改。",
        ))
        core_steps = steps[1:-1]
        assert any("Manifest" in s or "导出" in s for s in core_steps)

    def test_unknown_umbrella_uses_title_fallback(self) -> None:
        steps = remediation_steps_for(_make_finding(
            scenario_id="android.unknown-scenario",
            title="自定义风险",
            remediation="按具体风险类型整改。",
        ))
        core_steps = steps[1:-1]
        assert any("自定义风险" in s for s in core_steps)


class TestRemediationExplicitStepsOverride:
    """If finding has explicit remediation_steps, use them directly."""

    def test_explicit_list_takes_priority(self) -> None:
        steps = remediation_steps_for(_make_finding(
            remediation_steps=["Step A", "Step B"],
        ))
        assert steps == ["Step A", "Step B"]


class TestRemediationNoDuplicateSteps:
    """Steps should not be duplicated."""

    def test_no_duplicate_prefix(self) -> None:
        steps = remediation_steps_for(_make_finding(
            evidence_level="static_manifest",
            remediation="确认 Manifest 中受影响组件及其导出状态。",
        ))
        # If remediation text is same as prefix, don't duplicate
        assert steps.count("确认 Manifest 中受影响组件及其导出状态。") == 1


# ──────────────────────────────────────────────────────────────────────
# Intermediate taint path node → code_locations tests
# ──────────────────────────────────────────────────────────────────────


class TestCodeLocationsForIntermediateNodes:
    """code_locations_for() should include intermediate taint_path_mapped nodes."""

    @staticmethod
    def _finding_with_intermediates() -> dict:
        """3-node path: source → intermediate → sink."""
        return {
            "source": {
                "display": {
                    "path": "com/example/Main.java",
                    "line": 10,
                    "method_signature": "<com.example.Main: void onCreate()>",
                },
            },
            "sink": {
                "display": {
                    "path": "com/example/Main.java",
                    "line": 30,
                    "method_signature": "<com.example.Main: void loadUrl()>",
                },
            },
            "taint_path_mapped": [
                {
                    "source_file": "com/example/Main.java",
                    "line_number": 10,
                    "method_signature": "<com.example.Main: void onCreate()>",
                    "precision": "statement",
                },
                {
                    "source_file": "com/example/Main.java",
                    "line_number": 20,
                    "method_signature": "<com.example.Main: void processData()>",
                    "precision": "method",
                },
                {
                    "source_file": "com/example/Main.java",
                    "line_number": 30,
                    "method_signature": "<com.example.Main: void loadUrl()>",
                    "precision": "statement",
                },
            ],
        }

    def test_intermediate_nodes_appear_in_code_locations(self) -> None:
        finding = self._finding_with_intermediates()
        locs = code_locations_for(finding)
        labels = [l["label"] for l in locs]
        assert "Source" in labels
        assert "Sink" in labels
        assert "Propagation (2, approx)" in labels

    def test_intermediate_has_precision_field(self) -> None:
        finding = self._finding_with_intermediates()
        locs = code_locations_for(finding)
        intermediate = [l for l in locs if l["label"].startswith("Propagation")]
        assert len(intermediate) == 1
        assert intermediate[0]["precision"] == "method"
        assert intermediate[0]["file"] == "com/example/Main.java"
        assert intermediate[0]["line"] == 20

    def test_statement_precision_label_has_no_approx(self) -> None:
        finding = self._finding_with_intermediates()
        # Change intermediate to statement precision
        finding["taint_path_mapped"][1]["precision"] = "statement"
        locs = code_locations_for(finding)
        intermediate = [l for l in locs if l["label"].startswith("Propagation")]
        assert len(intermediate) == 1
        assert intermediate[0]["label"] == "Propagation (2)"

    def test_unmapped_intermediate_is_skipped(self) -> None:
        finding = self._finding_with_intermediates()
        finding["taint_path_mapped"][1]["precision"] = "unmapped"
        locs = code_locations_for(finding)
        labels = [l["label"] for l in locs]
        assert not any(l.startswith("Propagation") for l in labels)

    def test_class_only_intermediate_is_skipped(self) -> None:
        finding = self._finding_with_intermediates()
        finding["taint_path_mapped"][1]["precision"] = "class_only"
        locs = code_locations_for(finding)
        labels = [l["label"] for l in locs]
        assert not any(l.startswith("Propagation") for l in labels)

    def test_dedup_skips_intermediate_duplicate_of_source(self) -> None:
        finding = self._finding_with_intermediates()
        # Intermediate at same file+line as source
        finding["taint_path_mapped"][1]["line_number"] = 10
        locs = code_locations_for(finding)
        # Source at line 10 is already present; intermediate at 10 is deduped
        assert len([l for l in locs if l["line"] == 10]) == 1

    def test_no_intermediates_when_path_has_only_two_nodes(self) -> None:
        finding = {
            "source": {
                "display": {"path": "a.java", "line": 1},
            },
            "sink": {
                "display": {"path": "a.java", "line": 5},
            },
            "taint_path_mapped": [
                {"source_file": "a.java", "line_number": 1, "precision": "statement"},
                {"source_file": "a.java", "line_number": 5, "precision": "statement"},
            ],
        }
        locs = code_locations_for(finding)
        labels = [l["label"] for l in locs]
        assert labels == ["Source", "Sink"]

    def test_multiple_intermediates(self) -> None:
        finding = {
            "source": {"display": {"path": "a.java", "line": 1}},
            "sink": {"display": {"path": "b.java", "line": 50}},
            "taint_path_mapped": [
                {"source_file": "a.java", "line_number": 1, "precision": "statement"},
                {"source_file": "a.java", "line_number": 10, "precision": "statement"},
                {"source_file": "a.java", "line_number": 20, "precision": "method"},
                {"source_file": "b.java", "line_number": 30, "precision": "statement"},
                {"source_file": "b.java", "line_number": 50, "precision": "statement"},
            ],
        }
        locs = code_locations_for(finding)
        labels = [l["label"] for l in locs]
        assert labels == [
            "Source",
            "Sink",
            "Propagation (2)",
            "Propagation (3, approx)",
            "Propagation (4)",
        ]


class TestMarkdownCodeSnippetsPrecision:
    """_markdown_code_snippets() should use ≈ for method-precision locations."""

    @staticmethod
    def _fields_with_precision(precision: str, label: str = "Code") -> dict:
        return {
            "evidence": {
                "code_locations": [
                    {
                        "label": label,
                        "file": "com/example/Main.java",
                        "line": 10,
                        "precision": precision,
                    },
                ],
            },
        }

    def test_statement_precision_uses_arrow_marker(self, tmp_path: Path) -> None:
        source = tmp_path / "com/example/Main.java"
        source.parent.mkdir(parents=True)
        source.write_text("\n".join(f"line {i}" for i in range(1, 20)), encoding="utf-8")
        from ampkit_static.stages.report import _markdown_code_snippets
        lines = _markdown_code_snippets(self._fields_with_precision("statement"), tmp_path)
        text = "\n".join(lines)
        assert ">" in text
        assert "≈" not in text

    def test_method_precision_uses_approx_marker(self, tmp_path: Path) -> None:
        source = tmp_path / "com/example/Main.java"
        source.parent.mkdir(parents=True)
        source.write_text("\n".join(f"line {i}" for i in range(1, 20)), encoding="utf-8")
        from ampkit_static.stages.report import _markdown_code_snippets
        lines = _markdown_code_snippets(self._fields_with_precision("method"), tmp_path)
        text = "\n".join(lines)
        assert "≈" in text
        assert "方法级定位" in text

    def test_up_to_five_locations_rendered(self, tmp_path: Path) -> None:
        source = tmp_path / "a.java"
        source.write_text("\n".join(f"line {i}" for i in range(1, 40)), encoding="utf-8")
        fields = {
            "evidence": {
                "code_locations": [
                    {"label": f"L{i}", "file": "a.java", "line": i * 2, "precision": "statement"}
                    for i in range(1, 7)
                ],
            },
        }
        from ampkit_static.stages.report import _markdown_code_snippets
        lines = _markdown_code_snippets(fields, tmp_path)
        # Should render 5 locations, not 2
        assert sum(1 for l in lines if l.startswith("**L")) == 5


# ──────────────────────────────────────────────────────────────────────
# Code_location anchor preservation — regression tests
# ──────────────────────────────────────────────────────────────────────


class TestCodeLocationsDisplayFallback:
    """code_locations_for() should never return empty for taint findings,
    even when source_mapper fails (display=None)."""

    @staticmethod
    def _taint_finding_display_none() -> dict:
        """Taint finding where source_mapper failed → display=None."""
        return {
            "source": {
                "method_signature": "<com.example.A: void onDeepLink(android.net.Uri)>",
                "engine_anchor": "A.onDeepLink->r1",
                "display": None,
            },
            "sink": {
                "method_signature": "<android.webkit.WebView: void loadUrl(java.lang.String)>",
                "engine_anchor": "A.loadWebView->url",
                "display": None,
            },
            "location": {
                "file": "com/example/A.java",
                "line": None,
                "method_signature": "<com.example.A: void onDeepLink(android.net.Uri)>",
                "precision": "approximate",
            },
        }

    def test_display_none_still_produces_source_location(self) -> None:
        finding = self._taint_finding_display_none()
        locs = code_locations_for(finding)
        labels = [l["label"] for l in locs]
        assert "Source" in labels

    def test_display_none_still_produces_sink_location(self) -> None:
        finding = self._taint_finding_display_none()
        locs = code_locations_for(finding)
        labels = [l["label"] for l in locs]
        assert "Sink" in labels

    def test_display_none_location_has_file_from_signature(self) -> None:
        finding = self._taint_finding_display_none()
        locs = code_locations_for(finding)
        source = next(l for l in locs if l["label"] == "Source")
        assert source["file"] == "com/example/A.java"

    def test_display_none_location_has_signature_only_precision(self) -> None:
        finding = self._taint_finding_display_none()
        locs = code_locations_for(finding)
        source = next(l for l in locs if l["label"] == "Source")
        assert source.get("precision") == "signature_only"

    def test_method_precision_display_not_discarded(self) -> None:
        """Method-precision display should still produce code_locations."""
        finding = {
            "source": {
                "display": {
                    "path": "com/example/A.java",
                    "line": 8,
                    "method_signature": "<com.example.A: void onDeepLink(android.net.Uri)>",
                    "precision": "method",
                },
            },
            "sink": {
                "display": {
                    "path": "com/example/A.java",
                    "line": 20,
                    "precision": "method",
                },
            },
        }
        locs = code_locations_for(finding)
        assert len(locs) >= 2

    def test_source_sink_carry_precision_field(self) -> None:
        """Source and Sink code_locations should carry precision from display."""
        finding = {
            "source": {
                "display": {
                    "path": "com/example/A.java",
                    "line": 8,
                    "precision": "method",
                },
            },
            "sink": {
                "display": {
                    "path": "com/example/A.java",
                    "line": 20,
                    "precision": "method",
                },
            },
        }
        locs = code_locations_for(finding)
        source = next(l for l in locs if l["label"] == "Source")
        sink = next(l for l in locs if l["label"] == "Sink")
        assert source.get("precision") == "method"
        assert sink.get("precision") == "method"

    def test_statement_precision_not_redundantly_stored(self) -> None:
        """Statement-precision locations don't need a precision field (it's the default)."""
        finding = {
            "source": {
                "display": {
                    "path": "com/example/A.java",
                    "line": 8,
                    "precision": "statement",
                },
            },
            "sink": {
                "display": {
                    "path": "com/example/A.java",
                    "line": 20,
                },
            },
        }
        locs = code_locations_for(finding)
        source = next(l for l in locs if l["label"] == "Source")
        # Statement precision is the default — no extra field needed
        assert "precision" not in source


# ──────────────────────────────────────────────────────────────────────
# Finding-specific remediation context tests
# ──────────────────────────────────────────────────────────────────────


class TestRemediationFindingSpecificContext:
    """remediation_steps_for() should include finding-specific context lines."""

    @staticmethod
    def _taint_finding_with_methods() -> dict:
        return {
            "scenario_id": "android.injection-command",
            "verdict": "needs_review",
            "evidence_level": "static_taint_path",
            "kind": "source-to-sink",
            "title": "命令注入",
            "remediation": "对命令输入进行白名单验证；避免使用 shell 命令执行。",
            "source": {
                "method_signature": "<com.example.CmdActivity: void run(java.lang.String)>",
            },
            "sink": {
                "method_signature": "<java.lang.Runtime: java.lang.Process exec(java.lang.String)>",
            },
            "guard": {"status": "not_seen", "policy": "command-allowlist/v1"},
            "entry": {"component_exported": True},
        }

    def test_includes_source_method(self) -> None:
        steps = remediation_steps_for(self._taint_finding_with_methods())
        assert any("CmdActivity.run()" in s for s in steps)

    def test_includes_sink_api(self) -> None:
        steps = remediation_steps_for(self._taint_finding_with_methods())
        assert any("Runtime.exec()" in s for s in steps)

    def test_includes_guard_status(self) -> None:
        steps = remediation_steps_for(self._taint_finding_with_methods())
        assert any("未检测到防护逻辑" in s for s in steps)

    def test_entry_exported_hint(self) -> None:
        steps = remediation_steps_for(self._taint_finding_with_methods())
        assert any("入口组件已导出" in s for s in steps)

    def test_guard_seen_not_proven(self) -> None:
        finding = self._taint_finding_with_methods()
        finding["guard"]["status"] = "seen_not_proven"
        steps = remediation_steps_for(finding)
        assert any("未证明有效" in s for s in steps)

    def test_guard_proven(self) -> None:
        finding = self._taint_finding_with_methods()
        finding["guard"]["status"] = "proven"
        steps = remediation_steps_for(finding)
        assert any("有效防护" in s for s in steps)

    def test_no_context_when_no_methods(self) -> None:
        """When finding has no method signatures, context gracefully degrades."""
        finding = {
            "scenario_id": "android.injection-command",
            "verdict": "needs_review",
            "evidence_level": "static_manifest",
            "title": "命令注入",
            "remediation": "对命令输入进行白名单验证。",
        }
        steps = remediation_steps_for(finding)
        # Should still produce valid steps without crashing
        assert len(steps) >= 2

    def test_context_after_prefix_before_core(self) -> None:
        """Finding-specific context should appear after the evidence prefix."""
        steps = remediation_steps_for(self._taint_finding_with_methods())
        # First step is the evidence-level prefix
        assert steps[0].startswith("沿污点路径")
        # Second step should be the source method context
        assert "CmdActivity.run()" in steps[1]

    def test_llm_finding_includes_methods(self) -> None:
        """LLM findings with source/sink displays also get specific context."""
        finding = {
            "scenario_id": "android.deeplink-webview",
            "verdict": "needs_review",
            "evidence_level": "llm_semantic_analysis",
            "title": "DeepLink 注入 WebView",
            "remediation": "仅允许业务需要的 https host。",
            "source": {
                "display": {
                    "path": "com/example/A.java",
                    "line": 10,
                    "method_signature": "<com.example.A: void onDeepLink(android.net.Uri)>",
                },
            },
            "sink": {
                "method_signature": "<android.webkit.WebView: void loadUrl(java.lang.String)>",
            },
            "guard": {"status": "not_seen", "policy": "deeplink-guard"},
        }
        steps = remediation_steps_for(finding)
        assert any("A.onDeepLink()" in s for s in steps)
        assert any("WebView.loadUrl()" in s for s in steps)
