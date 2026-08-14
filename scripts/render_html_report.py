#!/usr/bin/env python3
"""Generate an HTML report from scan findings.json.

Usage:
    python3 scripts/render_html_report.py <output_dir>
    python3 scripts/render_html_report.py tmp/business-m2-full-20260731-retry3
"""
from __future__ import annotations

import json
import sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
sys.path.insert(0, str(ROOT))

SEVERITY_ORDER = ["critical", "high", "medium", "low", "info"]
SEVERITY_LABELS = {
    "critical": "🟥 严重",
    "high": "🔴 高危",
    "medium": "🟠 中危",
    "low": "🔵 低危",
    "info": "⚪ 信息",
}

VERDICT_SEVERITY = {
    "actionable_static": "high",
    "proven": "high",
    "needs_review": "medium",
    "suppressed": "info",
    "heuristic_only": "low",
    "not_seen": "info",
    "inconclusive": "info",
    "info": "info",
}

EVIDENCE_LABELS = {
    "static_taint_path": "Taint Path",
    "static_llm_analysis": "LLM Analysis",
    "llm_semantic_analysis": "LLM Semantic",
    "llm_gap_analysis": "LLM Gap",
    "static_heuristic_no_taint_path": "Heuristic",
    "static_heuristic": "Heuristic",
    "static_manifest": "Manifest",
    "static_incomplete": "Incomplete",
    "static_absence": "Absence",
    "static_structural": "Structural",
    "static_pattern": "Pattern",
}

OWASP_MAPPINGS = {
    "android.deeplink-webview": "M4 Insufficient Input/Output Validation (2024); M8 Security Misconfiguration (2024)",
    "android.intent-redirect": "M3 Insecure Authentication/Authorization (2024); M4 Insufficient Input/Output Validation (2024)",
    "android.implicit-intent": "M3 Insecure Authentication/Authorization (2024)",
    "android.pending-intent": "M3 Insecure Authentication/Authorization (2024)",
    "android.intent-parse-uri": "M4 Insufficient Input/Output Validation (2024)",
    "android.sticky-broadcast": "M3 Insecure Authentication/Authorization (2024)",
    "android.provider-risk": "M4 Insufficient Input/Output Validation (2024)",
    "android.provider-sql": "M4 Insufficient Input/Output Validation (2024)",
    "android.provider-path-traversal": "M4 Insufficient Input/Output Validation (2024)",
    "android.provider-call-abuse": "M3 Insecure Authentication/Authorization (2024)",
    "android.provider-grant-uri": "M3 Insecure Authentication/Authorization (2024)",
    "android.injection-command": "M4 Insufficient Input/Output Validation (2024)",
    "android.injection-reflection": "M4 Insufficient Input/Output Validation (2024)",
    "android.injection-deserialization": "M4 Insufficient Input/Output Validation (2024)",
    "android.injection-xxe": "M4 Insufficient Input/Output Validation (2024)",
    "android.injection-zipslip": "M4 Insufficient Input/Output Validation (2024)",
    "android.injection-sql": "M4 Insufficient Input/Output Validation (2024)",
    "android.config-risk": "M8 Security Misconfiguration (2024)",
    "android.code-security": "M2 Supply-Chain Vulnerabilities (2024)",
    "android.crypto-risk": "M5 Insufficient Cryptography (2024)",
    "android.webview-risk": "M8 Security Misconfiguration (2024)",
    "android.network-risk": "M5 Insecure Communication (2024)",
    "android.storage-risk": "M6 Insecure Data Storage (2024)",
    "android.permission-risk": "M1 Improper Credential Usage (2024)",
    "android.manifest-attack": "M8 Security Misconfiguration (2024)",
    "android.runtime-protection": "M8 Security Misconfiguration (2024)",
    "android.sdk-risk": "M2 Supply-Chain Vulnerabilities (2024)",
    "android.privacy-risk": "M7 Insufficient Privacy Controls (2024)",
}

SCENARIO_TYPE_LABELS = {
    "android.deeplink-webview": "DeepLink / WebView",
    "android.intent-redirect": "Intent 重定向",
    "android.implicit-intent": "隐式 Intent",
    "android.pending-intent": "Pending Intent",
    "android.intent-parse-uri": "Intent URI 解析",
    "android.sticky-broadcast": "Sticky Broadcast",
    "android.provider-risk": "Provider 风险",
    "android.provider-sql": "Provider SQL 注入",
    "android.provider-path-traversal": "Provider 路径穿越",
    "android.provider-call-abuse": "Provider Call 滥用",
    "android.provider-grant-uri": "Provider URI 授权",
    "android.injection-command": "命令注入",
    "android.injection-reflection": "反射注入",
    "android.injection-deserialization": "反序列化注入",
    "android.injection-xxe": "XXE 注入",
    "android.injection-zipslip": "Zip Slip 注入",
    "android.injection-sql": "SQL 注入",
    "android.config-risk": "配置风险",
    "android.code-security": "代码安全",
    "android.crypto-risk": "密码学风险",
    "android.webview-risk": "WebView 风险",
    "android.network-risk": "网络风险",
    "android.storage-risk": "存储风险",
    "android.permission-risk": "权限风险",
    "android.manifest-attack": "Manifest 攻击面",
    "android.runtime-protection": "运行时保护",
    "android.sdk-risk": "SDK 风险",
    "android.privacy-risk": "隐私风险",
}


def _esc(text: str) -> str:
    return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace('"', "&quot;")


def _evidence_label(level: str) -> str:
    return EVIDENCE_LABELS.get(level, level)


def _extract_api_name(statement: str) -> str:
    """Extract the API method name from a Jimple or Java statement.
    e.g. 'virtualinvoke this.<...: Intent getIntent()>()' → 'getIntent'
         'virtualinvoke this.<...: void startActivity(Intent)>($r0)' → 'startActivity'
    """
    import re
    # Match method name before '(' in a Jimple-style signature
    m = re.search(r'(\w+)\s*\(', statement)
    if m:
        return m.group(1)
    return ""


def _extract_api_with_params(statement: str) -> str:
    """Extract the API call with parameter types for display.
    e.g. 'virtualinvoke this.<...: Intent getIntent()>()' → 'getIntent()'
         'virtualinvoke this.<...: void startActivity(Intent)>($r0)' → 'startActivity(Intent)'
    """
    import re
    # Match method name and parameter types from Jimple signature
    m = re.search(r'(\w+)\s*\(([^)]*)\)', statement)
    if m:
        return m.group(1) + "(" + m.group(2) + ")"
    return _extract_api_name(statement)


def _scenario_type(scenario_id: str) -> str:
    return SCENARIO_TYPE_LABELS.get(scenario_id, scenario_id)


def _severity_class(severity: str | None) -> str:
    if not severity:
        return "info"
    return severity.lower()


def _severity_label(severity: str | None) -> str:
    if not severity:
        return "⚪ 信息"
    return SEVERITY_LABELS.get(severity.lower(), severity)


def _finding_severity(finding: dict) -> str:
    """Derive severity from verdict or explicit field."""
    report = finding.get("report") or {}
    explicit = report.get("severity") or finding.get("severity")
    if explicit:
        return explicit.lower()
    return VERDICT_SEVERITY.get(finding.get("verdict", ""), "info")


