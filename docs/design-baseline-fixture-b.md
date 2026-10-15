# 夹具 B 设计 — 合成 APK 让 E2E-02/03 在 CI 常绿（Phase 2a 设计稿）

**状态**：设计稿（Phase 2a），待 review 后进入 2b 构建 / 2c 接 CI。
**依据**：`tests/fixtures/baseline-ground-truth-A.json`（夹具 A，gpcclient 4.80.1 真值，12/37 项）· `baseline-pack.json`（37 记录判据）· `ampkit_static/baseline/detectors.py`（观察层）· `ampkit_static/baseline/matrix.py`（裁决层）· `docs/test-plan-baseline-compliance.md` §2 夹具 B。
**目标**：造一个**入库的合成 APK**，让 `ampkit baseline <fixture-b.apk>` 在 CI 上跑出与夹具 A 真值**逐条一致**的 11 条 verdict + 1 open + 2 negative_assertion，使 `tests/test_baseline_e2e.py::test_e2e02_truth_ledger_regression` / `test_e2e03_*` 在 CI 上 PASSED（不再 allowed-skip）。gpcclient A 路径保持人工红线（RELEASE_CHECKLIST §A），夹具 B 是 CI 常绿下限。

---

## 1. 为什么是夹具 B 而非 gpcclient 进 CI

gpcclient 4.80.1（sha256 `8ee2a0bc…`，93MB）是政采云生产 App，assets 含明文 appSecret（V1 凭据）。塞进 CI = 泄露生产凭据，且 93MB 二进制不该入 git。夹具 B 用合成 APK 复现同样的 12 条判据触发面，体积 ~50KB，入库无敏感数据。

夹具 B 与夹具 A 真值**逐条对齐**（同 expected / 同 caliber / 同 ownership 口径），故 E2E-02/03 的 `diff_ledger` 可直接复用——夹具 B 不另起真值账本，**复用 `baseline-ground-truth-A.json` 的 15 条 entries**，差异只在 primary_sample 指向夹具 B 的 sha256。

## 2. 逐条原料映射（11 verdict + 1 open + 2 negative_assertion）

判据来源 `baseline-pack.json` items；detector 实现来源 `detectors.py`。

