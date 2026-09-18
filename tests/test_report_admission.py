"""Report admission rules — 强证据 + 高危/中危/低危 + 第三方 SDK 过滤."""
from __future__ import annotations

from ampkit_static.report_admission import (
    ADMITTED_VERDICTS,
    admission_decision,
    classify_component_ownership,
    conclusion_tier_zh,
    flutter_admission_decision,
    is_first_party,
    is_third_party,
    normalize_severity,
    safety_conclusion,
    verdict_zh,
)


def _finding(**overrides) -> dict:
    base = {
        "verdict": "actionable_static",
        "title": "硬编码 RSA 密钥 — RSA 密钥材料不应出现在源代码中",
        "scenario_id": "android.crypto-risk",
        "location": {
            "file": "com/example/app/CryptoHelper.java",
            "method_signature": "<com.example.app.CryptoHelper: void init()>",
        },
        "source": {"display": {"path": "com/example/app/CryptoHelper.java"}},
        "sink": {"method_signature": "<javax.crypto.Cipher: void init(int,java.security.Key)>"},
        "report": {"severity": "High"},
    }
    base.update(overrides)
    return base


# ── Severity normalization (formal Chinese, critical folds into 高危) ──

def test_severity_normalization_folds_critical_into_high() -> None:
    assert normalize_severity("Critical") == "高危"
    assert normalize_severity("High") == "高危"
    assert normalize_severity("Medium") == "中危"
    assert normalize_severity("Low") == "低危"
    assert normalize_severity("Info") == "信息"
    assert normalize_severity("bogus") == "信息"


def test_verdict_labels_are_formal_chinese() -> None:
    assert verdict_zh("proven") == "已证实"
    assert verdict_zh("actionable_static") == "可处置"
    assert verdict_zh("needs_review") == "待复核"
    assert verdict_zh("not_seen") == "未发现"
    assert verdict_zh("unknown") == "unknown"  # unknown passes through


def test_safety_conclusion_is_binary() -> None:
    assert safety_conclusion("suppressed") == "安全"
    assert safety_conclusion("proven") == "不安全"
    assert safety_conclusion("actionable_static") == "不安全"


def test_conclusion_tier_zh_four_tiers() -> None:
    # 确认 — 确认存在，进报告（proven 污点路径 + actionable_static 短铁证）
    assert conclusion_tier_zh("proven") == "确认"
    assert conclusion_tier_zh("actionable_static") == "确认"
    # 安全 — 防护已证，不进报告
    assert conclusion_tier_zh("suppressed") == "安全"
    # 人工审查 — 未证实
    assert conclusion_tier_zh("needs_review") == "人工审查"
    assert conclusion_tier_zh("heuristic_only") == "人工审查"
    assert conclusion_tier_zh("cha_reachable") == "人工审查"
    assert conclusion_tier_zh("callgraph_verified_llm") == "人工审查"
    assert conclusion_tier_zh("llm_semantic_analysis") == "人工审查"
    # 不存在 — 无证据
    assert conclusion_tier_zh("not_seen") == "不存在"
    assert conclusion_tier_zh("inconclusive") == "不存在"
    assert conclusion_tier_zh("info") == "不存在"
    assert conclusion_tier_zh("fact") == "不存在"


# ── Verdict gate: only strong evidence admitted ──

def test_admitted_verdicts_are_only_confirmed_existing() -> None:
    # 确认存在的进入报告；安全（suppressed）不进报告。
    assert ADMITTED_VERDICTS == frozenset({"proven", "actionable_static"})


def test_needs_review_is_excluded() -> None:
    admitted, reason = admission_decision(_finding(verdict="needs_review"))
    assert not admitted
    assert "证据不足" in reason


def test_suppressed_is_excluded() -> None:
    # 安全（guard 已证）不进报告。
    admitted, _ = admission_decision(_finding(verdict="suppressed"))
    assert not admitted


def test_not_seen_and_heuristic_only_are_excluded() -> None:
    for verdict in ("not_seen", "heuristic_only", "inconclusive", "info", "fact"):
        admitted, _ = admission_decision(_finding(verdict=verdict))
        assert not admitted, verdict


def test_actionable_static_is_admitted() -> None:
    admitted, reason = admission_decision(_finding(verdict="actionable_static"))
    assert admitted, reason


# ── Severity gate: only 高危/中危/低危 ──

def test_info_severity_is_excluded_even_with_strong_verdict() -> None:
    admitted, reason = admission_decision(_finding(report={"severity": "Info"}))
    assert not admitted
    assert "非高危/中危/低危" in reason


def test_critical_folds_into_high_and_is_admitted() -> None:
    admitted, _ = admission_decision(_finding(report={"severity": "Critical"}))
    assert admitted


