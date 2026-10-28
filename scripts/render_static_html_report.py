#!/usr/bin/env python3
"""Render an AMPKIT evidence bundle as a developer-facing security report."""

from __future__ import annotations

import argparse
import base64
import html
import json
import mimetypes
import re
import sys
from collections import Counter
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parent.parent
if str(ROOT) not in sys.path:
    sys.path.insert(0, str(ROOT))

from ampkit_static.report_admission import admission_decision
from ampkit_static.report_fields import report_fields_for
from ampkit_static.stages.infra import externalized_cache_root


LAYER_NAMES = {
    "A": "Android Manifest 与组件暴露",
    "B": "Intent 与进程间通信",
    "C": "Content Provider",
    "D": "WebView",
    "E": "密码学",
    "F": "网络通信",
    "G": "本地数据存储",
    "H": "注入风险",
    "I": "运行时保护",
    "J": "第三方 SDK",
    "K": "隐私合规",
}

SCENARIO_TYPES = {
    "android.deeplink-webview": "DeepLink / WebView",
    "android.intent-redirect": "Intent 重定向",
    "android.code-security": "代码安全",
    "android.config-risk": "WebView / 安全配置",
    "android.provider-risk": "Content Provider",
    "android.implicit-intent": "隐式 Intent",
    "android.pending-intent": "PendingIntent",
    "android.intent-parse-uri": "Intent URI 注入",
    "android.provider-path-traversal": "路径穿越",
    "android.provider-call-abuse": "Provider call() 滥用",
    "android.provider-grant-uri": "URI 权限授予",
    "android.webview-risk": "WebView 安全",
    "android.injection-command": "命令注入",
    "android.injection-reflection": "反射注入",
    "android.injection-deserialization": "不安全反序列化",
    "android.injection-xxe": "XML 外部实体注入",
    "android.injection-zipslip": "Zip Slip",
}

ENTRY_LABELS = {
    "android.deeplink-webview": "外部 DeepLink / URI 参数",
    "android.intent-redirect": "外部应用构造的 Intent",
    "android.code-security": "可控业务数据或本地敏感数据",
    "android.config-risk": "恶意页面或中间人控制的 Web 内容",
    "android.provider-risk": "外部应用提交的 Provider 查询参数",
    "android.implicit-intent": "应用发送的隐式 Intent 数据",
    "android.pending-intent": "可被外部应用获取或影响的 PendingIntent",
    "android.intent-parse-uri": "外部可控 URI 字符串",
    "android.provider-path-traversal": "恶意 Content URI / 文件路径",
    "android.provider-call-abuse": "外部应用调用 ContentResolver.call()",
    "android.provider-grant-uri": "外部应用获得的 URI 临时权限",
    "android.webview-risk": "恶意网页、脚本或 file:// 内容",
    "android.injection-command": "外部可控命令参数",
    "android.injection-reflection": "外部可控类名或方法名",
    "android.injection-deserialization": "攻击者构造的序列化数据",
    "android.injection-xxe": "包含外部实体的恶意 XML",
    "android.injection-zipslip": "包含 ../ 路径的恶意压缩包",
}

IMPACT_LABELS = {
    "android.deeplink-webview": "非预期 URL 被加载，导致钓鱼、脚本执行或敏感数据暴露",
    "android.intent-redirect": "启动非预期组件或绕过入口访问控制",
    "android.implicit-intent": "敏感 Intent 数据被其他应用截获",
    "android.pending-intent": "Intent 被篡改并以应用身份执行",
    "android.intent-parse-uri": "加载任意组件或执行非预期 Intent",
    "android.provider-risk": "越权读取、修改数据或触发 SQL 注入",
    "android.provider-path-traversal": "读取或覆盖授权目录之外的文件",
    "android.provider-call-abuse": "未授权调用 Provider 内部能力",
    "android.provider-grant-uri": "敏感文件或数据被过度授权",
    "android.injection-command": "执行攻击者控制的系统命令",
    "android.injection-reflection": "加载任意类或调用非预期方法",
    "android.injection-deserialization": "构造危险对象并触发非预期代码路径",
    "android.injection-xxe": "读取本地文件、发起内网请求或造成拒绝服务",
    "android.injection-zipslip": "向目标目录外写入或覆盖文件",
}

SEVERITY_ORDER = {"critical": 0, "high": 1, "medium": 2, "low": 3, "info": 4}
SEVERITY_LABELS = {
    "critical": "🔴 高危 (High)",
    "high": "🔴 高危 (High)",
    "medium": "🟠 中危 (Medium)",
    "low": "🔵 低危 (Low)",
    "info": "⚪ 信息 (Info)",
}
SEVERITY_LABELS_SHORT = {
    "critical": "高危",
    "high": "高危",
    "medium": "中危",
    "low": "低危",
    "info": "信息",
}
MATRIX_SEVERITY_RANK = {"CRITICAL": 3, "HIGH": 2, "MEDIUM": 1, "LOW": 0}

FINDING_SEVERITY_OVERRIDES = {
    "WebView 启用了 JavaScript": "MEDIUM",
}

DISPLAY_TITLE_OVERRIDES = {
    "DeepLink 到 WebView 路径分析需人工审查": "DeepLink 可控参数可能进入 WebView 加载流程",
    "Intent 重定向路径分析需人工审查": "外部 Intent 可能被重定向至非预期组件",
    "Content Provider 路径分析需人工审查": "Content Provider 查询参数可能进入危险数据访问路径",
}


def read_json(path: Path) -> Any:
    return json.loads(path.read_text(encoding="utf-8"))


def esc(value: Any) -> str:
    if value is None or value == "":
        return "—"
    return html.escape(str(value), quote=True)


def format_bytes(value: Any) -> str:
    try:
        size = float(value)
    except (TypeError, ValueError):
        return "—"
    for unit in ("B", "KB", "MB", "GB"):
        if size < 1024 or unit == "GB":
            digits = 0 if unit == "B" else 1
            return f"{size:.{digits}f} {unit}"
        size /= 1024
    return "—"


def display_title_for(finding: dict[str, Any]) -> str:
    title = str(finding.get("title") or "未命名安全问题")
    return DISPLAY_TITLE_OVERRIDES.get(title, title)


def normalize_anchor(anchor: Any) -> dict[str, Any]:
    if not isinstance(anchor, dict):
        return {}
    display = anchor.get("display")
    if isinstance(display, dict):
        return display
    return anchor


def location_tuple(location: Any) -> tuple[str, int | None]:
    normalized = normalize_anchor(location)
    path = normalized.get("file") or normalized.get("path")
    line = normalized.get("line")
    try:
        line = int(line) if line is not None else None
    except (TypeError, ValueError):
        line = None
    return (str(path or ""), line)


def format_location(location: Any) -> str:
    path, line = location_tuple(location)
    if not path:
        return "—"
    return f"{path}:{line}" if line is not None else path


def collect_rule_ids(finding: dict[str, Any]) -> set[str]:
    rules: set[str] = set()
    for key in ("source", "sink"):
        anchor = normalize_anchor(finding.get(key))
        rule_id = anchor.get("rule_id")
        if rule_id:
            rules.add(str(rule_id))
    return rules


def match_matrix_item(
    finding: dict[str, Any], matrix_items: list[dict[str, Any]]
) -> dict[str, Any] | None:
    rules = collect_rule_ids(finding)
    candidates: list[dict[str, Any]] = []
    for item in matrix_items:
        item_rules = {str(rule) for rule in item.get("matched_rule_ids") or []}
        if rules & item_rules:
            candidates.append(item)
    if not candidates:
        return None
    return max(
        candidates,
        key=lambda item: MATRIX_SEVERITY_RANK.get(
            str(item.get("severity", "")).upper(), -1
        ),
    )


