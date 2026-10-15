# fixture_b_app — 合规轨夹具 B 合成 Flutter 工程

> 本工程是 `docs/design-baseline-fixture-b.md`（§2 原料映射 / §11 recipe / §11.1 实测 / §11.3 重建）的**可重现构建源**。
> 产物 = `tests/fixtures/synthetic/B1-flutter-clean.apk`（normal 变体，**账本 15/15 对齐夹具 A，
> 2026-10-15 重建实证**，sha256 `1b0c1729bff5b44a185b1955deba3899d8f8a01e896615a02d4cfbceab063fb9`，
> 6.5MB arm64-only）+ AndResGuard guarded 变体（W5/R2 反例覆盖，jar 获取待定）。
> 构建：`FLUTTER_PROJECT=<本目录> tests/fixtures/build_synthetic_apk.sh --flutter`

## ✅ 验证结果（2026-10-15，B1 重建版——R8 剥除种料修复）

- **重建原因（B3 双源盲区，CI 2026-09-23..10-13 连续 24 run 红实证）**：09-20 版
  `DesCipherHelper` 无任何代码引用 → R8 release 收缩整类剥除，入库 APK 内**不存在**
  真 DES 字面量；3.3.2 的 B1「风险」全靠 androidx `DESTROYED`⊃`DES` 等 A 域子串
  假阳性撑起（09-20 的 15/15 含此幻影对齐）。B3 词边界改造出清假阳性 → B1 路径
  3.3.2 翻「安全」≠ 账本「风险」；A 路径（gpcclient 真 DES 整值命中）仍绿 →
  本地 pr_gate 全绿掩盖 CI 红，教训与 N3（全局结论须全量 diff）同款。
- **修法（三件套，缺一不可）**：① 种料类迁包 `com.thirdparty.sdk.demo` →
  `com.github.synthetic.sdk.demo`——归属判定（动作2）按包路径 ×
  `report_admission.THIRD_PARTY_PREFIXES`（只读复用），旧包名不在清单内，
  命中归属只能 unknown、E2E-03 归属标注断言落空（09-20 版该标注同样靠
  androidx 子串假阳性提供——第二重幻影）；② `proguard-rules.pro` keep
  类名/包名（R8 重命名 → `j/a` 形态实证归属失明）；③ MainActivity 补活引用
  （`new-instance` 进动作3引用图 + 实调 `encryptData` 防 R8 剥未用方法带走
  const-string），与 `SdkWebViewClient` 种料同款模式。SdkWebViewClient/
  SdkConfig 保持 09-20 已验证形态不动（最小扰动：3.5.5 判果不依赖归属标注，
  V1 feed 由 `assets/appBuildConfig_android.json` 经 apk_zip 面供给）。
- **新版实证（sha256 `1b0c1729…`，6,539,046 bytes）**：smali 树
  `com/github/synthetic/sdk/demo/DesCipherHelper.smali`（keep 后真名保留）含
  `const-string "DES/ECB/PKCS5Padding"` 与整值 `"DES"`；`MainActivity.smali`
  含 `new-instance Lcom/github/synthetic/sdk/demo/DesCipherHelper;` +
  `invoke-static …;->encryptData([B[B)[B`（活代码，dead_code 标注不触发）；
  libapp.so pub-cache 种入串在位；种入+重签**字节级可重现**（重跑同
  sha256）；apksigner V1+V2+V3 verify 通过。

## ✅ 验证结果（2026-09-20，B1 arm64 终版——⚠️ 3.3.2 对齐系子串假阳性幻影，见上节）

- 账本 diff（`tests/test_baseline_e2e.py::diff_ledger` 生产逻辑）：**15/15 全部一致**
- E2E-03 同型断言 14/14：3.7.1=风险（hit=`dio-5.4.0#L2473`，print×token±窗口，UT-14d 脱敏）、
  appSecret→chapter2 feed、3.5.4 W5 satisfied、归属标注在位、9/9 面 success
