"""Shared per-finding report fields for Markdown, HTML, and JSON outputs.

The scanner's finding envelope intentionally stores analysis evidence without
forcing presentation concerns into individual engines.  This module derives a
stable, auditable report view from that envelope so every human-readable report
uses the same severity, OWASP mapping, impact, remediation, and CVSS metadata.
"""
from __future__ import annotations

import math
import re
from typing import Any

# Jimple method signature: <com.example.A: void onCreate(android.os.Bundle)>
_SOOT_METHOD_SIG = re.compile(r"<([^:>]+):\s+(.+?)\s+([\w$<>]+)\(([^)]*)\)>")


OWASP_MOBILE_TOP_10_VERSION = "2024"
OWASP_MOBILE_TOP_10 = {
    "M1": "Improper Credential Usage",
    "M2": "Inadequate Supply Chain Security",
    "M3": "Insecure Authentication/Authorization",
    "M4": "Insufficient Input/Output Validation",
    "M5": "Insecure Communication",
    "M6": "Inadequate Privacy Controls",
    "M7": "Insufficient Binary Protections",
    "M8": "Security Misconfiguration",
    "M9": "Insecure Data Storage",
    "M10": "Insufficient Cryptography",
}

SCENARIO_OWASP = {
    "android.deeplink-webview": ["M4", "M8"],
    "android.intent-redirect": ["M3", "M4"],
    "android.code-security": ["M1", "M4", "M6", "M9", "M10"],
    "android.config-risk": ["M5", "M8"],
    "android.provider-risk": ["M3", "M4"],
    "android.permission-risk": ["M3", "M8"],
    "android.manifest-attack": ["M3", "M8"],
    "android.implicit-intent": ["M4", "M6"],
    "android.pending-intent": ["M3", "M4"],
    "android.intent-parse-uri": ["M4"],
    "android.sticky-broadcast": ["M6", "M8"],
    "android.provider-sql": ["M3", "M4"],
    "android.provider-path-traversal": ["M3", "M4"],
    "android.provider-call-abuse": ["M3", "M4"],
    "android.provider-grant-uri": ["M3", "M6"],
    "android.webview-risk": ["M4", "M8"],
    "android.crypto-risk": ["M10"],
    "android.network-risk": ["M5"],
    "android.storage-risk": ["M9"],
    "android.injection-command": ["M4"],
    "android.injection-reflection": ["M4"],
    "android.injection-deserialization": ["M4"],
    "android.injection-xxe": ["M4"],
    "android.injection-zipslip": ["M4"],
    "android.runtime-protection": ["M7"],
    "android.sdk-risk": ["M2"],
    "android.privacy-risk": ["M6"],
}

