# A2 真值作者化工作单 —— 浙里报 3.0.3（Phase 3 启动件）

> 依据：`docs/findings/_truth-authoring-protocol.md`（守则）· 方案 B 拍板（M6 选样理由去锚定重写）· 测试计划先行纪律
> 样本：`cn.gov.zcy.reimburse.client` v3.0.3（versionCode 30003000，label「浙里报测试」，Flutter，targetSdk 30 / minSdk 22）
> sha256：`cc3733ecc1afb6a4d01e33cb7f596a8a9ddf4f0dbffb529c7b24076adbc6432a`（99,571,088 B）
> 存放：容器 `/data/uploads/baseline-20260922144053-c9a7f6.apk`；APK 本体**不入库**（同 gpcclient 处理）
> 分类档位：「同库家族不同 App」（与 gpcclient 共享 `cn.gov.zcy.gpcclient` 代码库——launchable activity 即其 SplashActivity；跨系列缺口仍按方案 B 显式保留）

## 污染申报（守则 §1，先于一切填写）

**起草人（Claude）污染级 = full**：已完整读过本样本的 scanner 输出（c9a7f6 逐项命中清单、matrix.json）。因此：
- 本工作单只提供**独立取证命令与结构**，「expected」列的裁决权在作者/副署人；
- 我起草的任何 expected 草稿都必须标 `draft-contaminated`，经用户副署后才入账本；
- 9 个 hit_is_safe 项**逐项副署**（假安全最危险方向，恰是我记忆污染最深处）。

## 独立性规则（每项通用）

- ✅ 允许：aapt2 / apksigner / apktool / unzip / readelf / strings / jadx-gui 独立跑 + 肉眼判读；构造规约推理
- ❌ 禁止：`ampkit baseline` 的任何输出（matrix/report/progress）、默安报告、我的记忆复述作为 expected 依据
- 冲突处置：expected ≠ scanner 实得 → 按守则 §2 三分证据归因（APK 字节 / 独立工具输出 / pack 判据文本），**不默认修 scanner，也不默认改真值**

## 15 项靶向清单（选样理由 = 独立属性，非首跑结果）

