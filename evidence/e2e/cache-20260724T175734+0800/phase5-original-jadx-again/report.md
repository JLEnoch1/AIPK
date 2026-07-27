# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260724T175749+0800`
- 运行状态：`COMPLETED`
- APK SHA-256：`342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=1，needs_review=0，suppressed=0，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

### fnd_88b8979a8a6a576d5186 · actionable_static

外部 DeepLink 数据到达 WebView.loadUrl

- 展示位置：`dev/ampkit/fixture/vulnerable/MainActivity.java:26`
- Guard：`not_seen`
- 修复：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

## Coverage

- 覆盖缺口：`0`
- 阶段摘要：`{"android.deeplink-webview/appshark": "complete", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[]
```

完整 coverage 与错误明细见 `coverage.json`。
