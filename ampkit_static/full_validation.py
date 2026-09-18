"""Spec-019 item-level static coverage matrix.

The scanner historically reported scenario-level findings only.  Static M2
requires an explicit result for every one of the 70 taxonomy items, including
negative ``not_seen`` results.  This module keeps the taxonomy document as the
source of titles/severities and maps each item to concrete detector evidence.
"""
from __future__ import annotations

import re
from collections import Counter
from pathlib import Path
from typing import Any

ROOT = Path(__file__).resolve().parent.parent
TAXONOMY_PATH = ROOT / "09_coverage_taxonomy.md"


ITEM_SCENARIOS = {
    **{item: "android.permission-risk" for item in ("A01", "A02", "A03", "A04")},
    **{item: "android.config-risk" for item in ("A05", "A06", "A07")},
    **{item: "android.manifest-attack" for item in ("A08", "A09", "A10")},
    "B01": "android.deeplink-webview",
    "B02": "android.intent-redirect",
    "B03": "android.implicit-intent",
    "B04": "android.pending-intent",
    "B05": "android.intent-parse-uri",
    "B06": "android.sticky-broadcast",
    "C01": "android.provider-risk",
    "C02": "android.provider-sql",
    "C03": "android.provider-sql",
    "C04": "android.provider-path-traversal",
    "C05": "android.permission-risk",
    "C06": "android.provider-call-abuse",
    "C07": "android.provider-grant-uri",
    "D01": "android.config-risk",
    **{item: "android.webview-risk" for item in ("D02", "D03", "D04", "D06")},
    "D05": "android.config-risk",
    **{item: "android.code-security" for item in ("E01", "E03", "E08")},
    **{item: "android.crypto-risk" for item in ("E02", "E04", "E05", "E06", "E07", "E09")},
    "F01": "android.config-risk",
    **{item: "android.network-risk" for item in ("F02", "F03", "F04", "F05")},
    "F06": "android.webview-risk",
    **{item: "android.storage-risk" for item in ("G01", "G02", "G03", "G04", "G06", "G07")},
    "G05": "android.code-security",
    "H01": "android.injection-command",
    "H02": "android.injection-reflection",
    "H03": "android.injection-deserialization",
    "H04": "android.injection-xxe",
    "H05": "android.injection-zipslip",
    "H06": "android.injection-sql",
    **{item: "android.runtime-protection" for item in ("I01", "I02", "I03", "I04", "I05")},
    **{item: "android.sdk-risk" for item in ("J01", "J02", "J03", "J04")},
    **{item: "android.privacy-risk" for item in ("K01", "K02", "K03", "K04")},
}


