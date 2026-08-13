# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T131515+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`d0c6e694b121d808429da95b51120fe07a317c977471143a9fdf625326489686`
- 场景：`android.deeplink-webview, android.intent-redirect`
- 结论：proven=0，suppressed=0，needs_review=0，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=0，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

## android.deeplink-webview

### fnd_e4e4e7d49e756b4fc536 · actionable_static

**JumpActivity starts a new activity with the unvalidated incoming intent, potentially allowing malicious data to propagate through the application flow and eventually reach a WebView.loadUrl call.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/JumpActivity.java:10`
2. 到达危险 API `unknown`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Add validation to the incoming intent in JumpActivity to only allow safe actions and parameters. Explicitly filter out potentially dangerous values before forwarding the intent to another activity.

## android.intent-redirect

### fnd_a4c50c6e99de7a22581a · actionable_static

**The exported JumpActivity receives an external Intent and directly passes it to startActivity() without constraining the target component, allowing any application to launch arbitrary components within the vulnerable app.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/JumpActivity.java:6`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/vulnerable/JumpActivity.java:6`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`high`
- LLM 污点流描述：The Intent is retrieved directly from the source via getIntent() and immediately passed to startActivity() without any sanitization.
- LLM Guard 描述：No guard found. The Intent is directly passed to startActivity() without protection.
- **修复建议**：Add protection such as setPackage() or setComponent() using a compile-time constant, or implement a signature-level permission check that is fail-closed.

### fnd_e9b354b9c9afedf8e31d · actionable_static

**外部 Intent 对象通过 startActivity 传递到非预期组件**

- 位置：`dev/ampkit/fixture/vulnerable/JumpActivity.java:11` (exact)
- 证据类型：`static_taint_path`
- 置信度：`medium`
- 方法签名：`dev.ampkit.fixture.vulnerable.JumpActivity.onCreate(android.os.Bundle)`

**利用链路**：
1. 入口 dev.ampkit.fixture.vulnerable.JumpActivity.onCreate(android.os.Bundle)
2. 外部可通过 Intent 触发（exported Activity）
3. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/JumpActivity.java:11`
4. 到达危险 API `android.content.Context.startActivity(android.content.Intent)`
5. 危险调用位置 `dev/ampkit/fixture/vulnerable/JumpActivity.java:11`

- Guard：`not_seen`
- Guard 策略：`intent-target-allowlist/v1`
- **修复建议**：使用 setPackage/setComponent 限定目标组件，或添加签名级 permission 保护入口。

## Coverage

- 覆盖缺口：`3`
- 阶段摘要：`{"android.deeplink-webview/appshark": "not_applicable", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "degraded", "android.deeplink-webview/llm_gap": "complete", "android.intent-redirect/appshark": "complete", "android.intent-redirect/flowdroid": "complete", "android.intent-redirect/llm": "complete", "android.intent-redirect/llm_gap": "degraded", "cross_validation": "degraded", "jadx": "degraded", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 0,
    "stage": "android.deeplink-webview/llm"
  },
  {
    "error_count": 0,
    "stage": "jadx"
  },
  {
    "error_count": 0,
    "stage": "android.intent-redirect/llm_gap"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