| item | expected | polarity | surfaces | 合成 APK 原料 | detector 触发路径 |
|---|---|---|---|---|---|
| 3.1.3 | 风险 | hit_is_safe | dex/apk_zip/smali | classes.dex 魔数 `dex\n035` 合法 + **无壳**（不种 shell_so_names / 不种 encrypted_blob） | `normal_dex_rule` 命中、`false_positive_guard` 不触发 → 无防护命中 → hit_is_safe 负面缺失 = 风险 |
| 3.1.5 | 风险 | hit_is_safe | elf/apk_zip | libapp.so ELF 仅 `_kDart*Snapshot*` 符号（Dart AOT 快照容器，未混淆） | `dart_snapshot_markers` 命中、`shell_so_names` 不命中 → 未混淆 = 风险 |
| 3.3.1 | 安全 | hit_is_risk | apk_zip/aapt2/dex/smali/dart_surface/pub_deps/elf | **无 crypto 密钥 marker**（无 privatekey/secretkey/aeskey/deskey/rsakey/pkcs 字面量、无私钥 .key/.pem PRIVATE KEY、无 .bks/.jks） | `_artifact_331` 0 crypto hit → 负面结论安全（须 7 面全 success + W1/W2/W4/W6 见 §4） |
| 3.3.2 | 风险 | hit_is_risk | jadx_semgrep/smali | 三方 SDK 包名下 `Cipher.getInstance("DES/ECB/...")`（算法调用，非密钥） | `weak_algorithms` 命中 + `ownership_rule_required` 标 third_party → 记录级风险（§6.6 标注不过滤） |
| 3.5.4 | 风险 | hit_is_risk | aapt2/apk_zip/dart_surface/smali | manifest `android:networkSecurityConfig="@xml/nsb"` + res/xml/nsb.xml 含 `<base-config cleartextTrafficPermitted="true">` | `nsc_resolution_path` 经资源 ID 解析（W5 命中）+ `nsc_cleartext_global` 命中 → 风险 |
| 3.5.5 | 风险 | hit_is_risk | jadx_semgrep/smali | 三方 WebView 子类 `onReceivedSslError { handler.proceed() }` | `patterns` 命中 + 三方归属 → 风险 |
| 3.5.6 | open | hit_is_risk | apk_zip | `assets/ag_sdk_cbg_root.cer`（自签根 CA PEM，**公钥非私钥**） | `extension_full_set` 命中 .cer + `private_key_check` 不命中 → 非 risk；但 binary_content 缺口（无面深检）→ W6 挡负面 → 未检测/无法确定（账本 kind=open） |
| 3.7.1 | 风险 | hit_is_risk | aapt2/pub_deps/jadx_semgrep/dart_surface | pub 依赖恢复源码含 `print(access_token)`（artifact_sensitive_log） | `artifact_sensitive_log` 命中 → 风险（§6.7 记录内非对称：任一 detector 命中即风险） |
| 3.7.2 | 安全 | hit_is_risk | aapt2 | manifest `android:allowBackup="false"` | `manifest_attrs` allowBackup=false → 无命中 → 负面结论安全 |
| 3.7.3 | 风险 | hit_is_risk | apk_zip/dart_surface/smali/aapt2/pub_deps | `assets/appBuildConfig_android.json` 含 `"sunmaoHost":"http://10.x.x.x"` | `schemes` http + `ip_literal_regex`/`private_ip_ranges_flag_higher` 命中 → 风险 |
| 3.7.5 | 不适用 | hit_is_risk | elf | Flutter _kDart* 快照容器（同 3.1.5）→ 方法失效 | `flutter_rule` 命中 → tier=not_applicable（tier 静态声明，matrix.py:254） |
| 3.7.6 | 安全 | hit_is_risk | apksigner/aapt2/apk_zip | V1+V2 签名（apksigner sign）+ minSdk=21 | `vulnerability_rule` 不命中（V2 已启用）→ 安全 |

## 3. caliber 冲突的解法（关键技术风险，已验证非阻塞）

**担忧**：3.3.1 expected=安全（无 crypto 密钥）与 3.3.2 expected=风险（DES 命中）看似矛盾——DES 既是算法又是密钥名。

**实测解法**（`detectors.py:247-253 _is_crypto_caliber` + `detectors.py:408-449 _artifact_331`）：
- 3.3.1 只认 `CRYPTO_CALIBER_KEY_MARKERS = (privatekey, private_key, secretkey, secret_key, aeskey, deskey, rsakey, pkcs)` —— 这些是**字段名 marker**，匹配的是 `field_path`（如 `com/x.aesKey = "..."`）。
- 3.3.2 的 DES 是 `Cipher.getInstance("DES")` **算法调用**，经 jadx_semgrep/smali 面，不走 `_artifact_331` 的 field_path 分支。
- 因此：种 `Cipher.getInstance("DES/ECB/PKCS5Padding")` → 触发 3.3.2 weak_algorithms，**不**触发 3.3.1（无 deskey marker 字段）。
- 反向：种 `String desKey = "abc..."` → 触发 3.3.1（deskey marker），会翻 3.3.1 为风险——**夹具 B 不可种密钥字面量字段名**。

**结论**：caliber 分流已实现到位，冲突非阻塞。夹具 B 的约束：DES 以**算法调用**形态出现，密钥以**非 crypto marker 字段名**（如 `appSecret`）出现（后者走 chapter2 feed，不进 3.3.1 矩阵行，复现 V1 形态）。

## 4. 负面结论项的面完备性约束（3.3.1 / 3.7.2 安全）

3.3.1 与 3.7.2 是 `hit_is_risk + 0 命中 = 安全` 的**负面结论**，§6.7 要求全部 applicable 面 success + witness 全满足 + absence_witness：

