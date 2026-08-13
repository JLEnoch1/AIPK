# AIPK 移动客户端自动化安全审计架构

> 状态：目标架构与迁移基线  
> 更新日期：2026-08-03  
> 范围：Android 静态审计；当前实现事实、目标数据契约、工具与 LLM 分工、迁移门禁

## 1. 架构结论

AIPK 的本质不是“串联更多扫描器”，而是把安全审计拆成两个可验证的平面：

1. **观察平面（Observation Plane）**：从 APK 构建可复用的代码模型，执行规则、可达性、污点和语义分析，输出带来源的观察证据。
2. **行动平面（Decision Plane）**：按证明义务合并证据、评估完整性并生成唯一的最终裁决和报告。

核心架构决策如下：

- 规则、代码模型、分析请求、引擎观察、污点路径、guard 证明和最终 finding 必须是不同的数据结构，不能继续用松散 `dict` 贯穿所有阶段。
- DEX→Jimple、Callgraph、ICFG 是 APK 级的通用代码模型；source/sink、guard 和裁决是规则级数据。两者必须分层缓存。
- IFDS 继续负责别名、字段、深层跨方法和 Android 生命周期相关的数据流；LLM 优先负责 guard 语义、分支意图和绕过判断。
- LLM 是证据消费者和语义评审器，不能直接修改污点引擎执行，也不能仅凭自身输出把 dataflow 评为“已证明”。
- `FindingEnvelope` 必须由单一契约层拥有；引擎只产出 `EngineObservation`，最终 `verdict` 只由一个终态裁决器写入。
- 演进顺序为 **P0 → C → D → B → A**：先建立契约和可测试边界，再共享代码模型、复用模型重跑规则、引入 LLM guard 评审，最后只在验证通过的能力分层中替代 IFDS。
- “LLM 替代工具”不是目标本身。最优产品是在满足证据正确性和可复现性的前提下，保留最少但必要的确定性分析核心。

## 2. 当前实现事实

本节描述仓库当前状态，不代表目标设计。数据来自 2026-08-03 的代码审计和已有运行记录；分钟级耗时来自特定 89MB APK 样本，只能作为基线，不能作为 SLA。

### 2.1 各阶段构建和暴露的数据

| 阶段 | 内部构建 | 当前暴露格式 | 规则相关性 | 样本耗时 |
|---|---|---|---|---:|
| Manifest/aapt | AndroidManifest 组件、导出、权限事实 | Python `dict` / JSON | 部分无关 | 秒级 |
| JADX | DEX→Java AST | `.java` 文件树（约 27K 文件、192MB） | 无关 | 3–5min |
| Semgrep | Java AST pattern match | JSON fact 列表 | 相关 | 10–30s |
| AppShark | Jimple body、Callgraph、数据流分析 | JSON；路径节点主要是 Jimple 字符串 | source/sink 相关 | 2–5min |
| FlowDroid | Jimple body、CHA-first Callgraph、ICFG、IFDS | XML PathElement 链，再归一化为 Python path | source/sink 相关 | 10–30min |
| GuardEvaluator | 反编译源码上的变量、分支和 guard 线索 | `guard` 字典 | 强相关 | 路径级 |
| LLM / LLM Gap | prompt→response，无持久内部图结构 | JSON finding | 强相关 | 30–60s/scenario |
| UNION / Evidence Chain | finding 合并和四维证据评分 | 被原地修改的 finding 字典 | 裁决相关 | 秒级 |

关键事实：FlowDroid 的归一化输出是污点路径，不是 `FindingEnvelope`。AppShark 路径和 FlowDroid 路径都由 `pipeline.py::judge()` 转为 finding；LLM 则直接构造 finding。生产边界因此不一致。

#### 2.1.1 污点分析的五步中间过程

下表耗时是对 89MB 样本的 FlowDroid 型完整管线估算；不同引擎的实现、裁剪和缓存会改变分布。

