# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T133805+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`b2ebec4301458c15504f41f6ddfce30d8663a375ebb4ec5004c5e8fd351ca231`
- 场景：`android.deeplink-webview, android.intent-redirect`
- 结论：proven=0，suppressed=3，needs_review=0，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=0，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

## android.deeplink-webview

### fnd_383e0131d0d3d946131d · suppressed

**The SafeJumpActivity does not properly validate the intent data before starting another activity. The isTargetAllowed method only checks if the package is not null, but the code sets the package to a trusted package before the check, making the security check ineffective. This could allow external deep link data to reach WebView.loadUrl if the intent started from this activity eventually leads to a WebView loading a URL.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/SafeJumpActivity.java:11`
2. 到达危险 API `startActivity`
3. 危险调用位置 `dev/ampkit/fixture/safe/SafeJumpActivity.java:16`

- Guard：`seen_not_proven`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Remove the line that sets the package to a trusted value, and perform a proper validation of the intent's data before starting another activity. For example, verify that the package of the incoming intent matches the expected trusted package, rather than setting it to a trusted package.

## android.intent-redirect

### fnd_b8b9bf87c7918aaa3375 · suppressed

**Intent 目标已被 fail-closed allowlist 约束**

- 位置：`dev/ampkit/fixture/safe/SafeJumpActivity.java:14` (exact)
- 证据类型：`static_taint_path`
- 置信度：`high`
- 方法签名：`dev.ampkit.fixture.safe.SafeJumpActivity.onCreate(android.os.Bundle)`

**利用链路**：
1. 入口 dev.ampkit.fixture.safe.SafeJumpActivity.onCreate(android.os.Bundle)
2. 外部可通过 Intent 触发（exported Activity）
3. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/SafeJumpActivity.java:14`
4. 到达危险 API `android.content.Context.startActivity(android.content.Intent)`
5. 危险调用位置 `dev/ampkit/fixture/safe/SafeJumpActivity.java:19`

- Guard：`proven`
- Guard 策略：`intent-target-allowlist/v1`
- **修复建议**：使用 setPackage/setComponent 限定目标组件，或添加签名级 permission 保护入口。

### fnd_a42c5230b9b46cc8e9e2 · suppressed

**The isTargetAllowed() method only checks if the intent's package is not null, not if it's the trusted package. This creates a bypass where the security check is ineffective even after the package is supposedly set to 'com.trusted.app'.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/SafeJumpActivity.java:14`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/safe/SafeJumpActivity.java:19`

- Guard：`seen_not_proven`
- Guard 策略：`android.intent-redirect`
- **修复建议**：Change the isTargetAllowed() method to verify the package is specifically the trusted package: private boolean isTargetAllowed(Intent intent) { return TRUSTED_PACKAGE.equals(intent.getPackage()); }

## Coverage

- 覆盖缺口：`3`
- 阶段摘要：`{"android.deeplink-webview/appshark": "not_applicable", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "degraded", "android.deeplink-webview/llm_gap": "complete", "android.intent-redirect/appshark": "complete", "android.intent-redirect/flowdroid": "complete", "android.intent-redirect/llm": "degraded", "android.intent-redirect/llm_gap": "complete", "cross_validation": "complete", "jadx": "degraded", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 0,
    "stage": "android.deeplink-webview/llm"
  },
  {
    "error_count": 0,
    "stage": "android.intent-redirect/llm"
  },
  {
    "error_count": 0,
    "stage": "jadx"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
