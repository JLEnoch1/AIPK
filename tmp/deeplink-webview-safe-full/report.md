# AMPKIT 静态扫描报告

- Scan ID：`scan-20260807T165256+0800`
- 运行状态：`COMPLETED`
- APK SHA-256：`159ded662c5e9ac42e28dfca0f04889d17a44a0603fb2b33854317c087f4b77c`
- 场景：`android.deeplink-webview, android.intent-redirect`
- 结论：actionable_static=0，proven=0，suppressed=1，needs_review=0，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=0，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

### android.deeplink-webview

### fnd_26653b58963b466f9d8e · DeepLink 数据流已被 fail-closed allowlist 控制

- **Severity**：`Info`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`suppressed`
- 证据类型：`static_taint_path`
- 置信度：`medium`
- 交叉验证：`corroborated` — AppShark and FlowDroid both report this finding (tool↔tool agreement)

#### Description + Impact

- **Description**：外部 DeepLink 数据可能进入 WebView 加载流程，且未能证明存在完整的 scheme、host 与路径白名单约束。攻击者可构造链接诱导应用加载非预期页面。
- **Impact**：加载非预期 URL，导致钓鱼、脚本执行或敏感数据暴露。

#### Evidence

##### 代码片段

**Source** — `dev/ampkit/fixture/safe/MainActivity.java:20`

```java
   16       protected void onCreate(Bundle bundle) {
   17           super.onCreate(bundle);
   18           WebView webView = new WebView(this);
   19           setContentView(webView);
   20 >         Uri data = getIntent().getData();
   21           String queryParameter = data == null ? null : data.getQueryParameter("marker");
   22           String queryParameter2 = data != null ? data.getQueryParameter("url") : null;
   23           Log.i(TAG, "event=source fixture=FIX-SAFE-001 marker=" + queryParameter + " url=" + queryParameter2);
   24           if (queryParameter2 == null) {
```

**Sink** — `dev/ampkit/fixture/safe/MainActivity.java:33`

```java
   29           if (!(ALLOWED_SCHEME.equals(uri.getScheme()) && ALLOWED_HOST.equals(uri.getHost()))) {
   30               Log.i(TAG, "event=guard_reject fixture=FIX-SAFE-001 marker=" + queryParameter + " reason=scheme_or_host_not_allowlisted url=" + queryParameter2);
   31           } else {
   32               Log.i(TAG, "event=sink fixture=FIX-SAFE-001 marker=" + queryParameter + " loadUrl=" + queryParameter2);
   33 >             webView.loadUrl(queryParameter2);
   34           }
   35       }
   36   }
```

##### Source → Sink 数据流代码定位

| # | JADX 代码位置 | 包含方法 | 精度 | 传播语句 |
|---:|---|---|---|---|
| 1 | `dev/ampkit/fixture/safe/MainActivity.java:20` | `<dev.ampkit.fixture.safe.MainActivity: void onCreate(android.os.Bundle)>` | `statement` | `$r2 = virtualinvoke $r1.<android.content.Intent: android.net.Uri getData()>()` |
| 2 | `dev/ampkit/fixture/safe/MainActivity.java:16` | `<dev.ampkit.fixture.safe.MainActivity: void onCreate(android.os.Bundle)>` | `method` | `if $r2 == null goto $r5 = new java.lang.StringBuilder` |
| 3 | `dev/ampkit/fixture/safe/MainActivity.java:22` | `<dev.ampkit.fixture.safe.MainActivity: void onCreate(android.os.Bundle)>` | `statement` | `$r4 = virtualinvoke $r2.<android.net.Uri: java.lang.String getQueryParameter(java.lang.String)>("url")` |
| 4 | `dev/ampkit/fixture/safe/MainActivity.java:33` | `<dev.ampkit.fixture.safe.MainActivity: void onCreate(android.os.Bundle)>` | `statement` | `virtualinvoke $r8.<android.webkit.WebView: void loadUrl(java.lang.String)>($r4)` |

##### API 追踪

1. `<dev.ampkit.fixture.safe.MainActivity: void onCreate(android.os.Bundle)>`
2. `$r2 = virtualinvoke $r1.<android.content.Intent: android.net.Uri getData()>()`
3. `$r2`
4. `<dev.ampkit.fixture.safe.MainActivity: void onCreate(android.os.Bundle)>->$r2`
5. `<dev.ampkit.fixture.safe.MainActivity: void onCreate(android.os.Bundle)>->$r4`
6. `<android.webkit.WebView: void loadUrl(java.lang.String)>`
7. `virtualinvoke $r8.<android.webkit.WebView: void loadUrl(java.lang.String)>($r4)`
8. `$r4`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`proven`
- Guard 策略：`deeplink-webview-allowlist/v1`
- 原始证据引用：`["stage/android.deeplink-webview/flowdroid/results.json", "stage/semgrep/results.json", "stage/android.deeplink-webview/judge/guard-traces.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 仅允许业务需要的 https host。
3. 校验失败立即返回，并复测本场景。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`0.0` (Info)
- **Vector**：`Not scored`
- **说明**：该记录不是已建立利用条件的漏洞，CVSS Base Score 不适用。

## Coverage

- 覆盖缺口：`0`
- 阶段摘要：`{"android.deeplink-webview/appshark": "complete", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "not_applicable", "android.deeplink-webview/llm_gap": "not_applicable", "android.intent-redirect/appshark": "complete", "android.intent-redirect/flowdroid": "complete", "android.intent-redirect/llm": "not_applicable", "android.intent-redirect/llm_gap": "not_applicable", "cross_validation": "complete", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[]
```

完整 coverage 与错误明细见 `coverage.json`。