| 步骤 | 构建的数据结构 | 依赖 source/sink 规则 | 复用边界 | 样本耗时 |
|---|---|---|---|---:|
| 1. DEX→Jimple | `SootClass → SootMethod → JimpleBody/UnitGraph` | 否 | APK/toolchain snapshot | 3–5min |
| 2. Callgraph | caller unit→callee method 的 `CallGraph` edges | 否；依赖 callgraph 配置 | snapshot | 1–3min |
| 3. ICFG | 调用点、callee、return edge 组成的双向过程间 CFG | 否；依赖代码模型配置 | snapshot | <1min |
| 4. IFDS Solver | `{accessPath, currentUnit}` 的传播/可达状态 | **是** | rule + solver config | 5–20min |
| 5. Path extraction | source→propagation→sink 的有序 path nodes | **是** | solver result | 1–3min |

Step 1–3 是通用但带 toolchain/config 版本的代码模型；Step 4–5 才由安全规则驱动。复用的正确粒度因此不是“缓存最终 JSON”，而是分别缓存 immutable snapshot 和 rule result。

### 2.2 当前运行次数和路由

| 执行单元 | 当前次数 | 路由/共享方式 |
|---|---:|---|
| JADX | 1/APK | 源码树供 Semgrep、GuardEvaluator、LLM 使用 |
| Semgrep | 1/APK | facts 按 `scenario_id` 分组 |
| AppShark | 1/APK | 所有选中规则批量运行，按 `rule_name` 提取路径 |
| FlowDroid | 1/APK | 合并 sink 定义，按 `sink_method_signature` 路由路径 |
| GuardEvaluator | N/taint path | 每条路径读取相应源码并评估 |
| LLM 主分析 | N/scenario | `run_llm_multi_scenario()` 内逐 scenario 调用 |
| LLM Gap | N/scenario | `run_gap_multi_scenario()` 内逐 scenario 调用 |
| Cross-validation | N/batch | 默认按 finding 批次调用 |

当前已经避免了“每个 scenario 启动一次 AppShark/FlowDroid”，但两个 Soot 系引擎仍在独立 JVM 中各自构建代码模型。

### 2.3 当前控制流

```mermaid
flowchart TD
    CLI["CLI"] --> PIPE["pipeline.py::scan_apk()"]
    PIPE --> BASE["Manifest + JADX + Semgrep"]
    BASE --> SELECT["Scenario selectors"]
    SELECT --> AS["AppShark once"]
    SELECT --> FD["FlowDroid once"]
    AS --> ROUTE["Paths routed per scenario"]
    FD --> ROUTE
    ROUTE --> LLM["LLM once per scenario"]
    ROUTE --> JUDGE["judge + GuardEvaluator per path"]
    LLM --> UNION["UNION merge"]
    JUDGE --> UNION
    UNION --> GAP["LLM Gap once per scenario"]
    GAP --> UNION2["UNION merge again"]
    UNION2 --> CV["LLM cross-validation"]
    CV --> EC["Evidence chain + grade_verdict"]
    EC --> REPORT["Validation matrix + report"]
```

污点结果到 LLM 的耦合是单向的：

```text
AppShark/FlowDroid paths
  → taint_paths_per_scenario + intermediate_contexts
  → prompt sections
  → LLM findings
  → UNION / evidence grading
```

LLM 输出当前不反向改变 AppShark 或 FlowDroid 的 source/sink、callgraph 或 solver 执行。

### 2.4 已确认的架构债务

| 问题 | 代码证据 | 状态/影响 |
|---|---|---|
| `pipeline.py` 是上帝模块 | 3384 行；`scan_apk()` 跨 981 行；12 个函数内 import | 编排、引擎、I/O、裁决、报告和故障处理无法独立测试 |
| Finding 契约是隐式的 | 多处直接构造和原地修改 `dict`；`verify_contracts.py` 只检查部分字段 | 字段重命名、缺失和非法状态只能在运行后暴露 |
| 循环依赖 | `flowdroid_adapter.py` 反向 import `pipeline.run_process/write_json` | 引擎适配器依赖编排层，无法单独复用 |
| provisional 与 final verdict 混用 | `judge()` 写 `verdict`，`grade_verdict()` 再覆盖并保存在 `original_verdict` | 状态机正确性依赖调用顺序，语义不清晰 |
| 引擎身份有两条来源 | `engines` 显式字段与 `_engine_name()` 从 evidence 推导并存 | 新 evidence level 容易被错误归类 |
| LLM 重复收集和传输上下文 | 主分析与 Gap 都逐 scenario 调用 | 重复 I/O、token 和延迟；大 prompt 合批又会降低召回 |
| 核心编排缺少直接单元测试 | 测试约 1345 行；未直接覆盖 `scan_apk()`、`judge()`、`run_appshark()` 的契约 | 外部工具故障和状态组合主要依赖 E2E 才能发现 |

