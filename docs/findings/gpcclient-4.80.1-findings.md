# 政采云客户端安全分析报告 — 已验证 Finding(修订版)

**目标**: `cn.gov.zcy.gpcclient` v4.80.1 (versionCode 48001000)
**方法**: 静态 + Flutter 源码级验证,无真机/动态(DEC-020)
**判定铁律**: 每个候选点必须过六关,任一关不通过即降级/撤除,不凭 pattern 命中报漏洞。

---

## 六关判定标准

| # | 关 | 问题 |
|---|---|---|
| 1 | 可达性 | source 到 sink 的路径是否真实连通 |
| 2 | 攻击者控制 | 输入是否外部可控 |
| 3 | 信任边界 | 是否跨越外部→敏感 sink 的边界 |
| 4 | 前置条件 | 是否依赖不现实条件(root/adb/MITM/物理) |
| 5 | 上游过滤 | 是否被 sanitizer/白名单/权限 gate 拦截 |
| 6 | 代码味道 | 是真实安全问题,还是危险 API 不可达 |

**结论口径**: 六关全过 = 漏洞;「攻击者控制」或「信任边界」不过 = 加固项(defense-in-depth),不是漏洞;「可达性」不过 = 噪音。

---

## 最终结论:一方代码 0 条已证明可利用漏洞,仅 2 条加固项 + 2 条三方备注

### F1 — 深链 `url` 参数 native 层无校验 → **info(非漏洞)**

| 关 | 判定 |
|---|---|
| 可达性 | ⚠️ native→bundle→Flutter channel 已证;Flutter→loadUrl 未反推(但见"上游过滤") |
| 攻击者控制 | ✅ `zcy://app/client?url=X` 的 X 完全可控 |
| 信任边界 | ✅ 外部 deep link → 应用 |
| 前置条件 | 低(用户点一个链接) |
| 上游过滤 | ✅ **Flutter host 白名单兜底** |
| 代码味道 | 过滤后 → 非漏洞 |

**源码级证据**(`flutter_official_webview-2.8.7`,来源 `pub.cai-inc.com` 公开拉取):
`lib/interceptor/webview_interceptor.dart`:
```dart
bool isZcyHost = Tool.isAppHost(uri?.host);                // host 级白名单
bool match = await ZKWriteListHelper.writeListMachUrl(url); // 远端白名单 + 支付宝/微信
if (!isZcyHost && !match && (interceptor ?? false)) {
  return handleLaunch(context, handlers, url);   // 跳外部浏览器,WebView 不加载
}
```

**定级**: info。`url` 虽 native 层不校验,但 Flutter 拦截器对非白名单 host 跳外部浏览器,不构成 WebView 任意 URL 加载。唯一残余:若 `appHostRegex` 含政采云自有 staging/测试子域,可应用内加载自有域页面(仍非任意域名)。

---

### F2 — `ZcyWebView.onReceivedSslError → proceed()` → **加固项(非已证明漏洞)**

| 关 | 判定 |
|---|---|
| 可达性 | ⚠️ 仅受信 URL 可达该 WebView(App Links/隐私协议/todo) |
| 攻击者控制 | ❌ URL 非攻击者可控 |
| 信任边界 | ❌ 不跨越外部输入 |
| 前置条件 | MITM 或证书错误(需网络位置/中间人) |
| 上游过滤 | N/A(无外部输入) |
| 代码味道 | 真实 TLS 降级缺陷 |

**定级**: 中低危 **加固项**。未证明"攻击者可控输入 → 窃密"的可利用链,仅"证书错误仍 proceed"的纵深缺陷。**修复仍建议**(成本低),但报告定位为 hardening 而非 exploit。

**修复**: `handler.proceed()` → `handler.cancel()` + 证书错误页。

---

### F3 — `setWebContentsDebuggingEnabled(true)` → **加固项(威胁模型依赖)**

| 关 | 判定 |
|---|---|
| 可达性 | ⚠️ 需 adb 授权(USB 调试 + 物理/USB 访问) |
| 攻击者控制 | ❌ 非输入 |
| 信任边界 | 物理/USB,非远程 |
| 前置条件 | adb 可达 — **威胁模型依赖,未验证** |
| 上游过滤 | N/A |
| 代码味道 | 真实 misconfig |

