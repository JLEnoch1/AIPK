# 合规基准层（DEC-034）测试计划

**文档身份**：测试计划（Test Plan）
**依据**：`12_baseline_compliance_requirements.md`（需求唯一事实源）· `baseline-pack.json`（37 条记录骨架）· `docs/findings/2026-09-15-gpcclient-4.80.1-verification.md`（唯一一手真值）
**日期**：2026-09-17
**状态**：待实现（合规轨 `ampkit_static/baseline/` 尚未开工，本计划为期1开工的前置产物）
**关联**：CLAUDE.md「Two Product Tracks」· `tests/test_baseline_slice1.py`（已有 37 例）· `tests/test_baseline_pack_doc_sync.py`（已有 20 例）

---

## 0. 范围与测试对象

**被测对象**：`ampkit baseline` 独立功能轨——`baseline-pack.json` 加载器（`pack.py`）、五档判定矩阵（`matrix.py`）、合规矩阵报告（`report.py`）、11 个取证面（`surfaces/*`）、工具发现（`find_tools.py`）、`cli.py` 的 `baseline` 子命令，以及对既有文件的最小改动（`evidence_chain.py` / `union_aggregator.py` 的 `not_applicable` 档、`report_admission.py` 的标签与豁免声明）。

**不在范围**（对应需求 §15 非目标，测试不得引入）：
- 真机 / adb / frida / drozer / 抓包（C2）
- 主功能 `ampkit scan` 的行为变更——相反，C4 字节级一致是**必测项**（E2E-09）
- 期2（taint）/ 期3（semantic）/ 期4（structural）的实现细节——本计划只为其预留接口测试位

**分期策略**：期1（24 记录 / 22 covered，0 LLM / 0 FlowDroid）是本计划的完整测试对象；期2~4 只定义入口契约测试位（期2→IT-14，期3→IT-15，期4→UT-12c；IT-16 是 R11 pack↔doc 一致性守护，与期次无关），实现时再扩充。

---

## 1. 三层测试架构总览

```
        E2E 功能测试（用户路径级）
        ampkit baseline <apk> 全流程 · 真值夹具回归 · 退化场景 · C4 字节级一致
       ──────────────────────────────────────
        集成测试（模块协作级）
        surfaces→matrix→report 数据流 · baseline↔scan 缓存依赖(E1/R12)
        cli 分发 · not_applicable 与既有 verdict 链共存 · pack↔doc 一致性
       ──────────────────────────────────────
        单元测试（函数/模块级）
        每个取证面 · witness 前置 W1~W6 · 极性判定 · 三态 surface_result
        非对称规则 §6.7 · 字面量清单求值 · find_*() 解析链
```

**判定引擎的三条核心语义在所有三层都必须有对应断言**（防单点测试通过但组合失效）：

| 核心语义 | 需求出处 | 单元层 | 集成层 | E2E 层 |
|---|---|---|---|---|
| 非对称规则（负面结论需全面成功，正面命中只需一面） | §6.7 / D16 / 完成标准 11 | UT-08 | IT-06 | E2E-05 |
| 三态 surface_result（success/failed/not_applicable） | §6.8 / 完成标准 12 | UT-09 | IT-07 | E2E-06 |
| 记录级 polarity（9 条 hit_is_safe 独立判定） | §3.4 / A14 / 完成标准 13 | UT-10 | IT-08 | E2E-03 |

---

## 2. 测试夹具策略（先行项，所有测试的地基）

需求 §10.2 定义双轨夹具，测试计划照此落地：

### 夹具 A：指针式夹具（入库）
- 内容**从 `baseline-pack.json` 的 `counts.ground_truth_ledger` 生成（A17：唯一机器可消费真值账本，禁止从 findings 裸观察反向回填）**——14 记录 15 条：11 `verdict`（记录级单值 expected，唯一可 diff）+ 1 `open`（3.5.6 未定/未闭环）+ 2 `negative_assertion`（U3/U5，不得默认判安全）+ 1 `methodology_reference`（3.5.2，不参与 diff）；另加 4 个已验证发现（V1~V4；V1 属漏洞清单第②章，不作 3.3.1 矩阵行真值）+ **3 条撤回推断负向断言**（findings R1/R2/R3，完成标准 5）
- ⚠️ **真值合成函数（A17）**：真值 = findings 裸观察 × A1 scope（3.3.1 crypto caliber）× §6.6 归属（标注不过滤）× §6.7 合成（记录级单值 verdict）。初版 pack 直接搬裸观察，3.3.1/3.3.2/3.5.5/3.7.1/3.5.6 五条真值与口径决策打架——revision 2 已重写，IT-16 语义守护防回流
- **不存取证内容**，只存判定 + 证据指针 + hash（48 MB 产物含专有源码与生产凭据，不得入库）
- 运行模式：本地存在 gpcclient 4.80.1 APK（sha256 `8ee2a0bc…` 校验通过）→ 跑完整回归；APK 缺失 → 退化为 schema 校验并 skip（CI 标记为 allowed-skip，不算失败）
- 3.3.1 真值必须标 `caliber=加密密钥`，V1 appSecret 归漏洞清单第②章真值、**不作为 3.3.1 矩阵行真值**（A1/E9）——夹具加载器本身要有单测断言这一点（UT-01c）

