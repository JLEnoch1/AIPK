# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260723T160838+0800`
- APK SHA-256：`342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=0，needs_review=0，suppressed=0，inconclusive=1

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

### fnd_aadeec1cd7d4e5df6f3b · inconclusive

DeepLink 到 WebView 路径分析未完成

- 展示位置：`unavailable:-`
- Guard：`not_evaluated`
- 修复：修复工具链或提高受控资源后重扫；当前结果不能解释为安全。

## Coverage

```json
{
  "gaps": [
    {
      "errors": [
        "AppShark exceeded 1s process timeout",
        "results.json missing"
      ],
      "stage": "appshark"
    }
  ],
  "scenario_id": "android.deeplink-webview",
  "schema_version": "coverage/v1",
  "scope": "DeepLink query parameter to WebView.loadUrl only",
  "stages": {
    "appshark": "incomplete",
    "jadx": "complete",
    "manifest": "complete",
    "semgrep": "complete"
  }
}
```