SCENARIO_DESCRIPTION = {
    "android.deeplink-webview": (
        "外部 DeepLink 数据可能进入 WebView 加载流程，且未能证明存在完整的 scheme、"
        "host 与路径白名单约束。攻击者可构造链接诱导应用加载非预期页面。"
    ),
    "android.intent-redirect": (
        "外部可控 Intent 可能被应用再次转发，目标包名或组件未被可靠固定，"
        "从而启动非预期组件或绕过原有入口限制。"
    ),
    "android.provider-risk": (
        "导出的 Content Provider 接收外部参数并进入数据访问逻辑。若权限、调用方校验或"
        "参数化查询不足，可能造成越权访问或注入。"
    ),
    "android.implicit-intent": (
        "敏感数据通过未限定包名或组件的隐式 Intent 发送，其他应用可能注册匹配组件并"
        "截获数据或伪造响应。"
    ),
    "android.pending-intent": (
        "PendingIntent 使用可变、空或隐式 Intent。获得该对象的外部应用可能补充或篡改"
        "Intent 字段，并以当前应用身份执行操作。"
    ),
    "android.intent-parse-uri": (
        "应用从可控字符串恢复完整 Intent，且未能证明已清除 component、selector、flags "
        "等危险字段。"
    ),
    "android.provider-path-traversal": (
        "外部 URI 或文件名参与本地路径构造，未能证明存在 canonical path 边界校验。"
    ),
    "android.provider-call-abuse": (
        "Content Provider 暴露 call() 分发逻辑，方法名、参数或调用方未被严格约束。"
    ),
    "android.provider-grant-uri": (
        "应用向外部组件授予 URI 访问权限，目标、URI 范围、模式或有效期可能超出业务需要。"
    ),
    "android.injection-command": (
        "外部可控数据可能进入 Runtime.exec 或 ProcessBuilder 等命令执行点，"
        "未能证明存在参数白名单和结构化传参。"
    ),
    "android.injection-reflection": (
        "可控类名、方法名或参数可能进入反射调用，未能证明存在固定映射或允许列表。"
    ),
    "android.injection-deserialization": (
        "应用对潜在不可信数据执行对象反序列化，恶意对象图可能触发危险回调或资源消耗。"
    ),
    "android.injection-xxe": (
        "XML 解析器处理外部输入时未能证明已关闭外部实体与 DTD。"
    ),
    "android.injection-zipslip": (
        "压缩条目名称参与目标路径构造，未能证明解压路径始终位于目标目录内。"
    ),
    "android.webview-risk": (
        "WebView 配置中存在已知不安全选项（文件访问、通用访问、混合内容或 URL 校验绕过），"
        "攻击者可能利用 WebView 加载恶意内容或读取本地数据。"
    ),
    "android.config-risk": (
        "应用配置中存在安全隐患，如 SSL 校验绕过、JavaScript 注入入口或明文通信配置，"
        "可能降低应用整体安全防护等级。"
    ),
    "android.code-security": (
        "源代码中存在安全编码问题，如硬编码密钥、敏感数据日志或不安全的 API 使用模式，"
        "攻击者可通过逆向 APK 提取关键信息。"
    ),
    "android.crypto-risk": (
        "密码学实现存在缺陷，包括弱算法、硬编码密钥/IV、不安全随机数或弱密钥派生，"
        "加密保护可被暴力破解或侧信道攻击绕过。"
    ),
    "android.network-risk": (
        "网络通信层存在安全隐患，如证书校验缺失、主机名验证绕过或明文传输，"
        "中间人可窃听或篡改通信内容。"
    ),
    "android.storage-risk": (
        "敏感数据以不安全方式持久化，如全局可读写模式、外部存储明文写入或数据库硬编码密码，"
        "设备上的其他应用或攻击者可能读取这些数据。"
    ),
    "android.runtime-protection": (
        "应用缺少足够的运行时保护措施，如 root 检测、调试检测或截屏防护，"
        "可能提高逆向工程、动态调试或数据窃取的成功率。"
    ),
    "android.sdk-risk": (
        "集成的第三方 SDK 存在已知漏洞、过度数据采集或供应链风险，"
        "可能引入安全隐患或合规问题。"
    ),
}

SCENARIO_IMPACT = {
    "android.deeplink-webview": "加载非预期 URL，导致钓鱼、脚本执行或敏感数据暴露。",
    "android.intent-redirect": "启动非预期组件，或绕过组件入口的权限与业务校验。",
    "android.provider-risk": "越权读取或修改数据，并可能触发 SQL 注入。",
    "android.implicit-intent": "敏感 Intent 数据被其他应用截获或篡改。",
    "android.pending-intent": "Intent 被篡改并以受影响应用身份执行。",
    "android.intent-parse-uri": "加载任意组件或执行非预期 Intent。",
    "android.provider-path-traversal": "读取或覆盖授权目录之外的文件。",
    "android.provider-call-abuse": "未授权调用 Provider 暴露的内部能力。",
    "android.provider-grant-uri": "敏感文件或数据被过度授权。",
    "android.injection-command": "执行攻击者控制的系统命令。",
    "android.injection-reflection": "加载任意类或调用非预期方法。",
    "android.injection-deserialization": "构造危险对象并触发非预期代码路径。",
    "android.injection-xxe": "读取本地文件、访问内网资源或造成拒绝服务。",
    "android.injection-zipslip": "向目标目录之外写入或覆盖文件。",
    "android.crypto-risk": "加密保护可被绕过，导致数据被解密或伪造。",
    "android.network-risk": "网络通信被窃听或篡改。",
    "android.storage-risk": "设备上的敏感数据被其他主体读取或修改。",
    "android.runtime-protection": "提高逆向、调试、截屏或运行环境绕过的成功率。",
    "android.sdk-risk": "第三方组件引入已知漏洞、数据采集或供应链风险。",
    "android.privacy-risk": "个人信息被超范围采集、使用或披露。",
}