**定级**: 低-中危 **加固项**。可利用性取决于"政采云政务设备的 adb 是否常见开启",这一跳**静态无法回答**。定位为加固建议,不宣称可利用。

**修复**: `setWebContentsDebuggingEnabled(BuildConfig.DEBUG)`。

---

### F4 — ~~三方 CA SDK 硬编码 ECC 密钥参数~~ → **撤除(误报)**

**撤除原因**: 原判定「`SKF_GenECCKeyPair` 的两个 48 字符硬编码参数 = 中危密钥硬编码」**是错的**。

读 `com.cntrust.securecore.interfaces.interfaceimp.ILocalContainerimp.SKF_GenECCKeyPair1` 完整实现后确认:这两个字符串是 `str2`/`str3` **形参**,仅在函数入口做 null 判空,**从未参与密钥生成**——是遗留死参数,不是密钥。

**教训**: 没验证参数语义就按"看着像秘密"报,是典型安全噪音。已撤除。

**附带观察(未验证,仅记录)**: 代码中有硬编码 `"12345678"` 用于 `SKF_ReadFile` 读**公钥**(`LocalPubKey`),公钥非秘密,不构成漏洞。私有密钥容器是否有默认 PIN 保护、`SKF_ECCSignData` 是否校验 PIN,属三方 SDK 深层问题,**未验证,不列入 finding**。

---

### F5 — ~~三方 CA SDK SSL proceed~~ → **降级为备注(噪音)**

**降级原因**: 宿主 `HXCertCoreActivity` `exported=false`,URL 固定 `https://zcysdk.icinfo.cn`,不可达外部。三方 SDK 内部 WebView 的 SSL proceed 无攻击面。

**定级**: 不列入 finding。仅在「三方 SDK 依赖清单」备注:升级 hxcertcore SDK 时顺带要求修复。

---

## 被证伪/降级清单(过滤噪音)

| 候选 | 证伪原因 | 结果 |
|---|---|---|
| F4 硬编码 ECC 参数 | 死参数,未验证语义 | 撤除 |
| F5 三方 SSL proceed | 不可达 + 三方 | 降级备注 |
| WebView file-access(D02/D03/D06) | 死配置,无可控 URL 达 ZcyWebView | 撤除 |
| 深链 open-redirect | Flutter host 白名单兜底 | 降级 info |
| Provider SQL/路径穿越 | 0 一方 Provider | 不可达 |
| 导出 Service DoS | 签名权限 + 系统绑定 | 不可达 |
| QUERY_ALL_PACKAGES | 一方 0 调用 | 撤除 |
| 一方硬编码密钥/弱算法/明文 HTTP | 0 命中 | 撤除 |
| Flutter RSA PRIVATE KEY | 是公钥点,运行时生成 | 误报 |
| Flutter ECB/MD5 | pointycastle 库类名 | 误报 |
| JS 桥 webViewLoadJs | 死代码 | 撤除 |

---

## 覆盖总结

| 攻击面 | 结论 |
|---|---|
| ICC 深链 | host 白名单兜底 → info |
| Content Provider | 0 一方 Provider → 不可达 |
| 导出 Service/Activity | 签名权限/系统绑定 → 低危 |
| WebView 配置 | 危险配置死配置;TLS 降级 + 调试开启为加固项 |
| 加密/密钥 | 一方干净;三方死参数(已撤除误报) |
| 网络/明文 | 一方 0 明文 |
| JS 桥注入 | 死代码/不可控 |
| 隐私/权限 | QUERY_ALL_PACKAGES 一方未使用 |

## 净结论

严格六关验证后,**该 APK 一方代码无可证明可利用漏洞**。可交付的是 2 条加固建议(F2/F3) + 1 条 info(F1) + 三方 SDK 升级备注。这比"几十条 pattern 命中"更接近维护者可接受的报告——宁可报"这里需要加固",也不报"这里有漏洞"却没有可利用性证明。