def severity_for(
    finding: dict[str, Any], matrix_item: dict[str, Any] | None
) -> str:
    raw = FINDING_SEVERITY_OVERRIDES.get(str(finding.get("title")))
    if raw:
        override_item = dict(matrix_item or {})
        override_item["severity"] = raw
        matrix_item = override_item
    severity = str(report_fields_for(finding, matrix_item)["severity"]).lower()
    severity = "high" if severity == "critical" else severity  # 折叠严重→高危
    return severity if severity in SEVERITY_ORDER else "info"


def description_for(finding: dict[str, Any]) -> str:
    title = str(finding.get("title", ""))
    if "敏感数据被日志" in title:
        return (
            "代码将拼接后的数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，"
            "日志读取方、调试工具或日志采集 SDK 可能获得这些内容。"
        )
    if "明文凭证" in title:
        return (
            "凭证或令牌通过普通 SharedPreferences 持久化，未见加密存储保护。"
            "在设备被调试、Root、备份泄露或本地文件被读取时，攻击者可能直接获得凭证。"
        )
    if "SQL 查询使用字符串拼接" in title:
        return (
            "SQL 语句通过字符串拼接构造。若拼接值可由外部或业务输入控制，"
            "攻击者可改变查询语义，造成越权读取、数据篡改或查询异常。"
        )
    if "硬编码密钥" in title:
        return (
            "加密密钥材料直接存在于反编译代码中，任何获得 APK 的人员都可恢复该密钥。"
            "这会使依赖该密钥的加密、签名或鉴权数据失去保密性。"
        )
    if "忽略 SSL" in title:
        return (
            "WebView 在证书校验失败时调用 SslErrorHandler.proceed() 继续加载页面。"
            "攻击者可通过伪造证书或中间人网络劫持替换页面内容、窃取登录态或注入脚本。"
        )
    if "启用了 JavaScript" in title:
        return (
            "WebView 全局启用 JavaScript。该配置本身不必然构成漏洞，但当加载地址或页面内容"
            "可被外部控制时，会显著扩大脚本执行、页面欺骗及本地桥接接口滥用风险。"
        )
    if "JavaScript 接口" in title:
        return (
            "WebView 通过 addJavascriptInterface 向页面暴露原生对象。若 WebView 可加载"
            "非受信页面，恶意脚本可能调用带 @JavascriptInterface 的方法访问原生能力或数据。"
        )
    if "允许文件访问" in title and "通用访问" not in title:
        return (
            "WebView 允许 file:// 页面访问本地文件。若攻击者能够影响加载地址或落地恶意 HTML，"
            "可能读取应用可访问的本地资源。"
        )
    if "通用访问" in title:
        return (
            "WebView 允许 file:// 页面跨源访问任意网络或本地资源。结合可控页面、文件落地或"
            "JavaScript 执行，攻击者可能读取敏感文件并向外部服务器回传。"
        )
    if "混合内容" in title:
        return (
            "HTTPS 页面被允许加载 HTTP 子资源。明文资源可被网络攻击者替换，"
            "进而在可信页面上下文中注入脚本、伪造内容或窃取页面数据。"
        )
    scenario = str(finding.get("scenario_id", ""))
    generic = {
        "android.deeplink-webview": (
            "外部 DeepLink 数据与 WebView 加载行为之间存在潜在路径，未见完整的 scheme、host "
            "和路径白名单约束。攻击者可能构造链接诱导应用加载非预期页面。"
        ),
        "android.intent-redirect": (
            "外部可控 Intent 可能被应用再次转发，目标包名或组件未被可靠固定。"
            "恶意应用可借此引导应用启动非预期组件或绕过原有入口限制。"
        ),
        "android.provider-risk": (
            "Content Provider 接收外部查询参数并传入数据访问逻辑。若导出状态、权限或参数化"
            "查询保护不足，可能导致越权访问或 SQL 注入。"
        ),
        "android.implicit-intent": (
            "敏感数据通过未限定包名或组件的隐式 Intent 发送，系统中的其他应用可能注册匹配"
            "组件并截获数据，或伪造响应影响业务流程。"
        ),
        "android.pending-intent": (
            "PendingIntent 使用空 Intent、隐式 Intent 或可变参数。获得该对象的外部应用可能"
            "补充或篡改 Intent 字段，并以当前应用身份执行操作。"
        ),
        "android.intent-parse-uri": (
            "应用从可控字符串恢复完整 Intent。若未清除 component、selector、flags 等危险字段，"
            "攻击者可能指定任意组件或改变启动行为。"
        ),
        "android.provider-path-traversal": (
            "外部 URI 或文件名参与本地路径构造，未见可靠的 canonical path 边界检查。"
            "包含 ../ 或编码变体的输入可能逃逸预期目录。"
        ),
        "android.provider-call-abuse": (
            "Content Provider 暴露 call() 分发逻辑。若 Provider 可被外部访问且方法名、参数和"
            "调用方未严格校验，攻击者可触发未授权内部能力。"
        ),
        "android.provider-grant-uri": (
            "应用向外部组件授予 URI 访问权限。若目标、URI 范围、模式或有效期控制过宽，"
            "可能导致敏感文件和业务数据泄露。"
        ),
        "android.injection-command": (
            "外部可控数据与 Runtime.exec 或 ProcessBuilder 等命令执行点之间存在潜在路径。"
            "若未经参数白名单和结构化传参，攻击者可能执行额外系统命令。"
        ),
        "android.injection-reflection": (
            "可控类名、方法名或参数进入反射调用。若缺少固定映射和允许列表，"
            "攻击者可能加载非预期类或调用危险方法。"
        ),
        "android.injection-deserialization": (
            "应用对潜在不可信数据执行 Java 对象反序列化。恶意对象图可能触发危险回调、"
            "资源消耗或非预期业务对象实例化。"
        ),
        "android.injection-xxe": (
            "XML 解析器处理外部输入时未能证明已关闭外部实体与 DTD。攻击者可构造 XXE "
            "载荷读取本地文件、访问内网资源或造成拒绝服务。"
        ),
        "android.injection-zipslip": (
            "压缩条目名称直接参与目标路径构造，未能证明已通过 canonical path 校验目标边界。"
            "恶意压缩包可向解压目录之外写入文件。"
        ),
    }
    return generic.get(
        scenario,
        f"反编译代码中发现与“{title}”一致的高风险调用模式。需结合真实入口、参数来源和访问控制确认可达性。",
    )


def impact_for(finding: dict[str, Any]) -> str:
    title = str(finding.get("title", ""))
    if "日志" in title:
        return "敏感信息进入日志并被调试、采集或读取"
    if "明文凭证" in title:
        return "本地凭证泄露并导致账号或会话被接管"
    if "SQL" in title:
        return "查询语义被篡改，造成越权读取或数据修改"
    if "硬编码密钥" in title:
        return "客户端密钥被提取并用于解密、伪造或绕过鉴权"
    if "SSL" in title:
        return "中间人替换 Web 内容、窃取数据或注入脚本"
    if "JavaScript 接口" in title:
        return "恶意网页调用原生桥接方法"
    if "启用了 JavaScript" in title:
        return "恶意页面脚本在 WebView 上下文中执行"
    if "通用访问" in title:
        return "file:// 页面跨源读取本地文件并外传"
    if "允许文件访问" in title:
        return "WebView 读取应用可访问的本地文件"
    if "混合内容" in title:
        return "HTTP 子资源被劫持并污染 HTTPS 页面"
    return IMPACT_LABELS.get(
        str(finding.get("scenario_id", "")), "触发非预期安全敏感操作"
    )