### 夹具 B：合成 Flutter APK（入库，CI 常绿路径）
- 自建 Dart 工程 + 自塞凭据 + 自签名，移植 12 项真值的可合成子集
- **构建步骤必须加 AndResGuard 混淆**（§10.2 E10 推荐方案 a）：生成随机资源名（如 `networkSecurityConfig → 0x7f150008 → res/4u.xml`），使 W5_nsc_resolved 在 CI 常绿路径上有覆盖；否则 R2 回归只剩 A+APK 路径
- 需覆盖的合成变体（每个是一个小 APK 或同一 APK 的构建变体）：
  - B1 正常 Flutter AOT（未混淆，`obfuscate=false`）
  - B2 Dart 混淆开启（触发 §6.3 退化：dart_surface 面 failed）
  - B3 非 Flutter 纯 Java APK（触发 dart_surface/pub_deps = not_applicable，3.7.5 从「不适用」翻转为 covered）
  - B4 加壳 APK（DEX 魔数非法，触发全部 DEX 面退化）
  - B5 含私钥材料（`.p12`/含 `PRIVATE KEY` 段的 `.pem`）+ 仅公钥证书（`.cer`）各一，验证 §6.1 两类区分
- 单元测试级微型夹具：`tmp_path` 下手工构造 zip/ELF/DEX 字节（`test_baseline_slice1.py` 已有此模式，沿用）

### 夹具治理
- 夹具构建脚本入库（`tests/fixtures/build_synthetic_apk.sh` 或等价），构建可重现
- 禁止用默安报告或任何第三方厂商报告作为真值（§10.3）——夹具目录 README 写明，评审时检查

---

## 3. 单元测试计划（函数/模块行为）

### 3.1 已有覆盖（不重复建设，只补缺口）

`tests/test_baseline_slice1.py`（37 例）已覆盖：witness 三态与非对称规则的矩阵核心（`test_not_applicable_does_not_block_negative_conclusions` / `test_failed_surface_blocks_negative_conclusion` / `test_truncated_success_blocks_negative_conclusion` / `test_positive_hit_survives_other_surface_failure`）、apk_zip 面（证书扩展名全集、凭据枚举、值脱敏、URL/测试信息）、dex_pack 面（魔数、壳特征、MSA OAID 反例）、elf 面（Dart 快照容器、stack_chk、strip、畸形 ELF 不抛）、find_tools（env 覆盖、版本排序、无裸路径 grep）。

`tests/test_baseline_pack_doc_sync.py`（20 例）已覆盖：R11 pack↔doc 漂移防护（37 记录数、无 stale a/b、无 partial、hit_is_safe=9、3.7.1 双 detector、3.4.4/3.4.5 floor 等）。

### 3.2 新增单元测试

**pack.py（加载器）**

| ID | 测试 | 断言要点 | 需求出处 |
|---|---|---|---|
| UT-01a | 加载 37 条记录，schema 校验 | 每条含 编号/名称/意图/判定依据/polarity/evidence_surfaces/witness前置/退化/档位/期次/detectors/report/ground_truth；枚举值合法（五档、三态、极性） | §7.2 / 完成标准 1 |
| UT-01b | 3.1.7 特例可表达 | `judgment_basis: none/null` + `polarity: null` + `tier: proxy` 合法加载，不被 schema 拒绝 | §3.3 ⚠️ / D9 |
| UT-01c | 夹具 A 加载与 caliber 标注 | 3.3.1 真值带 `caliber=加密密钥`；V1 关联到漏洞清单章节而非 3.3.1 矩阵行 | §10.1 E9 |
| UT-01d | 非法 pack 拒绝加载 | 缺字段 / 非法档位 / 悬空 witness 引用（W7）/ 悬空 surface 引用 → 明确报错，不静默 | §5.6 机器校验清单 |
| UT-01e | `verdict_scale` 五档封闭 | 出现 `partial` → 加载失败（A10 砍 partial 的代码级防线） | §3.2 / A10 |

**surfaces/aapt2_nsc.py（动作 4）**

| ID | 测试 | 断言要点 | 需求出处 |
|---|---|---|---|
| UT-02a | NSC 经资源 ID 解析 | manifest 中 `networkSecurityConfig=0x7f150008` → `aapt2 dump resources` 解析到 `res/4u.xml` → `dump xmltree --file` 读取成功；**不按固定文件名查找** | R2 / W5 |
| UT-02b | 解析失败 → W5 不满足 | 资源 ID 无法解析 → `surface_result=failed` + 原因，witness `W5_nsc_resolved=false` | R2 |
| UT-02c | NSC 内容判定 | `cleartextTrafficPermitted=true` 全局 / domain-config 局部 / `usesCleartextTraffic` manifest 属性三口径分别命中 | §5.1 3.5.4 / 默安假阴性复现 |
| UT-02d | 无 NSC 的 APK（双向） | minSdk≥24 无 NSC → 系统默认禁明文，不得判风险（也不得报「NSC 解析失败」）；**minSdk<24 无 NSC → 系统默认允许明文 → 判风险**（平台默认值随 minSdk 翻转，两个方向都要测） | 3.5.4 |
| UT-02e | debuggable / allowBackup / exported provider 提取 | 3.7.1 config detector、3.7.2、3.4.3、3.4.6 的 manifest 事实提取正确 | §5.1 |

**surfaces/apksigner.py（3.7.6）**

