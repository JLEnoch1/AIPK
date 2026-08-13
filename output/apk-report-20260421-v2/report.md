# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260731T091915+0800`
- 运行状态：`COMPLETED`
- APK SHA-256：`8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63`
- 场景：`android.deeplink-webview, android.intent-redirect`
- 结论：proven=0，suppressed=1，needs_review=6，heuristic_only=0，not_seen=0，inconclusive=0
- 证据类型：taint_path=0，heuristic=2，manifest=0，llm=0，gap=0，incomplete=0
- 70 项检测矩阵：本 profile 不适用

> 静态扫描未发现 finding 不等于应用安全；结论只覆盖本报告列出的场景与 coverage。

## Findings

## android.deeplink-webview

### fnd_5ae4501a380eeb73f084 · needs_review

**DeepLink 到 WebView 路径分析需人工审查**

- 位置：`androidx/core/content/FileProvider.java:315` (approximate)
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

**利用链路**：
1. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）

- Guard：`heuristic`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：仅允许业务需要的 https host；校验失败立即返回，并复测本场景。

### fnd_579394f3dbd33c1d3778 · actionable_static

**The fromMediaDescription() method in MediaDescriptionCompat extracts a Uri from extras and sets it using builder.setMediaUri(uri) without validation, which could originate from a DeepLink and be used to load content into a WebView.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/MediaDescriptionCompat.java:120`
2. 到达危险 API `WebView.loadUrl`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Add proper validation to the Uri extracted from extras in MediaDescriptionCompat.fromMediaDescription() before using it to load content into a WebView. Implement strict validation to ensure the Uri uses safe schemes and doesn't contain malicious parameters.

### fnd_aa242fefbd671872c268 · actionable_static

**The getDescription() method in MediaMetadataCompat parses a string into a Uri using Uri.parse() without proper validation, which could originate from a DeepLink and be used to load content into a WebView.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/MediaMetadataCompat.java:180`
2. 到达危险 API `WebView.loadUrl`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Add proper validation to the Uri parsed from string in MediaMetadataCompat.getDescription() before using it to load content into a WebView. Validate the Uri scheme and parameters to prevent loading of malicious content.

### fnd_76c64ed15d4b68c0dd72 · needs_review

**The playFromUri() method in TransportControlsApi21 creates a Bundle with the Uri and sends it as a custom action without proper validation of the Uri contents.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/session/MediaControllerCompat.java:350`
2. 到达危险 API `WebView.loadUrl`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Add proper validation to the Uri and bundle in TransportControlsApi21.playFromUri() before using them to load content into a WebView. Implement scheme validation to ensure only safe schemes like https and http are allowed.

### fnd_c3c2ddcce6a8b1cf20e1 · needs_review

**The onPlayFromUri() method in MediaSessionCompat.Callback handles external data without sanitization of the Uri or bundle parameters.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/session/MediaSessionCompat.java:650`
2. 到达危险 API `WebView.loadUrl`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Add proper validation to the Uri and bundle parameters in MediaSessionCompat.Callback.onPlayFromUri() before using them to load content into a WebView. Validate both the Uri scheme and bundle contents for malicious payloads.

## android.intent-redirect

### fnd_90f1068cd77748412226 · actionable_static

**在MenuItemWrapperICS.java中，invoke()方法直接将this.mIntent传递给startActivity()而没有进行任何保护。如果此Intent来自外部源且Activity是导出的，这可能导致任意Activity启动。**

- 置信度：`medium`

**利用链路**：
1. 攻击者数据进入 source 位置 `androidx/appcompat/view/menu/MenuItemWrapperICS.java:313`
2. 到达危险 API `invoke`
3. 危险调用位置 `androidx/appcompat/view/menu/MenuItemWrapperICS.java:315`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`medium`
- LLM 污点流描述：外部数据 -> Intent对象 -> startActivity()
- LLM Guard 描述：未找到保护措施
- **修复建议**：在传递给startActivity()之前设置Intent的组件或包，或验证Intent以确保它指向受信任的组件。

### fnd_555ff156eef7131ba46a · actionable_static

**在MenuItemImpl.java中，invoke()方法直接将this.mIntent传递给startActivity()而没有进行任何保护。如果此Intent来自外部源且Activity是导出的，这可能导致任意Activity启动。**

- 置信度：`medium`

**利用链路**：
1. 攻击者数据进入 source 位置 `androidx/appcompat/view/menu/MenuItemImpl.java:404`
2. 到达危险 API `invoke`
3. 危险调用位置 `androidx/appcompat/view/menu/MenuItemImpl.java:410`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`medium`
- LLM 污点流描述：外部数据 -> Intent对象 -> startActivity()
- LLM Guard 描述：未找到保护措施
- **修复建议**：在传递给startActivity()之前设置Intent的组件或包，或验证Intent以确保它指向受信任的组件。

### fnd_aa1e67afa08ee12d0f07 · actionable_static

