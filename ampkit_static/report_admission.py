"""Report admission — single source of truth for which findings enter a report.

Consolidates three product rules into one place so the Markdown report, the HTML
report, and (where applicable) the Flutter report cannot drift apart:

  1. **只保留高危/中危/低危** — severity gate. ``critical`` folds into ``高危``
     (standard Chinese three-tier security rating); ``info`` is excluded.
  2. **只保留强证据** — verdict gate. Only ``proven`` / ``suppressed`` /
     ``actionable_static`` carry evidence strong enough to report
     (强证据 + 短铁证, DEC-028's pattern-based exceptions included).
  3. **第三方 SDK 不进报告** — ownership gate. A finding whose code location
     falls under a known third-party package prefix is excluded, even when the
     evidence is otherwise irrefutable (归属优先 over crypto 铁证).

Labels are emitted in formal Chinese so no English verdict token (``not_seen``,
``needs_review``, ...) leaks into a Chinese report — this fixes the 中英文错位
where a header listed ``not_seen=...`` beside a Chinese ``高危``.

⚠️ Scope declaration (DEC-034 §6.6/§8.3): the severity gate and ownership gate
govern the **vulnerability-list chapter only**. The baseline compliance track's
37-item matrix is EXEMPT — matrix rows are annotated (ownership 标注), never
filtered, otherwise "3.3.2 判安全因为 DES 命中全被归属门吃掉" (the silent
error the requirement forbids). ``THIRD_PARTY_PREFIXES`` is imported
read-only by ``baseline/surfaces/smali_ownership.py`` for that annotation.
"""
from __future__ import annotations

from typing import Any

# ── Severity normalization (formal Chinese, three tiers) ──

# critical folds into 高危: the standard Chinese rating has 高危/中危/低危 and
# does not keep a separate "严重/Critical" tier.
SEVERITY_ZH: dict[str, str] = {
    "critical": "高危",
    "high": "高危",
    "medium": "中危",
    "low": "低危",
    "info": "信息",
}

# Severities admitted into a report (只保留高危/中危/低危).
REPORTED_SEVERITIES: tuple[str, ...] = ("高危", "中危", "低危")


def normalize_severity(severity: str | None) -> str:
    """Map an English severity token (Critical/High/Medium/Low/Info) to formal
    Chinese. Unknown values degrade to 信息 (excluded from report)."""
    key = str(severity or "").strip().lower()
    return SEVERITY_ZH.get(key, "信息")


# ── Verdict labels (formal Chinese) ──

VERDICT_ZH: dict[str, str] = {
    "proven": "已证实",
    "suppressed": "已抑制",
    "actionable_static": "可处置",
    "needs_review": "待复核",
    "heuristic_only": "仅启发式",
    "not_seen": "未发现",
    "inconclusive": "无法判定",
    "info": "信息",
    "fact": "事实",
    "not_applicable": "不适用",  # DEC-034：方法对该技术栈结构性失效（如 3.7.5 之于 Flutter）
}


def verdict_zh(verdict: str | None) -> str:
    """Formal Chinese label for a verdict; unknown values pass through."""
    raw = str(verdict or "")
    return VERDICT_ZH.get(raw, raw or "未知")


def safety_conclusion(verdict: str | None) -> str:
    """二值安全结论：只区分「安全」/「不安全」。

    - 安全     — guard 已证（suppressed），漏洞已被防护措施抑制；
    - 不安全   — 其余（proven / actionable_static），漏洞成立需修复。
    """
    return "安全" if str(verdict or "") == "suppressed" else "不安全"


# ── 结论口径（四档）──
# 每个 finding 最终落在四档之一。只有「确认」进入报告。
#   - 确认       — 确认存在，需修复（proven 污点路径 / actionable_static 短铁证）
#   - 安全       — 发现风险但防护已证有效（suppressed），不进报告
#   - 人工审查   — 未证实，需人工复核（needs_review/heuristic/调用图可达/LLM 语义）
#   - 不存在     — 无证据（not_seen/absence/inconclusive/info/fact）