| ID | 测试 | 断言要点 | 需求出处 |
|---|---|---|---|
| UT-03a | V1✓V2✓ → Janus 不成立 | 与 gpcclient 实测一致 | §14.1 新增 / findings |
| UT-03b | V1-only + minSdk≤26 → Janus 风险 | CVE-2017-13156 条件成立（3.1.2b 砍后此风险归 3.7.6） | §3.5 / A12 |
| UT-03c | apksigner 缺失/失败 | `surface_result=failed`，3.7.6 → 未检测，不输出「安全」 | §6.1 |

**surfaces/smali_ownership.py（动作 2 + 3）**

| ID | 测试 | 断言要点 | 需求出处 |
|---|---|---|---|
| UT-04a | 归属标注而非过滤 | DES 命中 24 处全在三方前缀（`com/netease`、`com/google`…）、一方 `cn/gov/zcy` 0 命中 → 仍输出「不安全 + 归属三方 SDK」，**命中不被丢弃** | §6.6 / 默安假阳性成因 |
| UT-04b | `new-instance` 引用图死代码判定 | 类无 `new-instance` 引用 → 标死代码；`ZcyWebView$a`（死）vs `HXWebViewClient`（活）形态可区分 | 动作 3 / 3.5.5 |
| UT-04c | THIRD_PARTY_PREFIXES 只读复用 | 从 `report_admission.py` import，不复制清单；`report_admission` 行为零变化 | §7.2 / C4 |
| UT-04d | apktool 反编译失败 | → `W1_dex_unpacked=false`，DEX 面相关项按 §6.3 退化 | §6.3 |
| UT-04e | presence 六项字面量清单求值 | §5.3 判据（su 路径、管理 APK 包名、Build 字段、模拟器路径、ptrace/TracerPid、完整性 SDK 类名）逐项：清单命中→hit；0 命中→**未检测而非风险**（除非 §6.2 前置全满足） | §5.3 / R10④ |

**surfaces/dart_surface.py + pub_deps.py（薄封装，只读复用）**

| ID | 测试 | 断言要点 | 需求出处 |
|---|---|---|---|
| UT-05a | 只读契约 | `flutter/surface_extract` / `flutter_detect` / `pub_fetcher` 零修改（git diff 断言或 import 面审计）；只调用不写回 | §2.1 / 完成标准（不改一行） |
| UT-05b | snapshot flags 传递 | `obfuscate=true` → `W2_dart_unobfuscated=false` + G 退化命中，相关项未检测附原因 | §6.3 / W2 |
| UT-05c | pub-cache 路径泄漏 → 精确包名+版本 | `package:` URI 提取正确；无泄漏 → `W4_deps_reachable=false` 路径 | §3.6 / W4 |
| UT-05d | 敏感日志 grep（动作 6） | pub 依赖源码中 `print(…access_token…)` 形态命中（`gpc_get_login_info.dart:44,59` 的合成等价物）；`print('hello')` 不命中 | §5.4 / 默安假阴性 |
| UT-05e | pub 镜像不可达降级 | `PubFetcher.errors` 非空 → 敏感日志 detector 未检测 + errors 记录到报告；**不阻塞其他面的正面命中** | §6.3 / §6.7 |
| UT-05f | 非 Flutter → not_applicable | `detect_flutter()=False` → 两面均 `not_applicable`（不是 failed） | §6.8 |

**surfaces/regex_eval.py（动作 8）**

| ID | 测试 | 断言要点 | 需求出处 |
|---|---|---|---|
| UT-06a | 白名单正则绕过判定 | 无 origin 校验 + 可绕过的 Dart 白名单（如缺前导点的 `endsWith("zcygov.cn")`）→ 线索产出；带前导点 `endsWith(".zcygov.cn")` → 不产线索（V3 一手结论） | 动作 8 / findings |
| UT-06b | 正则求值安全 | 白名单求值：解码失败 / 括号不平衡 / ReDoS 形态 → 拒绝求值并标记，不 hang 不抛 | §7.2 |

**matrix.py（判定引擎）**