### 2.5 已解决故障与仍需处理的根因

历史崩溃链路是：FlowDroid fallback 超时 → `os.killpg(SIGKILL)` → macOS `PermissionError` 逃逸 → 整个 scan 终止。

当前 `pipeline.py::run_process()` 已捕获 SIGKILL 的 `PermissionError` 并退回 `os.kill()`，所以该直接崩溃点已经修复。未解决的是架构根因：进程生命周期代码仍由 `pipeline.py` 拥有，FlowDroid 反向依赖它，也缺少对 TERM/KILL、`PermissionError`、`ProcessLookupError` 和子进程树的独立契约测试。

### 2.6 “共享 Soot Scene”的现实约束

当前两个 fat jar 嵌入了不兼容的分析栈：

| 工具 | Soot | Infoflow/FlowDroid |
|---|---:|---:|
| AppShark 0.1.2 jar | 4.3.2（`io.github.nkbai`） | 2.10.4 fork |
| FlowDroid 2.15.1 jar | 4.7.1（`org.soot-oss`） | 2.15.1 |

因此不能把两个现有 fat jar 简单放进同一 JVM 并共享全局 `Scene.v()`：同名类、全局状态、API 和语义版本都会冲突。并且 live `Scene` 不能跨现有独立进程共享。

阶段 C 的正确含义是：**先把需要保留的 AppShark 规则语义移植到统一版本的分析内核，再在同一常驻 worker 中复用代码模型**。如果版本收敛暂时不可行，退路是导出带版本的 Jimple/Callgraph/ICFG snapshot，让新消费者共享稳定中间格式；这不会让旧 fat jar 自动共享 live Scene。

## 3. 目标架构

### 3.1 分层与依赖方向

```mermaid
flowchart TD
    ENTRY["CLI / API"] --> ORCH["ScanOrchestrator"]
    RULES["ScenarioRule registry"] --> ORCH
    ORCH --> ACQ["Artifact acquisition\nManifest + JADX/index"]
    ORCH --> KERNEL["AnalysisKernel worker\nJimple + Callgraph + ICFG"]
    KERNEL --> SOLVER["Rule runners\nIFDS + deterministic checks"]
    ACQ --> FACTS["EngineObservation store"]
    SOLVER --> FACTS
    FACTS --> SLICE["Bounded evidence slicer"]
    SLICE --> SEM["Semantic reviewers\nDeterministic guard + LLM"]
    FACTS --> DECIDE["Candidate builder + merger + grader"]
    SEM --> DECIDE
    DECIDE --> OUT["FindingEnvelope + report + evidence index"]

    CONTRACTS["contracts\nversioned schemas"] -.-> ORCH
    CONTRACTS -.-> KERNEL
    CONTRACTS -.-> SOLVER
    CONTRACTS -.-> SEM
    CONTRACTS -.-> DECIDE
    RUNTIME["runtime\nprocess + cache + atomic I/O"] -.-> ORCH
    RUNTIME -.-> KERNEL
```

依赖规则：

- 上层编排可以依赖端口和契约，适配器不能反向 import 编排层。
- 引擎不得构造最终 finding，不得写最终 verdict。
- 裁决层不得启动外部分析工具；它只消费完整、可验证的观察。
- 报告层只读 finding，不得再次修改证据、置信度或裁决。
- 所有跨进程和落盘边界必须通过版本化 schema；进程内也使用同一 typed model，禁止长期维护平行字典格式。

### 3.2 目标模块边界