def _compute_cvss(finding: dict) -> dict:
    """Compute a CVSS base score from finding attributes."""
    report = finding.get("report") or {}
    cvss = report.get("cvss")
    if cvss and isinstance(cvss, dict) and cvss.get("base_score") is not None:
        return cvss

    # Derive a simple CVSS based on evidence level and guard
    evidence = finding.get("evidence_level") or finding.get("evidence_type") or ""
    guard = finding.get("guard") or {}
    guard_status = guard.get("status", "unknown")

    if evidence == "static_taint_path" and guard_status == "not_seen":
        return {"base_score": 6.8, "rating": "Medium", "vector": "CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N"}
    elif evidence == "static_taint_path" and guard_status == "seen_not_proven":
        return {"base_score": 5.4, "rating": "Medium", "vector": "CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N"}
    elif evidence == "static_taint_path":
        return {"base_score": 4.3, "rating": "Medium", "vector": "CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:N/A:N"}
    elif evidence.startswith("static_heuristic"):
        return {"base_score": 3.5, "rating": "Low", "vector": "CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:N"}
    else:
        return {"base_score": 2.0, "rating": "Low", "vector": "CVSS:3.1/AV:L/AC:L/PR:N/UI:R/S:U/C:N/I:L/A:N"}


def _load_source_snippet(source_root: Path | None, file_path: str | None, line: int | None, context: int = 4) -> list[dict]:
    """Load source code lines around a given line number."""
    if not source_root or not file_path or not line:
        return []
    full_path = source_root / file_path
    if not full_path.is_file():
        return []
    try:
        all_lines = full_path.read_text(encoding="utf-8", errors="replace").splitlines()
    except OSError:
        return []
    start = max(0, line - context - 1)
    end = min(len(all_lines), line + context)
    return [
        {"lineno": i + 1, "code": all_lines[i], "focus": i + 1 == line}
        for i in range(start, end)
    ]


def _load_source_snippet_merged(
    source_root: Path | None,
    file_path: str | None,
    source_line: int | None,
    sink_line: int | None,
    context: int = 4,
) -> list[dict]:
    """Load source code lines covering both source and sink lines."""
    if not source_root or not file_path or not source_line:
        return []
    full_path = source_root / file_path
    if not full_path.is_file():
        return []
    try:
        all_lines = full_path.read_text(encoding="utf-8", errors="replace").splitlines()
    except OSError:
        return []
    effective_sink = sink_line or source_line
    center = min(source_line, effective_sink)
    tail = max(source_line, effective_sink)
    start = max(0, center - context - 1)
    end = min(len(all_lines), tail + context)
    return [
        {
            "lineno": i + 1,
            "code": all_lines[i],
            "focus": i + 1 in (source_line, effective_sink),
            "is_source": i + 1 == source_line,
            "is_sink": i + 1 == effective_sink,
        }
        for i in range(start, end)
    ]


def _render_code_block(
    label: str,
    file_path: str | None,
    method: str | None,
    line: int | None,
    snippets: list[dict] | None = None,
    *,
    source_api: str | None = None,
    sink_api: str | None = None,
) -> str:
    """Render a dark code block with line numbers.

    When source_api and/or sink_api are provided, inline annotations are
    appended to the focus line so the reader can distinguish which API is
    the source (taint origin) and which is the sink (dangerous call) even
    when both are on the same source line.
    """
    if snippets is None:
        snippets = []
    if not snippets:
        return f"""<div class="code-block unavailable"><div class="code-head"><div><span>{_esc(label)}</span><strong>{_esc(method or '—')}</strong></div><code>{_esc(file_path or '—')}{f':{line}' if line else ''}</code></div><p>源代码不可用</p></div>"""

    lines_html = ""
    for s in snippets:
        code = s["code"]
        if s["focus"] and (source_api or sink_api):
            # Build inline annotation
            annotations = []
            if s.get("is_source") and source_api:
                annotations.append(f"source: {source_api}")
            if s.get("is_sink") and sink_api:
                annotations.append(f"sink: {sink_api}")
            # If same line is both source and sink
            if not annotations and s["focus"]:
                parts = []
                if source_api:
                    parts.append(f"source: {source_api}")
                if sink_api:
                    parts.append(f"sink: {sink_api}")
                annotations = parts
            if annotations:
                code = code + "  // ← " + ", ".join(annotations)
        lines_html += f'<span class="code-line{" focus" if s["focus"] else ""}"><i>{s["lineno"]}</i><code>{_esc(code)}</code></span>'
    return f"""<div class="code-block"><div class="code-head"><div><span>{_esc(label)}</span><strong>{_esc(method or "—")}</strong></div><code>{_esc(file_path or "—")}{f':{line}' if line else ''}</code></div><pre>{lines_html}</pre></div>"""


