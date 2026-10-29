# rev9 测试计划：§11 双证据晋级通则 + 3.1.4/3.1.8/3.1.9 窄读（假安全收口车）

**文档身份**：测试计划（写码前冻结；红则调试-修复循环；放宽=需求变更需重拍板）
**依据**：2026-10-09 用户拍板（OPS-1/OPS-2：通则+窄读，I7 延后一车）· 10-08 三 App 假安全报障（job `99062d`/`c65d6a`/`5ae8f6`，memory `baseline-phase1-landed.md` 🔴 段）· reverse-skill R4* 双证据晋级（灵感源，`reverse-skill/skills/ops/analysis-decision-framework.md:45`）
**状态**：已冻结（2026-10-09）；R1~R6 红绿基线全部收口（§2 存档，11/11 绿 + 全量 859 passed）

> **范围铁律**：本车 = 判据学通则落文档 + 三记录窄读落码。**I7 机械不变式不在本车**（拍板明示延后，等 rev9 建立形态质量词汇后下一车钉死——W4 过挡前科 `matrix.py:452`）。范围外判据变动 = 需求变更需重拍板。

---

## 0. 变更定义

| 项 | 内容 | 落点 | 依据 |
|---|---|---|---|
| **§11 双证据晋级通则** | `docs/design-baseline-compliance.md` §11 新增小节（§11.4）：hit_is_safe 记录判「安全」的证据门槛 = **≥2 条独立证据线**（不同面、不同机理；同面同机理两处命中算 1 条）**或 1 条强证据**（per-file 形态合取 / 高特异性字面量〔厂商 so 名、root 路径族〕/ 判据本身即形态判据〔如 3.1.3 root-dex 魔数〕）；弱证据（低特异性字面量 any-match）单线命中 → 停「未检测+缺口声明」，**不得定安全** | doc（通则层，零代码） | OPS-1 拍板；reverse-skill R4* |
| **3.1.8/3.1.9 窄读** | 值域词（`build_values`/`binaries`/`commands`/`build_type_values_flagged`）**撤出独立匹配**——仅当同文件存在**判据 API 命中**（`build_fields` 的 `Build.*` / `su_paths`·`root_packages`·`apis`）才计入（per-file 合取，rev8 R1 `_self_check_form_hits` 同型）。高特异性清单（`emulator_files`/`su_paths`/`root_packages`）保持独立计入（通则第 2 条强证据） | code（`detectors.py`）+ pack（若触及 criteria 文本，同 rev9） | 10-08 根因①② |
| **3.1.4 窄读** | `build_type_values_flagged`（'eng'/'userdebug'）与 `system_properties`（'ro.debuggable'）撤出独立匹配，须同文件 API 合取（`apis` 的 `Debug.*`/`VMDebug`）；`jdwp_thread_detection` 通用词（`Thread.getAllStackTraces`）同受合取约束；`native_side`（TracerPid//proc/self/status）**沿用 3.1.6 意图判据**（已有 `ANTI_DEBUG_INTENT` 门禁形态，elf 路径照旧） | code + pack 同上 | 同上 |
| **pack rev9 联动** | `pack_revision` 8→9 + `EXPECTED_PACK_REVISION=9`（同 commit）+ `revision_history` 补记；若窄读需新 pack 键（如 `api_dependent_values` 标记哪些清单是值域词），键名=判据结构变更须在此车定义 | pack + code | 版本纪律（I5 三道防线） |
| **夹具 A regen** | diff 须可解释（A 账本 15 条**不含 3.1.4/3.1.8/3.1.9** → 预期 diff 恰一行 `pack_revision 8→9`） | test fixture | 同 rev8 先例 |
| **APK-1（随车候选）** | 3.1.3 `shell_so_names` 补爱加密 `libexec.so` + 娜迦 `libnaga.so`（gpcclient MSA SDK 即娜迦实例） | pack | 待拍板（不阻塞其余项） |
| 不改 | 漏洞轨零变化；3.1.1/3.1.2/3.1.6 判据（rev8 已窄读，本车不动）；3.1.3/3.1.5 主判据（厂商字面量按通则达标）；I7 不变式（延后车）；W4 削弱现状（挂账） | — | — |

