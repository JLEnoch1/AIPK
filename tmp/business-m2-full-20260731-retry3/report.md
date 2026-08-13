# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260803T140748+0800`
- 运行状态：`COMPLETED`
- APK SHA-256：`de936a49af460abe72dd`
- 场景：`android.deeplink-webview, android.intent-redirect, android.code-security, android.config-risk, android.provider-risk, android.permission-risk, android.manifest-attack, android.implicit-intent, android.pending-intent, android.intent-parse-uri, android.sticky-broadcast, android.provider-sql, android.provider-path-traversal, android.provider-call-abuse, android.provider-grant-uri, android.webview-risk, android.crypto-risk, android.network-risk, android.storage-risk, android.injection-command, android.injection-reflection, android.injection-deserialization, android.injection-xxe, android.injection-zipslip, android.runtime-protection, android.sdk-risk, android.privacy-risk`
- 结论：proven=0，suppressed=0，needs_review=47，heuristic_only=65，not_seen=0，inconclusive=0
- 证据类型：taint_path=0，heuristic=23，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：resolved=70/70，hit=46，not_seen=24，inconclusive=0

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

## android.deeplink-webview

### fnd_f557e7eddd36172f6092 · AppLinksActivity is an exported Activity with BROWSABLE intent-filter that receives external DeepLink URI data via getIntent().getData(). The URI's host is checked against a configured host, but the scheme is not validated (https is not enforced). The full URI string (uri.toString()) flows through H5Activity to ZcyWebViewFragment where it is loaded via WebView.loadUrl() without enforcing https scheme or a fail-closed allowlist of both scheme and host.

- **Severity**：`High`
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

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `cn/gov/zcy/gpcclient/ui/fragments/ZcyWebViewFragment.java:141`

当前证据包未提供可读取的 JADX 代码片段。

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
2. 1. Add explicit https scheme validation in AppLinksActivity.r() before passing the URL to q(): if (!"https".equals(uri.getScheme())) { return。
3. }. 2. Reconstruct the URL from validated components rather than passing uri.toString() directly. 3. Disable setAllowFileAccessFromFileURLs and setAllowUniversalAccessFromFileURLs in ZcyWebView. 4. Disable WebView.setWebContentsDebuggingEnabled in production builds. 5. Consider using a strict allowlist of both scheme and host before loading any URL in the WebView.。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.intent-redirect

## android.code-security

### fnd_a41ad14a5e87c49e881a · 潜在敏感数据被日志打印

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

**Primary** — `android/support/v4/media/MediaBrowserCompat.java:99`

当前证据包未提供可读取的 JADX 代码片段。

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

### fnd_fdcfebacac7ba38111a2 · 明文凭证存储在 SharedPreferences

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：凭证或令牌通过普通本地存储持久化，未能证明存在加密与访问控制保护。
- **Impact**：本地凭证泄露，进而导致账号或会话被接管。

#### Evidence

##### 代码片段

**Primary** — `cn/sharesdk/framework/PlatformDb.java:126`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 使用 EncryptedSharedPreferences 或安全存储替代明文密码/令牌存储。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_86ab8184423b3852c21e · SQL 查询使用字符串拼接 — 存在 SQL 注入风险

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：SQL 语句或查询结构由字符串拼接构造，可控参数可能改变查询语义。
- **Impact**：查询语义被篡改，造成越权读取、数据修改或服务异常。

#### Evidence

##### 代码片段

**Primary** — `cn/sharesdk/framework/b/a/b.java:69`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 使用参数化查询（rawQuery 带 selectionArgs）替代字符串拼接构造 SQL。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.0` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_2166cc0cf00f62eb8c93 · The MediaBrowserImplBase.dump() method logs sensitive internal state to the system log via Log.d, including mServiceComponent, mCallback, mRootHints, mServiceBinderWrapper, mCallbacksMessenger, mRootId, and mMediaSessionToken. The media session token and root hints are particularly sensitive as they could be used to interact with or fingerprint the media session. The dump() method is called during connect() and disconnect() when DEBUG (Log.isLoggable) is enabled, which can be activated at runtime via 'adb shell setprop log.tag.MediaBrowserCompat DEBUG'.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/MediaBrowserCompat.java:928`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `android/support/v4/media/MediaBrowserCompat.java:936`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `dump`
2. `llm:sensitive-data-logging`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/android.code-security/llm/response.json", "stage/android.code-security/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove the dump() method or replace Log.d calls with a conditional that is stripped in release builds (e.g., using BuildConfig.DEBUG). Avoid logging media session tokens, root IDs, and binder/messenger references. Use Timber or a similar library that can be configured to strip debug logs in production.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_4bbb423597b32ddad0e8 · ActivityResultRegistry.unregister() logs pending activity results via Log.w when dropping them. The mParsedPendingResults and mPendingResults may contain sensitive data such as authentication tokens, personal information, or Intent contents that were being awaited by the application. This data is written to the system log without any redaction.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `androidx/activity/result/ActivityResultRegistry.java:227`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/activity/result/ActivityResultRegistry.java:231`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `unregister`
2. `llm:sensitive-data-logging`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/android.code-security/llm/response.json", "stage/android.code-security/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove the actual result values from the log messages. Log only the request key and a generic message like 'Dropping pending result for request key' without including the result data. If debugging is needed, use a conditional debug flag that is stripped in release builds.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_09c8805e0df1973abf78 · AppLocalesStorageHelper.persistLocales() and readLocales() log the application locale string via Log.d. While locale information is generally low-sensitivity, it could reveal user language/region preferences that some users may consider private. The locale string is logged unconditionally in persistLocales and conditionally in readLocales.

- **Severity**：`Low`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `androidx/appcompat/app/AppLocalesStorageHelper.java:107`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/appcompat/app/AppLocalesStorageHelper.java:176`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `persistLocales`
2. `llm:sensitive-data-logging`
3. `readLocales`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/android.code-security/llm/response.json", "stage/android.code-security/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove the locale string from the log message or use a conditional debug flag that is stripped in release builds. Log only that a locale was stored/read, without including the actual value.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_4b002cf69710e48d91fb · ImageCapture.lambda$new$0 logs the ImageProxy object reference via Log.d when discarding an inadvertently acquired image. While the ImageProxy toString() may not directly expose pixel data, it could reveal image metadata (dimensions, format, timestamp) that could be used to infer user activity related to camera usage.

- **Severity**：`Low`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `androidx/camera/core/ImageCapture.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `lambda$new$0`
2. `llm:sensitive-data-logging`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/android.code-security/llm/response.json", "stage/android.code-security/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove the ImageProxy reference from the log message. Log only that an image was discarded, without including the proxy object or its metadata.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_e320eeab7ea1eb97770e · SuggestionsAdapter logs search-related information including cursor column indices, exception messages containing search query data, and error details. The runQueryOnBackgroundThread and changeCursor methods log information that could reveal user search queries.

- **Severity**：`Low`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `androidx/appcompat/widget/SuggestionsAdapter.java:121`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/appcompat/widget/SuggestionsAdapter.java:178`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `changeCursor`
2. `llm:sensitive-data-logging`
3. `getView`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/android.code-security/llm/response.json", "stage/android.code-security/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Use a conditional debug flag that is stripped in release builds. Avoid logging cursor column names, exception messages that may contain search queries, or other user-input data.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_f6d3876eb1feeba4a7fb · Non-DEBUG-gated Log.i() calls in sendCustomAction() error paths log the full Bundle contents (extras) at INFO level. The initial scan only identified the DEBUG-gated dump() method, missing these always-active log statements that leak sensitive Bundle data including action parameters and extras to system logs.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/MediaBrowserCompat.java:520`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `MediaBrowserImplApi21.sendCustomAction`
2. `llm:sensitive_data_logging`
3. `Log.i`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/android.code-security/llm/response.json", "stage/android.code-security/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove Bundle contents from log messages or gate behind DEBUG flag. Log only non-sensitive identifiers: Log.i(TAG, "Remote error sending a custom action: action=" + str)。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_d12a73e0d4510de2e06a · Non-DEBUG-gated Log.i() calls in search() error paths log the user's search query string at INFO level. Search queries can contain personally identifiable information or sensitive content. The initial scan only found the DEBUG-gated dump() method.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/MediaBrowserCompat.java:470`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `MediaBrowserImplApi21.search`
2. `llm:sensitive_data_logging`
3. `Log.i`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/android.code-security/llm/response.json", "stage/android.code-security/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove the search query from log messages or gate behind DEBUG flag: Log.i(TAG, "Remote error searching items")。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_0967dae82c62e714881c · IllegalStateException in MediaBrowserImplBase.sendCustomAction() includes the full Bundle contents in the exception message. Exception messages are typically captured by crash reporting SDKs (e.g., Firebase Crashlytics, Sentry) and may be transmitted to remote servers, exposing sensitive data in the Bundle.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“IllegalStateException in MediaBrowserImplBase.sendCustomAction() includes the full Bundle contents in the exception message. Exception messages are typically captured by crash reporting SDKs (e.g., Firebase Crashlytics, Sentry) and may be transmitted to remote servers, exposing sensitive data in the Bundle.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/MediaBrowserCompat.java:860`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `MediaBrowserImplBase.sendCustomAction`
2. `llm:sensitive_data_in_exception_message`
3. `IllegalStateException constructor`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/android.code-security/llm/response.json", "stage/android.code-security/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove Bundle contents from exception messages: throw new IllegalStateException("Cannot send a custom action because the browser is not connected to the service.")。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_6f8cbcf92cb093d6b7b8 · CustomActionResultReceiver.onReceiveResult() logs the full extras Bundle and result data Bundle at WARN level when an unknown result code is received. This is not gated by DEBUG and leaks potentially sensitive data from media custom action results.

- **Severity**：`Low`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/MediaBrowserCompat.java:330`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `CustomActionResultReceiver.onReceiveResult`
2. `llm:sensitive_data_logging`
3. `Log.w`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/android.code-security/llm/response.json", "stage/android.code-security/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove Bundle contents from log message or gate behind DEBUG: Log.w(TAG, "Unknown result code: " + i)。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_e9865c99110841f0ddc5 · Non-DEBUG-gated Log.i() calls in getItem() error paths log the media item ID at INFO level. While media IDs are less sensitive than full Bundle contents, they can still reveal user behavior and content preferences. The initial scan only found the DEBUG-gated dump() method.

