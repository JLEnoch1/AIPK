# AMPKIT 目标、覆盖范围、污点场景与 LLM 定位澄清

**Status**: Implemented baseline  
**Date**: 2026-08-03  
**Supersedes**: “70/70 resolved = 70 项证据覆盖”以及“LLM 是形式化污点引擎”的口径  
**Does not replace**: M0/M1 冻结夹具和历史验证记录

## 1. 产品目标

AMPKIT 的目标是：

> 对明确授权的 Android APK 执行可重放的静态安全分析，把 Manifest、JADX、
> Semgrep、FlowDroid、AppShark 和可选 LLM 产生的不同强度证据分开记录，
> 对可定位风险给出保守 verdict、证据缺口与修复建议。

它不是：

- “70 个目录项都有一行结果”就等于应用安全或漏洞召回率 100%；
- 用 source API 和 sink API 同时出现替代跨过程数据流证明；
- 让 LLM 从整包源码自由推断后，把回答当作 FlowDroid/AppShark 路径；
- 对 native、Flutter AOT、强壳、动态加载、反射和后端业务逻辑承诺完整覆盖；
- 在没有运行时验证时声称漏洞已经动态可利用。

静态最高证据等级仍为 `proven`。只有机器可重放的数据流 witness、入口暴露、
分析完整性和结构化 guard 证明均满足时，才能进入该等级。

## 2. 两份“覆盖范围”必须分开

仓库当前存在两个不同集合，不能互相替代：

1. `覆盖范围.md`：用户给出的 37 个测试项目，包含逆向防护、内存数据、
   会话策略、Native 堆栈保护和 Janus 等项目。
2. `09_coverage_taxonomy.md`：工程内部 11 层、70 项静态检测目录，重点是
   Manifest、ICC、Provider、WebView、密码学、网络、存储、注入、运行保护、
   SDK 和隐私。

70 项 taxonomy 不是 37 项需求清单的超集。例如：

- 会话过期、认证失败锁定、登录设备绑定目前没有静态 detector；
- 应用完整性、签名自校验、DEX 加密、Native 加固、Native 反调试和 Janus
  没有完整对应项；
- 内存明文敏感数据和“敏感数据明文传输”需要数据分类与路径证据，不能由
  普通 API pattern 代替；
- Activity/Service 拒绝服务与动态注册全局 Receiver 没有准确对应项。

因此当前可声明的是“70 项内部静态目录已配置规则/事实映射”，不能声明
“用户 37 项清单已全覆盖”。后续若以 37 项清单作为验收范围，必须建立显式
crosswalk，并为每个项目标记 `covered / partial / unsupported / dynamic_required`。

### 2.1 用户 37 项清单 crosswalk

状态含义：

- `covered`：当前存在与原项目语义基本一致的静态 detector；
- `partial`：只覆盖配置、API pattern 或部分变体，不能满足原项目的完整结论；
- `unsupported`：当前没有对应 detector；
- `dynamic/business_required`：仅凭 APK 静态分析不能可靠回答。

