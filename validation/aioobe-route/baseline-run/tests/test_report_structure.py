from __future__ import annotations

from pathlib import Path

from ampkit_static.pipeline import render_report
from ampkit_static.report_fields import (
    enrich_findings_for_report,
    report_fields_for,
)
from scripts.render_static_html_report import prepare_issues, render_issue_detail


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
    assert "actionable_static=0" in report
    assert "needs_review=1" in report
    assert "**Severity**：`High`" in report
    assert "**OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)" in report
    assert "#### Description + Impact" in report
    assert "#### Evidence" in report
    assert "runtime.exec(command);" in report
    assert "Source → Sink 数据流代码定位" in report
    assert "`pkg/CommandActivity.java:4`" in report
    assert "`runtime.exec(command)`" in report
    assert "##### API 追踪" in report
    assert "##### 运行时截图" in report
    assert "#### Remediation" in report
    assert "#### CVSS Score" in report
    assert "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H" in report


def test_html_report_renders_all_seven_sections_and_embeds_screenshot(
    tmp_path: Path,
) -> None:
    finding = sample_finding()
    finding["runtime_screenshots"] = ["runtime/evidence.png"]
    screenshot = tmp_path / "runtime/evidence.png"
    screenshot.parent.mkdir(parents=True)
    screenshot.write_bytes(b"\x89PNG\r\n\x1a\n")
    write_source(tmp_path)

    issue = prepare_issues([finding], [])[0]
    rendered = render_issue_detail(issue, tmp_path, tmp_path)

    assert "Finding ID · fnd_report_contract" in rendered
    assert "严重 (Critical)" not in rendered
    assert "高危 (High)" in rendered
    assert "OWASP Mobile Top 10" in rendered
    assert "Description + Impact" in rendered
    assert "<h4>Evidence</h4>" in rendered
    assert "<h5>代码片段</h5>" in rendered
    assert "<h5>API 追踪</h5>" in rendered
    assert "Source → Sink 数据流代码定位" in rendered
    assert "pkg/CommandActivity.java:4" in rendered
    assert "<h5>运行时截图</h5>" in rendered
    assert "data:image/png;base64," in rendered
    assert "<h4>Remediation</h4>" in rendered
    assert "<h4>CVSS Score</h4>" in rendered
