**文档标题**：AMPKIT 项目---输出文档 v1 核心设计 本质 观察、推演、行动、反馈  状态空间搜索系统 /灰盒

**文档身份**：输出文档
**文档定位** :  解决产品定位模糊 pipeline确认 以及MVP选择场景/链路闭环内容 在这把思考过程/判断留痕输出到隔壁
需求文档/技术文档/博客

**昨日任务**：已解决产品定位 

**今日任务**：

- [ ] 文档/blog框架模板
- [ ] blog填充 
- [ ] 产品/MVP
- [ ] 思考/判断/选择写入
- [ ] 1确定以场景为覆盖范围/图谱为覆盖范围x/我的前面那个覆盖范围的标准是什么
  2.确定MVP场景方案构建
- [ ] 通过3个文档，拿PRD得到需求文档结构，统一

------

[TOC]

```
### 1. 需求文档
回答：
- 为什么做
- 给谁用
- 解决什么问题
- 本期做什么
### 2. 技术方案文档
回答：
- 系统怎么设计
- 模块怎么拆
- 数据怎么流转
- 为什么选这个方案
```

整理层面
判断

```
产品定位
判断1.是否是做一个加以约束有观察，攻击，反馈的渗透机器人。
判断2.是否以场景作为最小覆盖单元是更加适合这个产品的选择。
判断3.ai行为不需要人约束校验，行为要留痕。
判断4.judge判断失败不是为了归因，是减少把环境因素归因为漏洞不存在。
判断5.judge存在4种可能，漏洞存在输出报告，环境因素重试，漏洞误报，漏洞无法证实存在或不存在。
判断6.报告目的展示以安全视角确实有理有依据让研发修复。
pipeline
判断1 场景--路径--漏洞 约束会不会太强 不会
判断2 judge反向更新图谱，一个confirm增加重新选择路径的开销，top-k都失效那么也是一种confirm？完成一个场景开启下一个场景重新选妃。有没有一种可能，下一个场景的confirm可以又反哺前一个场景呢。但是我们并不需要面面俱到。存在即合理。这个图谱甚至应该留下来。keep-alive.如果环境没有被迭代那么是一种降低迭代的选择。即第二次可能更优。
判断3 那么根据top-k选择场景，场景再反哺路径？如果一直是这样绕绕绕的话，我认为pipeline是存在更优的空间可以调整，或者架构可以更加抽象。
```

选择



---

### 假设  confirmed

```
无源码 无保护壳，apk作为输入，低权限账号为增强输入。
```

### 产品定位 confirmed

```
**产品定位**
AMPKIT 是一个面向 Android 客户端自动化安全测试的证据驱动状态空间搜索系统。它以 APK 为起点，低权限账号为增强输入，以 confirmed vulnerability + PoC 为目标，通过 AttackSurfaceGraph、Fact / Intent 黑板、领域工具 Worker、AI Reason 和 Judge 证据准入，把攻击面发现、漏洞假设、动态验证、judge判断和报告输出串成可审计闭环。
**一句话定义**：
AMPKIT 是面向甲方安全团队的 Android 客户端证据驱动漏洞验证系统，以 APK 为输入、低权限账号为增强输入，通过攻击面图谱、AI 观察推演、受控工具执行、运行时反馈和 Judge 判定，交付可复现 PoC、证据链、风险说明和修复建议。
**核心定位校准**：
AMPKIT 不是传统扫描器，也不是无约束 AI 攻击平台，而是一个受约束的渗透测试验证机器人：AI 围绕具体场景观察、推演并生成 Intent，Worker 执行验证动作并留痕，Judge 根据证据判断漏洞成立、漏洞不成立、环境因素重试或无法证实，最终报告以安全视角给出有依据、可复现、可推动研发修复的结论。
### 
校准1.不要授权范围
校准2.不要
judge
校准3.judge用来判断retry或end，再把确认的漏洞写入报告还是Judge根据证据判断漏洞成立、漏洞不成立、环境因素重试或无法证实
```

### 解决问题

