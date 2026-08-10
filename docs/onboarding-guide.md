# AMPKIT 新同事入职指南

> 三层递进：一句话 → 30 秒 → 完整推理与证据。选你需要的深度。
>
> 想看结构化分解？→ [流水线任务分解表](pipeline-task-decomposition.md)（每步的输入/产出/假设/文档链接）
>
> 想看目标树？→ [目标分解树](goal-decomposition-tree.md)（根→子目标→具体操作，可导航）

---

## 一句话

**AMPKIT 是一个 Android APK 静态安全扫描器：研发扔一个 APK 进去，一键拿到一份只列可整改真问题的安全审计报告。**

---

## 30 秒版

**问题**：传统扫描器把"发现了可疑 API 调用"直接当漏洞报，研发收到一堆误报，分不清哪个是真问题。AMPKIT 的核心主张是**"检测事实 ≠ 漏洞结论"**。

**怎么做**：APK 扫进去，经过五步——

1. **aapt2** 提取 Manifest 事实（组件暴露了吗？）
2. **JADX** 反编译 → **Semgrep** 快速定位候选 source/sink/guard
3. **FlowDroid**（主引擎）验证 source 到 sink 是否真的可达
4. **Guard Evaluator** 检查防护是否真正有效（不是看到 `setPackage()` 就算安全）
5. **Judge** 合并所有证据，输出五级 verdict

**关键规则**：只有机器路径 + 无有效 guard 的才进主报告；分析失败、超时、OOM 一律标 `inconclusive`，不能伪装成"安全"；LLM 只做旁注，不改结论。

---

## 完整推理与证据

### 1. 为什么需要 AMPKIT？

现有三种方案各有硬伤：

| 方案 | 问题 | 证据 |
|------|------|------|
| 传统静态扫描器 | 规则命中即漏洞，误报率高 | `01_product_brief.md` §3：看到 exported Activity 或 loadUrl 就报漏洞，研发不知道哪个是真问题 |
| 深层污点分析 | 大 APK 上慢且贵，结果仍需人判断 | `03_system_design.md` §7 DES-004：AppShark 指针分析超时、OOM；`01_product_brief.md` §3：反编译源码行号、Jimple 变量和 DEX 指令不一致 |
| AI 自由调用工具 | 过程不可追溯、不可复现、结论不可审计 | `00_idea_brief.md` §5 ASM-FEAS-003：AI 生成的结构化 Intent 相比固定策略是否带来必要补证价值仍待验证；`10_goal_scope_taint_llm.md` §5：LLM 不应与 FlowDroid/AppShark 被描述成同证据等级的"第四污点引擎" |

AMPKIT 的核心主张（`00_idea_brief.md` §2）：

> 如果系统强制执行"Fact 不等于漏洞、AI 只提出补证 Intent、Worker 留存执行证据、Judge 只按证据准入"，研发无需掌握专业安全测试流程，也能得到可复现、可整改的 confirmed 报告。

**已验证**：`00_idea_brief.md` §6 记录了 2026-07-22 的双夹具实验——漏洞夹具判 `confirmed`，安全夹具判 `false_positive`，命令级复跑通过。

### 2. AMPKIT 是什么？

**产品定义**（`01_product_brief.md` §1）：

> AMPKIT Static M0 是面向企业内部 Android 研发的一键静态安全扫描器：输入本企业自有 APK，系统用 Manifest/资源事实、JADX 反编译、Semgrep 快速模式匹配和 AppShark 定向污点分析形成可追溯证据，再由版本化静态 Judge 剪枝并输出报告。

**输入**：一个企业自有、明确授权审计的 APK（`01_product_brief.md` §4 IN-001）

**输出**：安全审计报告，五级 verdict（`03_system_design.md` §5.2）：

