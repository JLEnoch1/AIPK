# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260723T165336+0800`
- 运行状态：`COMPLETED`
- APK SHA-256：`0affa7f8465ac43dafe36bfd8c093b2cbcb2ee9c96b8cb0516f364567ed0c544`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=1，needs_review=1，suppressed=0，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

### fnd_b50c2d1bcbf5c68ee453 · actionable_static

外部 DeepLink 数据到达 WebView.loadUrl

- 展示位置：`com/ampkit/sample/VulnerableDeepLinkActivity.java:50`
- Guard：`not_seen`
- 修复：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

### fnd_0efbbc071d00c4cf6cdf · needs_review

DeepLink 数据到达 WebView，但 guard 未能证明有效

- 展示位置：`com/ampkit/sample/GuardedDeepLinkActivity.java:53`
- Guard：`seen_not_proven`
- 修复：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

## Coverage

- 覆盖缺口：`0`
- 阶段摘要：`{"appshark": "complete", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[]
```

完整 coverage 与错误明细见 `coverage.json`。