# CVSS v3.1 is used here because the existing report taxonomy and downstream
# consumers use the v3.x qualitative scale.  Every score is accompanied by the
# exact vector, so a future v4.0 migration can be performed without ambiguity.
DEFAULT_CVSS_VECTORS = {
    "android.deeplink-webview": "CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N",
    "android.intent-redirect": "CVSS:3.1/AV:L/AC:L/PR:N/UI:R/S:U/C:L/I:H/A:L",
    "android.provider-risk": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L",
    "android.permission-risk": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L",
    "android.manifest-attack": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:L/I:L/A:L",
    "android.implicit-intent": "CVSS:3.1/AV:L/AC:L/PR:N/UI:R/S:U/C:H/I:L/A:N",
    "android.pending-intent": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:L/I:H/A:L",
    "android.intent-parse-uri": "CVSS:3.1/AV:L/AC:L/PR:N/UI:R/S:U/C:L/I:H/A:L",
    "android.sticky-broadcast": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:L/A:N",
    "android.provider-sql": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L",
    "android.provider-path-traversal": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L",
    "android.provider-call-abuse": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:L/I:H/A:L",
    "android.provider-grant-uri": "CVSS:3.1/AV:L/AC:L/PR:N/UI:R/S:U/C:H/I:L/A:N",
    "android.webview-risk": "CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N",
    "android.crypto-risk": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N",
    "android.network-risk": "CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N",
    "android.storage-risk": "CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:L/A:N",
    "android.injection-command": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H",
    "android.injection-reflection": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H",
    "android.injection-deserialization": "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H",
    "android.injection-xxe": "CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:H/I:N/A:H",
    "android.injection-zipslip": "CVSS:3.1/AV:L/AC:L/PR:N/UI:R/S:U/C:H/I:H/A:H",
    "android.runtime-protection": "CVSS:3.1/AV:L/AC:H/PR:L/UI:N/S:U/C:L/I:L/A:N",
    "android.sdk-risk": "CVSS:3.1/AV:L/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:L",
    "android.privacy-risk": "CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N",
}


def _normalized_anchor(anchor: Any) -> dict[str, Any]:
    if not isinstance(anchor, dict):
        return {}
    display = anchor.get("display")
    if isinstance(display, dict):
        return display
    # When display is None/missing, the anchor dict itself may be the
    # parent container (e.g. finding["source"] with keys method_signature,
    # engine_anchor, display=None).  Try to construct a usable display
    # from the method_signature so code_locations_for() can still produce
    # a file-level anchor.
    method_sig = anchor.get("method_signature")
    if method_sig and isinstance(method_sig, str):
        sig_match = _SOOT_METHOD_SIG.search(method_sig)
        if sig_match:
            class_name = sig_match.group(1)
            relative = class_name.replace(".", "/") + ".java"
            return {
                "path": relative,
                "line": anchor.get("line"),
                "method_signature": method_sig,
                "precision": "signature_only",
            }
    return anchor


def _rule_ids(finding: dict[str, Any]) -> set[str]:
    result: set[str] = set()
    for key in ("location", "source", "sink"):
        anchor = _normalized_anchor(finding.get(key))
        rule_id = anchor.get("rule_id")
        if rule_id:
            result.add(str(rule_id))
    return result


def match_detection_item(
    finding: dict[str, Any], matrix_items: list[dict[str, Any]] | None
) -> dict[str, Any] | None:
    rules = _rule_ids(finding)
    if not rules:
        return None
    matches = [
        item
        for item in matrix_items or []
        if rules.intersection(str(rule) for rule in item.get("matched_rule_ids") or [])
    ]
    if not matches:
        return None
    rank = {"CRITICAL": 4, "HIGH": 3, "MEDIUM": 2, "LOW": 1, "INFO": 0}
    return max(matches, key=lambda item: rank.get(str(item.get("severity", "")).upper(), -1))


def _keyword_profile(title: str) -> tuple[list[str] | None, str | None]:
    lowered = title.lower()
    profiles = [
        (("凭证", "credential", "password", "token"), ["M1", "M9"], "CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N"),
        (("硬编码密钥", "hardcoded key", "rsa key"), ["M1", "M10"], "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N"),
        (("日志", "log"), ["M6"], "CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N"),
        (("sql",), ["M4"], "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L"),
        (("ssl", "trustmanager", "hostnameverifier", "http"), ["M5"], "CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N"),
        (("javascript", "webview", "file access", "mixed content"), ["M4", "M8"], "CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N"),
        (("ecb", "加密", "随机数", "iv", "密钥派生", "弱算法"), ["M10"], "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N"),
        (("外部存储", "world_readable", "world_writable", "数据库"), ["M9"], "CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:L/A:N"),
        (("debug", "root", "模拟器", "截屏", "biometric"), ["M7"], "CVSS:3.1/AV:L/AC:H/PR:L/UI:N/S:U/C:L/I:L/A:N"),
        (("sdk", "第三方"), ["M2"], "CVSS:3.1/AV:L/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:L"),
        (("隐私", "联系人", "位置", "短信", "指纹"), ["M6"], "CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N"),
        (("allowbackup", "task", "permission", "exported", "导出组件"), ["M3", "M8"], "CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L"),
    ]
    for keywords, owasp_ids, vector in profiles:
        if any(keyword.lower() in lowered for keyword in keywords):
            return owasp_ids, vector
    return None, None