| ID | 测试 | 断言要点 | 需求出处 |
|---|---|---|---|
| UT-07a | 五档判定映射 | 11 类判定依据 × 极性 × 面三态 → 档位映射全表驱动测试（37 条记录逐条过一遍合成输入） | §3.2 / §3.3 |
| UT-08a | **非对称规则·正面命中** | 构造「`apk_zip` 命中凭据 + `dart_surface` failed」→ 3.3.1 判**风险**，不是未检测 | §6.7 / **完成标准 11**（防 D16 悄悄回退） |
| UT-08b | 非对称规则·负面结论 | 任一 applicable 面 failed → 「安全」被拦，降未检测 + 原因 | §6.1 / §6.7 |
| UT-08c | 非对称规则·hit_is_safe 镜像 | 命中防护代码任一面即「安全」；判「防护缺失=风险」需 W 前置全满足 | §6.2 / §6.7 |
| UT-08d | 3.7.1 记录内双 detector 合成 | debuggable=true 或 print 敏感任一命中 → 风险；「安全」需两 detector 均 applicable 且 success 且 0 命中 | §3.5 / §5.4 |
| UT-09a | **三态语义** | `not_applicable` 面不计入「全部 applicable 面成功」的分母；全 not_applicable 时的边界行为明确定义 | §6.8 / **完成标准 12** |
| UT-09b | 三态不可用布尔表达 | 面结果数据结构含三态枚举；报告字段 `evidence_surfaces_used` 逐面输出三态 | §8.2 |
| UT-10a | **记录级 polarity 独立判定** | 3.1.2（hit_is_safe）与 3.2.3（hit_is_risk）同输入形态下判定方向互不污染 | A14 / **完成标准 13** |
| UT-10b | 9 条 hit_is_safe 清单驱动 | 清单从 pack 读取（非硬编码）；3.1.3「未加壳」→ 风险、3.1.5「未混淆」→ 风险（极性反转实证案例） | §3.4 反例 |
| UT-11a | absence-witness 打印 | 每个「安全」结论带搜索范围（ABI 全集 / 扩展名全集 / 层 / 依赖数）；缺 witness → 拒绝输出安全 | §6.1 / 验收门 2 |
| UT-11b | W1~W6 按记录裁剪（D2） | 3.2.2 不因 W5 未满足而判未检测；3.1.3/3.1.5 不要求 W5；witness 子集来自 pack 声明 | §6.2 D2 |
| UT-12a | floor 项输出规则 | 3.6.1~3.6.4 / 3.4.4 / 3.4.5 → 未检测 + 具体原因（需服务端/账号/双机/运行时），**任何输入下不得出现「安全」** | §6.4 / 验收门 3 |
| UT-12b | not_applicable 项输出规则 | 3.7.5 Flutter → 不适用 + `method_variant`（原方法、失效原因、MASTG-TEST-0229 外部依据）；非 Flutter → covered 路径查 `__stack_chk_fail`，**按 A18/D21 的 polarity=hit_is_risk 可断言方向**：命中（存在未保护 native 库）→ 风险；0 命中 + W3 全 ABI 解析成功 → 安全（absence-witness） | §3.2 / §5.1 3.7.5 / O5 / D21 |
| UT-12c | （**期4 预留位**）structural 档独立标签 | 3.2.1 → 独立标签「结构性成立，爆炸半径需人工确认」；**不计入对外 covered 计数**；在每个 Flutter APK 上命中的形态不产生「报出来的不成立」式风险定案。期4 开工前本测试为 skip 占位，**不得删除**（R4 的唯一测试落点） | §6.5 / R4 / O2 |
| UT-13a | proxy 档约束 | 3.1.7 → `proxy_of` + `proxy_strength=medium` 必填；weak 强度产生「安全」→ 直接抛错/拒绝 | §3.2 / R7 |
| UT-13b | proxy 报告措辞 | 3.1.7 行含「判定目标为防护**有效性**，静态不可定案」显式文案 | §5.2 ⚠️ |

**report.py（报告生成）**

| ID | 测试 | 断言要点 | 需求出处 |
|---|---|---|---|
| UT-14a | 每项 11+10 字段完备 | §8.1 的 11 字段 + §8.2 的 10 个新增字段逐记录 schema 校验（37 行全覆盖） | 完成标准 2 |
| UT-14b | 五档计数呈现 | 分母恒 37；proxy 单列附 strength；structural 独立标签不计入 covered；禁止输出 % KPI；禁止 `covered+proxy` 冒充 covered | §8.4 / A8/A9 / 验收门 5 |
| UT-14c | 四格式输出 | Markdown / HTML / JSON / SARIF 各自可解析、内容一致 | 完成标准 2 |
| UT-14d | 凭据脱敏 | 报告与 SARIF 中不出现明文凭据值（沿用 slice1 `test_credential_values_are_never_emitted` 模式扩展到全部输出格式） | 既有实践 |
| UT-14e | 退化声明 | 命中 §6.3 任一退化条件 → 报告含 `degradation` 字段 + 未覆盖面声明，无静默降级 | §6.3 |

**find_tools.py** —— slice1 已覆盖 env 覆盖 / 版本排序 / 无裸路径；补：

| ID | 测试 | 断言要点 | 需求出处 |
|---|---|---|---|
| UT-15a | 解析链完整顺序 | `*_BIN` env → 部署树 `.tools/<tool>` → PATH → mac fallback，四级逐级 mock 验证顺序 | DEC-032 / R1 |
| UT-15b | 三个新 finder 行为一致 | `find_aapt2` / `find_apksigner` / `find_apktool` 与 `find_jadx` 样板同构；工具全缺 → 明确报错不静默 | §4.1 |

**既有文件最小改动**

| ID | 测试 | 断言要点 | 需求出处 |
|---|---|---|---|
| UT-16a | `not_applicable` 为 special verdict | 在 `VERDICT_ORDER` 语义下与 `inconclusive` 同级、**不参与 dedup max 归并**：构造「真实 finding + not_applicable fact」→ max 归并后 finding 不被压过、not_applicable 不被吞 | §7.3 / R3 |
| UT-16b | 改动最小性 | `evidence_chain` / `union_aggregator` 既有测试全绿；`VERDICT_ORDER` 长度/顺序 diff 审计只增 special 项 | A6 |
| UT-16c | report_admission 豁免边界 | severity 门 / ownership 门只作用于漏洞清单章节；合规矩阵行 100% 通过（37/37 无过滤）；`not_applicable` 中文标签存在 | §6.6 / §8.3 / §7.3 |

---

## 4. 集成测试计划（模块协作）