CONFIRMED_VERDICTS: frozenset[str] = frozenset(
    {"proven", "actionable_static"}
)

CONCLUSION_TIER_ZH: dict[str, str] = {
    # 确认（进报告）
    "proven": "确认",
    "actionable_static": "确认",
    # 安全（不进报告）
    "suppressed": "安全",
    # 人工审查
    "needs_review": "人工审查",
    "heuristic_only": "人工审查",
    "callgraph_verified_llm": "人工审查",
    "cha_reachable": "人工审查",
    "llm_semantic_analysis": "人工审查",
    # 不存在
    "not_seen": "不存在",
    "inconclusive": "不存在",
    "info": "不存在",
    "fact": "不存在",
}


def conclusion_tier_zh(verdict: str | None) -> str:
    """四档结论口径：确认 / 安全 / 人工审查 / 不存在。"""
    raw = str(verdict or "")
    return CONCLUSION_TIER_ZH.get(raw, "人工审查")


# ── Evidence type / confidence / matrix labels (formal Chinese) ──

EVIDENCE_TYPE_ZH: dict[str, str] = {
    "static_taint_path": "污点路径",
    "static_heuristic": "启发式",
    "static_heuristic_no_taint_path": "启发式",
    "static_heuristic_no_taint_path_source_only": "启发式（仅源）",
    "static_heuristic_no_taint_path_sink_only": "启发式（仅汇）",
    "static_manifest": "清单配置",
    "static_incomplete": "未完成",
    "cha_reachable": "调用图可达",
    "static_llm_analysis": "LLM 分析",
    "llm_semantic_analysis": "LLM 语义",
    "llm_gap_analysis": "LLM 缺口",
    "callgraph_verified_llm": "调用图验证",
    "static_absence": "未发现",
    "static_pattern": "模式",
    "static_structural": "结构",
}


def evidence_type_zh(value: str | None) -> str:
    """Formal Chinese label for an evidence_type / evidence_level token."""
    raw = str(value or "")
    return EVIDENCE_TYPE_ZH.get(raw, raw or "未知")


CONFIDENCE_ZH: dict[str, str] = {
    "high": "高",
    "medium": "中",
    "low": "低",
}


def confidence_zh(value: str | None) -> str:
    raw = str(value or "").strip().lower()
    return CONFIDENCE_ZH.get(raw, raw or "未知")


MATRIX_RESULT_ZH: dict[str, str] = {
    "resolved": "已解析",
    "hit": "命中",
    "not_seen": "未发现",
    "inconclusive": "无法判定",
}


# Guard 防护状态 → 中文正式表述（与 report_admission 其他标签同源，消除
# finding 正文里裸暴露英文 guard status token 的错位）。
GUARD_STATUS_ZH: dict[str, str] = {
    "proven": "已证实有效",
    "seen_not_proven": "存在但未证实",
    "not_seen": "未发现防护",
    "not_evaluated": "未评估",
    "not_proven": "未证实",
    "heuristic": "启发式",
}


def guard_status_zh(status: str | None) -> str:
    raw = str(status or "")
    return GUARD_STATUS_ZH.get(raw, raw or "未知")


# ── Admission gates ──

# Only these verdicts carry evidence strong enough to report (强证据+短铁证).
# 确认存在的进入报告：proven（污点路径）与 actionable_static（短铁证）。
# suppressed（安全，guard 已证）不进入报告。needs_review / heuristic_only /
# not_seen / inconclusive / info / fact 均不进入报告（保留在 findings-raw.json）。
ADMITTED_VERDICTS: frozenset[str] = frozenset({"proven", "actionable_static"})

