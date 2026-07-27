# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260723T160045+0800`
- APK SHA-256：`09b58b4d3af51a22316ff8d8501f68fdd9ff33edab19db596bdf8cc1a4372e37`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=0，needs_review=1，suppressed=0，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

### fnd_d02d42044e67fe027349 · needs_review

DeepLink 数据到达 WebView，但 guard 未能证明有效

- 展示位置：`/Users/zcy/Documents/AIPK/.ampkit-cache/jadx/131f882a3b2a30e30048/sources/dev/ampkit/fixture/guardignored/MainActivity.java:29`
- Guard：`seen_not_proven`
- 修复：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

## Coverage

```json
{
  "gaps": [],
  "scenario_id": "android.deeplink-webview",
  "schema_version": "coverage/v1",
  "scope": "DeepLink query parameter to WebView.loadUrl only",
  "stages": {
    "appshark": "complete",
    "jadx": "complete",
    "manifest": "complete",
    "semgrep": "complete"
  }
}
```
