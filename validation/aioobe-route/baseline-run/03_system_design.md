# AMPKIT Static M0 系统设计

## 1. System context and external actors：系统上下文与外部参与者

AMPKIT Static M0 把多个安全工具封装成一个研发可直接使用的静态扫描产品。研发只提交 APK 和选择批准的 profile；安全/平台团队维护规则与准入；上游引擎不直接面向研发。

```text
Android 研发 / CI
        |
        | ScanRequest + APK
        v
┌──────────────── AMPKIT Static M0 ────────────────┐
│ CLI/API -> Orchestrator -> Fast Worker           │
│                         -> Scenario Selector      │
│                         -> AppShark Deep Worker   │
│                         -> Static Judge -> Report │
│                    Run Ledger + Artifact Store    │
└──────────────────────────────────────────────────┘
        ^
        | versioned scenario-pack
安全/平台团队
```

外部依赖只有 JADX、Semgrep CE、AppShark/JDK/Android platform 和本地文件系统。MobSF 不是运行依赖；动态设备与 Agent 不在本设计内。

### 设计结论

推荐组合是 **Manifest 原生解析 + JADX CLI + Semgrep CE + AppShark Worker + 自研 Normalizer/Static Judge**，采用“逻辑模块松耦合、部署先做模块化单体、昂贵引擎进程隔离”的结构。

不推荐两种方向：

1. 不从 MobSF 剥离复制内部模块：会带入 GPL-3.0、框架耦合和升级合并成本。
2. 不把 JADX/Semgrep/AppShark 源码揉成一个引擎：三者 IR、语言和发布节奏不同，合并不会消除坐标与语义差异，只会扩大维护面。

## 2. Component responsibilities and exclusions：组件职责与排除项

### 2.1 逻辑组件

| 组件 | 唯一职责 | 输入 | 输出 | 明确不负责 |
|---|---|---|---|---|
| `C01 Scan Gateway` | 验证请求、生成 scan_id、流式计算 SHA-256 | APK、profile | `ScanRequest` | 不解释漏洞 |
| `C02 Orchestrator + Run Ledger` | 驱动状态机、缓存、超时、恢复和阶段原子发布 | ScanRequest、StageResult | WorkItem、run ledger | 不解析工具私有格式 |
| `C03 Artifact Inspector` | ZIP 安全校验、Manifest/资源/签名/DEX 清单和包元数据 | APK | `ArtifactFacts`、coverage | 不反编译业务代码 |
| `C04 JADX Adapter` | 固定参数反编译、错误统计、展示位置索引 | APK | 源码树、`JadxCoverage`、location map | 不提供稳定 finding identity |
| `C05 Semgrep Adapter` | 快速 AST/regex 事实发现并规范化结果 | 完整源码树、规则子集 | `Fact[]`、parse coverage | 不声称 CE 能跨函数连线 |
| `C06 Scenario Selector` | 按场景策略合并入口/快扫/coverage，选择深扫规则批次 | Facts、coverage、scenario-pack | `DeepAnalysisRequest` 或 skip reason | 不生成临时 source/sink 语义 |
| `C07 AppShark Worker Adapter` | 隔离执行 AppShark，验证完成性并规范化 taint 结果 | APK、预审 AppShark rule IDs、资源限额 | `DeepAnalysisResult` | 不直接决定最终 verdict |
| `C08 Guard Evaluator + Static Judge` | 验证 guard、去重、证据准入、保守剪枝和失败归因 | 全部 facts/results | `FindingEnvelope[]` | 不执行动态验证 |
| `C09 Report + Evidence Store` | 输出研发报告、JSON、coverage、证据索引并遮罩 secret | Findings、ledger、artifacts | report bundle | 不修改分析结论 |

### 2.2 本周部署形态

- 一个 CLI/应用进程承载 `C01/C02/C06/C08/C09`。
- `C03/C04/C05` 作为 fast worker 子进程或同容器命令运行。
- `C07` 必须是独立 JDK 11 进程；一个进程只处理一个 APK 和一个规则批次，结束后销毁。
- 使用本地有界队列和文件状态，不引入 Redis/Kafka/Kubernetes。将来可用相同 `WorkItem/StageResult` 契约替换队列实现。

