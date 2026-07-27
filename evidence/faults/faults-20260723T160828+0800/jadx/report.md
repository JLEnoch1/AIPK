# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260723T160828+0800`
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

```json
{
  "gaps": [
    {
      "errors": [
        "ERROR - Incorrect arguments: Unknown option: --definitely-invalid-option\n"
      ],
      "stage": "jadx"
    }
  ],
  "scenario_id": "android.deeplink-webview",
  "schema_version": "coverage/v1",
  "scope": "DeepLink query parameter to WebView.loadUrl only",
  "stages": {
    "appshark": "complete",
    "jadx": "degraded",
    "manifest": "complete",
    "semgrep": "complete"
  }
}
```
