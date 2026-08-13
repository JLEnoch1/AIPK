# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T102250+0800`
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

### fnd_bf2bbbabb53d72c8a181 · actionable_static

**JumpActivity receives a deep link intent and immediately forwards it to another activity without validation, potentially allowing untrusted data to reach a WebView.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/JumpActivity.java:10`
2. 到达危险 API `Unknown`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Add validation to JumpActivity.onCreate to check the intent data before passing it to another activity. Ensure only trusted URLs are allowed to be loaded in WebView.

## android.intent-redirect

### fnd_139203673722951a66d1 · actionable_static

**The exported JumpActivity directly uses the received Intent to start another activity without constraining the target component, which could allow an attacker to launch any exported component in the app or other apps.**

- 置信度：`medium`

**利用链路**：
1. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/JumpActivity.java:12`
2. 到达危险 API `onCreate`
3. 危险调用位置 `dev/ampkit/fixture/vulnerable/JumpActivity.java:12`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`high`
- LLM 污点流描述：The Intent is received externally (from the system when another app starts this activity), retrieved via getIntent(), and then passed directly to startActivity() without any validation or constraints.
- LLM Guard 描述：No guard found
- **修复建议**：Add a constraint to the Intent before passing it to startActivity(), such as using setPackage() with the app's package name as a compile-time constant, or using setComponent() to specify the exact target component. Alternatively, implement a signature-level permission check if appropriate.

### fnd_e9b354b9c9afedf8e31d · actionable_static

**外部 Intent 对象通过 startActivity 传递到非预期组件**

- 文件：`dev/ampkit/fixture/vulnerable/JumpActivity.java`
- 证据类型：`static_taint_path`
- 置信度：`high`
- 方法签名：`dev.ampkit.fixture.vulnerable.JumpActivity.onCreate(android.os.Bundle)`

**利用链路**：
1. 入口 dev.ampkit.fixture.vulnerable.JumpActivity.onCreate(android.os.Bundle)
2. 外部可通过 Intent 触发（exported Activity）
3. 到达危险 API `android.content.Context.startActivity(android.content.Intent)`
4. 危险调用位置 `dev/ampkit/fixture/vulnerable/JumpActivity.java:11`

- Guard：`not_seen`
- Guard 策略：`intent-target-allowlist/v1`
- **修复建议**：使用 setPackage/setComponent 限定目标组件，或添加签名级 permission 保护入口。

## Coverage

- 覆盖缺口：`3`
- 阶段摘要：`{"android.deeplink-webview/appshark": "not_applicable", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "degraded", "android.deeplink-webview/llm_gap": "complete", "android.intent-redirect/appshark": "complete", "android.intent-redirect/flowdroid": "complete", "android.intent-redirect/llm": "complete", "android.intent-redirect/llm_gap": "degraded", "cross_validation": "complete", "jadx": "degraded", "manifest": "complete", "semgrep": "complete"}`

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