# A marker is a stable substring of a Semgrep rule id.  Shared detectors are
# intentional where the taxonomy defines the same underlying pattern twice.
RULE_MARKERS = {
    "B01": ("ampkit.android.deeplink-webview.",),
    "B02": ("ampkit.android.intent-redirect.",),
    "B03": ("ampkit.android.implicit-intent.",),
    "B04": ("ampkit.android.pending-intent.",),
    "B05": ("ampkit.android.intent-parse-uri.",),
    "B06": ("ampkit.android.sticky-broadcast.",),
    "C01": ("ampkit.android.provider-risk.",),
    "C02": ("ampkit.android.provider-sql-projection.",),
    "C03": ("ampkit.android.provider-sql-sortorder.",),
    "C04": ("ampkit.android.provider-path-traversal.",),
    "C06": ("ampkit.android.provider-call-abuse.",),
    "C07": ("ampkit.android.provider-grant-uri.",),
    "D01": ("ampkit.android.config-risk.js-injection",),
    "D02": ("ampkit.android.webview-risk.file-access",),
    "D03": ("ampkit.android.webview-risk.universal-file-access",),
    "D04": ("ampkit.android.webview-risk.url-bypass.",),
    "D05": ("ampkit.android.config-risk.webview-ssl-bypass",),
    "D06": ("ampkit.android.webview-risk.mixed-content",),
    "E01": (
        "ampkit.android.code-security.hardcoded-key",
        "ampkit.android.code-security.hardcoded-aes-key",
    ),
    "E02": ("ampkit.android.crypto-hardcoded-rsa.hardcoded-rsa-key",),
    "E03": ("ampkit.android.code-security.plaintext-credential",),
    "E04": ("ampkit.android.crypto-weak-algo.",),
    "E05": ("ampkit.android.crypto-ecb.ecb-mode",),
    "E06": ("ampkit.android.crypto-hardcoded-iv.hardcoded-iv",),
    "E07": ("ampkit.android.crypto-insecure-random.",),
    "E08": ("ampkit.android.code-security.plaintext-credential",),
    "E09": ("ampkit.android.crypto-weak-kdf.weak-key-derivation",),
    "F01": ("ampkit.android.config-risk.http-communication",),
    "F02": ("ampkit.android.network-trust-all.trust-all-certs",),
    "F03": ("ampkit.android.network-hostname-verifier.allow-all-hostname",),
    "F04": ("ampkit.android.network-risk.certificate-pinning",),
    "F05": ("ampkit.android.network-hardcoded-endpoint.hardcoded-http-endpoint",),
    "F06": ("ampkit.android.webview-risk.mixed-content",),
    "G01": (
        "ampkit.android.storage-world-mode.world-readable",
        "ampkit.android.storage-world-mode.world-writable",
    ),
    "G02": (
        "ampkit.android.storage-external-sensitive.external-storage-write",
        "ampkit.android.storage-external-sensitive.external-storage-sensitive",
    ),
    "G03": ("ampkit.android.storage-external-db.external-database",),
    "G04": ("ampkit.android.storage-db-hardcoded-pass.db-hardcoded-password",),
    "G05": ("ampkit.android.code-security.log-sensitive",),
    "G07": ("ampkit.android.storage-crash-report.crash-report-sensitive",),
    "H01": ("ampkit.android.injection-command.",),
    "H02": ("ampkit.android.injection-reflection.",),
    "H03": ("ampkit.android.injection-deserialization.",),
    "H04": ("ampkit.android.injection-xxe.",),
    "H05": ("ampkit.android.injection-zipslip.",),
    "H06": ("ampkit.android.injection-sql.",),
    "I01": ("ampkit.android.runtime-root.root-detection",),
    "I02": ("ampkit.android.runtime-debug.debug-detection",),
    "I03": ("ampkit.android.runtime-screenshot.flag-secure",),
    "I04": ("ampkit.android.runtime-biometric.biometric-fallback",),
    "I05": ("ampkit.android.runtime-emulator.emulator-detection",),
    "J01": ("ampkit.android.sdk-vulnerable.sdk-fingerprint",),
    "J03": ("ampkit.android.sdk-data-collection.sdk-data-collection",),
    "J04": ("ampkit.android.sdk-hardcoded-key.sdk-hardcoded-key",),
    "K02": ("ampkit.android.privacy-fingerprint.device-fingerprint",),
    "K03": ("ampkit.android.privacy-excessive-collection.excessive-data-collection",),
    "K04": (
        "ampkit.android.privacy-sensitive-api.contacts-access",
        "ampkit.android.privacy-sensitive-api.sms-access",
        "ampkit.android.privacy-sensitive-api.location-access",
    ),
}

ABSENCE_ITEMS = {"F04", "I01", "I02", "I03", "I05"}
# Item-level evidence policy.  The original taxonomy marked every B/C/H item
# as taint-path based.  That is too broad: mutable PendingIntent, sticky
# broadcast usage, Provider.call() exposure, and grantUriPermission scope are
# structural/capability problems, while an unprotected exported Provider is a
# Manifest problem.  The 14 items below require a source-to-sink witness before
# a vulnerability can be called path-confirmed.
TAINT_REQUIRED_ITEMS = {
    "B01", "B02", "B03", "B05",
    "C01", "C02", "C03", "C04",
    "H01", "H02", "H03", "H04", "H05", "H06",
}
STRUCTURAL_ITEMS = {"B04", "B06", "C06", "C07"}
TAINT_ENHANCED_ITEMS = set(STRUCTURAL_ITEMS)
APPSHARK_SUPPORTED_TAINT_ITEMS = {"B01", "B02", "C01"}