def owasp_mapping_for(finding: dict[str, Any]) -> list[dict[str, str]]:
    title = str(finding.get("title") or "")
    keyword_ids, _ = _keyword_profile(title)
    ids = keyword_ids or SCENARIO_OWASP.get(
        str(finding.get("scenario_id") or ""), ["M4"]
    )
    return [
        {
            "version": OWASP_MOBILE_TOP_10_VERSION,
            "id": item_id,
            "name": OWASP_MOBILE_TOP_10[item_id],
        }
        for item_id in ids
    ]


def description_for(finding: dict[str, Any]) -> str:
    explicit = finding.get("description")
    if explicit:
        return str(explicit)
    title = str(finding.get("title") or "未命名安全问题")
    lowered = title.lower()
    if "日志" in title or "log" in lowered:
        return (
            "代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，"
            "日志读取方、调试工具或日志采集 SDK 可能获得这些内容。"
        )
    if "明文凭证" in title or "credential" in lowered:
        return "凭证或令牌通过普通本地存储持久化，未能证明存在加密与访问控制保护。"
    if "sql" in lowered:
        return "SQL 语句或查询结构由字符串拼接构造，可控参数可能改变查询语义。"
    if "硬编码密钥" in title or "hardcoded key" in lowered:
        return "加密或鉴权密钥直接存在于客户端代码中，任何获得 APK 的人员均可提取。"
    if "弱加密" in title or "des" in lowered or "rc4" in lowered or "ecb" in lowered:
        return (
            "代码使用了已知不安全的加密算法或模式（DES、RC4、ECB 等）。"
            "这些算法的密钥空间或分组模式无法抵抗现代暴力破解或统计分析。"
        )
    if "ssl" in lowered or "trustmanager" in lowered or "hostnameverifier" in lowered:
        return "证书或主机名校验被绕过，应用可能接受攻击者控制的 TLS 连接。"
    if "忽略 ssl" in title or "onreceivedsslerror" in lowered:
        return (
            "WebView 的 onReceivedSslError 处理中调用了 proceed()，"
            "导致证书校验失败时仍继续加载页面，中间人可借此注入内容或窃取数据。"
        )
    if "允许文件访问" in title and "通用" not in title:
        return (
            "WebView 启用了 setAllowFileAccess(true)，允许通过 file:// URL "
            "读取应用私有目录下的本地文件。若 WebView 加载的页面来源不可信，"
            "攻击者可利用该能力读取 SharedPreferences、数据库或缓存文件。"
        )
    if "通用访问" in title or "universalaccess" in lowered:
        return (
            "WebView 启用了 setAllowUniversalAccessFromFileURLs(true)，"
            "允许 file:// 页面通过 XMLHttpRequest 或 fetch 跨域访问任意来源的内容，"
            "等同于在本地文件上下文中完全关闭同源策略。"
        )
    if "混合内容" in title or "mixedcontent" in lowered:
        return (
            "WebView 未设置 MIXED_CONTENT_NEVER_ALLOW，HTTPS 页面可能加载 HTTP 资源。"
            "中间人可篡改 HTTP 子资源内容，破坏 HTTPS 页面的完整性。"
        )
    if "url 校验" in title or "contains" in title or "indexof" in title:
        return (
            "URL 校验逻辑使用了 contains() 或 indexOf() 等子串匹配方法，"
            "攻击者可构造包含合法域名的恶意 URL（如 evil.com/legit.com）绕过校验。"
            "应使用 equals() 或 URL parser 精确比较 host。"
        )
    if "生物识别" in title or "biometric" in lowered or "设备凭证" in title:
        return (
            "生物识别认证启用了设备凭证回退（setDeviceCredentialAllowed），"
            "允许用户通过 PIN/图案/密码替代指纹或面容验证。"
            "在安全敏感场景中，这可能降低认证强度。"
        )
    if "http" in lowered:
        return "应用使用明文 HTTP 通信，传输数据缺少机密性与完整性保护。"
    # Fallback: include file location so the description is app-specific
    loc = finding.get("location") or {}
    loc_file = loc.get("file")
    scenario_desc = SCENARIO_DESCRIPTION.get(
        str(finding.get("scenario_id") or ""), ""
    )
    if loc_file:
        return (
            f"在 `{loc_file}` 中发现与「{title}」一致的安全风险模式。"
            + (scenario_desc and f" {scenario_desc}" or "")
            + " 需结合入口可达性、参数来源和访问控制确认利用条件。"
        )
    return (
        scenario_desc
        or f"静态分析在代码或配置中发现与「{title}」一致的安全风险模式，"
           "需结合入口可达性、参数来源和访问控制确认利用条件。"
    )