| 目标模块 | 责任 | 从当前代码迁移 |
|---|---|---|
| `orchestration/orchestrator.py` | 阶段状态机、并发、预算、失败降级 | `scan_apk()` |
| `contracts/` | dataclass/运行时验证器、JSON Schema、兼容适配 | 分散的 dict 约定 |
| `runtime/process_runner.py` | 子进程组、超时、RSS、终止、结构化结果 | `run_process()` |
| `runtime/artifact_store.py` | 原子 JSON、hash、证据索引、缓存键 | `write_json()` 和散落 I/O |
| `engines/appshark_adapter.py` | 旧 AppShark shadow/兼容适配 | `run_appshark()` |
| `engines/flowdroid_adapter.py` | 旧 FlowDroid shadow/兼容适配 | 当前 adapter |
| `kernel/worker.py` | 统一 Soot 生命周期和 `AnalysisSnapshot` | 新建；阶段 C |
| `kernel/solver.py` | 按 `ScenarioRule` 运行 IFDS | 从两个工具核心剥离；阶段 D |
| `semantic/guard.py` | 确定性 proof obligations | `guard_evaluators.py` |
| `semantic/llm_reviewer.py` | 只消费 bounded slice，输出语义建议 | 拆分 `llm_adapter.py` |
| `decision/candidate.py` | observation→candidate，不写终态 | `judge()` 的构造部分 |
| `decision/merge.py` | 去重、保留全部 provenance | `union_aggregator.py` |
| `decision/grader.py` | 唯一最终 verdict 写入者 | `evidence_chain.py::grade_verdict()` |
| `presentation/` | 报告字段、Markdown/HTML、覆盖矩阵 | `report_fields.py`、render 部分 |

## 4. 核心数据契约

### 4.1 契约链

```text
ArtifactIdentity
  → AnalysisSnapshot
  → ScenarioRule + AnalysisRequest
  → EngineObservation / TaintPath
  → GuardAssessment
  → FindingCandidate
  → FindingEnvelope
  → EvidenceIndex / Report
```

这些结构的拥有者和可变性如下：

| 结构 | 粒度 | 必须字段 | 写入者 | 可变性 |
|---|---|---|---|---|
| `ArtifactIdentity` | APK | sha256、size、package、input ref | acquisition | 不可变 |
| `AnalysisSnapshot` | APK + toolchain | snapshot id、toolchain fingerprint、platform、IR/CG/ICFG refs、completeness | kernel | 构建后不可变 |
| `ScenarioRule` | rule version | scenario、source/sink、guard obligations、solver limits、rule hash | rule registry | 版本化不可变 |
| `AnalysisRequest` | snapshot + rule | snapshot id、rule hash、budgets、mode | orchestrator | 不可变 |
| `EngineObservation` | 单引擎事实 | observation id、engine、kind、anchor、status、evidence refs | engine adapter | 不可变 |
| `TaintPath` | source→sink path | source、sink、ordered nodes、access paths、call depth、completeness | solver/adapter | 不可变 |
| `GuardAssessment` | path + policy | obligation states、evidence refs、assessor、limitations | guard/LLM reviewer | 只追加新 assessment |
| `FindingCandidate` | 归一化风险候选 | identity key、observations、preliminary disposition | candidate builder | merge 前不可变 |
| `FindingEnvelope` | 最终审计结论 | finding id、final verdict、dimensions、provenance、coverage | grader | 终态不可变 |
| `StageResult` | 阶段 | status、coverage、timing、producer、errors、output refs | 每阶段 | 完成后不可变 |

### 4.2 AnalysisSnapshot 不是 Scene 序列化

Soot `Scene` 是带全局状态的运行时对象。目标设计区分两种句柄：

- **进程内 `SnapshotHandle`**：由单个常驻 `AnalysisKernel` worker 独占，可让多个规则复用同一个 live Scene/ICFG。
- **落盘 `analysis-snapshot/v1`**：只保存版本化的 Jimple 索引、callgraph edges、ICFG 摘要、类/方法元数据、完整性和 provenance，用于重放、LLM slicing 和跨进程消费者。

不得把可变 Scene 同时交给多个 scan；并发通过 worker 隔离。cache key 至少包含：

```text
artifact_sha256
+ android_platform_hash
+ kernel_build_hash
+ soot/infoflow_version
+ code_model_config_hash
```