这是模块化单体，不是巨无霸：模块之间只通过版本化 JSON 和不可变产物交互，上游工具均由 adapter 包裹。

### 2.3 AppShark 的核心、输入、输出和产品适配

**核心：** APK/Manifest 预处理、Soot/Jimple SSA、调用图与 callback 增强、规则解析、指针/污点分析、source-to-sink 路径、sanitizer 和结果生成。官方规则以 Jimple 方法/字段签名表达 source、sink、entry 和 sanitizer；`SliceMode` 可从 source/sink 交汇处选择入口，`DirectMode` 可指定入口。

**原生输入：**

- `apkPath`；
- `config.json5`：输出、规则目录、规则列表、线程、超时、路径长度、whole-process 等；
- JSON 规则：entry/source/sink/sanitizer/traceDepth；
- JDK 11 和 Android platform；`javaSource=true` 时还依赖 JADX。

**原生输出：**

- `results.json`：AppInfo、Manifest/BasicInfo、SecurityInfo/ComplianceInfo、规则结果；
- finding 内的 Jimple `position`、`entryMethod`、`Source`、`Sink`、`target`；
- profiler、日志和可选 HTML/反编译源码详情。

**为什么不能裸给研发：**

- 规则编写要求理解 Jimple 和污点模型；
- 原生输出是引擎证据，不是研发语言的漏洞准入；
- sanitizer 调用不一定证明返回值被使用、分支 fail-closed 或 guard 支配 sink；
- 实测发现 app-label 解析抛出异常时进程仍返回 0，且双夹具在未建模 guard 时都会产生路径。

因此 AppShark 在产品中定位为 **可替换的深扫 Worker**。平台层负责规则治理、资源隔离、完成性验证、guard 复核、状态语义、位置映射、修复建议和开发者报告。

## 3. End-to-end sequence for the vertical slice：纵切端到端时序

```text
Developer  Gateway  Orchestrator  Inspector/JADX  Semgrep  Selector  AppShark  Judge  Report
    |          |          |              |            |        |         |       |      |
    | APK ---->|          |              |            |        |         |       |      |
    |          | request->|              |            |        |         |       |      |
    |          |          |--preflight-->|            |        |         |       |      |
    |          |          |--decompile-->|            |        |         |       |      |
    |          |          |<--facts/coverage-----------|        |         |       |      |
    |          |          |-------------complete tree->|        |         |       |      |
    |          |          |<-------------facts/coverage|        |         |       |      |
    |          |          |---------------------------->|select |         |       |      |
    |          |          |<----------------deep rule batch------|         |       |      |
    |          |          |------------------------------------->| APK   |       |      |
    |          |          |<-------------------------------------| result|       |      |
    |          |          |---------------------------------------------->|merge |      |
    |          |          |<----------------------------------------------|findings     |
    |          |          |----------------------------------------------------->|bundle
    |<---------| report/evidence index                                                       
```

关键顺序约束：

1. Manifest 解析和 JADX 可并行；Semgrep 必须等待 JADX 目录原子完成，不能边写边扫。
2. AppShark 不等待 JADX 源码作为分析输入，但必须等待 Selector 冻结规则批次和 resource profile。
3. 同一 APK 的选定 AppShark 规则在一个进程内批量执行，不能按 Semgrep 单个命中重复冷启动和指针分析。
4. 跨 APK 才做流水线并发：fast lane 高并发，deep lane 按内存有界并发并提供背压。

## 4. Data contracts with concrete examples：数据契约与样例

### 4.1 契约清单与版本规则

| 契约 | Producer | Consumer | 必填字段 | 版本策略 |
|---|---|---|---|---|
| `ScanRequest v1` | C01 | C02 | scan_id、artifact sha256、profile、scenario-pack | 新增可选字段向后兼容；语义变化升 major |
| `StageResult v1` | C03/C04/C05/C07 | C02/C08 | stage、status、producer、timing、coverage、artifacts、errors | status 枚举只增不改 |
| `Fact v1` | C03/C05 | C06/C08 | fact_id、kind、rule_id、anchor、evidence_ref、coverage_ref | 引擎私有字段放 extensions |
| `DeepAnalysisRequest v1` | C06 | C07 | APK sha、rule IDs、timeouts、config/rule hashes | 禁止携带 Semgrep 行号作为 AppShark source/sink |
| `DeepAnalysisResult v1` | C07 | C08 | completion、rule results、engine anchors、coverage、raw refs | 保留原生 target/path |
| `FindingEnvelope v1` | C08 | C09/未来动态层 | finding identity、verdict、evidence level、anchors、coverage gaps | 动态层只追加 evidence，不改静态事实 |
| `EvidenceIndex v1` | C09 | 审计/重放 | path、sha256、producer、schema、retention | 不可变追加 |