| Verdict | 含义 | 证据要求 | 报告位置 |
|---------|------|---------|---------|
| `proven` | 静态确认漏洞，无有效 guard | 完整机器路径 + guard 评估 | 主报告 |
| `suppressed` | 有路径但 guard 有效阻断 | 路径 + 结构化控制流证明 | 附录 |
| `needs_review` | 有嫌疑但证据不足 | ≥1 引擎发现 + guard seen_not_proven | 主报告独立分区 |
| `heuristic_only` | 仅有启发式证据 | 无机器路径 | 附录 |
| `not_seen` | 未检测到相关代码 | — | 附录 |

**用户**（`01_product_brief.md` §2）：

- 主要用户：企业内部 Android 研发工程师（不需要是安全专家）
- 治理角色：安全工程师（负责审核场景、规则和准入策略）

**使用方式**：

```bash
./ampkit scan your_app.apk --profile static-m2 --output evidence/scan-1
./ampkit scan your_app.apk --profile static-m2 --llm --output evidence/scan-2  # 可选 LLM
```

### 3. 怎么工作？

#### 3.1 整体流水线

```
APK
 │
 ├─ aapt2 ──→ Manifest/暴露面事实（组件、权限、intent-filter）
 │
 ├─ JADX ──→ Java 反编译源码树
 │            └─ Semgrep ──→ source/sink/guard 锚点（快速定位候选）
 │                              └─ 方法声明锚点 ──→ 可追溯的 app source signature
 │
 ├─ scenario-pack ──→ 版本化 source/sink 模型
 │
 ├─ FlowDroid ──→ 污点路径 / analyzed_no_path / inconclusive（primary taint engine）
 ├─ AppShark ──→ 已支持场景的 secondary path
 │
 └─→ 按 source+sink 双端路由
     └─→ JADX 语句映射（Jimple → Java 文件/行/语句）
         └─→ 嵌套 path 规范化 + 多引擎 UNION 聚合
             ├─→ Judge + 正式 guard evaluator → verdict
             ├─→ 可选 LLM 旁注复核（不改结论）
             └─→ evidence chain + report
```

**推理：为什么是这个顺序？**（`03_system_design.md` §3）

- Manifest 解析和 JADX 可并行，因为它们互不依赖
- Semgrep 必须等 JADX 原子完成，不能边写边扫
- FlowDroid 不等 JADX 源码作为分析输入（它直接分析 APK），但必须等 Selector 冻结规则批次
- 同一 APK 的选定规则在一个 FlowDroid 进程内批量执行，不重复冷启动

#### 3.2 各工具的职责与边界

| 工具 | 做什么 | 不做什么 | 推理 |
|------|--------|---------|------|
| **aapt2** | 解析 Manifest，提取组件/权限/intent-filter 事实 | 不推断 Java 数据流 | Manifest 是攻击面入口，但暴露 ≠ 漏洞（`03_system_design.md` §5.3 入口剪枝） |
| **JADX** | 反编译 DEX → Java 源码，提供展示坐标 | 不保证 100% 反编译；行号不是稳定 ID | JADX 官方明确无法保证 100% 成功反编译（`03_system_design.md` §7 DES-002） |
| **Semgrep** | 快速模式匹配，发现 source/sink/guard 锚点 | 不声称跨函数数据流可达性 | Semgrep CE 分析范围是单函数；跨函数/跨文件污点属于 Code 专有引擎（`03_system_design.md` §7 DES-003） |
| **FlowDroid** | 主污点引擎，验证 source→sink 是否可达 | 不用 LLM 补写路径 | 14 个 taint-required 场景全部运行 FlowDroid，不再以 Semgrep 命中作门控（`10_goal_scope_taint_llm.md` §4.5） |
| **AppShark** | 已支持场景的 secondary 引擎 | 未配置规则不阻塞 FlowDroid | 降级为 secondary，只覆盖 B01/B02/C01（`11_tool_llm_orchestration.md` §2） |
| **source mapper** | Jimple 路径节点 → JADX 文件/方法/语句定位 | 正则猜行不能标 statement 精度 | 不同引擎坐标体系不同，必须做确定性映射（`03_system_design.md` §4.2） |
| **guard evaluator** | 验证防护是否真正有效 | 通用 guard pattern 不得证明防护有效 | sanitizer 调用不一定证明返回值被使用、分支 fail-closed 或 guard 支配 sink（`01_product_brief.md` §10 RISK-003） |
| **Judge** | 合并所有证据，输出最终 verdict | 不执行动态验证 | 唯一结论所有者，但保守：永远不删真阳性（`README.md` 核心原则） |
| **LLM（可选）** | 复核已有证据包，给语义意见 | 不创建 finding、不改 verdict、不进入 UNION | 旧的 LLM 交叉验证会重复读取同一批源码且不构成独立证据，已从主流程移除（`10_goal_scope_taint_llm.md` §5） |

