# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T135942+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63`
- 场景：`android.deeplink-webview, android.intent-redirect`
- 结论：proven=0，suppressed=0，needs_review=4，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=0，heuristic=2，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

## android.deeplink-webview

### fnd_5ae4501a380eeb73f084 · needs_review

**DeepLink 到 WebView 路径分析需人工审查**

- 位置：`androidx/core/content/FileProvider.java:315` (approximate)
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

**利用链路**：
1. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）

- Guard：`heuristic`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

### fnd_301160c3fe840bfca655 · actionable_static

**The media components handle Uri data from various sources, including potentially untrusted sources like deep links, without proper validation. These Uri values could later be used in a WebView context, leading to potential XSS or content spoofing attacks.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/MediaDescriptionCompat.java:120`
2. 到达危险 API `WebView.loadUrl or similar`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Add proper validation for Uri data in media components. Only allow specific safe schemes (e.g., 'http', 'https', 'file' with restrictions). Implement content security policies if loading these Uri values in WebView contexts. Sanitize any string data that might be displayed in WebView contexts.

### fnd_2dd91aa69bfcf1fb1eeb · needs_review

**Bundles containing untrusted data are passed through multiple media components without sanitization. These Bundles can contain arbitrary data that might be used in WebView contexts.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/session/MediaControllerCompat.java:678`
2. 到达危险 API `WebView.loadUrl or similar`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Implement proper validation and sanitization of Bundle data at each layer before propagation. Only allow specific, safe keys and values to be passed through the system.

## android.intent-redirect

### fnd_c83d4591c77451a4d14b · needs_review

**Intent 重定向路径分析需人工审查**

- 位置：`androidx/core/app/ShareCompat.java:170` (approximate)
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

**利用链路**：
1. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）

- Guard：`heuristic`
- Guard 策略：`android.intent-redirect`
- **修复建议**：使用 setPackage/setComponent 限定目标组件，或添加签名级 permission 保护入口。

### fnd_7ca1afb56c7c4e649d2e · actionable_static

**The service component is used directly without additional validation to ensure it's a trusted component, which could allow an attacker to redirect the connection to a malicious service.**

- 置信度：`low`

**利用链路**：
1. 到达危险 API `MediaBrowserImplBase.connect()`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- **修复建议**：Add validation to ensure the service component is a trusted component before using it to bind to the service. This could involve checking the component against a list of trusted components or verifying the package signature of the component.

### fnd_00dfdc68d06a6654a813 · needs_review

**The code uses Bundle.getParcelable() without proper validation of the unparceled objects, which could lead to security issues if malicious data is provided.**

- 置信度：`low`

**利用链路**：
1. 到达危险 API `fromMediaDescription()`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- **修复建议**：Add validation for all unparceled objects, especially those that might be used in security-sensitive operations.

## Coverage

- 覆盖缺口：`2`
- 阶段摘要：`{"android.deeplink-webview/appshark": "degraded", "android.deeplink-webview/flowdroid": "incomplete", "android.deeplink-webview/llm": "degraded", "android.deeplink-webview/llm_gap": "complete", "android.intent-redirect/appshark": "degraded", "android.intent-redirect/flowdroid": "incomplete", "android.intent-redirect/llm": "degraded", "android.intent-redirect/llm_gap": "complete", "cross_validation": "complete", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 0,
    "stage": "android.deeplink-webview/llm"
  },
  {
    "error_count": 0,
    "stage": "android.intent-redirect/llm"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