| ID | 测试 | 协作路径 | 断言要点 | 需求出处 |
|---|---|---|---|---|
| IT-01 | cli 分发独立性 | `cli.py` → `baseline` 分支 | `ampkit baseline <apk> --output dir` 正常分发；`scan` / `scan-flutter` 行为零变化（既有 CLI 测试全绿）；无 `compliance` 命名泄漏（grep 断言 `ampkit_static/compliance/` 不存在、baseline 模块内无以 compliance 命名的公开符号） | A7 / §2.2 / R9 |
| IT-02 | surfaces→matrix 全链 | 11 面结果 → 五档判定 | 用夹具 B1 跑全部期1面，37 条记录逐条产出档位；每条记录的 `evidence_surfaces_used` 与实际调用的面一致（不多不少，按 pack 声明裁剪） | §3.3 / §7.2 |
| IT-03 | matrix→report 全链 | 判定结果 → 四格式报告 | 37 行矩阵无缺行；五档计数与 matrix 输出一致；absence_witness 字符串从 matrix 透传到报告可复核 | §8 |
| IT-04 | pack 驱动完整性 | `baseline-pack.json` → 全部消费方 | matrix 的字面量清单、witness 子集、极性、档位全部从 pack 读取（改 pack 中一条 su 路径清单 → 判定随之变化，证明无硬编码旁路）；R10① 「非开发者可改，不需发版」成立 | D19 / R10 |
| IT-05 | **baseline↔scan 缓存依赖（E1/R12）** | baseline → scan 的 JADX 树 + Semgrep facts | ① scan 缓存存在 → `jadx_semgrep` 面 success，baseline 不自跑 jadx/semgrep（进程审计）；② 缓存缺失 → 面 failed + 提示先跑 `ampkit scan`，**正面命中项不受阻塞**（样例用 3.5.6：`apk_zip` 面命中私钥材料即判风险，不经 jadx_semgrep；⚠️ 勿用 3.3.1 做样例——其真值 caliber=加密密钥，apk_zip 命中的 appSecret 类明文凭据属漏洞清单第②章，A1/E9），仅依赖该面的负面结论降级 | §7.1 E1 / R12 |
| IT-06 | **非对称规则跨面集成** | 多面结果合成 | B2（Dart 混淆）上：`dart_surface=failed` + `apk_zip=success 且命中凭据` → 3.3.1 = 风险（完成标准 11 的集成级复证）；同 APK 上依赖 Dart 面才能否证的项 → 未检测 | §6.7 / D16 |
| IT-07 | **三态跨模块集成** | detect_flutter → surfaces → matrix | B3（非 Flutter）上：`dart_surface`/`pub_deps` = `not_applicable`；不依赖它们的项照常出结论；3.7.5 翻转为 covered（查 `__stack_chk_fail`）；**任何项不因这两面而判未检测**（完成标准 12 集成级复证，防 C5 破坏） | §6.8 / §6.3 |
| IT-08 | **polarity 记录级集成** | pack → matrix → report | 同一合成输入同时触发 3.1.2（S）与 3.2.3（R）→ 两行判定方向相反且各自正确；报告中 9 条 hit_is_safe 行判「风险」时附「已搜清单版本 + 条目数」（R10②） | A14 / 完成标准 13 / R10 |
| IT-09 | 退化路径全链 | §6.3 五行退化条件 × B1~B4 | 每行退化：检出方式触发 → 退化项清单与 pack `degradations` 一致 → 报告含缺口声明。重点：B4 加壳 → 全部 DEX 面项未检测、presence 六项的 smali 面失效但 dart/elf 面仍可产正面命中 | §6.3 |
| IT-10 | not_applicable 与既有 verdict 链共存 | evidence_chain / union_aggregator | 混合输入（proven finding + not_applicable fact + inconclusive）过 dedup → 排序/归并行为与改动前一致（除新增 special 项本身）；既有 `test_gap_crossval_evidence_report.py` 等全绿。**动机（M5 答疑，§7.4）**：`fact` verdict 全链路已铺但从未被产出，baseline 的 config/artifact/presence 结论天然就是 fact、落这条现成链路——not_applicable 必须在该链路合法。⚠️ 开放问题：若实现最终让 baseline fact 不经 union_aggregator（独立报告不 merge），UT-16a/IT-10 降级为 §7.3 强制改动的防回归保险，实现 PR 须显式声明数据流走向 | §7.3 / §7.4 / R3 / A6 |
| IT-11 | 只读复用零修改 | flowdroid_adapter / flutter/* | CI 步骤：对 §2.1 声明的只读库文件做 git diff 断言——**diff 范围 = baseline 功能分支自身的 commit range（相对其 fork 点），不是「本分支 vs main」**（当前工作树已含大量前序未提交/既有改动，R8 现状，全树 diff 必然假红）。断言 baseline 的每个 commit 均不触碰 `flowdroid_adapter.py` / `flutter/*` / `pipeline.py` / `scenario-pack.json` / `full_validation.py` | §2.1 / §7.3「不改动」清单 |
| IT-12 | witness 裁剪集成（D2） | pack witness 声明 → matrix 前置检查 | 3.2.2 在 W5 未满足的 APK 上仍可判「安全」（若其余适用面 success + 0 命中）；3.1.1 在 W1 未满足（加壳）时禁判「防护缺失」 | §6.2 D2 |
| IT-13 | 报告双章节 + admission 豁免 | report.py ↔ report_admission | 章节①矩阵 37 行全出（含三方 SDK 命中行，带 ownership 标注）；章节②漏洞清单受 severity/ownership 门约束；V1 明文凭据出现在章节②而非 3.3.1 矩阵行结论 | §8.3 / §6.6 / A1 |
| IT-14 | （期2 预留）taint 面接口 | surfaces/taint.py → flowdroid_adapter | 只读调用契约：3.4.1/3.4.2/3.5.7 的 source/sink 从 pack 意图字段驱动；FlowDroid 失败 → 面 failed 按非对称降级，不 crash | §4 期2 |
| IT-15 | （期3 预留）semantic 面接口 | surfaces/semantic.py | LLM 窄口仅 branch/classify；**禁止 LLM↔LLM 闭环**（架构审计：semantic 面输出不作为另一 LLM 调用的验证输入）；记录 model + prompt hash | §4 期3 / DEC-021/027 / 验收门 4 |
| IT-16 | pack↔doc 一致性 CI 化（**结构量 + 语义双层**） | baseline-pack.json ↔ 需求文档 ↔ CLAUDE.md | `test_baseline_pack_doc_sync.py` 纳入必跑集：结构量守护 20 例（既有）+ **A17/A18 语义守护 11 例**（ground_truth kind 合法 / 每记录至多一条 verdict 且 expected ∈ {安全,风险,不适用} / 账本计数与实物一致 / 3.3.1 caliber=加密密钥且默安非「假阴性」/ 3.3.2+3.5.5 = 风险且默安非「假阳性」/ 3.7.1 单值合成 + 双 detector 观察 / 3.5.6 open 非风险且非「农业银行」/ 3.7.5 polarity=hit_is_risk / null 清单 = 7 条 / moan_error_rate 无 58% 残留 / doc 账本对齐）。doc 决策变更未 regen pack → CI 红。**教训（R5）**：初版 20 例全查结构量，3.3.1/3.3.2/3.5.5/3.7.1 真值语义漂移全程不报——语义层守护是本次审计后补的 | R11 / G1 / A17 |

---

## 5. 端到端功能测试计划（真实用户路径）

模拟目标用户（非安全专家的开发者，DEC-006）的自助操作路径。

| ID | 用户旅程 | 步骤 | 通过标准 | 需求出处 |
|---|---|---|---|---|
| E2E-01 | **主路径：单命令出报告** | `ampkit baseline <B1.apk> --output out/` | 退出码 0；out/ 含 Markdown+HTML+JSON+SARIF 四产物；矩阵恰 37 行、无 a/b 聚合痕迹；每行含 §8.1+§8.2 全字段；五档计数分母 37；无任何 % KPI | 完成标准 2 / §8.4 |
| E2E-02 | **真值账本回归（验收门1，A17/D22 账本口径）** | 有 gpcclient APK 环境：`ampkit baseline <gpcclient-4.80.1.apk>` | 按 pack `ground_truth_ledger` diff：11 条 `verdict` 逐项与 expected 一致（不一致即 CI 失败）；1 条 `open`（3.5.6）验输出「未定 + 私钥面缺口声明」且不判 safe/risk；2 条 `negative_assertion`（U3/U5）验「不默认判安全」；1 条 `methodology_reference`（3.5.2）不参与 diff；3 条 findings 撤回推断负向断言（R1/R2/R3）不复现。期1 22 covered 项中有账本的 11 项（10 verdict + 1 open）逐项断言，其余 11 项只验出表与档位合法性（不断言 verdict 值）。⚠️ 初版「22 项全部一致」混同 covered 数（能力）与有真值数（回归预算），已按 D22 修订 | 验收门 1（修订）/ §10 / 完成标准 3、5 |
| E2E-03 | 默安错判的纠正与撤回验证 | 同 E2E-02 输出 | **3 项纠正**：3.7.1 = 风险（`print(access_token)` 经 pub 源码命中，非 logcat）；3.7.5 = 不适用（`_kDart*` 5 符号 + method_variant 文案 + MASTG 外部依据）；3.5.4 = 风险（NSC 经资源 ID 解析 `res/4u.xml` 命中 cleartext=true）。**2 项撤过度纠正**：3.3.2 / 3.5.5 = 风险 + 三方归属标注（与默安同向非纠正，§6.6 标注不过滤）。**2 项未定/未闭环**：3.3.1 = 安全（caliber=加密密钥，V1 appSecret 出现在漏洞清单第②章而非本矩阵行）；3.5.6 = 未定（未闭环）（.cer = 华为 CBG 公钥 safe artifact + 私钥面缺口声明，不判 safe/risk） | §1.1 / 完成标准 4 |
| E2E-04 | 「安全」结论可复核 | 审查 E2E-01/02 报告中每个「安全」行 | 每行带 absence_witness 搜索范围（ABI/扩展名全集/层/依赖数），第三方可按范围复跑验证；3.5.6 行区分公钥证书（safe artifact，不触发风险）与私钥材料（风险）；**中文产物（MD/HTML/JSON）grep 不到无 witness 的「安全」**；⚠️ SARIF 无中文「安全」字面量，grep 不适用——SARIF 按 schema 字段校验（result/level/kind 映射保证 floor/proxy/未检测不产生 safe 语义结论） | 验收门 2 / §6.1 / 完成标准 6 |
| E2E-05 | **混淆 Flutter APK 旅程** | `ampkit baseline <B2.apk>` | dart_surface=failed 声明在案；`apk_zip` 命中的凭据仍报风险（非对称规则用户可见效果）；受影响项 = 未检测 + 原因；不出现「因 Dart 面失败整单 37 项未检测」的过度降级（covered 数不得低于非对称规则预期） | §6.7「为什么不能全部必需」/ D16 |
| E2E-06 | **非 Flutter APK 旅程（C5）** | `ampkit baseline <B3.apk>` | 同样产出 37 行报告；dart/pub 面 = not_applicable 且逐面三态列出；3.7.5 = covered（查 `__stack_chk_fail`）；无任何项因 Flutter 面缺席判未检测 | C5 / §6.8 / 完成标准 12 |
| E2E-07 | 离线旅程 | **私网镜像不可达、公网可达**（阻断 `pub.cai-inc.com`，保留 `pub.dev`）跑 B1 | `PubFetcher.errors` 记录到报告；3.7.1 敏感日志 detector 中私有依赖部分未检测；开源依赖经 `_PUB_MIRROR_HOSTS` fallback 从 `pub.dev` 拉取成功；其余项正常。⚠️ 不得用「全断网」——那会连 fallback 一起断掉，与 §6.3「开源依赖仍可拉」的期望矛盾；全断网形态由 UT-05e（mock errors）覆盖 | §6.3 行4 |
| E2E-08 | scan 缓存缺失旅程 | 未跑 `ampkit scan` 直接 `ampkit baseline` | 明确提示先跑 scan 或复用缓存（不静默）；jadx_semgrep=failed；正面命中项不受阻塞 | E1 / R12 |
| E2E-09 | **C4 主功能零变化（验收门）** | 合并前后各跑 `ampkit scan <同一APK>` | 两次输出**字节级一致**（产物 diff = 空）；`pipeline.py:1509-1515` is_security 过滤行为不变；3 个 dormant 场景仍不进漏洞报告。⚠️ L5：若产物含 volatile 字段（scan_id / 时间戳 / 绝对路径），「字节级一致」定义为**归一化后**字节级一致——归一化字段清单入库（golden 规范的一部分），清单之外的任何 diff 都算 C4 破坏 | C4 / 完成标准 9 |
| E2E-10 | **可重放性（验收门 4）** | 同一 APK 连跑两次 baseline | 两次全部产物字节级一致（期1 无 LLM 应天然满足，volatile 归一化同 E2E-09）；期3 LLM 项按验收门4 原口径：JSON 记录 model + prompt hash，**不要求档位可重放**（LLM 非确定性，门4 本就豁免 LLM 档；「档位仍可重放」是初版计划严于验收门的私加断言，M6 已删） | 验收门 4 |
| E2E-11 | floor/proxy 项的用户可读性 | 审查报告 3.6.x / 3.4.4-5 / 3.1.7 行 | floor 行 = 未检测 + 原因具体到「需服务端策略/账号/第二台设备/运行时内存」，无「安全」；3.1.7 行含有效性口径显式文案 + proxy_strength=medium；「仍需人工 7」计数与 §8.4 一致 | §6.4 / §5.2 / R7 / §8.4 |
| E2E-12 | 部署树工具解析 | 在 Linux 部署树（`.tools/` 含 aapt2/apksigner/apktool）跑 E2E-01 | 全部工具经 find_*() 解析成功；`grep -rE 'Library/Android/sdk\|/usr/local/(bin\|opt)/' ampkit_static/baseline/ tests/` 零命中（**范围含测试代码与夹具构建脚本**，§7.3 红线1；docstring 引用禁项字面量同样算命中——grep 无法区分文档与代码，源码须整体 grep-clean）。⚠️ `/opt/homebrew/bin` **不在禁止清单**：它是 DEC-032 解析链的合法末级 mac dev fallback（与 `find_jadx()` 样板一致），仅允许以 finder 链最后一个字面量的形式出现 | R1 / DEC-032 / 完成标准 8 |
| E2E-13 | 加壳 APK 旅程 | `ampkit baseline <B4.apk>` | 3.1.3 = **安全**（加壳 → 壳特征/加密 DEX 命中 = hit_is_safe 正面命中，任一面即定案，§6.7）；W1_dex_unpacked=false → 全部 DEX 面项（3.3.2/3.4.x/3.5.1-3/3.5.5/3.7.1、presence 六项的 smali 面）未检测 + 退化声明；elf/apk_zip 面项照常出结论。**变体（未知壳）**：壳特征清单不识别的壳仍由 DEX 魔数 ≠ `dex\n035\0` 加密 blob + apktool 反编译失败**双源**判「有壳」→ 安全（§4 dex 面；slice1 既有 `test_invalid_dex_magic_marks_packed` 已证）；仅当双源均无法定案 → 未检测，**任何情况下不得判风险**。「风险（防护缺失）」只出现在未加壳且 W 前置全满足时，附清单版本+条目数（R10②④） | §6.3 行2 / §6.7 / R10 |
| E2E-14 | 大文件/公网入口兼容 | 经 nginx 入口上传 93 MB gpcclient 触发 baseline（若 webapp 接入） | 256m 限制内正常；超时配置（600s）覆盖 apktool 长耗时面 | DEC-033（若适用） |

---

## 6. 验收门 → 测试映射（需求 §9.3 + §16 完成标准全覆盖）

| 验收门 / 完成标准 | 覆盖测试 |
|---|---|
| 门1（账本口径，A17/D22）/ 标准3：真值账本全部一致 | E2E-02、E2E-03 |
| 门2 / 标准6：安全结论带 witness；floor 无「安全」 | UT-11a、UT-12a、E2E-04、E2E-11 |
| 门3：floor/not_applicable 带具体原因 | UT-12a、UT-12b、E2E-11 |
| 门4：可重放（LLM 档记 model+prompt hash） | E2E-10、IT-15 |
| 门5 / 标准7：五档分开计数，proxy/structural 不混入 | UT-14b、E2E-01 |
| 标准1：pack 37 条全字段 + 分类无洞 | UT-01a~e、IT-16 |
| 标准2：单命令四格式 37 项 | UT-14a/c、IT-03、E2E-01 |
| 标准4：默安错判处置（3 纠正/2 撤/2 未定） | E2E-03 |
| 标准5：3 条负向断言入夹具 | 夹具 A + E2E-02 |
| 标准8：find_*() 无裸路径 | UT-15a/b、slice1 既有、E2E-12 |
| 标准9：scan 输出字节级一致 | E2E-09、IT-11 |
| 标准10：DEC-034 / 注释修正 / CLAUDE.md 补齐 | 文档审查项（PR checklist，非自动化测试） |
| 标准11：非对称规则回归 | UT-08a、IT-06、E2E-05 |
| 标准12：三态回归 | UT-09a、IT-07、E2E-06 |
| 标准13：记录级 polarity 回归 | UT-10a、IT-08 |
| 风险 R1~R12 | R1→UT-15/E2E-12 · R2→UT-02a-b/夹具B-AndResGuard · R3→UT-16a/IT-10 · R4→UT-12c（3.2.1/structural 期4 预留位，期4 前不触发）/ O2 · R5→IT-15(期3开工前先量增量，夹具不通过不接) · R6→§7 扩夹具路线 · R7→UT-13/E2E-11 · R8→开工前置检查(PR 门禁) · R9→IT-01 · R10→UT-04e/IT-04/IT-08 · R11→IT-16 · R12→IT-05/E2E-08 |

---

## 7. 执行策略与 CI

### 7.1 分层执行环境

| 层 | 依赖 | 运行时机 | 预期耗时 |
|---|---|---|---|
| 单元 | 纯 python + tmp_path 微型夹具 | 每次 commit | < 1 min |
| 集成 | 夹具 B 合成 APK（入库）+ mock 外部工具 | 每次 PR | < 10 min（apktool 面最重，可用预构建 smali 缓存） |
| E2E（B 夹具路径） | 夹具 B + 真实工具链（aapt2/apksigner/apktool） | 每次 PR（Linux 部署树 runner） | < 20 min |
| E2E（A 夹具路径，gpcclient 真值） | 本地 APK（repo 外，hash 校验） | 手动 / 发布前 / 有 APK 的机器 nightly | ~30 min |

### 7.2 测试文件规划（沿用既有命名）

```
tests/test_baseline_pack.py            ← UT-01（pack 加载器）
tests/test_baseline_surface_aapt2.py   ← UT-02、UT-03（aapt2_nsc + apksigner）
tests/test_baseline_surface_smali.py   ← UT-04（归属 + 死代码 + presence 清单）
tests/test_baseline_surface_dart.py    ← UT-05、UT-06（dart/pub 薄封装 + regex_eval）
tests/test_baseline_matrix.py          ← UT-07~13（判定引擎，与 slice1 已有 4 例合并归置）
tests/test_baseline_report.py          ← UT-14
tests/test_baseline_verdict_compat.py  ← UT-16、IT-10（not_applicable 与既有链）
tests/test_baseline_integration.py     ← IT-01~13
tests/test_baseline_e2e.py             ← E2E-01~13（A 路径按 APK 存在性 skip）
tests/test_baseline_pack_doc_sync.py   ← 已有，IT-16（不动）
tests/test_baseline_slice1.py          ← 已有（不动，后续按模块拆分归置）
tests/fixtures/                        ← 夹具 A(JSON) + B(构建脚本 + 产物)
```

### 7.3 红线（测试自身的约束）

1. **测试代码同样受 R1 约束**：夹具与 runner 中不得出现裸 mac 工具路径，一律经 `find_*()` 或 env 注入
2. **夹具 A 缺失时 E2E-02 只能 skip 不能假绿**：skip 原因显式打印「gpcclient APK 不在本机」，发布前 checklist 强制人工确认 A 路径已跑
3. **C4 回归（E2E-09）在合并前后各跑一次**，基线产物入库（golden file），diff 为空才可合并
4. **禁止为过测试放宽判定**：真值不一致时修 scanner 不修夹具（夹具 = 一手验证，唯一真值源）
5. R8 前置：开工 PR 之前工作树已提交/开分支，否则回归归因不可行——列为 PR 门禁第一项

### 7.4 已知局限与扩展路线

- 真值仅 12/37 项、1 样本、跨 4 年版本（R6/§10.4）：夹具是**下限不是验收全集**。扩展路线：PLAN-010 的 7 个 APK 逐个补真值，目标每项 ≥3 真值；每补一个样本，E2E-02 矩阵自动扩行
- 夹具 B 丢掉的真实难点（45 MB 混合 DEX、私有 pub 镜像）由 A 路径兜底；B 的 AndResGuard 步骤（E10 方案 a）是 CI 常绿路径对 W5 的唯一覆盖，**不得删**
- 期3（LLM）接入前必须先跑 R5 增量测量：在 12 项真值上验 3.5.2/3.5.3/3.2.2，判不对就不接——这是期3 的开工门，不是期3 的回归测试