#### 3.3 关键设计原则与推理

**原则 1：廉价事实筛选昂贵深扫**

- **做法**：Semgrep 快速定位候选 → FlowDroid 精确验证可达性
- **推理**：单纯 Manifest 或危险 API 规则误报高；只使用深度污点分析又在大 APK 上消耗大量时间和内存（`01_product_brief.md` §3）
- **证据**：`03_system_design.md` §5.3 快扫门控——coverage 完整时按场景条件选择深扫；任何关键解析降级执行 `force_deep` 或 `inconclusive`

**原则 2：稳定坐标 ≠ 展示行号**

- **做法**：finding identity 用 `APK SHA-256 + 类/方法签名 + 引擎锚点`，JADX 行号只用于展示
- **推理**：JADX 明确不能保证 100% 反编译，版本、选项、内联与混淆会改变生成行；AppShark 规则与输出基于 Jimple 方法签名、SSA 变量和 call site（`03_system_design.md` §4.2）
- **证据**：`03_system_design.md` §7 EXP-004——相同 APK 用两组 JADX 展示参数运行，finding_id 不变

**原则 3：guard 必须证明有效**

- **做法**：看到 sanitizer 调用 ≠ 防护有效。Guard 评估必须证明 5 项证明义务（缺一不可）：
  1. 受污染值进入了校验（不是随便一个变量被检查）
  2. 校验结果控制了分支（if/else 的条件依赖校验结果）
  3. 拒绝分支是 fail-closed（校验失败时不会继续执行到 sink）
  4. 允许列表不是攻击者可控的（不能是外部输入决定的）
  5. guard 支配 sink（无论走哪条路，guard 都在 sink 之前）
- **推理**：sanitizer 调用出现不代表返回值被使用或 guard 支配 sink（`01_product_brief.md` §10 RISK-003）
- **证据**：`03_system_design.md` §7 EXP-002——safe/vulnerable/guard-ignored/错误分支四夹具验证，四者正确区分才允许 guard 自动 suppress

**原则 4：失败不能伪装成安全**

- **做法**：timeout/OOM/解析降级 → `inconclusive`，不能输出"未发现风险"
- **推理**：任何超时、解析降级或规则不完整都显式变成 `inconclusive`，不能伪装成"未发现风险"（`01_product_brief.md` §3）
- **证据**：`04_acceptance_plan.md` PAC-003——当 JADX 解析降级、Semgrep parse error 超阈值或 AppShark 超时/OOM 时，报告产生 `degraded`/`inconclusive` 与 coverage gap

**原则 5：LLM 只做旁注**

- **做法**：LLM 不创建 finding、不改 verdict/confidence、不进入 UNION 聚合
- **推理**：旧的 LLM first pass + Gap pass + cross-validation 三段会重复读取同一批源码且不构成独立证据（`10_goal_scope_taint_llm.md` §5）
- **证据**：`11_tool_llm_orchestration.md` §3 关键变化 6——收敛为一次 reviewer，输出挂到工具 finding 的 `llm_semantic_reviews`，不参加聚合和定级

### 4. 覆盖范围怎么理解？

#### 4.1 11 层 70 项检测矩阵