# Backward-compatible name for the 19-item B/C/H taxonomy group.  It must not
# be interpreted as "all 19 require FlowDroid".
TAINT_ITEMS = {
    *[f"B{i:02d}" for i in range(1, 7)],
    *[f"C{i:02d}" for i in range(1, 8)],
    *[f"H{i:02d}" for i in range(1, 7)],
}
MANIFEST_ITEMS = {
    *[f"A{i:02d}" for i in range(1, 11)],
    "C05",
    "G06",
    "J02",
    "K01",
}
SENSITIVE_PERMISSIONS = {
    "android.permission.READ_CONTACTS",
    "android.permission.WRITE_CONTACTS",
    "android.permission.READ_SMS",
    "android.permission.SEND_SMS",
    "android.permission.RECEIVE_SMS",
    "android.permission.ACCESS_FINE_LOCATION",
    "android.permission.ACCESS_COARSE_LOCATION",
    "android.permission.READ_PHONE_STATE",
    "android.permission.CAMERA",
    "android.permission.RECORD_AUDIO",
}


# ── Embedded taxonomy fallback ──────────────────────────────────────────
# `09_coverage_taxonomy.md` is a *runtime data dependency* (not just docs), but
# packaging (`.dockerignore`'s `*.md` rule, and tar bundles) has historically
# stripped it.  When the file is missing, `load_taxonomy` used to raise
# FileNotFoundError, which pipeline.py swallowed, silently collapsing the
# 70-item detection matrix into "0 命中 / 0 未发现 / 证据契约 未通过" in the
# HTML report.  This embedded copy keeps the matrix buildable regardless of how
# the code is shipped; the Markdown file remains the human source of truth and
# is preferred when present.  (item_id, title, severity) mirrors the md rows.
_TAXONOMY_FALLBACK: tuple[tuple[str, str, str], ...] = (
    ("A01", "Exported Activity 无 permission 保护", "HIGH"),
    ("A02", "Exported Service 无 permission 保护", "HIGH"),
    ("A03", "Exported Receiver 无 permission 保护", "HIGH"),
    ("A04", "Exported Provider 无 permission 保护", "HIGH"),
    ("A05", "allowBackup=true", "MEDIUM"),
    ("A06", "debuggable=true", "CRITICAL"),
    ("A07", "usesCleartextTraffic=true", "MEDIUM"),
    ("A08", "缺少 networkSecurityConfig", "LOW"),
    ("A09", "Task hijacking 风险 (launchMode + taskAffinity)", "MEDIUM"),
    ("A10", "自定义 permission protectionLevel=normal", "MEDIUM"),
    ("B01", "DeepLink → WebView 注入", "HIGH"),
    ("B02", "Intent 重定向", "HIGH"),
    ("B03", "隐式 Intent 数据泄露", "MEDIUM"),
    ("B04", "PendingIntent 伪造", "HIGH"),
    ("B05", "Intent.parseUri() 注入", "HIGH"),
    ("B06", "Sticky broadcast 滥用", "MEDIUM"),
    ("C01", "SQL 注入 (selection 参数)", "HIGH"),
    ("C02", "SQL 注入 (projection 参数)", "MEDIUM"),
    ("C03", "SQL 注入 (sortOrder 参数)", "MEDIUM"),
    ("C04", "Path traversal (openFile)", "HIGH"),
    ("C05", "数据暴露 (exported 无 permission)", "HIGH"),
    ("C06", "call() 方法滥用", "MEDIUM"),
    ("C07", "grantUriPermission 滥用", "MEDIUM"),
    ("D01", "addJavascriptInterface 暴露", "HIGH"),
    ("D02", "setAllowFileAccess(true)", "MEDIUM"),
    ("D03", "setAllowUniversalAccessFromFileURLs(true)", "HIGH"),
    ("D04", "URL 校验绕过 (contains/substring)", "HIGH"),
    ("D05", "WebView SSL 错误绕过 (onReceivedSslError → proceed)", "HIGH"),
    ("D06", "Mixed content 允许 (setAllowMixedContent)", "MEDIUM"),
    ("E01", "硬编码对称密钥 (AES/DES)", "HIGH"),
    ("E02", "硬编码非对称密钥 (RSA)", "HIGH"),
    ("E03", "硬编码 API key/token/secret", "HIGH"),
    ("E04", "弱算法 (DES/MD5/SHA1/RC4)", "MEDIUM"),
    ("E05", "ECB 模式 (显式或隐式)", "HIGH"),
    ("E06", "硬编码 IV", "MEDIUM"),
    ("E07", "不安全随机数 (java.util.Random 用于安全场景)", "MEDIUM"),
    ("E08", "密钥明文存储 (SharedPreferences)", "HIGH"),
    ("E09", "弱密钥派生 (硬编码 salt / 无迭代)", "MEDIUM"),
    ("F01", "HTTP 明文流量", "MEDIUM"),
    ("F02", "自定义 TrustManager 信任所有证书", "CRITICAL"),
    ("F03", "宽松 HostnameVerifier (ALLOW_ALL)", "HIGH"),
    ("F04", "缺少 certificate pinning", "MEDIUM"),
    ("F05", "代码中硬编码 HTTP endpoint", "LOW"),
    ("F06", "WebView mixed content", "MEDIUM"),
    ("G01", "SharedPreferences MODE_WORLD_READABLE/WRITEABLE", "HIGH"),
    ("G02", "敏感数据写入外部存储", "HIGH"),
    ("G03", "SQLite 数据库存储在外部存储", "HIGH"),
    ("G04", "数据库密码硬编码", "MEDIUM"),
    ("G05", "敏感数据写入日志 (Log.d/Log.v)", "MEDIUM"),
    ("G06", "Backup 包含敏感数据", "MEDIUM"),
    ("G07", "Crash report 包含敏感数据", "MEDIUM"),
    ("H01", "命令注入 (Runtime.exec / ProcessBuilder)", "CRITICAL"),
    ("H02", "反射注入 (Class.forName / Method.invoke with user input)", "HIGH"),
    ("H03", "反序列化 (ObjectInputStream.readObject)", "HIGH"),
    ("H04", "XXE (XML parsing without disabling external entities)", "HIGH"),
    ("H05", "Zip slip (文件解压路径穿越)", "HIGH"),
    ("H06", "SQL 注入 (非 Provider 场景，App 内部)", "HIGH"),
    ("I01", "缺少 root 检测", "MEDIUM"),
    ("I02", "缺少 debug 检测", "MEDIUM"),
    ("I03", "缺少屏幕截图防护 (FLAG_SECURE)", "MEDIUM"),
    ("I04", "生物识别绕过 (fallback 到密码)", "MEDIUM"),
    ("I05", "缺少模拟器检测", "LOW"),
    ("J01", "已知漏洞 SDK 版本", "HIGH"),
    ("J02", "SDK 申请过多权限", "MEDIUM"),
    ("J03", "SDK 数据采集 (隐私)", "MEDIUM"),
    ("J04", "SDK 内部硬编码密钥", "HIGH"),
    ("K01", "敏感权限使用无明确场景", "MEDIUM"),
    ("K02", "设备指纹采集", "MEDIUM"),
    ("K03", "过度数据采集", "MEDIUM"),
    ("K04", "敏感 API 访问模式 (通讯录/短信/位置)", "MEDIUM"),
)