- **3.3.1**（7 面）：apk_zip / aapt2 / dex / smali / dart_surface / pub_deps / elf 全 success；W1（dex unpacked = smali decompile_ok + dex not packed）/ W2（dart unobfuscated）/ W4（pub_deps fetch no errors）/ W6（面完备）全 true。
  - 风险点：pub_deps 面要"恢复源码"成功——夹具 B 必须带一个可被 pub_deps 面解析的 `pubspec.yaml` + 可达依赖（或在 CI 上接受 G4 退化？接受退化则 3.3.1 的 W4 不满足 → 翻未检测，破坏 expected=安全）。**这是 2b 的最大实现风险**，需在 2b 先验证 pub_deps 面能否对合成 APK 跑 success。
- **3.7.2**（1 面 aapt2）：allowBackup=false + aapt2 success + W6。低风险。

## 5. AndResGuard 步骤（覆盖 W5 / R2 反例）

`docs/test-plan-baseline-compliance.md` §2 夹具 B 要求 AndResGuard 步骤。AndResGuard 混淆资源名 → `aapt2` 面的 NSC 资源 ID 解析路径（W5）失效。

**两份 build 变体**：
1. `fixture-b-normal.apk`：资源名未混淆 → 3.5.4 经资源 ID 解析命中 → 风险（W5 satisfied，账本 3.5.4 expected=风险）。
2. `fixture-b-obfuscated.apk`：AndResGuard 混淆 → NSC res id 解析失败 → W5 不满足 → 3.5.4 翻未检测（或风险？需 2b 实测 `nsc_resolution_path` 在资源名混淆下的行为定档）。

**R2 反例守护**（夹具 A negative_assertions_required R2）：zcyJsBridge/_dsbridge 死资产不复现。夹具 B 不种 dsBridge 加载者即可。

**2b 待定**：AndResGuard 是否能在 CI（无 Windows GUI）跑通？AndResGuard 是 Java 工具，应可 headless。需 2b 验证。

## 6. ground_truth 契约

夹具 B **复用** `tests/fixtures/baseline-ground-truth-A.json` 的 15 条 entries（逐条 expected/caliber 一致），仅 `primary_sample` 字段替换为夹具 B 的 sha256。`ampkit_static/baseline/ground_truth.py::build_fixture_a` 的生成逻辑不变——pack 真值账本与 fixture 解耦，fixture 只是 primary_sample 指针。

**若 2b 实测某条 expected 无法在合成 APK 复现**（最可能：3.3.1 的 pub_deps W4 / 3.5.6 的 open 档位），则需在 pack ground_truth 增 `fixture_b_only` 标注或调整该条 caliber——属需求级决策（须先改需求文档 + regen pack + IT-16 过，红线 4）。

## 7. 分期与 2b/2c 前置条件

- **2b 构建**前置：本 doc review 通过；先单独验证 pub_deps 面对合成 APK 的 success 可行性（§4 风险点）；定 AndResGuard headless 可行性（§5）。
- **2c 接 CI**前置：2b 产出 `fixture-b-normal.apk` + `fixture-b-obfuscated.apk` 入库；`tests/test_baseline_e2e.py::_resolve_truth_apk` 增夹具 B 解析分支（夹具 B 在 repo → CI 跑，不再 allowed-skip）；加 `test_fixture_b_is_regenerable` 守护；`pr_gate.sh` / `ci.yml` 加夹具 B E2E-02/03 常绿 gate。
- **gpcclient A 路径**：RELEASE_CHECKLIST §A 人工红线不变（12/37 真值上限回归，夹具 B 是 CI 常绿下限）。

## 8. 开放问题（2b 须先答）

1. pub_deps 面能否对合成 APK 跑 success？若否，3.3.1 expected=安全 无法在夹具 B 复现——是否接受 3.3.1 在夹具 B 上翻未检测，并相应调整夹具 B 真值（需需求级决策）？
2. AndResGuard headless 可行？资源名混淆后 `nsc_resolution_path` 实际档位？
3. apksigner V1+V2 签名在合成 APK 上的最小实现（复用 `prototype/falsification-001/build_fixtures.sh` 的 apksigner 调用）？
4. 夹具 B 是否需要覆盖夹具 A 的 4 条已验证发现（V1~V4）的 chapter2 feed？V1 appSecret 应进 chapter2（3.3.1 不计入）——夹具 B 种 `appSecret` 字段名即可复现。

