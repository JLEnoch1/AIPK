# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T133351+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`
- 场景：`android.deeplink-webview`
- 结论：proven=0，suppressed=1，needs_review=1，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=0，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

### fnd_6bba30549ba9f58b6a22 · actionable_static

**An exported Activity with BROWSABLE intent-filter receives external data via DeepLink URI and passes it directly to WebView.loadUrl() without proper validation, allowing arbitrary URL loading.**

- 置信度：`medium`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:12`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:24`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`high`
- LLM 污点流描述：The intent data (Uri) from getIntent().getData() is tainted. The queryParameter2 variable is extracted using data.getQueryParameter('url'), which contains untrusted data from the DeepLink. This value is directly passed to webView.loadUrl() without validation.
- LLM Guard 描述：No guard or sanitizer found
- **修复建议**：Implement proper URL validation before passing to WebView.loadUrl(). Use a fail-closed approach with an allowlist that only allows HTTPS scheme and specific trusted hosts. For example: if (queryParameter2 != null && queryParameter2.startsWith("https://trusted-domain.com/")) { webView.loadUrl(queryParameter2); }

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

### fnd_46ed7b5164c62f78c016 · suppressed

**The application loads URLs from deep link parameters into a WebView without validating the URL scheme or domain, potentially allowing for XSS attacks or phishing.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:13`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:21`

- Guard：`seen_not_proven`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Add proper URL validation before loading in WebView. Check the URL scheme (disallow javascript:, data:, etc.) and validate that the domain matches expected domains. Consider using a whitelist approach for allowed domains and schemes.

### fnd_db7c257c34c75a326243 · needs_review

**The application logs deep link parameters ('marker' and 'url') which could contain sensitive information.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:15`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:15`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Avoid logging sensitive information from deep links. If logging is necessary, sanitize or redact sensitive parameters before logging.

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