def impact_for(finding: dict[str, Any]) -> str:
    explicit = finding.get("impact")
    if explicit:
        return str(explicit)
    title = str(finding.get("title") or "")
    lowered = title.lower()
    if "日志" in title or "log" in lowered:
        return "敏感信息进入日志，并被调试、采集或读取。"
    if "凭证" in title or "credential" in lowered:
        return "本地凭证泄露，进而导致账号或会话被接管。"
    if "sql" in lowered:
        return "查询语义被篡改，造成越权读取、数据修改或服务异常。"
    if "密钥" in title or "crypto" in lowered or "ecb" in lowered or "弱加密" in title:
        return "客户端密钥或加密保护被绕过，数据可能被解密或伪造。"
    if "ssl" in lowered or "http" in lowered:
        return "通信内容被中间人窃听或篡改。"
    if "文件访问" in title or "通用访问" in title:
        return "WebView 加载的页面可读取应用私有数据，造成信息泄露或跨域攻击。"
    if "混合内容" in title:
        return "HTTPS 页面的完整性被破坏，中间人可注入脚本或篡改子资源。"
    if "url 校验" in title or "contains" in title:
        return "恶意 URL 通过校验，加载攻击者控制的页面或触发非预期行为。"
    if "生物识别" in title or "设备凭证" in title:
        return "弱认证方式替代生物识别，可能降低身份验证的安全强度。"
    return SCENARIO_IMPACT.get(
        str(finding.get("scenario_id") or ""), "触发非预期安全敏感操作。"
    )


def _short_method_name(method_signature: str | None) -> str | None:
    """Extract a short method name like 'Class.method()' from a Jimple signature.

    <com.example.A: void onCreate(android.os.Bundle)> → A.onCreate()
    Returns None if the signature cannot be parsed.
    """
    if not method_signature:
        return None
    match = _SOOT_METHOD_SIG.search(method_signature)
    if not match:
        return None
    class_name = match.group(1).rsplit(".", 1)[-1] if "." in match.group(1) else match.group(1)
    method_name = match.group(3)
    return f"{class_name}.{method_name}()"


def _finding_specific_context(finding: dict[str, Any]) -> list[str]:
    """Generate finding-specific context lines for remediation.

    These lines describe the concrete source method, sink API, and guard
    status, making the remediation immediately actionable rather than
    generic scenario-level advice.

    Returns a list of 0-3 context strings, or empty list if insufficient
    data is available (graceful degradation).
    """
    context: list[str] = []

    # ── Source method context ──
    source = finding.get("source") or {}
    source_display = _normalized_anchor(source)
    source_short = _short_method_name(
        source.get("method_signature")
        or source_display.get("method_signature")
    )
    if source_short:
        entry = finding.get("entry") or {}
        entry_hint = ""
        if entry.get("component_exported"):
            entry_hint = "（入口组件已导出）"
        elif entry.get("exported_browsable"):
            entry_hint = "（DeepLink 入口可浏览）"
        context.append(f"受影响方法：`{source_short}`{entry_hint}")

    # ── Sink API context ──
    sink = finding.get("sink") or {}
    sink_display = _normalized_anchor(sink)
    sink_short = _short_method_name(
        sink.get("method_signature")
        or sink_display.get("method_signature")
    )
    if sink_short:
        context.append(f"危险 API：`{sink_short}`")

    # ── Guard context ──
    guard = finding.get("guard") or {}
    guard_status = guard.get("status") or ""
    _GUARD_CONTEXT = {
        "not_seen": "当前未检测到防护逻辑，需在数据入口或传播路径添加校验",
        "seen_not_proven": "存在类似防护代码但未证明有效，需确认防护是否覆盖所有路径",
        "heuristic": "启发式检测到防护逻辑但未形式化验证",
        "proven": "已证明存在有效防护（Guard 已验证），该路径已被抑制",
        "not_evaluated": "防护状态未评估，需人工确认",
    }
    guard_text = _GUARD_CONTEXT.get(guard_status)
    if guard_text:
        context.append(f"防护状态：{guard_text}")

    return context


