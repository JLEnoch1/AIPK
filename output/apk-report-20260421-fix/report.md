# AMPKIT Static M0 扫描报告

- Scan ID：`scan-20260730T142645+0800`
- 运行状态：`COMPLETED`
- APK SHA-256：`8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63`
- 场景：`android.deeplink-webview, android.intent-redirect`
- 结论：proven=0，suppressed=1，needs_review=5，heuristic_only=0，not_seen=0，inconclusive=0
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

### fnd_8ec3d9bb54cae4ad48a8 · actionable_static

**MediaDescriptionCompat.fromMediaDescription() processes external MediaDescription objects without properly validating the URI data, which could lead to XSS if the URI is eventually loaded in a WebView.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/MediaDescriptionCompat.java:100`
2. 到达危险 API `WebView.loadUrl (not in provided code)`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Validate and sanitize URIs before processing them in MediaDescriptionCompat.fromMediaDescription(), checking for protocols that should be allowed and rejecting potentially dangerous ones.

### fnd_5394aeeef2893a8ea0ce · needs_review

**MediaMetadataCompat.getDescription() extracts URIs from media metadata without proper validation, which could lead to XSS if the URI is eventually loaded in a WebView.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/MediaMetadataCompat.java:200`
2. 到达危险 API `WebView.loadUrl (not in provided code)`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Validate and sanitize URIs before using them in MediaMetadataCompat.getDescription(), ensuring only safe protocols are used.

### fnd_f76f0cb0cc2dfba74538 · needs_review

**TransportControlsApi21.playFromUri() accepts URIs from external sources without validation and passes them in a Bundle without sanitization, which could lead to XSS if the URI is eventually loaded in a WebView.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/session/MediaControllerCompat.java:500`
2. 到达危险 API `WebView.loadUrl (not in provided code)`

- Guard：`not_seen`
- Guard 策略：`android.deeplink-webview`
- **修复建议**：Validate and sanitize URIs before processing them in TransportControls.playFromUri(), checking for potentially dangerous protocols and data.

## android.intent-redirect

### fnd_a435bd2f0ed2914ae843 · actionable_static

**MenuItemImpl.invoke() 方法直接使用 setIntent() 设置的 Intent 调用 startActivity()，没有对 Intent 进行验证或限制**

- 置信度：`medium`

**利用链路**：
1. 攻击者数据进入 source 位置 `androidx/appcompat/view/menu/MenuItemImpl.java:362`
2. 到达危险 API `invoke`
3. 危险调用位置 `androidx/appcompat/view/menu/MenuItemImpl.java:365`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`high`
- LLM 污点流描述：Intent 通过 setIntent() 方法设置在 MenuItem 对象中，然后在 invoke() 方法中直接传递给 startActivity()，没有对目标组件或包进行验证或限制
- LLM Guard 描述：None
- **修复建议**：在调用 startActivity() 前验证 Intent，可以使用 setPackage() 将 Intent 限制为仅启动应用内的组件，或者检查 getComponent() 确保是已知的组件

### fnd_0dc15bec92bc2a8679b4 · actionable_static

**ActionMenuItem.invoke() 方法直接使用 setIntent() 设置的 Intent 调用 startActivity()，没有对 Intent 进行验证或限制**

- 置信度：`medium`

**利用链路**：
1. 攻击者数据进入 source 位置 `androidx/appcompat/view/menu/ActionMenuItem.java:108`
2. 到达危险 API `invoke`
3. 危险调用位置 `androidx/appcompat/view/menu/ActionMenuItem.java:114`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- LLM 模型：`glm-4.5-air`
- LLM 置信度：`high`
- LLM 污点流描述：Intent 通过 setIntent() 方法设置在 ActionMenuItem 对象中，然后在 invoke() 方法中直接传递给 startActivity()，没有对目标组件或包进行验证或限制
- LLM Guard 描述：None
- **修复建议**：在调用 startActivity() 前验证 Intent，可以使用 setPackage() 将 Intent 限制为仅启动应用内的组件，或者检查 getComponent() 确保是已知的组件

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

### fnd_b82f939e68a77883cf98 · actionable_static

**The MediaDescriptionCompat object can contain an Intent with component information that can be used for intent redirection. When passed through Bundle objects without proper sanitization, it can lead to launching unexpected components.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/session/MediaControllerCompat.java:490`
2. 到达危险 API `sendCommand`
3. 危险调用位置 `android/support/v4/media/session/MediaControllerCompat.java:510`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- **修复建议**：Add validation to strip any Intent component information from MediaDescriptionCompat objects before adding them to Bundles. Alternatively, ensure that the media session callbacks properly validate and sanitize any received data before using it to start activities.

### fnd_69934ec7393d91c9a80e · suppressed

**The playFromSearch, prepareFromSearch, playFromMediaId, and prepareFromMediaId methods pass Bundle objects without proper sanitization. These Bundles could contain Intent data with component information.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/session/MediaControllerCompat.java:700`
2. 到达危险 API `sendCustomAction`
3. 危险调用位置 `android/support/v4/media/session/MediaControllerCompat.java:730`

- Guard：`seen_not_proven`
- Guard 策略：`android.intent-redirect`
- **修复建议**：Add proper validation to ensure the Uri doesn't contain Intent component information before adding it to the Bundle. Strip any component information from the Uri before passing it to sendCustomAction.

### fnd_ec89b6189ab7ac4a96aa · needs_review

**Multiple methods in MediaControllerImplApi21 and TransportControls classes pass Bundle objects without proper sanitization. These Bundles can contain Intent data that might lead to intent redirection.**

- 置信度：`low`

**利用链路**：
1. 攻击者数据进入 source 位置 `android/support/v4/media/session/MediaControllerCompat.java:540`
2. 到达危险 API `sendCommand`
3. 危险调用位置 `android/support/v4/media/session/MediaControllerCompat.java:560`

- Guard：`not_seen`
- Guard 策略：`android.intent-redirect`
- **修复建议**：Add validation to sanitize Bundle objects before passing them to sendCommand, particularly checking for and removing any Intent component information.

## Coverage

- 覆盖缺口：`0`
- 阶段摘要：`{"android.deeplink-webview/appshark": "degraded", "android.deeplink-webview/flowdroid": "incomplete", "android.deeplink-webview/llm": "complete", "android.deeplink-webview/llm_gap": "complete", "android.intent-redirect/appshark": "degraded", "android.intent-redirect/flowdroid": "incomplete", "android.intent-redirect/llm": "complete", "android.intent-redirect/llm_gap": "complete", "cross_validation": "degraded", "jadx": "complete", "manifest": "complete", "semgrep": "complete"}`

```json
[]
```

完整 coverage 与错误明细见 `coverage.json`。
