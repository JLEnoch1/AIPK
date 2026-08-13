# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T132257+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`159ded662c5e9ac42e28dfca0f04889d17a44a0603fb2b33854317c087f4b77c`
- 场景：`android.deeplink-webview`
- 结论：proven=0，suppressed=3，needs_review=1，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=0，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

### fnd_0a4391f5cbe8a85d244a · suppressed

**External DeepLink data flows to WebView.loadUrl(), but is properly protected by a validation guard**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/MainActivity.java:16`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/safe/MainActivity.java:29`

- Guard：`seen_not_proven`
- Guard 策略：`android.deeplink-webview`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`high`
- LLM 污点流描述：External data enters via the 'url' query parameter from getIntent().getData(). This parameter is extracted, parsed into a Uri, and then validated before being passed to webView.loadUrl().
- LLM Guard 描述：A fail-closed allowlist checking that the URL scheme is 'https' and the host is 'allowed.invalid' before allowing loadUrl
- **修复建议**：No remediation needed as the input is properly validated. Maintain this guard to prevent potential exploitation.

### fnd_d3785d1849b07db4f677 · suppressed

**DeepLink 数据流已被 fail-closed allowlist 控制**

- 位置：`dev/ampkit/fixture/safe/MainActivity.java:21` (exact)
- 证据类型：`static_taint_path`
- 置信度：`medium`
- 方法签名：`dev.ampkit.fixture.safe.MainActivity.onCreate(android.os.Bundle)`

**利用链路**：
1. 入口 dev.ampkit.fixture.safe.MainActivity.onCreate(android.os.Bundle)
2. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）
3. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/MainActivity.java:21`
4. 到达危险 API `android.webkit.WebView.loadUrl(java.lang.String)`
5. 危险调用位置 `dev/ampkit/fixture/safe/MainActivity.java:33`

- Guard：`proven`
- Guard 策略：`deeplink-webview-allowlist/v1`
- **修复建议**：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

### fnd_a9348fbae42cc4a8e866 · suppressed

**The code validates the initial URL scheme and host but doesn't account for redirects that could bypass the security check.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/MainActivity.java:16`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/safe/MainActivity.java:32`

- Guard：`seen_not_proven`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Override WebViewClient.shouldOverrideUrlLoading() to validate the final URL after redirects occur, or use a more secure browsing approach that restricts redirects.

### fnd_5706248d3622b9d7525f · needs_review

**The WebView is created without security restrictions, allowing JavaScript execution which could lead to XSS or other attacks.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/MainActivity.java:17`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/safe/MainActivity.java:32`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Configure WebView security settings to disable potentially dangerous features: webView.getSettings().setJavaScriptEnabled(false); webView.getSettings().setAllowFileAccess(false); webView.getSettings().setAllowContentAccess(false); etc.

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
