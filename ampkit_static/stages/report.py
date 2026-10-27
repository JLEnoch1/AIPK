"""Report generation stage — Markdown + HTML report, evidence index.

Extracted from pipeline.py (PLAN-011).
"""
from __future__ import annotations

import json
import re
from collections import Counter
from pathlib import Path
from typing import Any

from ampkit_static.stages.infra import SCHEMA_VERSIONS, now_iso, sha256_file, write_json


def load_scenario_pack() -> Any:
    """Load the default scenario pack (lazy, once)."""
    from ampkit_static.scenario_pack import ScenarioPack
    return ScenarioPack.load()


def _jimple_to_display(sig: str) -> str:
    """Convert a Jimple signature like <pkg.Class: void method(Arg)> to a
    readable short form: pkg.Class.method(Arg)."""
    match = re.match(r"<([^:]+):\s+([^>]+)>", sig)
    if not match:
        return sig
    cls = match.group(1)
    method_desc = match.group(2)
    # method_desc is like "void onCreate(android.os.Bundle)"
    method_match = re.match(r"(\S+)\s+(\w+)\(([^)]*)\)", method_desc)
    if method_match:
        return f"{cls}.{method_match.group(2)}({method_match.group(3)})"
    return f"{cls}.{method_desc}"


def _markdown_code_snippets(
    report_fields: dict[str, Any], source_root: Path | None
) -> list[str]:
    """Render bounded JADX snippets from code locations (source, sink, and
    intermediate propagation nodes).  Method-precision locations use ≈ marker
    to distinguish them from statement-precision exact lines."""
    lines: list[str] = []
    locations = ((report_fields.get("evidence") or {}).get("code_locations") or [])
    for location in locations[:5]:
        relative_path = str(location.get("file") or "")
        precision = str(location.get("precision") or "statement")
        line_value = location.get("line")
        try:
            line_number = int(line_value) if line_value is not None else None
        except (TypeError, ValueError):
            line_number = None
        label = str(location.get("label") or "Code")
        approx_note = " (方法级定位，非精确语句行)" if precision == "method" else ""
        display_location = (
            f"{relative_path}:{line_number}" if line_number is not None else relative_path
        )
        lines.append(f"**{label}** — `{display_location or '位置不可用'}`{approx_note}")
        if source_root is None or not relative_path or line_number is None:
            lines.append("")
            lines.append("当前证据包未提供可读取的 JADX 代码片段。")
            lines.append("")
            continue
        candidate = (source_root / relative_path).resolve()
        try:
            candidate.relative_to(source_root.resolve())
        except ValueError:
            candidate = Path()
        if not candidate.is_file():
            lines.append("")
            lines.append("当前 JADX 缓存中未找到该代码位置。")
            lines.append("")
            continue
        source_lines = candidate.read_text(
            encoding="utf-8", errors="replace"
        ).splitlines()
        if not (1 <= line_number <= len(source_lines)):
            lines.append("")
            lines.append("代码行号超出当前 JADX 文件范围。")
            lines.append("")
            continue
        marker = "≈" if precision == "method" else ">"
        start = max(1, line_number - 4)
        end = min(len(source_lines), line_number + 4)
        snippet = "\n".join(
            f"{number:>5} {marker if number == line_number else ' '} "
            f"{source_lines[number - 1]}"
            for number in range(start, end + 1)
        )
        lines.extend(["", "```java", snippet, "```", ""])
    if not locations:
        lines.extend(["未提供可定位的代码锚点。", ""])
    return lines


def _markdown_mapped_dataflow(finding: dict[str, Any]) -> list[str]:
    """Render bounded source-to-sink nodes with their JADX code locations."""
    nodes = finding.get("taint_path_mapped") or []
    if not nodes:
        return ["未获得可映射的逐节点代码位置。", ""]
    lines = [
        "| # | JADX 代码位置 | 包含方法 | 精度 | 传播语句 |",
        "|---:|---|---|---|---|",
    ]
    for index, node in enumerate(nodes[:30], 1):
        path = str(node.get("source_file") or "unmapped")
        line = node.get("line_number")
        location = f"{path}:{line}" if line is not None else path
        method = str(node.get("method_signature") or node.get("method_name") or "—")
        precision = str(node.get("precision") or "unmapped")
        statement = str(node.get("statement") or node.get("node") or "—")
        escaped = [
            value.replace("|", "\\|").replace("\n", " ")
            for value in (location, method, precision, statement)
        ]
        lines.append(
            f"| {index} | `{escaped[0]}` | `{escaped[1]}` | "
            f"`{escaped[2]}` | `{escaped[3]}` |"
        )
    if len(nodes) > 30:
        lines.extend(["", f"> 路径共 {len(nodes)} 个节点；报告仅展示前 30 个，完整内容见 `findings.json`。"])
    lines.append("")
    return lines