# Known third-party SDK package prefixes. Ownership is matched against the
# finding's code location (file path / method signature), normalizing "/" to ".".
# Extend this list when a new bundled SDK shows up in a scan.
THIRD_PARTY_PREFIXES: tuple[str, ...] = (
    "com.umeng",
    "com.tencent",
    "com.bytedance",
    "com.baidu",
    "com.alibaba",
    "com.taobao",
    "org.android.agoo",
    "com.facebook",
    "com.google.",
    "com.squareup",
    "com.bumptech.glide",
    "okhttp3.",
    "retrofit2.",
    "io.reactivex",
    "io.flutter.",
    "org.apache.",
    "androidx.",
    "kotlin.",
    "com.jakewharton",
    "com.github.",
    "com.getui",
    "com.igexin",
    "com.miui",
    "com.huawei",
    "com.hihonor",
    "com.meizu",
    "com.oppo",
    "com.vivo",
    "com.xiaomi",
    "com.samsung",
    "com.netease",
    "cn.jpush",
    "cn.jiguang",
    "cn.leancloud",
    "cn.sharesdk",
)


def _package_hints(finding: dict[str, Any], keys: tuple[str, ...]) -> list[str]:
    """Collect dotted-package hints from the given finding anchor keys.

    Ownership is judged by where the *vulnerable code lives* (``location`` and
    ``source``), NOT by the data-flow sink — the sink is usually a framework API
    (``javax.crypto.Cipher``, ``java.lang.Runtime.exec``) that is neither app
    code nor third-party SDK.
    """
    hints: list[str] = []

    def _add(value: Any) -> None:
        if not value:
            return
        text = str(value)
        # Soot signature: <com.foo.Bar: void method(...)> → com.foo.Bar
        if text.startswith("<") and ":" in text:
            text = text[1:].split(":", 1)[0].strip()
        # File path: com/foo/Bar.java → com.foo.Bar
        text = text.replace("/", ".").replace("\\", ".")
        text = text.removesuffix(".java").removesuffix(".kt")
        if text:
            hints.append(text)

    for key in keys:
        anchor = finding.get(key)
        if not isinstance(anchor, dict):
            continue
        for field in ("file", "path", "method_signature", "class_name"):
            _add(anchor.get(field))
    return hints


# Anchor keys that describe where the vulnerable code lives (ownership signal).
_OWNERSHIP_KEYS = ("location", "source")


def _app_package(finding: dict[str, Any]) -> str:
    """The app's own package name (from manifest), if known."""
    entry = finding.get("entry")
    if isinstance(entry, dict):
        pkg = entry.get("package")
        if pkg:
            return str(pkg)
    pkg = finding.get("package") or finding.get("package_name")
    return str(pkg) if pkg else ""


def is_first_party(finding: dict[str, Any]) -> bool:
    """True if the finding's code location lives under the app's own package.

    A finding anchored in the app's own package is first-party code the developer
    authored and can fix — it must not be dropped by the third-party filter, even
    if a package *hint* otherwise looks like a library.  (The app package acts as
    the authoritative ownership boundary: 补一个「app 自身包名 = 一方」判定.)
    """
    app_pkg = _app_package(finding)
    if not app_pkg:
        return False
    hints = _package_hints(finding, _OWNERSHIP_KEYS)
    if not hints:
        return False
    return all(hint.startswith(app_pkg) for hint in hints)


def is_third_party(finding: dict[str, Any]) -> bool:
    """True if the finding's code location falls under a known SDK prefix.

    First-party code (under the app's own package) is never third-party.
    """
    if is_first_party(finding):
        return False
    for hint in _package_hints(finding, _OWNERSHIP_KEYS):
        for prefix in THIRD_PARTY_PREFIXES:
            if hint.startswith(prefix):
                return True
    return False


# ── Manifest component ownership ──

def _resolve_component_name(name: str, app_package: str) -> str:
    """Resolve a manifest android:name to a fully-qualified class name.

    Handles the three Android forms: fully-qualified (``com.x.Y``), relative
    (``.MainActivity``), and bare (``MainActivity``).
    """
    name = str(name or "").strip()
    if not name:
        return ""
    if name.startswith("."):
        return f"{app_package}{name}" if app_package else name
    if "." not in name:
        return f"{app_package}.{name}" if app_package else name
    return name