# ── Ownership gate: third-party SDK excluded (归属优先 over crypto 铁证) ──

def test_third_party_crypto_key_is_excluded() -> None:
    finding = _finding(
        verdict="actionable_static",
        report={"severity": "High"},
        location={
            "file": "com/umeng/commonsdk/MobclickAgent.java",
            "method_signature": "<com.umeng.commonsdk.MobclickAgent: void init()>",
        },
    )
    assert is_third_party(finding)
    admitted, reason = admission_decision(finding)
    assert not admitted
    assert "第三方 SDK" in reason


def test_first_party_finding_is_admitted() -> None:
    finding = _finding(
        location={
            "file": "com/example/app/CryptoHelper.java",
            "method_signature": "<com.example.app.CryptoHelper: void init()>",
        },
    )
    assert not is_third_party(finding)
    admitted, _ = admission_decision(finding)
    assert admitted


def test_androidx_and_kotlin_are_third_party() -> None:
    for prefix in ("androidx.", "kotlin.", "com.google.", "okhttp3."):
        finding = _finding(location={"file": f"{prefix}Foo.java"})
        assert is_third_party(finding), prefix


def test_first_party_app_package_is_never_third_party() -> None:
    # A finding anchored in the app's own package must NOT be dropped, even if
    # the package name contains a substring that could look like a library.
    finding = _finding(
        entry={"package": "com.example.app"},
        location={"file": "com/example/app/CryptoHelper.java"},
    )
    assert is_first_party(finding)
    assert not is_third_party(finding)
    admitted, _ = admission_decision(finding)
    assert admitted


def test_first_party_wins_over_prefix_collision() -> None:
    # app package itself starts with "com.google." → still first-party.
    finding = _finding(
        entry={"package": "com.google.dev.app"},
        location={"file": "com/google/dev/app/Main.java"},
    )
    assert is_first_party(finding)
    assert not is_third_party(finding)


# ── Flutter six-gate admission ──

def test_flutter_only_vulnerability_is_admitted() -> None:
    assert flutter_admission_decision("vulnerability")[0]
    for cls in ("hardening", "mitigated", "noise", "unknown"):
        admitted, _ = flutter_admission_decision(cls)
        assert not admitted, cls


def test_flutter_first_party_webview_is_kept() -> None:
    # sink on the vendor's internal pub mirror (pub.cai-inc.com) → first-party,
    # not third-party → kept.  (This is the 政采云 flutter_official_webview case.)
    admitted, reason = flutter_admission_decision(
        "vulnerability",
        pub_host="pub.cai-inc.com",
    )
    assert admitted, reason


def test_flutter_no_pub_host_is_first_party_kept() -> None:
    # pub_host="" (first-party code / native MethodChannel) → kept.
    admitted, _ = flutter_admission_decision("vulnerability", pub_host="")
    assert admitted


def test_flutter_public_pub_dev_is_excluded() -> None:
    admitted, reason = flutter_admission_decision(
        "vulnerability",
        pub_host="pub.dev",
    )
    assert not admitted
    assert "第三方 SDK" in reason


# ── Manifest component ownership ──

def test_component_ownership_first_party_relative_name() -> None:
    # Relative name ".MainActivity" resolves to the app package → first-party.
    assert (
        classify_component_ownership(".MainActivity", "com.example.app")
        == "first_party"
    )
    assert (
        classify_component_ownership("MainActivity", "com.example.app")
        == "first_party"
    )
    assert (
        classify_component_ownership("com.example.app.MainActivity", "com.example.app")
        == "first_party"
    )


def test_component_ownership_push_sdks_are_third_party() -> None:
    # 小米/华为/阿里/网易 push receivers are third-party open-source components.
    for name in (
        "org.android.agoo.accs.AgooService",       # 阿里推送
        "com.xiaomi.push.receivers.PushMessageReceiver",  # 小米推送
        "com.huawei.hms.push.receiver.HmsMessageReceiver",  # 华为推送
        "com.netease.nimlib.push.PushReceiver",     # 网易推送
        "io.flutter.plugins.imagepicker.ImagePickerFileProvider",  # Flutter 插件
        "androidx.biometric.DeviceCredentialHandlerActivity",  # AndroidX
        "cn.sharesdk.framework.utils.ShareSDKFileProvider",  # ShareSDK
    ):
        assert (
            classify_component_ownership(name, "com.example.app") == "third_party"
        ), name


def test_component_ownership_unknown_when_no_blacklist_hit() -> None:
    assert (
        classify_component_ownership("org.mycompany.custom.SomeClass", "com.example.app")
        == "unknown"
    )