AMPKIT 把 Android 安全检测分成 11 层共 70 项（`09_coverage_taxonomy.md`）：

| Layer | 名称 | 项数 | 示例 |
|-------|------|------|------|
| A | Manifest 攻击面 | 10 | exported 组件无保护、debuggable=true |
| B | 组件间通信 | 6 | DeepLink→WebView、Intent 重定向 |
| C | Content Provider | 7 | SQL 注入、路径穿越 |
| D | WebView 安全 | 6 | JS 接口暴露、SSL 错误绕过 |
| E | 密码学 | 9 | 硬编码密钥、弱算法、ECB 模式 |
| F | 网络安全 | 6 | HTTP 明文、TrustManager 绕过 |
| G | 数据存储 | 7 | 外部存储敏感数据、日志泄露 |
| H | 代码注入 | 6 | 命令注入、反射注入、反序列化 |
| I | 运行时保护 | 5 | 缺少 root 检测、截图防护 |
| J | 第三方 SDK | 4 | 漏洞版本、过度权限 |
| K | 隐私合规 | 4 | 敏感权限、设备指纹 |

#### 4.2 14 个必须污点分析的项目

**推理**：原 taxonomy 把 B/C/H 共 19 项全部标成 taint-path，语义过宽。按漏洞成立条件重新划分（`10_goal_scope_taint_llm.md` §4）：

- **必须有 source-to-sink witness**：14 项（B01-B03/B05, C01-C04, H01-H06）→ 映射到 13 个 scenario（C02/C03 共用 `android.provider-sql`）
- **结构/能力暴露**：4 项（B04/B06/C06/C07）→ 污点可增强但不是必需条件
- **Manifest**：1 项（C05）→ 核心 witness 是组件暴露与权限配置
- **可选 taint 增强**：G02/G05/K03/K04 等 → 提高置信度，但基础 finding 还依赖数据分类

**当前实现事实**（`10_goal_scope_taint_llm.md` §4.5）：

> 当前 14 个 taint-required 项均已映射到显式 scenario，并同时具备版本化 FlowDroid source 与 sink signature；AppShark 仍只覆盖 B01、B02、C01，作为 secondary engine。

`scenario-pack.json` 当前共 28 个场景，覆盖 11 层 70 项的不同检测需求。

#### 4.3 两个"覆盖范围"不能混为一谈

**推理**：仓库存在两个不同集合，不能互相替代（`10_goal_scope_taint_llm.md` §2）：

- **70 项内部 taxonomy**（`09_coverage_taxonomy.md`）：工程内部检测目录
- **37 项用户清单**（`覆盖范围.md`）：用户给出的测试项目

"70/70 resolved" 只表示目录项都有配置，**不等于** 70 项漏洞都已确认，也**不等于**用户 37 项清单已全覆盖。

**证据**：`10_goal_scope_taint_llm.md` §2.1 的 crosswalk 表明——37 项中 4 项 `unsupported`，4 项 `dynamic/business_required`，多项 `partial`。例如：应用完整性检测、签名校验、DEX 加密、Native 加固等目前没有对应 detector。

#### 4.4 四个覆盖口径（必须分开报告）

| 口径 | 回答的问题 | 可接受证据 | 不得推导 |
|------|-----------|-----------|---------|
| Catalog resolution | 目录项是否有配置？ | taxonomy、Manifest/Semgrep 完成性 | 漏洞已证明 |
| Detector configuration | 所需检测器、source/sink 模型是否存在？ | 版本化规则和 scenario 配置 | detector 已成功运行 |
| Analysis completion | 本次 APK 上分析是否完整结束？ | stage status、timeout/OOM/solver diagnostics | `exit=0` 或 `0 path` 自动等于安全 |
| Evidence confirmation | 候选是否达到证据门？ | path/structural/config/absence 对应 witness | LLM 文字说明自动升级证据 |

