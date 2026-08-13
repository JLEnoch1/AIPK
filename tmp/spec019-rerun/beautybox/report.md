# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T110932+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`39161ffa49cb22d334e8899a2727467de7cee94af74c953fcd9a1746f22dbcac`
- 场景：`android.deeplink-webview, android.intent-redirect, android.code-security, android.config-risk, android.provider-risk, android.permission-risk, android.manifest-attack, android.implicit-intent, android.pending-intent, android.intent-parse-uri, android.sticky-broadcast, android.provider-sql, android.provider-path-traversal, android.provider-call-abuse, android.provider-grant-uri, android.webview-risk, android.crypto-risk, android.network-risk, android.storage-risk, android.injection-command, android.injection-reflection, android.injection-deserialization, android.injection-xxe, android.injection-zipslip, android.runtime-protection, android.sdk-risk, android.privacy-risk`
- 结论：proven=0，suppressed=0，needs_review=2，heuristic_only=0，not_seen=0，inconclusive=1
- 证据类型：taint_path=0，heuristic=2，manifest=0，llm=0，gap=0，incomplete=1
- 70 项检测矩阵：resolved=70/70，hit=31，not_seen=39，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

## android.deeplink-webview

## android.intent-redirect

### fnd_359b5deacba0bc52832c · inconclusive

**Intent 重定向路径分析未完成**

- 位置：`androidx/core/app/JobIntentService.java:62` (approximate)
- 证据类型：`static_incomplete`
- 置信度：`low`

- Guard：`not_evaluated`
- **修复建议**：修复工具链或提高受控资源后重扫；当前结果不能解释为安全。

## android.code-security

### fnd_8921088b9417c670d1ec · needs_review

**潜在敏感数据被日志打印**