### 4.2 稳定坐标模型

原提议“JADX 保持行号一致、Semgrep 用行号指挥 AppShark 连线”不成立。JADX 明确不能保证 100% 反编译，版本、选项、内联与混淆会改变生成行；AppShark 规则与输出基于 Jimple 方法签名、SSA 变量和 call site。

统一位置对象：

```json
{
  "artifact_sha256": "…",
  "semantic_anchor": {
    "class_descriptor": "Ldev/ampkit/fixture/vulnerable/MainActivity;",
    "method_signature": "<dev.ampkit.fixture.vulnerable.MainActivity: void onCreate(android.os.Bundle)>",
    "symbol_role": "sink"
  },
  "engine_anchor": {
    "engine": "appshark",
    "value": "$r5_2"
  },
  "display_location": {
    "producer": "jadx@1.5.5",
    "file": "dev/ampkit/fixture/vulnerable/MainActivity.java",
    "line": 27,
    "mapping_confidence": "method+snippet"
  }
}
```

`finding_id` 由 `artifact_sha256 + scenario_id + semantic source anchor + semantic sink anchor + rule-pack major` 规范化后哈希生成。display line 不参与 identity。

### 4.3 StageResult

```json
{
  "schema_version": "stage-result/v1",
  "scan_id": "scn-static-001-20260723-001",
  "stage": "appshark",
  "status": "degraded",
  "producer": {
    "adapter": "ampkit-appshark-adapter@0.1.0",
    "engine_commit": "60ab8911eabd6b93c0967dbcf634468d274402b0"
  },
  "completion": {
    "process_exit_code": 0,
    "results_json_valid": true,
    "selected_rules": ["DeepLinkWebView"],
    "completed_rules": ["DeepLinkWebView"],
    "warnings": ["APP_LABEL_PARSE_ERROR"]
  },
  "coverage": {
    "mode": "SliceMode",
    "whole_process": false,
    "timeout": false
  },
  "artifacts": ["stage/appshark/results.json", "stage/appshark/profile.json"]
}
```

### 4.4 Scenario-pack

```yaml
schema_version: scenario-pack/v1
id: static-m0
version: 1.0.0
scenarios:
  - id: android.deeplink-webview
    entry_facts: [manifest.exported_browsable_activity]
    fast_source_rules: [android.uri.query-parameter]
    fast_sink_rules: [android.webview.load-url]
    deep_rules: [DeepLinkWebView]
    on_degraded_fast_scan: force_deep
    guard_policy: deeplink-webview-allowlist/v1
    admission:
      taint_path_without_proven_guard: actionable_static
      proven_fail_closed_guard: suppressed
      guard_seen_not_proven: needs_review
```

Semgrep 规则只发现 source/sink/guard Fact。AppShark 规则必须预先评审和版本化，不根据每个文件行号临时拼接。

## 5. State model and failure taxonomy：状态与失败分类

### 5.1 Scan 与 stage 状态

`Scan` 使用 `RECEIVED -> PREFLIGHT -> FAST_ANALYZING -> FAST_COMPLETE -> DEEP_QUEUED/DEEP_SKIPPED -> DEEP_ANALYZING -> REDUCING -> COMPLETED/COMPLETED_PARTIAL`。

每个 stage 独立使用：

- `success`：完成性门通过；
- `degraded`：可用部分结果，但禁止用缺失部分做否定；
- `failed_input`：APK/ZIP/格式无效；
- `tool_error`：崩溃、协议错误或结果损坏；
- `timeout` / `oom`：资源终止；
- `skipped_by_policy`：有带版本的、可审计原因；
- `cache_hit`：引用既有不可变成功产物。

### 5.2 Finding verdict