```
传统扫描器误报高 ---扫描器只产出候选攻击面图谱，不直接产出漏洞结论。漏洞必须经过路径分析、证据补全、动态观测和 Judge 判定。
攻击面分散---用 AttackSurfaceGraph 把 entry、source、sink、component transition、call edge 和 data-flow hint 串成候选路径。
AI 直接攻击不可控---AI 不直接执行工具，只读取 Fact，生成漏洞假设和 Intent；Worker 执行工具，写回 Evidence Fact；Judge 只基于证据判定。
PoC 失败---所有失败必须先做结果归因，再决定重试、补切片、调整 probe、降级观测、进入人工复核或判定 false_positive。
报告缺少证据链---报告必须包含路径、代码切片、PoC、运行时证据、失败重试记录、判断依据、风险影响和修复建议。
基于静态扫描器、图谱规则和 AI 语义分析，选择 Top-K 高价值候选路径，再进入后半段验证，确认其是否真实可达、是否构成漏洞。
```

### pipeline

```
APK 输入
  ↓
Scanner 资产扫描
  - APK 基础信息
  - Manifest
  - exported 组件
  - DeepLink / AppLink
  - Provider / FileProvider
  - WebView / JSBridge
  - permissions
  - strings / URLs / secrets
  - source / sink 命中点
  - 代码调用线索
  ↓
写入 Asset Facts
  ↓
Graph Builder 构建 AttackSurfaceGraph
  - component node
  - entry node
  - source node
  - sink node
  - method node
  - permission node
  - config node
  - string node
  ↓
图谱连接候选路径
  - declares edge
  - exposes edge
  - handles edge
  - reads_input edge
  - calls edge
  - dataflow_hint edge
  - guards edge
  - observed edge
  ↓
Ranker 风险路径排序
  - 外部可达性
  - 输入可控性
  - sink 危害等级
  - 是否缺少 permission / sanitizer / allowlist
  - 是否命中 WebView / Provider / FileProvider / JSBridge 等高价值 sink
  - 混淆程度
  - unknown path 置信度
  ↓
输出 Top-K 高价值候选路径
  - top_k_for_ai_reasoning
  - static_only
  - low_priority
  - insufficient_context
  - manual_review_candidate
  ↓
AI Reason 生成漏洞假设
  - hypothesis
  - required_evidence
  - negative_evidence
  - next_intent
  ↓
AI 生成结构化 Intent / NextAction
  - request_more_slice
  - dynamic_probe
  - generate_poc
  - execute_poc
  - fuzz_input
  - request_manual_review
  - stop_with_judge_candidate
  ↓
执行前校验
  - 目标是否存在
  - 参数是否完整
  - action 是否可执行
  - 是否需要账号态
  - 是否可能修改状态
  - 是否需要运行时观测
  ↓
Dispatcher 调度 Worker
  - JADX / smali slicer
  - adb
  - logcat
  - Frida observe-only
  - payload mutator
  ↓
Worker 写回 Evidence Facts
  - 代码切片
  - PoC
  - adb 执行结果
  - logcat 证据
  - Frida 观测
  - fuzzing 结果
  - 环境状态
  ↓
Result Attribution 结果归因
  - confirmed_hit
  - parameter_error
  - environment_error
  - auth_state_missing
  - path_not_triggered
  - hook_mismatch
  - protection_effective
  - insufficient_evidence
  ↓
AI Reason 判断下一步
  - 调整 payload 后重试
  - 补切片
  - 调整 Frida probe
  - 降级观测
  - 停止并提交 Judge
  ↓
Judge 证据判定
  - confirmed
  - false_positive
  - retry_due_to_environment
  - blocked_by_environment
  - inconclusive
  ↓
Report Generator 输出报告
  - 漏洞状态
  - 攻击面路径
  - source-to-sink 证据
  - 代码切片
  - PoC
  - 运行时证据
  - 失败与重试记录
  - OWASP / MASVS / CWE 映射
  - 风险影响
  - 修复建议
```

