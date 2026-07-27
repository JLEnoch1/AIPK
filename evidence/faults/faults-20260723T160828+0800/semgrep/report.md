# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260723T160833+0800`
- APK SHA-256：`342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=1，needs_review=0，suppressed=0，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

### fnd_88b8979a8a6a576d5186 · actionable_static

外部 DeepLink 数据到达 WebView.loadUrl

- 展示位置：`unavailable:-`
- Guard：`not_seen`
- 修复：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

## Coverage

```json
{
  "gaps": [
    {
      "errors": [
        {
          "code": 5,
          "level": "error",
          "message": "Invalid YAML file /Users/zcy/Documents/AIPK/rules/semgrep/invalid.yml:\n\twhile parsing a flow node\n\texpected the node content, but found '<stream end>'\n\t  in \"<file>\", line 6, column 1",
          "type": "SemgrepError"
        },
        {
          "code": 7,
          "level": "error",
          "message": "invalid configuration file found (1 configs were invalid)",
          "type": "SemgrepError"
        }
      ],
      "stage": "semgrep"
    }
  ],
  "scenario_id": "android.deeplink-webview",
  "schema_version": "coverage/v1",
  "scope": "DeepLink query parameter to WebView.loadUrl only",
  "stages": {
    "appshark": "complete",
    "jadx": "complete",
    "manifest": "complete",
    "semgrep": "degraded"
  }
}
```