**推理**（`10_goal_scope_taint_llm.md` §3）：`70/70 resolved` 只属于第一行。完整覆盖声明必须同时给出后面三行，至少包括配置缺口数、实际运行/超时/OOM 数、taint candidate 数和机器路径确认数。

### 5. 关键概念速查

#### 5.1 Profile 演进

| Profile | 场景 | 版本 | 说明 |
|---------|------|------|------|
| `static-m0` | deeplink-webview | 1.0.0 | 最小可行切片，1 个场景，2 个夹具验收通过 |
| `static-m1` | + intent-redirect | 1.1.0 | 2 个场景，5 个夹具验收通过 |
| `static-m2` | 11 层 70 项 | 2.0.0 | 全量检测，FlowDroid primary，LLM 可选复核 |

#### 5.2 Finding 的稳定身份

```text
finding_id = hash(
  APK_SHA256 + scenario_id + source.semantic_anchor + sink.semantic_anchor + rule_pack_major
)
```

JADX 行号**不参与** finding identity。换一个 JADX 版本或参数，行号可能变了，但 finding 不变。

#### 5.3 项目代码结构

```
ampkit_static/           # 主程序（Python 3.11+）
├── cli.py               # CLI 入口：./ampkit scan <apk>
├── pipeline.py          # 扫描主流程编排
├── scenario_pack.py     # 场景包加载器
├── guard_evaluators.py  # Guard 评估器
├── flowdroid_adapter.py # FlowDroid 污点分析适配器（primary）
├── signature_discovery.py # 方法声明锚点 → Soot source
├── source_mapper.py     # Jimple → JADX 映射
├── llm_adapter.py       # 可选 LLM 复核器
├── union_aggregator.py  # 多引擎 UNION 聚合器
├── evidence_chain.py    # 证据链 + Verdict 分级
└── full_validation.py   # 全量验证

rules/                   # 检测规则
├── semgrep/             # Semgrep YAML 规则（96 条）
└── appshark/            # AppShark JSON 规则

prototype/               # 夹具 APK（用于验证）
scripts/                 # 验收/验证脚本
specs/                   # 规格文档
tests/                   # 单元测试
scenario-pack.json       # 场景包配置（当前: static-m2@2.0.0, 28 个场景）
```

### 6. 必须记住的铁律

| 铁律 | 违反的后果 | 证据来源 |
|------|-----------|---------|
| **检测到 ≠ 漏洞** | API 命中当结论 → 误报泛滥 | `01_product_brief.md` §3 |
| **0 path ≠ 安全** | 分析失败伪装成安全 → 漏洞被掩盖 | `04_acceptance_plan.md` PAC-003 |
| **guard 出现 ≠ 防护有效** | 看到 sanitizer 就抑制 → 真阳性被误删 | `01_product_brief.md` RISK-003 |
| **LLM 说可达 ≠ 机器路径** | LLM 文字当证据 → 不可重放、不可审计 | `10_goal_scope_taint_llm.md` §5 |
| **70/70 resolved ≠ 70 个漏洞确认** | 配置完成当安全确认 → 虚假安全感 | `10_goal_scope_taint_llm.md` §3 |
| **行号变了 ≠ finding 变了** | 行号当 ID → 结果不可复现 | `03_system_design.md` §4.2 |

### 7. 复述检查清单

读完这份文档后，试着回答以下问题。如果都能答上来，说明你已经理解了 AMPKIT：

- [ ] AMPKIT 解决什么问题？为什么传统扫描器不够用？
- [ ] 一个 APK 扫进去，经过哪些步骤？每步做什么？
- [ ] Semgrep 和 FlowDroid 的分工是什么？为什么不能只用 Semgrep？
- [ ] 什么情况下一个 finding 会判 `suppressed`？需要满足什么条件？
- [ ] 为什么 JADX 行号不能作为 finding 的稳定 ID？
- [ ] LLM 在 AMPKIT 中的角色是什么？它不能做什么？
- [ ] "70/70 resolved" 意味着什么？不意味着什么？
- [ ] 四个覆盖口径分别回答什么问题？
- [ ] 如果 FlowDroid 超时了，应该怎么处理？能不能说"安全"？
- [ ] guard 评估的 5 项证明义务是什么？

