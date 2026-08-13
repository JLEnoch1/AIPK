# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T131957+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`
- 场景：`android.deeplink-webview`
- 结论：proven=0，suppressed=1，needs_review=1，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=0，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

### fnd_c69035726d472b5e4fa4 · actionable_static

**An exported Activity with BROWSABLE intent-filter receives external data via DeepLink URI, which flows to WebView.loadUrl() without proper validation.**

- 置信度：`medium`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:20`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:30`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`high`
- LLM 污点流描述：DeepLink URI → getIntent().getData() → getQueryParameter('url') → webView.loadUrl()
- LLM Guard 描述：No validation is performed on the URL before passing it to WebView.loadUrl().
- **修复建议**：Implement proper validation by checking if the URL has an allowed scheme (e.g., https) and an allowed host before passing it to WebView.loadUrl(). Use a fail-closed allowlist approach.

### fnd_09720922d866c16d56c3 · actionable_static

**外部 DeepLink 数据到达 WebView.loadUrl**

- 位置：`dev/ampkit/fixture/vulnerable/MainActivity.java:19` (exact)
- 证据类型：`static_taint_path`
- 置信度：`high`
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

### fnd_09540fd21c7fa1cc9b3b · suppressed

**android.deeplink-webview: Insecure URL Validation detected by LLM**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:19`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:23`

- Guard：`seen_not_proven`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Implement comprehensive URL validation to: 1) Only allow HTTPS protocol, 2) Block javascript:, file:, data: and other dangerous protocols, 3) Validate domain against a whitelist, 4) Configure WebView with security settings like JavaScript disabled unless explicitly needed, 5) Avoid logging sensitive URL parameters or redact them before logging.

### fnd_00dff01d871c6763067f · needs_review

**android.deeplink-webview: Information Leakage through Logging detected by LLM**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:18`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:18`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Sanitize log messages to remove or redact sensitive information. Avoid logging full URLs or authentication tokens. Consider using a logging library that supports data redaction.

## Coverage

- 覆盖缺口：`1`
- 阶段摘要：`{"android.deeplink-webview/appshark": "complete", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "complete", "android.deeplink-webview/llm_gap": "complete", "cross_validation": "complete", "jadx": "degraded", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 0,
    "stage": "jadx"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