def remediation_steps_for(finding: dict[str, Any]) -> list[str]:
    explicit = finding.get("remediation_steps")
    if isinstance(explicit, list):
        steps = [str(step).strip() for step in explicit if str(step).strip()]
        if steps:
            return steps

    remediation = str(finding.get("remediation") or "").strip()
    steps = [
        part.strip(" 。；")
        for part in re.split(r"[；;\n]+|(?<=。)", remediation)
        if part.strip(" 。；")
    ]
    scenario = str(finding.get("scenario_id") or "")
    title = str(finding.get("title") or "")
    kind = str(finding.get("kind") or "")
    evidence_level = str(finding.get("evidence_level") or "")
    verdict = str(finding.get("verdict") or "")

    # Generic umbrella placeholders — when scenario.remediation is a catch-all,
    # replace with a scenario-specific fallback that is more actionable.
    _GENERIC_PLACEHOLDERS = frozenset({
        "按具体风险类型整改。",
        "按具体配置风险类型整改。",
        "按具体 Manifest 攻击面风险整改。",
        "按具体 WebView 安全风险整改。",
        "按具体加密风险整改。",
        "按具体网络安全风险整改。",
        "按具体数据存储风险整改。",
        "按具体运行时保护缺失整改。",
        "按具体 SDK 风险整改。",
        "按具体隐私合规风险整改。",
    })
    if not steps or remediation in _GENERIC_PLACEHOLDERS:
        _GENERIC_BY_SCENARIO = {
            "android.code-security": "审查硬编码密钥、不安全算法和明文凭据；替换为 Android Keystore、现代加密和加密存储",
            "android.config-risk": "审查 SSL 绕过、明文通信和 WebView 安全配置；恢复证书校验并强制 HTTPS",
            "android.crypto-risk": "替换为经批准的现代算法、随机源、密钥长度和工作模式，并将密钥移出客户端代码",
            "android.network-risk": "恢复系统证书与主机名校验，移除信任全部证书逻辑，并强制使用 HTTPS",
            "android.storage-risk": "将敏感数据迁移到应用私有且加密的存储，并删除外部或全局可读写副本",
            "android.runtime-protection": "根据业务威胁模型增加调试、Root、截屏或生物识别降级保护",
            "android.sdk-risk": "确认 SDK 归属与版本，升级或移除高风险依赖，并复核其数据采集行为",
            "android.privacy-risk": "将数据采集收敛到最小必要范围，补充授权、告知、保存期限和删除机制",
            "android.webview-risk": "关闭非必要 WebView 能力，并对加载来源、文件访问和脚本桥接实施最小权限",
            "android.injection-command": "对所有命令输入进行白名单验证；避免使用 shell 命令执行",
            "android.injection-reflection": "对反射目标类名和方法名使用白名单验证",
            "android.injection-deserialization": "使用白名单验证反序列化类型；或使用 JSON 序列化替代",
            "android.injection-xxe": "禁用 XML 外部实体解析；设置 disallow-doctype-decl 特性",
            "android.injection-zipslip": "验证解压路径不包含路径遍历；使用 getCanonicalPath 检查",
            "android.injection-sql": "使用参数化查询替代字符串拼接；禁止外部输入拼接到 SQL",
            "android.manifest-attack": "修复 Manifest 中导出组件、自定义 permission 和网络安全配置的风险",
        }
        steps = [_GENERIC_BY_SCENARIO.get(
            scenario, f"按“{title}”对应的安全基线修改受影响代码或配置"
        )]

    # ── Differentiated prefix by evidence_level ──
    # The first step should tell the reader *what kind of evidence* they are
    # looking at, so they know how to interpret the rest of the steps.
    _PREFIX_BY_EVIDENCE = {
        "static_taint_path": "沿污点路径逐节点确认数据流入口、传播节点和出口",
        "callgraph_verified_llm": "确认 LLM 标注且经调用图验证的方法签名可达路径",
        "cha_reachable": "确认 CHA 调用图验证的 source→sink 可达路径",
        "llm_semantic_analysis": "确认 LLM 语义分析标注的风险方法及其调用上下文",
        "static_manifest": "确认 Manifest 中受影响组件及其导出状态",
        "static_incomplete": "工具链未完成完整分析，以下为基于现有证据的临时建议",
    }
    # static_heuristic and static_heuristic_no_taint_path* share a prefix
    if evidence_level.startswith("static_heuristic"):
        if kind in ("source", "sink"):
            prefix = f"确认 Semgrep 检测到的 {kind} 锚点是否构成真实风险路径"
        else:
            prefix = "确认 Semgrep 检测到的源/汇锚点是否构成真实风险路径"
    else:
        prefix = _PREFIX_BY_EVIDENCE.get(
            evidence_level, "确认报告中标注的风险位置和受影响业务路径"
        )

    # ── Differentiated verification suffix by verdict ──
    # Proven findings require Guard proof; info/not_seen need no verification;
    # needs_review just needs a rescan.
    _SUFFIX_BY_VERDICT: dict[str, list[str]] = {
        "proven": [
            "实现 Guard 并通过形式化验证器证明其有效（fail-closed）",
        ],
        "suppressed": [
            "确认 Guard 证明仍然有效；如 Guard 失效则提升为 proven",
        ],
        "needs_review": [
            "修复后重新构建 APK 并运行 AMPKIT 对应场景，确认 finding 消失",
        ],
        "inconclusive": [
            "修复工具链或提高受控资源后重扫；当前结果不能解释为安全",
        ],
        "info": [],
        "not_seen": [],
        "heuristic_only": [
            "修复后重扫验证；建议启用 IFDS 分析以获得更精确的判定",
        ],
        "actionable_static": [
            "修复后重新构建 APK 并运行 AMPKIT 对应场景，确认 finding 消失",
        ],
    }
    suffixes = _SUFFIX_BY_VERDICT.get(verdict, ["修复后重扫验证"])

    # ── Finding-specific context ──
    # Insert concrete source method, sink API, and guard status after the
    # prefix so the developer knows *what* to fix, not just *how* to verify.
    finding_context = _finding_specific_context(finding)

    result: list[str] = []
    seen_normalized: set[str] = set()
    for step in [prefix, *finding_context, *steps, *suffixes]:
        normalized = step.strip().rstrip("。")
        if normalized and normalized not in seen_normalized:
            seen_normalized.add(normalized)
            result.append(normalized + "。")
    return result


