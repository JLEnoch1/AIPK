# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260729T140602+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`
- 场景：`android.deeplink-webview, android.intent-redirect, android.code-security, android.config-risk, android.provider-risk, android.permission-risk, android.manifest-attack, android.implicit-intent, android.pending-intent, android.intent-parse-uri, android.sticky-broadcast, android.provider-sql, android.provider-path-traversal, android.provider-call-abuse, android.provider-grant-uri, android.webview-risk, android.crypto-risk, android.network-risk, android.storage-risk, android.injection-command, android.injection-reflection, android.injection-deserialization, android.injection-xxe, android.injection-zipslip, android.runtime-protection, android.sdk-risk, android.privacy-risk`
- 结论：proven=0，suppressed=0，needs_review=3，heuristic_only=0，not_seen=0，inconclusive=2
- 证据类型：taint_path=1，heuristic=2，manifest=0，llm=0，gap=0，incomplete=2
- 70 项检测矩阵：resolved=70/70，hit=11，not_seen=59，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

## android.deeplink-webview

### fnd_bea9b8629320c3022d5e · needs_review

**外部 DeepLink 数据到达 WebView.loadUrl**

- 位置：`dev/ampkit/fixture/vulnerable/MainActivity.java:19` (exact)
- 证据类型：`static_taint_path`
- 置信度：`medium`
- 方法签名：`dev.ampkit.fixture.vulnerable.MainActivity.onCreate(android.os.Bundle)`

**利用链路**：
1. 入口 dev.ampkit.fixture.vulnerable.MainActivity.onCreate(android.os.Bundle)
2. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）
3. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:19`
4. 到达危险 API `android.webkit.WebView.loadUrl(java.lang.String)`
5. 危险调用位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:26`

- Guard：`not_seen`
- Guard 策略：`deeplink-webview-allowlist/v1`
- **修复建议**：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

## android.intent-redirect

### fnd_ca2b94d6a5db90301468 · inconclusive

**Intent 重定向路径分析未完成**

- 证据类型：`static_incomplete`
- 置信度：`low`

**利用链路**：
1. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）

- Guard：`not_evaluated`
- **修复建议**：修复工具链或提高受控资源后重扫；当前结果不能解释为安全。

## android.code-security

### fnd_8d3c169e70afd6835cc9 · needs_review

**潜在敏感数据被日志打印**

- 位置：`dev/ampkit/fixture/vulnerable/MainActivity.java:21` (exact)
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:21`
2. 危险调用位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:21`

- Guard：`heuristic`
- Guard 策略：`android.code-security`
- **修复建议**：移除生产版本中的敏感日志输出；使用 ProGuard/R8 strip Log.d/Log.v；对日志参数做脱敏处理。

## android.config-risk

## android.provider-risk

### fnd_f94574dd224cecceee58 · inconclusive

**Content Provider 路径分析未完成**

- 证据类型：`static_incomplete`
- 置信度：`low`

**利用链路**：
1. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）

- Guard：`not_evaluated`
- **修复建议**：修复工具链或提高受控资源后重扫；当前结果不能解释为安全。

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

### fnd_0f37e7f4da8b3cdde63e · needs_review

**外部数据用于命令执行 — 可能允许命令注入**

- 位置：`dev/ampkit/fixture/vulnerable/MainActivity.java:18` (exact)
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:18`
2. 危险调用位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:18`

- Guard：`heuristic`
- Guard 策略：`android.injection-command`
- **修复建议**：对命令输入进行白名单验证；避免使用 shell 命令执行。

## android.injection-reflection

## android.injection-deserialization

## android.injection-xxe

## android.injection-zipslip

## android.runtime-protection

## android.sdk-risk

## android.privacy-risk

## Coverage