def discover_source_root(bundle: Path, run: dict[str, Any]) -> Path | None:
    cache_key = None
    for stage in run.get("stages") or []:
        if stage.get("stage") == "jadx":
            cache_key = (stage.get("cache") or {}).get("key")
            break
    if not cache_key:
        return None
    # 解析顺序：$AMPKIT_CACHE_ROOT（仅当运维显式外置）→ 沿 bundle 父目录找仓内 .ampkit-cache。
    # 未设 env 时 roots 与原实现逐项相同 ⇒ 渲染产物零变化（仓外 bundle 仍返回 None，
    # 不因本轮改动突然多出源码内联）。
    ext = externalized_cache_root()
    roots = ([ext] if ext else []) + [p / ".ampkit-cache" for p in [bundle, *bundle.parents]]
    for root in roots:
        candidate = root / "jadx" / str(cache_key) / "sources"
        if candidate.is_dir():
            return candidate.resolve()
    return None


def safe_source_file(source_root: Path | None, relative_path: str) -> Path | None:
    if source_root is None or not relative_path:
        return None
    candidate = (source_root / relative_path).resolve()
    try:
        candidate.relative_to(source_root.resolve())
    except ValueError:
        return None
    return candidate if candidate.is_file() else None


def source_lines(
    source_root: Path | None, relative_path: str
) -> list[str] | None:
    source_file = safe_source_file(source_root, relative_path)
    if source_file is None:
        return None
    try:
        return source_file.read_text(encoding="utf-8", errors="replace").splitlines()
    except OSError:
        return None


def find_enclosing_symbol(
    source_root: Path | None, relative_path: str, line_number: int | None
) -> str:
    class_name = Path(relative_path).stem if relative_path else "unknown"
    lines = source_lines(source_root, relative_path)
    if not lines or line_number is None:
        return class_name
    control_words = {"if", "for", "while", "switch", "catch", "return", "new", "throw"}
    start_index = min(max(line_number - 1, 0), len(lines) - 1)
    for index in range(start_index, max(-1, start_index - 90), -1):
        stripped = lines[index].strip()
        if "(" not in stripped or ")" not in stripped:
            continue
        if stripped.endswith(";") or stripped.startswith(("//", "*", "/*", "@")):
            continue
        before_paren = stripped.split("(", 1)[0].strip()
        if not before_paren:
            continue
        candidate = before_paren.split()[-1]
        candidate = candidate.split(".")[-1]
        if (
            re.fullmatch(r"[A-Za-z_$][A-Za-z0-9_$]*", candidate)
            and candidate not in control_words
        ):
            return f"{class_name}.{candidate}"
    return class_name


def render_snippet(
    source_root: Path | None,
    relative_path: str,
    line_number: int | None,
    label: str,
) -> str:
    lines = source_lines(source_root, relative_path)
    if not lines or line_number is None or not (1 <= line_number <= len(lines)):
        return (
            '<div class="code-block unavailable">'
            f'<div class="code-head"><span>{esc(label)}</span><code>{esc(format_location({"file": relative_path, "line": line_number}))}</code></div>'
            "<p>未能从当前 JADX 缓存读取该位置的反编译代码。</p>"
            "</div>"
        )
    start = max(1, line_number - 4)
    end = min(len(lines), line_number + 4)
    rows: list[str] = []
    for number in range(start, end + 1):
        focus = " focus" if number == line_number else ""
        rows.append(
            f'<span class="code-line{focus}"><i>{number}</i>'
            f"<code>{html.escape(lines[number - 1], quote=False) or ' '}</code></span>"
        )
    symbol = find_enclosing_symbol(source_root, relative_path, line_number)
    return (
        '<div class="code-block">'
        '<div class="code-head">'
        f'<div><span>{esc(label)}</span><strong>{esc(symbol)}</strong></div>'
        f'<code>{esc(relative_path)}:{line_number}</code>'
        "</div>"
        f'<pre>{"".join(rows)}</pre>'
        "</div>"
    )


def code_points(finding: dict[str, Any]) -> list[tuple[str, str, int | None]]:
    points: list[tuple[str, str, int | None]] = []
    seen: set[tuple[str, int | None]] = set()
    for label, value in (
        ("Source", finding.get("source")),
        ("Sink", finding.get("sink")),
        ("扫描命中位置", finding.get("location")),
    ):
        path, line = location_tuple(value)
        key = (path, line)
        if not path or key in seen:
            continue
        seen.add(key)
        points.append((label, path, line))
    return points[:2]


def render_code_evidence(
    finding: dict[str, Any], source_root: Path | None
) -> str:
    points = code_points(finding)
    if not points:
        return '<p class="empty">未提供可定位的代码锚点。</p>'
    return "".join(
        render_snippet(source_root, path, line, label)
        for label, path, line in points
    )


def render_api_trace(report_fields: dict[str, Any]) -> str:
    trace = ((report_fields.get("evidence") or {}).get("api_trace") or [])
    if not trace:
        return (
            '<p class="empty">未获得机器可验证的 API 传播路径；'
            "当前结论不得解释为已证明可达。</p>"
        )
    return '<ol class="api-trace">' + "".join(
        f"<li><code>{esc(step)}</code></li>" for step in trace
    ) + "</ol>"


def render_mapped_dataflow(finding: dict[str, Any]) -> str:
    """Render source-to-sink nodes with deterministic JADX locations."""
    nodes = finding.get("taint_path_mapped") or []
    if not nodes:
        return '<p class="empty">未获得可映射的逐节点代码位置。</p>'
    rendered: list[str] = []
    for index, node in enumerate(nodes[:30], 1):
        path = str(node.get("source_file") or "unmapped")
        line = node.get("line_number")
        location = f"{path}:{line}" if line is not None else path
        method = str(node.get("method_signature") or node.get("method_name") or "—")
        precision = str(node.get("precision") or "unmapped")
        statement = str(node.get("statement") or node.get("node") or "—")
        rendered.append(
            "<li>"
            f"<strong>{index}. <code>{esc(location)}</code></strong> "
            f"<span>[{esc(precision)}]</span><br>"
            f"<code>{esc(method)}</code><br><code>{esc(statement)}</code>"
            "</li>"
        )
    suffix = (
        f'<p class="section-note">路径共 {len(nodes)} 个节点；仅展示前 30 个，完整内容见 findings.json。</p>'
        if len(nodes) > 30
        else ""
    )
    return '<ol class="api-trace">' + "".join(rendered) + "</ol>" + suffix


def _safe_bundle_file(bundle: Path, relative_path: str) -> Path | None:
    candidate = (bundle / relative_path).resolve()
    try:
        candidate.relative_to(bundle.resolve())
    except ValueError:
        return None
    return candidate if candidate.is_file() else None


def render_runtime_screenshots(
    report_fields: dict[str, Any], bundle: Path
) -> str:
    screenshots = (
        (report_fields.get("evidence") or {}).get("runtime_screenshots") or []
    )
    if not screenshots:
        return (
            '<p class="evidence-status">未采集运行时截图；'
            "本 finding 当前仅使用静态证据。</p>"
        )
    rendered: list[str] = []
    for index, ref in enumerate(screenshots, 1):
        evidence_file = _safe_bundle_file(bundle, str(ref))
        if evidence_file is None:
            rendered.append(
                '<figure class="runtime-shot unavailable">'
                f"<figcaption>运行时证据 {index}：{esc(ref)}（文件不可用）</figcaption>"
                "</figure>"
            )
            continue
        mime = mimetypes.guess_type(evidence_file.name)[0] or "image/png"
        encoded = base64.b64encode(evidence_file.read_bytes()).decode("ascii")
        rendered.append(
            '<figure class="runtime-shot">'
            f'<img src="data:{mime};base64,{encoded}" alt="运行时证据 {index}">'
            f"<figcaption>运行时证据 {index} · {esc(ref)}</figcaption>"
            "</figure>"
        )
    return '<div class="runtime-grid">' + "".join(rendered) + "</div>"


def render_remediation_steps(report_fields: dict[str, Any]) -> str:
    steps = report_fields.get("remediation_steps") or []
    if not steps:
        return '<p class="empty">未提供步骤级修复指南。</p>'
    return "<ol>" + "".join(f"<li>{esc(step)}</li>" for step in steps) + "</ol>"