def _render_finding_block(
    finding: dict[str, Any], source_root: Path | None = None
) -> list[str]:
    """Render the required seven-part per-finding Markdown structure."""
    from ampkit_static.report_fields import report_fields_for

    report_fields = finding.get("report")
    if not isinstance(report_fields, dict):
        report_fields = report_fields_for(finding)
    cvss = report_fields.get("cvss") or {}
    from ampkit_static.report_admission import (
        confidence_zh,
        conclusion_tier_zh,
        guard_status_zh,
        normalize_severity,
    )

    severity_zh = normalize_severity(report_fields.get("severity"))
    lines = [
        f"### {report_fields['finding_id']} · {report_fields['title']}",
        "",
        f"- **危险等级**：`{severity_zh}`",
        f"- **结论口径**：`{conclusion_tier_zh(finding.get('verdict'))}`",
        f"- **置信度**：`{confidence_zh(finding.get('confidence'))}`",
    ]
    # Cross-validation status
    cv = finding.get("cross_validation") or {}
    if cv and cv.get("judgment") in ("corroborated", "tool_confirmed"):
        lines.append(f"- 交叉验证：`{cv['judgment']}` — {cv.get('reasoning', '')}")
    elif cv and cv.get("judgment") == "unconfirmed":
        lines.append(f"- 交叉验证：`unconfirmed` — {cv.get('reasoning', '')}")
    # Sink match level (callgraph-verified LLM traces only)
    cg_ver = finding.get("callgraph_verification") or {}
    sink_match = cg_ver.get("sink_match_level")
    if sink_match and sink_match != "exact":
        sink_note = cg_ver.get("sink_match_note", "")
        lines.append(f"- Sink 匹配：`{sink_match}` — {sink_note}")
    lines.extend([
        "",
        "#### 描述与影响",
        "",
        f"- **描述**：{report_fields['description']}",
        f"- **影响**：{report_fields['impact']}",
        "",
        "#### 证据",
        "",
        "##### 代码片段",
        "",
    ])
    lines.extend(_markdown_code_snippets(report_fields, source_root))
    lines.extend(["##### Source → Sink 数据流代码定位", ""])
    lines.extend(_markdown_mapped_dataflow(finding))
    lines.extend(["##### API 追踪", ""])
    api_trace = ((report_fields.get("evidence") or {}).get("api_trace") or [])
    if api_trace:
        for index, step in enumerate(api_trace, 1):
            lines.append(f"{index}. `{step}`")
    else:
        lines.append("未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。")
    lines.extend(["", "##### 运行时截图", ""])
    screenshots = (
        (report_fields.get("evidence") or {}).get("runtime_screenshots") or []
    )
    if screenshots:
        for index, screenshot in enumerate(screenshots, 1):
            lines.append(f"![运行时证据 {index}]({screenshot})")
    else:
        lines.append("未采集运行时截图；本 finding 当前仅使用静态证据。")
    guard = finding.get("guard") or {}
    lines.extend(
        [
            "",
            f"- 防护状态：`{guard_status_zh(guard.get('status'))}`",
            f"- 防护策略：`{guard.get('policy', '未配置')}`",
            f"- 原始证据引用：`{json.dumps(finding.get('evidence_refs') or [], ensure_ascii=False)}`",
            "",
            "#### 修复建议",
            "",
        ]
    )
    for index, step in enumerate(report_fields.get("remediation_steps") or [], 1):
        lines.append(f"{index}. {step}")
    score = cvss.get("base_score")
    lines.extend(
        [
            "",
            "#### CVSS 评分",
            "",
            f"- **CVSS v{cvss.get('version', '3.1')} Base Score**：`{score if score is not None else 'N/A'}` ({cvss.get('rating', 'Info')})",
            f"- **Vector**：`{cvss.get('vector') or 'Not scored'}`",
            f"- **说明**：{cvss.get('rationale') or '—'}",
            "",
        ]
    )
    return lines