### 判据内容现状（窄读前的匹配字面量数）

- 3.1.4：apis 9 + build_type_values_flagged 2（'eng'/'userdebug'）+ jdwp 4 + native_side 2 + system_properties 1（'ro.debuggable'）+ flutter_plugins 3 → `collect_literals()` 扁平后 **日常词 'eng'/'ro.debuggable'/'JDWP' 独立计入**
- 3.1.8：build_fields 16 + build_values 34（含 'unknown'/'sdk'/'amd'/'intel'/'generic'）+ emulator_files 25 + proc_markers 3 + telephony 6 + flutter_plugins 4 → **88 个字面量 any-match**
- 3.1.9：su_paths 32 + root_packages 24 + system_properties 8 + binaries 8（'su'/'busybox'）+ commands 6（'which'/'mount'/'getprop'/'id'）+ apis 6 + flutter_plugins 7 → **91 个字面量 any-match**

## 1. 真值锚（双向红线）

| 样本 | 记录 | 真值 | 窄读后预期 | 说明 |
|---|---|---|---|---|
| 三 App（报障样本） | 3.1.4/3.1.8/3.1.9 | 无防护（用户主诉 + first_party hits=0） | **安全→未检测** | 假安全翻正（预期翻档，进 W2R 白名单） |
| A2（浙里报） | 3.1.4 | 安全 | **保持安全** | com.baidu.mshield `Debug.isDebuggerConnected` = API 命中（合取左侧成立） |
| A2（浙里报） | 3.1.8 | 安全 | **保持安全** | 一方 hits=0 但 libtiny_magic 检测表有模拟器检测形态（N23：emulator 检测标识在检测表内）——红绿基线须实证合取后仍命中 |
| A2（浙里报） | 3.1.9 | 安全 | **保持安全** | su_paths×9 + daemonsu 检测表（N20/N23，高特异性清单保持独立计入） |
| A（gpcclient） | —（三条不在账本） | — | A 红线零影响 | 账本 15 条无 3.1.4/3.1.8/3.1.9 |

**双向性即本车形态**：窄读若把 A2 三条也翻成未检测 = 窄过头（真防护误杀，假风险方向——可接受但须实证）；若三 App 仍安全 = 窄得不够（假安全未收口）。R 系列守护须两个方向都锁。

## 2. 守护测试（先写先跑，红绿基线存档）

> 顺序铁律：R1（合取形态）为第一道门——它定义「窄」的机械语义，露设计问题早解耦。