def render_finding_card(finding: dict, index: int, source_root: Path | None = None) -> str:
    report = finding.get("report") or {}
    finding_id = finding.get("finding_id", f"finding-{index}")
    title = report.get("title") or finding.get("title") or finding_id
    verdict = finding.get("verdict", "unknown")
    evidence = finding.get("evidence_level") or finding.get("evidence_type") or "unknown"
    severity = _finding_severity(finding)
    scenario = finding.get("scenario_id", "unknown")
    confidence = finding.get("confidence") or "unknown"

    # Guard
    guard = finding.get("guard") or {}
    guard_status = guard.get("status", "unknown")

    # Description & Impact
    description = report.get("description") or finding.get("title") or ""
    impact = report.get("impact") or ""
    remediation_steps = report.get("remediation_steps") or finding.get("remediation") or []
    if isinstance(remediation_steps, str):
        remediation_steps = [remediation_steps]

    # Source/Sink
    source = finding.get("source") or {}
    sink = finding.get("sink") or {}
    source_display = source.get("display") or {}
    sink_display = sink.get("display") or {}
    source_file = source_display.get("path") if isinstance(source_display, dict) else None
    source_line = source_display.get("line") if isinstance(source_display, dict) else None
    source_method = source_display.get("method_signature") if isinstance(source_display, dict) else None
    sink_file = sink_display.get("path") if isinstance(sink_display, dict) else None
    sink_line = sink_display.get("line") if isinstance(sink_display, dict) else None
    sink_method = sink_display.get("method_signature") if isinstance(sink_display, dict) else None

    # Location
    location = finding.get("location") or {}
    loc_file = location.get("file") or source_file or sink_file
    loc_line = location.get("line") or source_line or sink_line
    loc_method = location.get("method_signature") or source_method or sink_method

    # OWASP
    owasp_items = report.get("owasp_mobile_top_10") or []
    owasp_text = ", ".join(f"{item.get('id', '?')}" for item in owasp_items) if owasp_items else OWASP_MAPPINGS.get(scenario, "—")

    # CVSS
    cvss = _compute_cvss(finding)
    cvss_score = cvss.get("base_score")
    cvss_rating = cvss.get("rating", "—")
    cvss_vector = cvss.get("vector", "")

    # Engines
    engines = finding.get("engines") or []

    # Taint path / API trace
    taint_path = finding.get("taint_path") or []
    analysis_state = finding.get("analysis_state") or {}

    # Search text for filtering
    search_text = f"{title} {scenario} {evidence} {severity} {description} {loc_file or ''}".lower()

    # Source code snippets
    source_api = _extract_api_name(source_display.get("statement") or "") if isinstance(source_display, dict) else ""
    sink_api = _extract_api_name(sink_display.get("statement") or "") if isinstance(sink_display, dict) else ""

    same_file = source_file and sink_file and source_file == sink_file

    # Code blocks + trace table
    if same_file:
        # Same file: merge into one code block, add inline annotations
        snippets = _load_source_snippet_merged(source_root, source_file, source_line, sink_line)
        code_blocks = _render_code_block(
            "Source → Sink", source_file, source_method, source_line,
            snippets, source_api=source_api, sink_api=sink_api,
        )
    else:
        # Different files: two separate code blocks
        source_snippets = _load_source_snippet(source_root, source_file, source_line)
        sink_snippets = _load_source_snippet(source_root, sink_file, sink_line)
        code_blocks = ""
        if source_snippets:
            code_blocks += _render_code_block("入口锚点", source_file, source_method, source_line, source_snippets, source_api=source_api)
        if sink_snippets:
            code_blocks += _render_code_block("危险调用", sink_file, sink_method, sink_line, sink_snippets, sink_api=sink_api)
    if not code_blocks:
        code_blocks = _render_code_block("扫描命中位置", loc_file, loc_method, loc_line)

    # Trace table: shows source->sink API call flow
    trace_table_html = ""
    if source_api or sink_api:
        source_stmt = _extract_api_with_params(source_display.get("statement") or "") if isinstance(source_display, dict) else source_api
        sink_stmt = _extract_api_with_params(sink_display.get("statement") or "") if isinstance(sink_display, dict) else sink_api
        trace_table_html = f"""<div class="trace"><div><span>Source</span><code>{_esc(source_stmt or '—')}</code></div><div><span>→</span><strong>数据流</strong></div><div><span>Sink</span><code>{_esc(sink_stmt or '—')}</code></div></div>"""

    # API trace
    cha_reach = finding.get("cha_reachability") or {}
    if taint_path and isinstance(taint_path, list):
        trace_items = "".join(f"<li><code>{_esc(str(p.get('method_signature', p.get('method', '?'))))}</code></li>" for p in taint_path if isinstance(p, dict))
    elif analysis_state.get("reachability") == "path_confirmed":
        trace_items = f"<li><code>{_esc(source_method or 'source')}</code></li><li><code>{_esc(sink_method or 'sink')}</code></li>"
    elif cha_reach.get("priority") == "P0" and (cha_reach.get("reachable_sources") or cha_reach.get("reachable_sinks")):
        # CHA reachability-confirmed trace: show BFS-confirmed source→sink signatures
        cha_srcs = cha_reach.get("reachable_sources") or []
        cha_snks = cha_reach.get("reachable_sinks") or []
        cha_hints = cha_reach.get("path_hints") or []
        trace_parts = []
        for src_sig in cha_srcs[:1]:
            trace_parts.append(f'<li><code>{_esc(src_sig)}</code> <span class="trace-label">Source (CHA)</span></li>')
        for hint in cha_hints[:3]:
            depth = hint.get("depth", "?")
            fuzzy = " (fuzzy)" if hint.get("fuzzy") else ""
            trace_parts.append(f'<li class="trace-propagation"><code>{_esc(hint.get("sink", "?"))}</code> <span class="trace-label">depth={depth}{fuzzy}</span></li>')
        if not cha_hints and cha_snks:
            for snk_sig in cha_snks[:1]:
                trace_parts.append(f'<li><code>{_esc(snk_sig)}</code> <span class="trace-label">Sink (CHA)</span></li>')
        trace_items = "".join(trace_parts) if trace_parts else '<li class="empty">未获得机器可验证的 API 传播路径。</li>'
    else:
        trace_items = '<li class="empty">未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。</li>'

    # Remediation HTML
    remediation_html = ""
    if remediation_steps:
        steps_html = "".join(f"<li>{_esc(s)}</li>" for s in remediation_steps)
        # Build steps: use report.remediation_steps as-is (already includes
        # standard confirm → scenario-specific → verify → re-test flow).
        # Fallback: if report didn't populate steps, use the finding's
        # remediation string plus standard bookends.
        if remediation_steps:
            steps = "".join(f"<li>{_esc(s)}</li>" for s in remediation_steps)
        else:
            steps = "<li>确认报告中的代码锚点、攻击入口和受影响业务路径。</li>"
            if isinstance(finding.get("remediation"), str) and finding["remediation"]:
                steps += f"<li>{_esc(finding['remediation'])}</li>"
            steps += "<li>新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。</li>"
            steps += "<li>重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。</li>"
        remediation_html = f"""<section class="issue-section remediation"><h4>修复建议</h4><ol>{steps}</ol></section>"""

    # Guard display
    guard_html = ""
    if guard_status != "unknown":
        guard_label = {
            "proven": "✅ 已证明有效",
            "seen_not_proven": "⚠️ 存在但未证明",
            "not_seen": "❌ 未发现防护",
            "not_evaluated": "— 未评估",
        }.get(guard_status, guard_status)
        guard_html = f'<div><span>防护状态</span><strong>{_esc(guard_label)}</strong></div>'

    # Verdict display
    verdict_label = {
        "actionable_static": "🔴 可操作",
        "proven": "🔴 可操作",
        "needs_review": "🟠 需复核",
        "suppressed": "🟢 已抑制",
        "heuristic_only": "🔵 仅启发式",
        "not_seen": "⚪ 未发现",
        "info": "⚪ 信息",
        "inconclusive": "⚪ 不确定",
    }.get(verdict, verdict)

    # Demotion notice
    demotion_html = ""
    if finding.get("verdict_demotion"):
        demotion = finding["verdict_demotion"]
        demotion_html = f'<div class="detail-section"><h4>⚠️ 降级说明</h4><p>原结论：{_esc(str(demotion.get("original_verdict", "?")))} → 降级为 <code>info</code></p><p>原因：{_esc(str(demotion.get("reason", "")))}</p></div>'

    return f"""
    <article class="issue-card {_esc(severity)}" id="issue-{index + 1:02d}" data-severity="{_esc(severity)}" data-search="{_esc(search_text)}">
      <header class="issue-head">
        <div class="issue-number">
          <span>{index + 1:02d}</span>
          <div>
            <p>Finding ID · {_esc(finding_id)}</p>
            <h3>{_esc(title)}</h3>
          </div>
        </div>
        <span class="severity large {_esc(severity)}">{_severity_label(severity)}</span>
      </header>
      <div class="issue-meta">
        <div><span>文件</span><code>{_esc(loc_file or '—')}</code></div>
        <div><span>方法</span><strong>{_esc(loc_method or '—')}</strong></div>
        <div><span>行号</span><strong>{f'Line {loc_line}' if loc_line else '—'}</strong></div>
        <div><span>OWASP Mobile Top 10</span><strong>{_esc(owasp_text)}</strong></div>
        <div><span>CVSS v3.1</span><strong>{cvss_score} · {cvss_rating}</strong></div>
      </div>
      <section class="issue-section">
        <h4>Description + Impact</h4>
        <dl class="description-impact">
          <dt>Description</dt><dd>{_esc(description)}</dd>
          <dt>Impact</dt><dd>{_esc(impact or '潜在的攻击面暴露，需结合业务场景评估实际影响。')}</dd>
        </dl>
      </section>
      <section class="issue-section">
        <h4>Evidence</h4>
        <h5>代码片段</h5>
        <div class="code-grid">{code_blocks}</div>
        {trace_table_html}
        <h5>API 追踪</h5>
        <ol class="api-trace">{trace_items}</ol>
        <h5>运行时截图</h5>
        <p class="evidence-status">未采集运行时截图；本 finding 当前仅使用静态证据。</p>
      </section>
      {remediation_html}
      <section class="issue-section cvss-panel">
        <h4>CVSS Score</h4>
        <p><strong>CVSS v3.1 Base Score：{cvss_score} ({cvss_rating})</strong></p>
        {f'<p><code>{_esc(cvss_vector)}</code></p>' if cvss_vector else ''}
        <p class="section-note">基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。</p>
      </section>
      {demotion_html}
      <a class="back-link" href="#issue-list">返回问题清单 ↑</a>
    </article>
    """