- 覆盖缺口：`3`
- 阶段摘要：`{"android.code-security/appshark": "not_applicable", "android.code-security/llm": "not_applicable", "android.code-security/llm_gap": "not_applicable", "android.config-risk/appshark": "not_applicable", "android.config-risk/llm": "not_applicable", "android.config-risk/llm_gap": "not_applicable", "android.crypto-risk/appshark": "not_applicable", "android.crypto-risk/llm": "not_applicable", "android.crypto-risk/llm_gap": "not_applicable", "android.deeplink-webview/appshark": "complete", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "not_applicable", "android.deeplink-webview/llm_gap": "not_applicable", "android.implicit-intent/appshark": "not_applicable", "android.implicit-intent/llm": "not_applicable", "android.implicit-intent/llm_gap": "not_applicable", "android.injection-command/appshark": "not_applicable", "android.injection-command/llm": "not_applicable", "android.injection-command/llm_gap": "not_applicable", "android.injection-deserialization/appshark": "not_applicable", "android.injection-deserialization/llm": "not_applicable", "android.injection-deserialization/llm_gap": "not_applicable", "android.injection-reflection/appshark": "not_applicable", "android.injection-reflection/llm": "not_applicable", "android.injection-reflection/llm_gap": "not_applicable", "android.injection-xxe/appshark": "not_applicable", "android.injection-xxe/llm": "not_applicable", "android.injection-xxe/llm_gap": "not_applicable", "android.injection-zipslip/appshark": "not_applicable", "android.injection-zipslip/llm": "not_applicable", "android.injection-zipslip/llm_gap": "not_applicable", "android.intent-parse-uri/appshark": "not_applicable", "android.intent-parse-uri/llm": "not_applicable", "android.intent-parse-uri/llm_gap": "not_applicable", "android.intent-redirect/appshark": "incomplete", "android.intent-redirect/flowdroid": "complete", "android.intent-redirect/llm": "not_applicable", "android.intent-redirect/llm_gap": "not_applicable", "android.manifest-attack/appshark": "not_applicable", "android.manifest-attack/llm": "not_applicable", "android.manifest-attack/llm_gap": "not_applicable", "android.network-risk/appshark": "not_applicable", "android.network-risk/llm": "not_applicable", "android.network-risk/llm_gap": "not_applicable", "android.pending-intent/appshark": "not_applicable", "android.pending-intent/llm": "not_applicable", "android.pending-intent/llm_gap": "not_applicable", "android.permission-risk/appshark": "not_applicable", "android.permission-risk/llm": "not_applicable", "android.permission-risk/llm_gap": "not_applicable", "android.privacy-risk/appshark": "not_applicable", "android.privacy-risk/llm": "not_applicable", "android.privacy-risk/llm_gap": "not_applicable", "android.provider-call-abuse/appshark": "not_applicable", "android.provider-call-abuse/llm": "not_applicable", "android.provider-call-abuse/llm_gap": "not_applicable", "android.provider-grant-uri/appshark": "not_applicable", "android.provider-grant-uri/llm": "not_applicable", "android.provider-grant-uri/llm_gap": "not_applicable", "android.provider-path-traversal/appshark": "not_applicable", "android.provider-path-traversal/llm": "not_applicable", "android.provider-path-traversal/llm_gap": "not_applicable", "android.provider-risk/appshark": "incomplete", "android.provider-risk/flowdroid": "complete", "android.provider-risk/llm": "not_applicable", "android.provider-risk/llm_gap": "not_applicable", "android.provider-sql/appshark": "not_applicable", "android.provider-sql/llm": "not_applicable", "android.provider-sql/llm_gap": "not_applicable", "android.runtime-protection/appshark": "not_applicable", "android.runtime-protection/llm": "not_applicable", "android.runtime-protection/llm_gap": "not_applicable", "android.sdk-risk/appshark": "not_applicable", "android.sdk-risk/llm": "not_applicable", "android.sdk-risk/llm_gap": "not_applicable", "android.sticky-broadcast/appshark": "not_applicable", "android.sticky-broadcast/llm": "not_applicable", "android.sticky-broadcast/llm_gap": "not_applicable", "android.storage-risk/appshark": "not_applicable", "android.storage-risk/llm": "not_applicable", "android.storage-risk/llm_gap": "not_applicable", "android.webview-risk/appshark": "not_applicable", "android.webview-risk/llm": "not_applicable", "android.webview-risk/llm_gap": "not_applicable", "cross_validation": "not_applicable", "jadx": "degraded", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 0,
    "stage": "android.intent-redirect/appshark"
  },
  {
    "error_count": 0,
    "stage": "android.provider-risk/appshark"
  },
  {
    "error_count": 0,
    "stage": "jadx"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