def render_report(
    scan_id: str,
    state: str,
    artifact: dict[str, Any],
    findings: list[dict[str, Any]],
    coverage: dict[str, Any],
    scenario: Any | None = None,
    active_scenario_ids: list[str] | None = None,
    source_root: Path | None = None,
) -> str:
    if scenario is None:
        scenario = load_scenario_pack().first_scenario()
    if active_scenario_ids is None:
        active_scenario_ids = [scenario.scenario_id]
    from ampkit_static.report_admission import (
        admitted_findings,
        conclusion_tier_zh,
        normalize_severity,
        finding_severity,
    )

    # 准入：只保留 高危/中危/低危 且强证据且非第三方 SDK 的 finding。
    vuln_findings = admitted_findings(findings)
    severity_counts = Counter(
        normalize_severity(finding_severity(f)) for f in vuln_findings
    )
    conclusion_counts = Counter(
        conclusion_tier_zh(finding.get("verdict")) for finding in findings
    )
    detection_summary = coverage.get("detection_items") or {}
    gap_summary = [
        {
            "stage": gap["stage"],
            "error_count": len(gap.get("errors") or []),
        }
        for gap in coverage.get("gaps", [])
    ]
    # Use scenario list for header when multiple scenarios are active
    scenario_display = ", ".join(active_scenario_ids)
    lines = [
        "# AMPKIT 静态扫描报告",
        "",
        f"- Scan ID：`{scan_id}`",
        f"- 运行状态：`{state}`",
        f"- APK SHA-256：`{artifact['sha256']}`",
        f"- 场景：`{scenario_display}`",
        f"- 结论：高危={severity_counts.get('高危', 0)}，"
        f"中危={severity_counts.get('中危', 0)}，低危={severity_counts.get('低危', 0)}",
        f"- 结论口径：确认={conclusion_counts.get('确认', 0)}，"
        f"安全={conclusion_counts.get('安全', 0)}，"
        f"人工审查={conclusion_counts.get('人工审查', 0)}，不存在={conclusion_counts.get('不存在', 0)}",
        (
            f"- 70 项检测矩阵：已解析={detection_summary.get('resolved_count', 0)}/"
            f"{detection_summary.get('item_count', 0)}，"
            f"命中={detection_summary.get('result_counts', {}).get('hit', 0)}，"
            f"未发现={detection_summary.get('result_counts', {}).get('not_seen', 0)}，"
            f"无法判定={detection_summary.get('result_counts', {}).get('inconclusive', 0)}"
            if detection_summary
            else "- 70 项检测矩阵：本 profile 不适用"
        ),
        "",
        "> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。",
        "",
    ]
    if gap_summary:
        lines.extend(
            [
                "> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。",
                "",
            ]
        )
    lines.extend(["## Findings", ""])
    # 准入规则已在 header 前完成（report_admission.admitted_findings）：
    # 只保留 高危/中危/低危、强证据、非第三方 SDK。其余（needs_review /
    # heuristic_only / not_seen / inconclusive / info / fact）仍在 findings-raw.json
    # 供证据回放，但不进入报告。
    if not vuln_findings:
        lines.extend(
            [
                "本场景未产生候选或路径。请结合 coverage 判断；这不是全量安全结论。",
                "",
            ]
        )
    # Group findings by scenario_id when multiple scenarios are active
    multi_scenario = len(active_scenario_ids) > 1
    if multi_scenario:
        # Group findings by scenario_id
        grouped: dict[str, list[dict[str, Any]]] = {}
        for finding in vuln_findings:
            sid = finding.get("scenario_id", scenario.scenario_id)
            grouped.setdefault(sid, []).append(finding)
        for sid in active_scenario_ids:
            group_findings = grouped.get(sid, [])
            if not group_findings:
                continue
            lines.extend([f"### {sid}", ""])
            for finding in group_findings:
                lines.extend(_render_finding_block(finding, source_root))
    else:
        for finding in vuln_findings:
            lines.extend(_render_finding_block(finding, source_root))
    lines.extend(
        [
            "## Coverage",
            "",
            f"- 覆盖缺口：`{len(gap_summary)}`",
            f"- 阶段摘要：`{json.dumps(coverage.get('stages', {}), ensure_ascii=False, sort_keys=True)}`",
            "",
            "```json",
            json.dumps(gap_summary, ensure_ascii=False, indent=2, sort_keys=True),
            "```",
            "",
            "完整 coverage 与错误明细见 `coverage.json`。",
            "",
        ]
    )
    return "\n".join(lines)


def build_evidence_index(output: Path) -> dict[str, Any]:
    artifacts = []
    for path in sorted(output.rglob("*")):
        if not path.is_file() or path.name == "evidence-index.json":
            continue
        artifacts.append(
            {
                "path": str(path.relative_to(output)),
                "sha256": sha256_file(path),
                "bytes": path.stat().st_size,
                "producer": "ampkit-static-m0",
                "retention": "project-policy",
            }
        )
    return {
        "schema_version": SCHEMA_VERSIONS["evidence_index"],
        "generated_at": now_iso(),
        "artifacts": artifacts,
    }


def _stage_checkpoint_exists(stage_dir: Path, marker: str = "completion.json") -> bool:
    """Check if a stage has already completed by looking for its marker file."""
    return (stage_dir / marker).is_file()


def _load_stage_checkpoint(stage_dir: Path, marker: str = "completion.json") -> dict[str, Any] | None:
    """Load a previously completed stage result from its checkpoint file."""
    path = stage_dir / marker
    if not path.is_file():
        return None
    try:
        return json.loads(path.read_text(encoding="utf-8"))
    except (json.JSONDecodeError, OSError):
        return None


def _write_stage_checkpoint(stage_dir: Path, result: dict[str, Any], marker: str = "completion.json") -> None:
    """Write a stage result as a checkpoint file for resume support."""
    stage_dir.mkdir(parents=True, exist_ok=True)
    write_json(stage_dir / marker, result)

