# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260724T165027+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=0，needs_review=0，suppressed=0，inconclusive=1

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将“0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

### fnd_aadeec1cd7d4e5df6f3b · inconclusive

DeepLink 到 WebView 路径分析未完成

- 展示位置：`unavailable:-`
- Guard：`not_evaluated`
- 修复：修复工具链或提高受控资源后重扫；当前结果不能解释为安全。

## Coverage

- 覆盖缺口：`1`
- 阶段摘要：`{"appshark": "incomplete", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 2,
    "stage": "appshark"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