def _round_up_1(value: float) -> float:
    return math.ceil((value - 1e-10) * 10.0) / 10.0


def _cvss31_score(vector: str) -> float:
    metrics = dict(
        part.split(":", 1)
        for part in vector.split("/")[1:]
        if ":" in part
    )
    av = {"N": 0.85, "A": 0.62, "L": 0.55, "P": 0.20}[metrics["AV"]]
    ac = {"L": 0.77, "H": 0.44}[metrics["AC"]]
    scope = metrics["S"]
    pr = (
        {"N": 0.85, "L": 0.62, "H": 0.27}[metrics["PR"]]
        if scope == "U"
        else {"N": 0.85, "L": 0.68, "H": 0.50}[metrics["PR"]]
    )
    ui = {"N": 0.85, "R": 0.62}[metrics["UI"]]
    confidentiality = {"H": 0.56, "L": 0.22, "N": 0.0}[metrics["C"]]
    integrity = {"H": 0.56, "L": 0.22, "N": 0.0}[metrics["I"]]
    availability = {"H": 0.56, "L": 0.22, "N": 0.0}[metrics["A"]]
    impact_base = 1 - (
        (1 - confidentiality) * (1 - integrity) * (1 - availability)
    )
    impact = (
        6.42 * impact_base
        if scope == "U"
        else 7.52 * (impact_base - 0.029) - 3.25 * (impact_base - 0.02) ** 15
    )
    if impact <= 0:
        return 0.0
    exploitability = 8.22 * av * ac * pr * ui
    base = (
        min(impact + exploitability, 10.0)
        if scope == "U"
        else min(1.08 * (impact + exploitability), 10.0)
    )
    return _round_up_1(base)


def cvss_for(finding: dict[str, Any]) -> dict[str, Any]:
    verdict = str(finding.get("verdict") or "")
    if verdict in {"suppressed", "not_seen", "inconclusive", "info", "fact"}:
        return {
            "version": "3.1",
            "base_score": 0.0,
            "vector": None,
            "rating": "Info",
            "rationale": (
                "合规事实/信息项，CVSS Base Score 不适用。"
                if verdict in ("info", "fact")
                else "该记录不是已建立利用条件的漏洞，CVSS Base Score 不适用。"
            ),
        }
    title = str(finding.get("title") or "")
    _, keyword_vector = _keyword_profile(title)
    vector = keyword_vector or DEFAULT_CVSS_VECTORS.get(
        str(finding.get("scenario_id") or ""),
        "CVSS:3.1/AV:L/AC:H/PR:L/UI:R/S:U/C:L/I:L/A:N",
    )
    score = _cvss31_score(vector)
    rating = (
        "Critical"
        if score >= 9.0
        else "High"
        if score >= 7.0
        else "Medium"
        if score >= 4.0
        else "Low"
        if score > 0
        else "Info"
    )
    return {
        "version": "3.1",
        "base_score": score,
        "vector": vector,
        "rating": rating,
        "rationale": "基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。",
    }


def severity_for(
    finding: dict[str, Any], matrix_item: dict[str, Any] | None = None
) -> str:
    verdict = str(finding.get("verdict") or "")
    if verdict in {"suppressed", "not_seen", "inconclusive", "info", "fact"}:
        return "Info"
    raw = finding.get("severity")
    if not raw:
        llm = ((finding.get("extensions") or {}).get("llm_analysis") or {})
        raw = llm.get("severity")
    normalized = str(raw or "").strip().upper()
    if normalized in {"CRITICAL", "HIGH", "MEDIUM", "LOW", "INFO"}:
        return normalized.title()
    # Detection-matrix severities describe the worst-case taxonomy item and
    # can be broader than the concrete finding.  Per-finding severity follows
    # the scored CVSS vector so the label and numeric score do not contradict.
    return str(cvss_for(finding)["rating"])


