# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260728T134238+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`159ded662c5e9ac42e28dfca0f04889d17a44a0603fb2b33854317c087f4b77c`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=0，needs_review=0，suppressed=1，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

### fnd_c9bf65990dfa5715f099 · suppressed

**DeepLink 数据流已被 fail-closed allowlist 控制**

**利用链路**：
1. 入口 dev.ampkit.fixture.safe.MainActivity.onCreate(android.os.Bundle)
2. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）
3. 攻击者数据进入 source 位置 `dev/ampkit/fixture/safe/MainActivity.java:21`
4. 到达危险 API `android.webkit.WebView.loadUrl(java.lang.String)`
5. 危险调用位置 `dev/ampkit/fixture/safe/MainActivity.java:33`

- Guard：`proven`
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