| verdict | 准入条件 | 报告位置 |
|---|---|---|
| `actionable_static` | 静态配置证据充分，或外部入口 + AppShark 路径 + 无已证明 guard，且相关 stage 完整 | 主报告 |
| `needs_review` | 路径或危险事实存在，但 guard/反射/混淆等语义不能可靠裁决 | 主报告独立分区 |
| `suppressed` | 去重、确定无外部入口，或版本化 guard 模型证明 fail-closed 且支配 sink | 附录 |
| `inconclusive` | timeout/OOM/coverage/能力缺口使结论不完整 | 附录 |

M0 不使用 `confirmed`。未来动态证据可在不修改静态 verdict 历史的情况下产生更高等级结论。

### 5.3 剪枝算法

1. **身份去重：** 同一 scenario + semantic anchors 合并；保留所有 engine evidence。
2. **入口剪枝：** 仅在 Manifest 解析完整且组件不可外部触发已被证明时抑制；未知不能抑制。
3. **快扫门控：** coverage 完整时按场景条件选择深扫；任何关键解析降级执行 `force_deep` 或 `inconclusive`。
4. **数据流剪枝：** AppShark 完整分析未找到路径可抑制该规则候选；timeout、rule dropped、skip false-negative flags 等情况不能抑制。
5. **guard 剪枝：** 必须同时证明受污染值进入校验、校验结果控制分支、拒绝分支 fail-closed、允许分支条件符合策略、guard 支配 sink。只看 API 出现或 sanitizer 名称不够。
6. **第三方处理：** 标注 `first_party/third_party/unknown`；内容哈希可缓存，但应用导出入口到 SDK sink 的路径不得因包名跳过。

## 6. Trust, authorization, privacy, and destructive-action boundaries：信任与安全边界

- Gateway 是授权边界：只接收显式输入，不扫描目录外文件或网络目标。
- APK 是不可信输入：限制压缩条目、总解压量、路径穿越、符号链接、解析时间和文件类型；所有工具使用无网络、非特权、只读输入和临时工作区。
- 不复用可被不同 scan 写入的工作目录；stage 产物先写临时目录，校验后原子发布。
- AppShark/JADX/Semgrep 运行时无外网、无宿主凭据；JVM/进程有 CPU、内存、文件和墙钟限制。
- secret 命中在日志、JSON 和报告中遮罩，原始文件权限最小化。
- 规则包属于可信代码配置，必须签名/哈希、评审、测试并与产物一同记录。
- 动态扩展不因静态扫描授权自动获得设备、账号或后端测试权限。

## 7. Technology choices and rejected alternatives：技术选择与否决方案

### `DES-001` Manifest 解析

**选择：** 自研薄 adapter 调用独立、轻量的 APK/AXML 解析能力；首周可使用已安装 Android SDK 工具或独立库，但输出必须归一化为自有 `ArtifactFacts`。

**不选择：** 复制 MobSF `manifest_analysis`。原因是 MobSF 是 GPL-3.0 的完整平台且内部模块随其框架演进；复制并不能降低维护成本。若需要 MobSF，只作为隔离基线工具。

**失效条件：** 独立解析器无法覆盖 Manifest/Network Security Config 或与 Android 官方工具持续不一致。

### `DES-002` JADX

**选择：** JADX CLI/容器，固定版本和参数，仅产生 Semgrep 输入与展示位置；保留日志和错误率。

**依据：** JADX 官方明确其无法保证 100% 代码成功反编译，并提供多种会改变生成代码的模式/内联参数。

**失效条件：** 目标 APK 的 Java-like 输出解析成功率不足以支持快扫，届时应增加 DEX API index，而不是把错误行号当事实。

### `DES-003` Semgrep CE

**选择：** 用于单文件 AST、regex、secret、source/sink/guard Fact 和候选排序。

**不选择：** 将 CE 当 AppShark 替代。官方文档说明 CE 分析范围是单函数；跨函数/跨文件污点属于 Semgrep Code 专有引擎。若采购 Semgrep Code，仍通过同一 adapter 接入。

**失效条件：** 反编译 Java 的 parse coverage 或吞吐不能达到场景门控要求。

### `DES-004` AppShark

**选择：** pin 到已验证 commit/JDK 11，以进程隔离的深扫 Worker 使用 `SliceMode`/`DirectMode`，`doWholeProcessMode=false`，规则批处理；安全默认关闭会明确引入 false negative 的 skip 开关。