**在ActionMenuItem.java中，invoke()方法直接将this.mIntent传递给startActivity()而没有进行任何保护。如果此Intent来自外部源且Activity是导出的，这可能导致任意Activity启动。**

- 置信度：`medium`

**利用链路**：
1. 攻击者数据进入 source 位置 `androidx/appcompat/view/menu/ActionMenuItem.java:118`
2. 到达危险 API `invoke`
3. 危险调用位置 `androidx/appcompat/view/menu/ActionMenuItem.java:120`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`medium`
- LLM 污点流描述：外部数据 -> Intent对象 -> startActivity()
- LLM Guard 描述：未找到保护措施
- **修复建议**：在传递给startActivity()之前设置Intent的组件或包，或验证Intent以确保它指向受信任的组件。

### fnd_85de3fe6d55fbb4120f1 · suppressed

**在ActivityChooserView.java中，onItemClick()方法从数据模型获取Intent并将其传递给startActivity()。但是，这是一个安全的实现，因为它明确设置了ComponentName，限制了目标组件。**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `androidx/appcompat/widget/ActivityChooserView.java:743`
2. 到达危险 API `onItemClick`
3. 危险调用位置 `androidx/appcompat/widget/ActivityChooserView.java:755`

- Guard：`seen_not_proven`
- Guard 策略：`android.intent-redirect`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`medium`
- LLM 污点流描述：外部数据 -> Intent对象 -> 设置ComponentName -> startActivity()
- LLM Guard 描述：通过设置ComponentName限制目标组件
- **修复建议**：不需要修复，此实现已正确保护。

### fnd_c83d4591c77451a4d14b · needs_review

**Intent 重定向路径分析需人工审查**

- 位置：`androidx/core/app/ShareCompat.java:170` (approximate)
- 证据类型：`static_heuristic_no_taint_path`
- 置信度：`medium`

**利用链路**：
1. 外部可通过 DeepLink URI 触发（exported + BROWSABLE）

- Guard：`heuristic`
- Guard 策略：`android.intent-redirect`
- **修复建议**：使用 setPackage/setComponent 限定目标组件，或添加签名级 permission 保护入口。

### fnd_7f88e88317d00b4c8931 · actionable_static

**The MediaBrowserImplBase.connect() method creates an Intent with a ComponentName that is not properly validated, potentially allowing binding to an unexpected service if the component name is manipulated.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/MediaBrowserCompat.java:832`
2. 到达危险 API `connect`
3. 危险调用位置 `android/support/v4/media/MediaBrowserCompat.java:834`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- **修复建议**：Validate the ComponentName before using it to create an Intent. Ensure that the component name corresponds to a legitimate service and not a malicious one.

### fnd_35bca4831031c136d09f · needs_review

**The MediaSessionCallbackApi21.onCommand method extracts objects from Bundles without validation, potentially allowing code injection or other security issues if the Bundle contains malicious data.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/session/MediaSessionCompat.java:1500`
2. 到达危险 API `onCommand`
3. 危险调用位置 `android/support/v4/media/session/MediaSessionCompat.java:1520`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- **修复建议**：Validate the Bundle and Parcelable objects before using them. Ensure that the data is legitimate and not tampered with.

### fnd_608382b6fdcbaed5738b · actionable_static

**The MediaControllerImplApi21.getSessionActivity() method returns a PendingIntent without proper validation, potentially allowing permission escalation if the PendingIntent is used to launch activities with the permissions of the MediaSession.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/session/MediaControllerCompat.java:1800`
2. 到达危险 API `getSessionActivity`
3. 危险调用位置 `android/support/v4/media/session/MediaControllerCompat.java:1801`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- **修复建议**：Validate and secure the PendingIntent before returning it. Ensure that it cannot be used for unauthorized activities or permission escalation.

### fnd_99e007adc32c1d4fcf8b · needs_review

**The MediaSessionCallbackApi21.onMediaButtonEvent method extracts a KeyEvent from an Intent without validation, potentially allowing manipulation of media button events.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/session/MediaSessionCompat.java:1700`
2. 到达危险 API `onMediaButtonEvent`
3. 危险调用位置 `android/support/v4/media/session/MediaSessionCompat.java:1720`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- **修复建议**：Validate the Intent and KeyEvent before using them. Ensure that the data is legitimate and not tampered with.

## Coverage

- 覆盖缺口：`0`
- 阶段摘要：`{"android.deeplink-webview/appshark": "degraded", "android.deeplink-webview/flowdroid": "incomplete", "android.deeplink-webview/llm": "complete", "android.deeplink-webview/llm_gap": "complete", "android.intent-redirect/appshark": "degraded", "android.intent-redirect/flowdroid": "incomplete", "android.intent-redirect/llm": "complete", "android.intent-redirect/llm_gap": "complete", "cross_validation": "complete", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[]
```

完整 coverage 与错误明细见 `coverage.json`。
