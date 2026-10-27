# 通用合规基准层（Baseline Compliance）需求文档

**文档身份**：需求规格（Requirements）
**文档定位**：新增功能「扫描器自动化 37 项客户端安全测试基准」的唯一事实源
**文档编号**：12（承接 `10_goal_scope_taint_llm.md`、`11_tool_llm_orchestration.md`）
**日期**：2026-09-16
**状态**：需求已收敛，待开工
**Supersedes**：`10_goal_scope_taint_llm.md` §2.1「用户 37 项清单 crosswalk」（该表写于 2026-08-03，其 3.1.3 / 3.5.6 / 3.7.5 / 3.7.6 四行已被 2026-09-15 一手验证推翻或补齐，且未含 Flutter 取证面）
**关联**：`覆盖范围.md`（37 项清单与报告字段原始来源）· `09_coverage_taxonomy.md`（内部 70 项静态目录）· `docs/findings/2026-09-15-gpcclient-4.80.1-verification.md`（一手真值）· `decision_log.md`（待补 DEC-034）

---

## 1. 背景与问题定义

### 1.1 现状

`覆盖范围.md` 定义的 37 项检测清单（3.1 逆向工程防护 / 3.2 本地用户数据安全 / 3.3 加密算法安全 / 3.4 进程间数据交互 / 3.5 通信安全 / 3.6 会话管理 / 3.7 应用开发规范）来自国内金融行业移动应用安全测评谱系（JR/T 0092-2019 + OWASP MASTG 落地），当前由**商业机构人工渗透测试**完成。

一手对标数据（`docs/findings/2026-09-15-gpcclient-4.80.1-verification.md`）：

- 对象：杭州默安科技《政采云 APP Android 客户端安全测试报告 V1.0》，37 项「全覆盖」（针对 3.19.1，2022-08；与 4.80.1 跨 4 年，仅方法论可比）
- 抽查 12 项（执行取证后）→ **默安实错 3 项（25%）**：
  - 3.7.1 敏感日志 detector 假阴性——`gpc_get_login_info.dart:44,59` `print(access_token)` 在 pub 依赖源码（闭环）
  - 3.7.5 堆栈保护方法错——`libapp.so` 5 符号全 `_kDart*`、0 `stack_chk`，判不安全、应不适用（闭环）
  - 3.5.4 不安全 HTTP 假阴性——NSC 全局 `cleartextTrafficPermitted=true` + `usesCleartextTraffic=true` + `.sunmaoHost=http://`，配置层口径（闭环，A5 定）
- **文档初版"7 错/58%"含 2 项过度纠正**（实为默安对，非假阳）：
  - 3.3.2 DES——在包内（一方 0、三方多 + `ru4.smali` 1 处〔findings U5；初版误写 2 处，2026-09-17 按一手来源订正〕），默安不安全成立，§6.6 归属标注即同向
  - 3.5.5 `onReceivedSslError` proceed——在包内（一方 `ZcyWebView$a` 死代码、三方 `HXWebViewClient` 活），默安不安全成立，标注即同向
- **2 项未定 / 未闭环**：
  - 3.3.1——V1 assets 明文凭据（10+ 组 appSecret/Basic/sentry，死形参测试通过）**闭环为真漏洞**，但 appSecret 非 crypto 密钥、不属 3.3.1 scope（JR/T 0092 §5.4 窄口径，A13 定维持）→ V1 入漏洞清单第②章，3.3.1 行加注"仅检 crypto 密钥"
  - 3.5.6——单 `ag_sdk_cbg_root.cer` openssl 验为华为公钥根 CA（无私钥，safe），但全 APK 私钥面因原 APK 缺失**未闭环**，不判 safe/risk，留开
- 默安对 5 项：3.1.3（无壳）、3.1.5（libapp.so 未混淆）、3.4.x（drozer 无注入/遍历）、3.7.2（`allowBackup=false`）、3.7.6（V1+V2，Janus 不成立）
- **纠正默安实错只需 2 个确定性动作**（动作 6 pub 源码 grep→3.7.1 敏感日志 detector、动作 7 ELF 符号→3.7.5；3.5.4 归动作 4 NSC 解析）；动作 2/3 加归属标注与默安同向非纠正；动作 1 产 V1 入漏洞清单非 3.3.1。**0 LLM / 0 真机 / 0 FlowDroid**

### 1.2 问题

人工测试的「37 项全覆盖」是**出表率**（每项有一行判定），不是**有效判定率**。默安 12 项抽查执行取证后：**3 项实错（25%）**，另 2 项（3.3.1 scope 外 V1、3.5.6 全项未闭环）判定有瑕疵。因此本功能的目标不是「复刻一份 37 行报告」，而是：

> 用扫描器把人工基线中**可静态定案**的部分自动化，并对**不可静态定案**的部分显式声明边界，而不是给出无依据的负结论。

### 1.3 目标技术栈

当前待扫描 APK 全部为 Flutter。实测样本 `cn.gov.zcy.gpcclient` 4.80.1 是**三层混合**：

- Dart AOT：`lib/arm64-v8a/libapp.so` 37 MB，ELF 符号表仅 5 个符号且全为 `_kDart*Snapshot*`
- Java 宿主：45 MB 正常 DEX（`classes.dex`~`classes6.dex`，未加固），apktool 反编译 50,644 个 smali 文件
- 内嵌 H5：WebView + JS bridge（`window.GPCNativeApi` 挂 37 个方法）

**结论：Flutter APK 的宿主层恰恰是 Java。** 因此本功能是**通用合规层**，Flutter 只是其取证面之一，不是功能边界。

> ⏳ **待验**：37 项中"Flutter-specific"项数未定。候选（method 因 Flutter 结构性不同）：3.7.5（stack canary→不适用）/ 3.2.1（Dart String 内存明文→structural 必然）/ 3.2.2（sqflite SQLCipher 取证）/ 3.2.3（flutter_secure_storage 取证）/ 3.7.1 敏感日志（pub 依赖源码）/ 3.1.x presence（pub/MethodChannel/native 三路）= 5~6 项。需先定"Flutter-specific"口径（**方法失效**才算，还是**取证面不同**也算）再算数。

---

## 2. 前置条件与硬约束

| # | 约束 | 含义 |
|---|---|---|
| C1 | **只提供一个 APK** | 无源码仓库、无测试账号、无服务端接口、无第二台设备、无真机 |
| C2 | **纯静态分析** | 不运行 App、不 adb、不 logcat、不抓包、不 frida、不 drozer。维持 DEC-013 / DEC-020（无真机，verdict 上限 `proven`） |
| C3 | **工具不限制** | unzip / aapt2 / apksigner / APKiD / apktool / JADX / Semgrep / FlowDroid / ELF 解析 / pub 镜像拉取 / LLM 均可用 |
| C4 | **与主功能相互独立** | 漏洞报告（`ampkit scan`）保持 `pipeline.py:1509-1515` 的 `is_security` 过滤**不动**；合规基准走独立入口、独立 pack、独立值域、独立报告。主功能行为零变化 |
| C5 | **通用合规层** | 非 Flutter APK 同样可出 37 项报告；Flutter 相关取证面按 `detect_flutter()` 结果条件启用 |

### 2.1 C4 的独立性强度（明确定义）

| 强度 | 是否采纳 | 说明 |
|---|---|---|
| 严格独立（零代码复用） | ❌ 否决 | `flowdroid_adapter.py`（2660 行）承载 DEC-029 / DEC-030 全部修复（两遍 AIOOBE 解析、classpath-first 补丁加载、TerminationState 解析、AbstractHost 同步补丁、`AMPKIT_VERIFY_SOOT_PATCH` 门）。重写等于重踩全部坑 |
| **入口独立 + 取证库只读复用** | ✅ **采纳** | 独立 CLI 子命令 / 独立 pack / 独立五档值域 / 独立报告；把 `flowdroid_adapter`、`flutter/pub_fetcher`、`flutter/surface_extract`、`flutter/flutter_detect` 当**只读库**调用，不改其一行 |
| 完全并入主 pipeline | ❌ 否决 | 违反 C4 |

> **A6 最小可执行原则**：独立性边界只做最小必要。共享模块改动（`evidence_chain.py`/`union_aggregator.py` 加 `not_applicable`、`report_admission.py` 加标签）只加最小档位、不重构 `VERDICT_ORDER` 语义、不扩 dedup max 归并行为；取证库（`flowdroid_adapter`/`flutter/*`）一行不动。镀金不进。
>
> **A7 已验证可行**（2026-09-17 执行）：`cli.py:44` `subparsers = parser.add_subparsers(dest="command", required=True)`，现有 `scan`（:45）+ `scan-flutter`（:83），分发按 `args.command`（:172/174）。加 `ampkit baseline` 第 3 个 subparser + 一条 `if args.command == "baseline":` 分支即与 scan/scan-flutter 完全独立。`compliance` 语义已被占用（`scenario_pack.py:115` `is_compliance`→`domain=="compliance"`、`union_aggregator.py:31-32` `fact` verdict 注释），故一律用 `baseline` 命名，零冲突。**两命令独立作为原则。**

### 2.2 命名约束（避坑）

⚠️ `compliance` 一词在现有代码中**已被占用且含义不同**：

- `scenario_pack.py:115` `is_compliance` → `domain == "compliance"`
- `scenario-pack.json` 中 2 个 dormant 场景（`android.sdk-risk`、`android.privacy-risk`）的 domain 值
- `union_aggregator.py:32` `fact` verdict 注释「compliance fact (not a vulnerability)」

**本功能一律使用 `baseline` 命名**：`ampkit baseline` / `baseline-pack.json` / `ampkit_static/baseline/`。禁止出现 `ampkit_static/compliance/`。

---

## 3. 术语与指标定义

### 3.1 三个必须分开的指标

| 指标 | 定义 | 默安实测 | 本功能定位 |
|---|---|---|---|
| **出表率** | 每项有一行判定（含「未检测」） | 100% | 恒为 100%，**不作指标** |
| **covered 率** | 机器定案项数 / 37 | 12 项抽查 3 错 = 25% 错判率 | **内部规划参考，不进报告** |
| **自动化率** | covered + not_applicable + proxy(中) 的项数 / 37 | — | **内部规划参考，不进报告** |

⚠️ **A8/A9：三个指标均不输出到报告**。报告只列 37 项矩阵 + 五档计数（多少项 covered/未检测/proxy/not_applicable/floor），**不出 % KPI**。covered 率/自动化率/上限仅作内部规划：找最高覆盖方案、判哪些项前置条件满足自动化、哪些项需动态分析。

### 3.2 五档值域（新增，与主功能 6 级 verdict 并行且不互通）

| 档位 | 含义 | 能否输出「安全」 | 能否输出「风险」 |
|---|---|---|---|
| `covered` | 判定依据完整，可定案 | ✅（须满足 absence-witness） | ✅ |
| `未检测` | 取证面部分失败/未闭环，无法定案（absence-witness 不满足） | ❌ | ❌ |
| `proxy` | 动态项的静态代理指标，附 `proxy_strength: strong\|medium\|weak` | ❌ **weak 禁止** | ⚠️ 须标 `proxy_of` |
| `not_applicable` | 检测方法对该技术栈结构性失效 | ❌ | ❌ |
| `floor` | 需运行时 / 服务端 / 账号 / 双机，静态不可定案 | ❌ **禁止** | ❌ |

> **A10 砍 partial**：原 `partial` 档"限定范围后可出安全"与 §6.7 非对称规则（负面需全部面成功）**直接打架**，是默安式"搜了一面没搜到就判安全"的复现。partial 的"面部分失败"状态并入**未检测**档（补 doc 原未立项的洞）。五档 = `{covered, 未检测, proxy, not_applicable, floor}`。partial 名砍。