def load_taxonomy(path: Path = TAXONOMY_PATH) -> list[dict[str, str]]:
    """Parse the canonical 70 item rows from the taxonomy document.

    Falls back to the embedded :data:`_TAXONOMY_FALLBACK` when the Markdown file
    is absent or malformed, so a packaging issue can never silently collapse the
    detection matrix into "0/0".
    """
    row = re.compile(
        r"^\|\s*([A-K]\d{2})\s*\|\s*(.*?)\s*\|\s*"
        r"(CRITICAL|HIGH|MEDIUM|LOW)\s*\|",
        re.M,
    )
    try:
        items = [
            {"item_id": item_id, "title": title.strip(), "severity": severity}
            for item_id, title, severity in row.findall(path.read_text(encoding="utf-8"))
        ]
    except (FileNotFoundError, OSError):
        items = []
    if len(items) != 70 or len({item["item_id"] for item in items}) != 70:
        items = [
            {"item_id": item_id, "title": title, "severity": severity}
            for item_id, title, severity in _TAXONOMY_FALLBACK
        ]
    return items


def _manifest_hit(item_id: str, facts: dict[str, Any]) -> bool:
    components = facts.get("exported_components") or []
    unprotected = lambda kind: any(
        component.get("type") == kind
        and component.get("exported")
        and not component.get("permission")
        for component in components
    )
    predicates = {
        "A01": lambda: unprotected("Activity"),
        "A02": lambda: unprotected("Service"),
        "A03": lambda: unprotected("BroadcastReceiver"),
        "A04": lambda: unprotected("ContentProvider"),
        "A05": lambda: bool(facts.get("allow_backup_risk")),
        "A06": lambda: bool(facts.get("debuggable")),
        "A07": lambda: bool(facts.get("uses_cleartext_traffic")),
        "A08": lambda: (
            not facts.get("has_network_security_config")
            or bool(facts.get("nsc_allows_cleartext"))
        ),
        "A09": lambda: bool(facts.get("has_task_hijacking_risk")),
        "A10": lambda: bool(facts.get("has_normal_protection_permission")),
        "C05": lambda: unprotected("ContentProvider"),
        "G06": lambda: bool(facts.get("allow_backup_risk")),
        "J02": lambda: len(
            SENSITIVE_PERMISSIONS.intersection(facts.get("uses_permissions") or [])
        ) >= 3,
        "K01": lambda: bool(
            SENSITIVE_PERMISSIONS.intersection(facts.get("uses_permissions") or [])
        ),
    }
    return predicates[item_id]()


