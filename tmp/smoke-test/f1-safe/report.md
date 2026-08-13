# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T133520+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`159ded662c5e9ac42e28dfca0f04889d17a44a0603fb2b33854317c087f4b77c`
- 场景：`android.deeplink-webview`
- 结论：proven=0，suppressed=3，needs_review=1，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=0，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

### fnd_d3785d1849b07db4f677 · suppressed

**DeepLink 数据流已被 fail-closed allowlist 控制**

- 位置：`dev/ampkit/fixture/safe/MainActivity.java:21` (exact)
- 证据类型：`static_taint_path`
- 置信度：`high`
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

### fnd_82d511296002227fa073 · suppressed

**The app validates that the host is 'allowed.invalid' before loading the URL in WebView, but doesn't account for DNS rebinding attacks where the domain could resolve to a different IP by the time the URL is actually loaded.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/MainActivity.java:15`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/safe/MainActivity.java:25`

- Guard：`seen_not_proven`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Implement IP pinning or network security configuration to prevent connections to unexpected IP addresses. Additionally, consider pre-resolving and caching the IP address during validation and blocking if it changes.

### fnd_18fdf09ae44622313362 · needs_review

**The WebView is created without security settings, potentially allowing JavaScript execution and other unsafe features.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/MainActivity.java:18`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/safe/MainActivity.java:18`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Configure WebView with appropriate security settings, such as disabling JavaScript if not needed, implementing mixed content handling, and setting secure WebSettings parameters.

### fnd_577429d38473aae8e907 · suppressed

**The URL validation only checks scheme and host, but doesn't prevent data URIs, file URIs, or other potentially dangerous URL types.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/MainActivity.java:22`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/safe/MainActivity.java:25`

- Guard：`seen_not_proven`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Add explicit checks to reject data URIs (data://), file URIs (file://), and other non-standard URI types that could potentially execute arbitrary code or access local resources.

## Coverage

- 覆盖缺口：`2`
- 阶段摘要：`{"android.deeplink-webview/appshark": "complete", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "degraded", "android.deeplink-webview/llm_gap": "complete", "cross_validation": "complete", "jadx": "degraded", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 0,
    "stage": "android.deeplink-webview/llm"
  },
  {
    "error_count": 0,
    "stage": "jadx"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