| 用户项目 | 当前映射 | 状态 | 主要缺口 |
|---|---|---|---|
| 3.1.1 应用完整性检测 | — | unsupported | 无完整性自检/篡改检测规则 |
| 3.1.2 应用签名校验 | — | unsupported | 无签名自校验与签名方案审计 |
| 3.1.3 DEX 代码加密程度 | — | unsupported | 无壳/加密强度识别 |
| 3.1.4 DEX 动态调试检测 | I02 | partial | 只检查 Java debugger pattern/缺失，不验证绕过 |
| 3.1.5 Native 代码加固 | — | unsupported | 无 ELF/加固强度分析 |
| 3.1.6 Native 动态调试检测 | — | unsupported | 无 ptrace/anti-debug Native 分析 |
| 3.1.7 动态注入检测 | — | dynamic/business_required | 静态 APK 不能证明运行时注入防护有效 |
| 3.1.8 模拟器检测 | I05 | partial | 只检查常见 Java pattern/缺失 |
| 3.1.9 Root 环境检测 | I01 | partial | 只检查常见 Java pattern/缺失 |
| 3.2.1 内存明文敏感信息 | — | dynamic/business_required | 需要数据分类和运行时内存证据 |
| 3.2.2 SQLite 存储敏感信息 | G03/G04 | partial | 识别外部 DB/硬编码口令，不检查 DB 内容 |
| 3.2.3 SharedPreferences 明文敏感信息 | E08/G01 | partial | 依赖键名/API pattern，无法完整分类业务数据 |
| 3.3.1 密钥硬编码 | E01-E03 | covered | 仍受混淆、资源文件和 native 覆盖限制 |
| 3.3.2 未合理配置加密算法 | E04-E09 | partial | pattern 已配置，组合语义仍需上下文复核 |
| 3.4.1 Provider 目录遍历 | C04 | partial | 已有机器 source/sink 模型；仍需更多真值样本覆盖路径规范化变体 |
| 3.4.2 Provider SQL 注入 | C01-C03 | partial | selection/projection/sortOrder 均有机器模型；业务 SQL 封装仍需扩充模型 |
| 3.4.3 导出 Provider 数据泄露 | C05/A04 | covered | 静态结论限于 exported/permission 配置 |
| 3.4.4 导出 Activity 拒绝服务 | — | unsupported | 无崩溃输入/异常路径 detector |
| 3.4.5 导出 Service 拒绝服务 | — | unsupported | 无崩溃输入/异常路径 detector |
| 3.4.6 动态注册全局 Receiver | — | unsupported | B06 Sticky broadcast 不是该项目的等价检测 |
| 3.5.1 ALLOW_ALL_HOSTNAME_VERIFIER | F03 | covered | pattern 证据 |
| 3.5.2 自定义 HostnameVerifier 绕过 | F03 | partial | 需判断 `verify()` 所有分支返回值 |
| 3.5.3 X509TrustManager 绕过 | F02 | partial | 需判断完整证书链校验逻辑 |
| 3.5.4 HTTP 明文通信 | A07/F01/F05 | covered | 不证明具体传输内容敏感 |
| 3.5.5 WebClient 忽略 SSL 异常 | D05 | covered | pattern 证据 |
| 3.5.6 证书明文存储 | — | unsupported | 无证书/私钥资源内容分类 |
| 3.5.7 敏感数据明文传输 | F01 + K/G 线索 | partial | 缺少敏感数据到网络 sink 的分类路径 |
| 3.6.1 登录设备绑定 | — | dynamic/business_required | 依赖账号、服务端和业务策略 |
| 3.6.2 认证失败后清除本地数据 | — | dynamic/business_required | 依赖认证状态机 |
| 3.6.3 认证失败锁定 | — | dynamic/business_required | 多由服务端策略决定 |
| 3.6.4 会话过期策略 | — | dynamic/business_required | 依赖 token/服务端时效策略 |
| 3.7.1 调试标记关闭 | A06 | covered | Manifest 证据 |
| 3.7.2 备份开关关闭 | A05/G06 | covered | Manifest 证据；备份内容范围需另审 |
| 3.7.3 URL 硬编码 | F05 | covered | pattern 证据 |
| 3.7.4 测试信息泄露 | G05 | partial | 只覆盖日志 pattern，不覆盖全部测试资源 |
| 3.7.5 编译器堆栈保护 | — | unsupported | 需要 Native ELF/build hardening 分析 |
| 3.7.6 Janus 漏洞 | — | unsupported | 需要 APK signature scheme/version 检查 |

按这份 crosswalk，任何汇总都必须按状态分别计数，不能把 `partial` 计作
“完整覆盖”，也不能把 `dynamic/business_required` 的静态无命中写成安全。

## 3. 四个覆盖口径

| 口径 | 回答的问题 | 可接受证据 | 不得推导 |
|---|---|---|---|
| Catalog resolution | 目录项是否有 `hit/not_seen/inconclusive` | taxonomy、Manifest/Semgrep 完成性 | 漏洞已证明 |
| Detector configuration | 所需 detector、source、sink、guard 模型是否存在 | 版本化规则和 scenario 配置 | detector 已成功运行 |
| Analysis completion | 本次 APK 上分析是否完整结束 | stage status、timeout/OOM/solver diagnostics | `exit=0` 或 `0 path` 自动等于安全 |
| Evidence confirmation | 候选是否达到本类漏洞的证据门 | path/structural/config/absence 对应 witness | LLM 文字说明自动升级证据 |