## 9. Review 发现（2026-09-20，2a 拍板前事实核查，附码证）

1. **§4「2b 最大实现风险」已被代码解除。** W4 = pub_deps 面 `state=="success"`
   （`matrix.py:434-445`，首跑教训已固化：「若 W4 重复拦截，gpcclient 形态（私有
   镜像部分失败）下 3.3.1 expected=安全 会被误挡」）。三种形态均 success：
   ① deps 空（无 pub-cache 泄漏，`pub_deps.py:77-81` 空输入 success）；② fetch
   部分/全部失败（`pub_deps.py:152-163` 部分恢复仍 success + errors 如实申报 →
   G4）；③ 正常恢复。唯一 FAILED 形态 = **有泄漏 deps 却 `--no-fetch-deps`**
   （`pub_deps.py:83-89`）→ CI 跑 `ampkit baseline` 用默认 `fetch_deps=True`
   （`context.py:241` / `runner.py:33`，`--no-fetch-deps` 是 opt-out）即规避。
   **结论：3.3.1 负面-安全在 CI 无网络依赖，§4 的「翻未检测破坏 expected」不成立。**
2. **§8-Q1 精化：真正的约束在 3.7.1 正面命中。** `artifact_sensitive_log`
   当前**只实现 pub_deps 一层**（`detectors.py:894-899` INCOMPLETE_CRITERIA：
   四层 scope 只实现一层，挡负面不挡正面；合取 = log_apis × sensitive_vars，
   敏感变量允许 ±5 行窗口，`detectors.py:854-880`）。夹具 B 复现 expected=风险
   ⇒ 必须有一个 **CI 可 fetch 的依赖**，其 `lib/**.dart` 含该合取。选项：
   - **(a) pin 真实 pub.dev 公开包**：版本 pin 的 pub.dev 归档不可变 → 确定性；
     GitHub CI 可达 pub.dev（镜像级联 `pub_fetcher.py:34-38`：cai-inc → flutter-io.cn
     → pub.dev，前两级 CI 不可达时 4s 超时级联到 pub.dev）。2b 需搜出天然含
     「print/log 行 ±5 行内有 access_token 类变量」的包。
   - **(b) 发一个夹具专用包到 pub.dev**（用户账号）：最确定、内容自证；属外部
     发布动作，需拍板。
   - **(c) CI 本地镜像不可行**：PubFetcher 只读（IT-11），`_PUB_MIRROR_HOSTS`
     硬编码 + `_archive_url` 强制 https（`pub_fetcher.py:45-53`），localhost
     注入需要改只读库 → 违 IT-11。
   - **(d) 接受 3.7.1 在 CI 翻未检测**：= 真值需求级调整（红线 4 流程：改需求
     文档 + regen pack + IT-16），不推荐——它正是默安假阴性纠正项（A12 合一）。
3. **§8-Q3 apksigner 最小签名**：复用 `prototype/falsification-001/build_fixtures.sh`
   的调用方式可行——09-18 A 路径 e2e 的 3.7.6（V1+V2）已在本机 build-tools 验证过
   同款路径。低风险，建议照准。
4. **§8-Q4 appSecret caliber 隔离**：与 detector 实现核对一致——
   `CRYPTO_CALIBER_KEY_MARKERS`（privatekey/secretkey/aeskey/deskey/rsakey/pkcs，
   `detectors.py:247-253`）匹配的是**字段名 marker**，`appSecret` 不在清单；DES
   以 `Cipher.getInstance` 算法调用形态走 3.3.2 weak_algorithms，不进 3.3.1。
   §3 的「冲突非阻塞」结论**复核成立**。
5. **拍板清单（由 4 收窄为 2）**：
   - Q1'：3.7.1 的 CI 可 fetch 依赖走 **(a) pin 公开包** 还是 **(b) 发夹具专用包**？
   - Q2'：AndResGuard 混淆变体（fixture-b-obfuscated）的 3.5.4 档位按设计稿
     「2b 实测定档」执行——确认即可（headless jar，CI 无 Windows GUI 依赖）。