**依据：** 上游文档与源码支持 entry/source/sink/sanitizer、规则选择、指针超时、线程和路径长度；本地 `EXP-APPSHARK-001` 构建成功并在双夹具上产出路径。

**不选择：** 每个 Semgrep 行号动态生成并启动一条 AppShark 规则。AppShark 规则锚点是 Jimple 方法/变量，不是 JADX 行号；重复进程会重复预处理并破坏吞吐。

**失效条件：** 代表 APK 无法在资源目标内完成，或回归召回/稳定性不满足；此时保留 `DeepAnalysisRequest/Result` 契约，替换为其他 DEX 污点引擎。

### `DES-005` 部署与队列

**选择：** 本周模块化单体、本地有界队列、fast/deep 两类进程池。生产并发证据出现后再拆服务。

**不选择：** 首周直接微服务化和消息中间件。当前纵切不需要其复杂度。

**失效条件：** 单机资源隔离、恢复或吞吐无法达到实际并发需求。

## 8. Observability, audit, recovery, and operability：可观测、审计与运维

### 指标

- stage duration、queue wait、CPU time、peak RSS、timeout/OOM；
- JADX error/bad-code 比例、Semgrep parsed files/parse errors；
- candidates、selected rules、AppShark analyzer count/path count/rule dropped；
- pruning reason 分布、actionable/needs_review/suppressed/inconclusive；
- cache hit、cache invalidation reason、partial-report latency。

### 日志与追踪

所有事件包含 `scan_id`、stage、attempt、tool version、rule-pack hash。stdout/stderr 作为证据，结构化事件不以进程 exit code 代替完成性判断。

### AppShark 完成性门

成功至少要求：

1. `results.json` 可解析且 PackageName 与 Inspector 一致；
2. selected rule 均有 completed/analyzer 记录或明确 zero-analyzer；
3. profiler 存在且未 timeout/rule-dropped；
4. 原始日志已归档；
5. 可容忍的元数据警告使 stage 为 `degraded`，但路径证据可继续；结果损坏或规则未完成则为 `tool_error/inconclusive`。

### 缓存与恢复

cache key：

```text
sha256(apk_sha256 | stage | engine_id+version | adapter_version |
       normalized_config_hash | rule_pack_hash | platform_hash | schema_major)
```

缓存按 stage 分层且不可变。运行中断后只复用通过完成性门的阶段；临时目录不作为缓存。使用 SHA-256，不使用 MD5。缓存命中仍生成新的 run ledger，并引用原 producer。

### 目录约定

```text
runs/<scan_id>/
  run.json
  input/artifact.ref
  stage/inspect/
  stage/jadx/
  stage/semgrep/
  stage/appshark/
  normalized/facts.jsonl
  normalized/candidates.jsonl
  result/findings.json
  result/coverage.json
  result/evidence-index.json
  report/
```

## 9. Quality attributes with measurable targets：质量属性

| ID | 属性 | 目标 | 测量边界 |
|---|---|---|---|
| `QA-001` | 快速反馈 | 冷缓存 partial P95 ≤ 90 秒 | 固定 `FIX-STD-001`、固定硬件；含 intake/JADX/Semgrep，不含队列等待 |
| `QA-002` | 完整时延 | 冷缓存 P95 ≤ 300 秒 | 一个 M0 深扫场景；超时必须 partial |
| `QA-003` | 门控召回 | 固定回归集相对 always-on AppShark 的有效路径召回 100% | 所有 gated skip 与 coverage 状态可审计 |
| `QA-004` | 双夹具精度 | 漏洞 actionable；有效 guard 安全夹具不 actionable；ignored-return 反例不 suppressed | 固定构建与规则包 |
| `QA-005` | 隔离 | 任一工具 OOM/崩溃不终止 orchestrator，不污染其他 scan | 故障注入 |
| `QA-006` | 可重放 | 相同 cache key 的 normalized finding identity 100% 一致 | display line 可变化但不参与 identity |
| `QA-007` | 可维护性 | 0 个上游核心 fork；升级只修改锁定版本/adapter/normalizer/rule-pack | 依赖清单与代码所有权审计 |
| `QA-008` | 并发 | fast lane 可独立扩展；deep lane 有界且有背压，不 OOM | 并发基准后确定生产 worker 数 |