`70/70 resolved` 只属于第一行。完整覆盖声明必须同时给出后面三行，至少包括：

- 配置缺口数；
- 实际运行、超时、OOM、solver exception 和未运行数；
- taint candidate 数、机器路径确认数、完整无路径数与 inconclusive 数；
- pattern/absence 类的搜索范围和解析完整性。

## 4. 哪些项目真正要求污点分析

原 taxonomy 把 Layer B、C、H 共 19 项全部标成 taint-path，语义过宽。
按漏洞成立条件重新划分如下。

### 4.1 必须有 source-to-sink witness：14 项

| Layer | 项目 |
|---|---|
| B · ICC | B01 DeepLink→WebView、B02 Intent 重定向、B03 隐式 Intent 敏感数据泄露、B05 Intent.parseUri 注入 |
| C · Provider | C01 selection SQL 注入、C02 projection 注入、C03 sortOrder 注入、C04 openFile 路径穿越 |
| H · Injection | H01 命令注入、H02 反射注入、H03 不安全反序列化、H04 XXE、H05 Zip Slip、H06 非 Provider SQL 注入 |

这些项目中，Semgrep 的 source/sink 同文件配对最多是 candidate。没有机器路径时：

- FlowDroid/AppShark 完整运行且明确无路径：记录 `analyzed_no_path`；
- timeout/OOM/solver/type error：记录 `inconclusive`；
- 引擎未配置或未运行：记录 `not_analyzed`；
- LLM 认为可达：只增加语义线索，不改成 `static_taint_path`。

### 4.2 结构/能力暴露：4 项

- B04 PendingIntent 伪造；
- B06 Sticky broadcast 滥用；
- C06 Provider `call()` 能力暴露；
- C07 `grantUriPermission` 目标或范围过宽。

这些问题可由对象构造、flags、组件暴露、权限和目标范围成立。污点分析可以
证明攻击者控制或敏感数据影响，但不是所有变体成立的必需条件。

### 4.3 Manifest：1 项

- C05 导出 Provider 无 permission。

该问题的核心 witness 是组件暴露与权限配置，不是 source-to-sink 路径。

### 4.4 可选 taint 增强

G02 外部存储敏感数据、G05 敏感日志、K03 过度采集和 K04 敏感 API 使用等
项目可通过污点路径提高置信度，但基础 finding 还依赖数据分类、授权目的或
配置语义，不能只看数据流。

### 4.5 当前实现事实

当前 14 个 taint-required 项均已映射到显式 scenario，并同时具备版本化
FlowDroid source 与 sink signature；`configured_taint_engine_gaps()` 返回空集。
AppShark 仍只覆盖 B01、B02、C01，作为 secondary engine，不再阻塞其余场景。
Semgrep 命中只负责 candidate 定位和应用方法 source 发现，不再决定 FlowDroid
是否运行。因此“配置完成”与“本次 APK 求解完成”仍须在 coverage 中分别报告。

## 5. LLM 的合理定位

LLM 不应与 FlowDroid/AppShark 被描述成同证据等级的“第四污点引擎”。更准确
的定位是两个受约束角色：

1. **Path reviewer**：消费机器路径和路径节点源码，判断路径是否与场景匹配，
   并逐项审查 guard 证明义务。
2. **No-path triager**：当 source/sink 已命中但路径为 0 时，消费 selector、
   Semgrep facts、FlowDroid/AppShark diagnostics 和锚点源码，区分“完整无流”
   与“传播未完成”，给出 `supported/contradicted/unknown` 语义意见。
旧的第二次全源码 **Gap scout** 与后续 LLM **cross-validation** 会重复读取同一
批源码，且不构成独立证据，已从主流程移除。盲区发现改为可重放的规则/模型迭代：
记录零路径诊断、补 source/sink 模型、加入真值夹具，再由机器引擎复测。