## 10. 2b 构建环境实况（2026-09-20 核查）

- Flutter SDK：本机 `/Users/zcy/flutter/bin/flutter` 已具备（原「需 Flutter SDK
  机器」前置不成立）。
- AndResGuard：软前置，Java jar headless 可跑（2b 验证项）。
- 附带发现（主功能轨）：`orchestrate.py::recover_dependency_source` 原无单包含器化，
  镜像截断 tar.gz（EOFError）会击穿整个 scan-flutter——2026-09-20 冒烟实测
  audioplayers-4.1.0 触发，已按 `pub_deps.py:110` 同款模式修复（单依赖失败降级为
  无源码）。夹具 B 构建机跑 `--fetch-deps` 时同样受益。

## 11. 2b 预验证结果（2026-09-20，Q1' 拍板 (a) 后执行）

用**真实 detector 判据**（pack 3.7.1 字面量 13 log_apis × 14 sensitive_vars +
`pub_deps.py` 的 `_LOG_LINE_RE` 预筛/±5 行窗口 + `detectors.py:869-873` 最长匹配
优先合取）对 17 个公开包实跑评估：

| 包 | 结果 | 备注 |
|---|---|---|
| **dio@5.4.0** | ⭐ 1 处命中（`print(` × `token`±窗口，lib/ 拼接文本 L2473） | **首选 pin**：纯 Dart 零原生构建摩擦；1 命中即触发正面（§6.7 非对称） |
| **firebase_auth@4.16.0** | ⭐ 8 处命中（print × authorization/phone/session 等） | 备选：语义更丰富，但有 Android 原生构建摩擦（gradle/配置） |
| flutter_svg/hive/logger/sqflite_common/flutter_bmflocation/baidu_mapapi×2/http/shared_preferences/flutter_secure_storage/oauth2/get/bot_toast | 0 命中 | — |
| audioplayers@4.1.0、flutter_baidu_mapapi_map@3.9.0 | FETCH-EXC EOFError（镜像截断，复现稳定） | 容器化修复后降级无害 |

**确定性论证**：两候选均为 pub.dev 不可变版本归档；CI 镜像级联
（`pub_fetcher.py:34-38`：cai-inc 4s 超时 → flutter-io.cn → pub.dev）在 GitHub
Actions 上经 flutter-io.cn/pub.dev 可达。dio 与 flutter SDK 无版本耦合（纯 Dart），
Flutter 3.x/2.x 构建均兼容。

**2b 剩余步骤**（recipe，按 §2 原料映射表）：
1. `flutter create` 最小 app + `dio: 5.4.0` pin（触发 3.7.1）；minSdk 21（3.7.6）
2. Java 侧种料：三方包名下 `Cipher.getInstance("DES/ECB/PKCS5Padding")`（3.3.2）、
   WebView 子类 `onReceivedSslError{handler.proceed()}`（3.5.5）、
   `String appSecret = "..."` 字段（V1 形态 → chapter2，不触 3.3.1 markers）
3. manifest/assets：`networkSecurityConfig` + `res/xml/nsb.xml` cleartext=true
   （3.5.4/W5）、`allowBackup="false"`（3.7.2）、`assets/ag_sdk_cbg_root.cer`
   自签公钥 PEM（3.5.6 open）、`assets/appBuildConfig_android.json` 含
   `"sunmaoHost":"http://10.x.x.x"`（3.7.3）
4. release 构建（不混淆 Dart → 3.1.5/3.7.5 flutter 形态；无壳 → 3.1.3）；
   apksigner V1+V2（复用 falsification-001 调用，3.7.6）
5. AndResGuard → `fixture-b-obfuscated.apk` 变体（3.5.4 档位实测定档，Q2'）
6. `ampkit baseline` 双变体实跑 → 15 条账本 diff（`--fetch-deps` 默认开）
7. 2c：入库 + `_resolve_truth_apk` 夹具 B 分支 + `test_fixture_b_is_regenerable`
   守护 + pr_gate/ci.yml 常绿 gate

### 11.1 首轮构建实测（2026-09-20）：两个环境事实修正种料方案