规则结果另行缓存：

```text
snapshot_id + scenario_rule_hash + solver_config_hash
```

### 4.3 EngineObservation 与 Finding 分离

引擎只能陈述它观察到什么，例如：

- `manifest.exported_activity = true`
- `semgrep.source_match`
- `appshark.taint_path`
- `flowdroid.taint_path`
- `guard.obligation_evidence`
- `llm.semantic_assessment_proposal`

每条 observation 必须包含显式 `engine_id`、`engine_version`、`status`、`anchor`、`evidence_refs` 和 `limitations`。`engines` 不再从 `evidence_level` 猜测。

同一位置的 observation 可以合并为一个 candidate，但必须保留全部 source observation id；“UNION 不删除 finding”的实际不变量应改写为：**合并不得丢失任何输入 observation 或其 provenance**。

### 4.4 FindingEnvelope

对外保持 `finding/v1` 兼容期间，内部先引入 typed model 和显式 validator。只有跨越破坏性字段语义时才发布 `finding/v2`。

目标 Finding 至少包含：

```text
identity
  schema_version, finding_id, artifact_sha256, scenario_id
location
  entry, source, sink, path_identity
decision
  verdict, confidence, evidence_dimensions
guard
  policy, assessment_id, required_obligations, status
provenance
  observation_ids, engines, evidence_refs, toolchain_fingerprint
coverage
  stage_statuses, coverage_gaps, analysis_limitations
presentation
  title, remediation, report metadata
```

所有生产者在模块边界进行 runtime validation；contract test 必须覆盖 required、enum、互斥状态、版本兼容和 round-trip，而不只是检查 `schema_version`。

## 5. Guard 证明模型

### 5.1 Deeplink→WebView 的六个必要义务

| 证明义务 | 要证明的命题 | 最低证据 |
|---|---|---|
| `same_tainted_value` | 被校验的值与传入 sink 的值是同一数据 | path access-path/def-use；仅变量名正则不足以证明跨方法别名 |
| `https_allowlist` | scheme 被严格限制为 HTTPS | 比较操作、常量和分支证据 |
| `host_allowlist` | host 在可信 allowlist 中 | allowlist 来源、比较语义、规范化证据 |
| `fail_closed` | guard 失败后 sink 不可达 | CFG 分支、return/throw 或不可达证明 |
| `dominates_sink` | guard 的允许分支支配 sink | CFG dominance 或等价 early-return 证明 |
| `not_reassigned` | guard 后到 sink 前值未被覆盖/替换 | def-use/SSA 或有界赋值证据 |

六项全部满足时才能 `guard.status=proven`。任何必需义务未满足，都不能 suppress finding。

### 5.2 用四态替代布尔默认值

当前布尔字典会把“没有检查到”和“已证明不成立”都表示为 `False`。内部目标模型使用：

```text
pass | fail | unknown | not_applicable
```

每个 obligation 同时记录：

```text
state, evidence_refs, method, assessor, confidence, limitation
```

裁决规则：

- 所有 required obligations 都是 `pass` → `proven`。
- 完全没有 guard 证据 → `not_seen`。
- 已看到 guard，但任一 required obligation 是 `fail` 或 `unknown` → `seen_not_proven`。
- `not_applicable` 只有在 `ScenarioRule` 明确把该义务设为可选时才不阻断证明。
- LLM 只能提交 assessment proposal；确定性证据校验器负责接受、降级或拒绝。

Intent redirect 等场景可定义不同的六项义务，但共享同一状态机和证据格式。

## 6. 裁决状态机与安全不变量

### 6.1 状态流

```mermaid
stateDiagram-v2
    [*] --> Observed
    Observed --> Candidate: normalize and correlate
    Candidate --> Assessed: guard + coverage + provenance
    Assessed --> Graded: final grader
    Graded --> Reported: immutable projection
    Observed --> Incomplete: engine failure or budget exhausted
    Incomplete --> Graded: inconclusive or needs_review only
```

`judge()` 目标上只生成 `FindingCandidate.preliminary_disposition`，不再写最终 `verdict`。`decision/grader.py` 是唯一终态写入者。