### 8. 驾驭 AI，而不是信任 AI

读完上面所有内容，你脑子里可能已经形成了一个理解。现在的问题是：**这个理解有多少是你真的懂的，有多少是 AI 说了你就信了？**

#### 8.1 先给自己分类

对这份文档里的每个知识点，诚实地给自己打标签：

| 标签 | 含义 | 你心里的信号 |
|------|------|-------------|
| **✅ 真懂了** | 能用自己的话解释清楚，能举出反例，能回答追问 | "如果别人问为什么，我能现场推导" |
| **🌫️ 大概对但说不清** | 方向对，但细节模糊，追问就卡住 | "我好像理解，但让我复述就磕巴" |
| **🤷 暂时信了** | AI 说了，我看了，没发现矛盾，但完全没有独立验证 | "我凭什么信这个？我没验证过" |

**我的自评**（写这份文档的 AI 自评）：

| 知识点 | 自评 | 理由 |
|--------|------|------|
| 流水线步骤和顺序 | ✅ | 逐条对照了 `pipeline.py` 和 `03_system_design.md` §3 |
| 各工具的职责边界 | ✅ | 逐条对照了 `11_tool_llm_orchestration.md` §2 的表格 |
| Verdict 分级逻辑 | ✅ | 对照了 `03_system_design.md` §5.2 和 `evidence_chain.py` |
| Guard 5 项证明义务 | ✅ | 对照了 `guard_evaluators.py` 和 `03_system_design.md` §5.3 |
| FlowDroid nocallbacks fallback | 🌫️ | 知道有这个机制，但没读过 fallback 代码的完整分支逻辑 |
| Source mapper 的消歧细节 | 🌫️ | 知道内部类/重载/字面量需要消歧，但没手动验证过消歧是否正确 |
| 70 项 taxonomy → 28 个 scenario 的映射 | 🤷 | 读了 `scenario-pack.json` 确认有 28 个场景，但没逐条验证每个 Layer 的每一项是否都有对应场景 |
| 用户 37 项清单 crosswalk 的具体映射 | 🤷 | 复述了 `10_goal_scope_taint_llm.md` §2.1 的结论，但没独立验证每个 partial/unsupported 的判定 |
| AppShark 3 个补丁的完整效果 | 🤷 | 知道有 ExitTrap/newFunctionSignature/AnalysisLoop，但没读过补丁代码 |

**你的自评应该不一样**——你刚读完，很多可能是 🤷。这正常。关键是知道哪些是 🤷，然后去验证。

#### 8.2 理解到什么程度算"够了"？

好的标准不是"全懂了"，而是：

| 维度 | 及格线 | 说明 |
|------|--------|------|
| **1. 任务拆块** | 能把 AMPKIT 的任务拆成 4-5 个块，每块一句话说清 | 不是背流水线步骤，而是理解"为什么分成这几块" |
| **2. 每块的策略** | 每块能用一句话说清采用了什么策略 | 比如"采集事实"的策略是"廉价工具先筛，昂贵工具后验" |
| **3. 高风险和假设** | 能指出至少 3 个高风险点或强假设 | 不是 AI 告诉你的那 3 个，是你自己觉得最不靠谱的那 3 个 |

**参考答案**（但你应该自己先想）：

| 维度 | 参考答案 |
|------|---------|
| 任务拆块 | ① 采集事实（aapt2+JADX+Semgrep）② 验证可达性（FlowDroid+AppShark）③ 保守裁决（Guard+Judge）④ 输出报告 ⑤ 覆盖管理 |
| 每块策略 | ① 廉价先筛→昂贵后验 ② 双引擎取并集，不互相否决 ③ 5 项证明义务缺一不可，失败不伪装安全 ④ 证据链可追溯，LLM 只做旁注 ⑤ 四口径分开报告 |
| 高风险点 | ① FlowDroid 大 APK 可能 NPE/超时 ② Guard 评估的"证明有效"在复杂控制流下可能漏判 ③ LLM 旁注可能被误读为背书 ④ 70/70 resolved 容易被误读为"70 个漏洞都确认了" |