**新增 `not_applicable` 的必要性（实证）**：3.7.5 编译器堆栈保护对 Flutter 无效——`libapp.so` ELF 符号表仅 5 个符号且全为 `_kDart*Snapshot*`，是 Dart AOT 快照容器而非 C/C++ 编译产物；对照 `libflutter.so` 457 个符号亦无 `stack_chk`。外部背书一致：[MASTG-TEST-0229](https://mas.owasp.org/MASTG-TEST-0229/)「The Flutter framework does not use stack canaries」；[flutter.dev 官方](https://docs.flutter.dev/reference/security-false-positives) 说明 MobSF 因搜 `_chk` 后缀在 Flutter 上误报。默安缺此档位，被迫判「不安全(低)」——**方法错误**。

全仓库当前**不存在** `not_applicable` verdict（仅 `skeleton.py:269` 有一个同名 stage coverage 值），需新增。

### 3.3 十一类判定依据

覆盖率不是靠「加更多规则」提升，而是靠**逐档解锁判定依据**提升。每类有不同的证据强度、工具依赖与 absence-witness 规则。

| 判定依据 | 含义 | 项数 | 具体项 | LLM | FlowDroid |
|---|---|---|---|---|---|
| `presence` | 防护/机制代码存在性（**有命中 = 安全**） | 6 | 3.1.1、3.1.2、3.1.4、3.1.6、3.1.8、3.1.9 | ✗ | ✗ |
| `artifact` | 二进制/文件工件事实 | 7 | 3.1.3、3.1.5、3.3.1、3.5.6、3.7.3、3.7.4、3.7.6 | ✗ | ✗ |
| `config` | manifest / NSC / 资源 XML 配置事实 | 5 | 3.4.3、3.4.6、3.5.4、3.7.1、3.7.2 | ✗ | ✗ |
| `absence` | 保护 API 缺失 + 敏感操作存在 | 1 | 3.2.3 | ✗ | ✗ |
| `pattern` | 危险 API 模式 + 归属 + 死代码 | 3 | 3.3.2、3.5.1、3.5.5 | ✗ | ✗ |
| `taint` | source→sink 机器路径 | 3 | 3.4.1、3.4.2、3.5.7 | ✗ | ✓ |
| `branch` | 分支完备性审查 | 2 | 3.5.2、3.5.3 | ✓ | ✗ |
| `classify` | 语义数据分类 | 1 | 3.2.2 | ✓ | ✗ |
| `structural` | 结构性推理 | 1 | 3.2.1 | ✓ | ✗ |
| `not_applicable` | 方法对该技术栈失效 | 1 | 3.7.5 | ✗ | ✗ |
| `floor` | 需运行时/服务端 | 6 | 3.6.1~3.6.4、3.4.4、3.4.5 | — | — |
| **（无判定依据）** | `proxy(中)`，只出线索不出定案 | **1** | **3.1.7** | ✗ | ✗ |
| | **合计** | **37** | | | |

**三项具有次级判定依据**（主依据计入上表）：3.5.7 `taint` + `pattern`（敏感字段清单：token/password/idcard/phone 等，砍 LLM classify，C2）· 3.7.1 `config`（主）+ `artifact`（次，敏感日志 detector，已合一见 §5.4）· 3.7.4 `artifact` + `pattern`（敏感字段清单，精修「这是否测试数据」）。

> 📌 上表按 **37 项**计数。A12 后 `baseline-pack.json` 存 **37 条记录 = 对外 37 项**（撤 a/b 拆分），记录级 = 对外级：presence 6 · artifact 7 · config 5 · absence 1 · pattern 3 · taint 3 · branch 2 · classify 1 · structural 1 · not_applicable 1 · floor 6 · none 1 = 37（D5：3.4.4/3.4.5 structural→floor）。3.7.1 一条记录含 config（主）+ artifact（次，敏感日志 detector）双依据。

⚠️ **3.1.7 是唯一一项落不进任何判定依据的项**——它是 `proxy(中)`，只出线索。这不是分类漏洞，而是 D9 决策（动态注入检测不进入 presence 类）的直接结果。`baseline-pack.json` 的 schema 必须允许 `判定依据 = null` + `档位 = proxy`，否则 3.1.7 无法表达。

### 3.4 ⚠️ 极性反转（`polarity`，**记录级**）

> ⚠️ **polarity 与 judgment_basis 正交，不可由判定依据推导。**
>
> **A14：polarity 回到记录级**（每条记录一个 polarity）。原"字段级"仅为表达 3.1.2 a/b 相反极性而设；A12 已砍 3.1.2b（并入 3.7.6 / 镀金去），3.1.2 只剩 a（hit_is_safe 单值），**字段级 polarity 无实例，撤**。

本文档初版把两者耦合（写成「`artifact`/`config`/`pattern`/… → `hit_is_risk`」），**这是错的**。反例：3.1.3（DEX 加密程度）与 3.1.5（Native 加固）的判定依据是 `artifact`，但极性是 `hit_is_safe`——**未加壳 / 未混淆 = 风险**。一手证据：findings §4 默安对这两项均判「不安全(高)」，一手验证 ✅ 判对，理由正是「45 MB 正常 DEX，无壳」与「`libapp.so` 确未混淆」。

**正确的经验规则（按章节语义，不按判定依据）：**

| 章节 | 语义 | polarity |
|---|---|---|
| 3.1 逆向工程防护（**除 3.1.7**） | 防护要求 → 有防护 = 安全 | `hit_is_safe` |
| 3.2.2 SQLite 加密 | 防护要求 → 有加密 = 安全 | `hit_is_safe` |
| 3.2.1 内存明文 / 3.2.3 SP 明文 | 缺陷禁止 → 有明文敏感 = 风险 | `hit_is_risk` |
| 3.3 ~ 3.7 | 缺陷禁止 → 有缺陷 = 风险 | `hit_is_risk` |

`polarity: hit_is_safe` 的 **9 条记录**（A13 余：去 3.2.3，3.2.3 = hit_is_risk，与默安 3.2.3"无敏感数据→安全"的缺陷口径一致）：

| 记录 | 项 | 判定依据 | 命中什么算「安全」 |
|---|---|---|---|
| 3.1.1 | 应用完整性自校验 | presence | 自校验代码 / 完整性 SDK |
| **3.1.2** | App 签名自校验 | presence | 签名比对代码 |
| **3.1.3** | DEX 加密程度 | **artifact** | 壳特征 / 加密 DEX |
| 3.1.4 | DEX 反调试 | presence | 反调试代码 |
| **3.1.5** | Native 加固 | **artifact** | 加固 / 混淆 / strip |
| 3.1.6 | Native 反调试 | presence | ptrace / TracerPid |
| 3.1.8 | 模拟器检测 | presence | 模拟器检测代码 |
| 3.1.9 | Root 检测 | presence | root 检测代码 |
| **3.2.2** | SQLite 加密 | classify | SQLCipher / sqflite_sqlcipher |

其余 **21** 条记录为 `hit_is_risk`（**A18**：含 3.7.5——其非 Flutter 分支 covered 须能判 safe/risk，命中 = 存在缺 `__stack_chk_fail` 的未保护 native 库，与 3.2.3 absence 形态同构；Flutter 侧 tier=not_applicable 不出判定，polarity 仅由非 Flutter 分支消费），**7** 条为 `null`（3.1.7 proxy + 3.4.4/3.4.5 floor + 3.6.1~3.6.4 floor；初版 null 清单漏 3.4.4/3.4.5，A18 补）。合计 9 + 21 + 7 = **37**（A12：砍 3.1.2b、3.7.1 a/b 合一，39→37）。

> 📌 **修订历史（两次都在写代码前发现）**：初版写「6 项」→ 推演 schema 时发现漏了 3.2.3（`absence` 同向）→ 改为 7 项 → 填 `baseline-pack.json` 37 条记录时发现还漏了 3.1.3 / 3.1.5 / 3.2.2 → 改为 **9 项**（A13 余再去 3.2.3）。这正是「骨架是验证分类有没有洞的最便宜手段」的实证：三次修正零代码成本。2026-09-17 语义审计（A18）第四次修正：3.7.5 `null`→`hit_is_risk`（非 Flutter covered 分支需极性，D21），null 清单补漏掉的 3.4.4/3.4.5（null 6→7、risk 22→21）——同样在写代码前发现。

后果：

1. `baseline-pack.json` 每条记录必须带 `polarity: hit_is_risk | hit_is_safe | null`，否则判定引擎会把「找到 root 检测代码」渲染成风险，或把「未加壳」渲染成安全。
2. **A14：polarity 记录级**（每条记录一个 polarity）。原字段级仅为 3.1.2 a/b 相反极性而设；A12 砍 3.1.2b（V1-only Janus 风险归 3.7.6、签名方案完整性是镀金去）后，3.1.2 只剩 a（App 自校验，`hit_is_safe` 单值），字段级 polarity 无实例，撤。
3. 假阳性风险从「安全」侧搬到「风险」侧——说「无防护」需要完整搜索范围（§6.2 前置）。这是默安式错误的镜像。
4. **R10 只作用于这 9 条**：字面量清单落后时，`hit_is_safe` 记录会误判「防护缺失 = 风险」。清单 0 命中时降 `未检测` 而非直接判风险（除非 §6.2 前置全满足）。

### 3.5 记录数与对外项数的关系

**A12：pack 存 37 条记录 = 对外 37 项**（撤 D17 的 39/37 拆分）。原拆分两条均砍：

| 原拆分 | 处置 | 理由 |
|---|---|---|
| 3.1.2 → a/b | **砍 b，3.1.2 只留 a（App 自校验）** | 3.1.2b（APK 签名方案）的 V1-only+minSdk≤26 Janus 风险 = 3.7.6 同一条件（§5.3 自述"与 3.7.6 共用 apksigner 输出"），归 3.7.6；"V3 缺失=不完整"是 scanner 镀金，默安 37 项无此项。默安 3.1.2 本身只指 App 自校验 |
| 3.7.1 → a/b | **合一，一条记录挂两 detector** | a=debuggable（config 直读）+ b=敏感日志（artifact grep）极性同向（都 hit_is_risk），拆开纯为不同判定依据 = 探测器实现，非记录级差异 |

无子记录拆分 ⇒ **无记录级聚合规则**。多 detector 项（如 3.7.1）在记录内部按 **§6.7 非对称规则**合成：正面命中（风险）任一 detector 即定案风险；负面（安全）需全部 applicable detector 成功 + 0 命中。覆盖率分母恒为 **37**。

### 3.6 Flutter 上 `presence` 判定可静态检测（A16 纠正）

> **A16 纠正**：原断言"纯 Dart 实现 root/反调试在技术上不成立"**错误**。Dart 可经 `dart:io` 读 `/proc/self/status`、`Process` 调 `su`、`MethodChannel`/FFI 转 native 做 `ptrace`。**root/反调试检测可静态发现**——关键是任何 Flutter App 实现 3.1.x 防护**必然经过可观测瓶颈**，只有三条路且每条都留痕迹：

| 实现路径 | 可观测痕迹 | 取证面 |
|---|---|---|
| pub 插件（`flutter_jailbreak_detection`、`safe_device`、`device_info_plus`、`package_info_plus`） | pub-cache 路径泄漏 → 精确包名+版本；`libapp.so` 字符串池含 `package:` URI | `dart_surface` + `pub_deps` |
| 自建 MethodChannel → Java 处理 | channel 名是 `libapp.so` 字符串字面量；handler 在 smali 里 | `dart_surface` + `smali` |
| 纯原生（.so 内）/ Dart `dart:io` 直读 | ELF 符号 / 字符串 / `/proc`、`su` 路径字面量 | `elf` + `dart_surface` |

⇒ **root/反调试检测可静态发现，不存在「防护藏在不可见的一方 Dart 逻辑里」的盲区**。这与 3.2.x / 3.6.x（业务逻辑，真的只在 `libapp.so` 机器码里）本质不同。

---

## 4. 取证面清单（evidence surfaces）

| 面 ID | 内容 | 工具 | 复用来源 | 期次 |
|---|---|---|---|---|
| `apk_zip` | 枚举 APK 条目：`assets/**`、`res/**`、`lib/<abi>/**`、证书、DEX 计数 | unzip / python zipfile | 新建 | 1 |
| `aapt2` | `dump badging` / `dump xmltree` / `dump resources`（含 NSC 资源 ID → 混淆文件名解析） | aapt2 | 部分复用 `stages/manifest.py`（manifest 属性提取） | 1 |
| `apksigner` | 签名方案 V1/V2/V3 + 证书主体 | apksigner | 新建 | 1 |
| `elf` | ELF 符号表 / 节区 / 动态符号 / strip 状态 / Dart 快照容器判定 | python struct | 新建 | 1 |
| `smali` | 归属包分析（动作2）+ `new-instance` 引用图死代码判定（动作3）+ pattern grep | apktool | 半成品：`report_admission.py`（`THIRD_PARTY_PREFIXES`、`classify_component_ownership`） | 1 |
| `dex` | DEX 魔数校验 + `classes*.dex` 计数 + 加密 blob 识别 + 加壳判定（魔数 `dex\n035\0` vs 加密 blob + apktool 反编译失败双源） | python struct + apktool | 新建 | 1 |
| `dart_surface` | `libapp.so` strings / snapshot flags（`product`/`obfuscate`/`dedup_instructions`）/ pub-cache 路径泄漏 / channel 名 / URL | strings + 正则 | ✅ **只读复用** `flutter/surface_extract.py`、`flutter/flutter_detect.py`（`inspect_snapshot_flags`） | 1 |
| `pub_deps` | 依赖包精确版本 → 镜像拉源码 → grep | HTTP | ✅ **只读复用** `flutter/pub_fetcher.py`（`_PUB_MIRROR_HOSTS` = `pub.cai-inc.com` / `pub.flutter-io.cn` / `pub.dev`；`fetch()` 已实现真实 HTTP） | 1 |
| `jadx_semgrep` | 现有 JADX 源码树 + Semgrep source/sink/guard facts | JADX + Semgrep | ✅ **只读复用** 主功能产物 | 1 |
| `taint` | FlowDroid source→sink 机器路径 | FlowDroid | ✅ **只读复用** `flowdroid_adapter.py` | 2 |
| `semantic` | LLM 窄口：分支完备性审查 + 语义数据分类 | LLM | 新建（禁复用 `agent_auditor` 的 LLM↔LLM 闭环） | 3 |

### 4.1 工具路径解析硬约束（DEC-032）

⚠️ 一手验证的复现命令使用了裸 mac 路径 `~/Library/Android/sdk/build-tools/37.0.0/aapt2`。**禁止照抄。**

按 CLAUDE.md Known Issue #0 / DEC-032，所有新增二进制（aapt2 / apksigner / apktool）必须实现 `find_*()`，解析顺序：

```
*_BIN 环境变量 → 部署树 .tools/<tool> → PATH → mac 开发机 fallback
```

规范样板：`stages/jadx.py::find_jadx()`。

---

## 5. 37 项需求规格

### 5.1 逐项规格表

`pol` = polarity（`R` = hit_is_risk，`S` = hit_is_safe）。取证面 ID 见 §4。

**本表 37 行 = 37 条 pack 记录 = 对外 37 项**（A12：撤 a/b 拆分，见 §3.5）。

| 编号 | 名称 | 检测意图 | 判定依据 | pol | 取证面 | 档位 | 期 |
|---|---|---|---|---|---|---|---|
| 3.1.1 | 应用完整性检测 | App 是否自校验完整性 | presence | S | smali, dex, dart_surface, pub_deps | covered | 1 |
| 3.1.2 | 应用签名校验检测（App 自校验） | App 是否自校验签名 | presence | S | smali, dart_surface, pub_deps | covered | 1 |
| 3.1.3 | DEX 代码加密程度检测 | 是否加壳 / DEX 是否加密 | artifact | **S** | dex, apk_zip | covered | 1 |
| 3.1.4 | DEX 动态调试检测 | App 是否检测 Java 层调试 | presence | S | smali, elf, dart_surface, pub_deps | covered | 1 |
| 3.1.5 | Native 层代码加固检测 | .so 是否加固 / 是否 strip / 是否 Dart 快照容器 | artifact | **S** | elf | covered | 1 |
| 3.1.6 | Native 层动态调试检测 | App 是否检测 Native 层调试 | presence | S | elf, smali | covered | 1 |
| 3.1.7 | 动态注入检测 | 注入防护**有效性**（非存在性） | — | — | smali, elf, dart_surface | **proxy(中)** | 1 |
| 3.1.8 | 模拟器检测 | App 是否检测模拟器环境 | presence | S | smali, dex, dart_surface, pub_deps | covered | 1 |
| 3.1.9 | Root 环境检测 | App 是否检测 root 环境 | presence | S | smali, dex, dart_surface, pub_deps | covered | 1 |
| 3.2.1 | 内存明文存储敏感信息 | 敏感数据是否明文驻留内存 | structural | R | dart_surface, smali | covered\* | 4 |
| 3.2.2 | SQLite 数据库文件存储敏感信息 | DB 是否加密 | classify | **S** | smali, pub_deps, jadx_semgrep | covered | 3 |
| 3.2.3 | Shared Preference 明文存储 | SP 是否用加密存储 | absence | R | jadx_semgrep, smali, pub_deps | covered | 1 |
| 3.3.1 | 密钥硬编码 | 加密密钥硬编码（crypto，JR/T §5.4 窄口径）；明文凭据另入漏洞清单第②章 | artifact | R | **五面**：dex+smali, apk_zip, aapt2, dart_surface, pub_deps | covered | 1 |
| 3.3.2 | 未合理配置加密算法 | 弱算法 / ECB / 硬编码 IV / 弱 KDF | pattern | R | jadx_semgrep, smali（归属+死代码） | covered | 1 |
| 3.4.1 | 导出 Provider 目录遍历 | `openFile()` 路径未校验 | taint | R | jadx_semgrep, aapt2, taint | covered | 2 |
| 3.4.2 | 导出 Provider SQL 注入 | selection/projection/sortOrder 注入 | taint | R | jadx_semgrep, aapt2, taint | covered | 2 |
| 3.4.3 | 导出 Provider 数据泄露 | exported 且无 permission 保护 | config | R | aapt2 | covered | 1 |
| 3.4.4 | 导出 Activity 拒绝服务 | 崩溃输入 / 异常路径（需 drozer 运行时） | — | — | aapt2（仅线索） | **floor** | — |
| 3.4.5 | 导出 Service 拒绝服务 | 同上 | — | — | aapt2（仅线索） | **floor** | — |
| 3.4.6 | 动态注册全局 BroadcastReceiver | `registerReceiver` 是否导出且无 permission | config | R | smali, jadx_semgrep | covered | 1 |
| 3.5.1 | ALLOW_ALL_HOSTNAME_VERIFIER | 忽略 SSL 域名验证 | pattern | R | jadx_semgrep | covered | 1 |
| 3.5.2 | 自定义 HostnameVerifier 绕过 | `verify()` 所有分支是否返回 true | branch | R | jadx_semgrep, semantic | covered | 3 |
| 3.5.3 | X509TrustManager 未校验证书链 | `checkServerTrusted` 是否真校验 | branch | R | jadx_semgrep, semantic | covered | 3 |
| 3.5.4 | 使用不安全 HTTP 协议通信 | 明文流量是否被允许且实配 | config | R | aapt2（NSC 资源 ID 解析）, apk_zip, dart_surface | covered | 1 |
| 3.5.5 | WebClient 忽略 SSL 证书校验异常 | `onReceivedSslError` 是否 proceed | pattern | R | jadx_semgrep, smali（死代码） | covered | 1 |
| 3.5.6 | 证书明文存储 | 证书 / 私钥是否随包分发 | artifact | R | apk_zip（扩展名全集 + python 私钥段检查） | covered | 1 |
| 3.5.7 | 敏感数据明文传输 | 敏感数据是否经明文信道 | taint + pattern | R | jadx_semgrep, aapt2, taint, pub_deps | covered | 2 |
| 3.6.1 | 未设置合理登录设备绑定机制 | 设备绑定策略 | — | — | dart_surface（仅线索） | **floor** | — |
| 3.6.2 | 认证失败后未及时清除本地数据 | 认证状态机 | — | — | — | **floor** | — |
| 3.6.3 | 认证失败后未锁定账户 | 锁定策略（多在服务端） | — | — | — | **floor** | — |
| 3.6.4 | 未合理设置会话过期策略 | token 时效（服务端决定） | — | — | dart_surface, smali（仅线索） | **floor** | — |
| 3.7.1 | 调试标记未关闭 + 敏感日志泄露 | `android:debuggable` 是否关闭（config）+ `print()`/`Log.x` 是否输出敏感值（artifact） | config + artifact | R | aapt2, pub_deps, jadx_semgrep, dart_surface | covered | 1 |
| 3.7.2 | 备份开关未关闭 | `allowBackup` | config | R | aapt2 | covered | 1 |
| 3.7.3 | URL 硬编码 | 端点是否硬编码 | artifact | R | 五面枚举 | covered | 1 |
| 3.7.4 | 测试信息泄露 | 测试/mock/内网信息是否入生产包 | artifact + pattern | R | apk_zip, dart_surface, pub_deps, aapt2 | covered | 1 |
| 3.7.5 | 未使用编译器堆栈保护技术 | stack canary | not_applicable | R（仅非 Flutter 分支，A18/D21） | elf（Flutter→`_kDart*`不适用；非 Flutter→`__stack_chk_fail` covered，C3 期1 实现） | **不适用**（Flutter）/ covered（非 Flutter） | 1 |
| 3.7.6 | Janus 漏洞检测 | 签名方案是否受 CVE-2017-13156 影响 | artifact | R | apksigner | covered | 1 |

\* `structural` 档：判定成立但爆炸半径需人工确认，**须独立标签，不计入对外 covered 率**（见 R3）。

### 5.2 3.1.x 存在性口径（已定案）

**3.1.1 / 3.1.2 / 3.1.4 / 3.1.6 / 3.1.8 / 3.1.9 的判定目标是「防护代码存在性」，不是「防护有效性」。**

理由：基线条目名为「XX 检测」，语义指 App 有没有做这个检测；默安采用有效性口径（真机重打包 / jdb attach / gdbserver / frida-trace / 模拟器 / root 机），因此把这 6 项归为需真机。存在性口径下这 6 项纯静态可定案，**6 项零成本零风险**（C5：删 pp 表述）。

**3.1.7 例外（已定案）**：动态注入检测**不进入** presence 类，保持 `proxy(中)`——只出线索，不出「安全/风险」定案。代价 −1 项（C5：删 pp）。

⚠️ **报告措辞硬约束**：3.1.7 那一行必须显式写明「本项判定目标为防护**有效性**，静态不可定案」，否则读者会拿它与相邻 6 项的存在性口径对比，误读为能力缺陷。

### 5.3 各项存在性判据（命中任一即「安全」）

| 项 | 判据 |
|---|---|
| 3.1.1 | `getPackageInfo(GET_SIGNATURES \| GET_SIGNING_CERTIFICATES)` · 对 `ApplicationInfo.sourceDir` 做 `MessageDigest` · `classes*.dex` CRC 自校验 · 完整性 SDK 类名（腾讯乐固 / 梆梆 / 爱加密 / 娜迦 / 360）· Flutter 侧 `package_info_plus` + 自校验 channel |
| **3.1.2** | 上述签名分支 + `Signature.toByteArray()` 比对 · 硬编码签名摘要常量 · `getPackageInfo(GET_SIGNATURES)`。语义 = 「App 有无自校验」，presence，`hit_is_safe`。⚠️ APK 签名方案（V1/V2/V3、Janus）归 3.7.6，不在此项——A12 砍 3.1.2b，避免与 3.7.6 重复 |
| 3.1.4 | `Debug.isDebuggerConnected()` · `Debug.waitingForDebugger()` · 读 `/proc/self/status` 的 `TracerPid` · native `ptrace(PTRACE_TRACEME)` 自占。⚠️ `android:debuggable` 是 config 事实，归 3.7.1（debuggable detector），**不是**防护存在性 |
| 3.1.6 | ELF 符号/字符串：`ptrace` · `TracerPid` · `/proc/self/status` · `/proc/self/mem` · `sysctl kern.` · `fork()`+`PTRACE_TRACEME` · `inotify` 自监控 |
| 3.1.8 | `Build.FINGERPRINT/MODEL/MANUFACTURER/BRAND/DEVICE/PRODUCT/HARDWARE` 比对 · `Build.TAGS` = `test-keys` · 模拟器专有路径（`/dev/qemu_pipe`、`/system/lib/libc_malloc_debug_qemu.so`、`init.goldfish.rc`、`/dev/socket/genyd`）· 传感器数量/号段 · Flutter 侧 `device_info_plus` + 检测插件 |
| 3.1.9 | `su` 路径枚举（`/system/bin/su`、`/system/xbin/su`、`/sbin/su` 等 20+）· `Runtime.exec("su")` / `which su` · 管理 APK 包名（`com.noshufou.android.su`、`eu.chainfire.supersu`、`com.topjohnwu.magisk`、`com.koushikdutta.superuser`）· Magisk/zygisk 特征 · `ro.debuggable`/`ro.secure` 属性读 · busybox · Flutter 侧 `flutter_jailbreak_detection` / `flutter_root_detector` / `safe_device` |
| 3.1.7（仅线索） | frida：端口 27042/27043 · `frida-agent`/`frida-gadget`/`gum-js-loop` · 扫 `/proc/self/maps` · `frida-server` 进程名｜xposed：`de.robv.android.xposed` · `XposedBridge`｜substrate：`com.saurik.substrate`｜riru/zygisk 特征 · ELF `dlopen` 守卫 |

### 5.4 3.7.1 合一（A12：撤 a/b 拆分，一条记录挂两 detector）

一手验证发现默安此项**名实错位**：项名指向 `android:debuggable`，实测方法却是 logcat。A12 将其合为一条记录、两个 detector：

| detector | 内容 | 判定依据 | polarity | 强度 |
|---|---|---|---|---|
| config | `android:debuggable` 是否关闭 | config | R | 强，manifest 直读 |
| artifact | 敏感日志泄露（`print()` / `Log.x` 含 token 等） | artifact | R | 强，须含 `pub_deps` 面 |

两 detector 极性同向（都 hit_is_risk），记录内按 §6.7 非对称合成：任一命中（debuggable=true 或 print 含敏感）即风险。实证：`flutter_official_webview-2.8.7/lib/channels/gpc/gpc_get_login_info.dart:44,59` 用 `print('🚀🚀🚀🚀🚀🚀$data')` 打印含 `access_token` 的完整响应。**默安判「安全」，理由是「未查看到调试日志」——它跑的是 logcat，没有读依赖源码。**

### 5.5 3.1.1 / 3.1.2 的语义拆分（**已关闭**，D18）

基线原意是「App 有无自校验」（静态可判），用户清单表述为「重打包装机 / 重签名」（需真机做重打包实验）。

**决策：只做存在性，不预留「重打包抵抗性」floor 子项。** 记录数固定 37。若甲方后续要求重打包实验，再新增 `3.1.1b` / `3.1.2c` 两条 `floor` 记录（分母随之变化，需重新出 DEC）。

### 5.6 填骨架时暴露的五个洞（全部已修，零代码成本）

`baseline-pack.json` 37 条记录填完后做了机器校验（记录数 / 对外项数 / 档位 / 期次 / 判定依据 / 极性 / 必备字段 / 取证面引用 / witness 引用 / degradation 引用 / 聚合后档位无 MIXED），暴露出五个需求文档层面的洞：

| # | 洞 | 修正 |
|---|---|---|
| ① | 3.1.7 落不进任何判定依据 | schema 允许 `judgment_basis: "none"` + `polarity: null` + `tier: "proxy"`（D9 的直接结果，非分类漏洞） |
| ② | **polarity 与 judgment_basis 正交**，§3.4 初版把两者耦合是错的 | 3.1.3 / 3.1.5 依据是 `artifact` 但极性是 `hit_is_safe`（未加壳/未混淆 = 风险）。§3.4 改为按**章节语义**判定极性 |
| ③ | **`hit_is_safe` 是 9 条不是 6/7/10 条** | 补 3.1.3、3.1.5、3.2.2；A13 余再去 3.2.3（= hit_is_risk，默安缺陷口径）。修订过程 6 → 7 → 10 → 9，四次都在写代码前 |
| ④ | 3.1.2 原两字段极性相反 | A14 撤字段级 polarity：3.1.2b 砍（V1-only Janus 归 3.7.6、完整性镀金去），3.1.2 只剩 a（`hit_is_safe` 单值），字段级无实例 |
| ⑤ | 初版 witness 只有四前置（W1~W4），无法表达 3.5.4 与 3.5.6 的前置 | 新增 `W5_nsc_resolved`（资源 ID 解析，防 R2）与 `W6_scope_enumerated`（范围完整枚举，防默安 3.5.6 式假阴性） |

校验结果：**37 记录 / 37 对外项**（A12 撤 a/b 拆分）/ 无拆分映射 / 档位 covered 29（含 1 structural·不计对外 covered）/ **对外 covered 28**（去 3.4.4/3.4.5 转 floor + 1 structural，D5）·未检测 0·proxy 1·floor 6·not_applicable 1 / 期1 = 24 记录 → 24 对外项 → 22 covered（去 proxy 3.1.7 + not_applicable 3.7.5）/ 聚合后无 MIXED 档位 / 无非法交叉引用 / **14 条记录含 15 条真值**（2026-09-17 语义修订 A17：真值 = findings 裸观察 × A1 scope × §6.6 归属 × §6.7 合成；账本固化于 pack `counts.ground_truth_ledger`——11 verdict + 1 open + 2 negative_assertion + 1 methodology_reference。初版真值计数（16 记录/17 条）为修订前快照，其 3.3.1/3.3.2/3.5.5/3.7.1 四条真值与 3.5.6 定档、`moan_error_rate` 58% 口径均已按决策重写）。

---

## 6. 判定规则通则

### 6.1 absence-witness 制（授予「安全」的前置条件）

任何「安全」结论必须同时满足三条，且报告必须**打印搜索范围**：

1. 解析成功（相关取证面未降级）
2. 搜索范围完整（枚举了全部 ABI / 全部资源扩展名 / 全部层）
3. 0 命中

**实证依据**：默安 3.5.6 判「安全」，证据写「搜索 crt，不存在」——搜索范围不完整（只搜 `.crt`）。但一手闭环（openssl）：`assets/ag_sdk_cbg_root.cer` 是华为 CBG 自签根 CA、`CA:TRUE`、**公钥无私钥**，随包分发是 pinning 正常做法 ⇒ 此文件 safe。**缺搜索范围 = 真问题（absence-witness 拦），但 .cer 本身不是风险**——需区分公钥证书 vs 私钥材料。

证书扩展名**全集**（动作 5）——A5.6 闭环后**分两类**，scanner 命中后必须 python 解析（PEM 头 / `PRIVATE KEY` 段检查），**不得按扩展名字面量判**（C4：砍 openssl 依赖，apk_zip 面内 python 完成）：

- **公钥证书**（`.cer`/`.crt`/`.der`/`.pem` 不含 `PRIVATE KEY`）：pinning 信任锚 / SDK 根 CA，随包分发正常，**不是风险**（命中只记 artifact，不触发风险结论）
- **私钥材料**（`.p12`/`.pfx`/`.key`/`.jks`，或 `.pem` 含 `-----BEGIN PRIVATE KEY-----`/`RSA PRIVATE KEY`）：**风险**（私钥泄露可冒充服务器/签名）

### 6.2 `hit_is_safe` 九条记录的反向 absence-witness（授予「风险（防护缺失）」的前置条件）

因极性反转，这 **9 条记录**（3.1.1、3.1.2、3.1.3、3.1.4、3.1.5、3.1.6、3.1.8、3.1.9、3.2.2）判「风险」需前置**全部**满足，任一不满足 → `未检测 + 原因`，**禁止输出「风险」**（A13 余：3.2.3 = hit_is_risk，不在此集——其风险方向是正面命中，任一面即定案）：

| ID | 前置 | 检测方式 |
|---|---|---|
| `W1_dex_unpacked` | DEX 面：apktool 反编译成功 **且未加固** | 3.1.3 判定结果 |
| `W2_dart_unobfuscated` | Dart 面：`obfuscate` flag = false | `flutter_detect.inspect_snapshot_flags()` |
| `W3_all_abi_parsed` | Native 面：全部 ABI 的 `.so` 均解析成功 | `elf` 面状态 |
| `W4_deps_reachable` | 依赖面：pub-cache 泄漏已提取 **且**镜像可达 | `PubFetcher.errors` |
| `W5_nsc_resolved` | NSC 经**资源 ID** 解析成功（非按固定文件名查找）。AndResGuard 会把 `networkSecurityConfig` 指向随机名 `res/*.xml`；按固定名找不到 ≠ 不存在 | `aapt2 dump resources` → `dump xmltree --file <resolved>` |
| `W6_scope_enumerated` | 搜索范围完整枚举：全部 ABI / 全部资源扩展名 / 全部层（DEX+smali+assets+res+native+dart+deps） | 各面 `surface_result` 汇总 |

W5、W6 是填 `baseline-pack.json` 骨架时补的——初版只有 W1~W4，无法表达 3.5.4（NSC 资源名混淆，R2）与 3.5.6（证书扩展名全集）的前置。

> **D2：W1–W6 不一刀切。** 每条 hit_is_safe 记录在 pack 声明适用 witness 子集（如 3.2.2 SQLite 加密不需 `W1_dex_unpacked`/`W5_nsc_resolved`；3.1.3/3.1.5 artifact 不需 `W5`）。一刀切会过宽 → 假未检测（3.2.2 因 NSC 未解析而判未检测 = 荒谬）。

**§6.1 的三条「安全」前置 = `W6_scope_enumerated` + 相关面全 `success` + 0 命中。**

### 6.3 退化路径（必须声明覆盖缺口，禁止静默降级）

| 条件 | 检出方式 | 退化项 | 处理 |
|---|---|---|---|
| Dart 混淆开启（`obfuscate`） | `inspect_snapshot_flags()` | 3.3.1 Dart 面、3.7.1（敏感日志 detector）、pub 路径泄漏、全部 presence 项的 Dart 面 | 相关项 → `未检测`，附原因 |
| 加了壳（3.1.3 判有壳） | DEX 魔数（`dex\n035\0` vs 加密 blob）+ apktool 反编译失败 | 全部 DEX 面：3.3.2、3.4.x、3.5.1-3、3.5.5、3.7.1、presence 六项的 smali 面 | 相关项 → `未检测` |
| 非 Flutter APK | `detect_flutter()` | `dart_surface` / `pub_deps` 面消失；**3.7.5 从「不适用」变 covered**（elf 面查 `__stack_chk_fail`，C3/D3 期1 实现，无新工具） | 条件启用取证面 |
| pub 镜像不可达 | `PubFetcher.errors` | 私有依赖源码丢失 → 3.7.1（敏感日志 detector）降 `未检测`。**开源依赖仍可从 `pub.dev` 拉**（`_PUB_MIRROR_HOSTS` 已含 fallback） | 记录 errors 到报告 |
| 资源名被混淆（AndResGuard） | `aapt2 dump resources` 解析资源 ID | 3.5.4 NSC、3.7.2 等 config 项 | **必须经资源 ID 解析**，未按固定文件名找到 ≠ 不存在（见 R2） |

### 6.4 `floor` 项的输出规则

3.6.1~3.6.4 **禁止输出「安全」**。必须输出 `未检测 + 原因`，原因须具体到「需服务端策略 / 需账号 / 需第二台设备 / 需运行时内存」。

反面案例：默安 3.6.2 判「安全」，证据写「数据加密故无法判断」——这是把「我无法判断」写成了「安全」。

### 6.5 `structural` 档的独立标签

3.2.1 的判定成立但爆炸半径需人工确认，必须：

- 独立标签「结构性成立，爆炸半径需人工确认」
- **不计入对外 covered 计数**
- 3.2.1 在 Flutter 上是结构性必然（Dart `String` 不可变、GC 回收、无法清零 → token 必然明文驻留堆），会在**每个** Flutter APK 上命中

> **D5**：原 3.4.4 / 3.4.5（导出 Activity/Service 拒绝服务）曾列 structural，但"未见 null 检查的推理"静态确认不了崩溃、需 drozer 运行时 → 改 `floor`（见 §5.1）。structural 档只剩 3.2.1。

### 6.6 第三方归属规则（与主功能相反）

主功能 `report_admission.py` 的 ownership 门把第三方 SDK 命中**排除出报告**。合规基准**必须相反**：

- 3.3.2 弱算法：默安假阳性的成因正是「DES 命中 24 处全在三方 SDK（`com/netease` 9、`com/google` 5、`com/icinfo` 4、`com/baidu` 2…），一方 `cn/gov/zcy` 0 命中」却判「不安全(中)」
- 合规矩阵需要的是**归属标注**，不是**归属过滤**：报「不安全，归属三方 SDK，整改责任在 SDK 供应商 / 需升级依赖」

⇒ **合规矩阵豁免 `report_admission.py` 的 severity 门与 ownership 门**（详见 §7.3）。

### 6.7 ⭐ 取证面的非对称规则（已定案，D16）

> **负面结论需要全部取证面成功；正面命中只需一面。**

多项取证面（如 3.3.1 有五面）时，「一面失败」的后果**取决于要出的是哪个方向的结论**：

| 结论方向 | 需要多少取证面 | 理由 |
|---|---|---|
| **判「风险」**（正向命中，`hit_is_risk` 项命中 / `hit_is_safe` 项未命中） | **任一面命中即定案** | `assets/appBuildConfig_android.json` 里躺着一组明文 appSecret，这个事实**不会因为 Dart 面解析失败而变得不确定**。再多的面成功不加强它，再多的面失败不削弱它 |
| **判「安全」**（负向结论） | **全部 applicable 面 success + 0 命中** | 这才是 absence-witness（§6.1），也是默安 3.5.6（只搜 `.crt` 漏 `.cer`）翻车的地方 |
| **`hit_is_safe` 项判「安全」**（命中防护代码） | **任一面命中即定案** | 镜像同上 |
| **`hit_is_safe` 项判「风险（防护缺失）」** | **§6.2 前置全满足** | 镜像同上 |

统一表述：**任何负面结论（「安全」或「防护缺失」）都需要全部 applicable 取证面成功；任何正面命中只需一面。**

#### 为什么不能采用「全部必需，一面失败整项未检测」

该规则（曾考虑，已否决）会在两个常见场景下产生**正向命中的假阴性**：

| 场景 | 失败的面 | 期1 covered 从 22 掉到 |
|---|---|---|
| Dart 混淆开启的 Flutter APK | `dart_surface` | **12/37 = 32.4%** |
| 离线跑 / pub 镜像不可达 | `pub_deps` | **12/37 = 32.4%** |
| 两者同时 | 两面 | **11/37 = 29.7%** |

更致命的是：V1（`assets` 明文 appSecret）在 `docs/findings/2026-09-15-...md` 中被标注为「**本次唯一无前置条件成立的发现：解包即得，不需要可达性分析、不需要攻击者控制输入、不需要 root/adb/MITM**」，其取证面是 `apk_zip`，**完全不依赖 Dart 面**。在「全部必需」规则下，一个开了混淆的 Flutter APK 会让 3.3.1 整项判「未检测」，把这 10+ 组明文凭据吞掉。

这是**假阴性**，只是比默安那种更响：默安是搜了一面没搜到就判「安全」；「全部必需」是搜到了、证据在手、却因为另一面失败而不许报。

### 6.8 取证面三态（配合 §6.7，必须实现）

取证面结果**不能是布尔**。三态：

```
surface_result: success | failed | not_applicable
```

「全部 applicable 面成功」的实际含义 = **全部 `not_applicable` 之外的面都是 `success`**。

**必要性**：非 Flutter APK 上 `dart_surface` / `pub_deps` 是 `not_applicable`，不是 `failed`。若不区分，每个非 Flutter APK 的所有项都会判「未检测」——直接违反 C5（通用合规层，非 Flutter APK 同样可出 37 项报告）。

`not_applicable` 的判定来源：`flutter/flutter_detect.detect_flutter()` 返回 `is_flutter=False` / `is_aot=False`。

报告须逐面列出三态，例如：

```
3.5.4 不安全 HTTP → 风险（加固）
  取证面: aapt2=success(NSC cleartextTrafficPermitted=true 命中) · apk_zip=success(.sunmaoHost=http:// 命中) · dart_surface=failed(obfuscate=true)
  结论依据: 正面命中，任一面成立即定案（§6.7）
  未覆盖面: dart_surface 混淆 → Dart 侧 http 端点可能漏检（已声明缺口，不影响本结论）
```

---

## 7. 架构需求

### 7.1 入口与产物

```
ampkit scan <apk>        → 漏洞报告（不动。is_security 过滤保持，D1 现状）
ampkit baseline <apk>    → 37 项合规基准报告（新增，独立入口/pack/值域/报告）
                         ↘ 只读复用：flowdroid_adapter（期2）
                                    flutter/pub_fetcher · surface_extract · flutter_detect（期1）
                                    jadx_semgrep 面 = scan 的 JADX 源码树 + Semgrep facts（期1）
                           不改它们一行
```

> **E1 依赖链**：`jadx_semgrep` 面只读复用主功能 `ampkit scan` 的 JADX 产物 + Semgrep facts。baseline **不自跑 jadx/semgrep**（最小可执行，A6）。须明确：baseline 调用前 scan 已产出 jadx 树，或 baseline 复用 scan 的缓存目录。若 scan 未跑、缓存缺失 → jadx_semgrep 面为 `failed`，相关项按 §6.7 非对称降级（R12）。

### 7.2 新增文件

| 路径 | 内容 |
|---|---|
| `baseline-pack.json` | ✅ **已建骨架**（37 条记录 = 对外 37 项，A12 撤 a/b；G1 已 regen 对齐）。含全局枚举 `verdict_scale`(五档 covered/未检测/proxy/not_applicable/floor) · `judgment_bases` · `polarities` · `surface_result_states` · `surface_conclusion_rule` · `evidence_surfaces`(11 面，B3 砍 apkid) · `witness_prereqs`(W1~W6，D2 按记录裁剪) · `degradations`(G1~G5) · `report_contract`，逐条 `编号/名称/意图/判定依据/polarity/evidence_surfaces/witness 前置/退化/档位/期次/detectors 字面量清单/report/ground_truth/moan_reference`，外加 `ground_truth_fixture`（含 5 条负向断言）· `open_items`(O2~O6) · `holes_found_while_filling_skeleton`。**留空**：`report.*` 文案标 `TODO(期N)`（整改建议须与判定结果联动，见 D8/B8） |
| `ampkit_static/baseline/pack.py` | 加载器（照 `scenario_pack.py`） |
| `ampkit_static/baseline/matrix.py` | 37 项 → 五档判定 + absence-witness 校验 + polarity 处理 |
| `ampkit_static/baseline/report.py` | 合规矩阵报告（Markdown + HTML + JSON + SARIF） |
| `ampkit_static/baseline/surfaces/apk_zip.py` | 条目枚举 + 证书扩展名全集 + assets 凭据枚举（动作1） |
| `.../surfaces/aapt2_nsc.py` | NSC 资源 ID 解析（动作4，处理资源名混淆） |
| `.../surfaces/dex_pack.py` | DEX 魔数 + `classes*.dex` 计数 + 壳特征（动作1 变体） |
| `.../surfaces/elf.py` | ELF 符号表解析（动作7）+ Dart 快照容器判定 + `stack_chk` |
| `.../surfaces/smali_ownership.py` | 归属包分析（动作2，复用 `report_admission.THIRD_PARTY_PREFIXES`）+ `new-instance` 引用图死代码判定（动作3） |
| `.../surfaces/dart_surface.py` | 薄封装，只读调用 `flutter/surface_extract` + `flutter/flutter_detect` |
| `.../surfaces/pub_deps.py` | 薄封装，只读调用 `flutter/pub_fetcher`；grep `print(` / `log` 含敏感变量（动作6） |
| `.../surfaces/regex_eval.py` | 白名单正则求值：解码 → 括号平衡检查 → 攻击者域名 + 合法主域实测（动作8） |
| `.../surfaces/taint.py`（期2） | 只读调用 `flowdroid_adapter` |
| `.../surfaces/semantic.py`（期3） | LLM 窄口：分支完备性 + 数据分类 |
| `.../find_tools.py` | `find_aapt2()` / `find_apksigner()` / `find_apktool()`，照 `stages/jadx.py::find_jadx()` 模式（DEC-032） |

### 7.3 需改动的既有文件

| 文件 | 改动 | 必要性 |
|---|---|---|
| `ampkit_static/cli.py` | 新增 `baseline` 子命令（照 `scan-flutter` 子命令模式：`subparsers.add_parser` + `args.command` 分发） | 必须 |
| `ampkit_static/evidence_chain.py` · `union_aggregator.py` | 新增 `not_applicable`；⚠️ `VERDICT_ORDER` 是有序列表（index = 严重度），`union_aggregator` 用它做 dedup 取 max → `not_applicable` 必须与 `inconclusive` 同级标为 **special，不参与 max 归并**。A6：只加档位，不重构 `VERDICT_ORDER` 语义、不扩 dedup 行为 | 必须（见 R3） |
| `ampkit_static/report_admission.py` | 新增 `not_applicable` 中文标签；显式声明 severity / ownership 门**只管漏洞清单章节**，不管合规矩阵 | 必须（见 §6.6） |
| `decision_log.md` | 追加 **DEC-034** | 必须（见 §12） |

**不改动**：`pipeline.py`（`is_security` 过滤保持）· `scenario-pack.json` · `flowdroid_adapter.py` · `flutter/*` · `full_validation.py`。

### 7.4 与既有资产的关系

| 既有件 | 状态 | 本功能如何用 |
|---|---|---|
| `fact` verdict（「合规事实，非漏洞」） | **全链路已铺但从未被产出**：`union_aggregator.py:32`、`evidence_chain.py:37`、`SCHEMA_VERSIONS["fact"]="fact/v1"`（`pipeline.py:42`/`skeleton.py:44`/`infra.py:23`）、`report_admission.py:57,103`、`report_fields.py:634,677` | 合规矩阵的 config / artifact / presence 类结论天然就是 `fact`。**这是现成的、空转的落点** |
| `static_absence` 证据级 | 已实现：`full_validation.py:322` 产出、`evidence_chain.py:445,681,853,956`、`union_aggregator.py:169`、`report_admission.py:128`「未发现」、`pipeline.py:664` 映射 confidence=low | **absence-witness 制（§6.1）的现成底座**，无需新造证据级 |
| 3 个 dormant 场景（`android.sdk-risk`、`android.privacy-risk`、`android.runtime-protection`） | 被 `pipeline.py:1509` 的 `is_security` 过滤排除，当前不跑不进报告 | **不反转排除**（C4）。baseline 自行按 37 项实现判定，不经 scenario-pack。`android.runtime-protection` 的 pattern 可作 3.1.x 判据的参考，但不复用其场景配置 |
| `09_coverage_taxonomy.md` 70 项 + `full_validation.py` | 运行中，强制每项出结果 | **70 项不是 37 项的超集**（`10_goal_scope_taint_llm.md` §2 已明确）。两套主键并存，37 项为对外唯一主键 |
| `flutter/` 子系统（2222 行 / 10 模块） | 独立 `scan-flutter` 子命令 | 保持独立。baseline 只读复用其取证层，**不复用 `agent_auditor` 的 LLM↔LLM 闭环**（违反 DEC-021/027） |

---

## 8. 报告契约

### 8.1 每项必填字段（源自 `覆盖范围.md` §5）

1. 检测项编号 2. 检测项名称 3. 风险等级 4. 检测结果 5. 检测描述 6. 检测依据 7. 影响说明 8. 整改建议 9. Evidence refs 10. 工具输出摘要 11. 未检测或无法确定原因

### 8.1.1 渲染口径（2.1.7 模板轮）

报告呈现采用漏洞轨报告模板形态（逐项 finding 块 + HTML 全模板：封面/总览/清单表/详情卡），**契约字段与双章节结构不变**。附加渲染口径：

- **危险等级（呈现位）**：值域 {安全 / 不安全 / 未判定}，是 `检测结果` 的**呈现别名**（单一映射：风险→不安全、安全→安全、无法确定/未检测/不适用→未判定）——无独立数据源，不得反向影响裁决；与 §8.1 字段 3 `风险等级`（pack 值，期1 为 TODO 占位）并存，二者数据来源不同。
- **无 CVSS、无动态段**：漏洞轨模板的 CVSS 评分位与证据动态小节（代码片段/Source→Sink 数据流/API 追踪/运行时截图）不引入合规轨——期1 无对应数据源。
- **工具链版本-only**：报告头与逐行 `工具输出摘要` 只渲染工具版本（AD-10：路径不出报告；matrix.json 仍含 `{path, version}` 作工具漂移取证）。

### 8.2 本功能新增必填字段

| 字段 | 说明 |
|---|---|
| `档位` | `covered / 未检测 / proxy / not_applicable / floor`（A10：partial 砍，并入未检测） |
| `判定依据` | §3.3 十一类之一 |
| `polarity` | `hit_is_risk / hit_is_safe` |
| `evidence_surfaces_used` | 逐面**三态**：`{surface_id: success \| failed \| not_applicable}`（§6.8），不可用布尔 |
| `conclusion_direction` | 本结论是正面命中还是负面结论，以及据此适用 §6.7 的哪一侧规则 |
| `absence_witness` | 若结论为「安全」或「无防护」，必须打印搜索范围（ABI / 扩展名全集 / 层 / 依赖数） |
| `proxy_of` + `proxy_strength` | 仅 proxy 档；`weak` 禁止产生「安全」 |
| `degradation` | 命中的退化条件（§6.3）及其影响的取证面 |
| `ownership` | 一方 / 三方 SDK（附包前缀）/ 未知 —— **标注而非过滤** |
| `method_variant` | 若检测方法对技术栈做了适配（如 3.7.5 判「不适用」），须写明原方法、失效原因、外部依据 |

### 8.3 报告结构：一份两章节

| 章节 | 内容 | 受 admission gate 约束 |
|---|---|---|
| ① 37 项合规矩阵 | 每项必有一行，五档分开计数 | ❌ **豁免** severity 门与 ownership 门 |
| ② 漏洞清单 | 可执行漏洞，含整改建议 | ✅ 受约束（高/中/低危 + 强证据） |

同一份证据在两个章节有不同的呈现规则。若矩阵也受 ownership 门约束，会出现「3.3.2 判安全，因为 DES 命中全被归属门过滤掉了」这种沉默错误。

### 8.4 覆盖率呈现规则（防 R7；A8/A9 定：不进报告作 KPI）

- 报告**不输出 covered 率 % KPI**（内部规划参考，见 §3.1）
- 报告输出**五档计数**：`covered N｜未检测 N｜proxy N（各附 strength）｜not_applicable N｜floor N`，分母恒为 37
- `proxy` 单列并强制显示 `proxy_strength`；`structural` 档独立标签不计入 covered 计数
- 同列分母与地板项：`covered 22｜仍需人工 7（3.1.7 proxy + 3.6.1~3.6.4 + 3.4.4/3.4.5 floor）`（**只计数，不算 %**）
- 禁止用 `covered + proxy` 冒充 covered 计数

---

## 9. 覆盖率阶梯与验收口径

### 9.1 阶梯（37 项为分母；A8/A9：内部规划参考，不进报告作 KPI）

| 期 | 解锁的判定依据 | 新增项 | 累计 covered（项数） | 规划用途 |
|---|---|---|---|---|
| **1** | presence + artifact + config + absence + pattern | 22 | 22 | 定期 1 方案覆盖哪些项 |
| **2** | + taint（3.4.1、3.4.2、3.5.7） | 3 | 25 | 定期 2 补污点 |
| **3** | + branch + classify（3.5.2、3.5.3、3.2.2） | 3 | 28 | 定期 3 补 LLM 窄口 |
| **4** | + structural（3.2.1）※不计入对外 covered | 1 | 29（内部值） | 可选 |
| — | not_applicable（3.7.5） | 1 | 机器可定案 30（covered 29 含 1 structural + not_applicable 1） | — |
| — | proxy(中) 3.1.7 + floor 3.6.1~3.6.4 + 3.4.4/3.4.5 | 0 | — | 实质判定 31（机器可定案 30 + proxy 1） |

> ⚠️ 本表**仅作内部规划**（定分期方案覆盖哪些项、判哪些前置满足自动化、哪些需动态分析）。**不进报告、不作对外承诺 %**。报告只输出五档计数（§8.4）。仍需人工 7 项（3.1.7 proxy + 3.6.1~3.6.4 + 3.4.4/3.4.5 floor，D5）。

### 9.2 与默安人工基线的对比

| | 默安（人工） | 本功能（扫描器） |
|---|---|---|
| 37 项获取方式 | 全人工，含真机重打包 / jdb attach / gdbserver / frida-trace / 模拟器 / root 机 / 双机 / 抓包 / logcat | 32 项机器定案，5 项仍需人工 |
| 抽查有效判定率 | 42%（12 项中 5 项正确） | 期1 目标 100%（12 项真值夹具全过） |
| 3.1.x 六项 | 必须真机 | **纯静态可定案**（存在性口径） |

### 9.3 验收口径（已定案：真值口径）

**禁止用「项数覆盖」作为验收标准。** 默安就是项数 100% 而有效判定率 42%。

验收门：

1. **真值账本口径（2026-09-17 修订，A17/D22）**：pack `counts.ground_truth_ledger` 全部记录与一手验证**一致**——11 条 `verdict` 逐项 diff expected；1 条 `open`（3.5.6）验「未定 + 缺口声明」输出；2 条 `negative_assertion`（U3/U5）验不默认判安全；1 条 `methodology_reference`（3.5.2）不参与 diff。期1 22 covered 中无真值的项验证出表与档位合法性（不断言 verdict 值）。不一致即 CI 失败。⚠️ 初版「期1 的 22 项全部一致」把 covered 数（能力指标）与有真值数（回归预算）混为一谈，不可直接执行
2. 每个「安全」结论都带完整 `absence_witness`（搜索范围可复核）
3. 每个 `floor` / `not_applicable` 结论都带具体原因，**不得出现「安全」**
4. 每项判定可重放：同一 APK 两次扫描结果字节级一致（LLM 档除外，须记录 model + prompt hash）
5. 覆盖率报告五档分开计数，`proxy` 与 `structural` 不混入 `covered`

---

## 10. 真值与回归夹具

### 10.1 已有真值（唯一一手来源）

`docs/findings/2026-09-15-gpcclient-4.80.1-verification.md`：

- 样本：`cn.gov.zcy.gpcclient` 4.80.1，93,274,034 B，sha256 `8ee2a0bcf24c9c1f6c99c0a9bc1e0a7224e9616f3d2954da6b3f09e3e50c7e63`
- 基线：targetSdk 30 · minSdk 21 · compileSdk 33 · 签名 V1✓ V2✓ V3✗
- 12 项一手验证结论（3.1.3 / 3.1.5 / 3.3.1 / 3.3.2 / 3.4.x / 3.5.4 / 3.5.5 / 3.5.6 / 3.7.1 / 3.7.2 / 3.7.5 / 3.7.6）
- 4 个已验证发现：V1 assets 明文凭据（漏洞级）· V2 生产包 logcat 打 access_token · V3 JS bridge 无 origin 校验 × Dart 白名单正则可绕过 · V4 NSC 全局允许明文流量
- 3 个已撤回推断（R1/R2/R3）——**夹具必须包含这三条，防止后续 session 复用错误结论**
- ⚠️ **A1 口径（E9）**：12 项里 3.3.1 真值 = **加密密钥 caliber**（JR/T §5.4 窄口径，默安判"未找到密钥硬编码→安全"在其 scope 内对）。V1 assets 明文 appSecret 是真漏洞但**非 crypto 密钥、不属 3.3.1 scope** → V1 入漏洞清单第②章，**不作为 3.3.1 矩阵行的真值**。3.3.1 真值项须标"caliber=加密密钥，不含 appSecret"。

### 10.2 ⚠️ 夹具入库冲突与解法

取证产物在 `~/.cache/aipk-verify/gpcclient-4.80.1/`（48 MB），findings 明写「**刻意放在 repo 外**——内含政采云内部专有 Dart 源码与生产凭据，不得入库」。但真值口径要求夹具进 CI。

**采纳双轨解法**：

| 夹具 | 内容 | 用途 |
|---|---|---|
| A. 指针式夹具（入库） | `{item: "3.5.6", expected: "安全", evidence_ref: "assets/ag_sdk_cbg_root.cer = 华为 CBG Root CA 公钥无私钥", apk_sha256: "8ee2a0bc…"}` —— **只存判定 + 证据指针 + hash，不存内容** | 保真值对齐。有 APK 时跑完整回归；无 APK 时退化为 schema 校验 |
| B. 合成 Flutter APK（入库） | 自建 Dart 工程 + 自塞凭据 + 自签名，移植 12 项真值 | 保 CI 无条件常绿。**代价**：丢掉真实难点（AndResGuard 资源名混淆、45 MB 混合 DEX、私有 pub 镜像） |

> **E10 R2 路由（必读）**：R2（AndResGuard NSC 资源名混淆）回归路径——
> - **仅 A 夹具 + 有 APK** 路径覆盖 R2（gpcclient 实测 `networkSecurityConfig=0x7f150008` → `res/4u.xml`，937 随机名）。
> - **B 合成 APK 默认不覆盖 R2**（自建工程无 AndResGuard）。两选一：(a) B 构建步骤加 AndResGuard 混淆（生成随机名映射，scanner 不知映射故仍测资源 ID 解析，"丢掉"是选择非硬限）；(b) 显式声明"R2 回归仅 A+APK 路径"，B 不验 R2。
> - 推荐 (a)：B 加 AndResGuard 步骤覆盖 R2，否则 CI 常绿路径对 W5_nsc_resolved 零覆盖。

> **A1 对齐**：A 夹具 3.3.1 真值须标 `caliber=加密密钥`，expected="安全"（gpcclient 无 crypto 密钥硬编码，默安 scope 内对）；V1 appSecret 明文凭据是**漏洞清单第②章**真值，**不作为 3.3.1 矩阵行真值**（见 §10.1 E9）。

> ⚠️ **A17 真值合成函数（2026-09-17 语义审计后固化）**：夹具真值 ≠ findings 裸观察的搬运。**真值 = 裸观察 × A1 scope（3.3.1 crypto caliber）× §6.6 归属（标注不过滤）× §6.7 合成（记录级单值 verdict）**。初版 pack 直接搬裸观察，导致 3.3.1（appSecret 误入矩阵行）/ 3.3.2（「安全(一方)」= 归属过滤）/ 3.5.5（「安全(死代码)」）/ 3.7.1（两条 detector 级矛盾 expected）四条真值与口径决策打架，3.5.6「未定」误标「风险」、`moan_error_rate` 残留已撤回的「58%」。**唯一机器可消费真值账本** = pack 逐记录 `ground_truth`（条目带 `kind: verdict|open|negative_assertion|methodology_reference`）+ `counts.ground_truth_ledger`；夹具 A 从 pack 生成，**禁止从 findings 裸观察反向回填**；`test_baseline_pack_doc_sync.py` 语义守护（IT-16）防漂移。

### 10.3 禁止事项

❌ **禁止用默安报告或任何第三方厂商报告作为真值来源**——处置口径 = **分层条款**（D-A2-3，2026-09-23 用户拍板；全文见 `docs/findings/_truth-authoring-protocol.md` §1，取代本节原「一刀切禁止 + 错误率数字」旧口径）：① 审计确认的纠偏保留为「已证厂商误判」事实源（如 3.5.4 NSC 假阴性、3.7.5 方法失效、3.1.1「重打包安装失败」证据伪影——与 3.1.2「重签名正常运行」自相矛盾），永不得被厂商判定翻案；② 动态分析判定不进入任何对照账（本工具零动态能力，DEC-013/020）；③ 经独立取证确认正确的厂商判定升格为 note 对照事实源（3.3.2/3.5.5/3.5.6/3.3.1，我方过度纠正已撤回）；④ 方法论只可抽取为抽象原则作判据设计输入，禁止判定硬编码——厂商判定值永远不是 expected 的来源。历史抽查数字（12 项 3 实错/2 过度纠正/2 未定，§1.1）保留为抽样审计记录；rev6 后产品能力账上可入账的默安实错纠正为 **2 项**（3.7.5 + 3.5.4；3.7.1 假阴性 V2 的纠正能力随 pub 判据撤出永久失去，能力净减已认领）。

### 10.4 已知局限

真值仅覆盖 12/37 项（32%），且默安报告针对 3.19.1（2022-08）、验证样本是 4.80.1（2026-04），跨 4 年，**仅方法论可比**。因此夹具是**下限不是验收全集**。后续应扩到 PLAN-010 已有的 7 个 APK，每项凑 ≥3 个真值。

### 10.5 真值作者守则（单样本过拟合治理，2026-09-22）

A 路径回归 15/15 全绿只建立在 gpcclient 4.80.1 单样本上（§10.1），首跑 3 失败全按"修 scanner 不修夹具"处置——典型单样本过拟合。治理三件套（C 护栏 + B 构造式夹具 + A2 同系不同版本样本）的真值作者纪律见 **`docs/findings/_truth-authoring-protocol.md`**，要点：

- **独立性纪律**：真值必须由独立于被测 scanner 的方法得出；禁止把 `ampkit baseline` 输出当真值来源（scanner 不能验证自己）。
- **冲突裁决**："修 scanner 不修夹具"政策降级为**仅当真值已被独立方法确认时适用**；跨样本冲突优先重审真值，不默认修 scanner。
- **鲁棒边界**：跨版本鲁棒可证（A+A2 双样本），**跨系列鲁棒是永久已知缺口**（无授权非政采云系样本）——任何"鲁棒性"声称须明写此边界。

CI 侧代码兜底：`tests/test_baseline_provenance_assertion.py`（C3）静态断言 detector/surface 不得依赖包名/文件 hash 作 verdict 输入。

---

## 11. 风险与缓解

| # | 风险 | 后果 | 缓解（硬约束） |
|---|---|---|---|
| **R1** | **工具路径硬编码**。一手验证复现命令用了裸 mac 路径 `~/Library/Android/sdk/build-tools/37.0.0/aapt2` | 违反 DEC-032 / CLAUDE.md Known Issue #0，部署到 Linux 直接崩 | 全部新增二进制照 `stages/jadx.py::find_jadx()` 写 finder：`*_BIN` env → 部署树 `.tools/` → PATH → mac fallback。**代码里不许出现裸路径** |
| **R2** | **NSC 资源名被 AndResGuard 混淆**（实测 `networkSecurityConfig=0x7f150008` → `res/4u.xml`，937 个随机名 `res/*.xml`） | 按固定文件名找 → 找不到 → 静默给「安全」= **默安 3.5.4 假阴性的复现** | `absence_witness` 必须记录「是否经资源 ID 解析成功」；未解析成功 → `未检测`，**禁止 `安全`** |
| **R3** | **`VERDICT_ORDER` 插入 `not_applicable` 的排序语义**。该列表 index = 严重度，`union_aggregator` 用它做 dedup 取 max | 插错位置会让「不适用」压过真实 finding，或被压过而消失 | 与 `inconclusive` 一样标 **special，不参与 max 归并** |
| **R4** | **`structural` 档 100% 命中**。3.2.1 在 Flutter 上是结构性必然（D5：3.4.4/3.4.5 已转 floor 需 drozer，structural 档只剩 3.2.1） | 每个 Flutter APK 都报同一个「风险」→ 重犯默安「报出来的不成立」 | 独立标签 + **不计入对外 covered 计数** + 报告明写「爆炸半径需人工确认」。期4 是否执行由用户决定 |
| **R5** | **LLM 增量可能为 0**。findings §5 实证：「杀死全部 3 个假阳性的是可工具化的门1（可达性）和门6（死配置），**不是 LLM**」 | 期3 投进去换不到 +3 项 | 期3 开工前**先用真值夹具量增量**：在 12 项真值上跑 branch/classify，若 3.5.2/3.5.3/3.2.2 判不对就**不接** |
| **R6** | **真值只有 1 样本 12/37 项**，跨 4 年版本 | 回归能防「重犯已知的 7 个错」，防不了新错 | 明确是下限不是验收（§10.4）；扩到 7 APK |
| **R7** | **静态代理被误读为原项结论**。甲方看到「3.1.9 root 检测：安全」会以为真机验过 | 报告可信度受损 | `proxy` 单列计数 + 强制显示 `proxy_strength`；**weak 禁止产生「安全」**；§8.4 |
| **R8** | **工作树未固化**：25 文件 +1576/−306 未提交，`flutter/` 整包、`report_admission.py`、`webapp/` 均 untracked；分支 vs main 已 61103 文件差异 | 回归归因几乎不可能；`flutter/` untracked 一旦误 clean 就没了 | **开工前强制先提交 / 开分支** |
| **R9** | **`compliance` 命名冲突**（§2.2） | 同一份代码里 compliance 有两个含义 | 一律用 `baseline` |
| **R10** | **字面量清单会随时间失效**（D19 的代价）。su 路径、管理 APK 包名、Build 字段、模拟器路径、壳特征都是**穷举式**判据，新的 root 管理器 / 新模拟器 / 新壳出现后清单就落后 | `presence` 七项会产生**假阳性**——App 用了清单里没有的新检测手段，被判「无防护 = 风险」 | ①清单全部进 `baseline-pack.json`，非开发者可改，不需发版（D19 的目的）②报告在 `hit_is_safe` 项判「风险」时必须附「已搜清单版本 + 条目数」③O6：明确清单维护责任人与更新周期 ④清单命中为 0 时降为 `未检测` 而非直接判「风险」，除非 §6.2 前置全满足 |
| **R11** | **pack 与 doc 决策漂移**（本次 audit 的核心发现，G1）。doc 改了（37 记录/砍 partial/撤字段级等）但 pack 仍 39/partial/字段级 → §16.1/§16.13 在 stale pack 上 FAIL | pack 与 doc 全链脱节 | **pack↔doc round-trip 校验**：改 doc 决策必须同步 regen pack，CI 加一致性校验（记录数/verdict_scale/polarities/hit_is_safe_records 对齐 doc）。G1 已 regen 修复 |
| **R12** | **baseline↔主功能 jadx/semgrep 依赖**（E1）。`jadx_semgrep` 面只读复用 scan 的 JADX+Semgrep 产物，baseline 不自跑 | 若 scan 未跑、缓存缺失 → jadx_semgrep 面为 `failed`，相关项按 §6.7 非对称降级 | ①依赖链在 §7.1 写明 ②baseline 启动时探测 scan 缓存，缺失则提示先跑 `ampkit scan` 或复用缓存 ③jadx_semgrep 面缺失不阻塞正面命中（§6.7） |

---

## 12. 已定决策记录（六轮澄清）

| # | 决策 | 结论 |
|---|---|---|
| D1 | 是否反转 `pipeline.py:1509` 的 compliance 排除 | **不反转**。漏洞报告保持 `is_security` 过滤；合规基准走独立轨，不经 scenario-pack |
| D2 | 合规层定位与命名 | **通用合规层**，落 `ampkit_static/baseline/`（与 `flutter/` 平级）。Flutter 是取证面之一，不是功能边界 |
| D3 | 分期顺序 | 期1（确定性）→ 期2（污点）→ 期3（LLM 窄口）→ 期4（structural，可选） |
| D4 | 验收口径 | **真值口径**（gpcclient 12 项做回归夹具）。禁止项数口径单独作为验收 |
| D5 | Dart 取证深度 | **surface-only**（strings + assets + Java 宿主 + pub 依赖源码）。一方主工程 Dart 逻辑判「无法确定」。blutter 押后，且若引入只进事实层不升 verdict |
| D6 | 22 项动态项处置 | **静态代理指标**，强制 `proxy_of` + `proxy_strength`。不引入真机（维持 DEC-013/020） |
| D7 | 已有 Java pipeline 处置 | **保留为宿主层检测器**，报告按四层组织（宿主 Java / Dart AOT / 资源配置 / 依赖）。不冻结——实证：gpcclient 45 MB 正常 DEX，默安 2 个假阳性都在 smali 层，V3 的决定性防线（Java `endsWith(".zcygov.cn")` 带前导点）也在 smali 层 |
| D8 | 3.1.x 判定目标 | **防护代码存在性**（6 项：3.1.1/3.1.2/3.1.4/3.1.6/3.1.8/3.1.9）。价值 6 项（C5：删 pp） |
| D9 | 3.1.7 动态注入 | **不进入** presence 类，保持 `proxy(中)`。−1 项（C5：删 pp） |
| D10 | 「安全」授予条件 | **absence-witness 制**，报告必须打印搜索范围 |
| D11 | 值域 | 扩五档，新增 `not_applicable` |
| D12 | 37 项 / 70 项 / 28 场景 主键 | **37 项为对外唯一主键**，落 `baseline-pack.json` 版本化 |
| D13 | 报告形态 | 一份两章节；合规矩阵**豁免** admission gate |
| D14（**撤**） | 3.7.1 | A12 撤拆分：3.7.1 合一，一条记录挂两 detector（config debuggable + artifact 敏感日志），极性同向，按 §6.7 非对称合成 |
| D15 | 样本域 | 未混淆 Flutter AOT + 正常 DEX 宿主为 M-scope；混淆 / 加壳只做「检测 + 声明覆盖缺口」 |
| **D16** | 取证面失败时的结论规则 | **非对称**：负面结论（「安全」/「防护缺失」）需全部 applicable 面 success；正面命中只需一面。配套**三态** `success \| failed \| not_applicable`。否决「全部必需，一面失败整项未检测」——该规则会在混淆/离线场景把期1 covered 从 22 打到 12，并吞掉 V1（见 §6.7） |
| **D17**（**撤**） | 子项拆分与分母 | A12 撤：pack 存 **37 条记录 = 对外 37 项**，无 a/b 拆分。3.1.2b 砍（V1-only Janus 归 3.7.6、签名方案完整性镀金去）；3.7.1 a/b 合一（两 detector 同向）。原 39/37 与聚合规则撤 |
| **D18** | 3.1.1/3.1.2 是否预留「重打包抵抗性」floor 子项 | **不预留**。只做自校验存在性；若甲方后续要求重打包实验，另开 DEC |
| **D19** | 判据在 pack 里的粒度 | **混合**：`presence`/`artifact`/`pattern`/`config`/`absence` 类存**数据驱动的字面量清单**（su 路径、管理 APK 包名、Build 字段、模拟器路径、证书扩展名全集、ELF/Dart 快照符号、壳特征、凭据字段正则、弱算法清单）；`branch`/`classify`/`structural`/`taint` 类只存意图 + 提示 |
| **D20** | 极性反转项数 | A13 余纠：**9 条记录**（3.1.1、3.1.2、3.1.3、3.1.4、3.1.5、3.1.6、3.1.8、3.1.9、3.2.2）。经验规则改：**3.1 逆向工程防护（除 3.1.7）+ 3.2.2 = 防护要求 → `hit_is_safe`；3.2.1/3.2.3 + 3.3~3.7 = 缺陷禁止 → `hit_is_risk`**。⚠️ polarity 与 judgment_basis **正交**（3.1.3/3.1.5 是 `artifact` 依据但 `hit_is_safe` 极性）。A14：polarity **记录级**（撤字段级，3.1.2b 砍后无实例）。3.2.3 = hit_is_risk（默安"无敏感数据→安全"的缺陷口径，A13 维持不纠偏） |
| **D21** | 3.7.5 非 Flutter 分支极性（A18，2026-09-17） | **记录级 `hit_is_risk`**：命中 = 存在缺 `__stack_chk_fail` 的未保护 native 库（与 3.2.3 absence 形态同构）；Flutter 侧 tier=not_applicable 不消费 polarity。§3.4 修订：null 6→7（补初版漏掉的 3.4.4/3.4.5）、risk 22→21，9+21+7=37。否决「method_variant 带 polarity_override」——条件极性是 A14 撤掉的字段级极性的变体，不给 schema 加新概念 |
| **D22** | 验收门1 口径（A17，2026-09-17） | **真值账本口径**：门1 约束 pack `counts.ground_truth_ledger` 全部记录（当前 14 记录 15 条：11 verdict + 1 open + 2 negative_assertion + 1 methodology_reference）；无真值的 covered 项只验出表与档位合法性。初版「22 项全部一致」混同能力数（covered）与回归预算数（有真值），不可直接执行 |

### 12.1 待补 DEC-034（`decision_log.md`，append-only）

必须记录六件事：

1. **双轨定案**：漏洞报告保持 `is_security` 过滤（D1）；合规基准为独立功能轨，不经 scenario-pack。3 个 dormant 场景（`android.sdk-risk` / `android.privacy-risk` / `android.runtime-protection`）措辞为「暂不纳入漏洞报告，其 pattern 资产由 baseline 层复用」——`android.runtime-protection` 的 root/debug pattern 正是 3.1.4/3.1.8/3.1.9 的判据来源
2. **追认 + 修正误引**：`pipeline.py:1509-1515` 的代码注释引用「DEC-028」排除 compliance/security_info 场景，但 `decision_log.md` grep `compliance` / `security_info` / `不进报告` **0 命中**，且 CLAUDE.md 记录的 DEC-028 是 `callgraph_verified_llm`，与此无关。这是一条**未进决策日志 + DEC 编号误引**的决策。DEC-034 追认该排除，代码注释改为指向 DEC-034（只改注释，不改行为）
3. **3.1.x 存在性口径**（D8，含 3.2.3 同向，D20）与 **3.1.7 例外**（D9）
4. **非对称取证面规则 + 三态**（D16）——这是判定引擎的核心语义，必须在决策日志留痕
5. **37 条记录 = 对外 37 项**（A12 撤 D17 的 39/37）与判据粒度混合策略（D19）
6. **2026-09-17 语义审计修订**：真值合成函数与账本口径（A17/D22）——真值 = findings 裸观察 × A1 scope × §6.6 归属 × §6.7 合成，pack `ground_truth` 按此重写（3.3.1/3.3.2/3.5.5/3.7.1/3.5.6/moan_error_rate），验收门1 改账本口径；3.7.5 polarity=hit_is_risk（A18/D21），§3.4 极性计数修订为 9 safe + 21 risk + 7 null

> ⚠️ 编号说明：`decision_log.md:1294` 的 **DEC-033 已被占用**（2026-09-03，公网入口大文件上传策略 / `platform-nginx.conf` 256m）。本文档初版误写 DEC-033，已全部改为 DEC-034。同时发现 **CLAUDE.md 的 Active Decision Log 表漏记 DEC-033**，需一并补齐。

---

## 13. 遗留待确认

| # | 事项 | 现状 | 影响 |
|---|---|---|---|
| ~~O1~~ | ~~3.1.1 / 3.1.2 是否拆出「重打包抵抗性」子项~~ | **已关闭（D18）**：不预留，只做自校验存在性 | — |
| O2 | 期4（structural 三项）是否执行 | 默认执行但**不计入对外 covered 率** | 3.2.1 会在每个 Flutter APK 上命中，可能引发「报出来的不成立」质疑 |
| O3 | 是否引入 blutter | 押后（D5） | 引入后 3.2.2 / 3.6.x 可从 `floor` 升到 `proxy(中)`，但 blutter 限制明确：arm64 only、需按目标 Dart 版本编译 runtime、维护滞后、**不恢复控制流** |
| O4（**已关闭**） | 3.5.7 归期2 | C2 定：3.5.7 = taint + pattern（敏感字段清单），期2，**不依赖 LLM** | — |
| **O5**（**已关闭**） | 非 Flutter APK 上 3.7.5 从「不适用」变 covered | C3/D3 定：elf 面条件判定（Flutter→`_kDart*`不适用 / 非 Flutter→`__stack_chk_fail`covered），**期1 实现，无新面无新工具** | — |
| **O6**（**已关闭**） | ~~`baseline-pack.json` 的字面量清单由谁维护、多久更新~~ | **2026-09-19 用户拍板：不设维护责任人**。清单新鲜度靠既有机制呈现：R10①（清单在 pack，改不发版）+ R10②（判「防护缺失」时报告必附已搜清单版本 pack_revision + 条目数——已实现于 `search_list_version` 字段）+ R10④（0 命中降未检测不判风险——已实现于 matrix gate C）。读者从报告自见清单是否陈旧；更新走 pack rev 递增 + IT-16 守护的常规流程，无需专岗 | 原「若无人维护会假阳性」的担忧由 R10②④ 兜底：清单落后最坏输出「未检测 + 清单版本」，不输出错误的「防护缺失」 |

---

## 14. 分期交付

| 期 | 交付物 | covered | 依赖 | 一手验证背书 |
|---|---|---|---|---|
| **0（前置）** | DEC-034 · 本文档 · `baseline-pack.json` **37 条记录**骨架 · CLAUDE.md 补 DEC-033/034 · `pipeline.py:1509` 注释修正 · 工作树提交/开分支（R8） | — | 无 | — |
| **1** | `surfaces/{apk_zip, aapt2_nsc, dex_pack, elf, smali_ownership, dart_surface, pub_deps, regex_eval}` + `find_tools.py` + `matrix.py` + `report.py` + `cli.py` 子命令 | **22 项** | unzip · aapt2 · apksigner · apktool · python struct · pub 镜像。**0 LLM / 0 FlowDroid** | ✅ 全部（findings §5 的 8 个确定性动作已走通 12 项） |
| **2** | `surfaces/taint.py`（只读复用 `flowdroid_adapter`） | 25 项 | FlowDroid | 部分（3.4.x 已有机器模型） |
| **3** | `surfaces/semantic.py`（LLM 窄口：branch + classify） | 28 项 | LLM | ❌ 无——**须先用真值夹具验增量（R5）** |
| **4（可选）** | structural 三项 + 独立标签 | 31/37（内部值） | LLM | ❌ 无 |

### 14.1 期1 的 8 个确定性动作映射

findings §5 的 8 个动作（判定 12 项，0 LLM / 0 真机 / 0 FlowDroid）与期1 交付物的对应：

| 动作 | 内容 | 落点 | 吃掉的项 |
|---|---|---|---|
| 1 | 非代码资产凭据枚举 | `surfaces/apk_zip.py` | **V1 入漏洞清单第②章**（appSecret 非 crypto 密钥，A1/E17）；加密密钥 caliber 命中才喂 3.3.1 |
| 2 | smali 归属包分析 | `surfaces/smali_ownership.py`（复用 `report_admission.THIRD_PARTY_PREFIXES`） | 3.3.2（默安假阳性） |
| 3 | `new-instance` 引用图死代码判定 | `surfaces/smali_ownership.py` | 3.5.5（默安假阳性） |
| 4 | NSC 资源 ID 解析 | `surfaces/aapt2_nsc.py` | 3.5.4（默安假阴性） |
| 5 | 证书扩展名全集枚举 | `surfaces/apk_zip.py` | 3.5.6（默安假阴性） |
| 6 | 依赖源码恢复 + 敏感日志 grep | `surfaces/pub_deps.py`（复用 `PubFetcher`） | 3.7.1 敏感日志 detector（默安假阴性） |
| 7 | ELF 符号表解析 | `surfaces/elf.py` | 3.7.5（默安方法错误）、3.1.5 |
| 8 | 白名单正则求值 | `surfaces/regex_eval.py` | 3.5.2 / 3.5.3 辅助 |

**新增（8 个动作之外）**：`apksigner` → 3.7.6 Janus（一条命令，findings 已实证 V1✓V2✓ ⇒ CVE-2017-13156 不成立）· `dex_pack` → 3.1.3 加壳（findings R3 已实证方法：DEX 魔数 `cf77 4cc7` ≠ `dex\n035\0` + `classes*.dex` 计数）· presence 六项判据（§5.3）

### 14.2 期1 建议实施顺序

按 ROI 与依赖：

1. `find_tools.py`（R1 前置，所有面都依赖）
2. `surfaces/apk_zip.py` + `dex_pack.py` + `elf.py`（零外部依赖，纯 python struct + zipfile）→ 拿下 3.1.3、3.1.5、3.5.6、3.7.5、3.3.1
3. `surfaces/aapt2_nsc.py` → 拿下 3.5.4、3.7.2、3.4.3、3.4.6、3.7.1（debuggable detector）
4. `apksigner` → 拿下 3.7.6（A12 修正：3.1.2b 已砍，3.1.2 = presence 单记录，无 apksigner artifact 部分——原文为砍除前残留）
5. `surfaces/smali_ownership.py`（apktool，耗时最长）→ 拿下 3.3.2、3.5.5、presence 六项
6. `surfaces/dart_surface.py` + `pub_deps.py`（只读复用）→ 拿下 3.7.1（敏感日志 detector）、3.3.1 Dart 面、3.7.3、3.7.4
7. `matrix.py` + `report.py` + `cli.py`
8. 真值夹具回归（§10.2 A + B）

---

## 15. 非目标

本功能**不做**：

- 真机 / 模拟器 / adb / logcat / 抓包 / frida / drozer（维持 DEC-013 / DEC-020）
- 账号登录、服务端接口调用、双机测试（3.6.x 保持 `floor`）
- 一方 Dart 主工程控制流恢复（surface-only，D5）
- 修改主功能 `ampkit scan` 的任何行为（C4）
- 反转 `pipeline.py:1509` 的 `is_security` 过滤（D1）
- 用第三方厂商报告作为真值（§10.3）
- 把 `proxy` 或 `structural` 计入对外 covered 率（§8.4）
- 在无 absence-witness 时输出「安全」（§6.1）
- 在 `floor` 项输出「安全」（§6.4）
- LLM↔LLM 交叉验证（违反 DEC-021 / DEC-027；不复用 `flutter/agent_auditor` 的闭环）

---

## 16. 完成标准

1. `baseline-pack.json` **37 条记录**全部填齐 `编号/名称/意图/判定依据/polarity/evidence_surfaces/witness 前置/退化条件/档位/期次/ground_truth`（A12 撤 `aggregates_to`，无 a/b 拆分）。**除 3.1.7（D9 决策，`判定依据 = null` + `档位 = proxy`）外，无一条落不进 §3.3 的判定依据分类**——若有第二条落不进，说明分类有洞，须先修分类再写代码
2. `ampkit baseline <apk>` 单命令产出 **37 项**报告（Markdown + HTML + JSON + SARIF），37 条记录无 a/b 聚合（A12），每项含 §8.1 的 11 字段 + §8.2 的新增字段
3. 期1 covered 项按 **D22 账本口径**与真值一致：pack `counts.ground_truth_ledger` 全部记录（当前 14 记录 15 条）逐项通过（verdict diff / open 验缺口声明 / 负向断言验不默认判安全）；22 covered 中无真值的 11 项验证出表与档位合法性（初版「22 项全部一致」的混同口径按 D22 修订）
4. 默安错判按闭环结果处置：**3 项纠正**（3.7.1 `print(access_token)` 假阴、3.7.5 方法错→不适用、3.5.4 NSC 配置层假阴）；**2 项撤过度纠正**（3.3.2 DES 在包内、3.5.5 proceed 在包内，实为默安对，scanner 加归属标注同向）；**2 项未定/未闭环**（3.3.1 V1 入漏洞清单非 3.3.1 scope、3.5.6 单 `.cer` 公钥根 CA safe 但全 APK 私钥面未闭环）
5. 3 个已撤回推断（findings §3 的 R1/R2/R3）在夹具中作为**负向断言**存在，防止复用错误结论
6. 报告中不出现任何无 `absence_witness` 的「安全」，不出现任何 `floor` 项的「安全」
7. 覆盖率五档分开计数，分母（37）与地板项同时显示；`proxy` / `structural` 不混入 `covered`
8. 全部新增二进制走 `find_*()`，代码中 grep 不到裸 mac 路径（R1）
9. 主功能 `ampkit scan` 的输出在本功能合并前后**字节级一致**（C4 验证）
10. DEC-034 已追加至 `decision_log.md`，`pipeline.py:1509` 的 DEC-028 误引已修正，CLAUDE.md 已补 DEC-033 + DEC-034
11. **§6.7 非对称规则有回归测试**：构造一个「`apk_zip` 命中凭据 + `dart_surface` failed」的场景，断言 3.3.1 判「风险」而**不是**「未检测」（防 D16 被后续改动悄悄回退）
12. **§6.8 三态有回归测试**：构造一个非 Flutter APK，断言 `dart_surface` / `pub_deps` 为 `not_applicable` 而非 `failed`，且不依赖它们的项照常出结论（防 C5 被破坏）
13. **记录级 polarity 有回归测试**（A14 撤字段级）：断言 3.1.2（`hit_is_safe`）与 3.2.3（`hit_is_risk`）按记录 polarity 独立判定，同章节不同极性不互相污染