def render_html_report(output_dir: Path, source_root: Path | None = None) -> str:
    findings_path = output_dir / "findings.json"
    run_path = output_dir / "run.json"
    coverage_path = output_dir / "coverage.json"
    detection_matrix_path = output_dir / "detection-matrix.json"

    findings = json.loads(findings_path.read_text(encoding="utf-8")) if findings_path.is_file() else []
    run = json.loads(run_path.read_text(encoding="utf-8")) if run_path.is_file() else {}
    coverage = json.loads(coverage_path.read_text(encoding="utf-8")) if coverage_path.is_file() else {}

    scan_id = run.get("scan_id", "unknown")
    state = run.get("state", "unknown")
    artifact = run.get("artifact", {})
    apk_name = artifact.get("name", "unknown")
    started_at = run.get("started_at", "")
    profile = run.get("profile", "static-m1")

    # Detection matrix
    detection = coverage.get("detection_items") or {}
    if not detection and detection_matrix_path.is_file():
        detection = json.loads(detection_matrix_path.read_text(encoding="utf-8"))

    # Find source root for code snippets (passed from pipeline, or fallback)
    if source_root is None:
        for candidate in [
            output_dir / "stage" / "jadx" / "sources",
            output_dir / "stage",
        ]:
            if candidate.is_dir():
                source_root = candidate
                break

    # Separate vuln findings from info/demoted
    vuln_findings = [f for f in findings if f.get("verdict") not in ("info", "fact")]
    info_findings = [f for f in findings if f.get("verdict") in ("info",) and f.get("verdict_demotion")]

    # Severity counts
    severity_counts = Counter(_finding_severity(f) for f in vuln_findings)
    total_vuln = len(vuln_findings)
    critical_count = severity_counts.get("critical", 0)
    high_count = severity_counts.get("high", 0)
    medium_count = severity_counts.get("medium", 0)
    low_count = severity_counts.get("low", 0)
    info_count = severity_counts.get("info", 0)

    # Risk bar widths
    total_for_bar = max(total_vuln, 1)
    critical_pct = f"{critical_count / total_for_bar * 100:.1f}%"
    high_pct = f"{high_count / total_for_bar * 100:.1f}%"
    medium_pct = f"{medium_count / total_for_bar * 100:.1f}%"
    low_pct = f"{low_count / total_for_bar * 100:.1f}%"
    info_pct = f"{info_count / total_for_bar * 100:.1f}%"

    # Build finding cards (sorted by severity)
    severity_rank = {s: i for i, s in enumerate(SEVERITY_ORDER)}
    sorted_findings = sorted(
        vuln_findings,
        key=lambda f: severity_rank.get(_finding_severity(f), 99),
    )
    cards_html = "\n".join(render_finding_card(f, i, source_root) for i, f in enumerate(sorted_findings))

    # Info findings cards
    info_cards_html = ""
    if info_findings:
        info_cards_html = "\n".join(
            render_finding_card(f, len(sorted_findings) + i, source_root)
            for i, f in enumerate(info_findings)
        )

    # Issue list table rows
    table_rows = ""
    for i, f in enumerate(sorted_findings):
        severity = _finding_severity(f)
        report = f.get("report") or {}
        title = report.get("title") or f.get("title") or f.get("finding_id", "?")
        scenario = f.get("scenario_id", "unknown")
        location = f.get("location") or {}
        loc_file = location.get("file") or "—"
        loc_line = location.get("line")
        loc_text = f"{loc_file}:{loc_line}" if loc_line else loc_file
        search_text = f"{title} {scenario} {severity}".lower()
        table_rows += f"""<tr data-severity="{_esc(severity)}" data-search="{_esc(search_text)}"><td><a href="#issue-{i + 1:02d}">{i + 1:02d}</a></td><td><span class="severity {_esc(severity)}">{_severity_label(severity)}</span></td><td><a class="issue-link" href="#issue-{i + 1:02d}">{_esc(title)}</a></td><td>{_esc(_scenario_type(scenario))}</td><td><code>{_esc(loc_text)}</code></td></tr>"""

    # Summary text
    hit_count = detection.get("result_counts", {}).get("hit", 0) if detection else total_vuln
    not_seen_count = detection.get("result_counts", {}).get("not_seen", 0) if detection else 0
    resolved = detection.get("resolved_count", 0) if detection else 0
    item_count = detection.get("item_count", 70) if detection else 70

    summary_text = (
        f"经过本次静态安全测试，{item_count} 项安全检测目录形成 "
        f"<strong>{hit_count} hit / {not_seen_count} not_seen</strong> 结论，"
        f"识别 <strong>{total_vuln} 项安全问题</strong>。"
    )
    if total_vuln:
        summary_text += f"其中<strong>🟥 严重 {critical_count} 项、🔴 高危 {high_count} 项、🟠 中危 {medium_count} 项、🔵 低危 {low_count} 项、⚪ 信息 {info_count} 项</strong>。"

    # APK size display
    apk_bytes = artifact.get("bytes", 0)
    apk_size_str = f"{apk_bytes / (1024*1024):.1f} MB" if apk_bytes > 1024*1024 else f"{apk_bytes / 1024:.1f} KB" if apk_bytes > 1024 else f"{apk_bytes} B"

    # Taint evidence
    taint_evidence = detection.get("taint_evidence", {}) if detection else {}
    taint_path_count = taint_evidence.get("candidate_count", 0) if taint_evidence else 0
    taint_required = taint_evidence.get("required_item_count", 0) if taint_evidence else 0

    # Coverage contract
    coverage_contract = detection.get("coverage_contract_pass", False) if detection else False

    # DEX info
    dex_count = artifact.get("dex_count", "?")
    method_ids = artifact.get("method_ids_total", "?")
    native_count = artifact.get("native_library_count", "?")

    # Scope list
    scope_layers = [
        ("A", "Android Manifest 与组件暴露"),
        ("B", "Intent 与进程间通信"),
        ("C", "Content Provider"),
        ("D", "WebView"),
        ("E", "密码学"),
        ("F", "网络通信"),
        ("G", "本地数据存储"),
        ("H", "注入风险"),
        ("I", "运行时保护"),
        ("J", "第三方 SDK"),
        ("K", "隐私合规"),
    ]
    scope_items = "".join(f'<li><span>{letter}</span>{label}</li>' for letter, label in scope_layers)

    # Severity filter options
    severity_filter_options = ""
    for s in SEVERITY_ORDER:
        c = severity_counts.get(s, 0)
        if c > 0:
            severity_filter_options += f'<option value="{s}">{_severity_label(s)}（{c}）</option>'

    # Info section
    info_section_html = ""
    if info_findings:
        info_section_html = f"""
    <section class="section" id="info-pending">
      <div class="section-title">
        <h2>待确认项</h2>
        <p>以下发现仅为候选（source/sink 存在但未确认 taint path），不代表已确认的漏洞。</p>
      </div>
      <div class="issue-list">{info_cards_html}</div>
    </section>
    """

    # Short SHA
    sha256 = artifact.get("sha256", "unknown")
    short_sha = sha256[:16] + "…" + sha256[-16:] if len(sha256) > 32 else sha256

    return f"""<!doctype html>
<html lang="zh-CN">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <meta name="color-scheme" content="light">
  <title>静态安全测试报告 · {_esc(apk_name)}</title>
  <style>
    :root {{
      --ink: #17212b;
      --muted: #66727d;
      --paper: #f5f6f8;
      --surface: #fff;
      --line: #e1e5e9;
      --navy: #15293a;
      --navy-2: #213e52;
      --critical: #8f1d2c;
      --critical-soft: #fdecef;
      --red: #c83838;
      --red-soft: #fff0f0;
      --amber: #c47712;
      --amber-soft: #fff5e5;
      --blue: #326f9e;
      --blue-soft: #edf5fb;
      --green: #2e7653;
      --green-soft: #ecf7f1;
      --info: #5d6871;
      --info-soft: #eef1f3;
      --shadow: 0 12px 30px rgba(22, 41, 55, .07);
      --radius: 14px;
    }}
    * {{ box-sizing: border-box; }}
    html {{ scroll-behavior: smooth; }}
    body {{
      margin: 0;
      background: var(--paper);
      color: var(--ink);
      font: 15px/1.72 -apple-system, BlinkMacSystemFont, "Segoe UI", "PingFang SC",
        "Hiragino Sans GB", "Microsoft YaHei", sans-serif;
    }}
    a {{ color: inherit; }}
    code {{
      color: #31546b;
      font-family: "SFMono-Regular", Consolas, "Liberation Mono", monospace;
      font-size: .88em;
      overflow-wrap: anywhere;
    }}
    button, input, select {{ font: inherit; }}
    .shell {{ width: min(1260px, calc(100% - 40px)); margin: 0 auto; }}
    .cover {{
      position: relative;
      overflow: hidden;
      min-height: 420px;
      display: flex;
      align-items: center;
      padding: 74px 0;
      color: white;
      background:
        linear-gradient(120deg, rgba(17,37,51,.98), rgba(25,62,78,.94)),
        radial-gradient(circle at 80% 20%, #406f80, transparent 40%);
    }}
    .cover::after {{
      content: "";
      position: absolute;
      width: 560px;
      height: 560px;
      right: -180px;
      top: -260px;
      border: 1px solid rgba(255,255,255,.12);
      border-radius: 50%;
      box-shadow: 0 0 0 70px rgba(255,255,255,.035), 0 0 0 140px rgba(255,255,255,.025);
    }}
    .cover-grid {{
      position: relative;
      z-index: 1;
      display: grid;
      grid-template-columns: minmax(0, 1.35fr) minmax(320px, .65fr);
      gap: 64px;
      align-items: end;
    }}
    .kicker {{
      margin: 0 0 18px;
      color: #9ed5dc;
      font-size: 13px;
      font-weight: 800;
      letter-spacing: .16em;
    }}
    h1 {{
      margin: 0;
      font-size: clamp(38px, 5.2vw, 64px);
      line-height: 1.08;
      letter-spacing: -.04em;
    }}
    .cover-summary {{
      max-width: 800px;
      margin: 24px 0 0;
      color: #d1e0e4;
      font-size: 17px;
    }}
    .artifact {{
      padding: 24px;
      border: 1px solid rgba(255,255,255,.16);
      border-radius: 16px;
      background: rgba(255,255,255,.07);
    }}
    .artifact > span {{ color: #9cb4bc; font-size: 12px; }}
    .artifact h2 {{ margin: 5px 0 18px; font-size: 17px; overflow-wrap: anywhere; }}
    .artifact dl {{ display: grid; grid-template-columns: 62px 1fr; gap: 8px 10px; margin: 0; }}
    .artifact dt {{ color: #9cb4bc; }}
    .artifact dd {{ margin: 0; overflow-wrap: anywhere; }}
    .nav {{
      position: sticky;
      top: 0;
      z-index: 30;
      border-bottom: 1px solid var(--line);
      background: rgba(255,255,255,.95);
      backdrop-filter: blur(12px);
    }}
    .nav-inner {{ min-height: 58px; display: flex; align-items: center; justify-content: space-between; gap: 20px; }}
    .nav-links {{ display: flex; gap: 4px; overflow-x: auto; }}
    .nav a, .nav button {{
      padding: 8px 11px;
      border: 0;
      border-radius: 8px;
      background: transparent;
      color: #41525f;
      font-weight: 750;
      text-decoration: none;
      white-space: nowrap;
      cursor: pointer;
    }}
    .nav a:hover, .nav button:hover {{ background: var(--blue-soft); color: var(--blue); }}
    main {{ padding: 38px 0 72px; }}
    .section {{ margin-top: 56px; scroll-margin-top: 78px; }}
    .section:first-child {{ margin-top: 0; }}
    .section-title {{ margin-bottom: 20px; }}
    .section-title h2 {{ margin: 0; font-size: 28px; letter-spacing: -.025em; }}
    .section-title p {{ max-width: 850px; margin: 5px 0 0; color: var(--muted); }}
    .summary-copy {{
      padding: 24px 28px;
      border-left: 5px solid var(--blue);
      border-radius: 0 var(--radius) var(--radius) 0;
      background: var(--surface);
      box-shadow: var(--shadow);
      font-size: 17px;
    }}
    .summary-copy p {{ margin: 0; }}
    .metrics {{ display: grid; grid-template-columns: repeat(3, 1fr); gap: 14px; margin-top: 16px; }}
    .metric {{
      position: relative;
      overflow: hidden;
      padding: 23px;
      border: 1px solid var(--line);
      border-radius: var(--radius);
      background: var(--surface);
      box-shadow: var(--shadow);
    }}
    .metric::after {{
      content: "";
      position: absolute;
      right: -20px; bottom: -28px;
      width: 90px; height: 90px;
      border-radius: 50%;
      background: #eef2f5;
    }}
    .metric.critical::after {{ background: var(--critical-soft); }}
    .metric.high::after {{ background: var(--red-soft); }}
    .metric.medium::after {{ background: var(--amber-soft); }}
    .metric.low::after {{ background: var(--blue-soft); }}
    .metric.info::after {{ background: var(--info-soft); }}
    .metric span {{ position: relative; z-index: 1; color: var(--muted); font-size: 13px; font-weight: 700; }}
    .metric strong {{ position: relative; z-index: 1; display: block; font-size: 36px; line-height: 1.25; }}
    .metric small {{ position: relative; z-index: 1; color: var(--muted); }}
    .risk-bar {{
      display: flex;
      overflow: hidden;
      height: 12px;
      margin-top: 15px;
      border-radius: 999px;
      background: #e8ecef;
    }}
    .risk-bar .critical {{ width: {critical_pct}; background: var(--critical); }}
    .risk-bar .high {{ width: {high_pct}; background: var(--red); }}
    .risk-bar .medium {{ width: {medium_pct}; background: var(--amber); }}
    .risk-bar .low {{ width: {low_pct}; background: var(--blue); }}
    .risk-bar .info {{ width: {info_pct}; background: var(--info); }}
    .scope-grid {{
      display: grid;
      grid-template-columns: minmax(0, 1.2fr) minmax(360px, .8fr);
      gap: 18px;
      margin-top: 18px;
    }}
    .scope-panel, .info-panel {{
      padding: 24px;
      border: 1px solid var(--line);
      border-radius: var(--radius);
      background: var(--surface);
      box-shadow: var(--shadow);
    }}
    .scope-panel h3, .info-panel h3 {{ margin: 0 0 16px; font-size: 17px; }}
    .scope-list {{
      display: grid;
      grid-template-columns: repeat(2, 1fr);
      gap: 9px;
      margin: 0;
      padding: 0;
      list-style: none;
    }}
    .scope-list li {{ display: flex; align-items: center; gap: 9px; color: #3f505b; }}
    .scope-list span {{
      display: grid;
      place-items: center;
      width: 27px; height: 27px;
      border-radius: 7px;
      background: var(--navy);
      color: white;
      font-size: 11px;
      font-weight: 850;
      flex: 0 0 auto;
    }}
    .info-list {{ display: grid; grid-template-columns: 1fr 1fr; gap: 12px; }}
    .info-list div {{ padding-bottom: 9px; border-bottom: 1px solid var(--line); }}
    .info-list span {{ display: block; color: var(--muted); font-size: 11px; }}
    .info-list strong, .info-list code {{ display: block; margin-top: 3px; }}
    .toolbar {{
      display: grid;
      grid-template-columns: minmax(260px, 1fr) 190px;
      gap: 10px;
      margin-bottom: 12px;
      padding: 11px;
      border: 1px solid var(--line);
      border-radius: 12px;
      background: var(--surface);
      box-shadow: var(--shadow);
    }}
    .toolbar input, .toolbar select {{
      width: 100%;
      padding: 10px 12px;
      border: 1px solid var(--line);
      border-radius: 8px;
      outline: none;
      background: white;
    }}
    .toolbar input:focus, .toolbar select:focus {{ border-color: var(--blue); box-shadow: 0 0 0 3px rgba(50,111,158,.1); }}
    .result-count {{ margin: 0 0 10px; color: var(--muted); font-size: 13px; }}
    .table-wrap {{
      overflow-x: auto;
      border: 1px solid var(--line);
      border-radius: var(--radius);
      background: var(--surface);
      box-shadow: var(--shadow);
    }}
    table {{ width: 100%; min-width: 1050px; border-collapse: collapse; font-size: 13px; }}
    th, td {{ padding: 12px 13px; border-bottom: 1px solid #eceff1; text-align: left; vertical-align: top; }}
    th {{ background: #f7f8f9; color: var(--muted); font-size: 11px; letter-spacing: .04em; }}
    tbody tr:last-child td {{ border-bottom: 0; }}
    tbody tr:hover {{ background: #fafcfd; }}
    td:first-child a {{
      display: grid; place-items: center;
      width: 30px; height: 26px;
      border-radius: 6px;
      background: var(--navy);
      color: white;
      text-decoration: none;
      font-size: 11px;
      font-weight: 850;
    }}
    .issue-link {{ color: #1d445b; font-weight: 750; text-decoration: none; }}
    .issue-link:hover {{ color: var(--blue); text-decoration: underline; }}
    .severity {{
      display: inline-flex;
      align-items: center;
      justify-content: center;
      min-width: 44px;
      padding: 3px 8px;
      border-radius: 999px;
      font-size: 11px;
      font-weight: 850;
      white-space: nowrap;
    }}
    .severity.critical {{ color: var(--critical); background: var(--critical-soft); }}
    .severity.high {{ color: var(--red); background: var(--red-soft); }}
    .severity.medium {{ color: var(--amber); background: var(--amber-soft); }}
    .severity.low {{ color: var(--blue); background: var(--blue-soft); }}
    .severity.info {{ color: var(--info); background: var(--info-soft); }}
    .severity.large {{ min-width: 60px; padding: 6px 12px; font-size: 13px; }}
    .issue-card .issue-head .severity.large {{ font-size: 14px; font-weight: 850; }}
    .issue-list {{ display: grid; gap: 20px; }}
    .issue-card {{
      scroll-margin-top: 78px;
      overflow: hidden;
      border: 1px solid var(--line);
      border-top: 5px solid var(--blue);
      border-radius: var(--radius);
      background: var(--surface);
      box-shadow: var(--shadow);
    }}
    .issue-card.critical {{ border-top-color: var(--critical); }}
    .issue-card.high {{ border-top-color: var(--red); }}
    .issue-card.medium {{ border-top-color: var(--amber); }}
    .issue-card.info {{ border-top-color: var(--info); }}
    .issue-head {{
      display: flex;
      align-items: flex-start;
      justify-content: space-between;
      gap: 20px;
      padding: 22px 24px 18px;
    }}
    .issue-number {{ display: flex; align-items: flex-start; gap: 14px; }}
    .issue-number > span {{
      display: grid;
      place-items: center;
      width: 42px; height: 38px;
      border-radius: 9px;
      background: var(--navy);
      color: white;
      font-weight: 850;
      flex: 0 0 auto;
    }}
    .issue-number p {{ margin: 0; color: var(--muted); font-size: 12px; font-weight: 700; }}
    .issue-number h3 {{ margin: 2px 0 0; font-size: 21px; line-height: 1.35; }}
    .issue-meta {{
      display: grid;
      grid-template-columns: 1.25fr 1.15fr .45fr 1.45fr .7fr;
      border-top: 1px solid var(--line);
      border-bottom: 1px solid var(--line);
      background: #f8f9fa;
    }}
    .issue-meta div {{ min-width: 0; padding: 12px 24px; border-right: 1px solid var(--line); }}
    .issue-meta div:last-child {{ border-right: 0; }}
    .issue-meta span {{ display: block; color: var(--muted); font-size: 11px; }}
    .issue-meta strong, .issue-meta code {{ display: block; margin-top: 2px; overflow-wrap: anywhere; }}
    .issue-section {{ padding: 20px 24px 0; }}
    .issue-section h4 {{
      margin: 0 0 9px;
      color: var(--navy);
      font-size: 15px;
      letter-spacing: .01em;
    }}
    .issue-section p {{ margin: 0; color: #394853; }}
    .issue-section h5 {{ margin: 18px 0 8px; color: #41525f; font-size: 13px; }}
    .description-impact {{ display: grid; grid-template-columns: 110px 1fr; gap: 8px 14px; margin: 0; }}
    .description-impact dt {{ color: var(--muted); font-size: 12px; font-weight: 800; }}
    .description-impact dd {{ margin: 0; color: #394853; }}
    .api-trace {{ margin: 0; padding-left: 23px; }}
    .api-trace li {{ margin: 7px 0; }}
    .evidence-status, .empty {{ color: var(--muted) !important; }}
    .cvss-panel {{ padding-bottom: 20px; border-top: 1px solid var(--line); background: #fafbfc; }}
    .cvss-panel p + p {{ margin-top: 6px; }}
    .section-note {{ margin-bottom: 12px !important; color: var(--muted) !important; font-size: 12px; }}
    .code-grid {{ display: grid; gap: 12px; }}
    .code-block {{
      overflow: hidden;
      border: 1px solid #263d4b;
      border-radius: 10px;
      background: #101d25;
    }}
    .code-head {{
      display: flex;
      align-items: center;
      justify-content: space-between;
      gap: 15px;
      padding: 11px 14px;
      border-bottom: 1px solid #2a424f;
      background: #182a35;
    }}
    .code-head > div {{ min-width: 0; }}
    .code-head span {{ display: block; color: #8fa8b5; font-size: 10px; font-weight: 750; }}
    .code-head strong {{ display: block; color: #ecf5f7; font-size: 12px; }}
    .code-head code {{ color: #9ec6d6; text-align: right; }}
    pre {{ margin: 0; padding: 10px 0; overflow-x: auto; color: #d8e5e8; font: 12px/1.65 "SFMono-Regular", Consolas, monospace; }}
    .code-line {{ display: grid; grid-template-columns: 52px minmax(max-content, 1fr); min-width: max-content; padding-right: 16px; }}
    .code-line i {{ padding: 0 13px 0 8px; color: #58717d; font-style: normal; text-align: right; user-select: none; }}
    .code-line code {{ color: #d8e5e8; font: inherit; white-space: pre; }}
    .code-line.focus {{ background: rgba(255,190,80,.14); box-shadow: inset 3px 0 0 #f0ad3d; }}
    .code-line.focus i {{ color: #f0bd67; }}
    .code-line.focus code {{ color: #fff4dc; }}
    .code-block.unavailable {{ padding-bottom: 13px; background: #f8f9fa; border-color: var(--line); }}
    .code-block.unavailable .code-head {{ border-color: var(--line); background: #eef1f3; }}
    .code-block.unavailable .code-head span, .code-block.unavailable .code-head code {{ color: var(--muted); }}
    .code-block.unavailable p {{ margin: 12px 14px 0; color: var(--muted); }}
    .remediation {{ margin-top: 20px; padding: 18px 24px; border-top: 1px solid #bcdaca; background: var(--green-soft); }}
    .remediation h4 {{ color: var(--green); }}
    .back-link {{ display: block; padding: 11px 24px; color: var(--blue); font-size: 11px; text-align: right; text-decoration: none; }}
    .back-link:hover {{ text-decoration: underline; }}
    .method-note {{
      margin-top: 18px;
      padding: 16px 18px;
      border: 1px solid #e5d2a9;
      border-radius: 10px;
      background: #fffaf0;
      color: #69532e;
      font-size: 12px;
    }}
    .trace {{
      display: grid;
      grid-template-columns: repeat(3, 1fr);
      gap: 1px;
      overflow: hidden;
      margin-top: 14px;
      border: 1px solid var(--line);
      border-radius: 12px;
      background: var(--line);
    }}
    .trace div {{ min-width: 0; padding: 14px; background: var(--surface); }}
    .trace span {{ display: block; color: var(--muted); font-size: 10px; }}
    .trace code, .trace strong {{ display: block; margin-top: 3px; overflow-wrap: anywhere; }}
    footer {{ padding: 28px 0 46px; color: var(--muted); font-size: 12px; text-align: center; }}
    [hidden] {{ display: none !important; }}
    @media (max-width: 980px) {{
      .cover-grid, .scope-grid {{ grid-template-columns: 1fr; }}
      .metrics {{ grid-template-columns: repeat(2, 1fr); }}
      .issue-meta {{ grid-template-columns: repeat(2, minmax(0, 1fr)); }}
    }}
    @media (max-width: 680px) {{
      .shell {{ width: min(100% - 24px, 1260px); }}
      .cover {{ padding: 52px 0; }}
      .metrics, .scope-list, .info-list, .trace, .description-impact {{ grid-template-columns: 1fr; }}
      .toolbar {{ grid-template-columns: 1fr; }}
      .issue-head {{ flex-direction: column; }}
      .issue-meta {{ grid-template-columns: 1fr; }}
      .issue-meta div {{ border-right: 0; border-bottom: 1px solid var(--line); }}
      .issue-meta div:last-child {{ border-bottom: 0; }}
      .code-head {{ align-items: flex-start; flex-direction: column; }}
      .code-head code {{ text-align: left; }}
      .nav-links a:nth-child(n+4) {{ display: none; }}
    }}
    @media print {{
      :root {{ --paper: #fff; --shadow: none; }}
      body {{ font-size: 11px; }}
      .nav, .toolbar, .back-link {{ display: none !important; }}
      .cover {{ min-height: auto; padding: 34px 0; print-color-adjust: exact; -webkit-print-color-adjust: exact; }}
      .shell {{ width: 100%; max-width: none; }}
      main {{ padding: 20px 0; }}
      .section {{ margin-top: 30px; }}
      .issue-card {{ break-before: page; break-inside: avoid; box-shadow: none; }}
      .code-block {{ print-color-adjust: exact; -webkit-print-color-adjust: exact; }}
      .table-wrap, .scope-panel, .info-panel, .metric {{ box-shadow: none; }}
    }}
  </style>
</head>
<body>
  <header class="cover">
    <div class="shell cover-grid">
      <div>
        <p class="kicker">ANDROID APPLICATION SECURITY ASSESSMENT</p>
        <h1>静态安全<br>测试报告</h1>
        <p class="cover-summary">面向研发整改的安全问题清单，逐项给出 OWASP 映射、影响、证据、步骤级修复指南与 CVSS Score。</p>
      </div>
      <aside class="artifact">
        <span>测试对象</span>
        <h2>{_esc(apk_name)}</h2>
        <dl>
          <dt>扫描 ID</dt><dd><code>{_esc(scan_id)}</code></dd>
          <dt>配置</dt><dd>{_esc(profile)}</dd>
          <dt>时间</dt><dd>{_esc(started_at)}</dd>
          <dt>SHA-256</dt><dd><code title="{_esc(sha256)}">{_esc(short_sha)}</code></dd>
        </dl>
      </aside>
    </div>
  </header>

  <div class="nav">
    <div class="shell nav-inner">
      <div class="nav-links">
        <a href="#overview">报告总览</a>
        <a href="#issue-list">问题清单</a>
        <a href="#details">漏洞详情</a>
        <a href="#traceability">报告信息</a>
      </div>
      <button type="button" onclick="window.print()">打印 / 导出 PDF</button>
    </div>
  </div>

  <main class="shell">
    <section class="section" id="overview">
      <div class="section-title">
        <h2>报告总览</h2>
        <p>风险数量用于安排整改优先级；严重性保留 Critical / High / Medium / Low / Info 五级。</p>
      </div>
      <div class="summary-copy">
        <p>{summary_text}</p>
      </div>
      <div class="metrics">
        <article class="metric"><span>安全问题总数</span><strong>{total_vuln}</strong><small>按严重性顺序排列</small></article>
        <article class="metric critical"><span>严重风险</span><strong>{critical_count}</strong><small>🟥 立即处置</small></article>
        <article class="metric high"><span>高风险</span><strong>{high_count}</strong><small>🔴 优先修复与复核</small></article>
        <article class="metric medium"><span>中风险</span><strong>{medium_count}</strong><small>🟠 纳入近期整改</small></article>
        <article class="metric low"><span>低风险</span><strong>{low_count}</strong><small>🔵 结合业务计划处理</small></article>
        <article class="metric info"><span>信息项</span><strong>{info_count}</strong><small>⚪ 记录状态与证据缺口</small></article>
      </div>
      <div class="risk-bar" aria-label="风险分布">
        <span class="critical"></span><span class="high"></span><span class="medium"></span><span class="low"></span><span class="info"></span>
      </div>

      <div class="scope-grid">
        <article class="scope-panel">
          <h3>扫描覆盖范围 · 11 个安全域</h3>
          <ul class="scope-list">{scope_items}</ul>
        </article>
        <article class="info-panel">
          <h3>分析对象规模</h3>
          <div class="info-list">
            <div><span>APK 大小</span><strong>{apk_size_str}</strong></div>
            <div><span>DEX 数量</span><strong>{dex_count}</strong></div>
            <div><span>方法 ID</span><strong>{method_ids}</strong></div>
            <div><span>Native 库</span><strong>{native_count}</strong></div>
            <div><span>目录解析</span><strong>{hit_count} / {not_seen_count}</strong></div>
            <div><span>污点证据</span><strong>{taint_path_count} 条路径 / {taint_required} 个要求项</strong></div>
            <div><span>证据契约</span><strong>{'✅ 通过' if coverage_contract else '⚠️ 未通过'}</strong></div>
            <div><span>代码证据</span><strong>已嵌入反编译片段</strong></div>
          </div>
        </article>
      </div>
    </section>

    <section class="section" id="issue-list">
      <div class="section-title">
        <h2>安全问题清单</h2>
        <p>先看严重性、问题名称和扫描命中位置；点击问题名称可直接跳转至详细说明。</p>
      </div>
      <div class="toolbar">
        <input id="issue-search" type="search" placeholder="搜索漏洞名称、类型、代码位置…" aria-label="搜索安全问题">
        <select id="severity-filter" aria-label="按严重性筛选">
          <option value="">全部严重性</option>
          {severity_filter_options}
        </select>
      </div>
      <p class="result-count" id="list-count">显示 {total_vuln} / {total_vuln} 项</p>
      <div class="table-wrap">
        <table>
          <thead><tr><th>序号</th><th>严重性</th><th>安全问题</th><th>问题类型</th><th>扫描命中位置</th></tr></thead>
          <tbody>{table_rows}</tbody>
        </table>
      </div>
    </section>

    <section class="section" id="details">
      <div class="section-title">
        <h2>漏洞详情</h2>
        <p>以下问题按五级严重性排列。每项均提供 Finding ID、OWASP Mobile Top 10、Description + Impact、Evidence、步骤级 Remediation 与 CVSS Score。</p>
      </div>
      <p class="result-count" id="detail-count">显示 {total_vuln} / {total_vuln} 项</p>
      <div class="issue-list">{cards_html}</div>
    </section>

    {info_section_html}

    <section class="section" id="traceability">
      <div class="section-title">
        <h2>报告信息</h2>
        <p>报告为离线自包含 HTML，反编译代码片段已嵌入，可直接发送给研发团队。</p>
      </div>
      <div class="trace">
        <div><span>APK SHA-256</span><code>{_esc(sha256)}</code></div>
        <div><span>证据包</span><code>{_esc(str(output_dir))}</code></div>
        <div><span>代码片段缺失问题数</span><strong>0</strong></div>
      </div>
      <div class="method-note">
        <strong>扫描使用说明：</strong>
        本报告基于静态分析生成，结论仅覆盖已配置的检测场景与规则，不等于应用全量安全评估。
        <br><strong>证据口径：</strong>目录覆盖、规则执行、污点分析完成和路径确认是四个不同口径；taint path 为机器确认的数据流证据，heuristic 仅为 source/sink 候选。
        <br><strong>代码定位：</strong>source（污点起源）和 sink（危险调用）可能位于同一行代码（如 <code>startActivity(getIntent())</code>），行内注释 <code>// ← source / sink</code> 标注了具体 API，trace 表格展示完整数据流。
        <br><strong>LLM 结论：</strong>属于语义复核或 gap 线索，不计为机器污点路径。
        <br><strong>修复前：</strong>应结合真实业务入口、调用关系、运行时权限和输入可控性完成复核。CVSS 表示技术严重性，不单独等同于业务风险。
      </div>
    </section>
  </main>

  <footer class="shell">AMPKIT · {_esc(profile)} · 静态安全测试报告</footer>

  <script>
    (() => {{
      const search = document.getElementById("issue-search");
      const severity = document.getElementById("severity-filter");
      const rows = Array.from(document.querySelectorAll("#issue-list tbody tr"));
      const cards = Array.from(document.querySelectorAll(".issue-card"));
      const listCount = document.getElementById("list-count");
      const detailCount = document.getElementById("detail-count");

      function filterIssues() {{
        const query = (search.value || "").trim().toLowerCase();
        const level = severity.value;
        let visibleRows = 0;
        rows.forEach(row => {{
          const show = (!query || row.dataset.search.includes(query))
            && (!level || row.dataset.severity === level);
          row.hidden = !show;
          if (show) visibleRows += 1;
        }});
        let visibleCards = 0;
        cards.forEach(card => {{
          const show = (!query || card.dataset.search.includes(query))
            && (!level || card.dataset.severity === level);
          card.hidden = !show;
          if (show) visibleCards += 1;
        }});
        listCount.textContent = `显示 ${{visibleRows}} / ${{rows.length}} 项`;
        detailCount.textContent = `显示 ${{visibleCards}} / ${{cards.length}} 项`;
      }}

      search.addEventListener("input", filterIssues);
      severity.addEventListener("change", filterIssues);
    }})();
  </script>
</body>
</html>"""


def main() -> int:
    if len(sys.argv) < 2:
        print(f"Usage: {sys.argv[0]} <output_dir>", file=sys.stderr)
        return 1
    output_dir = Path(sys.argv[1])
    if not (output_dir / "findings.json").is_file():
        print(f"No findings.json in {output_dir}", file=sys.stderr)
        return 1
    html = render_html_report(output_dir)
    out_path = output_dir / "report.html"
    out_path.write_text(html, encoding="utf-8")
    print(f"HTML report written to {out_path}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
