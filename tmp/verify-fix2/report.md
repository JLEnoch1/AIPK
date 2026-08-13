# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260728T133944+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`d0c6e694b121d808429da95b51120fe07a317c977471143a9fdf625326489686`
- 场景：`android.deeplink-webview, android.intent-redirect, android.code-security, android.config-risk, android.provider-risk`
- 结论：actionable_static=1，needs_review=0，suppressed=0，inconclusive=3

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将”0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

## android.deeplink-webview

### fnd_d5b62f866c08f4794f7d · inconclusive

**DeepLink 到 WebView 路径分析未完成**

- Guard：`not_evaluated`
- **修复建议**：修复工具链或提高受控资源后重扫；当前结果不能解释为安全。

## android.intent-redirect

### fnd_8d322f02da334ee9c54a · inconclusive

**Intent 重定向路径分析未完成**

- Guard：`not_evaluated`
- **修复建议**：修复工具链或提高受控资源后重扫；当前结果不能解释为安全。

## android.code-security

## android.config-risk

### fnd_735e62698e4e91b52915 · actionable_static

**应用备份开关未关闭（allowBackup=true 或缺失）**

- Guard：`heuristic`
- Guard 策略：`android.config-risk`
- **修复建议**：在 AndroidManifest.xml 中设置 android:allowBackup="false"；防止 adb backup 泄露应用数据。

## android.provider-risk

### fnd_c961ea7b77687a43b12c · inconclusive

**Content Provider 路径分析未完成**

- Guard：`not_evaluated`
- **修复建议**：修复工具链或提高受控资源后重扫；当前结果不能解释为安全。

## Coverage

- 覆盖缺口：`4`
- 阶段摘要：`{"android.code-security/appshark": "not_applicable", "android.config-risk/appshark": "not_applicable", "android.deeplink-webview/appshark": "incomplete", "android.intent-redirect/appshark": "incomplete", "android.provider-risk/appshark": "incomplete", "jadx": "degraded", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 0,
    "stage": "android.deeplink-webview/appshark"
  },
  {
    "error_count": 0,
    "stage": "android.intent-redirect/appshark"
  },
  {
    "error_count": 0,
    "stage": "android.provider-risk/appshark"
  },
  {
    "error_count": 0,
    "stage": "jadx"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