LLM 不负责：

- 生成或伪造机器 taint path；
- 单独产生 `proven` 或 `suppressed`；
- 把 `guard_found=true` 解释为 guard 有效；
- 把未读到的源码解释成“不存在风险”；
- 把模型调用成功解释成整个 APK 分析覆盖完整。
- 改写工具确定的 verdict、confidence、source、sink 或 path。

## 6. LLM 应接收的中间结构

每个 scenario 的 prompt 至少应包含：

```json
{
  "analysis_requirement": "taint_required|structural|pattern_or_configuration",
  "selector": {
    "selected": true,
    "reason": "taint_model_full_scan",
    "coverage_complete": true,
    "required_manifest_all": [],
    "required_manifest_any": [],
    "required_semgrep_kinds": ["source", "sink"]
  },
  "semgrep_facts": [
    {"kind": "source", "rule_id": "...", "anchor": {"path": "...", "line": 45}},
    {"kind": "sink", "rule_id": "...", "anchor": {"path": "...", "line": 120}},
    {"kind": "guard", "rule_id": "...", "anchor": {"path": "...", "line": 118}}
  ],
  "flowdroid": {
    "ran_for_scenario": true,
    "status": "complete|inconclusive|timeout|...",
    "configured_sources": ["..."],
    "configured_sinks": ["..."],
    "scenario_path_count": 0,
    "zero_path_reason": "no_source_to_sink_flow_found|taint_solver_exception|...",
    "diagnostics": {
      "runtime_source_count": 123,
      "runtime_sink_count": 1,
      "callgraph_edge_count": 288881,
      "attempts": []
    }
  },
  "appshark": {
    "ran_for_scenario": true,
    "status": "complete|inconclusive|...",
    "rule_processed": true,
    "scenario_path_count": 0
  }
}
```

源码上下文应优先使用这些 fact/path 的精确文件，再扩展到调用者、被调用者和
guard 方法；不应只按正则挑选最多 30 个任意文件。

## 7. Judge 与 LLM 的关系

即使两个 taint engine 都没有 path，Judge 也不应“无输入”。它至少消费：

- Manifest/ComponentsInfo 暴露事实；
- Semgrep source/sink/guard facts；
- selector 决策和 coverage；
- FlowDroid/AppShark 的完成状态与零路径原因；
- LLM 的受约束语义意见。

准入规则：

| 机器证据 | LLM 意见 | 允许 verdict |
|---|---|---|
| 完整机器路径 + 正式 guard evaluator 未证明防护 | 任意 | 可进入 `proven`，仍需满足暴露面和完整性 |
| 完整机器路径 + 正式 guard evaluator 证明有效 | 任意 | `suppressed` |
| source/sink facts + 无路径 + 引擎未完成 | 支持可达 | `needs_review` 或 `heuristic_only`，并保留 `inconclusive` gap |
| source/sink facts + 完整无路径 | 支持可达 | 语义冲突，保留 candidate，不计 path |
| 无源码/无锚点/解析降级 | 任意 | 不得给安全负结论 |

## 8. 完成标准

本澄清目标完成后，后续工程验收必须分别证明：

1. 37 项用户清单与 70 项 taxonomy 的 crosswalk 已建立，并在代码/报告中
   机器化输出状态；
2. 70 项目录 resolution 与 evidence coverage 分开报告；
3. 14 个 taint-required 项均有 source/sink 定义和可执行 engine 配置，或明确
   标为 `unsupported/not_analyzed`；
4. 每次 0 path 都有可机读原因；
5. LLM prompt 在有路径和无路径两种情况下都注入中间结构；
6. LLM 输出不进入 finding UNION，且不能改变 verdict/confidence；
7. source/sink/path 定位准确性使用带真值样本评估 file、line、signature 和 reachability，
   在完成评估前不发布准确率百分比。

当前第 3、5、6 项已由配置校验、全扫描 selector、单次有界 reviewer 和
非权威附注约束实现。其余项目仍按每次扫描的 stage completion 与真值回归验收，
不以“配置存在”代替“真实召回完整”。