### 6.2 必须由代码断言的不变量

1. `suppressed` 必须同时具备确定性 source→sink path 和满足全部 required obligations 的 guard。
2. LLM-only observation 不能产生 `proven` 或 `suppressed`。
3. analysis incomplete、timeout、OOM、parser failure 或 coverage unknown 不能被解释成 `not_seen`。
4. “两个引擎一致”不等于两个独立证据；共享模型、SDK stub 或生命周期假设的引擎不能仅靠计数升级 verdict。
5. `proven` 必须满足 exposure、dataflow、guard、completeness 四维门槛；维度证据可追溯到 observation。
6. merge 可以去重展示项，但不得丢失 observation、evidence ref、coverage gap 或 limitation。
7. 报告生成不能修改 finding。
8. final finding 必须可由 artifact、rule、toolchain、observation 和 grader version 重放。

## 7. 工具与 LLM 的职责边界

| 能力 | 确定性工具 | LLM | 目标归属 |
|---|---|---|---|
| 单方法 def-use | 强 | 可做但不稳定 | 工具主导 |
| 1–2 层跨方法传播 | 强 | 有 bounded slice 时可辅助 | 工具证明、LLM shadow |
| 3+ 层跨方法传播 | 强但慢 | 容易漏路径 | IFDS |
| 别名、字段、集合元素 | 强 | 不可靠 | IFDS/points-to |
| Android callback/lifecycle | 有模型限制但可重复 | 无完整框架上下文 | 工具主导并披露限制 |
| guard 是否 fail-closed | 需要 CFG；语义判断有限 | 强项 | CFG 证据 + LLM 语义复核 |
| host/scheme 比较可否绕过 | 模式规则有限 | 强项 | LLM 提议 + 确定性证据引用 |
| 自然语言解释和修复建议 | 弱 | 强 | LLM/报告层 |
| 最终 verdict | 不应由单引擎决定 | 不应直接决定 | 统一 grader |

### 7.1 LLM 输入不是整个源码树

目标 `SemanticReviewRequest` 由确定性 slicer 生成，只包含：

- scenario rule 和 required obligations；
- source、sink 及稳定 anchor；
- 有界 callgraph 路径和相关 Jimple/源码切片；
- guard 分支、dominance、def-use 等已有机器证据；
- 分析缺口和不允许推断的内容。

响应必须通过 schema 校验，并为每个判断引用输入中的 evidence id。模型、prompt version、temperature、input hash、response hash 和 token/latency 都写入 provenance。

优化调用次数时优先：

1. 对源码索引、方法切片和 prompt 公共前缀做缓存；
2. 只调用被 selector 或 taint path 命中的 scenario；
3. 仅对相同 proof-obligation 模板做小批量合并；
4. 不把所有 scenario 和全部源码塞入一次超长 prompt。

LLM cache key：

```text
slice_hash + scenario_rule_hash + prompt_version + model_id + inference_config_hash
```

## 8. 可靠性、缓存与可观测性

### 8.1 ProcessRunner 契约

统一 `ProcessRunner` 返回结构化 `ProcessResult`：

```text
command_fingerprint, exit_code, status,
timed_out, termination_attempts,
elapsed_ms, peak_rss_kb,
stdout_ref, stderr_ref, error_kind
```

必须独立测试：正常退出、TERM 成功、TERM 后 KILL、`PermissionError` fallback、进程已退出、子进程树、stdout/stderr 大输出和 timeout。底层终止异常转换成 `StageResult(status=incomplete)`，不能逃逸并破坏整个 scan。

### 8.2 缓存分层

| 缓存 | key | 失效条件 |
|---|---|---|
| Decompiled source/index | artifact + JADX build/config | 工具或配置变化 |
| AnalysisSnapshot | artifact + platform + kernel/toolchain/config | 任一代码模型输入变化 |
| Rule/IFDS result | snapshot + rule + solver config | rule 或 solver 变化 |
| Semantic slice | snapshot + path + slicer version | graph/path/slicer 变化 |
| LLM review | slice + prompt + model + inference config | 任一语义输入变化 |
| Final finding | observations + grader version | 任一证据或裁决规则变化 |