- 五档分布与 gpcclient A 路径**完全一致**：covered 20｜未检测 9｜proxy 1｜NA 1｜floor 6
- 种入+重签步骤**字节级可重现**（同 sha256 实证）
- 证据归档：`~/.cache/aipk-verify/fixture-b/b1-run-20260920/`

## baseline 跑法（本机实证，缺一翻车）

```bash
export ANDROID_HOME=~/Library/Android/sdk          # R1 禁硬编码 → find_tools 走 env 声明
export https_proxy=http://127.0.0.1:7897           # pub.dev 直连被 SSL 拦截 → 走 Clash 隧道
export no_proxy=pub.cai-inc.com                    # pub_deps.py 会自动并上泄漏 host
python3 -m ampkit_static.cli scan <B1.apk> --profile static-m0 --output <scan-out>   # E1 前置
python3 -m ampkit_static.cli baseline <B1.apk> --output <out> --cache-dir <scan-out>
```

CI（GitHub Actions）无需 proxy（pub.dev 直连可达）；flutter-io.cn 镜像 502 波动由
三级级联兜底（dio 经 pub.dev 恢复，实测 2.2s < 4s timeout）。

## 构建环境（本机实证，2026-09-20）

- Flutter SDK：`/Users/zcy/flutter/bin/flutter`（3.22.0 stable / Dart 3.4.0）
- **JAVA_HOME 必须指 JDK 11**（模板 AGP 7.3.0 + Gradle 7.6.3；本机默认 Java 26 不兼容）
- 网络：`GRADLE_OPTS` 走代理（dl.google.com 直连被墙，AGP 构件 + android-34 平台需
  `https.proxyHost=127.0.0.1 https.proxyPort=7897`）；pub 走 `PUB_HOSTED_URL=https://pub.flutter-io.cn`
- Gradle wrapper 已改 `-bin.zip`（省 130MB）

## 种料 → 账本映射（15 条 entries 的合成来源）

| 账本项 | expected | 种料位置 | 触发机制 |
|---|---|---|---|
| 3.1.3 | 风险 | release 构建本身（合法 dex 魔数、无壳 so） | normal_dex_rule 命中 + false_positive_guard 不触发 → hit_is_safe 缺失=风险 |
| 3.1.5 | 风险 | release **不加 --obfuscate**（libapp.so 留 `_kDart*Snapshot*`） | dart_snapshot_markers 命中 |
| 3.3.1 | 安全 | **负空间**：全工程无 crypto marker 字段名（见 SdkConfig.java 注释）、无私钥文件、无 .bks/.jks | _artifact_331 0 命中 + 7 面 success + W1/W2/W4/W6 |
| 3.3.2 | 风险 | `java/com/thirdparty/sdk/demo/DesCipherHelper.java`：`Cipher.getInstance("DES/ECB/PKCS5Padding")` | weak_algorithms + 三方归属标注（§6.6 标注不过滤） |
| 3.5.4 | 风险 | manifest `networkSecurityConfig="@xml/nsb"` + `res/xml/nsb.xml` `cleartextTrafficPermitted="true"` | nsc_resolution_path（W5，资源名未混淆）+ nsc_cleartext_global |
| 3.5.5 | 风险 | `SdkWebViewClient.java` `onReceivedSslError→handler.proceed()`；**MainActivity.kt 实例化**（dead_code_rule：活代码） | patterns 命中 + 三方归属 |
| 3.5.6 | open | `assets/ag_sdk_cbg_root.cer`（openssl 自签根 CA，**仅公钥**；私钥只在 /tmp 从不入库/入包） | extension_full_set 命中 + private_key_check 不命中 → binary_content 缺口 W6 挡负面 |
| 3.7.1 | 风险 | **pin `dio: 5.4.0`**（§11 预验证：lib/ 含 print × token ±窗口合取 1 处）；main.dart 构造 Dio 保证进 AOT → pub-cache 路径泄漏 | pub_deps 恢复 dio 源码 → artifact_sensitive_log |
| 3.7.2 | 安全 | manifest `android:allowBackup="false"` | manifest_attrs 0 命中 + aapt2 success |
| 3.7.3 | 风险 | `assets/appBuildConfig_android.json` `"sunmaoHost": "http://10.20.30.40"` | schemes http + ip_literal + private_ip_ranges |
| 3.7.5 | 不适用 | Flutter AOT 快照容器（同 3.1.5 形态） | flutter_rule → tier=not_applicable |
| 3.7.6 | 安全 | minSdk 21 + V1+V2 签名（flutter debug-keystore 签名产出后 apksigner 验证；obfuscated 变体经 AndResGuard 后**必须重签**） | vulnerability_rule 不命中（V2 启用） |