def code_locations_for(finding: dict[str, Any]) -> list[dict[str, Any]]:
    result: list[dict[str, Any]] = []
    seen: set[tuple[str, Any]] = set()
    for label, value in (
        ("Source", finding.get("source")),
        ("Sink", finding.get("sink")),
        ("Primary", finding.get("location")),
    ):
        anchor = _normalized_anchor(value)
        path = anchor.get("file") or anchor.get("path")
        line = anchor.get("line")
        if not path or (str(path), line) in seen:
            continue
        seen.add((str(path), line))
        precision = anchor.get("precision", "statement")
        entry: dict[str, Any] = {
            "label": label,
            "file": str(path),
            "line": line,
            "method_signature": anchor.get("method_signature"),
        }
        if precision and precision != "statement":
            entry["precision"] = precision
        result.append(entry)
    # Intermediate taint path nodes — already mapped by source_mapper
    _SKIP_PRECISION = frozenset(("unmapped", "class_only", "class_not_found"))
    mapped = finding.get("taint_path_mapped") or []
    if len(mapped) > 2:
        for idx, node in enumerate(mapped):
            if idx == 0 or idx == len(mapped) - 1:
                continue  # source/sink already covered above
            precision = node.get("precision", "unmapped")
            if precision in _SKIP_PRECISION:
                continue
            path = node.get("source_file")
            line = node.get("line_number")
            if not path or line is None or (str(path), line) in seen:
                continue
            seen.add((str(path), line))
            approx = "" if precision == "statement" else ", approx"
            result.append(
                {
                    "label": f"Propagation ({idx + 1}{approx})",
                    "file": str(path),
                    "line": line,
                    "method_signature": node.get("method_signature"),
                    "precision": precision,
                }
            )
    return result


def api_trace_for(finding: dict[str, Any]) -> list[str]:
    trace: list[str] = []

    def append(value: Any) -> None:
        text = str(value or "").strip()
        if text and text not in trace:
            trace.append(text)

    entry = finding.get("entry") or {}
    append(entry.get("method"))
    source = finding.get("source") or {}
    source_display = _normalized_anchor(source)
    append(source_display.get("method_signature"))
    source_anchor = source.get("engine_anchor") if isinstance(source, dict) else None
    if isinstance(source_anchor, list):
        for item in source_anchor:
            append(item)
    else:
        append(source_anchor)
    for item in finding.get("taint_path") or []:
        append(item)
    sink = finding.get("sink") or {}
    append(sink.get("method_signature") if isinstance(sink, dict) else None)
    sink_anchor = sink.get("engine_anchor") if isinstance(sink, dict) else None
    if isinstance(sink_anchor, list):
        for item in sink_anchor:
            append(item)
    else:
        append(sink_anchor)
    # CHA reachability-confirmed signatures (BFS path hints)
    cha = finding.get("cha_reachability") or {}
    for src_sig in (cha.get("reachable_sources") or [])[:1]:
        append(src_sig)
    for snk_sig in (cha.get("reachable_sinks") or [])[:1]:
        append(snk_sig)
    for hint in (cha.get("path_hints") or [])[:3]:
        depth = hint.get("depth", "?")
        append(f"[BFS depth={depth}] {hint.get('source', '?')} → {hint.get('sink', '?')}")
    return trace


def runtime_screenshots_for(finding: dict[str, Any]) -> list[str]:
    values: list[Any] = []
    values.extend(finding.get("runtime_screenshots") or [])
    dynamic = ((finding.get("extensions") or {}).get("dynamic_evidence") or {})
    values.extend(dynamic.get("screenshots") or [])
    values.extend(
        ref
        for ref in finding.get("evidence_refs") or []
        if str(ref).lower().endswith((".png", ".jpg", ".jpeg", ".webp"))
    )
    result: list[str] = []
    for value in values:
        ref = value.get("path") if isinstance(value, dict) else value
        text = str(ref or "").strip()
        if text and text not in result:
            result.append(text)
    return result


def report_fields_for(
    finding: dict[str, Any], matrix_item: dict[str, Any] | None = None
) -> dict[str, Any]:
    cvss = cvss_for(finding)
    return {
        "finding_id": str(finding.get("finding_id") or "unknown"),
        "title": str(finding.get("title") or "未命名安全问题"),
        "severity": severity_for(finding, matrix_item),
        "owasp_mobile_top_10": owasp_mapping_for(finding),
        "description": description_for(finding),
        "impact": impact_for(finding),
        "evidence": {
            "code_locations": code_locations_for(finding),
            "api_trace": api_trace_for(finding),
            "runtime_screenshots": runtime_screenshots_for(finding),
        },
        "remediation_steps": remediation_steps_for(finding),
        "cvss": cvss,
    }


def enrich_findings_for_report(
    findings: list[dict[str, Any]],
    matrix_items: list[dict[str, Any]] | None = None,
) -> list[dict[str, Any]]:
    for finding in findings:
        matrix_item = match_detection_item(finding, matrix_items)
        finding["report"] = report_fields_for(finding, matrix_item)
    return findings
