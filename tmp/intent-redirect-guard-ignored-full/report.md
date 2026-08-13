# AMPKIT 静态扫描报告

- Scan ID：`scan-20260807T170532+0800`
- 运行状态：`COMPLETED`
- APK SHA-256：`a1ae7a0b09e95be26fd39d1a56fd7a5476a3085c54bf4cbbc6cfbd29734034e5`
- 场景：`android.deeplink-webview, android.intent-redirect`
- 结论：actionable_static=0，proven=0，suppressed=0，needs_review=1，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=0，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

### android.intent-redirect

### fnd_b8e4763c45c17ca90016 · Intent 重定向路径存在 guard，但 guard 未能证明有效

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_taint_path`
- 置信度：`medium`

#### Description + Impact

- **Description**：外部可控 Intent 可能被应用再次转发，目标包名或组件未被可靠固定，从而启动非预期组件或绕过原有入口限制。
- **Impact**：启动非预期组件，或绕过组件入口的权限与业务校验。

#### Evidence

##### 代码片段

**Source** — `dev/ampkit/fixture/guardignored/GuardIgnoredActivity.java:14`

```java
   10   
   11       @Override // android.app.Activity
   12       protected void onCreate(Bundle bundle) {
   13           super.onCreate(bundle);
   14 >         Intent intent = getIntent();
   15           intent.setPackage(TRUSTED_PACKAGE);
   16           isTargetAllowed(intent);
   17           startActivity(intent);
   18       }
```

**Sink** — `dev/ampkit/fixture/guardignored/GuardIgnoredActivity.java:17`

```java
   13           super.onCreate(bundle);
   14           Intent intent = getIntent();
   15           intent.setPackage(TRUSTED_PACKAGE);
   16           isTargetAllowed(intent);
   17 >         startActivity(intent);
   18       }
   19   
   20       private boolean isTargetAllowed(Intent intent) {
   21           return intent.getPackage() != null;
```

##### Source → Sink 数据流代码定位

| # | JADX 代码位置 | 包含方法 | 精度 | 传播语句 |
|---:|---|---|---|---|
| 1 | `dev/ampkit/fixture/guardignored/GuardIgnoredActivity.java:14` | `<dev.ampkit.fixture.guardignored.GuardIgnoredActivity: void onCreate(android.os.Bundle)>` | `statement` | `$r0 = virtualinvoke this.<dev.ampkit.fixture.guardignored.GuardIgnoredActivity: android.content.Intent getIntent()>()` |
| 2 | `dev/ampkit/fixture/guardignored/GuardIgnoredActivity.java:17` | `<dev.ampkit.fixture.guardignored.GuardIgnoredActivity: void onCreate(android.os.Bundle)>` | `statement` | `virtualinvoke this.<dev.ampkit.fixture.guardignored.GuardIgnoredActivity: void startActivity(android.content.Intent)>($r0)` |

##### API 追踪

1. `<dev.ampkit.fixture.guardignored.GuardIgnoredActivity: void onCreate(android.os.Bundle)>`
2. `$r0 = virtualinvoke this.<dev.ampkit.fixture.guardignored.GuardIgnoredActivity: android.content.Intent getIntent()>()`
3. `$r0`
4. `<dev.ampkit.fixture.guardignored.GuardIgnoredActivity: void onCreate(android.os.Bundle)>->$r0`
5. `<android.content.Context: void startActivity(android.content.Intent)>`
6. `virtualinvoke this.<dev.ampkit.fixture.guardignored.GuardIgnoredActivity: void startActivity(android.content.Intent)>($r0)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`intent-target-allowlist/v1`
- 原始证据引用：`["stage/android.intent-redirect/flowdroid/results.json", "stage/semgrep/results.json", "stage/android.intent-redirect/judge/guard-traces.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 使用 setPackage/setComponent 限定目标组件，或添加签名级 permission 保护入口。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.6` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:R/S:U/C:L/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## Coverage

- 覆盖缺口：`0`
- 阶段摘要：`{"android.deeplink-webview/appshark": "complete", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "not_applicable", "android.deeplink-webview/llm_gap": "not_applicable", "android.intent-redirect/appshark": "complete", "android.intent-redirect/flowdroid": "complete", "android.intent-redirect/llm": "not_applicable", "android.intent-redirect/llm_gap": "not_applicable", "cross_validation": "complete", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[]
```

完整 coverage 与错误明细见 `coverage.json`。