- **Severity**：`Low`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/MediaBrowserCompat.java:410`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `MediaBrowserImplApi21.getItem`
2. `llm:sensitive_data_logging`
3. `Log.i`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.code-security`
- 原始证据引用：`["stage/android.code-security/llm/response.json", "stage/android.code-security/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Gate behind DEBUG or remove the media ID from the log message: Log.i(TAG, "Remote error getting media item")。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.config-risk

### fnd_24eeb7d5353d4135de3f · WebView 忽略 SSL 证书校验

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：证书或主机名校验被绕过，应用可能接受攻击者控制的 TLS 连接。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Primary** — `cn/gov/zcy/gpcclient/views/ZcyWebView.java:55`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 删除 onReceivedSslError 中的 handler.proceed()。
3. 在证书校验失败时调用 handler.cancel()。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_4722ece196fcac2a02e6 · WebView 启用了 JavaScript

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“WebView 启用了 JavaScript”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Primary** — `cn/gov/zcy/gpcclient/views/ZcyWebView.java:93`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 仅在必要时启用 JS。
3. 对外部加载的 WebView 内容考虑禁用 JS 或使用安全沙箱。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_4c45976adc35dad94854 · WebView 暴露 JavaScript 接口

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“WebView 暴露 JavaScript 接口”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Primary** — `com/baidu/location/b/n.java:344`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 仅在加载可信内容时启用 addJavascriptInterface。
3. API 26+ 必须标注 @JavascriptInterface。
4. 评估 JS bridge 是否暴露敏感操作。
5. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
6. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_eef0baced383bab11c5a · ZcyWebView's custom WebViewClient unconditionally calls sslErrorHandler.proceed() in onReceivedSslError, bypassing all SSL certificate validation. This allows man-in-the-middle attacks where an attacker can intercept and modify all HTTPS traffic loaded in the app's primary WebView, including sensitive government procurement data.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：证书或主机名校验被绕过，应用可能接受攻击者控制的 TLS 连接。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/views/ZcyWebView.java:55`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `cn/gov/zcy/gpcclient/views/ZcyWebView.java:56`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onReceivedSslError`
2. `llm:WebView SSL Bypass (handler.proceed())`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Replace sslErrorHandler.proceed() with sslErrorHandler.cancel(). If specific self-signed certificates must be trusted, implement proper certificate pinning by validating the certificate chain against known pinned certificates before calling proceed().。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_d8c0a7faa38cc808e5ba · ShareSDK's WebViewClient shows a dialog on SSL errors that allows users to proceed despite certificate errors. The positive button calls sslErrorHandler.proceed(), effectively bypassing SSL validation. While this requires user interaction, the dialog is easily confused and the proceed option is presented as a valid choice, enabling MITM attacks in social engineering scenarios.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `cn/sharesdk/framework/g.java:107`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `cn/sharesdk/framework/g.java:112`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onReceivedSslError`
2. `llm:WebView SSL Bypass (handler.proceed() with user dialog)`
3. `onClick (anonymous DialogInterface.OnClickListener)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove the option to proceed on SSL errors. Call sslErrorHandler.cancel() unconditionally in onReceivedSslError. If specific certificates must be trusted, use certificate pinning instead of user-facing dialogs.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_b573374cc8baa409ada4 · The Baidu Location SDK calls addJavascriptInterface(new d(), "BaiduLocAssistant") on a WebView, exposing the inner class 'd' to JavaScript. While the methods use @JavascriptInterface annotations and the code checks API level >= 17, the exposed 'sendMessage' method accepts arbitrary string input from JavaScript and processes it to create location request objects, which could be abused to trigger location requests from malicious web content.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“The Baidu Location SDK calls addJavascriptInterface(new d(), "BaiduLocAssistant") on a WebView, exposing the inner class 'd' to JavaScript. While the methods use @JavascriptInterface annotations and the code checks API level >= 17, the exposed 'sendMessage' method accepts arbitrary string input from JavaScript and processes it to create location request objects, which could be abused to trigger location requests from malicious web content.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `com/baidu/location/b/n.java:344`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `a(WebView)`
2. `llm:addJavascriptInterface (exposing Java objects to JS)`
3. `addJavascriptInterface`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Restrict the JavaScript interface to only load trusted, locally-hosted content. Validate all input from JavaScript callbacks. Consider using evaluateJavascript() for communication from native to web instead of addJavascriptInterface for the reverse direction.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_d0c4fed8b62bb5d93bf1 · The Bytedance advertising SDK calls addJavascriptInterface on WebViews with names like 'SDK_INJECT_GLOBAL' and a dynamically-provided string. This exposes Java objects (cw and r classes) to JavaScript, potentially allowing malicious web content loaded in ad WebViews to invoke native methods. The dynamically-named interface (parameter 'str') is particularly concerning as it could be used to inject interfaces with arbitrary names.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“The Bytedance advertising SDK calls addJavascriptInterface on WebViews with names like 'SDK_INJECT_GLOBAL' and a dynamically-provided string. This exposes Java objects (cw and r classes) to JavaScript, potentially allowing malicious web content loaded in ad WebViews to invoke native methods. The dynamically-named interface (parameter 'str') is particularly concerning as it could be used to inject interfaces with arbitrary names.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `com/bytedance/sdk/component/adexpress/up/up.java:173`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `j(SSWebView, xt)`
2. `llm:addJavascriptInterface (exposing Java objects to JS in Bytedance SDK)`
3. `addJavascriptInterface`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Validate all input from JavaScript callbacks. Restrict the JavaScript interface to only load content from trusted ad servers. Use @JavascriptInterface annotations on all exposed methods. Consider using postMessage-based communication instead of addJavascriptInterface.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_f0971bcf82ea500831ec · ZcyWebView enables JavaScript and also enables several dangerous configuration options: setAllowFileAccessFromFileURLs(true), setAllowUniversalAccessFromFileURLs(true), and WebView.setWebContentsDebuggingEnabled(true). The combination of JavaScript enabled with universal file access from file URLs allows any loaded web content to read local files via file:// URIs. The debugging enabled flag allows remote debugging of WebView content, exposing sensitive data and session cookies.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“ZcyWebView enables JavaScript and also enables several dangerous configuration options: setAllowFileAccessFromFileURLs(true), setAllowUniversalAccessFromFileURLs(true), and WebView.setWebContentsDebuggingEnabled(true). The combination of JavaScript enabled with universal file access from file URLs allows any loaded web content to read local files via file:// URIs. The debugging enabled flag allows remote debugging of WebView content, exposing sensitive data and session cookies.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/views/ZcyWebView.java:89`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `cn/gov/zcy/gpcclient/views/ZcyWebView.java:102`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `<init>`
2. `llm:JavaScript Enabled with Dangerous WebView Configuration`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Set setAllowFileAccessFromFileURLs(false) and setAllowUniversalAccessFromFileURLs(false). Only enable WebView debugging in debug builds using BuildConfig.DEBUG. Restrict URLs loaded in the WebView to trusted domains only.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_8e42052122739eae0780 · The inner class `a` in com.baidu.liantian.g.o wraps the platform's default X509TrustManager but overrides checkServerTrusted to silently accept certificates that trigger CertificateExpiredException or CertificateNotYetValidException. Instead of propagating the exception (which would reject the connection), it logs the event and returns normally, allowing the TLS handshake to proceed. This is a subtle bypass: certificate chain validation still runs, but expired or not-yet-valid certificates are explicitly tolerated, enabling man-in-the-middle attacks with expired or not-yet-valid certificates.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `com/baidu/liantian/g/o.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `a.checkServerTrusted`
2. `llm:SSL Certificate Validation Bypass - Expired/Invalid Certificate Acceptance`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove the special-case handling for CertificateExpiredException and CertificateNotYetValidException. All certificate validation failures should cause the connection to be rejected. If clock skew tolerance is needed, implement it via explicit time-window checks rather than by silently accepting invalid certificates.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_35648b763d960440c665 · NoMotionRequest uses a hardcoded HTTP URL (http://face.baidu.com/gate/api/userverifydemo) to transmit face liveness verification data. The pic_file parameter contains base64-encoded face image data sent over an unencrypted connection. An attacker on the network can intercept, read, and modify this biometric data in transit.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：应用使用明文 HTTP 通信，传输数据缺少机密性与完整性保护。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `com/baidu/idl/face/platform/network/NoMotionRequest.java:22`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/baidu/idl/face/platform/network/NoMotionRequest.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `httpUrlConnectionPost`
2. `llm:Cleartext HTTP Transmission of Sensitive Biometric Data`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Change the URL to use HTTPS (https://face.baidu.com/gate/api/userverifydemo). Ensure the server supports HTTPS and implement certificate pinning for the face verification endpoint.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_ae327606409dfc114733 · SecRequest sends a JSON payload containing face image data (base64), ID card number, name, phone number, and IP address over a hardcoded HTTP URL (http://10.145.80.201:8316/api/v3/person/verify_sec). This is a face verification endpoint that transmits highly sensitive personally identifiable information and biometric data entirely in cleartext.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：应用使用明文 HTTP 通信，传输数据缺少机密性与完整性保护。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `com/baidu/idl/face/platform/ui/utils/SecRequest.java:14`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/baidu/idl/face/platform/ui/utils/SecRequest.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `sendMessage`
2. `llm:Cleartext HTTP Transmission of PII and Biometric Data`
3. `requestPost`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove the debug/test endpoint URL entirely. If this endpoint is needed, use HTTPS with a proper domain name and certificate pinning. Never transmit biometric data or PII over unencrypted connections.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_575c4866a9f744006566 · LogRequest uses a hardcoded HTTP URL (http://face.baidu.com/openapi/v2/stat/sdkdata) to send SDK analytics data. While this is less sensitive than face verification data, it still transmits device information over an unencrypted connection, allowing network attackers to intercept and profile users.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `com/baidu/idl/face/platform/network/LogRequest.java:13`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/baidu/idl/face/platform/network/LogRequest.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `httpUrlConnectionPost`
2. `llm:Cleartext HTTP Transmission of SDK Analytics Data`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Change the URL to use HTTPS. Ensure all SDK network communication uses encrypted transport.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_7535566a734a8dff5098 · The AMDC dispatch module in anet.channel.strategy.dispatch.b unconditionally sets a custom HostnameVerifier (f1702b = new c()) on all HTTPS connections for AMDC requests. The class c is not included in the provided source, but the pattern of setting a custom HostnameVerifier on every HTTPS connection is a common indicator of SSL hostname verification bypass. Combined with the fact that this module handles domain resolution/dispatch data, a weak HostnameVerifier would allow MITM attacks on the app's network strategy configuration.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：证书或主机名校验被绕过，应用可能接受攻击者控制的 TLS 连接。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `anet/channel/strategy/dispatch/b.java:17`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `anet/channel/strategy/dispatch/b.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `a(String, Map, int)`
2. `llm:Custom HostnameVerifier Potentially Bypassing SSL Hostname Verification`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Review the implementation of class c to ensure it performs proper hostname verification. If it does not, replace it with the default HostnameVerifier or implement strict verification. Consider using the platform's default hostname verification.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_f6bf476adf40f5f8450a · The AMS common HTTP utility (com.alibaba.sdk.android.ams.common.util.a) follows HTTP redirects recursively up to 3 times. When a redirect response is received (status code 3xx), it extracts the Location header and opens a new connection to that URL. This allows a protocol downgrade attack: an HTTPS request could be redirected to an HTTP URL, and the code would follow it without any scheme validation. The redirect URL is taken directly from the Location header with no check that the scheme remains HTTPS.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：应用使用明文 HTTP 通信，传输数据缺少机密性与完整性保护。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `com/alibaba/sdk/android/ams/common/util/a.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `a(String, Map, String, int)`
2. `llm:HTTP-to-HTTPS Downgrade via Redirect Following`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.config-risk`
- 原始证据引用：`["stage/android.config-risk/llm/response.json", "stage/android.config-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add scheme validation when following redirects: if the original request used HTTPS, reject any redirect to an HTTP URL. Also consider limiting redirects to the same host or at least the same domain.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.provider-risk

### fnd_30fbeb0c62a7a4917d92 · THProvider is an exported ContentProvider whose query() method passes the sortOrder parameter (str2) into an Intent extra without validation. The selection parameter is only checked for equality with 'p' (acting as a command key), and when matched, the sortOrder value is forwarded via Intent to an internal handler (a.a(context, intent)). The rawQuery sinks identified by semgrep in com/baidu/liantian/a/a.java (same package) use string concatenation with database parameters. While the complete taint path from query() to rawQuery could not be confirmed (FlowDroid OOM, AppShark 0 paths), the architectural pattern of an exported provider passing unvalidated caller input to internal database code in the same package constitutes a significant risk.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：导出的 Content Provider 接收外部参数并进入数据访问逻辑。若权限、调用方校验或参数化查询不足，可能造成越权访问或注入。
- **Impact**：越权读取或修改数据，并可能触发 SQL 注入。

#### Evidence

##### 代码片段

**Source** — `com/baidu/liantian/THProvider.java:35`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/baidu/liantian/a/a.java:236`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `query`
2. `llm:Exported Content Provider SQL injection and data leakage`
3. `rawQuery`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.provider-risk`
- 原始证据引用：`["stage/android.provider-risk/llm/response.json", "stage/android.provider-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 1) Set THProvider to exported=false in the manifest, or protect it with a signature-level permission. 2) Validate and whitelist the sortOrder parameter before passing it to any internal handler. 3) Use parameterized queries (query() with selectionArgs) instead of rawQuery with string concatenation in all database operations. 4) Add getCallingPackage() authorization check in THProvider.query() similar to LiantianProvider.call().。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.0` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.permission-risk

### fnd_3b35794b19b2df7b6f95 · H5Activity is exported with android.permission.BIND_JOB_SERVICE, which is a signature-level permission only enforced by the Android system for JobService components. The system does NOT enforce BIND_JOB_SERVICE when starting Activities, so any third-party app can start H5Activity with an arbitrary URL. H5Activity reads the 'url' extra from the incoming Intent and loads it in a ZcyWebViewFragment (WebView), enabling arbitrary URL loading from untrusted sources. This can lead to phishing, JavaScript interface exploitation, or session hijacking.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“H5Activity is exported with android.permission.BIND_JOB_SERVICE, which is a signature-level permission only enforced by the Android system for JobService components. The system does NOT enforce BIND_JOB_SERVICE when starting Activities, so any third-party app can start H5Activity with an arbitrary URL. H5Activity reads the 'url' extra from the incoming Intent and loads it in a ZcyWebViewFragment (WebView), enabling arbitrary URL loading from untrusted sources. This can lead to phishing, JavaScript interface exploitation, or session hijacking.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/ui/activity/H5Activity.java:89`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `cn/gov/zcy/gpcclient/ui/activity/H5Activity.java:105`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onCreate`
2. `llm:导出组件无签名级权限保护`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.permission-risk`
- 原始证据引用：`["stage/android.permission-risk/llm/response.json", "stage/android.permission-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Either set H5Activity exported=false if it should only be launched internally, or protect it with a custom signature-level permission defined by the app (e.g., a permission with protectionLevel='signature' that the app declares and uses). Additionally, validate the URL scheme and host before loading it in the WebView.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_6c6eecf168b21bf1bf08 · DocumentActivity is exported with android.permission.BIND_JOB_SERVICE, which is only enforced by the Android system for JobService components and provides no protection for Activities. Any third-party app can start DocumentActivity with attacker-controlled extras (FILE_DOWNLOAD_PATH, FILE_TYPE, FILE_NAME, FILE_OPERATION_TYPE), causing the app to download and open arbitrary files. This can lead to arbitrary file access or execution of malicious files on the device.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“DocumentActivity is exported with android.permission.BIND_JOB_SERVICE, which is only enforced by the Android system for JobService components and provides no protection for Activities. Any third-party app can start DocumentActivity with attacker-controlled extras (FILE_DOWNLOAD_PATH, FILE_TYPE, FILE_NAME, FILE_OPERATION_TYPE), causing the app to download and open arbitrary files. This can lead to arbitrary file access or execution of malicious files on the device.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `com/example/flutter_official_webview/activity/DocumentActivity.java:133`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/example/flutter_official_webview/activity/DocumentActivity.java:134`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `r`
2. `llm:导出组件无签名级权限保护`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.permission-risk`
- 原始证据引用：`["stage/android.permission-risk/llm/response.json", "stage/android.permission-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Set DocumentActivity exported=false or protect it with a custom signature-level permission. Validate all incoming Intent data before using it for file operations.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_bc9931860a7614e64c59 · DebugActivity is exported with android.permission.BIND_JOB_SERVICE, which is only enforced for JobService components and provides no protection for Activities. Any third-party app can start DebugActivity. While DebugActivity's UI is relatively benign (QR scanning and URL input), its export without proper protection is still a violation of the principle of least exposure.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“DebugActivity is exported with android.permission.BIND_JOB_SERVICE, which is only enforced for JobService components and provides no protection for Activities. Any third-party app can start DebugActivity. While DebugActivity's UI is relatively benign (QR scanning and URL input), its export without proper protection is still a violation of the principle of least exposure.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/ui/activity/DebugActivity.java:38`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onCreate`
2. `llm:导出组件无签名级权限保护`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.permission-risk`
- 原始证据引用：`["stage/android.permission-risk/llm/response.json", "stage/android.permission-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Set DebugActivity exported=false or remove it from production builds. If it must be exported, protect it with a custom signature-level permission.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_e76d465aeef7ccd75739 · PreviewActivity is exported with android.permission.BIND_JOB_SERVICE, which is only enforced for JobService components and provides no protection for Activities. Any third-party app can start PreviewActivity with attacker-controlled image data, which is deserialized via sb1().i() (a JSON deserializer) into an ImageInfo object. Deserializing untrusted data could lead to unexpected behavior.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“PreviewActivity is exported with android.permission.BIND_JOB_SERVICE, which is only enforced for JobService components and provides no protection for Activities. Any third-party app can start PreviewActivity with attacker-controlled image data, which is deserialized via sb1().i() (a JSON deserializer) into an ImageInfo object. Deserializing untrusted data could lead to unexpected behavior.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/ui/activity/PreviewActivity.java:57`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `cn/gov/zcy/gpcclient/ui/activity/PreviewActivity.java:59`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `r`
2. `llm:导出组件无签名级权限保护`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.permission-risk`
- 原始证据引用：`["stage/android.permission-risk/llm/response.json", "stage/android.permission-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Set PreviewActivity exported=false or protect it with a custom signature-level permission. Validate the deserialized data before using it.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_eaed9edeabd4a07f359f · PushMessageReceiver (com.cai.android.push.receiver.PushMessageReceiver) is exported with android.permission.BIND_JOB_SERVICE, which is only enforced for JobService components and provides no protection for BroadcastReceivers. Any third-party app can send broadcast Intents to this receiver, potentially triggering push notification handling logic with attacker-controlled data.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `com/cai/android/push/receiver/PushMessageReceiver.java:20`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onMessage`
2. `llm:导出组件无签名级权限保护`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.permission-risk`
- 原始证据引用：`["stage/android.permission-risk/llm/response.json", "stage/android.permission-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Protect PushMessageReceiver with a custom signature-level permission that the app defines and uses, or set exported=false if it only needs to receive broadcasts from the same app.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_15f424b068778068728e · UnusedAppRestrictionsBackportService is an abstract service that returns an AIDL binder (mBinder) in onBind() without any caller permission verification. Any concrete subclass exported with the well-known action 'android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService' is bindable by any third-party app. The binder exposes isPermissionRevocationEnabledForApp(), allowing untrusted apps to query or influence the app's permission-revocation state. No signature-level or custom permission guards the service.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“UnusedAppRestrictionsBackportService is an abstract service that returns an AIDL binder (mBinder) in onBind() without any caller permission verification. Any concrete subclass exported with the well-known action 'android.support.unusedapprestrictions.action.CustomUnusedAppRestrictionsBackportService' is bindable by any third-party app. The binder exposes isPermissionRevocationEnabledForApp(), allowing untrusted apps to query or influence the app's permission-revocation state. No signature-level or custom permission guards the service.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `androidx/core/content/UnusedAppRestrictionsBackportService.java:27`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/core/content/UnusedAppRestrictionsBackportService.java:21`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onBind`
2. `llm:android.permission-risk`
3. `isPermissionRevocationEnabledForApp`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.permission-risk`
- 原始证据引用：`["stage/android.permission-risk/llm/response.json", "stage/android.permission-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Protect the concrete service in the manifest with a signature-level custom permission (e.g., <service android:permission="cn.gov.zcy.gpcclient.PERMISSION_INTERNAL" ...>). Inside onBind(), verify the caller's identity using Binder.getCallingUid() and check that it matches the app's own UID or a trusted signer. Alternatively, set android:exported="false" if the service is only intended for in-app use.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.0` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_8f47bd02cd70d3c41ac7 · AppLocalesMetadataHolderService is a concrete (non-abstract, final) Service from AndroidX AppCompat that is automatically merged into the app manifest. It throws UnsupportedOperationException in onBind(), but the service can still be started via startService()/startForegroundService() by any external app if it is exported. The service lacks any signature-level permission protection. Depending on the manifest merger configuration, the service may be exported by default if an intent-filter is present in the merged manifest.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“AppLocalesMetadataHolderService is a concrete (non-abstract, final) Service from AndroidX AppCompat that is automatically merged into the app manifest. It throws UnsupportedOperationException in onBind(), but the service can still be started via startService()/startForegroundService() by any external app if it is exported. The service lacks any signature-level permission protection. Depending on the manifest merger configuration, the service may be exported by default if an intent-filter is present in the merged manifest.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `androidx/appcompat/app/AppLocalesMetadataHolderService.java:38`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onBind`
2. `llm:android.permission-risk`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.permission-risk`
- 原始证据引用：`["stage/android.permission-risk/llm/response.json", "stage/android.permission-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Ensure the merged manifest declares this service with android:exported="false". If the service must be exported, protect it with a signature-level custom permission. Add a tools:replace="android:exported" directive in the app manifest if the library's manifest sets exported=true.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.0` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_973f3ebfa958e66daf35 · NotificationCompatSideChannelService.onBind() contains a dead-code bug: the result of intent.getAction().equals(ACTION_BIND_SIDE_CHANNEL) is discarded (no if-statement), and the method unconditionally returns null. The NotificationSideChannelStub inner class implements checkPermission() using only UID-to-package-name mapping (not signature verification), which is a weak guard. If the onBind bug were fixed to return the stub binder, the checkPermission guard would be bypassable by any app that knows the target package name. The current null-return accidentally prevents the vulnerability, but the code pattern is fragile and the guard is weak.

- **Severity**：`Low`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“NotificationCompatSideChannelService.onBind() contains a dead-code bug: the result of intent.getAction().equals(ACTION_BIND_SIDE_CHANNEL) is discarded (no if-statement), and the method unconditionally returns null. The NotificationSideChannelStub inner class implements checkPermission() using only UID-to-package-name mapping (not signature verification), which is a weak guard. If the onBind bug were fixed to return the stub binder, the checkPermission guard would be bypassable by any app that knows the target package name. The current null-return accidentally prevents the vulnerability, but the code pattern is fragile and the guard is weak.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `androidx/core/app/NotificationCompatSideChannelService.java:52`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/core/app/NotificationCompatSideChannelService.java:37`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onBind`
2. `llm:android.permission-risk`
3. `checkPermission`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.permission-risk`
- 原始证据引用：`["stage/android.permission-risk/llm/response.json", "stage/android.permission-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. If the service must be exported, protect it with a signature-level custom permission in the manifest. Inside checkPermission(), add signature verification using PackageManager.getPackageInfo() with GET_SIGNATURES. Fix the onBind() dead-code bug to properly gate binder return on the action check.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.0` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.manifest-attack

### fnd_745174a8f1c62f9bdb50 · The application does not define a network_security_config.xml resource. While android:usesCleartextTraffic is not explicitly set to true in the manifest, the absence of a Network Security Configuration means the app has no explicit cleartextTrafficPermitted=false declaration, no domain-specific security policies, no certificate pinning, and no custom trust anchors. On Android versions below 7.0 (API 24), cleartext traffic is permitted by default when no NSC is present. The app makes extensive network requests (WebView loading in H5Activity, DebugActivity, AppLinksActivity, SchemaActivity; APK downloads in DownloadService; ad SDK network calls in BeiZiNewInterstitialActivity/BeiZiNewRewardVideoActivity), making network security configuration critical.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“The application does not define a network_security_config.xml resource. While android:usesCleartextTraffic is not explicitly set to true in the manifest, the absence of a Network Security Configuration means the app has no explicit cleartextTrafficPermitted=false declaration, no domain-specific security policies, no certificate pinning, and no custom trust anchors. On Android versions below 7.0 (API 24), cleartext traffic is permitted by default when no NSC is present. The app makes extensive network requests (WebView loading in H5Activity, DebugActivity, AppLinksActivity, SchemaActivity; APK downloads in DownloadService; ad SDK network calls in BeiZiNewInterstitialActivity/BeiZiNewRewardVideoActivity), making network security configuration critical.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Source** — `AndroidManifest.xml:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `N/A`
2. `llm:android_task_hijacking`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.manifest-attack`
- 原始证据引用：`["stage/android.manifest-attack/llm/response.json", "stage/android.manifest-attack/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add a network_security_config.xml resource file with cleartextTrafficPermitted='false' and reference it in the manifest via android:networkSecurityConfig='@xml/network_security_config'. Example: <network-security-config><base-config cleartextTrafficPermitted='false'><trust-anchors><certificates src='system' /></trust-anchors></base-config></network-security-config>. If specific domains require cleartext (e.g., for legacy APIs), use domain-specific <domain-config> overrides with cleartextTrafficPermitted='true' only for those domains.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.implicit-intent

### fnd_c6f0d654a55ee34e4d36 · 隐式 Intent 发送广播 — 其他应用可截获

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M6 Inadequate Privacy Controls (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

#### Description + Impact

- **Description**：敏感数据通过未限定包名或组件的隐式 Intent 发送，其他应用可能注册匹配组件并截获数据或伪造响应。
- **Impact**：敏感 Intent 数据被其他应用截获或篡改。

#### Evidence

##### 代码片段

**Primary** — `com/alibaba/sdk/android/push/VivoBadgeReceiver.java:28`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/alibaba/sdk/android/push/VivoBadgeReceiver.java:40`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `{'column': 13, 'engine': 'semgrep', 'line': 28, 'path': 'com/alibaba/sdk/android/push/VivoBadgeReceiver.java', 'rule_id': 'rules.semgrep.ampkit.android.implicit-intent.source'}`
2. `{'column': 13, 'engine': 'semgrep', 'line': 40, 'path': 'com/alibaba/sdk/android/push/VivoBadgeReceiver.java', 'rule_id': 'rules.semgrep.ampkit.android.implicit-intent.sink'}`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.implicit-intent`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 使用 setPackage 限定广播目标。
3. 或使用 LocalBroadcastManager 替代全局广播。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.1` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:R/S:U/C:H/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_632b21cc8208904d269b · SearchView.createVoiceAppSearchIntent() creates an implicit Intent with action 'android.speech.action.RECOGNIZE_SPEECH' without calling setPackage(). It adds sensitive data via putExtra including the calling package name, a PendingIntent (android.speech.extra.RESULTS_PENDINGINTENT), and an app_data Bundle (android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE). This Intent is sent via startActivity() in onVoiceClicked(). Any app registering an intent-filter for this action can intercept the PendingIntent and app_data, potentially performing actions on behalf of the originating app or accessing sensitive application data.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：敏感数据通过未限定包名或组件的隐式 Intent 发送，其他应用可能注册匹配组件并截获数据或伪造响应。
- **Impact**：敏感 Intent 数据被其他应用截获或篡改。

#### Evidence

##### 代码片段

**Source** — `androidx/appcompat/widget/SearchView.java:512`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/appcompat/widget/SearchView.java:570`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `createVoiceAppSearchIntent`
2. `llm:隐式 Intent 数据泄露`
3. `onVoiceClicked`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.implicit-intent`
- 原始证据引用：`["stage/android.implicit-intent/llm/response.json", "stage/android.implicit-intent/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Call setPackage() on the voice search Intent to restrict it to a specific app, or use Intent.createChooser() to let the user select the handler. Alternatively, verify the target app's identity before sending the PendingIntent.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_c91a3d5b036724e3440f · SearchView.createVoiceWebSearchIntent() creates an implicit Intent with action 'android.speech.action.WEB_SEARCH' without calling setPackage(). It adds the calling package name via putExtra('calling_package'). This Intent is sent via startActivity() in onVoiceClicked(). Any app registering an intent-filter for this action can intercept the package name information.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：敏感数据通过未限定包名或组件的隐式 Intent 发送，其他应用可能注册匹配组件并截获数据或伪造响应。
- **Impact**：敏感 Intent 数据被其他应用截获或篡改。

#### Evidence

##### 代码片段

**Source** — `androidx/appcompat/widget/SearchView.java:503`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/appcompat/widget/SearchView.java:569`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `createVoiceWebSearchIntent`
2. `llm:隐式 Intent 数据泄露`
3. `onVoiceClicked`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.implicit-intent`
- 原始证据引用：`["stage/android.implicit-intent/llm/response.json", "stage/android.implicit-intent/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Call setPackage() on the voice web search Intent to restrict it to a specific speech recognition app, or use Intent.createChooser().。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_b71fe5d6bd8605cbf350 · ShortcutManagerCompat.requestPinShortcut() creates an implicit Intent with action 'com.android.launcher.action.INSTALL_SHORTCUT' without calling setPackage(). It adds shortcut data via addToIntent() including the shortcut's internal Intent ('android.intent.extra.shortcut.INTENT') and label ('android.intent.extra.shortcut.NAME'). This Intent is sent via sendBroadcast() or sendOrderedBroadcast(). On pre-API 26 devices, any app with a matching intent-filter can intercept the broadcast and obtain the shortcut's internal Intent, which may contain sensitive navigation data, URIs, or extras.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：敏感数据通过未限定包名或组件的隐式 Intent 发送，其他应用可能注册匹配组件并截获数据或伪造响应。
- **Impact**：敏感 Intent 数据被其他应用截获或篡改。

#### Evidence

##### 代码片段

**Source** — `androidx/core/content/pm/ShortcutManagerCompat.java:348`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/core/content/pm/ShortcutManagerCompat.java:353`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `requestPinShortcut`
2. `llm:隐式 Intent 数据泄露`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.implicit-intent`
- 原始证据引用：`["stage/android.implicit-intent/llm/response.json", "stage/android.implicit-intent/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Call setPackage() on the broadcast Intent to target a specific launcher app. On pre-API 26 devices, query for the default launcher and set its package explicitly. Alternatively, use a custom permission to protect the broadcast.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.pending-intent

### fnd_9b48c55379a405177ad5 · PendingIntent 传递给外部组件 — 可能被伪造

- **Severity**：`High`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

#### Description + Impact

- **Description**：PendingIntent 使用可变、空或隐式 Intent。获得该对象的外部应用可能补充或篡改Intent 字段，并以当前应用身份执行操作。
- **Impact**：Intent 被篡改并以受影响应用身份执行。

#### Evidence

##### 代码片段

**Primary** — `com/aliyun/ams/emas/push/notification/b.java:252`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/aliyun/ams/emas/push/notification/b.java:176`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `{'column': 20, 'engine': 'semgrep', 'line': 252, 'path': 'com/aliyun/ams/emas/push/notification/b.java', 'rule_id': 'rules.semgrep.ampkit.android.pending-intent.source'}`
2. `{'column': 13, 'engine': 'semgrep', 'line': 176, 'path': 'com/aliyun/ams/emas/push/notification/b.java', 'rule_id': 'rules.semgrep.ampkit.android.pending-intent.sink'}`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.pending-intent`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 确保 PendingIntent 使用 FLAG_IMMUTABLE。
3. 使用显式 Intent 限定目标。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.3` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:L/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_73b294e2b34b2191f056 · ShareSDK Tencent QZone helper creates a PendingIntent from an implicit Intent (ACTION_VIEW with data URI, package set but no explicit component). For API < 23, FLAG_IMMUTABLE is not set (only FLAG_ONE_SHOT). The PendingIntent is handed to the QQ app via QzoneShareImgArrayActivity for sharing. A malicious app that intercepts the sharing flow could modify the PendingIntent's extras or, on older Android versions, redirect the Intent to an unintended component.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：PendingIntent 使用可变、空或隐式 Intent。获得该对象的外部应用可能补充或篡改Intent 字段，并以当前应用身份执行操作。
- **Impact**：Intent 被篡改并以受影响应用身份执行。

#### Evidence

##### 代码片段

**Source** — `cn/sharesdk/tencent/qzone/utils/b.java:638`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `cn/sharesdk/tencent/qzone/utils/b.java:648`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `a(String[], PlatformActionListener)`
2. `llm:PendingIntent 伪造 — 空/隐式 Intent 的 PendingIntent 可被恶意应用利用`
3. `a(Intent)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.pending-intent`
- 原始证据引用：`["stage/android.pending-intent/llm/response.json", "stage/android.pending-intent/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 1. Use an explicit Intent by calling setClass() or setComponent() with the target Activity class. 2. Always include FLAG_IMMUTABLE (0x04000000) when creating PendingIntents, even for API < 23 (use PendingIntentCompat or conditional flag addition). 3. For API < 23 where FLAG_IMMUTABLE is unavailable, ensure the Intent is fully explicit to prevent redirection. 4. On Android 12+, implicit PendingIntents will crash。
3. migrate to explicit Intents.。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_89d993c4665a9d938195 · Baidu Liantian SDK creates PendingIntents with AlarmManager using explicit Intents (setClass + setPackage) but without FLAG_IMMUTABLE. The flag 134217728 = FLAG_UPDATE_CURRENT only. While the Intent is explicit (preventing component redirection), the lack of FLAG_IMMUTABLE means extras could theoretically be modified. The PendingIntent is handed to the system AlarmManager service.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M2 Inadequate Supply Chain Security (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：PendingIntent 使用可变、空或隐式 Intent。获得该对象的外部应用可能补充或篡改Intent 字段，并以当前应用身份执行操作。
- **Impact**：Intent 被篡改并以受影响应用身份执行。

#### Evidence

##### 代码片段

**Source** — `com/baidu/liantian/g/b.java:42`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `a(Context, int, boolean)`
2. `llm:PendingIntent 伪造 — 空/隐式 Intent 的 PendingIntent 可被恶意应用利用`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.pending-intent`
- 原始证据引用：`["stage/android.pending-intent/llm/response.json", "stage/android.pending-intent/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add FLAG_IMMUTABLE (0x04000000) to the PendingIntent flags. For backward compatibility, conditionally add it on API >= 23: flags |= (Build.VERSION.SDK_INT >= 23 ? PendingIntent.FLAG_IMMUTABLE : 0).。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`4.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_de724c4051b37fb85c36 · Baidu Liantian SDK's U thread creates a PendingIntent with AlarmManager using an explicit Intent but without FLAG_IMMUTABLE. The flag 134217728 = FLAG_UPDATE_CURRENT only. Same pattern as com/baidu/liantian/g/b.java.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M2 Inadequate Supply Chain Security (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：PendingIntent 使用可变、空或隐式 Intent。获得该对象的外部应用可能补充或篡改Intent 字段，并以当前应用身份执行操作。
- **Impact**：Intent 被篡改并以受影响应用身份执行。

#### Evidence

##### 代码片段

**Source** — `com/baidu/liantian/ac/U.java:754`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `run`
2. `llm:PendingIntent 伪造 — 空/隐式 Intent 的 PendingIntent 可被恶意应用利用`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.pending-intent`
- 原始证据引用：`["stage/android.pending-intent/llm/response.json", "stage/android.pending-intent/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add FLAG_IMMUTABLE (0x04000000) to the PendingIntent flags. For backward compatibility: flags |= (Build.VERSION.SDK_INT >= 23 ? PendingIntent.FLAG_IMMUTABLE : 0).。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`4.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_725c7b6ce265370ef553 · Aliyun EMAS Push SDK creates PendingIntents for notification content and delete actions. For API < 23, FLAG_IMMUTABLE is not set (only FLAG_UPDATE_CURRENT = 134217728). The PendingIntent wraps an explicit Intent (setClassName to MsgService or NotificationActivity), but the real Intent (stored as KEY_REAL_INTENT extra) can be implicit (ACTION_VIEW with data URI for open type 3). The notification PendingIntent is handed to the system and any app with notification access could interact with it.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：PendingIntent 使用可变、空或隐式 Intent。获得该对象的外部应用可能补充或篡改Intent 字段，并以当前应用身份执行操作。
- **Impact**：Intent 被篡改并以受影响应用身份执行。

#### Evidence

##### 代码片段

**Source** — `com/aliyun/ams/emas/push/notification/b.java:252`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/aliyun/ams/emas/push/notification/b.java:187`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `a(Context, Notification, Notification, a)`
2. `llm:PendingIntent 伪造 — 空/隐式 Intent 的 PendingIntent 可被恶意应用利用`
3. `a(Context, a, Intent, int)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.pending-intent`
- 原始证据引用：`["stage/android.pending-intent/llm/response.json", "stage/android.pending-intent/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 1. Always include FLAG_IMMUTABLE for API >= 23 (already done for this SDK). 2. For API < 23, validate and sanitize the real Intent extracted from KEY_REAL_INTENT before executing it. 3. Avoid storing implicit Intents as PendingIntent extras。
3. instead resolve them to explicit Intents before wrapping.。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.intent-parse-uri

### fnd_1ceb7f1489ea565e0cd4 · Intent.parseUri() 从不可信字符串构造 Intent — 可加载任意组件

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：应用从可控字符串恢复完整 Intent，且未能证明已清除 component、selector、flags 等危险字段。
- **Impact**：加载任意组件或执行非预期 Intent。

#### Evidence

##### 代码片段

**Primary** — `com/beizi/ad/internal/activity/a.java:86`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.intent-parse-uri`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 避免使用 Intent.parseUri()。
3. 如必须使用，添加 setPackage 约束目标包名。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.6` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:R/S:U/C:L/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.sticky-broadcast

## android.provider-sql

### fnd_c3daee63ce80c608a8f2 · TTMultiProvider is an exported ContentProvider whose query() method receives projection (strArr) and sortOrder (str2) parameters from external callers and passes them directly to a delegate ITTProvider (class j from com.bytedance.sdk.openadsdk.p) without any whitelist validation on projection columns or parameterized handling of sortOrder. The delegate is from the Bytedance Ad SDK, which is known to use SQLite internally. Without validation, an attacker could inject arbitrary SQL fragments via the sortOrder parameter (e.g., '; DROP TABLE--') or projection columns (e.g., '1; malicious SQL--'), potentially leading to data exfiltration or corruption. The same concern applies to the selection and selectionArgs parameters also passed through unvalidated.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：SQL 语句或查询结构由字符串拼接构造，可控参数可能改变查询语义。
- **Impact**：查询语义被篡改，造成越权读取、数据修改或服务异常。

#### Evidence

##### 代码片段

**Source** — `com/bytedance/sdk/openadsdk/multipro/TTMultiProvider.java:51`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/bytedance/sdk/openadsdk/multipro/TTMultiProvider.java:53`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `query`
2. `llm:Content Provider SQL 注入 — projection/sortOrder 参数注入`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.provider-sql`
- 原始证据引用：`["stage/android.provider-sql/llm/response.json", "stage/android.provider-sql/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 1. Add whitelist validation for projection columns in TTMultiProvider.query(): validate each column name in the projection array against a known set of allowed column names before passing to the delegate. 2. For sortOrder, either reject it entirely if not needed, or validate it against a set of allowed column names and sort directions (ASC/DESC). 3. Consider using parameterized query construction in the delegate (e.g., SQLiteQueryBuilder with strict column validation). 4. If the delegate's internal implementation is under your control, apply parameterized queries and never concatenate sortOrder into raw SQL strings.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.0` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.provider-path-traversal

### fnd_5883214cfa4ad52a0b52 · 文件路径从 URI 直接构造 — 可能穿越目录

- **Severity**：`High`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

#### Description + Impact

- **Description**：外部 URI 或文件名参与本地路径构造，未能证明存在 canonical path 边界校验。
- **Impact**：读取或覆盖授权目录之外的文件。

#### Evidence

##### 代码片段

**Primary** — `com/huawei/hms/support/api/push/PushProvider.java:41`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/huawei/hms/support/api/push/PushProvider.java:46`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `{'column': 5, 'engine': 'semgrep', 'line': 41, 'path': 'com/huawei/hms/support/api/push/PushProvider.java', 'rule_id': 'rules.semgrep.ampkit.android.provider-path-traversal.source'}`
2. `{'column': 45, 'engine': 'semgrep', 'line': 46, 'path': 'com/huawei/hms/support/api/push/PushProvider.java', 'rule_id': 'rules.semgrep.ampkit.android.provider-path-traversal.sink'}`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.provider-path-traversal`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 验证 URI 路径不包含 '..'。
3. 使用 getCanonicalPath() 检查路径在安全目录内。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.0` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_8191f5760dbdc35a660d · The FileProvider implements openFile() which resolves a URI path to a filesystem file. While SimplePathStrategy.getFileForUri() uses getCanonicalFile() and a startsWith() check to prevent path traversal, the startsWith() guard has a known edge case: if a root directory path (e.g., /data/data/pkg/files) is a string-prefix of a sibling directory (e.g., /data/data/pkg/filesbackup), the startsWith check would incorrectly allow access to files in that sibling directory. Additionally, attachInfo() enforces that the provider must not be exported, but this is a runtime check rather than a structural guarantee. The DropDataContentProvider also implements openFile() and passes the URI to an opaque Chromium boundary interface without visible path validation.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M7 Insufficient Binary Protections (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：外部 URI 或文件名参与本地路径构造，未能证明存在 canonical path 边界校验。
- **Impact**：读取或覆盖授权目录之外的文件。

#### Evidence

##### 代码片段

**Source** — `androidx/core/content/FileProvider.java:304`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/core/content/FileProvider.java:105`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `openFile`
2. `llm:Content Provider 路径穿越 — openFile() 未验证路径`
3. `SimplePathStrategy.getFileForUri`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.provider-path-traversal`
- 原始证据引用：`["stage/android.provider-path-traversal/llm/response.json", "stage/android.provider-path-traversal/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 1. Replace the startsWith() check with a directory-boundary-aware comparison: ensure the root path ends with '/' before comparison, or use canonicalDirPath + '/' as the prefix. 2. Alternatively, use file.getCanonicalPath() + File.separator as the prefix string for the startsWith check. 3. For the DropDataContentProvider, verify that the Chromium implementation validates URI paths before file access. 4. Ensure all FileProvider declarations in the manifest have android:exported="false".。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`3.6` (Low)
- **Vector**：`CVSS:3.1/AV:L/AC:H/PR:L/UI:N/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_e54f8045ca8f7c7a5c57 · The DropDataContentProvider implements openFile() and passes the caller-provided URI directly to an opaque Chromium boundary interface (DropDataContentProviderBoundaryInterface) without any visible path validation. The openFile() method delegates entirely to getDropImpl().openFile(this, uri), where the URI path segment could contain '../' sequences. Without visibility into the Chromium implementation, it cannot be confirmed that path traversal is prevented.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M4 Insufficient Input/Output Validation (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：外部 URI 或文件名参与本地路径构造，未能证明存在 canonical path 边界校验。
- **Impact**：读取或覆盖授权目录之外的文件。

#### Evidence

##### 代码片段

**Source** — `androidx/webkit/DropDataContentProvider.java:48`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `openFile`
2. `llm:Content Provider 路径穿越 — openFile() 未验证路径`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.provider-path-traversal`
- 原始证据引用：`["stage/android.provider-path-traversal/llm/response.json", "stage/android.provider-path-traversal/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 1. Add explicit path validation in DropDataContentProvider.openFile() before delegating to the implementation: check for '..' segments in uri.getPath() and reject suspicious paths. 2. Ensure the provider is not exported in the manifest (android:exported="false"). 3. Verify the Chromium implementation's path handling is secure by reviewing the upstream source.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.0` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.provider-call-abuse

### fnd_51b0394ae37b60862831 · Content Provider 实现 call() 方法 — 外部应用可调用任意方法

- **Severity**：`High`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：Content Provider 暴露 call() 分发逻辑，方法名、参数或调用方未被严格约束。
- **Impact**：未授权调用 Provider 暴露的内部能力。

#### Evidence

##### 代码片段

**Primary** — `com/bytedance/msdk/core/j/j/xt/j/r/xt.java:223`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.provider-call-abuse`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 在 call() 中验证方法名白名单。
3. 或移除 call() 方法。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.3` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:L/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_c1dce9560b05d3961a18 · call() 方法根据方法名执行危险操作 — 可能被滥用

- **Severity**：`High`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：Content Provider 暴露 call() 分发逻辑，方法名、参数或调用方未被严格约束。
- **Impact**：未授权调用 Provider 暴露的内部能力。

#### Evidence

##### 代码片段

**Primary** — `defpackage/io3.java:557`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.provider-call-abuse`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 在 call() 中使用方法名白名单验证。
3. 或移除 call() 方法。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.3` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:L/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_75e0e396f52524af1f29 · The application contains an exported Content Provider (TTMultiProvider from the Bytedance SDK) that delegates to an internal ITTProvider. Semgrep analysis detected a call() method implementation in defpackage/ls3.java that reads the method name parameter and a corresponding sink in defpackage/io3.java where the method name is used to dispatch to arbitrary operations. The app has exported providers (has_exported_provider: true), making this accessible to external applications. The TTMultiProvider itself does not override call() directly, but its internal delegation chain (via j() → ITTProvider) and the Semgrep-detected call() sources in ls3.java suggest the Bytedance ad SDK's provider infrastructure implements call() with method-name-based dispatch. Without a method name whitelist, an external app could invoke arbitrary internal operations through the provider's call() interface.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M2 Inadequate Supply Chain Security (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：Content Provider 暴露 call() 分发逻辑，方法名、参数或调用方未被严格约束。
- **Impact**：未授权调用 Provider 暴露的内部能力。

#### Evidence

##### 代码片段

**Source** — `defpackage/ls3.java:133`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `defpackage/io3.java:557`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `call`
2. `llm:Content Provider call() 方法滥用 — 可调用任意方法`
3. `unknown`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.provider-call-abuse`
- 原始证据引用：`["stage/android.provider-call-abuse/llm/response.json", "stage/android.provider-call-abuse/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Implement a method name whitelist in the ContentProvider's call() method override. Only allow known, safe method names to be dispatched. Reject any unknown method names by returning null or throwing SecurityException. For example: private static final Set<String> ALLOWED_METHODS = Set.of("methodA", "methodB")。
3. @Override public Bundle call(String method, String arg, Bundle extras) { if (!ALLOWED_METHODS.contains(method)) { return null。
4. } // proceed with dispatch } Alternatively, if the provider does not need to support call(), remove the override entirely so the default implementation (which returns null) is used.。
5. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
6. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`4.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.provider-grant-uri

### fnd_4bcff898df041e786885 · grantUriPermission 授予 URI 访问权限 — 可能暴露敏感数据

- **Severity**：`High`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：应用向外部组件授予 URI 访问权限，目标、URI 范围、模式或有效期可能超出业务需要。
- **Impact**：敏感文件或数据被过度授权。

#### Evidence

##### 代码片段

**Primary** — `cn/sharesdk/framework/utils/g.java:97`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.provider-grant-uri`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 仅授予最小必要权限。
3. 使用 FLAG_GRANT_READ_URI_PERMISSION 而非 FLAG_GRANT_WRITE_URI_PERMISSION。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.0` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_d8223689269ba8f51539 · In cn/sharesdk/framework/utils/g.java, grantUriPermission is called with mode flag 3 (FLAG_GRANT_READ_URI_PERMISSION | FLAG_GRANT_WRITE_URI_PERMISSION) when sharing images/videos via QQ bypass-approval. Only FLAG_GRANT_READ_URI_PERMISSION (mode 1) is needed for the receiving app to read the shared content. The write grant allows the target app to modify the shared file, which is unnecessary for sharing. The target package (this.f2889a) is set via a(String) and could be any package name.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：应用向外部组件授予 URI 访问权限，目标、URI 范围、模式或有效期可能超出业务需要。
- **Impact**：敏感文件或数据被过度授权。

#### Evidence

##### 代码片段

**Source** — `cn/sharesdk/framework/utils/g.java:97`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `a(Platform.ShareParams, Platform)`
2. `llm:grantUriPermission abuse — URI permissions over-granted (mode 3 = READ|WRITE)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.provider-grant-uri`
- 原始证据引用：`["stage/android.provider-grant-uri/llm/response.json", "stage/android.provider-grant-uri/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Use mode flag 1 (FLAG_GRANT_READ_URI_PERMISSION only) instead of 3 for sharing scenarios. Validate the target package name against a whitelist of known sharing targets. Revoke URI permissions after the share operation completes.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_6c72ce9e6bef1879d426 · In cn/sharesdk/sina/weibo/SinaWeiboShareOfficial.java, grantUriPermission is called with mode 3 (FLAG_GRANT_READ_URI_PERMISSION | FLAG_GRANT_WRITE_URI_PERMISSION) in three methods: getMultiImageObject (line 163), getOneImage (line 191), and getVideoSourceObject (line 240). Only read permission is needed for Weibo to consume the shared image/video content. Write permission allows the Weibo app to modify the source files.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M2 Inadequate Supply Chain Security (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：应用向外部组件授予 URI 访问权限，目标、URI 范围、模式或有效期可能超出业务需要。
- **Impact**：敏感文件或数据被过度授权。

#### Evidence

##### 代码片段

**Source** — `cn/sharesdk/sina/weibo/SinaWeiboShareOfficial.java:163`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `getMultiImageObject`
2. `llm:grantUriPermission abuse — URI permissions over-granted (mode 3 = READ|WRITE)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.provider-grant-uri`
- 原始证据引用：`["stage/android.provider-grant-uri/llm/response.json", "stage/android.provider-grant-uri/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Use mode flag 1 (FLAG_GRANT_READ_URI_PERMISSION only) instead of 3. Call revokeUriPermission after the share operation completes to limit the window of exposure.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`4.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_447b9dd20739c19c1145 · In cn/sharesdk/tencent/qq/ShareActivity.java, grantUriPermission is called with mode 3 for two different packages (com.tencent.mobileqq and com.tencent.tim) at lines 236-237. In cn/sharesdk/tencent/qzone/utils/b.java, grantUriPermission is called with mode 3 for four packages (com.tencent.mobileqq, com.tencent.tim, com.tencent.minihd.qq, com.tencent.qqlite) at lines 138-141, and again for com.tencent.mobileqq at line 394. Granting write permission to multiple QQ variants is excessive for sharing; only read permission is needed.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：应用向外部组件授予 URI 访问权限，目标、URI 范围、模式或有效期可能超出业务需要。
- **Impact**：敏感文件或数据被过度授权。

#### Evidence

##### 代码片段

**Source** — `cn/sharesdk/tencent/qq/ShareActivity.java:236`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `cn/sharesdk/tencent/qq/ShareActivity.java:237`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `getShareScheme`
2. `llm:grantUriPermission abuse — URI permissions over-granted to multiple packages (mode 3 = READ|WRITE)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.provider-grant-uri`
- 原始证据引用：`["stage/android.provider-grant-uri/llm/response.json", "stage/android.provider-grant-uri/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Use mode flag 1 (FLAG_GRANT_READ_URI_PERMISSION only) instead of 3. Only grant permissions to the specific QQ variant that is actually installed. Revoke URI permissions after the share operation completes.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_13f7b29e29c81b6bd8e5 · In com/beizi/ad/DownloadService.java, when installing APK files on Android 7.0+, the code calls intent.addFlags(3), which sets both FLAG_GRANT_READ_URI_PERMISSION and FLAG_GRANT_WRITE_URI_PERMISSION on the intent used to launch the APK installer. Only FLAG_GRANT_READ_URI_PERMISSION is needed for the package installer to read the APK. The write permission is unnecessary and could allow the installer to modify the APK file.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M3 Insecure Authentication/Authorization (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：应用向外部组件授予 URI 访问权限，目标、URI 范围、模式或有效期可能超出业务需要。
- **Impact**：敏感文件或数据被过度授权。

#### Evidence

##### 代码片段

**Source** — `com/beizi/ad/DownloadService.java:176`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `b(ApkBean)`
2. `llm:grantUriPermission abuse — URI permissions over-granted (mode 3 = READ|WRITE) for APK installation`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.provider-grant-uri`
- 原始证据引用：`["stage/android.provider-grant-uri/llm/response.json", "stage/android.provider-grant-uri/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Use intent.addFlags(1) (FLAG_GRANT_READ_URI_PERMISSION only) instead of 3 for APK installation. Validate that the FileProvider authority string is the app's own authority and not externally controlled.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.0` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_44b1521892b64f1ea00e · In cn/sharesdk/wechat/utils/l.java, grantUriPermission is called with mode 1 (FLAG_GRANT_READ_URI_PERMISSION only) to com.tencent.mm (WeChat). While this is the correct minimal permission for sharing, the URI permission is never revoked after use, and there is no validation that the target package is the genuine WeChat app.

- **Severity**：`Low`
- **OWASP Mobile Top 10**：M2 Inadequate Supply Chain Security (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：应用向外部组件授予 URI 访问权限，目标、URI 范围、模式或有效期可能超出业务需要。
- **Impact**：敏感文件或数据被过度授权。

#### Evidence

##### 代码片段

**Source** — `cn/sharesdk/wechat/utils/l.java:761`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `a(File)`
2. `llm:grantUriPermission abuse — URI permissions granted to WeChat with mode 1 (READ only)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.provider-grant-uri`
- 原始证据引用：`["stage/android.provider-grant-uri/llm/response.json", "stage/android.provider-grant-uri/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Revoke URI permissions after the share operation completes using revokeUriPermission. Consider verifying the target package signature before granting permissions.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`4.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.webview-risk

### fnd_af7bc1076dfb613d244d · WebView 允许文件访问 — 本地文件可能通过 file:// URL 读取

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“WebView 允许文件访问 — 本地文件可能通过 file:// URL 读取”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Primary** — `cn/gov/zcy/gpcclient/views/ZcyWebView.java:100`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.webview-risk`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 设置 setAllowFileAccess(false)。
3. 禁止 file:// URL 加载。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_5befae581371d1ecc18f · WebView 允许从文件 URL 进行通用访问 — JavaScript 可读取任意本地文件

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“WebView 允许从文件 URL 进行通用访问 — JavaScript 可读取任意本地文件”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：触发非预期安全敏感操作。

#### Evidence

##### 代码片段

**Primary** — `cn/gov/zcy/gpcclient/views/ZcyWebView.java:102`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.webview-risk`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 设置 setAllowUniversalAccessFromFileURLs(false)。
3. 禁止 file:// URL 加载。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_0d22133e8f662ce95921 · WebView 允许混合内容 — HTTPS 页面加载 HTTP 资源

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：应用使用明文 HTTP 通信，传输数据缺少机密性与完整性保护。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Primary** — `cn/gov/zcy/gpcclient/views/ZcyWebView.java:107`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.webview-risk`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 设置 setMixedContentMode(MIXED_CONTENT_NEVER_ALLOW)。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.crypto-risk

## android.network-risk

### fnd_4896fba9b93b3dabd981 · In the AMDC dispatch module, when constructing the request URL, the code randomly downgrades HTTPS to HTTP based on a random boolean and a configuration flag. If AmdcRuntimeInfo.isForceHttps() is false and the retry index is 2, there is a 50% chance the protocol is silently downgraded from https to http, exposing sensitive AMDC strategy data to MITM attacks.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：应用使用明文 HTTP 通信，传输数据缺少机密性与完整性保护。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `anet/channel/strategy/dispatch/b.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `a(String,String,int,Map,int)`
2. `llm:HTTPS-to-HTTP Protocol Downgrade`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.network-risk`
- 原始证据引用：`["stage/android.network-risk/llm/response.json", "stage/android.network-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove the random protocol downgrade logic entirely. Always use HTTPS for AMDC requests. If HTTP fallback is absolutely necessary, implement it with explicit user consent and ensure no sensitive data is transmitted over the plaintext channel.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_0dc371d7b1fd3d049529 · The ShareSDK authorization module transmits appkey, deviceId, and duid (device unique identifier) over a hardcoded HTTP URL 'http://p.share.mob.com/tags/getTagList'. This data is transmitted in plaintext, allowing network-level attackers to intercept device identifiers and app authentication tokens.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：应用使用明文 HTTP 通信，传输数据缺少机密性与完整性保护。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `cn/sharesdk/framework/authorize/f.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `d()`
2. `llm:Hardcoded HTTP Endpoint for Sensitive User Data`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.network-risk`
- 原始证据引用：`["stage/android.network-risk/llm/response.json", "stage/android.network-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Change the endpoint to use HTTPS (https://p.share.mob.com/tags/getTagList). Ensure all sensitive data transmissions use TLS-protected channels.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_c61fc990daec6e4490b7 · The ShareSDK analytics module constructs HTTP URLs from server-returned configuration data. In method c(), the server returns 'serpaths' containing host and port values, and the code constructs URLs like 'http://' + host + ':' + port without enforcing HTTPS. A MITM attacker on the initial connection can inject arbitrary hosts, redirecting all subsequent traffic over plaintext HTTP to attacker-controlled servers.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：应用使用明文 HTTP 通信，传输数据缺少机密性与完整性保护。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `cn/sharesdk/framework/b/a.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `c()`
2. `llm:Dynamic HTTP URL Construction from Server-Controlled Data`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.network-risk`
- 原始证据引用：`["stage/android.network-risk/llm/response.json", "stage/android.network-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Enforce HTTPS for all dynamically constructed URLs. Validate server-returned host/port values against an allowlist. Apply MobSDK.checkRequestUrl() to all constructed URLs, not just the default host.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_35fab3f78347d84584aa · The LoopShare/MobLink utility class has hardcoded HTTP base URLs ('http://api.applink.mob.com') and dynamically constructs HTTP URLs from server-returned config data. Methods c() and d() build URLs like 'http://' + host + ':' + port. These endpoints handle link resolution, scene recommendations, config retrieval, and logging — all over plaintext HTTP.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `cn/sharesdk/loopshare/utils/e.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `<clinit> and c(ConfigData) and d(ConfigData)`
2. `llm:Hardcoded HTTP Endpoints for LoopShare/MobLink API`
3. `b(HashMap,String,Class)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.network-risk`
- 原始证据引用：`["stage/android.network-risk/llm/response.json", "stage/android.network-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Change all hardcoded URLs to HTTPS. Enforce HTTPS in dynamic URL construction. Change the MobCommunicator.requestSynchronized() third parameter to true to require secure connections.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_c945650253417a2d9fc9 · The class anet.channel.util.b exposes public static fields for SSLSocketFactory (f1749a) and HostnameVerifier (f1750b). These are used as fallbacks in anet.channel.session.b when establishing HTTPS connections. Any code in the app (or a library) can set these fields to a permissive TrustManager or HostnameVerifier that accepts all certificates, effectively disabling TLS verification for all network requests through the ANET channel.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：证书或主机名校验被绕过，应用可能接受攻击者控制的 TLS 连接。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `anet/channel/util/b.java:1`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `anet/channel/session/b.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `<class body>`
2. `llm:Globally Mutable SSL Configuration (TrustManager/HostnameVerifier Injection)`
3. `a(HttpURLConnection,Request,String)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.network-risk`
- 原始证据引用：`["stage/android.network-risk/llm/response.json", "stage/android.network-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Make the SSLSocketFactory and HostnameVerifier fields private with setter methods that validate the provided implementations. Ensure the SSLSocketFactory uses proper certificate validation and the HostnameVerifier does not blindly accept all hostnames.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_99609b46e6fa5828f870 · The Weibo WebSharePage uses hardcoded HTTP URLs for sharing ('http://service.weibo.com/share/mobilesdk.php') and image upload ('http://service.weibo.com/share/mobilesdk_uppic.php'). The image upload endpoint transmits user images and OAuth tokens over plaintext HTTP, enabling MITM attackers to intercept shared content and authentication credentials.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：凭证或令牌通过普通本地存储持久化，未能证明存在加密与访问控制保护。
- **Impact**：本地凭证泄露，进而导致账号或会话被接管。

#### Evidence

##### 代码片段

**Source** — `cn/sharesdk/sina/weibo/utils/WebSharePage.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `getReqUrl and getPicId`
2. `llm:Hardcoded HTTP Endpoints for Weibo Image Upload and Sharing`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.network-risk`
- 原始证据引用：`["stage/android.network-risk/llm/response.json", "stage/android.network-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Change both endpoints to use HTTPS. Ensure the access_token is never transmitted as a URL parameter over plaintext connections. Use HTTP headers or request body for token transmission over secure channels.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.storage-risk

### fnd_d62b53f0a138a683f712 · DownloadService downloads APK files to a path from apkBean.getDownloadPath() using DownloadManager with setDestinationUri(Uri.fromFile(file)). The app declares WRITE_EXTERNAL_STORAGE and READ_EXTERNAL_STORAGE permissions, strongly suggesting the download path is on shared external storage. Any app holding READ_EXTERNAL_STORAGE can read the downloaded APK files, which may contain proprietary or sensitive application code. Additionally, on pre-Android 7 (API < 24), Uri.fromFile() is used to construct install intents, further exposing file paths.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“DownloadService downloads APK files to a path from apkBean.getDownloadPath() using DownloadManager with setDestinationUri(Uri.fromFile(file)). The app declares WRITE_EXTERNAL_STORAGE and READ_EXTERNAL_STORAGE permissions, strongly suggesting the download path is on shared external storage. Any app holding READ_EXTERNAL_STORAGE can read the downloaded APK files, which may contain proprietary or sensitive application code. Additionally, on pre-Android 7 (API < 24), Uri.fromFile() is used to construct install intents, further exposing file paths.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：设备上的敏感数据被其他主体读取或修改。

#### Evidence

##### 代码片段

**Source** — `com/beizi/ad/DownloadService.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `b(ApkBean)`
2. `llm:数据存储安全风险：外部存储敏感数据`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.storage-risk`
- 原始证据引用：`["stage/android.storage-risk/llm/response.json", "stage/android.storage-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Use app-private internal storage (context.getFilesDir() or context.getCodeCacheDir()) for downloaded APK files instead of external storage. If external storage is necessary, use context.getExternalFilesDir() which provides app-specific directories that don't require READ_EXTERNAL_STORAGE on API >= 19 and are isolated from other apps. Always use FileProvider for sharing files via intents. Consider encrypting sensitive downloaded files.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_b33f87c287b99fa530cb · DocumentActivity requests WRITE_EXTERNAL_STORAGE permission and downloads files to a path provided via intent extras (FILE_DOWNLOAD_PATH key). The downloaded files are stored at this path, which may be on shared external storage. Any app with READ_EXTERNAL_STORAGE can read these files, which may contain sensitive documents. The file path is attacker-influenced through intent extras.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“DocumentActivity requests WRITE_EXTERNAL_STORAGE permission and downloads files to a path provided via intent extras (FILE_DOWNLOAD_PATH key). The downloaded files are stored at this path, which may be on shared external storage. Any app with READ_EXTERNAL_STORAGE can read these files, which may contain sensitive documents. The file path is attacker-influenced through intent extras.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：设备上的敏感数据被其他主体读取或修改。

#### Evidence

##### 代码片段

**Source** — `com/example/flutter_official_webview/activity/DocumentActivity.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `r(Bundle)`
2. `llm:数据存储安全风险：外部存储敏感数据`
3. `F(String, String, String, boolean)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.storage-risk`
- 原始证据引用：`["stage/android.storage-risk/llm/response.json", "stage/android.storage-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Use app-private internal storage (context.getFilesDir()) for downloaded documents. Do not allow external callers to specify arbitrary download paths via intent extras. Validate that download paths are within app-private directories. If external storage is required, use context.getExternalFilesDir() for app-specific directories.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.injection-command

### fnd_5140e86ea4ee5604ce71 · 外部数据用于命令执行 — 可能允许命令注入

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：外部可控数据可能进入 Runtime.exec 或 ProcessBuilder 等命令执行点，未能证明存在参数白名单和结构化传参。
- **Impact**：执行攻击者控制的系统命令。

#### Evidence

##### 代码片段

**Primary** — `androidx/core/content/FileProvider.java:315`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.injection-command`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 对命令输入进行白名单验证。
3. 避免使用 shell 命令执行。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.4` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_93553f6a108e07e144a9 · Runtime.exec / ProcessBuilder — 可能允许命令注入

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：外部可控数据可能进入 Runtime.exec 或 ProcessBuilder 等命令执行点，未能证明存在参数白名单和结构化传参。
- **Impact**：执行攻击者控制的系统命令。

#### Evidence

##### 代码片段

**Primary** — `anet/channel/util/Utils.java:123`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.injection-command`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 使用白名单验证命令参数。
3. 避免使用 shell 命令。
4. 使用 ProcessBuilder 构建命令。
5. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
6. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.4` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.injection-reflection

### fnd_54a6278b69917966e061 · 反射使用不可信输入 — 可能调用任意方法

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：可控类名、方法名或参数可能进入反射调用，未能证明存在固定映射或允许列表。
- **Impact**：加载任意类或调用非预期方法。

#### Evidence

##### 代码片段

**Primary** — `android/support/v4/media/session/MediaSessionCompat.java:2993`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.injection-reflection`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 使用白名单验证类名和方法名。
3. 避免反射处理用户输入。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.4` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_cff4ca116c2100cac23c · 不可信数据用于反射 — 可能加载任意类

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`low`

#### Description + Impact

- **Description**：可控类名、方法名或参数可能进入反射调用，未能证明存在固定映射或允许列表。
- **Impact**：加载任意类或调用非预期方法。

#### Evidence

##### 代码片段

**Primary** — `com/beizi/ad/AdActivity.java:92`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

未获得机器可验证的 API 传播路径；当前结论不得解释为已证明可达。

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`heuristic`
- Guard 策略：`android.injection-reflection`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 对类名使用白名单验证。
3. 避免使用 Class.forName 处理用户输入。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.4` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_b7138364f1a2a054513e · AppCompatViewInflater.DeclaredOnClickListener resolves a method name from the XML android:onClick attribute via reflection and invokes it with Method.invoke(). The method name (mMethodName) is read from the view's AttributeSet during inflation and used to look up and call an arbitrary method on the context hierarchy. While the XML attribute values come from compiled app resources (not directly user-controlled at runtime), there is no whitelist guard on the method name, and the isRestricted() check only prevents invocation in restricted contexts — it does not validate the method name against an allowlist.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：可控类名、方法名或参数可能进入反射调用，未能证明存在固定映射或允许列表。
- **Impact**：加载任意类或调用非预期方法。

#### Evidence

##### 代码片段

**Source** — `androidx/appcompat/app/AppCompatViewInflater.java:66`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/appcompat/app/AppCompatViewInflater.java:90`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `checkOnClickListener`
2. `llm:反射注入 — Class.forName / Method.invoke 使用不可信输入`
3. `DeclaredOnClickListener.onClick`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.injection-reflection`
- 原始证据引用：`["stage/android.injection-reflection/llm/response.json", "stage/android.injection-reflection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add a whitelist of allowed method names for android:onClick handlers. Validate that the resolved method belongs to a known safe class before invoking it. Alternatively, use explicit programmatic onClick listeners instead of XML-declared ones.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.4` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_d19ef245d7a485e7e8a0 · SupportMenuInflater.InflatedOnMenuItemClickListener resolves a method name from the XML android:onClick attribute via reflection and invokes it with Method.invoke(). The method name is read from the menu item's AttributeSet during inflation. Separately, MenuState.newInstance() uses Class.forName() to instantiate classes named in the actionViewClass and actionProviderClass XML attributes. Neither the method names nor the class names are validated against a whitelist.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：可控类名、方法名或参数可能进入反射调用，未能证明存在固定映射或允许列表。
- **Impact**：加载任意类或调用非预期方法。

#### Evidence

##### 代码片段

**Source** — `androidx/appcompat/view/SupportMenuInflater.java:59`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/appcompat/view/SupportMenuInflater.java:73`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `MenuState.readItem`
2. `llm:反射注入 — Class.forName / Method.invoke 使用不可信输入`
3. `MenuState.newInstance`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.injection-reflection`
- 原始证据引用：`["stage/android.injection-reflection/llm/response.json", "stage/android.injection-reflection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add a whitelist of allowed class names for actionViewClass and actionProviderClass. Add a whitelist of allowed method names for android:onClick handlers. Validate all reflection targets before invoking them.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.4` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_bd1b2dbfee5a3f2f1d15 · AppCompatViewInflater.createViewByPrefix uses Class.forName() with a class name derived from the XML view tag name. The class name from the view tag (or the 'class' attribute for <view> elements) is passed directly to Class.forName() without whitelist validation. While this is standard Android view inflation behavior and the input comes from compiled XML resources, the pattern lacks a class name whitelist.

- **Severity**：`Low`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：可控类名、方法名或参数可能进入反射调用，未能证明存在固定映射或允许列表。
- **Impact**：加载任意类或调用非预期方法。

#### Evidence

##### 代码片段

**Source** — `androidx/appcompat/app/AppCompatViewInflater.java:62`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/appcompat/app/AppCompatViewInflater.java:90`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `createViewFromTag`
2. `llm:反射注入 — Class.forName / Method.invoke 使用不可信输入`
3. `createViewByPrefix`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.injection-reflection`
- 原始证据引用：`["stage/android.injection-reflection/llm/response.json", "stage/android.injection-reflection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add a whitelist of allowed view class names for custom view inflation. Validate that loaded classes extend View and belong to known packages before instantiation.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_8d06fe93e8ce536e06bb · MediaSessionCallbackApi21.onCustomAction passes untrusted IPC-sourced action string to the user-overridable Callback.onCustomAction(str, bundle) without any validation. The action string originates from an external app via MediaSession.Callback.onCustomAction (framework IPC). A subclass of MediaSessionCompat.Callback that uses the action string for reflection (e.g., Class.forName, Method.invoke) would be exploitable. The if-else chain only checks against known library-internal actions; all other action strings fall through to the user callback.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：可控类名、方法名或参数可能进入反射调用，未能证明存在固定映射或允许列表。
- **Impact**：加载任意类或调用非预期方法。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/session/MediaSessionCompat.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `MediaSessionCallbackApi21.onCustomAction`
2. `llm:android.injection-reflection`
3. `Callback.onCustomAction`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.injection-reflection`
- 原始证据引用：`["stage/android.injection-reflection/llm/response.json", "stage/android.injection-reflection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Validate the action string in the else branch before dispatching to user callback. For example, enforce a whitelist of allowed action prefixes or reject actions containing class/method-like patterns (e.g., containing dots or parentheses). Alternatively, document that onCustomAction must not use the action string for reflection.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.4` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_8d06fe93e8ce536e06bb · MediaSessionCallbackApi21.onCommand passes untrusted IPC-sourced command string to the user-overridable Callback.onCommand(str, bundle, resultReceiver) without validation. The command string arrives from an external media controller via MediaSession.Callback.onCommand (framework IPC). The if-else chain only matches COMMAND_GET_EXTRA_BINDER, COMMAND_ADD_QUEUE_ITEM, COMMAND_ADD_QUEUE_ITEM_AT, COMMAND_REMOVE_QUEUE_ITEM, and COMMAND_REMOVE_QUEUE_ITEM_AT; any other command string falls through to the user callback.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：可控类名、方法名或参数可能进入反射调用，未能证明存在固定映射或允许列表。
- **Impact**：加载任意类或调用非预期方法。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/session/MediaSessionCompat.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `MediaSessionCallbackApi21.onCommand`
2. `llm:android.injection-reflection`
3. `Callback.onCommand`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.injection-reflection`
- 原始证据引用：`["stage/android.injection-reflection/llm/response.json", "stage/android.injection-reflection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Validate the command string before dispatching to user callback. Enforce a whitelist of allowed command prefixes or reject commands containing class/method-like patterns. Document that onCommand must not use the command string for reflection.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_ef55f45ebf8644545f07 · CallbackHandler.handleMessage in MediaBrowserCompat deserializes a MediaSessionCompat.Token from IPC Bundle data via Bundle.getParcelable(DATA_MEDIA_SESSION_TOKEN). Although ensureClassLoader is called on the outer Bundle, the getParcelable call will instantiate whatever Parcelable class is specified in the Parcel data using the application classloader. A malicious media service could inject a crafted Parcel containing an arbitrary Parcelable class name, causing the class's static initializer or CREATOR.createFromParcel to execute. This is an indirect reflection injection via Parcelable deserialization.

- **Severity**：`Low`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：证书或主机名校验被绕过，应用可能接受攻击者控制的 TLS 连接。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/MediaBrowserCompat.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `CallbackHandler.handleMessage`
2. `llm:android.injection-reflection`
3. `Bundle.getParcelable`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.injection-reflection`
- 原始证据引用：`["stage/android.injection-reflection/llm/response.json", "stage/android.injection-reflection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add an instanceof check after getParcelable to verify the deserialized object is actually a MediaSessionCompat.Token before using it. Consider using a more restrictive classloader or validating the Parcel contents before deserialization.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.injection-deserialization

### fnd_00280f187dc45a162e1f · ObjectInputStream.readObject — 可能允许反序列化攻击

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

#### Description + Impact

- **Description**：应用对潜在不可信数据执行对象反序列化，恶意对象图可能触发危险回调或资源消耗。
- **Impact**：构造危险对象并触发非预期代码路径。

#### Evidence

##### 代码片段

**Primary** — `com/luck/picture/lib/PictureExternalPreviewActivity.java:569`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `{'column': 13, 'engine': 'semgrep', 'line': 569, 'path': 'com/luck/picture/lib/PictureExternalPreviewActivity.java', 'rule_id': 'rules.semgrep.ampkit.android.injection-deserialization.source'}`
2. `{'column': 13, 'engine': 'semgrep', 'line': 569, 'path': 'com/luck/picture/lib/PictureExternalPreviewActivity.java', 'rule_id': 'rules.semgrep.ampkit.android.injection-deserialization.sink'}`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.injection-deserialization`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 使用白名单验证反序列化类型。
3. 或使用 JSON 序列化替代 Java 序列化。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.4` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_8366e83f30e6d4351685 · CallbackHandler.handleMessage() receives data from a Messenger IPC message originating from a remote media browser service. The method calls data.getParcelable() and data.getParcelableArrayList() on the untrusted Bundle, triggering deserialization of arbitrary Parcelable objects using the app's class loader. A malicious media browser service (or any app that can bind to the Messenger) can craft a Parcel containing arbitrary Parcelable class names, causing instantiation of unintended classes. The (MediaSessionCompat.Token) cast is unchecked—the object is already fully deserialized before any type validation occurs.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：应用对潜在不可信数据执行对象反序列化，恶意对象图可能触发危险回调或资源消耗。
- **Impact**：构造危险对象并触发非预期代码路径。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/MediaBrowserCompat.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `CallbackHandler.handleMessage`
2. `llm:android.injection-deserialization`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.injection-deserialization`
- 原始证据引用：`["stage/android.injection-deserialization/llm/response.json", "stage/android.injection-deserialization/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Use an instanceof check after getParcelable() before casting. Consider using a filtering ParcelInputStream or a custom ClassLoader that restricts which classes can be deserialized. For the Messenger IPC path, validate the Parcelable class name before instantiation or use SafeParcelable patterns.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_716f82117a576b891c3e · MediaSessionCallbackApi21.onCommand() receives a Bundle from a remote process via the MediaSession.Callback.onCommand() framework callback. Any app that obtains the media session token can call MediaControllerCompat.sendCommand() with arbitrary Bundle contents. The method calls bundle.getParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION) on this untrusted Bundle, triggering deserialization of arbitrary Parcelable objects. The unchecked cast to MediaDescriptionCompat occurs after full deserialization. The same pattern exists in onCustomAction() with bundle.getParcelable(ACTION_ARGUMENT_URI) and bundle.getParcelable(ACTION_ARGUMENT_RATING).

- **Severity**：`High`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：应用对潜在不可信数据执行对象反序列化，恶意对象图可能触发危险回调或资源消耗。
- **Impact**：构造危险对象并触发非预期代码路径。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/session/MediaSessionCompat.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `MediaSessionCallbackApi21.onCommand`
2. `llm:android.injection-deserialization`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.injection-deserialization`
- 原始证据引用：`["stage/android.injection-deserialization/llm/response.json", "stage/android.injection-deserialization/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add instanceof checks after getParcelable() before casting. Validate the Parcelable class name before deserialization. Consider using a Bundle with a restricted ClassLoader that only allows expected types. For high-security contexts, validate the caller's identity before processing the Bundle.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_8366e83f30e6d4351685 · SearchResultReceiver.onReceiveResult() receives a Bundle from a remote media browser service via ResultReceiver IPC. It calls bundle.getParcelableArray(KEY_SEARCH_RESULTS) on the untrusted Bundle, which deserializes an array of arbitrary Parcelable objects. Each element is then cast to MediaItem without an instanceof check (unlike ItemReceiver which does perform an instanceof check). This is a type confusion vulnerability: a malicious service can send Parcelable objects of any type, which will be deserialized and then incorrectly cast. The deserialization of arbitrary Parcelable classes occurs before the unsafe cast, enabling potential gadget chain exploitation.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：应用对潜在不可信数据执行对象反序列化，恶意对象图可能触发危险回调或资源消耗。
- **Impact**：构造危险对象并触发非预期代码路径。

#### Evidence

##### 代码片段

**Source** — `android/support/v4/media/MediaBrowserCompat.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `SearchResultReceiver.onReceiveResult`
2. `llm:android.injection-deserialization`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.injection-deserialization`
- 原始证据引用：`["stage/android.injection-deserialization/llm/response.json", "stage/android.injection-deserialization/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add instanceof MediaItem checks for each element in the parcelableArray, consistent with the pattern used in ItemReceiver.onReceiveResult(). For each element that fails the check, either skip it or call mCallback.onError(). Consider using a typed getParcelableArrayList() with the expected class parameter on API 33+.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.injection-xxe

### fnd_5938bea3f63529593a85 · XML 解析未禁用外部实体 — XXE 漏洞

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

#### Description + Impact

- **Description**：XML 解析器处理外部输入时未能证明已关闭外部实体与 DTD。
- **Impact**：读取本地文件、访问内网资源或造成拒绝服务。

#### Evidence

##### 代码片段

**Primary** — `com/litepal_n/parser/LitePalParser.java:82`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `{'column': 35, 'engine': 'semgrep', 'line': 82, 'path': 'com/litepal_n/parser/LitePalParser.java', 'rule_id': 'rules.semgrep.ampkit.android.injection-xxe.source'}`
2. `{'column': 35, 'engine': 'semgrep', 'line': 82, 'path': 'com/litepal_n/parser/LitePalParser.java', 'rule_id': 'rules.semgrep.ampkit.android.injection-xxe.sink'}`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.injection-xxe`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 禁用外部实体：setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.1` (High)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:H/I:N/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_15a7f67124cdfc5c4d5b · LitePalParser.useSAXParser() creates a SAXParserFactory via SAXParserFactory.newInstance() without calling any setFeature() to disable external entities. The resulting XMLReader is used to parse XML content from getConfigInputStream(). No XXE hardening features (disallow-doctype-decl, external-general-entities, external-parameter-entities) are applied, making the parser vulnerable to XML External Entity attacks if the input XML contains malicious entity definitions.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：XML 解析器处理外部输入时未能证明已关闭外部实体与 DTD。
- **Impact**：读取本地文件、访问内网资源或造成拒绝服务。

#### Evidence

##### 代码片段

**Source** — `com/litepal_n/parser/LitePalParser.java:82`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/litepal_n/parser/LitePalParser.java:85`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `useSAXParser`
2. `llm:XXE 漏洞 — XML 解析未禁用外部实体`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.injection-xxe`
- 原始证据引用：`["stage/android.injection-xxe/llm/response.json", "stage/android.injection-xxe/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add setFeature() calls to disable external entities before using the SAXParserFactory. The recommended approach: SAXParserFactory spf = SAXParserFactory.newInstance()。
3. spf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)。
4. Alternatively, use the existing SAXParserFactorySecurity.getInstance() which already sets external-general-entities and external-parameter-entities to false.。
5. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
6. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.1` (High)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:H/I:N/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_516c9d8c11d925ad3b74 · DocumentBuilderFactorySecurity.getInstance() creates a DocumentBuilderFactory and configures it with setExpandEntityReferences(false), but does NOT call setFeature() to disable external entities. setExpandEntityReferences(false) alone is not sufficient to prevent XXE attacks; according to OWASP, the factory must also set features such as disallow-doctype-decl or external-general-entities/external-parameter-entities to false. This is a security utility class that is intended to provide safe XML parsing but has incomplete XXE protection.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：XML 解析器处理外部输入时未能证明已关闭外部实体与 DTD。
- **Impact**：读取本地文件、访问内网资源或造成拒绝服务。

#### Evidence

##### 代码片段

**Source** — `com/huawei/secure/android/common/xml/DocumentBuilderFactorySecurity.java:9`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/huawei/secure/android/common/xml/DocumentBuilderFactorySecurity.java:13`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `getInstance`
2. `llm:XXE 漏洞 — XML 解析未禁用外部实体`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.injection-xxe`
- 原始证据引用：`["stage/android.injection-xxe/llm/response.json", "stage/android.injection-xxe/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add setFeature() calls to disable external entities in the factory before returning it. Add: factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)。
3. Or alternatively add both: factory.setFeature("http://xml.org/sax/features/external-general-entities", false)。
4. factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false)。
5. factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false)。
6. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
7. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`8.1` (High)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:H/I:N/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.injection-zipslip

### fnd_59be0ea020ade729ce88 · ZIP 条目名直接构造文件路径 — 可能写入目标目录外

- **Severity**：`High`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)
- 分析结论：`needs_review`
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

#### Description + Impact

- **Description**：压缩条目名称参与目标路径构造，未能证明解压路径始终位于目标目录内。
- **Impact**：向目标目录之外写入或覆盖文件。

#### Evidence

##### 代码片段

**Primary** — `com/baidu/idl/main/facesdk/utils/ZipUtils.java:26`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/baidu/idl/main/facesdk/utils/ZipUtils.java:120`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `{'column': 29, 'engine': 'semgrep', 'line': 26, 'path': 'com/baidu/idl/main/facesdk/utils/ZipUtils.java', 'rule_id': 'rules.semgrep.ampkit.android.injection-zipslip.source'}`
2. `{'column': 34, 'engine': 'semgrep', 'line': 120, 'path': 'com/baidu/idl/main/facesdk/utils/ZipUtils.java', 'rule_id': 'rules.semgrep.ampkit.android.injection-zipslip.sink'}`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.injection-zipslip`
- 原始证据引用：`["stage/semgrep/results.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 验证解压路径不包含 '..'。
3. 使用 getCanonicalPath() 检查路径在目标目录内。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.8` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:R/S:U/C:H/I:H/A:H`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.runtime-protection

### fnd_d7029a944b4d5e70e175 · The application declares USE_BIOMETRIC and USE_FINGERPRINT permissions in the manifest, suggesting biometric authentication is used. However, no biometric prompt code is visible in the decompiled Java sources (likely implemented in Flutter/Dart code or obfuscated classes). The risk is that setDeviceCredentialAllowed(true) may be used, allowing fallback to device PIN/pattern, which can be bypassed through shoulder surfing, coercion, or if the device is already unlocked. Without reviewing the actual biometric implementation, this cannot be confirmed.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：凭证或令牌通过普通本地存储持久化，未能证明存在加密与访问控制保护。
- **Impact**：本地凭证泄露，进而导致账号或会话被接管。

#### Evidence

##### 代码片段

**Source** — `N/A:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `N/A`
2. `llm:Missing Root Detection`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.runtime-protection`
- 原始证据引用：`["stage/android.runtime-protection/llm/response.json", "stage/android.runtime-protection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Implement emulator detection using multiple strategies: (1) Check Build.FINGERPRINT for 'generic', 'sdk', 'google_sdk' strings, (2) Check Build.HARDWARE for 'goldfish', 'ranchu', (3) Check Build.MODEL for 'sdk', 'Emulator', (4) Check for absence of sensors (accelerometer, gyroscope), (5) Check telephony state for mock operators, (6) Use a combination of checks to reduce false positives and block or warn when running on an emulator.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_8a33834e44809bae24b1 · The application does not implement any runtime debug detection. There are no calls to Debug.isDebuggerConnected(), no checks for the debuggable flag at runtime, and no anti-debugging techniques. While the manifest declares debuggable:false, there is no runtime enforcement. An attacker can attach a debugger to the running process to inspect sensitive data, bypass logic, or extract credentials. The app also has a DebugActivity that is exported, further increasing risk.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/ui/activity/DebugActivity.java:1`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `N/A:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `class definition`
2. `llm:Missing Debug Detection`
3. `N/A`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.runtime-protection`
- 原始证据引用：`["stage/android.runtime-protection/llm/response.json", "stage/android.runtime-protection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Implement runtime debug detection: (1) Call Debug.isDebuggerConnected() at critical points and on background threads, (2) Use android.os.Process.start() to check for debugging flags, (3) Implement timing-based detection (debuggers cause measurable delays), (4) Consider native anti-debugging via ptrace, (5) Remove or restrict the exported DebugActivity in production builds.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_27de6bd835dcabe064be · The application does not set FLAG_SECURE on any Activity window, allowing screenshots and screen recording of sensitive content. This is particularly concerning for a government procurement application that handles sensitive procurement data, documents, and personal information. Activities like ZcyMainActivity, H5Activity, DocumentActivity, PreviewActivity, and SchemaActivity all display sensitive content without screenshot protection.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“The application does not set FLAG_SECURE on any Activity window, allowing screenshots and screen recording of sensitive content. This is particularly concerning for a government procurement application that handles sensitive procurement data, documents, and personal information. Activities like ZcyMainActivity, H5Activity, DocumentActivity, PreviewActivity, and SchemaActivity all display sensitive content without screenshot protection.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：提高逆向、调试、截屏或运行环境绕过的成功率。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java:1`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `N/A:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onCreate`
2. `llm:Missing Screenshot Protection (FLAG_SECURE)`
3. `N/A`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.runtime-protection`
- 原始证据引用：`["stage/android.runtime-protection/llm/response.json", "stage/android.runtime-protection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Add FLAG_SECURE to all Activities that display sensitive content: In each Activity's onCreate(), call getWindow().setFlags(WindowManager.LayoutParams.FLAG_SECURE, WindowManager.LayoutParams.FLAG_SECURE). Priority activities: ZcyMainActivity, H5Activity, DocumentActivity, PreviewActivity, SchemaActivity. Consider applying FLAG_SECURE in a base Activity class (e.g., BaseActivity) to ensure consistent protection.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_b5334dddfa6f95524383 · When allow_device_credential is enabled, the BiometricPrompt framework calls onAuthenticationSucceeded with a null CryptoObject via the DeviceCredentialHandlerBridge. This makes device credential (PIN/pattern) authentication indistinguishable from biometric authentication at the callback level. An attacker who obtains the device PIN can bypass the biometric requirement entirely, and the app's callback cannot programmatically enforce biometric-only authentication. The CryptoObject is null because device credential authentication cannot be cryptographically bound, yet the same success callback is invoked.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：凭证或令牌通过普通本地存储持久化，未能证明存在加密与访问控制保护。
- **Impact**：本地凭证泄露，进而导致账号或会话被接管。

#### Evidence

##### 代码片段

**Source** — `androidx/biometric/BiometricPrompt.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `maybeHandleDeviceCredentialResult`
2. `llm:biometric_bypass_device_credential_fallback`
3. `onAuthenticationSucceeded`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.runtime-protection`
- 原始证据引用：`["stage/android.runtime-protection/llm/response.json", "stage/android.runtime-protection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Either (a) disable device credential fallback by setting allow_device_credential to false and provide a custom negative button instead, or (b) in the onAuthenticationSucceeded callback, check if AuthenticationResult.getCryptoObject() is null and treat it as a weaker authentication factor, requiring additional verification for high-security operations. For strongest security, always use authenticate(PromptInfo, CryptoObject) which explicitly prohibits device credential fallback.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_83733d640693a019c97f · The DeviceCredentialHandlerBridge uses a static singleton pattern (sInstance) that stores the authentication callback, executor, and result state. The setDeviceCredentialResult(int) method is package-private and can be invoked via reflection from any context with access to the app's classloader. An attacker with runtime code execution (e.g., via dynamic loading, Frida, or a malicious library) can call setDeviceCredentialResult(1) and then trigger the callback chain to bypass biometric authentication entirely. No integrity check or access control protects the bridge state.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：凭证或令牌通过普通本地存储持久化，未能证明存在加密与访问控制保护。
- **Impact**：本地凭证泄露，进而导致账号或会话被接管。

#### Evidence

##### 代码片段

**Source** — `androidx/biometric/DeviceCredentialHandlerBridge.java:1`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/biometric/BiometricPrompt.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `setDeviceCredentialResult`
2. `llm:biometric_bypass_reflection_singleton`
3. `maybeHandleDeviceCredentialResult`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.runtime-protection`
- 原始证据引用：`["stage/android.runtime-protection/llm/response.json", "stage/android.runtime-protection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Implement root detection and anti-tampering measures to prevent runtime code injection. Use the CryptoObject-based authenticate() method to cryptographically bind the biometric result to the operation. Consider adding a server-side challenge-response mechanism so that biometric results cannot be replayed or injected. Validate the bridge state against expected lifecycle events before accepting the result.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_bfefddfda8c04c3bba0d · The application does not implement any root detection mechanism. While the initial scan found the absence of debug detection, root detection is a distinct and critical runtime protection gap. A rooted device allows an attacker to bypass all client-side protections including biometric authentication (via Xposed/Frida hooks), FLAG_SECURE (via screen recording at OS level), and any file-based protections. The absence of root detection fundamentally undermines all other runtime protections.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M7 Insufficient Binary Protections (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“The application does not implement any root detection mechanism. While the initial scan found the absence of debug detection, root detection is a distinct and critical runtime protection gap. A rooted device allows an attacker to bypass all client-side protections including biometric authentication (via Xposed/Frida hooks), FLAG_SECURE (via screen recording at OS level), and any file-based protections. The absence of root detection fundamentally undermines all other runtime protections.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：提高逆向、调试、截屏或运行环境绕过的成功率。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `N/A`
2. `llm:no_root_detection`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.runtime-protection`
- 原始证据引用：`["stage/android.runtime-protection/llm/response.json", "stage/android.runtime-protection/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Implement multi-layered root detection: (1) Check for common root binaries (su, busybox) and Magisk indicators, (2) Check for root-related packages (eu.chainfire.supersu, com.topjohnwu.magisk), (3) Verify build tags don't contain 'test-keys', (4) Use Google Play Integrity API (replacing SafetyNet) for server-side attestation, (5) Detect runtime hooking frameworks (Frida, Xposed), (6) Respond to root detection by disabling sensitive features or terminating the app.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`3.6` (Low)
- **Vector**：`CVSS:3.1/AV:L/AC:H/PR:L/UI:N/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.sdk-risk

### fnd_de4f8cf95b974b3faf16 · 应用集成了多个广告和追踪 SDK，并通过 AndroidManifest 声明了大量数据采集相关权限，包括 Google 广告 ID (AD_ID)、OAID (MSA SupplementaryDID)、设备电话状态 (READ_PHONE_STATE)、已安装应用列表 (QUERY_ALL_PACKAGES) 以及精确/粗略位置信息。这些权限组合允许第三方 SDK 对用户进行跨应用追踪和画像。

- **Severity**：`High`
- **OWASP Mobile Top 10**：M2 Inadequate Supply Chain Security (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“应用集成了多个广告和追踪 SDK，并通过 AndroidManifest 声明了大量数据采集相关权限，包括 Google 广告 ID (AD_ID)、OAID (MSA SupplementaryDID)、设备电话状态 (READ_PHONE_STATE)、已安装应用列表 (QUERY_ALL_PACKAGES) 以及精确/粗略位置信息。这些权限组合允许第三方 SDK 对用户进行跨应用追踪和画像。”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：第三方组件引入已知漏洞、数据采集或供应链风险。

#### Evidence

##### 代码片段

**Source** — `AndroidManifest.xml:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `N/A`
2. `llm:第三方 SDK 风险：SDK 数据采集 — 广告 ID 与设备标识符收集`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove unnecessary permissions (AD_ID, QUERY_ALL_PACKAGES, READ_PHONE_STATE). Use runtime permission requests for location. Provide opt-out mechanisms for advertising ID. Minimize SDK data collection to what is strictly necessary.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`4.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_3b27e17c74af7e8ae40a · Bytedance AppLog SDK 的 Collector 类继承 BroadcastReceiver，通过 EMBED_K_DATA extra 接收字符串数组数据并传递给 f.j() 进行处理。该组件作为数据收集管道，将应用事件和行为数据上报至字节跳动服务器。该接收器未在代码中设置权限保护（需检查 manifest 声明），且与穿山甲广告 SDK 深度集成。

- **Severity**：`High`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `com/bytedance/embedapplog/collector/Collector.java:12`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/bytedance/embedapplog/collector/Collector.java:15`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onReceive`
2. `llm:第三方 SDK 风险：SDK 数据采集 — 字节跳动 AppLog Collector 广播接收器数据收集`
3. `f.j(stringArrayExtra)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Register the BroadcastReceiver with a custom signature permission to prevent unauthorized broadcasts. Add data validation before processing. Consider using LocalBroadcastManager for internal events.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_ac925c9121893d4e1372 · Beizi 广告 SDK (com.beizi.ad) 集成了完整的广告展示、追踪和 APK 下载安装功能。SDK 通过 com.beizi.ad.internal.h.l 类进行追踪上报（多次调用 l.a()），通过 com.beizi.ad.internal.f.c 类渲染广告内容并收集交互数据，通过 com.beizi.ad.lance.a.m 类进行日志记录。SDK 收集广告点击、曝光、摇一摇、区域点击等多种用户交互事件，并通过 AdSpacesBean.BuyerBean 获取广告空间 ID 和追踪参数。

- **Severity**：`High`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `com/beizi/ad/v2/activity/BeiZiNewInterstitialActivity.java:1`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/beizi/ad/v2/activity/BeiZiNewInterstitialActivity.java:460`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `N/A (SDK package-level)`
2. `llm:第三方 SDK 风险：SDK 数据采集 — Beizi 广告 SDK 追踪与数据收集`
3. `cVarM.a(this.f7088c, dVar, ...)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Evaluate whether Beizi Ad SDK is necessary. If required, configure the SDK to minimize data collection. Implement consent-based data collection. Audit the SDK's network traffic to understand what data is being sent.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_b08c3732136d196b4400 · 应用集成了字节跳动穿山甲广告 SDK (com.bytedance.sdk.openadsdk)，包含 TTAdSdk、TTFileProvider、TTMultiProvider 和 TTDelegateActivity 等组件。TTMultiProvider 是一个导出的 ContentProvider，可被外部应用访问。TTDelegateActivity 处理多种广告操作（打开 URL、下载安装 APK、请求权限等），其 type 参数通过 Intent 传入并用于 switch 分支，可能存在未授权操作风险。穿山甲 SDK 历史上存在多个安全漏洞，包括 WebView 远程代码执行、隐私数据泄露等 CVE。

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M4 Insufficient Input/Output Validation (2024)；M8 Security Misconfiguration (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“应用集成了字节跳动穿山甲广告 SDK (com.bytedance.sdk.openadsdk)，包含 TTAdSdk、TTFileProvider、TTMultiProvider 和 TTDelegateActivity 等组件。TTMultiProvider 是一个导出的 ContentProvider，可被外部应用访问。TTDelegateActivity 处理多种广告操作（打开 URL、下载安装 APK、请求权限等），其 type 参数通过 Intent 传入并用于 switch 分支，可能存在未授权操作风险。穿山甲 SDK 历史上存在多个安全漏洞，包括 WebView 远程代码执行、隐私数据泄露等 CVE。”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：第三方组件引入已知漏洞、数据采集或供应链风险。

#### Evidence

##### 代码片段

**Source** — `com/bytedance/sdk/openadsdk/multipro/TTMultiProvider.java:1`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/bytedance/sdk/openadsdk/multipro/TTMultiProvider.java:24`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `N/A (SDK package)`
2. `llm:第三方 SDK 风险：已知漏洞版本 — 字节跳动穿山甲广告 SDK (Pangolin/TTAdSdk)`
3. `query/insert/update/delete`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Update Pangolin SDK to the latest version. Restrict TTMultiProvider access with a signature-level permission. Audit TTDelegateActivity for intent injection vulnerabilities. Consider using a more privacy-focused advertising SDK.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.4` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:L/PR:N/UI:R/S:U/C:L/I:L/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_3b24572b58ba43dce78e · 应用集成了阿里云推送 SDK (com.alibaba.sdk.android.push) 以及多个厂商推送通道：华为推送 (com.huawei.hms.push)、小米推送 (com.xiaomi.push)、Vivo 推送 (com.vivo.push.sdk)、魅族推送 (com.meizu.flyme.push)、OPPO 推送。每个推送 SDK 都会收集设备标识符用于注册推送通道。MyMessageIntentService 和 PushMessageReceiver 将推送通知数据（标题、内容、扩展参数）转发给应用主界面处理，其中包含 URL 和深度链接参数。

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“应用集成了阿里云推送 SDK (com.alibaba.sdk.android.push) 以及多个厂商推送通道：华为推送 (com.huawei.hms.push)、小米推送 (com.xiaomi.push)、Vivo 推送 (com.vivo.push.sdk)、魅族推送 (com.meizu.flyme.push)、OPPO 推送。每个推送 SDK 都会收集设备标识符用于注册推送通道。MyMessageIntentService 和 PushMessageReceiver 将推送通知数据（标题、内容、扩展参数）转发给应用主界面处理，其中包含 URL 和深度链接参数。”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：第三方组件引入已知漏洞、数据采集或供应链风险。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/push/MyMessageIntentService.java:1`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java:433`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onNotificationOpened`
2. `llm:第三方 SDK 风险：SDK 数据采集 — 阿里云推送 SDK 与多厂商推送通道数据收集`
3. `g (onNotificationOpened handler)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Validate URLs from push notifications against an allowlist before loading in WebView. Minimize the number of push SDK channels to reduce data collection surface. Implement URL scheme validation for deep links.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_845e74ba190fec625bfd · 应用集成了 AdScope/AMPS 追踪 SDK (xyz.adscope.amps)，在 ZcyMainActivity 中使用 AMPSConstants 常量构建追踪事件。追踪事件包含点击事件类型 (FREQUENCY_EVENT_TYPE_CLICK)、用户 ID (uuid, uid)、屏幕信息 (scr)、坐标 (mx, my) 和时间戳等数据。这些数据通过 hz1.n().C() 方法上报。

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“应用集成了 AdScope/AMPS 追踪 SDK (xyz.adscope.amps)，在 ZcyMainActivity 中使用 AMPSConstants 常量构建追踪事件。追踪事件包含点击事件类型 (FREQUENCY_EVENT_TYPE_CLICK)、用户 ID (uuid, uid)、屏幕信息 (scr)、坐标 (mx, my) 和时间戳等数据。这些数据通过 hz1.n().C() 方法上报。”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：第三方组件引入已知漏洞、数据采集或供应链风险。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java:200`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java:216`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `A(String str)`
2. `llm:第三方 SDK 风险：SDK 数据采集 — AdScope (AMPS) 追踪 SDK`
3. `hz1.n().C(this, jSONObject)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Implement user consent before collecting tracking data. Anonymize user identifiers (uuid, uid) before sending. Reduce the amount of data collected per event. Consider removing the AdScope SDK if not essential.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_044edfcfb89376dd55b2 · UMeng Analytics SDK (com.umeng.analytics, com.umeng.ccg, com.umeng.commonsdk) has been deeply integrated into AndroidX support libraries via bytecode weaving. Obfuscated UMeng classes (com.umeng.analytics.pro.f, com.umeng.analytics.pro.ei, com.umeng.analytics.pro.bd, com.umeng.analytics.pro.bx, com.umeng.ccg.a, com.umeng.commonsdk.config.d) replace standard Kotlin intrinsics and string constants throughout AndroidX code. For example, pn1.f(context, f.X) replaces Intrinsics.checkParameterIsNotNull(context, "context") in ComponentDialog, ContextAwareHelper, ActivityResultContracts, and dozens of other classes. com.umeng.ccg.a.z replaces the string "action" in AnimatorKt and SharedPreferencesKt. This deep integration allows UMeng to hook into every AndroidX component lifecycle and user interaction, collecting far more data than a normal SDK integration would permit.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `androidx/activity/ComponentDialog.java:29`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `<init>`
2. `llm:android.sdk-risk`
3. `pn1.f(context, f.X)`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Rebuild AndroidX libraries from clean source without UMeng bytecode weaving. Use ProGuard/R8 rules to strip UMeng classes. If UMeng analytics is needed, integrate it through standard SDK initialization with explicit user consent, not through bytecode modification of support libraries.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_25e9070598609526ec4c · Bytedance穿山甲 SDK constants (TTAdConstant) are used in security-sensitive AndroidX code — specifically PendingIntentCompat and JobIntentService. In PendingIntentCompat.addMutabilityFlags(), TTAdConstant.KEY_CLICK_AREA is used as the FLAG_IMMUTABLE value (0x04000000). In JobIntentService.CompatWorkEnqueuer.serviceProcessingStarted(), TTAdConstant.AD_MAX_EVENT_TIME is used as a WakeLock timeout. This cross-SDK constant sharing indicates that the Bytedance ad SDK has been merged into the AndroidX library at the bytecode level, creating a supply chain risk: if the ad SDK is updated and these constant values change, PendingIntents could be created as mutable (allowing privilege escalation) or WakeLocks could be held indefinitely (causing battery drain).

- **Severity**：`High`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“Bytedance穿山甲 SDK constants (TTAdConstant) are used in security-sensitive AndroidX code — specifically PendingIntentCompat and JobIntentService. In PendingIntentCompat.addMutabilityFlags(), TTAdConstant.KEY_CLICK_AREA is used as the FLAG_IMMUTABLE value (0x04000000). In JobIntentService.CompatWorkEnqueuer.serviceProcessingStarted(), TTAdConstant.AD_MAX_EVENT_TIME is used as a WakeLock timeout. This cross-SDK constant sharing indicates that the Bytedance ad SDK has been merged into the AndroidX library at the bytecode level, creating a supply chain risk: if the ad SDK is updated and these constant values change, PendingIntents could be created as mutable (allowing privilege escalation) or WakeLocks could be held indefinitely (causing battery drain).”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：第三方组件引入已知漏洞、数据采集或供应链风险。

#### Evidence

##### 代码片段

**Source** — `androidx/core/app/PendingIntentCompat.java:51`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `addMutabilityFlags`
2. `llm:android.sdk-risk`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Replace TTAdConstant.KEY_CLICK_AREA with the literal FLAG_IMMUTABLE value (0x04000000 = 67108864) and TTAdConstant.AD_MAX_EVENT_TIME with an appropriate timeout constant. Rebuild AndroidX libraries from clean source without SDK bytecode merging.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_ddb0b1dac0ede9dd73d2 · Xiaomi MiPush SDK (com.xiaomi.mipush.sdk.Constants) is referenced in ConstraintSet.convertReferenceString(), where Constants.ACCEPT_TIME_SEPARATOR_SP is used as a string delimiter. This indicates Xiaomi MiPush SDK integration that was not identified in the initial scan. Xiaomi MiPush SDK collects device identifiers (IMEI, OAID, Android ID), app usage data, and push token information, and transmits them to Xiaomi servers. The initial scan only identified Alibaba Cloud Push and Huawei Push channels, missing the Xiaomi push channel.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M1 Improper Credential Usage (2024)；M9 Insecure Data Storage (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“Xiaomi MiPush SDK (com.xiaomi.mipush.sdk.Constants) is referenced in ConstraintSet.convertReferenceString(), where Constants.ACCEPT_TIME_SEPARATOR_SP is used as a string delimiter. This indicates Xiaomi MiPush SDK integration that was not identified in the initial scan. Xiaomi MiPush SDK collects device identifiers (IMEI, OAID, Android ID), app usage data, and push token information, and transmits them to Xiaomi servers. The initial scan only identified Alibaba Cloud Push and Huawei Push channels, missing the Xiaomi push channel.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：第三方组件引入已知漏洞、数据采集或供应链风险。

#### Evidence

##### 代码片段

**Source** — `androidx/constraintlayout/widget/ConstraintSet.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `convertReferenceString`
2. `llm:android.sdk-risk`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Review the manifest for Xiaomi MiPush service declarations. If push notifications are needed, use the app's own push channel implementation rather than a third-party SDK that collects device identifiers. Ensure user consent is obtained before any data collection.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_6a10d69ed1d1efe31865 · Multiple third-party SDKs (UMeng, Bytedance, Beizi, Xiaomi MiPush, LitePal) share string constants through AndroidX bytecode merging, creating a cross-SDK data sharing channel. For example: com.umeng.analytics.pro.ei.k (value 13) is used as a switch case index in AppCompatViewInflater; com.umeng.analytics.pro.cj.r/s ('start'/'end') are used as side names in ConstraintSet; com.beizi.fusion.widget.ScrollClickView.DIR_LEFT/DIR_RIGHT are used as direction names in ConstraintSet; com.litepal_n.parser.LitePalParser.ATTR_CLASS/NODE_STORAGE are used in AppCompatViewInflater and ContextCompat. This shared constant pool means all these SDKs can reference each other's classes and data structures at runtime, potentially enabling unauthorized data sharing between SDKs.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M2 Inadequate Supply Chain Security (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“Multiple third-party SDKs (UMeng, Bytedance, Beizi, Xiaomi MiPush, LitePal) share string constants through AndroidX bytecode merging, creating a cross-SDK data sharing channel. For example: com.umeng.analytics.pro.ei.k (value 13) is used as a switch case index in AppCompatViewInflater; com.umeng.analytics.pro.cj.r/s ('start'/'end') are used as side names in ConstraintSet; com.beizi.fusion.widget.ScrollClickView.DIR_LEFT/DIR_RIGHT are used as direction names in ConstraintSet; com.litepal_n.parser.LitePalParser.ATTR_CLASS/NODE_STORAGE are used in AppCompatViewInflater and ContextCompat. This shared constant pool means all these SDKs can reference each other's classes and data structures at runtime, potentially enabling unauthorized data sharing between SDKs.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：第三方组件引入已知漏洞、数据采集或供应链风险。

#### Evidence

##### 代码片段

**Source** — `androidx/appcompat/app/AppCompatViewInflater.java:1`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/constraintlayout/widget/ConstraintSet.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `createView`
2. `llm:android.sdk-risk`
3. `sideToString`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Isolate SDKs by keeping them in separate DEX files or using separate classloaders. Rebuild AndroidX libraries from clean source without SDK bytecode merging. Use R8/ProGuard to minimize the SDK API surface accessible to other SDKs.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`4.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_ed4a751452829a9396ad · UMeng Crash Catch Guard module (com.umeng.ccg.a) is woven into the AndroidX library, replacing standard Kotlin action/callback parameter names. In AnimatorKt, the string 'action' in addListener/doOnCancel/doOnEnd/etc. is replaced with com.umeng.ccg.a.z. In SharedPreferencesKt, the same pattern is used for the edit() function's action parameter. The UMeng CCG module is designed to catch crashes and report them, but its integration at the bytecode level means it can also intercept all animation callbacks, SharedPreferences edits, and other user interactions that pass through these woven entry points. This represents a data collection risk beyond what the initial scan identified for UMeng.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M2 Inadequate Supply Chain Security (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“UMeng Crash Catch Guard module (com.umeng.ccg.a) is woven into the AndroidX library, replacing standard Kotlin action/callback parameter names. In AnimatorKt, the string 'action' in addListener/doOnCancel/doOnEnd/etc. is replaced with com.umeng.ccg.a.z. In SharedPreferencesKt, the same pattern is used for the edit() function's action parameter. The UMeng CCG module is designed to catch crashes and report them, but its integration at the bytecode level means it can also intercept all animation callbacks, SharedPreferences edits, and other user interactions that pass through these woven entry points. This represents a data collection risk beyond what the initial scan identified for UMeng.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：第三方组件引入已知漏洞、数据采集或供应链风险。

#### Evidence

##### 代码片段

**Source** — `androidx/core/animation/AnimatorKt.java:1`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `androidx/core/content/SharedPreferencesKt.java:1`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `addListener`
2. `llm:android.sdk-risk`
3. `edit`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.sdk-risk`
- 原始证据引用：`["stage/android.sdk-risk/llm/response.json", "stage/android.sdk-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove UMeng CCG bytecode weaving from AndroidX libraries. If crash reporting is needed, use a standard crash reporting SDK with explicit user consent and a clear privacy policy. Do not allow crash reporting SDKs to intercept SharedPreferences or animation callbacks.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`4.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:H/PR:N/UI:R/S:U/C:L/I:L/A:L`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## android.privacy-risk

### fnd_5ed2ed918c40b07d118e · The app declares multiple device identifier permissions (READ_PHONE_STATE for IMEI, com.google.android.gms.permission.AD_ID for advertising ID, com.asus.msa.SupplementaryDID.ACCESS and freemme.permission.msa for OAID) and includes the Bytedance AppLog SDK (com.bytedance.embedapplog.collector.Collector) which actively collects device fingerprint data. The Collector BroadcastReceiver receives device data via the 'EMBED_K_DATA' intent extra and processes it through f.j(). This combination of permissions and SDKs enables comprehensive device fingerprinting including IMEI, Android ID, advertising ID, and OAID — far exceeding the stated purpose of a government procurement client app.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `AndroidManifest.xml:0`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/bytedance/embedapplog/collector/Collector.java:12`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `permissions_declaration`
2. `llm:隐私合规风险：设备指纹采集`
3. `onReceive`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.privacy-risk`
- 原始证据引用：`["stage/android.privacy-risk/llm/response.json", "stage/android.privacy-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove unnecessary device identifier permissions (READ_PHONE_STATE, AD_ID, SupplementaryDID.ACCESS, msa). If device fingerprinting is required for anti-fraud, use only the Advertising ID with proper user consent and opt-out mechanism. Remove or limit the Bytedance AppLog SDK's data collection scope. Document all device identifiers collected in the privacy policy.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_c6d88a84d474da7d533a · ZcyMainActivity.A() explicitly collects device/user identifiers — uuid via ii3.m(this) and uid via ii3.g(this) — along with screen resolution and other telemetry, then sends them to analytics via hz1.n().C(this, jSONObject). This constitutes device fingerprinting and user tracking within the app's own code.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`heuristic_only`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“ZcyMainActivity.A() explicitly collects device/user identifiers — uuid via ii3.m(this) and uid via ii3.g(this) — along with screen resolution and other telemetry, then sends them to analytics via hz1.n().C(this, jSONObject). This constitutes device fingerprinting and user tracking within the app's own code.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：个人信息被超范围采集、使用或披露。

#### Evidence

##### 代码片段

**Source** — `cn/gov/zcy/gpcclient/ui/activity/ZcyMainActivity.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `A`
2. `llm:隐私合规风险：设备指纹采集`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.privacy-risk`
- 原始证据引用：`["stage/android.privacy-risk/llm/response.json", "stage/android.privacy-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Ensure that uuid and uid collection only occurs after explicit user consent. Document the purpose of collecting these identifiers. Consider using anonymized identifiers instead of device-level IDs. Limit collection to the minimum necessary for the app's stated purpose.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_4ac23652fb831731783d · The app requests both ACCESS_FINE_LOCATION and ACCESS_COARSE_LOCATION permissions, which enables precise GPS location tracking. For a government procurement client (浙江政府采购), fine-grained location access exceeds the app's stated purpose. Additionally, the app requests QUERY_ALL_PACKAGES which allows enumeration of all installed applications on the device, and GET_ACCOUNTS which accesses device account information. These permissions collectively enable excessive data collection beyond what a procurement app needs.

- **Severity**：`High`
- **OWASP Mobile Top 10**：M10 Insufficient Cryptography (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：静态分析在代码或配置中发现与“The app requests both ACCESS_FINE_LOCATION and ACCESS_COARSE_LOCATION permissions, which enables precise GPS location tracking. For a government procurement client (浙江政府采购), fine-grained location access exceeds the app's stated purpose. Additionally, the app requests QUERY_ALL_PACKAGES which allows enumeration of all installed applications on the device, and GET_ACCOUNTS which accesses device account information. These permissions collectively enable excessive data collection beyond what a procurement app needs.”一致的安全风险模式，需结合入口可达性、参数来源和访问控制确认利用条件。
- **Impact**：个人信息被超范围采集、使用或披露。

#### Evidence

##### 代码片段

**Source** — `AndroidManifest.xml:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `permissions_declaration`
2. `llm:隐私合规风险：过度数据采集`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.privacy-risk`
- 原始证据引用：`["stage/android.privacy-risk/llm/response.json", "stage/android.privacy-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Remove ACCESS_FINE_LOCATION if not strictly necessary。
3. use ACCESS_COARSE_LOCATION only if location is needed. Remove QUERY_ALL_PACKAGES unless there is a specific need (e.g., detecting payment apps). Remove GET_ACCOUNTS if not needed. Document all data collection purposes in the privacy policy. Ensure location data is not shared with third-party advertising SDKs.。
4. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
5. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`7.7` (High)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:N/UI:N/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_62c7c6dc06e95a7245fa · The app integrates multiple third-party advertising SDKs (Bytedance Open Ad SDK com.bytedance.sdk.openadsdk, BeiZi Ad SDK com.beizi.ad) that access sensitive APIs without clear purpose disclosure. The BeiZi ad SDK includes activities for interstitial ads, reward video ads, and download dialogs that collect device information. The Bytedance Open Ad SDK includes TTMultiProvider (a ContentProvider) that exposes an ITTProvider interface. These SDKs typically collect device identifiers, location, and behavior data for ad targeting, which is not clearly disclosed as a purpose of the government procurement app.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M6 Inadequate Privacy Controls (2024)
- 分析结论：`needs_review`
- 证据类型：`static_llm_analysis`
- 置信度：`medium`

#### Description + Impact

- **Description**：代码将数据写入系统日志。若参数包含账号、令牌、身份信息或业务数据，日志读取方、调试工具或日志采集 SDK 可能获得这些内容。
- **Impact**：敏感信息进入日志，并被调试、采集或读取。

#### Evidence

##### 代码片段

**Source** — `com/beizi/ad/v2/activity/BeiZiNewInterstitialActivity.java:0`

当前证据包未提供可读取的 JADX 代码片段。

**Sink** — `com/bytedance/sdk/openadsdk/multipro/TTMultiProvider.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `onCreate`
2. `llm:隐私合规风险：敏感 API 访问`
3. `query`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`not_seen`
- Guard 策略：`android.privacy-risk`
- 原始证据引用：`["stage/android.privacy-risk/llm/response.json", "stage/android.privacy-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. Minimize or remove third-party advertising SDKs if they are not essential to the app's purpose. If ad SDKs are needed, configure them to limit data collection to the minimum necessary. Provide clear disclosure in the privacy policy about what data is collected by each SDK and for what purpose. Consider using SDK configuration options to disable device identifier and location collection.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`5.5` (Medium)
- **Vector**：`CVSS:3.1/AV:L/AC:L/PR:L/UI:N/S:U/C:H/I:N/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

### fnd_f5a80dabfc6b9a058af6 · TwilightManager implicitly accesses the user's precise geographic location (latitude/longitude) via LocationManager.getLastKnownLocation() for both GPS and network providers during day/night auto-mode calculation. This location access is triggered through the AutoTimeNightModeManager broadcast receiver chain (TIME_SET/TIMEZONE_CHANGED/TIME_TICK) and is not obvious to users or auditors as it serves a UI-theming purpose rather than a location feature. The @SuppressLint({'MissingPermission'}) annotation suppresses lint warnings, and the Baidu Maps SDK constant (MapController.LOCATION_LAYER_TAG) is used instead of the standard Context.LOCATION_SERVICE, indicating cross-SDK integration. The obtained location coordinates are passed to TwilightCalculator.calculateTwilight() and stored in TwilightState, persisting for the next update cycle.

- **Severity**：`Medium`
- **OWASP Mobile Top 10**：M5 Insecure Communication (2024)
- 分析结论：`heuristic_only`
- 证据类型：`llm_gap_analysis`
- 置信度：`low`

#### Description + Impact

- **Description**：证书或主机名校验被绕过，应用可能接受攻击者控制的 TLS 连接。
- **Impact**：通信内容被中间人窃听或篡改。

#### Evidence

##### 代码片段

**Source** — `androidx/appcompat/app/TwilightManager.java:0`

当前证据包未提供可读取的 JADX 代码片段。

##### API 追踪

1. `getLastKnownLocation`
2. `llm:android.privacy-risk`
3. `updateState`

##### 运行时截图

未采集运行时截图；本 finding 当前仅使用静态证据。

- Guard 状态：`seen_not_proven`
- Guard 策略：`android.privacy-risk`
- 原始证据引用：`["stage/android.privacy-risk/llm/response.json", "stage/android.privacy-risk/llm/intermediate-context.json"]`

#### Remediation

1. 确认报告中的代码锚点、攻击入口和受影响业务路径。
2. 1. Remove implicit location access from the day/night auto-mode feature, or replace with a user-opt-in mechanism that clearly discloses the location access purpose. 2. Consider using the system's time-only heuristic (the fallback already implemented in isNight() when location is unavailable) as the default, avoiding location access entirely. 3. If location access is deemed necessary, add explicit user consent UI before enabling auto time-based night mode. 4. Remove the @SuppressLint annotation to allow static analysis tools to flag this pattern. 5. Replace MapController.LOCATION_LAYER_TAG with Context.LOCATION_SERVICE for clarity and to avoid Baidu SDK dependency in this code path.。
3. 新增正向、拒绝分支和绕过用例，验证修复在异常输入下保持 fail-closed。
4. 重新构建 APK 并运行对应 AMPKIT 场景，确认 finding 消失或 Guard 被机器证据证明有效。

#### CVSS Score

- **CVSS v3.1 Base Score**：`6.8` (Medium)
- **Vector**：`CVSS:3.1/AV:N/AC:H/PR:N/UI:R/S:U/C:H/I:H/A:N`
- **说明**：基于报告中的静态攻击前提和潜在技术影响计算；不代替环境风险评估。

## Coverage

- 覆盖缺口：`0`
- 阶段摘要：`{}`

```json
[]
```

完整 coverage 与错误明细见 `coverage.json`。
