# AMPKIT 静态扫描报告

- Scan ID：`scan-20260807T165113+0800`
- 运行状态：`COMPLETED`
- APK SHA-256：`342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`
- 场景：`android.deeplink-webview, android.intent-redirect`
- 结论：actionable_static=1，proven=0，suppressed=0，needs_review=0，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=0，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

### android.deeplink-webview

### fnd_95257655c5c709d5cdcb · 外部 DeepLink 数据到达 WebView.loadUrl

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`actionable_static`
- 证据类型：`static_taint_path`
- 置信度：`high`
- 交叉验证：`corroborated` — AppShark and FlowDroid both report this finding (tool↔tool agreement)

#### Description + Impact

- **Description**：外部 DeepLink 数据可能进入 WebView 加载流程，且未能证明存在完整的 scheme、host 与路径白名单约束。攻击者可构造链接诱导应用加载非预期页面。
- **Impact**：加载非预期 URL，导致钓鱼、脚本执行或敏感数据暴露。

#### Evidence

##### 代码片段

**Source** — `dev/ampkit/fixture/vulnerable/MainActivity.java:18`

```java
   14       protected void onCreate(Bundle bundle) {
   15           super.onCreate(bundle);
   16           WebView webView = new WebView(this);
   17           setContentView(webView);
   18 >         Uri data = getIntent().getData();
   19           String queryParameter = data == null ? null : data.getQueryParameter("marker");
   20           String queryParameter2 = data != null ? data.getQueryParameter("url") : null;
   21           Log.i(TAG, "event=source fixture=FIX-VULN-001 marker=" + queryParameter + " url=" + queryParameter2);
   22           if (queryParameter2 == null) {
```

**Sink** — `dev/ampkit/fixture/vulnerable/MainActivity.java:26`

```java
   22           if (queryParameter2 == null) {
   23               Log.i(TAG, "event=input_reject fixture=FIX-VULN-001 reason=missing_url");
   24           } else {
   25               Log.i(TAG, "event=sink fixture=FIX-VULN-001 marker=" + queryParameter + " loadUrl=" + queryParameter2);
   26 >             webView.loadUrl(queryParameter2);
   27           }
   28       }
   29   }
```

##### Source → Sink 数据流代码定位

| # | JADX 代码位置 | 包含方法 | 精度 | 传播语句 |
|---:|---|---|---|---|
| 1 | `dev/ampkit/fixture/vulnerable/MainActivity.java:18` | `<dev.ampkit.fixture.vulnerable.MainActivity: void onCreate(android.os.Bundle)>` | `statement` | `$r2 = virtualinvoke $r1.<android.content.Intent: android.net.Uri getData()>()` |
| 2 | `dev/ampkit/fixture/vulnerable/MainActivity.java:14` | `<dev.ampkit.fixture.vulnerable.MainActivity: void onCreate(android.os.Bundle)>` | `method` | `if $r2 == null goto $r5 = new java.lang.StringBuilder` |
| 3 | `dev/ampkit/fixture/vulnerable/MainActivity.java:20` | `<dev.ampkit.fixture.vulnerable.MainActivity: void onCreate(android.os.Bundle)>` | `statement` | `$r4 = virtualinvoke $r2.<android.net.Uri: java.lang.String getQueryParameter(java.lang.String)>("url")` |
| 4 | `dev/ampkit/fixture/vulnerable/MainActivity.java:26` | `<dev.ampkit.fixture.vulnerable.MainActivity: void onCreate(android.os.Bundle)>` | `statement` | `virtualinvoke $r7.<android.webkit.WebView: void loadUrl(java.lang.String)>($r4)` |

##### API 追踪

1. `<dev.ampkit.fixture.vulnerable.MainActivity: void onCreate(android.os.Bundle)>`
2. `$r2 = virtualinvoke $r1.<android.content.Intent: android.net.Uri getData()>()`
3. `$r2`
4. `<dev.ampkit.fixture.vulnerable.MainActivity: void onCreate(android.os.Bundle)>->$r2`
5. `<dev.ampkit.fixture.vulnerable.MainActivity: void onCreate(android.os.Bundle)>->$r4`
6. `<android.webkit.WebView: void loadUrl(java.lang.String)>`
7. `virtualinvoke $r7.<android.webkit.WebView: void loadUrl(java.lang.String)>($r4)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`deeplink-webview-allowlist/v1`
- 原始证据引用：`["stage/android.deeplink-webview/flowdroid/results.json", "stage/semgrep/results.json", "stage/android.deeplink-webview/judge/guard-traces.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 仅允许业务需要的 https host。
3. 校验失败立即返回，并复测本场景。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## Coverage

- 覆盖缺口：`0`
- 阶段摘要：`{"android.deeplink-webview/appshark": "complete", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "not_applicable", "android.deeplink-webview/llm_gap": "not_applicable", "android.intent-redirect/appshark": "complete", "android.intent-redirect/flowdroid": "complete", "android.intent-redirect/llm": "not_applicable", "android.intent-redirect/llm_gap": "not_applicable", "cross_validation": "complete", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[]
```

完整 coverage 与错误明细见 `coverage.json`。