标准 APK 画像在首次基准时冻结：APK 字节数、DEX 数、方法数、是否有壳/native 主导、硬件 CPU/内存、缓存状态和规则数必须一并记录。未经该证据，不声称“提升 60%”或“5 分钟已达标”。

## 10. Design risks and planned experiments：设计风险与实验

| ID | 风险/问题 | 最小实验 | 决策门 |
|---|---|---|---|
| `EXP-001` | AppShark 是否能接入 | JDK11 构建、双夹具 SliceMode 扫描、保存 raw result/profile/log | 已通过接入门；guard 与 exit-0 限制已记录 |
| `EXP-002` | guard 剪枝会不会误抑制 | safe/vulnerable/guard-return-ignored/错误分支四夹具 | 四者正确区分才允许 guard 自动 suppress |
| `EXP-003` | Semgrep 门控是否漏深扫路径 | 回归集同时跑 gated 与 always-on AppShark | 有效路径召回 100%，否则扩大 gate 或 force-deep |
| `EXP-004` | 行号映射是否稳定 | 相同 APK 用两组 JADX 展示参数运行 | finding_id 不变、mapping confidence 可解释 |
| `EXP-005` | 5 分钟目标 | `FIX-STD-001` 冷/热缓存各 5 次，记录 P50/P95 与 RSS | partial≤90s、complete≤300s；否则调整规则/资源，不伪报成功 |
| `EXP-006` | 第三方缓存是否安全 | 对相同 SDK hash、不同宿主入口比较 always-on 路径 | 只复用库模型，不跳过宿主到 SDK 的路径 |

当前阻塞实现验收的风险是 `EXP-002/003/005`，但都已有夹具、步骤和失败后的保守行为，不需要重新设计动态系统。

## 11. Traceability table：组件追踪

| 组件 | 纵切步骤 | 产品能力 | 质量属性/验收 |
|---|---|---|---|
| C01 Scan Gateway | 1 | CAP-001 | PAC-001、QA-005 |
| C02 Orchestrator + Ledger | 1-7 | CAP-006 | PAC-003/004/005、QA-001/002/005/006 |
| C03 Artifact Inspector | 1-2 | CAP-001 | SAT-001/002/007、QA-003 |
| C04 JADX Adapter | 2 | CAP-002 | PAC-002/003、SAT-008、QA-001/006 |
| C05 Semgrep Adapter | 3 | CAP-003 | SAT-002、MET-002、QA-001/003 |
| C06 Scenario Selector | 4 | CAP-003、CAP-004 | PAC-004、SAT-003、QA-003 |
| C07 AppShark Worker | 5 | CAP-004 | PAC-001/003/004、SAT-004/005/007、QA-002/005 |
| C08 Guard Evaluator + Static Judge | 6 | CAP-005 | PAC-001/003/008、SAT-004/005/006、QA-004 |
| C09 Report + Evidence Store | 7-8 | CAP-005、CAP-006 | PAC-001/002/006/008、QA-001/002/006 |

所有组件都可追溯到 `SCN-STATIC-001` 或明确质量属性；没有动态 Worker、Agent、设备控制或消息平台等推测性组件。

## 12. Demand 1 implementation chain：Intent 重定向最终实现方式

`android.intent-redirect` 按新 scenario-pack 接入现有 Static M0 主干。实现目标不是让 AI 构建全量 CFG 并喂给 AppShark，而是让 AMPKIT Orchestrator 调用各工具产出各自事实，再由 Normalizer/Static Judge 做证据关联。AI 可以读取受控上下文并解释结论，但不拥有底层事实。

### 12.1 现有主干需要泛化的点

当前代码中的 `SCENARIO_ID = "android.deeplink-webview"`、`DeepLinkWebView.json`、`rules/semgrep/static-m0.yml`、`evaluate_guard()` 和 `judge()` 都是单场景硬编码。需求1落地前，先抽出版本化 scenario-pack：

```yaml
schema_version: scenario-pack/v1
id: static-m1
scenarios:
  - id: android.deeplink-webview
    deep_rules: [DeepLinkWebView]
    guard_policy: deeplink-webview-allowlist/v1
  - id: android.intent-redirect
    deep_rules: [IntentRedirect]
    guard_policy: intent-target-allowlist/v1
```

