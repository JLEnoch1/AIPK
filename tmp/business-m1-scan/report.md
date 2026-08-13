# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260731T172133+0800`
- 运行状态：`COMPLETED`
- APK SHA-256：`8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63`
- 场景：`android.deeplink-webview, android.intent-redirect`
- 结论：proven=0，suppressed=0，needs_review=3，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=0，heuristic=2，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

## android.deeplink-webview

### fnd_f557e7eddd36172f6092 · AppLinksActivity is an exported Activity with BROWSABLE intent-filter that receives external DeepLink URIs via getIntent().getData(). The URI host is checked against a configured host value, but the scheme is not validated (no https check). The full URI string (uri.toString()) is passed to H5Activity, which creates a ZcyWebViewFragment that loads the URL in a WebView via loadUrl(). An attacker could craft a deep link with a matching host but using HTTP instead of HTTPS, enabling MITM attacks. Additionally, the WebView has dangerous settings: JavaScript enabled, file access enabled, and allowFileAccessFromFileURLs/allowUniversalAccessFromFileURLs set to true.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：应用使用明文 HTTP 通信，传输数据缺少机密性与完整性保护。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/ui/activity/AppLinksActivity.java:46`

```java
   42           Set<String> queryParameterNames = uri.getQueryParameterNames();
   43           pn1.e(queryParameterNames, "uri.queryParameterNames");
   44           LinkedHashMap linkedHashMap = new LinkedHashMap(z33.b(a0.e(p.s(queryParameterNames, 10)), 16));
   45           for (Object obj : queryParameterNames) {
   46 >             String queryParameter = uri.getQueryParameter((String) obj);
   47               if (queryParameter == null) {
   48                   queryParameter = null;
   49               }
   50               linkedHashMap.put(obj, queryParameter);
```

**Sink** — `cn/gov/zcy/gpcclient/ui/fragments/ZcyWebViewFragment.java:141`

```java
  137               pn1.x("url");
  138           } else {
  139               str = str3;
  140           }
  141 >         zcyWebView2.loadUrl(str);
  142       }
  143   
  144       /* JADX INFO: Access modifiers changed from: private */
  145       public static final void t(String str) {
```

##### API 追踪

1. `onCreate`
2. `llm:外部 DeepLink 数据到达 WebView.loadUrl`
3. `s`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.deeplink-webview`
- 原始证据引用：`["stage/android.deeplink-webview/llm/response.json", "stage/android.deeplink-webview/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 1. Add explicit scheme validation in AppLinksActivity.r() to ensure the URI scheme is 'https' before passing the URL to the WebView: if (!"https".equals(uri.getScheme())) { return。
3. }. 2. Consider validating the full URL against a strict allowlist pattern (scheme + host + allowed paths) rather than just the host. 3. Disable dangerous WebView settings in ZcyWebView: setAllowFileAccessFromFileURLs(false), setAllowUniversalAccessFromFileURLs(false), setAllowFileAccess(false). 4. Disable WebView debugging: WebView.setWebContentsDebuggingEnabled(false) in production builds.。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_5ae4501a380eeb73f084 · DeepLink 到 WebView 路径分析需人工审查

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

#### Description + Impact

- **Description**：外部 DeepLink 数据可能进入 WebView 加载流程，且未能证明存在完整的 scheme、host 与路径白名单约束。攻击者可构造链接诱导应用加载非预期页面。
- **Impact**：加载非预期 URL，导致钓鱼、脚本执行或敏感数据暴露。

#### Evidence

##### 代码片段

**Primary** — `androidx/core/content/FileProvider.java:315`

```java
  311       @NonNull
  312       public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
  313           int i;
  314           File fileForUri = this.mStrategy.getFileForUri(uri);
  315 >         String queryParameter = uri.getQueryParameter(DISPLAYNAME_FIELD);
  316           if (strArr == null) {
  317               strArr = COLUMNS;
  318           }
  319           String[] strArr3 = new String[strArr.length];
```

**Sink** — `cn/gov/zcy/gpcclient/ui/fragments/ZcyWebViewFragment.java:141`

```java
  137               pn1.x("url");
  138           } else {
  139               str = str3;
  140           }
  141 >         zcyWebView2.loadUrl(str);
  142       }
  143   
  144       /* JADX INFO: Access modifiers changed from: private */
  145       public static final void t(String str) {
```

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.deeplink-webview`
- 原始证据引用：`["stage/semgrep/results.json", "stage/appshark/completion.json"]`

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

### fnd_c83d4591c77451a4d14b · Intent 重定向路径分析需人工审查

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

#### Description + Impact

- **Description**：外部可控 Intent 可能被应用再次转发，目标包名或组件未被可靠固定，从而启动非预期组件或绕过原有入口限制。
- **Impact**：启动非预期组件，或绕过组件入口的权限与业务校验。

#### Evidence

##### 代码片段

**Primary** — `androidx/core/app/ShareCompat.java:170`

```java
  166           }
  167   
  168           @NonNull
  169           public Intent createChooserIntent() {
  170 >             return Intent.createChooser(getIntent(), this.mChooserTitle);
  171           }
  172   
  173           @NonNull
  174           Context getContext() {
```

**Sink** — `androidx/core/app/ShareCompat.java:286`

```java
  282               return this;
  283           }
  284   
  285           public void startChooser() {
  286 >             this.mContext.startActivity(createChooserIntent());
  287           }
  288   
  289           @NonNull
  290           public IntentBuilder setChooserTitle(@StringRes int i) {
```

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.intent-redirect`
- 原始证据引用：`["stage/semgrep/results.json", "stage/appshark/completion.json"]`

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
- 阶段摘要：`{"android.deeplink-webview/appshark": "degraded", "android.deeplink-webview/flowdroid": "incomplete", "android.deeplink-webview/llm": "complete", "android.deeplink-webview/llm_gap": "complete", "android.intent-redirect/appshark": "degraded", "android.intent-redirect/flowdroid": "incomplete", "android.intent-redirect/llm": "complete", "android.intent-redirect/llm_gap": "complete", "cross_validation": "complete", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[]
```

完整 coverage 与错误明细见 `coverage.json`。