```
- [ ] Scanner 产生 Asset Facts ，由 Graph Builder 基于 Fact 和候选关系构建 AttackSurfaceGraph。
- [ ] 场景定义图谱查询模板，系统从图谱中选出 candidate paths 并做 Top-K 排序。
- [ ] AI 只在当前场景、当前 path 和当前证据缺口内观察推理，生成补证 Intent。Worker 执行后写回 Evidence Facts 和 observed edges。
- [ ] Judge 判定 confirmed、false_positive、retry 或 inconclusive 后，结果会反向更新图谱置信度和后续路径排序。

Scanner 扫确定性资产，写入 Asset Facts应该是确定性事实
Graph Builder
根据 Manifest、代码调用、source/sink、配置和运行时证据构建 AttackSurfaceGraph 每条边edge带可信度---这样 Judge 才能知道这条边可信度。 
Ranker
根据外部可达性、输入可控性、sink 危害、缺少防护、混淆程度选择 Top-K 高价值候选路径
AI Reason
基于 path 生成漏洞假设、required evidence、negative evidence 和下一步 Intent
Worker
执行切片、adb、logcat、Frida observe-only、小范围 fuzzing
Judge
根据证据判定 confirmed / false_positive / retry_due_to_environment / inconclusive
```

### 核心设计

```
证据驱动状态空间搜索---围绕证据不断扩展和收敛的状态空间搜索
实现模型
AMPKIT 的底层不是“场景 loop 套 path loop”，而是一个统一的 Blackboard 驱动调度循环：系统从 Blackboard 读取当前事实和证据，Scheduler 选择下一个最有价值的 Work Item，Worker 执行并写回结果，JudgeResult 和 Evidence 更新全局状态，再触发下一轮调度。
场景 → 路径 → 漏洞
解释模型
Global Memory Loop
  ↓
Scenario Loop
  ↓
Path Verification Loop
AttackSurfaceGraph 是中枢
Scanner 发现资产和风险信号
Graph 串联候选攻击路径
Ranker 选择 Top-K 高价值候选路径
AI Reason 生成漏洞假设和补证 Intent
Worker 执行验证动作
Judge 根据证据判定 confirmed / false_positive / retry_due_to_environment / inconclusive
```

### 覆盖范围

```
- DeepLink / AppLink 到 WebView 污染。
- exported Activity Intent 注入。
- exported Service command/action 参数注入。
- BroadcastReceiver 外部触发。
- ContentProvider 越权查询、更新、删除或 SQL 拼接。
- FileProvider 路径暴露或过宽授权。
- JSBridge 暴露。
- WebView file access / universal access 风险。
- 明文存储与日志泄露。
- 硬编码密钥与弱加密。
- SSL Pinning / Root 检测 / 模拟器检测阻断。
- 动态加载、反射调用和 native 边界。
- 混淆代码中的 Source-to-Sink 路径。
- 后端签名算法缺陷、重放、IDOR 或非破坏性越权验证。
- 应被判定为 false_positive 的安全实现样本，例如存在 allowlist、参数化 SQL、权限校验、签名校验或安全 WebView 配置。
```

### MVP

```
固定场景 **DeepLink/exported Activity 到 WebView.loadUrl** 实现配置类漏洞
→ 场景内 Top-K path
→ Path Verification Loop
→ Judge
→ 更新 keep-alive graph
```

```
选择一个场景作为MVP，因为场景天然包含入口、触发方式、证据和风险。
- APK。
- Android 设备或模拟器。
- 无源码。
- 无需账号态。
- 假设无壳、无强风控。
我们选择 **DeepLink/exported Activity 到 WebView.loadUrl** 这条链路/MVP实现配置类漏洞作为 MVP 的“北极星”。它足以证明系统的核心价值：
1. 构建攻击面。
2. AI 能基于图谱做切片，而非盲读。
3. 动态验证能补上静态分析的缺口。
4. 失败可归因，结论是证据驱动的。

#### 5.2 MVP 核心假设与边界

- **输入**：APK 是最低输入。账号等是增强输入。
- **环境**：假设无强风控、无保护壳（混淆可存在）。
- **动态能力**：允许 `adb` 启动、`logcat`、崩溃复现、`Frida observe-only` 观测。
- **暂不做**：全自动登录、强对抗绕过、完整后端渗透、大规模 fuzzing、完整脱壳。

#### 5.3 验收标准 (简化版)

- 能解析 APK 并构建包含 DeepLink/exported 组件的攻击面图谱。
- 能为候选路径生成合法的代码切片请求。
- 能生成并执行非破坏性 `adb` PoC。
- 能对 PoC 失败进行归因，而不是直接判负。
- 最终报告能区分 `confirmed` 和 `probable`，并附有证据链。
```