其余账本 entries（open/negative_assertions/methodology_reference）不依赖本工程种料：
R2 反例 = **不种** dsBridge/zcyJsBridge 加载者即可。

## caliber 红线（改本工程前必读）

1. **禁止**出现字段名含 `privatekey/private_key/secretkey/secret_key/aeskey/deskey/rsakey/pkcs`
   子串（`detectors.py _is_crypto_caliber` 子串匹配）→ 会把 3.3.1 翻成风险，破坏账本。
   `appSecret`/`appKey` 是安全形态（章节② feed）。
2. **禁止**入库任何私钥材料（.key/.pem PRIVATE KEY 段/.p12/.jks/.bks）——同上。
3. Dart 侧**禁止** `--obfuscate`（B1/normal 变体）；混淆变体是独立产物（B2/G1 旅程 +
   AndResGuard 资源混淆），不改本工程源码。
4. 应用自身 Dart/Java 代码**不种** print/log × 敏感变量合取（3.7.1 只经 pub_deps 层触发；
   app 自身日志会污染 chapter2/其他记录口径）。
5. 依赖 pin **精确版本**（`dio: 5.4.0`，无 `^`）；`pubspec.lock` 随工程入库 = 可重现守护。

## 构建后处理（2026-09-20 实测增补，两步必做）

1. **pub-cache 泄漏种入**：Flutter 3.22 release AOT 只嵌 `package:` URI，**不再
   泄漏** `file:///.pub-cache` 绝对路径（gpcclient 为旧工具链，335 处经典形态；
   提取器 `surface_extract.py:43 _PUB_CACHE_RE` 只认经典形态）→ 构建后向
   libapp.so 尾部种入 3 条 `file:///Users/builder/.pub-cache/hosted/
   pub.flutter-io.cn/dio-5.4.0/lib/….dart` 串（尾部追加不破 ELF 节区，
   `_STRING_RE` 原始字节可扫出）。**产品侧覆盖事实**：新 Flutter 构建的 app
   pub_deps 面结构性失明（deps_declared=0 → W4 空输入 success，3.7.1 由
   INCOMPLETE_CRITERIA 诚实降级）——夹具种料不改这一现实。
2. **重签 V1+V2**：改包后原签名失效，apksigner（debug keystore）重签，否则
   3.7.6 翻车。脚本：`seed_fixture_b.py <in.apk> <out.apk>`（验证后固化入库）。

## appSecret 种料位置修正（2026-09-20）

chapter2 feed 的 `credential_appsecret` 来自 **apk_zip 面文本扫描**
（`detectors.py:432-448`，pack field_keys 含 `appSecret`）——Java 字段/smali
形态**不进 feed**（gpcclient V1 原型 = assets 明文 JSON）。故 appSecret 种在
`assets/appBuildConfig_android.json`；Java `SdkConfig.appSecret` 保留作
caliber 隔离实证（B1 首跑 3.3.1=安全 ✓ 证明 Java 字段形态不误触 crypto 判据）。

## AndResGuard 变体（obfuscated）

- jar 未入库（外部工具）：`ANDRESGUARD_JAR=<path> build_synthetic_apk.sh --flutter` 触发
- 处理会**删除原签名** → 变体产物必须 apksigner 重签 V1+V2（否则 3.7.6 翻车）
- 资源名混淆后 `@xml/nsb` 改名 → W5 失效 → 3.5.4 档位**实测定档**（设计稿 §5/Q2'）
