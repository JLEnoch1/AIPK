# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260723T160102+0800`
- APK SHA-256：`159ded662c5e9ac42e28dfca0f04889d17a44a0603fb2b33854317c087f4b77c`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=0，needs_review=0，suppressed=1，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

### fnd_c9bf65990dfa5715f099 · suppressed

DeepLink 数据流已被 fail-closed allowlist 控制

- 展示位置：`/Users/zcy/Documents/AIPK/.ampkit-cache/jadx/47c587796a02df75a12a/sources/dev/ampkit/fixture/safe/MainActivity.java:33`
- Guard：`proven`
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
