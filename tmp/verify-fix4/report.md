# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260728T134212+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=1，needs_review=0，suppressed=0，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

### fnd_88b8979a8a6a576d5186 · actionable_static

**外部 DeepLink 数据到达 WebView.loadUrl**

**利用链路**：
1. 入口 dev.ampkit.fixture.vulnerable.MainActivity.onCreate(android.os.Bundle)
2. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）
3. 攻击者数据进入 source 位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:19`
4. 到达危险 API `android.webkit.WebView.loadUrl(java.lang.String)`
5. 危险调用位置 `dev/ampkit/fixture/vulnerable/MainActivity.java:26`

- Guard：`not_seen`
- Guard 策略：`deeplink-webview-allowlist/v1`
- **修复建议**：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

## Coverage

- 覆盖缺口：`1`
- 阶段摘要：`{"android.deeplink-webview/appshark": "complete", "jadx": "degraded", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 0,
    "stage": "jadx"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