缓存命中也必须产生 StageResult 和 provenance；缓存文件存在但 hash/schema 不匹配视为 miss，不得静默使用。

### 8.3 核心指标

- `code_model_build_count`：目标每个 artifact/toolchain snapshot 为 1。
- `solver_run_count_by_rule_hash`、`solver_cache_hit_ratio`。
- p50/p95 的 snapshot、solver、LLM、总耗时和 peak RSS。
- 每阶段 complete/degraded/incomplete 数量。
- observation→candidate→finding 数量和合并率。
- guard obligation 的 pass/fail/unknown 分布。
- LLM 与确定性 evaluator/IFDS 的 agreement、false-suppression、recall。
- 每个 finding 的 replay 成功率。

## 9. 迁移路线

### P0：契约和可测试边界

目标是不改变检测语义，先让后续演进可以被证明正确。

- 建立 `contracts/`：`StageResult`、`EngineObservation`、`TaintPath`、`GuardAssessment`、`FindingCandidate`、`FindingEnvelope`。
- 将 `run_process()` 和原子 JSON I/O 移到 `runtime/`，消除 `pipeline ↔ flowdroid_adapter` 循环。
- 把 `scan_apk()` 拆为薄 orchestrator；把 candidate 构造、merge、grade、report 分离。
- 明确 `preliminary_disposition` 与 final `verdict`。
- 让所有旧引擎通过 adapter 产生 observation，保持报告输出兼容。
- 增加 contract、状态机、故障注入和 golden bundle 测试。

门禁：同一 fixture 的 finding identity、终态 verdict 和 evidence refs 无未解释差异；循环依赖为零；核心阶段可在 fake engine 下单测。

### C：统一代码模型，消除重复 Soot 构建

1. 冻结现有 AppShark/FlowDroid benchmark corpus 和 baseline bundle。
2. 选择统一的 Soot/Infoflow 版本；禁止直接混装现有 fat jar。
3. 将 AIPK 需要的 AppShark rule/source/sink/path 语义移植到统一 kernel facade。
4. 建立单 worker 的 `SnapshotHandle` 生命周期和落盘 `analysis-snapshot/v1`。
5. 旧 AppShark、旧 FlowDroid 和新 kernel 三方 shadow 对比。

门禁：`code_model_build_count=1`；关键 fixture 的 source/sink/path/finding parity 通过；任何差异有分类和接受记录；内存峰值没有因常驻 Scene 失控。

如果无法通过版本收敛门禁，保留旧引擎并先交付只读 snapshot exporter，不宣称已经共享 Scene。

### D：构建一次，按规则重跑 IFDS

- `ScenarioRule` 编译为 source/sink manager、guard policy 和 solver config。
- live snapshot 在同一 worker 中运行多个 rule batch；规则变更只失效 solver cache。
- 每次 solver run 隔离 mutable analysis state，避免前一规则的 taint/alias 泄漏。
- source/sink 与 path extraction 都输出统一 contract。

门禁：修改 rule pack 不重新构建代码模型；顺序互换不改变结果；规则单跑与批量跑结果等价；cache replay 与 fresh run 等价。

### B：LLM 专注 guard 语义

- 从 snapshot/path 构造 bounded slice。
- LLM 按 proof obligation 输出 `GuardAssessmentProposal`，不直接输出 final finding。
- 确定性 validator 检查 evidence id、same-value、dominance 和 completeness。
- 与当前 regex evaluator、人工标注和恶意绕过 fixture 做差分。

门禁：安全语料上 false suppression 为零；所有 `unknown` 保持保守裁决；模型不可用或响应非法时 deterministic pipeline 仍可完成；成本和延迟有预算。

### A：在能力分层中逐步替代 IFDS

不能一次性把 IFDS 全部移除。先定义可验证层级：

| 层级 | 范围 | 初始模式 |
|---|---|---|
| A1 | 单方法、无别名、无字段传播 | LLM/轻量 dataflow shadow IFDS |
| A2 | 1–2 层显式参数/返回值传播 | shadow；满足统计门禁后可主用 |
| A3 | 深层调用、字段、alias、callback、生命周期 | 继续 IFDS |

