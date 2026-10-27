# 政采云 gpcclient 4.80.1 — 红队审计（第二遍·攻击面驱动）

**目标**: `cn.gov.zcy.gpcclient` v4.80.1 (versionCode 48001000)
**方法**: 静态 + 反编译源码，无真机/动态（DEC-020）
**与第一遍差异**: 第一遍（`gpcclient-4.80.1-findings.md`）只读了 jadx 的 `cn/gov/zcy` 一方 Java，**从未解码 AndroidManifest.xml**（jadx cache 的 `resources/` 目录为空），也**未读 `assets/appBuildConfig_android.json`**。本遍补齐了这两个 ground truth 缺口，结论因此发生变化。

---

## 覆盖 receipt（本遍实际跑过/读过的）

| 类别 | 内容 |
|---|---|
| 反编译 | `apktool d -s` 解码完整 APK → `AndroidManifest.xml`(72KB)、`res/xml/network_security_config.xml`、`assets/` |
| 一方 Java | `cn/gov/zcy/**` 41 个类全读（Activity/WebView/Fragment/Plugin/Privacy） |
| 桥接层 | `f01`(flutter→native channel)、`mh0`(native→flutter invoker)、`p01`、`ec3`(相册/权限)、`g01`、`c82`/`sc4`(接口)、`me`/`g20`/`zh0`/`md2` 等 channel handler |
| 危险 sink 扫描 | 全量 grep `addJavascriptInterface`/`setAllowFileAccess`/`setMixedContentMode`/`onReceivedSslError`/`evaluateJavascript`/`loadUrl`/crypto/`file://` |
| JS 桥 | `assets/HXWebViewJavascriptBridge.js` + `com.icinfo.hxcertcore.hxJSBridge/*` |
| 配置密钥 | `assets/appBuildConfig_android.json`（完整） |

**未覆盖/只静态看过的**: Flutter Dart 层（`libapp.so` 未符号恢复，本遍未从 `pub.cai-inc.com` 重拉 `flutter_official_webview` 源码）；后端 `zcy-app` 账号的实际授权范围（静态永远答不了）。

---

## 攻击面 inventory

| 面 | 入口 | 结论 |
|---|---|---|
| ICC 深链 | `SchemaActivity` `zcy://app/client`、`zcy://app/home`（BROWSABLE） | `url`/`eUrl` 参数 → Flutter，`eurl` 在 `ZcyMainActivity.M()` 内 host 门控 `.zcygov.cn`/`.cai-inc.com`；`url` 走 Flutter host 白名单 → 非任意 URL |
| App Links（通用链接） | `AppLinksActivity`，host 必须 == `m.zcygov.cn` | `q(uri.toString())` 把**完整 URI（含 path/query）** 喂给 `H5Activity`→`ZcyWebView.loadUrl`；域名归政采云，攻击者不可控 |
| 导出组件 | `ZcyAutofillService`(BIND_AUTOFILL_SERVICE)、`ZCYPopupPushActivity`/`GYSPopupPushActivity`/`FOODPopupPushActivity`(无 intent-filter，仅 `AndroidPopupActivity` 子类)、`apshare`/`ddshare`/`wxapi`(分享 SDK 回调) | 均无攻击者可控输入→敏感 sink |
| 危险 API | `ZcyWebView`: JS 开、`setAllowFileAccess(true)`、`setAllowFileAccessFromFileURLs(true)`、`setAllowUniversalAccessFromFileURLs(true)`、`setMixedContentMode(0)`(always-allow)、`onReceivedSslError→proceed`、`setWebContentsDebuggingEnabled(true)` | 仅受信 URL 可达（见下） |
| 协议状态 | `network_security_config`: `base-config cleartextTrafficPermitted="true"` + `usesCleartextTraffic="true"`；`debug-overrides` 信任 user CA | **全应用明文放行** |
| 文件 | `ec3.getThumbnail` → `BitmapFactory.decodeFile(任意 path)`；`FaceDetectImplActivityKt.saveFaceImageToCache` | 仅 Flutter channel 可达，非外部 |
| 网络 | 一方 `getHost()`=`https://m.zcygov.cn`；`sunmaoHost`=`http://sunmao.cai-inc.com/`(明文) | 见 H2 |
| IPC/插件扩展点 | Flutter MethodChannel（`f01` 注册的 handler）、`mh0` invoker、`ec3` 相册 | 全在进程内，由一方 Dart 代码调用 |