B1 首轮构建（Flutter 3.22.0 + AGP 7.3.0 + JDK 11 + 代理 gradle）成功，
`ampkit baseline`（ANDROID_HOME 声明 + E1 scan 缓存）实跑账本 diff =
**14/15 一致**，9 面全 success。两个未一致项的根因与修正：

1. **Flutter 3.22 不泄漏 pub-cache 路径**（3.7.1 未检测的唯一根因）：
   实测 B1 libapp.so 只有 `package:dio/…` URI；gpcclient（旧工具链）有 335 处
   `file:///Users/apple/.pub-cache/hosted/…` 经典形态。提取器 `_PUB_CACHE_RE`
   只认经典形态 → deps_declared=0。旧 SDK 路线有连锁死结（dio 5.4.0 需
   Dart≥3，旧 Flutter 不满足）→ **构建后向 libapp.so 尾部种入经典形态泄漏串
   + apksigner 重签 V1+V2**（合成夹具正当种料，先例 = B3/B4/B5 zip 级合成
   DEX 魔数；账本真值不动，红线 4 遵守）。
   ⚠️ **产品侧覆盖事实（超出夹具范围，需知悉）**：新 Flutter（≥3.x）构建的
   真实 app，pub_deps 面结构性失明 → 3.7.1 由 INCOMPLETE_CRITERIA 诚实降级、
   3.3.1 走 W4 空输入 success。若未来要求覆盖现代 Flutter app 的敏感日志层，
   需另立需求（提取器演进或四层判据补层）。
2. **appSecret 种料位置**：chapter2 feed 的 credential_appsecret 只来自
   apk_zip 面文本扫描（detectors.py:432-448）——Java 字段形态不进 feed。
   修正：appSecret 种入 `assets/appBuildConfig_android.json`（gpcclient V1
   同形态）。附带实证：Java `SdkConfig.appSecret` 未误触 3.3.1（首轮=安全 ✓，
   caliber 隔离红线成立）。

另：baseline 跑法固化——**必须** `ANDROID_HOME=<sdk>` 环境声明（R1 禁
baseline 源码硬编码 mac SDK 路径，find_tools 走 env-declared SDK root）+
`--cache-dir <scan 输出>`（E1 前置，jadx_semgrep 面不自跑）。

### 11.2 B1 终版验证收口（2026-09-20）✅

- **B1 arm64-only（--split-per-abi，6.5MB，设计稿原估 ~50KB 不现实——Flutter
  AOT 引擎 so 是下限）**：账本 diff **15/15 全部一致**（diff_ledger 生产逻辑）；
  E2E-03 同型断言 14/14；五档 covered 20｜未检测 9｜proxy 1｜NA 1｜floor 6
  **与 gpcclient A 路径完全一致**；9/9 面 success。
  sha256 `e850152dfbb2946ae413bae73b5fa7e3bd4aeb8d63c6e28c62c5a7a6aeb12365`。
- 3.7.1 hit = `dio-5.4.0#L2473`（print × token ±窗口）——与 §11 预验证逐字符
  吻合；UT-14d 脱敏在位（evidence_ref 无原文）。
- 种入+重签（`tests/fixtures/seed_fixture_b.py`）**字节级可重现**（重跑同
  sha256）→ `test_fixture_b_is_regenerable` 的锚点。
- 本机网络事实：pub.dev 直连遭 SSL 拦截（CERTIFICATE_VERIFY_FAILED 0.2s），
  须 `https_proxy=127.0.0.1:7897`；flutter-io.cn 镜像间歇 502；级联兜底有效。
  **CI（GitHub）pub.dev 直连可达，无此问题。**
- 观察项（不阻塞，待拍板）：pack G4 detect 文案「errors 非空 **且无任一镜像
  成功**」vs `matrix.py:518` 实现（errors 非空即触发）——dio 经 pub.dev 成功
  恢复时 G4 仍申报。A 路径同形态共存（账本 15/15 不受影响），属 pack 文案与
  实现的宽严差；如收紧需改 matrix（行为变化，影响 A 基线）→ 另立小决策。
