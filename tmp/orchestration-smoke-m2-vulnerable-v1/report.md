# AMPKIT 静态扫描报告

- Scan ID：`scan-20260803T162702+0800`
- 运行状态：`COMPLETED`
- APK SHA-256：`342215e533d58ee22d1a4e2e053ac07644992d522048749a5dea678e74b3069b`
- 场景：`android.deeplink-webview, android.intent-redirect, android.code-security, android.config-risk, android.provider-risk, android.permission-risk, android.manifest-attack, android.implicit-intent, android.pending-intent, android.intent-parse-uri, android.sticky-broadcast, android.provider-sql, android.provider-path-traversal, android.provider-call-abuse, android.provider-grant-uri, android.webview-risk, android.crypto-risk, android.network-risk, android.storage-risk, android.injection-command, android.injection-reflection, android.injection-deserialization, android.injection-xxe, android.injection-zipslip, android.injection-sql, android.runtime-protection, android.sdk-risk, android.privacy-risk`
- 结论：actionable_static=0，proven=1，suppressed=0，needs_review=1，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=1，heuristic=1，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：resolved=70/70，hit=13，not_seen=57，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

## android.deeplink-webview

### fnd_ab74aee87312b9f4a754 · 外部 DeepLink 数据到达 WebView.loadUrl

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`proven`
- 证据类型：`static_taint_path`
- 置信度：`high`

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
8. `$r4`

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

## android.intent-redirect

## android.code-security

### fnd_8d3c169e70afd6835cc9 · 潜在敏感数据被日志打印

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `dev/ampkit/fixture/vulnerable/MainActivity.java:21`

```java
   17           setContentView(webView);
   18           Uri data = getIntent().getData();
   19           String queryParameter = data == null ? null : data.getQueryParameter("marker");
   20           String queryParameter2 = data != null ? data.getQueryParameter("url") : null;
   21 >         Log.i(TAG, "event=source fixture=FIX-VULN-001 marker=" + queryParameter + " url=" + queryParameter2);
   22           if (queryParameter2 == null) {
   23               Log.i(TAG, "event=input_reject fixture=FIX-VULN-001 reason=missing_url");
   24           } else {
   25               Log.i(TAG, "event=sink fixture=FIX-VULN-001 marker=" + queryParameter + " loadUrl=" + queryParameter2);
```

##### Source → Sink 数据流代码定位

未获得可映射的逐节点代码位置。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 移除生产版本中的敏感日志输出。
3. 使用 ProGuard/R8 strip Log.d/Log.v。
4. 对日志参数做脱敏处理。
5. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
6. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.config-risk

## android.provider-risk

## android.permission-risk

## android.manifest-attack

## android.implicit-intent

## android.pending-intent

## android.intent-parse-uri

## android.sticky-broadcast

## android.provider-sql

## android.provider-path-traversal

## android.provider-call-abuse

## android.provider-grant-uri

## android.webview-risk

## android.crypto-risk

## android.network-risk

## android.storage-risk

## android.injection-command

## android.injection-reflection

## android.injection-deserialization

## android.injection-xxe

## android.injection-zipslip

## android.injection-sql

## android.runtime-protection

## android.sdk-risk

## android.privacy-risk

## Coverage