| ID | 用例 | 断言 | 修复前预期 |
|---|---|---|---|
| **R1** | `test_318_319_api_value_conjunction` | 合成语料：`Build.MODEL` API 读 × 同文件 'sdk' 值 → **计入**；孤立 'sdk'/'unknown' 值（无同文件 API）→ **排除**（notes 落排除计数，never silent） | **红**（现状 any-match，孤立 'sdk' 计入 = 10-08 根因） |
| R1b | `test_318_319_high_specificity_independent` | `emulator_files`（/dev/qemu_pipe）与 `su_paths`（/system/xbin/su）**无 API 合取也独立计入**（通则强证据第 2 条——撤的是值域词不是高特异性清单） | 红（若实现一刀切合取会误杀；分开实现则绿——红绿基线定形态） |
| **R2** | `test_314_debug_api_conjunction` | `Debug.isDebuggerConnected` API → 计入；孤立 'eng'/'userdebug'/'ro.debuggable' 字符串（无同文件 Debug API）→ 排除；`jdwp_thread_detection` 的 `Thread.getAllStackTraces` 无同文件 JDWP/Debug API → 排除 | **红**（现状 'eng' 独立计入） |
| **R3** | `test_314_native_side_reuses_316_intent` | `native_side`（TracerPid//proc/self/status）在 smali 侧须过 `ANTI_DEBUG_INTENT` 同款意图判据（复用 rev8 机制，不另立）；elf 路径照旧 | 待红绿基线定色（现状 3.1.4 的 native_side 走 `_presence` 无过滤——大概率红） |
| **R4** | `test_a2_true_protection_survives` | A2 形态语料：mshield `isDebuggerConnected` + libtiny_magic su 检测表 → 合取/高特异性命中后 3.1.4/3.1.9 仍判「安全」方向 | 红→绿（窄读不得误杀真防护；合成语料先行，A2 真样本 E2E 复证） |
| R5 | `test_318_319_exclusions_in_notes` | 被合取排除的值域词命中落 outcome.notes（数量 + 前 5 例，G3 同型） | 红（现状无排除概念） |
| R6 | `test_no_other_records_affected` | 3.1.1/3.1.2/3.1.6 及其余 33 条记录 hits 不变（窄读只挂 3.1.4/3.1.8/3.1.9；rev8 三守护 G0~G3/R1e~g 保持绿） | 绿→保持绿 |

> R1b 的形态（值域词合取 vs 高特异性独立）= **通则第 2 条的机械边界**，红绿基线产出「哪些清单是值域词」的词汇表——**这就是 I7 下一车的判定输入**（拍板时明示：词汇稳定后 I7 钉死）。

### 红绿基线存档（先红后绿纪律）

- **R1（2026-10-09 首跑，实现前）**：`3 failed / 2 passed` —— 红=R1-a（3.1.8 孤立 'sdk'/'unknown' 合成语料计入 = 10-08 根因本体）/R1-b（3.1.9 孤立 'which su'/'id' 计入）/R1-e（排除无 notes）；绿=R1-c（合取正对照——any-match 现状恰好绿）+ R1b（高特异性独立，同前）。实现后两者转为真边界守护（防一刀切合取误杀）。**红全部源于缺陷本体** ✓。
- **R1 实现（同日）**：`detectors.py::_api_value_conjunction_hits`——per-file 三桶（high/value/api），未知键保守缺省 value 桶；键映射 `_CONJUNCTION_{VALUE,API,HIGH}_KEYS` 落 code（键名即 pack 判据结构，改键 = 判据变更需同 rev，版本纪律锚点）。R1 五条全绿；rev8 R1e~g 9/9 保持（R6 侧证）；全量 853 passed / 0 failed。红基线用例与实现同 commit 落（CI 常绿，未单独 commit）。
- ⚠️ **R2/R3 对当前实现预期红（红绿循环正常推进，非缺陷逃逸）**：① 计划 R2 明示「`Debug.isDebuggerConnected` API → 计入」，但当前 3.1.4 的 apis 落 api 桶（合取左侧）→ 孤立 API 文件被排除——**A2 3.1.4 真值正是 mshield `isDebuggerConnected` 单 API ref 撑的，照当前布局 A2 3.1.4 会翻未检测 = 双向红线违背**。修法方向（R2 循环内定稿）：3.1.4 检测意图 API 升 high——注意 apis 桶内混泛读（`ApplicationInfo.flags`/`Build.TYPE`），可能需分「强检测 API vs 泛读」两档，A2 真值为仲裁。② R3 native_side 当前也在 api 桶；按计划须过 `ANTI_DEBUG_INTENT` 语义（TracerPid 独立计入、/proc/self/status 不单独计）。
- **R2/R3/R4/R6（2026-10-09 首跑 + 同日转绿）**：首跑（在 R1 实现树上）`2 failed / 7 passed`——红=R2-a（isDebuggerConnected 单 ref 被合取排除 = 预判①实锤）/R3 前半（TracerPid 不计入 = 预判②实锤）；实现中途 R2-c 亦红一次（jdwp 键整键升 high 后 `Thread.getAllStackTraces` 崩溃库形态误计——键内混档教训）。**实现定稿（词级分档，非键级）**：`_STRONG_DEBUG_API_WORDS`（isDebuggerConnected/waitingForDebugger/VMDebug——mshield 活体仲裁）+ `_314_NATIVE_INTENT_WORDS`（TracerPid）+ `_314_JDWP_MARKER_WORDS`（JDWP/jdwp）三个词级 frozenset 升 high；`Thread.getAllStackTraces`/`getThreadGroup`（崩溃库常态）与 `ApplicationInfo.flags`/`Build.TYPE`（泛读）留合取左侧。**R6 首版用例写错消费面**（3.1.5 走 `_artifact_315` 非 `_presence`）——改用 3.2.3（default 分支代表，孤立 'token' 照计）钉零扰动。R4 矩阵层复证绿（mshield API + su 检测表 + Build 合取 → 三条全「安全」）。**终态 11/11 绿 + 全量 859 passed**（R1×5 + R2×3 + R3×1 + R4×1 + R6×1；R5 = R1-e 覆盖不单列）。

