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
    return display if isinstance(display, dict) else anchor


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
    if "ssl" in lowered or "trustmanager" in lowered or "hostnameverifier" in lowered:
        return "证书或主机名校验被绕过，应用可能接受攻击者控制的 TLS 连接。"
    if "http" in lowered:
        return "应用使用明文 HTTP 通信，传输数据缺少机密性与完整性保护。"
    return SCENARIO_DESCRIPTION.get(
        str(finding.get("scenario_id") or ""),
        f"静态分析在代码或配置中发现与“{title}”一致的安全风险模式，"
        "需结合入口可达性、参数来源和访问控制确认利用条件。",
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
    if "密钥" in title or "crypto" in lowered or "ecb" in lowered:
        return "客户端密钥或加密保护被绕过，数据可能被解密或伪造。"
    if "ssl" in lowered or "http" in lowered:
        return "通信内容被中间人窃听或篡改。"
    return SCENARIO_IMPACT.get(
        str(finding.get("scenario_id") or ""), "触发非预期安全敏感操作。"
    )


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
    if not steps or remediation in {"按具体风险类型整改。", "按具体配置风险类型整改。", "按具体 Manifest 攻击面风险整改。", "按具体 WebView 安全风险整改。", "按具体加密风险整改。", "按具体网络安全风险整改。", "按具体数据存储风险整改。", "按具体运行时保护缺失整改。", "按具体 SDK 风险整改。", "按具体隐私合规风险整改。"}:
        generic_by_scenario = {
            "android.crypto-risk": "替换为经批准的现代算法、随机源、密钥长度和工作模式，并将密钥移出客户端代码",
            "android.network-risk": "恢复系统证书与主机名校验，移除信任全部证书逻辑，并强制使用 HTTPS",
            "android.storage-risk": "将敏感数据迁移到应用私有且加密的存储，并删除外部或全局可读写副本",
            "android.runtime-protection": "根据业务威胁模型增加调试、Root、截屏或生物识别降级保护",
            "android.sdk-risk": "确认 SDK 归属与版本，升级或移除高风险依赖，并复核其数据采集行为",
            "android.privacy-risk": "将数据采集收敛到最小必要范围，补充授权、告知、保存期限和删除机制",
            "android.webview-risk": "关闭非必要 WebView 能力，并对加载来源、文件访问和脚本桥接实施最小权限",
        }
        steps = [generic_by_scenario.get(
            scenario, f"按“{title}”对应的安全基线修改受影响代码或配置"
        )]

    prefix = "确认报告中的代码锚点、攻击入口和受影响业务路径"
    verification = "新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed"
    rescan = "重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效"
    result: list[str] = []
    for step in [prefix, *steps, verification, rescan]:
        normalized = step.strip().rstrip("。")
        if normalized and normalized not in result:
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
        result.append(
            {
                "label": label,
                "file": str(path),
                "line": line,
                "method_signature": anchor.get("method_signature"),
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
