# 判据速查（25 项）——防坑笔记

判据口径源自 AIPK baseline pack rev8/rev9 实战教训（双真样本字节级验证过）。
机器轨（scan_baseline.py）实现其中可机械化的部分，AI 复核负责形态判定。

## 3.1.x 防护存在性判据（9 项）

防护代码存在性：有检测标识就是有，没有就是没有（**非对称**）。归属不算判据维度——
第三方安全 SDK（百度 mshield/sentry/icinfo）的防护命中照计。

### 防坑清单

| 坑 | 实例 | 正确口径 |
|----|------|---------|
| 子串假阳 | `blackfriday` TLD ⊃ frida；`DESCRIPTION` ⊃ DES；`phoneModel` ⊃ phone | 词边界 `\b` grep |
| 裸串≠意图 | NIM `libhigh_available` TracerPid:（带冒号）= aws-c-common 崩溃报告输出标签 | 不采信为检测标识（D-A2-2） |
| 崩溃库副产品 | libcrashsdk/libsentry 的 ptrace import 是 crash 处理用 | ptrace 需与防御符号/串共现（B-lite） |
| 平台鉴权转发 | WXAPI checkSignature、anet checkSign（验对方，不验自己被篡改） | 不算 App 自校验（D-A2-3 ③） |
| 通用名词 | androidx PackageInfoCompat 的 "cert checking" 日志文案 | 非认证键 |
| 动词自我合取 | "checkSign" 只是日志标签、零 API 文件 | 需认证键 × A 域 string × api 桶同文件合取 |

### 3.1.1/3.1.2 真自校验形态（合取才认）

```
认证键（checkSign/verifyApk/apkVerify/sign_check/tamper）
  × A 域 string 命中（const-string）
  × 真 api 桶（getPackageInfo GET_SIGNATURES / hasSigningCertificate）
  × 同文件
+ 比对分支（不匹配 → 退出/报警）
```
或：安装路径 CRC / sourceDir mtime / .so 哈希自比对。

### 3.1.4 调试检测 API（任一即可）

- `Debug.isDebuggerConnected()`
- `Debug.waitingForDebugger()`

### 3.1.6 native 反调试（B-lite 共现）

frida/ptrace 系串 + 同 .so 内防御上下文（odex/dalvik-cache 路径扫描、PTRACE_TRACEME）。
豁免：PTRACE_TRACEME / frida 族裸串自带意图信号。

### 3.1.7 注入检测

XposedBridge.jar / de.robv.android.xposed.* / com.saurik.substrate / /proc/*/maps 扫描。

### 3.1.8 模拟器

goldfish/ranchu/vbox/vbox86/genymotion/noxian/bluestacks + Build 通道。

### 3.1.9 Root

su 8 路径（/sbin/su /system/bin/su /system/xbin/su /data/local/xbin/su /data/local/bin/su
/system/sd/xbin/su /system/bin/failsafe/su /data/local/su）+ test-keys + Superuser.apk。

## 3.2.x/3.3.x 存储与密钥

- 3.2.3：SP 写 + 敏感键合取（rev8 71 敏感键：password/token/secret/phone_number/device_id 系，含复合形态）
- 3.3.1：SecretKeySpec 字面量（`new SecretKeySpec(str.getBytes(), "AES")` 串直取形态）
- 3.3.2：弱算法实锤 = `Cipher.getInstance("DES")` / DESede / ECB 模式 / RC4

## 3.5.x 通信（regex 形态）

| 项 | regex |
|----|-------|
| 3.5.2 | `verify\(...\)\s*{\s*return true` |
| 3.5.3 | `checkServerTrusted\(...\)\s*{\s*}`（空实现） |
| 3.5.4 | manifest `usesCleartextTraffic="true"` OR netsec `cleartextTrafficPermitted="true"` |
| 3.5.5 | `onReceivedSslError ... sslErrorHandler.proceed()`（无 cancel 分支） |
| 3.5.6 | assets/res 内 .bks/.cer/.crt/.pem/.der 明文证书 |
| 3.5.7 | 同 3.5.4 判据源（明文通道放行即存在明文传输面） |

## 3.7.x 配置

- 3.7.1：debuggable（manifest）+ vConsole 调试面板（assets/vconsole*.js）+ 测试域名
- 3.7.2：`allowBackup="true"` = 风险
- 3.7.3：URL 硬编码（first-party 域 + libapp.so strings 域名系）
- 3.7.4：app_label 含 test/测试/debug/staging + vconsole + test 域名
- 3.7.5：GNU_STACK RW（NX）全开 + __stack_chk_fail canary 占比
- 3.7.6：APK Sig Block 42 + v2 scheme pair（0x7109871a）在位 = 免疫 Janus

## rev9 双证据晋级通则

判「安全」需满足其一：
1. ≥2 条独立证据线（如 API 调用 + 串检测两形态）
2. 1 条强证据：形态合取（API×值域词同文件）/ 高特异性字面量 / 形态判据

弱证据单线（纯串、纯三方转发形态）→ 只能「风险」或「未检测」。