Orchestrator 仍按 `ScanRequest -> StageResult -> Fact -> DeepAnalysisResult -> FindingEnvelope` 流转；变化只发生在规则包、normalizer 和 judge policy，不改变报告契约。

### 12.2 Intent Redirect 场景链路

```text
APK
 -> Preflight + Manifest/permission facts
 -> JADX decompile + display/index artifacts
 -> optional Semgrep heuristic facts
 -> Scenario Selector selects IntentRedirect
 -> AppShark Worker runs IntentRedirect source/sink rule
 -> Normalizer maps AppShark path to semantic anchors
 -> Intent Guard Evaluator checks package/component/permission defenses
 -> Static Judge emits FindingEnvelope
 -> Report Builder renders evidence chain
```

AppShark 原生输入仍是 APK、规则和 config。JADX 的方法级 CFG/call graph 如实现，只进入 `ContextGraphArtifact`：

```json
{
  "schema_version": "context-graph/v1",
  "producer": "jadx-context-adapter",
  "artifact_sha256": "...",
  "nodes": ["class", "method", "call_site", "api"],
  "edges": ["declares", "calls", "contains_call_site", "may_guard"],
  "evidence_ref": "stage/jadx/context-graph.json"
}
```

该图谱只用于位置映射、可达性解释、guard 上下文查询和 AI 复核；不作为 AppShark 的外部 IR。若未来要让 AppShark 消费外部图谱，必须新建实验并证明不会破坏其 Soot/Jimple source-sink 语义。

### 12.3 Intent Redirect 数据契约差异

`FindingEnvelope` 保持 v1，可在 `extensions.intent_redirect` 中追加场景字段：

```json
{
  "scenario_id": "android.intent-redirect",
  "source": {
    "api_signature": "<android.app.Activity: android.content.Intent getIntent()>",
    "semantic_anchor": {
      "class_descriptor": "Lcom/example/JumpActivity;",
      "method_signature": "<com.example.JumpActivity: void onCreate(android.os.Bundle)>"
    }
  },
  "sink": {
    "api_signature": "<android.content.Context: void startActivity(android.content.Intent)>"
  },
  "extensions": {
    "intent_redirect": {
      "entry_component_exported": true,
      "target_intent_control": "tainted",
      "target_allowlist": "not_proven",
      "signature_permission": "not_proven"
    }
  }
}
```

稳定身份使用 `artifact_sha256 + scenario_id + source semantic anchor + sink semantic anchor + api_signature + rule-pack major`。`bytecode_offset` 或 AppShark/Jimple position 可作为 engine native anchor；JADX line 继续只作为 display location。

### 12.4 Guard policy

`intent-target-allowlist/v1` 至少验证：

1. tainted `Intent` 或 target 参数在 sink 前被绑定到明确可信 package/component；
2. allowlist 的结果控制 sink 分支，拒绝分支 fail-closed；
3. 允许列表不是攻击者可控字符串；
4. exported 入口若依赖 permission，permission 必须由 Manifest 事实证明为签名级或等价内部保护；
5. `resolveActivity`、`setPackage`、`setComponent`、自定义 `checkIntent` 只算 guard seen，除非证明其结果支配 sink。

证明不足时输出 `needs_review`，不得为了降噪直接 `suppressed`。

### 12.5 实现顺序

1. 抽象 scenario-pack loader，把硬编码规则、场景 ID、guard policy 和 remediation 文案移出 `pipeline.py`。
2. 增加 `IntentRedirect.json` AppShark 规则和对应 normalizer，保留 AppShark 每 APK 一个规则批次的约束。
3. 增加可选 Semgrep heuristic：source、sink、setPackage/setComponent、permission/guard-like API fact。
4. 增加 Intent guard evaluator 插件，先覆盖显式 package/component allowlist 与签名级 permission，复杂自定义校验先降级为 `needs_review`。
5. 构建四个固定 APK 夹具：vulnerable、safe allowlist、guard ignored、wrong branch/attacker-controlled allowlist。
6. 复用 `verify_static_slice.sh` 的验收模式，新增 always-on AppShark 对照、故障注入、finding identity 不依赖 JADX line、报告证据完整性检查。
7. 保留 `android.deeplink-webview` 为回归场景，证明多场景化没有破坏已通过的 Static M0。