def _evidence_type(item_id: str) -> str:
    if item_id in ABSENCE_ITEMS:
        return "static_absence"
    if item_id in MANIFEST_ITEMS:
        return "static_manifest"
    if item_id in TAINT_REQUIRED_ITEMS:
        return "static_taint_path"
    if item_id in STRUCTURAL_ITEMS:
        return "static_structural"
    return "static_pattern"


def _analysis_requirement(item_id: str) -> str:
    if item_id in TAINT_REQUIRED_ITEMS:
        return "taint_required"
    if item_id in STRUCTURAL_ITEMS:
        return "structural"
    if item_id in ABSENCE_ITEMS:
        return "absence"
    if item_id in MANIFEST_ITEMS:
        return "manifest"
    return "pattern_or_configuration"


def _detectors(item_id: str) -> list[str]:
    detectors: list[str] = []
    if item_id in MANIFEST_ITEMS:
        detectors.append("manifest")
    if item_id in RULE_MARKERS:
        detectors.append("semgrep")
    if item_id in TAINT_REQUIRED_ITEMS:
        detectors.append("flowdroid")
    elif item_id in {"A08", "F04", "G06", "J01", "J02", "J03", "K01", "K02", "K03", "K04"}:
        detectors.append("llm_reviewer")
    return list(dict.fromkeys(detectors))


def _corroborating_detectors(item_id: str) -> list[str]:
    """Optional engines that strengthen but do not gate item completion."""
    return (
        ["appshark"]
        if item_id in APPSHARK_SUPPORTED_TAINT_ITEMS
        else []
    )


def configured_taint_engine_gaps() -> list[str]:
    """Return taint-required items with no executable scenario sink model.

    A Semgrep source/sink rule is a candidate generator, not a substitute for
    FlowDroid/AppShark configuration.  This check makes that distinction
    machine-visible instead of allowing a 70-row catalog to imply 70-item
    evidence coverage.
    """
    from ampkit_static.scenario_pack import ScenarioPack

    pack = ScenarioPack.load()
    gaps: list[str] = []
    for item_id in sorted(TAINT_REQUIRED_ITEMS):
        scenario = pack.scenario(ITEM_SCENARIOS[item_id])
        if (
            not scenario.requires_taint_analysis
            or not scenario.flowdroid_source_signatures
            or not scenario.flowdroid_sink_signatures
        ):
            gaps.append(item_id)
    return gaps