def chain_node(
    source_root: Path | None, anchor: Any, fallback: str
) -> tuple[str, str]:
    path, line = location_tuple(anchor)
    if not path:
        return (fallback, "未提供代码位置")
    return (
        find_enclosing_symbol(source_root, path, line),
        f"{path}:{line}" if line is not None else path,
    )


def render_exploit_chain(
    finding: dict[str, Any], source_root: Path | None
) -> str:
    scenario = str(finding.get("scenario_id", ""))
    source_name, source_location = chain_node(
        source_root, finding.get("source") or finding.get("location"), "可控输入"
    )
    sink_name, sink_location = chain_node(
        source_root, finding.get("sink") or finding.get("location"), "敏感操作"
    )
    nodes = [
        ("攻击入口", ENTRY_LABELS.get(scenario, "外部或业务可控输入"), ""),
        ("代码入口", source_name, source_location),
    ]
    if (sink_name, sink_location) != (source_name, source_location):
        nodes.append(("危险调用", sink_name, sink_location))
    nodes.append(("安全影响", impact_for(finding), ""))
    rendered: list[str] = []
    for index, (label, title, location) in enumerate(nodes):
        if index:
            rendered.append('<span class="chain-arrow" aria-hidden="true">→</span>')
        rendered.append(
            '<div class="chain-node">'
            f"<span>{esc(label)}</span><strong>{esc(title)}</strong>"
            + (f"<code>{esc(location)}</code>" if location else "")
            + "</div>"
        )
    return "".join(rendered)


def ownership_for(finding: dict[str, Any]) -> str:
    paths = [path for _, path, _ in code_points(finding)]
    return (
        "业务代码"
        if any(path.startswith("cn/gov/zcy/gpcclient/") for path in paths)
        else "第三方或依赖代码"
    )


def render_issue_row(issue: dict[str, Any]) -> str:
    finding = issue["finding"]
    issue_type = SCENARIO_TYPES.get(
        str(finding.get("scenario_id")), str(finding.get("scenario_id"))
    )
    location = format_location(finding.get("location"))
    if location == "—":
        location = format_location(finding.get("sink"))
    return (
        f'<tr data-severity="{issue["severity"]}" data-search="{esc(issue["search"])}">'
        f'<td><a href="#issue-{issue["number"]:02d}">{issue["number"]:02d}</a></td>'
        f'<td><span class="severity {issue["severity"]}">{SEVERITY_LABELS_SHORT[issue["severity"]]}</span></td>'
        f'<td><a class="issue-link" href="#issue-{issue["number"]:02d}">{esc(display_title_for(finding))}</a></td>'
        f"<td>{esc(issue_type)}</td>"
        f"<td><code>{esc(location)}</code></td>"
        "</tr>"
    )


def render_issue_detail(
    issue: dict[str, Any], source_root: Path | None, bundle: Path
) -> str:
    finding = issue["finding"]
    severity = issue["severity"]
    report_fields = issue["report"]
    cvss = report_fields.get("cvss") or {}
    owasp_text = "；".join(
        f"{item.get('id')} {item.get('name')} ({item.get('version')})"
        for item in report_fields.get("owasp_mobile_top_10") or []
    ) or "未映射"
    # Structured location fields for 漏洞定位
    loc_anchor = normalize_anchor(finding.get("location"))
    if not loc_anchor.get("file"):
        loc_anchor = normalize_anchor(finding.get("sink"))
    loc_file = str(loc_anchor.get("file") or "—")
    loc_line = loc_anchor.get("line")
    loc_method = str(loc_anchor.get("method_signature") or "")
    if not loc_method:
        # Try to find enclosing symbol from source
        loc_method = find_enclosing_symbol(
            source_root, loc_file, int(loc_line) if loc_line else None
        )
    loc_line_display = f"Line {loc_line}" if loc_line is not None else "—"
    return (
        f'<article class="issue-card {severity}" id="issue-{issue["number"]:02d}" '
        f'data-severity="{severity}" data-search="{esc(issue["search"])}">'
        '<header class="issue-head">'
        '<div class="issue-number">'
        f'<span>{issue["number"]:02d}</span>'
        f'<div><p>Finding ID · {esc(report_fields["finding_id"])}</p>'
        f'<h3>{esc(display_title_for(finding))}</h3></div>'
        "</div>"
        f'<span class="severity large {severity}">{SEVERITY_LABELS[severity]}</span>'
        "</header>"
        # ── OWASP / CVSS / location metadata ──
        '<div class="issue-meta">'
        f'<div><span>文件</span><code>{esc(loc_file)}</code></div>'
        f'<div><span>方法</span><strong>{esc(loc_method)}</strong></div>'
        f'<div><span>行号</span><strong>{esc(loc_line_display)}</strong></div>'
        f'<div><span>OWASP Mobile Top 10</span><strong>{esc(owasp_text)}</strong></div>'
        f'<div><span>CVSS v{esc(cvss.get("version"))}</span>'
        f'<strong>{esc(cvss.get("base_score"))} · {esc(cvss.get("rating"))}</strong></div>'
        "</div>"
        # ── Description + Impact ──
        '<section class="issue-section">'
        "<h4>Description + Impact</h4>"
        '<dl class="description-impact">'
        f"<dt>Description</dt><dd>{esc(report_fields['description'])}</dd>"
        f"<dt>Impact</dt><dd>{esc(report_fields['impact'])}</dd>"
        "</dl>"
        "</section>"
        # ── Evidence ──
        '<section class="issue-section">'
        "<h4>Evidence</h4>"
        "<h5>代码片段</h5>"
        f'<div class="code-grid">{render_code_evidence(finding, source_root)}</div>'
        "<h5>Source → Sink 数据流代码定位</h5>"
        f"{render_mapped_dataflow(finding)}"
        "<h5>API 追踪</h5>"
        f"{render_api_trace(report_fields)}"
        "<h5>运行时截图</h5>"
        f"{render_runtime_screenshots(report_fields, bundle)}"
        "</section>"
        # ── Remediation ──
        '<section class="issue-section remediation">'
        "<h4>Remediation</h4>"
        f"{render_remediation_steps(report_fields)}"
        "</section>"
        # ── CVSS ──
        '<section class="issue-section cvss-panel">'
        "<h4>CVSS Score</h4>"
        f'<p><strong>CVSS v{esc(cvss.get("version"))} Base Score：'
        f'{esc(cvss.get("base_score"))} ({esc(cvss.get("rating"))})</strong></p>'
        f'<p><code>{esc(cvss.get("vector") or "Not scored")}</code></p>'
        f'<p class="section-note">{esc(cvss.get("rationale"))}</p>'
        "</section>"
        '<a class="back-link" href="#issue-list">返回问题清单 ↑</a>'
        "</article>"
    )


def prepare_issues(
    findings: list[dict[str, Any]], matrix_items: list[dict[str, Any]]
) -> list[dict[str, Any]]:
    issues: list[dict[str, Any]] = []
    for finding in findings:
        # 准入规则：只保留 高危/中危/低危、强证据、非第三方 SDK。
        admitted, _reason = admission_decision(finding)
        if not admitted:
            continue
        matrix_item = match_matrix_item(finding, matrix_items)
        severity = severity_for(finding, matrix_item)
        report_fields = report_fields_for(finding, matrix_item)
        search = " ".join(
            str(value or "")
            for value in (
                display_title_for(finding),
                finding.get("scenario_id"),
                format_location(finding.get("location")),
                format_location(finding.get("source")),
                format_location(finding.get("sink")),
                SCENARIO_TYPES.get(str(finding.get("scenario_id")), ""),
                severity,
                SEVERITY_LABELS[severity],
            )
        ).lower()
        issues.append(
            {
                "finding": finding,
                "matrix_item": matrix_item,
                "severity": severity,
                "report": report_fields,
                "search": search,
            }
        )
    issues.sort(
        key=lambda issue: (
            SEVERITY_ORDER[issue["severity"]],
            display_title_for(issue["finding"]),
            str(issue["finding"].get("finding_id", "")),
        )
    )
    for number, issue in enumerate(issues, start=1):
        issue["number"] = number
    return issues