## 3. 集成/E2E 验收

| ID | 载体 | 断言 |
|---|---|---|
| IT-1 | 全量 pytest | 0 failed；A 账本 15/15 不变（三条不在 A 账本） |
| IT-2 | pr_gate | 全 5 段绿；E2E-09 字节一致（漏洞轨零变化）；C3 来源断言绿 |
| **E2E-02'** | A2 红线（`AMPKIT_BASELINE_TRUTH_APK_A2` + sha pin cc3733ec） | **16/16 绿**（3.1.4/3.1.8/3.1.9=安全 保持——真防护不误杀是本车红线） |
| E2E-rev9-A | A 路径红线 | 账本 15/15；五档基线不动（covered 20｜未检测 9｜proxy 1｜NA 1｜floor 6） |
| **E2E-rev9-W** | 容器三 App + 双样本（部署后） | 三 App job 99062d/c65d6a/5ae8f6 形态复扫：3.1.4/3.1.8/3.1.9 **安全→未检测**；gpcclient/浙里报 diff 白名单**恰好** = {3.1.4, 3.1.8, 3.1.9}（白名单外零漂移）；五档相应移动 |

## 4. 执行协议（顺序）

1. **R1 红绿基线先行**（合取形态机械语义）→ 露设计问题早解耦
2. R1b/R2/R3/R4/R5/R6 冻结 → 守护先写先跑（必须红）→ 实现 → 循环至绿
3. pack rev9 判据侧落点定稿（值域词标记键名 = 判据结构变更，若需要则 pack+code 同 rev9）
4. 夹具 A regen（diff 预期恰 `pack_revision` 一行）
5. E2E-02'/E2E-rev9-A 本地红线
6. 换号 → commit/push → pack rev9 全链联动（EXPECTED_PACK_REVISION=9 / deploy part5 / runbook / CLAUDE.md / memory）
7. 容器部署（`lingji-release-round` 流程）→ deploy-verify → **三 App 复扫对账**（报障闭环）→ E2E-rev9-W → 回填

### Step 5 执行存档（2026-10-09/10）