def configured_detector_gaps(
    rule_text: str | None = None,
) -> list[str]:
    """Return item ids that have neither a manifest predicate nor a real rule."""
    if rule_text is None:
        rule_text = (ROOT / "rules/semgrep/static-m0.yml").read_text(encoding="utf-8")
    gaps = []
    for item in load_taxonomy():
        item_id = item["item_id"]
        manifest_configured = item_id in MANIFEST_ITEMS
        rule_configured = any(marker in rule_text for marker in RULE_MARKERS.get(item_id, ()))
        if not manifest_configured and not rule_configured:
            gaps.append(item_id)
    return gaps


def _finding_rule_ids(finding: dict[str, Any]) -> set[str]:
    result: set[str] = set()
    for anchor_name in ("location", "source", "sink"):
        raw = finding.get(anchor_name)
        if not isinstance(raw, dict):
            continue
        display = raw.get("display")
        anchor = display if isinstance(display, dict) else raw
        rule_id = anchor.get("rule_id")
        if rule_id:
            result.add(str(rule_id))
    return result


def build_detection_matrix(
    *,
    artifact_sha: str,
    manifest_stage: dict[str, Any],
    semgrep_stage: dict[str, Any],
    facts: list[dict[str, Any]],
    findings: list[dict[str, Any]] | None = None,
    stage_coverage: dict[str, str] | None = None,
) -> dict[str, Any]:
    """Build one hit/not_seen/inconclusive record for every taxonomy item."""
    manifest_facts = manifest_stage.get("facts") or {}
    rule_ids = [str(fact.get("rule_id", "")) for fact in facts]
    manifest_complete = manifest_stage.get("coverage") == "complete"
    semgrep_complete = semgrep_stage.get("coverage") == "complete"
    items = []
    taint_engine_gaps = configured_taint_engine_gaps()
    taint_engine_gap_set = set(taint_engine_gaps)

    for catalog_item in load_taxonomy():
        item_id = catalog_item["item_id"]
        markers = RULE_MARKERS.get(item_id, ())
        matched_rules = sorted({
            rule_id for rule_id in rule_ids
            if any(marker in rule_id for marker in markers)
        })
        uses_manifest = item_id in MANIFEST_ITEMS
        direct_hit = _manifest_hit(item_id, manifest_facts) if uses_manifest else bool(matched_rules)

        if item_id in ABSENCE_ITEMS:
            # For protection-presence rules, absence is the risky result.
            direct_hit = not bool(matched_rules)

        required_complete = (
            (not uses_manifest or manifest_complete)
            and (not markers or semgrep_complete)
        )
        status = "hit" if direct_hit else "not_seen"
        if not required_complete:
            status = "inconclusive"

        evidence_type = _evidence_type(item_id)
        if matched_rules:
            first_fact = next(
                fact for fact in facts
                if str(fact.get("rule_id", "")) in matched_rules
            )
            anchor = first_fact.get("anchor") or {}
            location = {
                "file": anchor.get("path"),
                "line": anchor.get("line"),
                "method_signature": anchor.get("method_signature"),
                "precision": "exact",
            }
            refs = ["stage/semgrep/results.json"]
        elif uses_manifest or item_id in ABSENCE_ITEMS:
            location = {
                "file": "AndroidManifest.xml" if uses_manifest else None,
                "line": None,
                "method_signature": None,
                "precision": "approximate",
            }
            refs = (
                ["stage/manifest/manifest_xmltree.txt"]
                if uses_manifest
                else ["stage/semgrep/results.json"]
            )
        else:
            location = None
            refs = ["stage/semgrep/results.json"]

        scenario_id = ITEM_SCENARIOS[item_id]
        item_findings = [
            finding
            for finding in findings or []
            if finding.get("scenario_id") == scenario_id
        ]
        if matched_rules:
            matched_rule_set = set(matched_rules)
            item_findings = [
                finding
                for finding in item_findings
                if not _finding_rule_ids(finding)
                or matched_rule_set.intersection(_finding_rule_ids(finding))
            ]
        observed_evidence_types = sorted({
            str(finding.get("evidence_type") or finding.get("evidence_level"))
            for finding in item_findings
            if finding.get("evidence_type") or finding.get("evidence_level")
        })
        if status == "inconclusive":
            evidence_status = "inconclusive"
        elif item_id in TAINT_REQUIRED_ITEMS:
            if any(
                evidence in {"static_taint_path"}
                for evidence in observed_evidence_types
            ):
                evidence_status = "path_confirmed"
            else:
                flow_coverage = (stage_coverage or {}).get(
                    scenario_id + "/flowdroid"
                )
                if flow_coverage == "complete":
                    evidence_status = "analyzed_no_path"
                elif flow_coverage in {"degraded", "incomplete"}:
                    evidence_status = "inconclusive"
                else:
                    evidence_status = "not_analyzed"
        elif status == "not_seen":
            evidence_status = "not_triggered"
        else:
            evidence_status = "supported"

        items.append({
            **catalog_item,
            "layer": item_id[0],
            "scenario_id": scenario_id,
            "status": status,
            "evidence_type": evidence_type,
            "analysis_requirement": _analysis_requirement(item_id),
            "evidence_status": evidence_status,
            "observed_evidence_types": observed_evidence_types,
            "confidence": (
                "low" if status == "inconclusive" or evidence_type == "static_absence"
                else "medium"
            ),
            "required_detector_roles": _detectors(item_id),
            "corroborating_detector_roles": _corroborating_detectors(item_id),
            "advisory_roles": (
                ["llm_semantic_reviewer"]
                if item_id in TAINT_REQUIRED_ITEMS
                else []
            ),
            "configured_detectors": [
                detector
                for detector in _detectors(item_id)
                if detector != "flowdroid"
                or item_id not in taint_engine_gap_set
            ],
            "configured_corroborating_detectors": _corroborating_detectors(
                item_id
            ),
            # Deprecated compatibility field.
            "detectors": _detectors(item_id),
            "matched_rule_ids": matched_rules,
            "location": location,
            "evidence_refs": refs,
        })

    counts = Counter(item["status"] for item in items)
    detector_gaps = configured_detector_gaps()
    resolved = counts["hit"] + counts["not_seen"]
    taint_items = [
        item
        for item in items
        if item["analysis_requirement"] == "taint_required"
    ]
    taint_candidates = [item for item in taint_items if item["status"] == "hit"]
    taint_evidence_counts = Counter(
        item["evidence_status"] for item in taint_items
    )
    catalog_pass = len(items) == 70 and resolved == 70 and not detector_gaps
    taint_evidence_pass = not any(
        item["evidence_status"] in {"not_analyzed", "inconclusive"}
        for item in taint_items
    )
    return {
        "schema_version": "detection-matrix/v1",
        "artifact_sha256": artifact_sha,
        "taxonomy": "09_coverage_taxonomy.md",
        "item_count": len(items),
        "result_counts": dict(sorted(counts.items())),
        "resolved_count": resolved,
        "resolved_rate": round(resolved / len(items), 4),
        "configured_detector_gaps": detector_gaps,
        "configured_taint_engine_gaps": taint_engine_gaps,
        "catalog_pass": catalog_pass,
        "taint_evidence": {
            "required_item_count": len(TAINT_REQUIRED_ITEMS),
            "candidate_count": len(taint_candidates),
            "status_counts": dict(sorted(taint_evidence_counts.items())),
            "pass": taint_evidence_pass,
        },
        "coverage_contract_pass": (
            catalog_pass and not taint_engine_gaps and taint_evidence_pass
        ),
        # Deprecated compatibility field: this means catalog resolution only.
        # Consumers that claim full coverage must use coverage_contract_pass.
        "pass": catalog_pass,
        "items": items,
    }