def render_report(bundle: Path, output: Path, source_root: Path | None) -> None:
    run = read_json(bundle / "run.json")
    findings = read_json(bundle / "findings.json")
    matrix = read_json(bundle / "detection-matrix.json")
    if not isinstance(findings, list):
        raise ValueError("findings.json must contain an array")
    matrix_items = matrix.get("items")
    if not isinstance(matrix_items, list):
        raise ValueError("detection-matrix.json must contain an items array")
    if source_root is None:
        source_root = discover_source_root(bundle, run)

    issues = prepare_issues(findings, matrix_items)
    severity_counts = Counter(issue["severity"] for issue in issues)
    missing_code = sum(
        1
        for issue in issues
        if not any(
            safe_source_file(source_root, path)
            for _, path, _ in code_points(issue["finding"])
        )
    )
    artifact = run.get("artifact") or {}
    item_count = int(matrix.get("item_count") or len(matrix_items))
    resolved_count = int(matrix.get("resolved_count") or 0)
    taint_evidence = matrix.get("taint_evidence") or {}
    taint_required_count = int(taint_evidence.get("required_item_count") or 0)
    taint_candidate_count = int(taint_evidence.get("candidate_count") or 0)
    taint_status_counts = taint_evidence.get("status_counts") or {}
    taint_confirmed_count = int(
        taint_status_counts.get("path_confirmed") or 0
    )
    coverage_contract_pass = matrix.get("coverage_contract_pass")
    layer_count = len({str(item.get("layer")) for item in matrix_items})
    scope_items = "".join(
        f'<li><span>{esc(layer)}</span>{esc(name)}</li>'
        for layer, name in LAYER_NAMES.items()
    )
    issue_rows = "".join(render_issue_row(issue) for issue in issues)
    issue_details = "".join(
        render_issue_detail(issue, source_root, bundle) for issue in issues
    )
    apk_name = Path(str(artifact.get("path") or "business.apk")).name
    sha256 = str(artifact.get("sha256") or "—")
    sha_short = (
        f"{sha256[:12]}…{sha256[-12:]}" if len(sha256) > 28 else sha256
    )
    total = len(issues)
    critical_percent = (
        round(severity_counts["critical"] / total * 100, 1) if total else 0
    )
    high_percent = round(severity_counts["high"] / total * 100, 1) if total else 0
    medium_percent = (
        round(severity_counts["medium"] / total * 100, 1) if total else 0
    )
    low_percent = round(severity_counts["low"] / total * 100, 1) if total else 0
    info_percent = round(severity_counts["info"] / total * 100, 1) if total else 0

    replacements = {
        "APK_NAME": esc(apk_name),
        "SCAN_ID": esc(run.get("scan_id")),
        "SHA256": esc(sha256),
        "SHA256_SHORT": esc(sha_short),
        "PROFILE": esc(run.get("profile")),
        "STARTED_AT": esc(run.get("started_at")),
        "APK_SIZE": esc(format_bytes(artifact.get("bytes"))),
        "DEX_COUNT": esc(artifact.get("dex_count")),
        "METHOD_COUNT": esc(f"{int(artifact.get('method_ids_total') or 0):,}"),
        "NATIVE_COUNT": esc(artifact.get("native_library_count")),
        "ITEM_COUNT": esc(item_count),
        "RESOLVED_COUNT": esc(resolved_count),
        "TAINT_REQUIRED_COUNT": esc(taint_required_count),
        "TAINT_CANDIDATE_COUNT": esc(taint_candidate_count),
        "TAINT_CONFIRMED_COUNT": esc(taint_confirmed_count),
        "EVIDENCE_CONTRACT_STATE": (
            "满足"
            if coverage_contract_pass is True
            else "存在缺口"
            if coverage_contract_pass is False
            else "旧证据包未记录"
        ),
        "LAYER_COUNT": esc(layer_count),
        "TOTAL_COUNT": esc(total),
        "CRITICAL_COUNT": esc(severity_counts["critical"]),
        "HIGH_COUNT": esc(severity_counts["high"]),
        "MEDIUM_COUNT": esc(severity_counts["medium"]),
        "LOW_COUNT": esc(severity_counts["low"]),
        "INFO_COUNT": esc(severity_counts["info"]),
        "CRITICAL_PERCENT": esc(critical_percent),
        "HIGH_PERCENT": esc(high_percent),
        "MEDIUM_PERCENT": esc(medium_percent),
        "LOW_PERCENT": esc(low_percent),
        "INFO_PERCENT": esc(info_percent),
        "MISSING_CODE": esc(missing_code),
        "SCOPE_ITEMS": scope_items,
        "ISSUE_ROWS": issue_rows,
        "ISSUE_DETAILS": issue_details,
        "BUNDLE_PATH": esc(bundle),
        "SOURCE_STATE": "已嵌入反编译片段" if source_root else "未找到 JADX 源码缓存",
    }

    document = """<!doctype html>
<html lang="zh-CN">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <meta name="color-scheme" content="light">
  <title>业务 APK 安全测试报告 · {{APK_NAME}}</title>
  <style>
    :root {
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
    }
    * { box-sizing: border-box; }
    html { scroll-behavior: smooth; }
    body {
      margin: 0;
      background: var(--paper);
      color: var(--ink);
      font: 15px/1.72 -apple-system, BlinkMacSystemFont, "Segoe UI", "PingFang SC",
        "Hiragino Sans GB", "Microsoft YaHei", sans-serif;
    }
    a { color: inherit; }
    code {
      color: #31546b;
      font-family: "SFMono-Regular", Consolas, "Liberation Mono", monospace;
      font-size: .88em;
      overflow-wrap: anywhere;
    }
    button, input, select { font: inherit; }
    .shell { width: min(1260px, calc(100% - 40px)); margin: 0 auto; }
    .cover {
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
    }
    .cover::after {
      content: "";
      position: absolute;
      width: 560px;
      height: 560px;
      right: -180px;
      top: -260px;
      border: 1px solid rgba(255,255,255,.12);
      border-radius: 50%;
      box-shadow: 0 0 0 70px rgba(255,255,255,.035), 0 0 0 140px rgba(255,255,255,.025);
    }
    .cover-grid {
      position: relative;
      z-index: 1;
      display: grid;
      grid-template-columns: minmax(0, 1.35fr) minmax(320px, .65fr);
      gap: 64px;
      align-items: end;
    }
    .kicker {
      margin: 0 0 18px;
      color: #9ed5dc;
      font-size: 13px;
      font-weight: 800;
      letter-spacing: .16em;
    }
    h1 {
      margin: 0;
      font-size: clamp(38px, 5.2vw, 64px);
      line-height: 1.08;
      letter-spacing: -.04em;
    }
    .cover-summary {
      max-width: 800px;
      margin: 24px 0 0;
      color: #d1e0e4;
      font-size: 17px;
    }
    .artifact {
      padding: 24px;
      border: 1px solid rgba(255,255,255,.16);
      border-radius: 16px;
      background: rgba(255,255,255,.07);
    }
    .artifact > span { color: #9cb4bc; font-size: 12px; }
    .artifact h2 { margin: 5px 0 18px; font-size: 17px; overflow-wrap: anywhere; }
    .artifact dl { display: grid; grid-template-columns: 62px 1fr; gap: 8px 10px; margin: 0; }
    .artifact dt { color: #9cb4bc; }
    .artifact dd { margin: 0; overflow-wrap: anywhere; }
    .nav {
      position: sticky;
      top: 0;
      z-index: 30;
      border-bottom: 1px solid var(--line);
      background: rgba(255,255,255,.95);
      backdrop-filter: blur(12px);
    }
    .nav-inner { min-height: 58px; display: flex; align-items: center; justify-content: space-between; gap: 20px; }
    .nav-links { display: flex; gap: 4px; overflow-x: auto; }
    .nav a, .nav button {
      padding: 8px 11px;
      border: 0;
      border-radius: 8px;
      background: transparent;
      color: #41525f;
      font-weight: 750;
      text-decoration: none;
      white-space: nowrap;
      cursor: pointer;
    }
    .nav a:hover, .nav button:hover { background: var(--blue-soft); color: var(--blue); }
    main { padding: 38px 0 72px; }
    .section { margin-top: 56px; scroll-margin-top: 78px; }
    .section:first-child { margin-top: 0; }
    .section-title { margin-bottom: 20px; }
    .section-title h2 { margin: 0; font-size: 28px; letter-spacing: -.025em; }
    .section-title p { max-width: 850px; margin: 5px 0 0; color: var(--muted); }
    .summary-copy {
      padding: 24px 28px;
      border-left: 5px solid var(--blue);
      border-radius: 0 var(--radius) var(--radius) 0;
      background: var(--surface);
      box-shadow: var(--shadow);
      font-size: 17px;
    }
    .summary-copy p { margin: 0; }
    .metrics { display: grid; grid-template-columns: repeat(3, 1fr); gap: 14px; margin-top: 16px; }
    .metric {
      position: relative;
      overflow: hidden;
      padding: 23px;
      border: 1px solid var(--line);
      border-radius: var(--radius);
      background: var(--surface);
      box-shadow: var(--shadow);
    }
    .metric::after {
      content: "";
      position: absolute;
      right: -20px; bottom: -28px;
      width: 90px; height: 90px;
      border-radius: 50%;
      background: #eef2f5;
    }
    .metric.critical::after { background: var(--critical-soft); }
    .metric.high::after { background: var(--red-soft); }
    .metric.medium::after { background: var(--amber-soft); }
    .metric.low::after { background: var(--blue-soft); }
    .metric.info::after { background: var(--info-soft); }
    .metric span { position: relative; z-index: 1; color: var(--muted); font-size: 13px; font-weight: 700; }
    .metric strong { position: relative; z-index: 1; display: block; font-size: 36px; line-height: 1.25; }
    .metric small { position: relative; z-index: 1; color: var(--muted); }
    .risk-bar {
      display: flex;
      overflow: hidden;
      height: 12px;
      margin-top: 15px;
      border-radius: 999px;
      background: #e8ecef;
    }
    .risk-bar .critical { width: {{CRITICAL_PERCENT}}%; background: var(--critical); }
    .risk-bar .high { width: {{HIGH_PERCENT}}%; background: var(--red); }
    .risk-bar .medium { width: {{MEDIUM_PERCENT}}%; background: var(--amber); }
    .risk-bar .low { width: {{LOW_PERCENT}}%; background: var(--blue); }
    .risk-bar .info { width: {{INFO_PERCENT}}%; background: var(--info); }
    .scope-grid {
      display: grid;
      grid-template-columns: minmax(0, 1.2fr) minmax(360px, .8fr);
      gap: 18px;
      margin-top: 18px;
    }
    .scope-panel, .info-panel {
      padding: 24px;
      border: 1px solid var(--line);
      border-radius: var(--radius);
      background: var(--surface);
      box-shadow: var(--shadow);
    }
    .scope-panel h3, .info-panel h3 { margin: 0 0 16px; font-size: 17px; }
    .scope-list {
      display: grid;
      grid-template-columns: repeat(2, 1fr);
      gap: 9px;
      margin: 0;
      padding: 0;
      list-style: none;
    }
    .scope-list li { display: flex; align-items: center; gap: 9px; color: #3f505b; }
    .scope-list span {
      display: grid;
      place-items: center;
      width: 27px; height: 27px;
      border-radius: 7px;
      background: var(--navy);
      color: white;
      font-size: 11px;
      font-weight: 850;
      flex: 0 0 auto;
    }
    .info-list { display: grid; grid-template-columns: 1fr 1fr; gap: 12px; }
    .info-list div { padding-bottom: 9px; border-bottom: 1px solid var(--line); }
    .info-list span { display: block; color: var(--muted); font-size: 11px; }
    .info-list strong, .info-list code { display: block; margin-top: 3px; }
    .toolbar {
      display: grid;
      grid-template-columns: minmax(260px, 1fr) 190px;
      gap: 10px;
      margin-bottom: 12px;
      padding: 11px;
      border: 1px solid var(--line);
      border-radius: 12px;
      background: var(--surface);
      box-shadow: var(--shadow);
    }
    .toolbar input, .toolbar select {
      width: 100%;
      padding: 10px 12px;
      border: 1px solid var(--line);
      border-radius: 8px;
      outline: none;
      background: white;
    }
    .toolbar input:focus, .toolbar select:focus { border-color: var(--blue); box-shadow: 0 0 0 3px rgba(50,111,158,.1); }
    .result-count { margin: 0 0 10px; color: var(--muted); font-size: 13px; }
    .table-wrap {
      overflow-x: auto;
      border: 1px solid var(--line);
      border-radius: var(--radius);
      background: var(--surface);
      box-shadow: var(--shadow);
    }
    table { width: 100%; min-width: 1050px; border-collapse: collapse; font-size: 13px; }
    th, td { padding: 12px 13px; border-bottom: 1px solid #eceff1; text-align: left; vertical-align: top; }
    th { background: #f7f8f9; color: var(--muted); font-size: 11px; letter-spacing: .04em; }
    tbody tr:last-child td { border-bottom: 0; }
    tbody tr:hover { background: #fafcfd; }
    td:first-child a {
      display: grid; place-items: center;
      width: 30px; height: 26px;
      border-radius: 6px;
      background: var(--navy);
      color: white;
      text-decoration: none;
      font-size: 11px;
      font-weight: 850;
    }
    .issue-link { color: #1d445b; font-weight: 750; text-decoration: none; }
    .issue-link:hover { color: var(--blue); text-decoration: underline; }
    .severity {
      display: inline-flex;
      align-items: center;
      justify-content: center;
      min-width: 44px;
      padding: 3px 8px;
      border-radius: 999px;
      font-size: 11px;
      font-weight: 850;
      white-space: nowrap;
    }
    .severity.critical { color: var(--critical); background: var(--critical-soft); }
    .severity.high { color: var(--red); background: var(--red-soft); }
    .severity.medium { color: var(--amber); background: var(--amber-soft); }
    .severity.low { color: var(--blue); background: var(--blue-soft); }
    .severity.info { color: var(--info); background: var(--info-soft); }
    .severity.large { min-width: 60px; padding: 6px 12px; font-size: 13px; }
    .issue-card .issue-head .severity.large { font-size: 14px; font-weight: 850; }
    .issue-list { display: grid; gap: 20px; }
    .issue-card {
      scroll-margin-top: 78px;
      overflow: hidden;
      border: 1px solid var(--line);
      border-top: 5px solid var(--blue);
      border-radius: var(--radius);
      background: var(--surface);
      box-shadow: var(--shadow);
    }
    .issue-card.critical { border-top-color: var(--critical); }
    .issue-card.high { border-top-color: var(--red); }
    .issue-card.medium { border-top-color: var(--amber); }
    .issue-card.info { border-top-color: var(--info); }
    .issue-head {
      display: flex;
      align-items: flex-start;
      justify-content: space-between;
      gap: 20px;
      padding: 22px 24px 18px;
    }
    .issue-number { display: flex; align-items: flex-start; gap: 14px; }
    .issue-number > span {
      display: grid;
      place-items: center;
      width: 42px; height: 38px;
      border-radius: 9px;
      background: var(--navy);
      color: white;
      font-weight: 850;
      flex: 0 0 auto;
    }
    .issue-number p { margin: 0; color: var(--muted); font-size: 12px; font-weight: 700; }
    .issue-number h3 { margin: 2px 0 0; font-size: 21px; line-height: 1.35; }
    .issue-meta {
      display: grid;
      grid-template-columns: 1.25fr 1.15fr .45fr 1.45fr .7fr;
      border-top: 1px solid var(--line);
      border-bottom: 1px solid var(--line);
      background: #f8f9fa;
    }
    .issue-meta div { min-width: 0; padding: 12px 24px; border-right: 1px solid var(--line); }
    .issue-meta div:last-child { border-right: 0; }
    .issue-meta span { display: block; color: var(--muted); font-size: 11px; }
    .issue-meta strong, .issue-meta code { display: block; margin-top: 2px; overflow-wrap: anywhere; }
    .issue-section { padding: 20px 24px 0; }
    .issue-section h4 {
      margin: 0 0 9px;
      color: var(--navy);
      font-size: 15px;
      letter-spacing: .01em;
    }
    .issue-section p { margin: 0; color: #394853; }
    .issue-section h5 { margin: 18px 0 8px; color: #41525f; font-size: 13px; }
    .description-impact { display: grid; grid-template-columns: 110px 1fr; gap: 8px 14px; margin: 0; }
    .description-impact dt { color: var(--muted); font-size: 12px; font-weight: 800; }
    .description-impact dd { margin: 0; color: #394853; }
    .api-trace { margin: 0; padding-left: 23px; }
    .api-trace li { margin: 7px 0; }
    .evidence-status, .empty { color: var(--muted) !important; }
    .runtime-grid { display: grid; grid-template-columns: repeat(2, minmax(0, 1fr)); gap: 12px; }
    .runtime-shot { margin: 0; overflow: hidden; border: 1px solid var(--line); border-radius: 10px; }
    .runtime-shot img { display: block; width: 100%; height: auto; }
    .runtime-shot figcaption { padding: 8px 10px; color: var(--muted); font-size: 11px; }
    .runtime-shot.unavailable { padding: 12px; background: var(--info-soft); }
    .cvss-panel { padding-bottom: 20px; border-top: 1px solid var(--line); background: #fafbfc; }
    .cvss-panel p + p { margin-top: 6px; }
    .section-note { margin-bottom: 12px !important; color: var(--muted) !important; font-size: 12px; }
    .code-grid { display: grid; gap: 12px; }
    .code-block {
      overflow: hidden;
      border: 1px solid #263d4b;
      border-radius: 10px;
      background: #101d25;
    }
    .code-head {
      display: flex;
      align-items: center;
      justify-content: space-between;
      gap: 15px;
      padding: 11px 14px;
      border-bottom: 1px solid #2a424f;
      background: #182a35;
    }
    .code-head > div { min-width: 0; }
    .code-head span { display: block; color: #8fa8b5; font-size: 10px; font-weight: 750; }
    .code-head strong { display: block; color: #ecf5f7; font-size: 12px; }
    .code-head code { color: #9ec6d6; text-align: right; }
    pre { margin: 0; padding: 10px 0; overflow-x: auto; color: #d8e5e8; font: 12px/1.65 "SFMono-Regular", Consolas, monospace; }
    .code-line { display: grid; grid-template-columns: 52px minmax(max-content, 1fr); min-width: max-content; padding-right: 16px; }
    .code-line i { padding: 0 13px 0 8px; color: #58717d; font-style: normal; text-align: right; user-select: none; }
    .code-line code { color: #d8e5e8; font: inherit; white-space: pre; }
    .code-line.focus { background: rgba(255,190,80,.14); box-shadow: inset 3px 0 0 #f0ad3d; }
    .code-line.focus i { color: #f0bd67; }
    .code-line.focus code { color: #fff4dc; }
    .code-block.unavailable { padding-bottom: 13px; background: #f8f9fa; border-color: var(--line); }
    .code-block.unavailable .code-head { border-color: var(--line); background: #eef1f3; }
    .code-block.unavailable .code-head span, .code-block.unavailable .code-head code { color: var(--muted); }
    .code-block.unavailable p { margin: 12px 14px 0; color: var(--muted); }
    .remediation { margin-top: 20px; padding: 18px 24px; border-top: 1px solid #bcdaca; background: var(--green-soft); }
    .remediation h4 { color: var(--green); }
    .back-link { display: block; padding: 11px 24px; color: var(--blue); font-size: 11px; text-align: right; text-decoration: none; }
    .back-link:hover { text-decoration: underline; }
    .method-note {
      margin-top: 18px;
      padding: 16px 18px;
      border: 1px solid #e5d2a9;
      border-radius: 10px;
      background: #fffaf0;
      color: #69532e;
      font-size: 12px;
    }
    .trace {
      display: grid;
      grid-template-columns: repeat(3, 1fr);
      gap: 1px;
      overflow: hidden;
      margin-top: 14px;
      border: 1px solid var(--line);
      border-radius: 12px;
      background: var(--line);
    }
    .trace div { min-width: 0; padding: 14px; background: var(--surface); }
    .trace span { display: block; color: var(--muted); font-size: 10px; }
    .trace code, .trace strong { display: block; margin-top: 3px; overflow-wrap: anywhere; }
    footer { padding: 28px 0 46px; color: var(--muted); font-size: 12px; text-align: center; }
    [hidden] { display: none !important; }
    @media (max-width: 980px) {
      .cover-grid, .scope-grid { grid-template-columns: 1fr; }
      .metrics { grid-template-columns: repeat(2, 1fr); }
      .issue-meta { grid-template-columns: repeat(2, minmax(0, 1fr)); }
      .runtime-grid { grid-template-columns: 1fr; }
    }
    @media (max-width: 680px) {
      .shell { width: min(100% - 24px, 1260px); }
      .cover { padding: 52px 0; }
      .metrics, .scope-list, .info-list, .trace, .description-impact { grid-template-columns: 1fr; }
      .toolbar { grid-template-columns: 1fr; }
      .issue-head { flex-direction: column; }
      .issue-meta { grid-template-columns: 1fr; }
      .issue-meta div { border-right: 0; border-bottom: 1px solid var(--line); }
      .issue-meta div:last-child { border-bottom: 0; }
      .code-head { align-items: flex-start; flex-direction: column; }
      .code-head code { text-align: left; }
      .nav-links a:nth-child(n+4) { display: none; }
    }
    @media print {
      :root { --paper: #fff; --shadow: none; }
      body { font-size: 11px; }
      .nav, .toolbar, .back-link { display: none !important; }
      .cover { min-height: auto; padding: 34px 0; print-color-adjust: exact; -webkit-print-color-adjust: exact; }
      .shell { width: 100%; max-width: none; }
      main { padding: 20px 0; }
      .section { margin-top: 30px; }
      .issue-card { break-before: page; break-inside: avoid; box-shadow: none; }
      .code-block { print-color-adjust: exact; -webkit-print-color-adjust: exact; }
      .table-wrap, .scope-panel, .info-panel, .metric { box-shadow: none; }
    }
  </style>
</head>
<body>
  <header class="cover">
    <div class="shell cover-grid">
      <div>
        <p class="kicker">ANDROID APPLICATION SECURITY ASSESSMENT</p>
        <h1>业务 APK<br>安全测试报告</h1>
        <p class="cover-summary">面向研发整改的安全问题清单，逐项给出 OWASP 映射、影响、证据、步骤级修复指南与 CVSS Score。</p>
      </div>
      <aside class="artifact">
        <span>测试对象</span>
        <h2>{{APK_NAME}}</h2>
        <dl>
          <dt>扫描 ID</dt><dd><code>{{SCAN_ID}}</code></dd>
          <dt>配置</dt><dd>{{PROFILE}}</dd>
          <dt>时间</dt><dd>{{STARTED_AT}}</dd>
          <dt>SHA-256</dt><dd><code title="{{SHA256}}">{{SHA256_SHORT}}</code></dd>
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
        <p>风险数量用于安排整改优先级；风险等级保留 高危 / 中危 / 低危 三级。</p>
      </div>
      <div class="summary-copy">
        <p>经过本次业务 APK 静态安全测试，11 个安全域的目录矩阵形成 <strong>{{RESOLVED_COUNT}} / {{ITEM_COUNT}} 项目录结论</strong>，识别 <strong>{{TOTAL_COUNT}} 项安全问题</strong>。其中<strong>🔴 高危 {{HIGH_COUNT}} 项、🟠 中危 {{MEDIUM_COUNT}} 项、🔵 低危 {{LOW_COUNT}} 项</strong>。</p>
      </div>
      <div class="metrics">
        <article class="metric"><span>安全问题总数</span><strong>{{TOTAL_COUNT}}</strong><small>按风险等级排列</small></article>
        <article class="metric high"><span>高风险</span><strong>{{HIGH_COUNT}}</strong><small>🔴 优先修复与复核</small></article>
        <article class="metric medium"><span>中风险</span><strong>{{MEDIUM_COUNT}}</strong><small>🟠 纳入近期整改</small></article>
        <article class="metric low"><span>低风险</span><strong>{{LOW_COUNT}}</strong><small>🔵 结合业务计划处理</small></article>
      </div>
      <div class="risk-bar" aria-label="风险分布">
        <span class="high"></span><span class="medium"></span><span class="low"></span>
      </div>

      <div class="scope-grid">
        <article class="scope-panel">
          <h3>扫描覆盖范围 · {{LAYER_COUNT}} 个安全域</h3>
          <ul class="scope-list">{{SCOPE_ITEMS}}</ul>
        </article>
        <article class="info-panel">
          <h3>分析对象规模</h3>
          <div class="info-list">
            <div><span>APK 大小</span><strong>{{APK_SIZE}}</strong></div>
            <div><span>DEX 数量</span><strong>{{DEX_COUNT}}</strong></div>
            <div><span>方法 ID</span><strong>{{METHOD_COUNT}}</strong></div>
            <div><span>Native 库</span><strong>{{NATIVE_COUNT}}</strong></div>
            <div><span>目录解析</span><strong>{{RESOLVED_COUNT}} / {{ITEM_COUNT}}</strong></div>
            <div><span>污点证据</span><strong>{{TAINT_CONFIRMED_COUNT}} 条路径 / {{TAINT_CANDIDATE_COUNT}} 个候选 / {{TAINT_REQUIRED_COUNT}} 个要求项</strong></div>
            <div><span>证据契约</span><strong>{{EVIDENCE_CONTRACT_STATE}}</strong></div>
            <div><span>代码证据</span><strong>{{SOURCE_STATE}}</strong></div>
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
          <option value="critical">严重（{{CRITICAL_COUNT}}）</option>
          <option value="high">高危（{{HIGH_COUNT}}）</option>
          <option value="medium">中危（{{MEDIUM_COUNT}}）</option>
          <option value="low">低危（{{LOW_COUNT}}）</option>
          <option value="info">信息（{{INFO_COUNT}}）</option>
        </select>
      </div>
      <p class="result-count" id="list-count">显示 {{TOTAL_COUNT}} / {{TOTAL_COUNT}} 项</p>
      <div class="table-wrap">
        <table>
          <thead><tr><th>序号</th><th>严重性</th><th>安全问题</th><th>问题类型</th><th>扫描命中位置</th></tr></thead>
          <tbody>{{ISSUE_ROWS}}</tbody>
        </table>
      </div>
    </section>

    <section class="section" id="details">
      <div class="section-title">
        <h2>漏洞详情</h2>
        <p>以下问题按五级严重性排列。每项均提供 Finding ID、OWASP Mobile Top 10、Description + Impact、Evidence、步骤级 Remediation 与 CVSS Score。</p>
      </div>
      <p class="result-count" id="detail-count">显示 {{TOTAL_COUNT}} / {{TOTAL_COUNT}} 项</p>
      <div class="issue-list">{{ISSUE_DETAILS}}</div>
    </section>

    <section class="section" id="traceability">
      <div class="section-title">
        <h2>报告信息</h2>
        <p>报告为离线自包含 HTML，反编译代码片段已嵌入，可直接发送给研发团队。</p>
      </div>
      <div class="trace">
        <div><span>APK SHA-256</span><code>{{SHA256}}</code></div>
        <div><span>证据包</span><code>{{BUNDLE_PATH}}</code></div>
        <div><span>代码片段缺失问题数</span><strong>{{MISSING_CODE}}</strong></div>
      </div>
      <div class="method-note">
        <strong>结论使用说明：</strong>目录覆盖、规则执行、污点分析完成和路径确认是四个不同口径。
        LLM 结论属于语义复核或 gap 线索，不计为机器污点路径；在关闭问题前，应结合真实业务入口、调用关系、运行时权限和输入可控性完成复核。CVSS 表示技术严重性，不单独等同于业务风险。
      </div>
    </section>
  </main>

  <footer class="shell">AMPKIT · Spec-019 全量验证 · 业务 APK 安全测试报告</footer>

  <script>
    (() => {
      const search = document.getElementById("issue-search");
      const severity = document.getElementById("severity-filter");
      const rows = Array.from(document.querySelectorAll("#issue-list tbody tr"));
      const cards = Array.from(document.querySelectorAll(".issue-card"));
      const listCount = document.getElementById("list-count");
      const detailCount = document.getElementById("detail-count");

      function filterIssues() {
        const query = (search.value || "").trim().toLowerCase();
        const level = severity.value;
        let visibleRows = 0;
        rows.forEach(row => {
          const show = (!query || row.dataset.search.includes(query))
            && (!level || row.dataset.severity === level);
          row.hidden = !show;
          if (show) visibleRows += 1;
        });
        let visibleCards = 0;
        cards.forEach(card => {
          const show = (!query || card.dataset.search.includes(query))
            && (!level || card.dataset.severity === level);
          card.hidden = !show;
          if (show) visibleCards += 1;
        });
        listCount.textContent = `显示 ${visibleRows} / ${rows.length} 项`;
        detailCount.textContent = `显示 ${visibleCards} / ${cards.length} 项`;
      }

      search.addEventListener("input", filterIssues);
      severity.addEventListener("change", filterIssues);
    })();
  </script>
</body>
</html>
"""
    for key, value in replacements.items():
        document = document.replace("{{" + key + "}}", str(value))
    unresolved = re.findall(r"\{\{[A-Z_]+\}\}", document)
    if unresolved:
        raise ValueError(f"unresolved template tokens: {sorted(set(unresolved))}")
    output.parent.mkdir(parents=True, exist_ok=True)
    output.write_text(document, encoding="utf-8")


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("bundle", type=Path, help="Evidence bundle directory")
    parser.add_argument("--output", "-o", type=Path, required=True, help="Output HTML path")
    parser.add_argument(
        "--sources",
        type=Path,
        help="Optional JADX sources directory; auto-discovered from run.json when omitted",
    )
    return parser.parse_args()


def main() -> int:
    args = parse_args()
    bundle = args.bundle.expanduser().resolve()
    output = args.output.expanduser().resolve()
    source_root = args.sources.expanduser().resolve() if args.sources else None
    required = ("run.json", "findings.json", "detection-matrix.json")
    missing = [name for name in required if not (bundle / name).is_file()]
    if missing:
        raise SystemExit(f"missing bundle file(s): {', '.join(missing)}")
    if source_root is not None and not source_root.is_dir():
        raise SystemExit(f"JADX sources directory does not exist: {source_root}")
    render_report(bundle, output, source_root)
    print(output)
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
