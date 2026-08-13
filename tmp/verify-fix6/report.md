# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T131306+0800`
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

## android.intent-redirect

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

- 覆盖缺口：`1`
- 阶段摘要：`{"android.deeplink-webview/appshark": "not_applicable", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "not_applicable", "android.deeplink-webview/llm_gap": "not_applicable", "android.intent-redirect/appshark": "complete", "android.intent-redirect/flowdroid": "complete", "android.intent-redirect/llm": "not_applicable", "android.intent-redirect/llm_gap": "not_applicable", "cross_validation": "not_applicable", "jadx": "degraded", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 0,
    "stage": "jadx"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