def classify_component_ownership(
    name: str, app_package: str
) -> str:
    """Classify a manifest component as ``first_party`` / ``third_party`` /
    ``unknown`` using the SAME ownership boundary as finding admission.

    Third-party push receivers / share SDKs / Flutter plugins / AndroidX etc.
    (小米/华为/阿里/网易 and the open-source ecosystem) are excluded from the
    app's own attack surface.
    """
    resolved = _resolve_component_name(name, app_package)
    if not resolved:
        return "unknown"
    if app_package and resolved.startswith(app_package):
        return "first_party"
    for prefix in THIRD_PARTY_PREFIXES:
        if resolved.startswith(prefix):
            return "third_party"
    return "unknown"


def finding_severity(finding: dict[str, Any]) -> str:
    """Severity for a finding, preferring the pre-enriched report contract."""
    report = finding.get("report")
    if isinstance(report, dict) and report.get("severity"):
        return str(report["severity"])
    from ampkit_static.report_fields import report_fields_for

    return str(report_fields_for(finding)["severity"])


def admission_decision(finding: dict[str, Any]) -> tuple[bool, str]:
    """Decide whether a finding enters the report.

    Returns ``(admitted, reason)``. Order matters: ownership (第三方) is checked
    last so a third-party crypto finding is excluded even though its verdict and
    severity would otherwise pass — 归属优先.
    """
    verdict = str(finding.get("verdict") or "")
    if verdict not in ADMITTED_VERDICTS:
        return False, f"verdict={verdict or 'unknown'} 证据不足"

    severity = normalize_severity(finding_severity(finding))
    if severity not in REPORTED_SEVERITIES:
        return False, f"severity={severity} 非高危/中危/低危"

    if is_third_party(finding):
        return False, "第三方 SDK"

    return True, "准入"


def admitted_findings(findings: list[dict[str, Any]]) -> list[dict[str, Any]]:
    """Filter findings down to those admitted into the report."""
    return [f for f in findings if admission_decision(f)[0]]


# ── Flutter six-gate admission ──

# Flutter candidates carry a six-gate classification, not a verdict.  Only a
# fully-proven vulnerability (all six gates pass) is strong evidence; hardening /
# mitigated / noise / unknown are excluded.  Note: Flutter has no severity
# dimension, so 只保留高危/中危/低危 does not apply here — only 强证据 + 归属.
FLUTTER_ADMITTED_CLASSIFICATIONS: frozenset[str] = frozenset({"vulnerability"})

# Public pub.dev mirror hosts.  A candidate whose sink lives in a package served
# from one of these is *third-party code* the developer calls but does not
# author/modify → excluded from the report (归属优先).  A candidate whose pub_host
# is "" (first-party) or points at an internal/private mirror (e.g. the vendor's
# own pub.cai-inc.com) is first-party → kept, because the developer can fix it.
# The webview plugin case (flutter_official_webview on pub.cai-inc.com) is
# first-party by this rule, even though its class name looks like a library.
PUBLIC_PUB_HOSTS: tuple[str, ...] = (
    "pub.dev",
    "pub.flutter-io.cn",
)


FLUTTER_CLASSIFICATION_ZH: dict[str, str] = {
    "vulnerability": "已确认漏洞",
    "hardening": "加固建议",
    "mitigated": "已缓解",
    "noise": "噪音",
    "unknown": "无法判定",
}


def flutter_admission_decision(
    classification: str | None,
    pub_host: str = "",
) -> tuple[bool, str]:
    """Decide whether a Flutter candidate enters the report.

    ``classification`` is the six-gate classification; ``pub_host`` is the pub
    mirror host of the sink's package ("" = first-party).  Returns
    ``(admitted, reason)``.
    """
    if str(classification or "") not in FLUTTER_ADMITTED_CLASSIFICATIONS:
        return False, f"classification={classification or 'unknown'} 非强证据"

    host = (pub_host or "").strip().lower()
    if host and host in PUBLIC_PUB_HOSTS:
        return False, f"第三方 SDK (pub host: {host})"

    return True, "准入"