#### 8.3 如果只检测三件事确认你没跑偏

**检查点 1：拿出一个 APK，你能说出扫描的每一步会产出什么吗？**

- 及格：能说出"aapt2 产出 Manifest 事实 → JADX 产出源码 → Semgrep 产出锚点 → FlowDroid 产出路径 → Judge 产出 verdict"
- 不及格：只能说出"扫描 APK 然后出报告"

**检查点 2：有人问你"为什么不能只用 Semgrep？"你能反驳吗？**

- 及格：能说出"Semgrep 只做单函数匹配，不能验证跨函数的 source→sink 可达性；只有 FlowDroid 才能出机器路径"
- 不及格：只能说"因为文档这么说的"

**检查点 3：如果 FlowDroid 超时了，报告里应该怎么写？**

- 及格：能说出"标 `inconclusive`，不能写'未发现风险'，不能把 0 path 当安全"
- 跑偏：说"没有路径说明没有漏洞"或"标安全"

#### 8.4 如果理解错了，怎么定位偏在哪里？

理解出错通常有两种模式：

| 模式 | 特征 | 修正方式 |
|------|------|---------|
| **思路偏了** | 理解了错误的目标，但逻辑自洽 | 回到"为什么"——问"这一步存在的目的是什么？如果去掉它，哪里会出问题？" |
| **没看见约束** | 知道目标但漏了关键限制条件 | 回到"不能做什么"——每个工具表格里都有"不做什么"列，每个原则都有"违反后果" |

**定位模板**：

```
我原以为 [X]，但实际是 [Y]。
偏在 [哪一步/哪个子目标]。
原因是 [没看见约束/误解了目标/混淆了两个概念]。
修正：读 [具体文档] 的 [具体章节]。
```

**示例**：

```
我原以为 Semgrep 发现了 source 和 sink 就能确认漏洞，
但实际是 Semgrep 只能定位候选，不能证明跨函数可达性。
偏在 G1.2 验证可达性——我把"定位"当成了"证明"。
原因是没看见 Semgrep 的"不做什么"约束（单函数分析）。
修正：读 03_system_design.md §7 DES-003。
```

#### 8.5 驾驭 AI 的核心原则

1. **AI 说的每一句，问"我凭什么信？"**——如果答不上来，标记为 🤷，去找源文档验证
2. **AI 跳过的地方，往往是最危险的地方**——如果 AI 说"这个不重要"或"略过细节"，那恰恰是你需要自己验证的
3. **AI 的自信程度 ≠ 正确程度**——AI 写得越流畅，你越要警惕，因为流畅的输出更容易让你放松验证
4. **用"如果错了，偏在哪里"倒逼自己**——如果你说不出"哪里可能错"，说明你还没真正理解
5. **分类不是为了羞耻，是为了精准补课**——知道自己 🤷 的地方，就知道该读哪个文档的哪一节

---

### 9. 推荐阅读顺序

1. **本文档**：建立全局理解
2. `README.md`：快速上手和命令行用法
3. `00_idea_brief.md`：了解项目起源和核心假设
4. `01_product_brief.md`：产品定义和验收条件
5. `03_system_design.md`：系统设计和数据契约
6. `10_goal_scope_taint_llm.md`：污点分析范围和 LLM 定位
7. `11_tool_llm_orchestration.md`：工具编排和报告契约
8. `ampkit_static/pipeline.py`：核心流水线代码
9. `scenario-pack.json`：当前场景配置

---

*文档版本：2026-08-04 | 基于 AMPKIT v2.0.0 / static-m2@2.0.0*