---

## 假设与验证

### H1 —【新发现·真实】一方生产环境硬编码 Basic 认证凭据

**假设**: 一方代码里存在硬编码生产凭据。

**证据**（`assets/appBuildConfig_android.json`）:
```json
"baseInfo": {
  "authorization": "Basic zcy-app:FOImTAOPzPLdzzl4",   // ← 一方自己的 API Basic 凭据
  "env": "prod", "envTag": "ONLINE", "isDebug": "false", "version": "4.80.1",
  "locationDomain": "https://m-jc.jc.zcygov.cn", "host": "https://m.zcygov.cn"
}
```
Base64 解码 `emN5LWFwcDpGT0ltVEFPUHpQTGR6emw0` = **`zcy-app:FOImTAOPzPLdzzl4`**。

该凭据经 `defpackage/me.java`（`getApplicationInfo` channel handler）以 `pairArr[8] = "authorization"` 明文返回给 Flutter 层，作为客户端→后端 API 的认证头使用。

**六关判定**:

| 关 | 判定 |
|---|---|
| 可达性 | ✅ 平凡——它是 assets 里的静态字符串，解包 APK 即得，零权限 |
| 攻击者控制 | ✅ 应用商店分发的 APK 是公开的，任何人可下载解包 |
| 信任边界 | ✅ 该凭据认证客户端访问政采云**生产后端**（`zcy-app` 账号） |
| 前置条件 | 无（无需 root/调试） |
| 上游过滤 | ❌ 无——分布式工件内的明文 Basic 凭据，无任何保护 |
| 代码味道 | ✅ 真实——一方服务凭据打进客户端 |

**定级**: **密钥管理缺陷 / 加固项（非输入注入型漏洞）**。按四问框架，它卡在**第②问「攻击者可控输入」**：凭据是构建期静态配置，攻击者只能"读取"不能"控制"，不进入任何攻击者可控数据流，因此不满足"攻击者可控输入跨越信任边界"的漏洞定义。它是真实的 secret-in-client 缺陷——**该轮换、该改逐设备/逐用户 token**——但严重度取决于后端是否把 `zcy-app` 当作高于普通用户的授权边界（静态答不了，与 F3 的 adb 同属威胁模型依赖）。

> 第一遍"一方硬编码密钥 → 0 命中"只扫了 Java 源码里的 `SecretKeySpec`/`Cipher`，没读 assets 配置，所以漏了这个**密钥管理缺陷**。但这仍是"缺陷"不是"可利用漏洞"，口径须一致。

### H2 —【新发现·低置信】全应用明文放行 + 一方明文 HTTP 端点

**证据**:
- `AndroidManifest.xml`: `android:usesCleartextTraffic="true"` + `networkSecurityConfig=@xml/network_security_config`
- `res/xml/network_security_config.xml`: `<base-config cleartextTrafficPermitted="true">`（仅 `system` 信任锚，非 user——所以**release 下未开 user CA MITM**，只有 debug-overrides 开）
- `appBuildConfig_android.json`: `"sunmaoHost": "http://sunmao.cai-inc.com/"`（明文 HTTP）

**六关**: `sunmaoHost` 的**消费点**在 Flutter Dart 层（libapp.so），Java 侧无引用，静态无法确证是否实际发敏感流量。故不宣称"明文泄露"，定位为**加固项**：收紧 cleartext 白名单（仅确需的 host），`sunmaoHost` 升 HTTPS。

**与 F2 叠加**: `usesCleartextTraffic=true` + `onReceivedSslError→proceed()` = 传输层纵深整体偏弱，但各自都卡在"无攻击者可控输入"或"MITM 前置条件"上。

### H3 —【复验·维持原结论】WebView 危险配置"可达但 URL 不可控"

第一遍说"危险配置死配置"。本遍更精确：

