# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260723T165008+0800`
- 运行状态：`COMPLETED_PARTIAL`
- APK SHA-256：`39161ffa49cb22d334e8899a2727467de7cee94af74c953fcd9a1746f22dbcac`
- 场景：`android.deeplink-webview`
- 结论：actionable_static=0，needs_review=0，suppressed=0，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

> 本次存在覆盖缺口，结果为部分完成。不得将“0 finding”解释为不存在风险；详细错误见 `coverage.json`。

## Findings

本场景未产生候选或路径。请结合 coverage 判断；这不是全量安全结论。

## Coverage

- 覆盖缺口：`1`
- 阶段摘要：`{"appshark": "complete", "jadx": "degraded", "manifest": "complete", "semgrep": "complete"}`

```json
[
  {
    "error_count": 1,
    "stage": "jadx"
  }
]
```

完整 coverage 与错误明细见 `coverage.json`。