- **E2E-rev9-A ✅（2026-10-10 手跑）**：账本 **15/15 全过**；五档 **19/10/1/1/6** 与基线逐位一致；rev9 三条全部保持「安全」（3.1.4 hits=5 mshield / 3.1.8 hits=7 / 3.1.9 hits=43 su 检测表——真防护存活，白名单外零漂移）。全程 **439s**（cProfile：analyze_tree 358s = 5 万 smali × 637 字面量合理成本 + pub_deps 并行 106s），比 rev8 红线（15m32s）快。
- ⚠️ **首跑方式偏差（如实申报）**：未走 pytest fixture，手跑 `run_baseline` + scan 缓存直传（`/tmp/profile_baseline.py`）。首次手跑忘设 `ANDROID_HOME` → aapt2/apksigner 面 failed → 4 条白名单外「未检测」假漂移（3.3.1/3.5.4/3.7.2/3.7.6）；带 env 重跑后全绿——工具解析链（DEC-032）是红线跑的环境前提，pytest skipif 有守（`_toolchain_complete`）而手跑无守，教训入账。
- **16h 挂死事故（结案）**：10-09 夜 A/A2 两线 pytest 并行跑，scan 各 ~20min 完成后 baseline 阶段 100% CPU 16h 无产出，杀。**同代码同缓存单跑 7min 稳定完成 + cProfile 无异常热点 → 判定并发/环境偶发，非代码回归**。教训：红线跑一律单线串行（双线并行只省 15min、赔一晚先例）。
- **Step 5 附带修复**：① 期2 落码 bug——3.5.7 `judgment_basis="taint + pattern"` 拆出 pattern base 但 evidence_surfaces 不含 smali，`_pattern` 的 `collect_literals` 无差别匹配产 smali 归因 hit 被 I5 拦（B1 兜底跑首例活体）；修 = `_pattern` 加面声明门控（`"smali" in record.evidence_surfaces`）+ 守护 `test_357_pattern_base_never_emits_smali_hits`（红验证后落）。② B1 夹具 DES 种料缺失（**12d002ef 入库时即无**——git 历史 blob 探针实证 `DES/ECB`=False，与 commit 声称的「3.3.2 DES 对齐」矛盾；构建产物未带上 java 种料）——用户拍板挂起重构建（AndResGuard 同队列），CI 常绿影响随车评估。③ A2 样本 symlink 死链（Downloads 文件挪进 `test_APK/` 子目录）——env 显式传参解。
8. APK-1（libexec.so/libnaga.so）随车拍板——不阻塞 1~7

## 5. 非零变化预告（对账白名单）

- **W2R 白名单 = {3.1.4, 3.1.8, 3.1.9}**（白名单外零漂移）
- 方向：三 App 安全→未检测（报障闭环）；A2/浙里报/gpcclient 三条**保持安全**（真防护存活）
- 五档：三 App covered -3 方向（3.1.4/3.1.8/3.1.9 从安全侧移入未检测）；双样本五档 19/10/1/1/6 不动（若动 = 真防护被误杀，红线回查）
- ⚠️ 申报：3.1.4 的 gpcclient 侧 nuance——mshield `Debug.isDebuggerConnected` ref 在 gpcclient 也有（2.1.4 归属不过滤拍板照计），窄读后 gpcclient 3.1.4 预期仍「安全」（API 命中成立）；**gpcclient 3.1.8/3.1.9 需红绿基线实证**（hits 是否有 API 侧支撑未核）——E2E-rev9-W 对账时按实况记录，若翻未检测则白名单内如实呈现

## 6. 已知局限

- 值域词合取是文件级代理——「同文件 API 读 + 值域串」不证明值域串被用于检测判定（API 读的是别的字段、串是日志文案的可能残余）。方向 = 假风险（保守），符合 hit_is_safe 致死方向 asymmetry；指令级数据流留动态轨
- A2 3.1.8 的「保持安全」依赖 libtiny_magic 检测表的模拟器形态命中（N23），若实测无 emulator 检测标识则 A2 3.1.8 翻未检测——属真值修正方向（如实重开副署，同 3.2.3 v1.1 先例），不算窄读缺陷
- I7 不变式延后：本车后「弱证据单线定安全」仍可能出现在其他 hit_is_safe 记录（9 项中的其余 6 项）——已知敞口，下一车收口
- APK-1 的 libnaga.so 判别力未独立验证（gpcclient MSA SDK 的 libA3AEECD8.so 是娜迦保护的**间接**实例——壳判据主形态是 root-dex 魔数，清单只是辅助信号）