- **待办**：① AndResGuard guarded 变体（GitHub release 无二进制资产、Maven
  无 cli——需源码构建/jitpack/镜像渠道，2b 收尾项）；② 2c CI 接线
  （_resolve_truth_apk 夹具 B 分支 + regenerable 守护 + pr_gate/ci.yml gate）；
  ③ B1/B2 双变体经 build_synthetic_apk.sh 全脚本重放一次（脚本已更新为
  split-per-abi + 种入 + guarded 独立变体）。

### 11.3 B1 重建（2026-10-15）：R8 剥除种料的幻影对齐修复 ✅

- **缺陷（B3 双源盲区，CI 2026-09-23..10-13 连续 24 run 红实证）**：§11.2 版
  B1（sha256 `e850152d…`）的 `DesCipherHelper` 种料类**无任何代码引用**，
  Flutter release 构建的 R8 收缩将其整类剥除——入库 APK 内不存在真 DES 字面量。
  3.3.2 的 B1「风险」判果全靠 androidx 常量 `DESTROYED`⊃`DES` 等 A 域**子串
  假阳性**撑起（§11.2 的 15/15 含此幻影对齐，当时未识破）。B3/2.1.5 词边界
  改造（`057c1151`）出清子串噪音后 → B1 路径 3.3.2 翻「安全」≠ 账本「风险」；
  A 路径（gpcclient 真 DES 整值/cipher-spec 命中 24 处）不受影响仍绿 →
  本地 pr_gate（A 路径优先）全绿掩盖 CI（B1 兜底）红。教训与 N3 同款：
  **双源设计的验证结论必须两源各自独立复核**，单源绿不代表另一源绿。
- **修法（三件套，缺一不可）**：① 种料类迁包 `com.thirdparty.sdk.demo` →
  `com.github.synthetic.sdk.demo`——归属判定（动作2）= 类包路径 ×
  `report_admission.THIRD_PARTY_PREFIXES`（只读复用），旧包名不在清单内且
  R8 重命名（首版重建 `j/a` 形态实证：E2E-02 15/15 过但 E2E-03 归属标注
  断言空——09-20 版该标注同样靠 androidx 子串假阳性提供，第二重幻影）；
  ② `proguard-rules.pro` keep 种料类名/包名（重命名即归属失明）；
  ③ MainActivity 补活引用——`new-instance` 进动作3引用图（dead_code 标注
  不触发）+ 实调 `encryptData`（防 R8 剥未用方法带走 `DES/ECB/PKCS5Padding`
  const-string），与 `SdkWebViewClient` 既有模式同款。
  SdkConfig（V1 凭据种料）仍无引用被剥——章节② feed 实际由
  `assets/appBuildConfig_android.json` 经 apk_zip 面供给（detectors.py:741），
  账本不依赖该 Java 类；SdkWebViewClient 保持 09-20 已验证形态（最小扰动）。
- **新版实证（sha256 `1b0c1729bff5b44a185b1955deba3899d8f8a01e896615a02d4cfbceab063fb9`，
  6,539,046 bytes）**：smali 树 `com/github/synthetic/sdk/demo/DesCipherHelper.smali`
  （keep 后真名保留）含 `const-string "DES/ECB/PKCS5Padding"` 与整值 `"DES"`；
  `MainActivity.smali` 含 `new-instance Lcom/github/synthetic/sdk/demo/DesCipherHelper;`
  + `invoke-static …;->encryptData([B[B)[B`；libapp.so pub-cache 种入串在位；
  种入+重签**字节级可重现**（重跑同 sha256）；apksigner V1+V2+V3 verify 通过。
  构建环境同 §11.2（JDK 11 + Flutter 3.22.0 + 代理）。
- **同车修复（CI 密封性）**：`tests/test_baseline_phase3_semantic.py` 两个
  scan_semantic 测试（期3 `2d72330e` 引入）漏打 `LLMConfig.from_env` 桩——
  干净环境（CI 无 LLM key）走 not_applicable 早退 → 断言假红；开发机有
  ANTHROPIC_* 环境变量 → 假绿。按同文件 §6 既有 `_EnabledConfig` 模式补桩。
