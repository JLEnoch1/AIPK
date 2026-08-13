# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T133641+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`09b58b4d3af51a22316ff8d8501f68fdd9ff33edab19db596bdf8cc1a4372e37`
- 场景：`android.deeplink-webview`
- 结论：proven=0，suppressed=2，needs_review=1，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=0，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

### fnd_b67846fbbc55f22c83b1 · suppressed

**Exported Activity with BROWSABLE intent-filter extracts URL from deep link via query parameter and passes it directly to WebView.loadUrl() without using the return value of the isAllowed() guard method.**

- 置信度：`medium`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/guardignored/MainActivity.java:23`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/guardignored/MainActivity.java:30`

- Guard：`seen_not_proven`
- Guard 策略：`android.deeplink-webview`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`high`
- LLM 污点流描述：DeepLink URI containing 'url' query parameter -> extract via getIntent().getData().getQueryParameter('url') -> passed directly to WebView.loadUrl()
- LLM Guard 描述：isAllowed() method checks if URL has scheme 'https' and host 'allowed.invalid'
- **修复建议**：Use the return value of isAllowed() to control whether URL is loaded into WebView, or implement proper validation logic that fails closed.

### fnd_55ca02ed1c543589693f · needs_review

**DeepLink 数据到达 WebView，但 guard 未能证明有效**

- 位置：`dev/ampkit/fixture/guardignored/MainActivity.java:24` (exact)
- 证据类型：`static_taint_path`
- 置信度：`medium`
- 方法签名：`dev.ampkit.fixture.guardignored.MainActivity.onCreate(android.os.Bundle)`

**利用链路**：
1. 入口 dev.ampkit.fixture.guardignored.MainActivity.onCreate(android.os.Bundle)
2. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）
3. 攻击者数据进入 source 位置 `dev/ampkit/fixture/guardignored/MainActivity.java:24`
4. 到达危险 API `android.webkit.WebView.loadUrl(java.lang.String)`
5. 危险调用位置 `dev/ampkit/fixture/guardignored/MainActivity.java:29`

- Guard：`seen_not_proven`
- Guard 策略：`deeplink-webview-allowlist/v1`
- **修复建议**：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

### fnd_0ca9ed84367326199799 · suppressed

**The application performs a security check using isAllowed() but completely ignores its return value, allowing any URL to be loaded into the WebView regardless of whether it passes validation.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/guardignored/MainActivity.java:25`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/guardignored/MainActivity.java:30`

- Guard：`seen_not_proven`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Use the return value of isAllowed() to conditionally load the URL: if (isAllowed(queryParameter)) { webView.loadUrl(queryParameter); }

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