- 覆盖缺口：`0`
- 阶段摘要：`{"android.code-security/appshark": "not_applicable", "android.code-security/llm": "not_applicable", "android.code-security/llm_gap": "not_applicable", "android.config-risk/appshark": "not_applicable", "android.config-risk/llm": "not_applicable", "android.config-risk/llm_gap": "not_applicable", "android.crypto-risk/appshark": "not_applicable", "android.crypto-risk/llm": "not_applicable", "android.crypto-risk/llm_gap": "not_applicable", "android.deeplink-webview/appshark": "complete", "android.deeplink-webview/flowdroid": "complete", "android.deeplink-webview/llm": "not_applicable", "android.deeplink-webview/llm_gap": "not_applicable", "android.implicit-intent/appshark": "complete", "android.implicit-intent/flowdroid": "complete", "android.implicit-intent/llm": "not_applicable", "android.implicit-intent/llm_gap": "not_applicable", "android.injection-command/appshark": "complete", "android.injection-command/flowdroid": "complete", "android.injection-command/llm": "not_applicable", "android.injection-command/llm_gap": "not_applicable", "android.injection-deserialization/appshark": "complete", "android.injection-deserialization/flowdroid": "complete", "android.injection-deserialization/llm": "not_applicable", "android.injection-deserialization/llm_gap": "not_applicable", "android.injection-reflection/appshark": "complete", "android.injection-reflection/flowdroid": "complete", "android.injection-reflection/llm": "not_applicable", "android.injection-reflection/llm_gap": "not_applicable", "android.injection-sql/appshark": "complete", "android.injection-sql/flowdroid": "complete", "android.injection-sql/llm": "not_applicable", "android.injection-sql/llm_gap": "not_applicable", "android.injection-xxe/appshark": "complete", "android.injection-xxe/flowdroid": "complete", "android.injection-xxe/llm": "not_applicable", "android.injection-xxe/llm_gap": "not_applicable", "android.injection-zipslip/appshark": "complete", "android.injection-zipslip/flowdroid": "complete", "android.injection-zipslip/llm": "not_applicable", "android.injection-zipslip/llm_gap": "not_applicable", "android.intent-parse-uri/appshark": "complete", "android.intent-parse-uri/flowdroid": "complete", "android.intent-parse-uri/llm": "not_applicable", "android.intent-parse-uri/llm_gap": "not_applicable", "android.intent-redirect/appshark": "complete", "android.intent-redirect/flowdroid": "complete", "android.intent-redirect/llm": "not_applicable", "android.intent-redirect/llm_gap": "not_applicable", "android.manifest-attack/appshark": "not_applicable", "android.manifest-attack/llm": "not_applicable", "android.manifest-attack/llm_gap": "not_applicable", "android.network-risk/appshark": "not_applicable", "android.network-risk/llm": "not_applicable", "android.network-risk/llm_gap": "not_applicable", "android.pending-intent/appshark": "not_applicable", "android.pending-intent/llm": "not_applicable", "android.pending-intent/llm_gap": "not_applicable", "android.permission-risk/appshark": "not_applicable", "android.permission-risk/llm": "not_applicable", "android.permission-risk/llm_gap": "not_applicable", "android.privacy-risk/appshark": "not_applicable", "android.privacy-risk/llm": "not_applicable", "android.privacy-risk/llm_gap": "not_applicable", "android.provider-call-abuse/appshark": "not_applicable", "android.provider-call-abuse/llm": "not_applicable", "android.provider-call-abuse/llm_gap": "not_applicable", "android.provider-grant-uri/appshark": "not_applicable", "android.provider-grant-uri/llm": "not_applicable", "android.provider-grant-uri/llm_gap": "not_applicable", "android.provider-path-traversal/appshark": "complete", "android.provider-path-traversal/flowdroid": "complete", "android.provider-path-traversal/llm": "not_applicable", "android.provider-path-traversal/llm_gap": "not_applicable", "android.provider-risk/appshark": "complete", "android.provider-risk/flowdroid": "complete", "android.provider-risk/llm": "not_applicable", "android.provider-risk/llm_gap": "not_applicable", "android.provider-sql/appshark": "complete", "android.provider-sql/flowdroid": "complete", "android.provider-sql/llm": "not_applicable", "android.provider-sql/llm_gap": "not_applicable", "android.runtime-protection/appshark": "not_applicable", "android.runtime-protection/llm": "not_applicable", "android.runtime-protection/llm_gap": "not_applicable", "android.sdk-risk/appshark": "not_applicable", "android.sdk-risk/llm": "not_applicable", "android.sdk-risk/llm_gap": "not_applicable", "android.sticky-broadcast/appshark": "not_applicable", "android.sticky-broadcast/llm": "not_applicable", "android.sticky-broadcast/llm_gap": "not_applicable", "android.storage-risk/appshark": "not_applicable", "android.storage-risk/llm": "not_applicable", "android.storage-risk/llm_gap": "not_applicable", "android.webview-risk/appshark": "not_applicable", "android.webview-risk/llm": "not_applicable", "android.webview-risk/llm_gap": "not_applicable", "cross_validation": "not_applicable", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[]
```

完整 coverage 与错误明细见 `coverage.json`。