- 位置：`android/support/v4/media/MediaBrowserCompat.java:151` (exact)
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/MediaBrowserCompat.java:151`
2. 危险调用位置 `android/support/v4/media/MediaBrowserCompat.java:151`

- Guard：`heuristic`
- Guard 策略：`android.code-security`
- **修复建议**：移除生产版本中的敏感日志输出；使用 ProGuard/R8 strip Log.d/Log.v；对日志参数做脱敏处理。

## android.config-risk

### fnd_000b19cf3cefaafba8f4 · needs_review

**WebView 启用了 JavaScript**

- 位置：`com/secret/prettyhezi/T02FXV.java:46` (exact)
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `com/secret/prettyhezi/T02FXV.java:46`
2. 危险调用位置 `com/secret/prettyhezi/T02FXV.java:46`

- Guard：`heuristic`
- Guard 策略：`android.config-risk`
- **修复建议**：仅在必要时启用 JS；对外部加载的 WebView 内容考虑禁用 JS 或使用安全沙箱。

## android.provider-risk

## android.permission-risk

## android.manifest-attack

## android.implicit-intent

## android.pending-intent

## android.intent-parse-uri

## android.sticky-broadcast

## android.provider-sql

## android.provider-path-traversal

## android.provider-call-abuse

## android.provider-grant-uri

## android.webview-risk

## android.crypto-risk

## android.network-risk

## android.storage-risk

## android.injection-command

## android.injection-reflection

## android.injection-deserialization

## android.injection-xxe

## android.injection-zipslip

## android.runtime-protection

## android.sdk-risk

## android.privacy-risk

## Coverage

- 覆盖缺口：`1`
- 阶段摘要：`{"android.code-security/appshark": "not_applicable", "android.code-security/llm": "not_applicable", "android.code-security/llm_gap": "not_applicable", "android.config-risk/appshark": "not_applicable", "android.config-risk/llm": "not_applicable", "android.config-risk/llm_gap": "not_applicable", "android.crypto-risk/appshark": "not_applicable", "android.crypto-risk/llm": "not_applicable", "android.crypto-risk/llm_gap": "not_applicable", "android.deeplink-webview/appshark": "not_applicable", "android.deeplink-webview/flowdroid": "incomplete", "android.deeplink-webview/llm": "not_applicable", "android.deeplink-webview/llm_gap": "not_applicable", "android.implicit-intent/appshark": "not_applicable", "android.implicit-intent/llm": "not_applicable", "android.implicit-intent/llm_gap": "not_applicable", "android.injection-command/appshark": "not_applicable", "android.injection-command/llm": "not_applicable", "android.injection-command/llm_gap": "not_applicable", "android.injection-deserialization/appshark": "not_applicable", "android.injection-deserialization/llm": "not_applicable", "android.injection-deserialization/llm_gap": "not_applicable", "android.injection-reflection/appshark": "not_applicable", "android.injection-reflection/llm": "not_applicable", "android.injection-reflection/llm_gap": "not_applicable", "android.injection-xxe/appshark": "not_applicable", "android.injection-xxe/llm": "not_applicable", "android.injection-xxe/llm_gap": "not_applicable", "android.injection-zipslip/appshark": "not_applicable", "android.injection-zipslip/llm": "not_applicable", "android.injection-zipslip/llm_gap": "not_applicable", "android.intent-parse-uri/appshark": "not_applicable", "android.intent-parse-uri/llm": "not_applicable", "android.intent-parse-uri/llm_gap": "not_applicable", "android.intent-redirect/appshark": "incomplete", "android.intent-redirect/flowdroid": "incomplete", "android.intent-redirect/llm": "not_applicable", "android.intent-redirect/llm_gap": "not_applicable", "android.manifest-attack/appshark": "not_applicable", "android.manifest-attack/llm": "not_applicable", "android.manifest-attack/llm_gap": "not_applicable", "android.network-risk/appshark": "not_applicable", "android.network-risk/llm": "not_applicable", "android.network-risk/llm_gap": "not_applicable", "android.pending-intent/appshark": "not_applicable", "android.pending-intent/llm": "not_applicable", "android.pending-intent/llm_gap": "not_applicable", "android.permission-risk/appshark": "not_applicable", "android.permission-risk/llm": "not_applicable", "android.permission-risk/llm_gap": "not_applicable", "android.privacy-risk/appshark": "not_applicable", "android.privacy-risk/llm": "not_applicable", "android.privacy-risk/llm_gap": "not_applicable", "android.provider-call-abuse/appshark": "not_applicable", "android.provider-call-abuse/llm": "not_applicable", "android.provider-call-abuse/llm_gap": "not_applicable", "android.provider-grant-uri/appshark": "not_applicable", "android.provider-grant-uri/llm": "not_applicable", "android.provider-grant-uri/llm_gap": "not_applicable", "android.provider-path-traversal/appshark": "not_applicable", "android.provider-path-traversal/llm": "not_applicable", "android.provider-path-traversal/llm_gap": "not_applicable", "android.provider-risk/appshark": "not_applicable", "android.provider-risk/flowdroid": "incomplete", "android.provider-risk/llm": "not_applicable", "android.provider-risk/llm_gap": "not_applicable", "android.provider-sql/appshark": "not_applicable", "android.provider-sql/llm": "not_applicable", "android.provider-sql/llm_gap": "not_applicable", "android.runtime-protection/appshark": "not_applicable", "android.runtime-protection/llm": "not_applicable", "android.runtime-protection/llm_gap": "not_applicable", "android.sdk-risk/appshark": "not_applicable", "android.sdk-risk/llm": "not_applicable", "android.sdk-risk/llm_gap": "not_applicable", "android.sticky-broadcast/appshark": "not_applicable", "android.sticky-broadcast/llm": "not_applicable", "android.sticky-broadcast/llm_gap": "not_applicable", "android.storage-risk/appshark": "not_applicable", "android.storage-risk/llm": "not_applicable", "android.storage-risk/llm_gap": "not_applicable", "android.webview-risk/appshark": "not_applicable", "android.webview-risk/llm": "not_applicable", "android.webview-risk/llm_gap": "not_applicable", "cross_validation": "not_applicable", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 0,
    "stage": "android.intent-redirect/appshark"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