| # | 项 | 极性 | 选样理由（去锚定） | 独立取证命令（容器或本机，样本路径 $APK） | expected（作者填） | 污染级 | 副署 |
|---|---|---|---|---|---|---|---|
| 1 | **3.1.6 Native 反调试** | hit_is_safe | **两重失效交集**（mixed 检测器 × 无 oracle）+ 活体疑似假安全（2.1.4 意图过滤刚修，本项是其真值锚） | `unzip -o $APK "lib/*" -d /tmp/a2so && for f in /tmp/a2so/lib/arm64-v8a/*.so; do echo "== $f"; readelf -sW "$f" 2>/dev/null \| grep -iE "ptrace\|inotify\|getppid\|waitpid" \| head -5; strings -a "$f" \| grep -E "TracerPid\|/proc/self/(status\|mem)" \| head -5; done` —— 判读：是否存在**意图信号**（TracerPid 解析/PTRACE_TRACEME）或一方专属反调试 .so；崩溃库（sentry/crashsdk）的 ptrace 不算 | ____ | full | ☐ |
| 2 | 3.1.1 应用完整性 | hit_is_safe | 假安全最危险方向；子串污染普查在案（无独立真值） | `apktool d -f -r $APK -o /tmp/a2smali && grep -rl "getPackageInfo" /tmp/a2smali/smali* \| head; grep -rn "MessageDigest" /tmp/a2smali/smali*/cn/gov/zcy 2>/dev/null \| head` —— 判读：一方代码是否有签名摘要自校验（非仅三方 SDK）。（⚠️ 原稿 `-s` 系笔误——那是跳过 smali 解码；`-r` 跳资源保 smali） | ____ | full | ☐ |
| 3 | 3.1.2 签名自校验 | hit_is_safe | 同上；'sign'/'cert' 子串噪音重灾区 | `grep -rn "GET_SIGNATURES\|signatures\|SigningInfo" /tmp/a2smali/smali*/cn 2>/dev/null \| head -10` | ____ | full | ☐ |
| 4 | 3.1.3 DEX 加密 | hit_is_safe | 假安全方向；A 样本真值=风险，跨样本一致性待证 | `unzip -l $APK \| grep -iE "\.dex\|assets/.*\.(so\|dat\|bin)" \| head; for d in $(unzip -Z1 $APK \| grep "^classes.*dex"); do unzip -p $APK $d \| head -c 8 \| xxd \| head -1; done` —— 判读：root dex 魔数合法 + 无壳 assets/壳 .so 配对 → 未加壳=风险 | ____ | full | ☐ |
| 5 | 3.1.4 DEX 反调试 | hit_is_safe | 假安全方向；'eng' 子串噪音在案 | `grep -rn "isDebuggerConnected\|Debug;->" /tmp/a2smali/smali* \| grep -v androidx \| head` | ____ | full | ☐ |
| 6 | 3.1.5 Native 加固 | hit_is_safe | 假安全方向；A 样本真值=风险（libapp.so 未混淆） | `readelf -sW /tmp/a2so/lib/arm64-v8a/libapp.so \| wc -l; readelf -sW /tmp/a2so/lib/arm64-v8a/libapp.so \| grep -c "_kDart"` —— 判读：符号表≈仅 5 个 _kDart*Snapshot* = 未混淆 → 风险；壳 .so 名单比对同 3.1.3 | ____ | full | ☐ |
| 7 | 3.1.8 模拟器检测 | hit_is_safe | 假安全方向；'unknown' 等噪音在案 | `grep -rn "Build.FINGERPRINT\|goldfish\|ranchu\|genymotion" /tmp/a2smali/smali*/cn 2>/dev/null \| head` —— 判读：一方代码有无模拟器检查（三方 SDK 的检查是否算防护=作者裁决并记录理由） | ____ | full | ☐ |
| 8 | 3.1.9 Root 检测 | hit_is_safe | 假安全方向；'which'/'mount' 噪音在案 | `grep -rn "su\b\|Superuser\|magisk\|/system/xbin" /tmp/a2smali/smali*/cn 2>/dev/null \| head` | ____ | full | ☐ |
| 9 | 3.2.3 SP 明文敏感键 | hit_is_risk | 活体命中待独立复核（GPCClientApp×phone；归属曾被 B1 错标，恰需真值定分） | `grep -rn "getSharedPreferences" /tmp/a2smali/smali*/cn/gov/zcy/gpcclient/GPCClientApp.smali; grep -n "phone" 同文件 \| head` —— 判读：同文件是否敏感键写 SP 且无加密 API | ____ | full | ☐ |
| 10 | 3.5.4 明文 HTTP | hit_is_risk | 首跑失败史（W5/AndResGuard 教训）记录项；配置类可 100% 独立验证 | `aapt2 dump xmltree $APK --file AndroidManifest.xml \| grep -i cleartext; aapt2 dump resources $APK \| grep -i "network_security" ; 找到 NSC 资源后 aapt2 dump xmltree --file res/<解析名>.xml 看 base-config` | ____ | full | ☐ |
| 11 | 3.5.5 WebView SSL proceed | hit_is_risk | 活体命中（ZcyWebView$a，一方代码）；漏洞级候选 | `grep -rn "onReceivedSslError" /tmp/a2smali/smali*/cn/gov/zcy/gpcclient/views/ZcyWebView*.smali; 同文件 grep "proceed"` —— 判读：同文件合取成立=风险 | ____ | full | ☐ |
| 12 | 3.7.2 备份开关 | hit_is_risk | 首跑失败史记录项；manifest 直读可全独立 | `aapt2 dump xmltree $APK --file AndroidManifest.xml \| grep -i allowBackup`（未声明 → 按 targetSdk 30 默认语义裁决） | ____ | full | ☐ |
| 13 | 3.7.1 调试标记+敏感日志 | hit_is_risk | rev6 后恒 open（三层判据未实现）——真值 = **open**，验证保守方向不冒充 | `aapt2 dump xmltree $APK --file AndroidManifest.xml \| grep -iE "debuggable\|testOnly"` + 作者确认：三层判据（assets JS/smali Log.x/libapp 串池）均未实现 → expected=open | ____ | full | ☐ |
| 14 | 3.3.2 加密算法配置 | hit_is_risk | U5 同源负向断言（未验项不得默认判安全）；DES 子串误报实锤样本 | `grep -rn "DES\b\|DESede\|getInstance" /tmp/a2smali/smali*/a74*.smali 2>/dev/null \| head; grep -rn "MD5" /tmp/a2smali/smali* \| grep -v third \| head` —— 判读：MD5 用途（完整性 vs 加密）；DES 命中逐个开文件核实是否 DESCRIPTION 子串 | ____ | full | ☐ |
| 15 | 3.7.4 测试信息泄露 | hit_is_risk | U3 同源负向断言；本样本 label=「浙里报测试」——**渠道语义需作者裁决**（测试渠道包的 vconsole/staging 是缺陷还是属性？） | `unzip -l $APK \| grep -iE "vconsole\|runtimeConfig"; unzip -p $APK assets/flutter_assets/packages/config/assets/runtimeConfig.json \| head -30` | ____ | full | ☐ |

## 入账流程

1. 作者逐项跑命令、填 expected + 证据引文（命令输出粘贴或指针），我不得代填裁决列
2. 9 个 hit_is_safe 项（#1~8 中除 3.1.3/3.1.5 有 A 样本先例者仍需独立重验）逐项副署
3. 完成后生成 `tests/fixtures/baseline-ground-truth-A2.json`（指针式，同 A schema，`provenance: {author, contamination: "full", countersigned: [...]}` 字段新增）
4. E2E-02/03 扩 A/A2 双源；**冲突项走守则 §2 三分证据裁决**——预期首个冲突候选就是 3.1.6（若作者独立结论 = 风险，则 2.1.4 修复方向被真值确认；若 = 安全，2.1.4 判据要重开）
5. 守护红线：A2 **不配** is_regenerable（从 pack 再生成 = 再闭环）；守护 = schema 校验 + sha pin 防篡改

## 已知局限（如实申报）

- 起草人污染 full：本单的命令与判读提示本身可能受记忆影响（例如 #1 的「意图信号」判读口径来自 2.1.4 拍板——这是判据引用不是真值引用，合法；但作者应警惕任何我给出的「预期形态」描述）
- 同库家族样本：3.1.x/3.5.x 形态与 gpcclient 高度同构，跨系列缺口不变
- 3.2.2（hit_is_safe 第 9 项）phase 3 门控不产 verdict，A2 不设条目（豁免理由记录于此）