每一层都要在代表性 corpus 上比较 path-level recall、finding-level recall、false suppression、unknown 率、p95 latency 和成本。只有预注册门槛和置信区间满足后才能把 IFDS 从该层的主路径降为抽样复核；无法证明的输入自动回退 IFDS。

## 10. 验证策略

### 10.1 测试金字塔

| 层级 | 目标 |
|---|---|
| Schema/contract | required、enum、互斥状态、版本兼容、round-trip |
| 纯函数单测 | identity、merge、维度评分、verdict、guard 状态机 |
| Adapter contract | AppShark/FlowDroid/LLM 原始输出→observation 的固定样本 |
| Orchestrator integration | fake engine 下的 success/timeout/OOM/invalid-output/cache-hit 组合 |
| Kernel differential | 旧 AppShark、旧 FlowDroid、新 kernel 的 source/sink/path 对比 |
| Security corpus | vulnerable、safe、guarded、bypass、obfuscated、incomplete fixtures |
| Replay/golden | 同一 artifact+toolchain+rule 产生可复现 bundle |

### 10.2 正确性检查方法

- **断言—证据对照**：每个注释、状态和裁决规则都能定位到结构化证据。
- **逆向验证**：为每条规则构造会使错误实现暴露的反例，尤其是字符串 allowlist、变量重赋值、guard 后 sink 仍可达。
- **状态机遍历**：覆盖 complete/degraded/incomplete、path/no-path、guard pass/fail/unknown 和 LLM available/unavailable 的笛卡尔积。
- **差分验证**：比较 observation/path，不只比较最终报告数量；最终数量相同可能掩盖不同错误。

### 10.3 发布安全线

- 任何新架构不得增加 false suppression。
- `incomplete` 不得降级成安全结论。
- 迁移差异必须带 artifact、rule、toolchain 和 observation 级解释。
- 性能收益以同一 corpus 的 p50/p95 和 RSS 对比确认，不用单次样本估计代替。
- LLM 模型或 prompt 更新视为分析器版本更新，必须重新跑安全 corpus。

## 11. 近期实施清单

按依赖顺序执行：

1. 定义内部 typed contracts 和 `finding/v1` 兼容 adapter。
2. 提取 `ProcessRunner` 与 `ArtifactStore`，删除 adapter→pipeline 反向依赖。
3. 拆出 orchestrator、candidate builder、grader；让 final verdict 只有一个写入点。
4. 为 `scan_apk()` 建立 fake ports，补齐故障状态矩阵测试。
5. 固化 AppShark/FlowDroid 差分 corpus 和性能基线。
6. 完成统一 Soot/Infoflow 版本的阶段 C 技术 spike，先证明兼容性再承诺共享 Scene。
7. 交付 `analysis-snapshot/v1` 和 bounded slicer。
8. 实现规则级 IFDS cache（D）与 LLM guard shadow 模式（B）。
9. 用能力分层和统计门禁决定 A1/A2 是否可以替代 IFDS；A3 保留确定性 solver。

## 12. 架构决策记录

| 决策 | 结论 | 原因 |
|---|---|---|
| AD-01 证据与裁决分离 | 引擎产 observation，grader 产 final finding | 防止引擎意见直接变成产品结论 |
| AD-02 代码模型与规则分离 | snapshot 按 APK/toolchain 缓存，solver 按 rule 缓存 | 避免规则变化触发重复 callgraph |
| AD-03 LLM 不直接证明 dataflow | LLM 只做语义 assessment，直到分层验证通过 | 别名、深层传播、生命周期不可靠 |
| AD-04 Scene 只在统一 worker 内共享 | 先收敛依赖版本，不混装 fat jar | 当前 Soot/Infoflow 版本冲突且 Scene 是全局可变状态 |
| AD-05 Guard 使用四态义务 | pass/fail/unknown/not_applicable | 区分反证、缺证和不适用 |
| AD-06 唯一终态写入点 | grader 独占 final verdict | 消除 `judge()` 与 `grade_verdict()` 的顺序耦合 |
| AD-07 安全优先回退 | 不确定或不完整时回退 IFDS/needs_review | 防止性能优化变成 false negative 或 false suppression |