`ZcyWebView` 构造函数里 `setAllowFileAccess(true)`/`setAllowFileAccessFromFileURLs(true)`/`setAllowUniversalAccessFromFileURLs(true)`/`setMixedContentMode(0)` 这些**是可达的**（`ZcyWebViewFragment.y()`/`s()` → `loadUrl(str)`），`str` 来源：
1. `H5Activity` ← `AppLinksActivity.q()`（universal link，host 强校验 `m.zcygov.cn`）
2. `H5Activity` ← 隐私协议链接（`Privacy` ClickableSpan，受信 URL）
3. `TodoActivity`（todo 页）

**没有攻击者可控 URL 能进入 `ZcyWebView.loadUrl`**。深链 `zcy://app/client?url=X` 的 `url` 是进 Flutter（host 白名单兜底），`eUrl` 在 native `M()` 里被 `.zcygov.cn`/`.cai-inc.com` 后缀门控——都不是这个 native WebView。`file://` 无法从 universal link（host 必须是 `m.zcygov.cn`）进来。

**维持定级**: 加固项（`setAllowFileAccess*` 三个应置 false、`setMixedContentMode` 应 `NEVER_ALLOW`），非可利用漏洞。

### H4 —【证伪·噪音】`getThumbnail` 任意文件解码

`ec3.h()`: `BitmapFactory.decodeFile(str)`，`str` 来自 Flutter `getThumbnail` 方法参数。MethodChannel 只能由进程内一方 Dart 调用，无外部入口。**噪音**，不列。

### H5 —【证伪·噪音】JS 桥

`ZcyWebViewFragment.r()` 调 `evaluateJavascript("javascript:...")`，`ZcyWebView` 注入 `HXBridgeUtil` JS。但：
- 一方代码 `addJavascriptInterface` **0 命中**（只命中 webviewflutter/baidu/bytedance/efs 三方库）
- hxcertcore 桥的 `yy://` 自定义 scheme 未被 `ZcyWebView.a` 的 `shouldOverrideUrlLoading` 处理 → 桥消息被丢弃，桥实际不工作
- `HXCertCoreActivity` 无 intent-filter、无 exported → 不可达

**噪音**，与第一遍"JS 桥死代码"一致。

### H6 —【三方·不进修复队列】三方 SDK 硬编码密钥

`thirdSdkInfo` 整块明文：微信 `appSecret`、支付宝 `appSecret`、华为/OPPO/vivo/魅族/小米 push `appSecret`、MobShare `secret`、TBS `licenseKey`、百度 map key 等。属**第三方 SDK 客户端密钥**（本就随包分发，低价值），按约定进"第三方 SDK 风险"清单，不进一方修复队列。

---

## 净结论

**一方代码"已证明可利用（攻击者可控输入跨越信任边界 + 数据流 witness）的漏洞"仍是 0 条**——与第一遍一致。

**但有一处真实的一方缺陷被第一遍漏掉**:

> **H1 — 一方生产环境硬编码 Basic 凭据 `zcy-app:FOImTAOPzPLdzzl4`**（`assets/appBuildConfig_android.json`，`env: prod / ONLINE`）——**密钥管理缺陷/加固项，非可利用漏洞**（卡「攻击者可控输入」）。

它不是数据流/taint 型漏洞，而是 **secret-in-client**。按四问框架卡在第②问（无攻击者可控输入）。这正是 [[aipk-semantic-verification-gap]] 记忆里"缺语义验证层"的又一个实证形态：AIPK 的 scenario-pack 只查"密钥硬编码"字面（`SecretKeySpec`/`Cipher`/`password=`），不查 **assets 配置里的认证凭据字段**，于是"一方硬编码密钥 → 0 命中"。

**可交付清单（修订）**:
1. **H1 凭据暴露**（新·一方·密钥管理缺陷）— 轮换凭据、改逐设备/逐用户 token；定级**加固项**，非可利用漏洞
2. **H2 明文放行**（新·加固）— 收紧 cleartext + `sunmaoHost` 升 HTTPS
3. **F2/F3 加固项**（维持）— SSL `proceed→cancel`、`setWebContentsDebuggingEnabled(BuildConfig.DEBUG)`
4. **F1 info**（维持）— 深链 `url` native 不校验，Flutter 白名单兜底
5. **三方密钥清单**（新增至三方备注，不进队列）
