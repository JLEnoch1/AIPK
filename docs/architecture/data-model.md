# AIPK 数据模型（肉身 · ER 图）

> 认知顺序第 1 层：先认清数据（实体 + 关系 + 状态），再看结构（骨架）与流程（血液）。
> 本文档从 `ampkit_static/pipeline.py` 的 schema 常量与写盘代码反推，全部字段均可追溯至源码。
> 实体分两簇：**核心数据流**（扫描产生的 fact→candidate→finding 血缘）与**元数据/证据链**（运行环境、完成度、证据打包、缓存）。

## 0. 一次扫描落盘的文件全景

每次 `scan_apk()` 在 `output/` 目录下产出一组文件，这是理解数据模型的入口：

| 文件 | 内容 | 载体实体 |
|---|---|---|
| `run.json` | 扫描总览 + 阶段摘要 | SCAN_RUN / STAGE / TOOL_LOCK / HOST / TIMING / PROCESS_EVENT |
| `facts.jsonl` | semgrep 归一化事实（每行一条） | FACT |
| `candidates.jsonl` | 每场景的筛选候选（每行一条） | CANDIDATE |
| `findings.json` | 最终判定结果（数组） | FINDING |
| `coverage.json` | 覆盖缺口汇总 | COVERAGE |
| `manifest.json` | 证据包清单（含文件哈希） | MANIFEST / MANIFEST_FILE / COMMAND_SNAPSHOT |
| `evidence-index.json` | 全部证据文件索引 | EVIDENCE_INDEX / EVIDENCE_ARTIFACT |
| `report.md` | 人类可读报告 | （派生） |
| `stage/manifest/*` | aapt2 产物 | STAGE 证据 |
| `stage/jadx/*` | jadx 反编译源码 + 日志 | STAGE 证据 |
| `stage/semgrep/results.json` | semgrep 原始结果 | STAGE 证据 |
| `stage/{scenario}/appshark/completion.json` | AppShark 完成度判定 | APPSHARK_COMPLETION |
| `stage/{scenario}/appshark/results.json` | AppShark 结果 | APPSHARK_PATH |
| `stage/{scenario}/appshark/main.log` | AppShark 主日志 | STAGE 证据 |
| `stage/{scenario}/judge/*` | guard 评估轨迹 + 源文件 | GUARD_TRACE |
| `.ampkit-cache/**/ampkit-cache.json` | 引擎缓存元数据 | CACHE_METADATA |

---

## 1. ER 图 A —— 核心数据流（fact → candidate → finding 血缘）

```mermaid
erDiagram
    SCENARIO_PACK ||--|{ SCENARIO : "contains"
    SCAN_RUN }o--|| SCENARIO_PACK : "uses (pack_id)"
    SCAN_RUN ||--o| ARTIFACT : "preflight"
    SCAN_RUN ||--|{ STAGE : "records"
    STAGE }o--|| PRODUCER : "produced_by"
    SCAN_RUN ||--o{ FACT : "emits (facts.jsonl)"
    SCAN_RUN ||--|{ CANDIDATE : "emits (candidates.jsonl)"
    CANDIDATE }o--|| SCENARIO : "selects"
    CANDIDATE }o--o{ FACT : "references (fact_id[])"
    CANDIDATE ||--o{ FINDING : "judged_into"
    FINDING }o--|| APPSHARK_PATH : "derived_from"
    FINDING }o--o| GUARD_TRACE : "evidenced_by"
    SCAN_RUN ||--o| COVERAGE : "summarizes"

    SCAN_RUN {
        string scan_id PK "scan-YYYYMMDDTHHMMSS+tz"
        string state "COMPLETED | COMPLETED_PARTIAL"
        string profile
        string scenario_pack
        string started_at
        string finished_at
    }
    ARTIFACT {
        string sha256 PK "输入 APK 哈希"
        int bytes
        int zip_entries
        int dex_count
        int method_ids_total
    }
    STAGE {
        string stage "preflight|manifest|jadx|semgrep|selector|appshark|judge/*"
        string status "complete|degraded|skipped|unavailable|inconclusive"
        string coverage "complete|degraded|incomplete|not_applicable"
        int elapsed_ms
        int peak_rss_kb
    }
    PRODUCER {
        string name "aapt2|jadx|semgrep|AppShark"
        string version
        string commit "AppShark 专用"
    }
    FACT {
        string fact_id PK "fact_<stable_hash20>"
        string kind "source|sink|guard|other"
        string rule_id
        string anchor "对象: engine|rule_id|path|line|column"
    }
    CANDIDATE {
        string candidate_id PK "cand_<stable_hash20>"
        string scenario_id
        bool selected
        string selection_reason
    }
    FINDING {
        string finding_id PK "fnd_<stable_hash20>"
        string scenario_id
        string verdict "suppressed|needs_review|actionable_static|inconclusive"
        string evidence_level "static_taint_path|static_incomplete"
        string title
        string remediation
    }
    APPSHARK_PATH {
        string position
        string entry_method
        string source
        string sink
        string target
    }
    GUARD_TRACE {
        string path_identity
        string status "proven|seen_not_proven|not_seen|not_proven"
        bool proven
        string policy
    }
    SCENARIO {
        string scenario_id PK
        string title
        string guard_policy
        string sink_method_signature
    }
    COVERAGE {
        string schema_version
        string stages
        string gaps
        string scope
    }
```

## 2. ER 图 B —— 元数据 / 证据链（运行环境 · 完成度 · 打包 · 缓存）

```mermaid
erDiagram
    SCAN_RUN ||--o| TOOL_LOCK : "pin (tool_lock)"
    SCAN_RUN ||--o| HOST : "runs_on"
    SCAN_RUN ||--o| TIMING : "measures"
    SCAN_RUN ||--|{ PROCESS_EVENT : "logs (process_events)"
    SCAN_RUN ||--|| MANIFEST : "attests (manifest.json)"
    SCAN_RUN ||--|| EVIDENCE_INDEX : "indexes (evidence-index.json)"
    SCAN_RUN ||--o{ APPSHARK_COMPLETION : "verifies (per-scenario)"
    MANIFEST ||--|{ MANIFEST_FILE : "lists (files[])"
    MANIFEST ||--|{ COMMAND_SNAPSHOT : "records (command[])"
    EVIDENCE_INDEX ||--|{ EVIDENCE_ARTIFACT : "lists (artifacts[])"
    SCAN_RUN ||--o{ CACHE_METADATA : "caches (.ampkit-cache)"
    MANIFEST }o--|| TOOL_LOCK : "embeds"
    MANIFEST }o--|| HOST : "embeds"

    TOOL_LOCK {
        string ampkit "0.1.0"
        string appshark_commit "git SHA, 见 APPSHARK_COMMIT"
        string scenario_pack "pack_id"
    }
    HOST {
        string platform
        string machine
        int cpu_count
        string python
    }
    TIMING {
        int partial_elapsed_ms "shared stages 耗时"
        int total_elapsed_ms "全流程耗时"
    }
    PROCESS_EVENT {
        string event "process_start"
        string engine "AppShark"
        int count "process_start_count"
        string rule_ids
        bool cache_hit
        string scenario_id
    }
    APPSHARK_COMPLETION {
        bool complete "完成度核心判定"
        int exit_code
        bool timed_out
        string expected_package
        string actual_package
        bool rule_completion_markers
        int path_count
    }
    MANIFEST {
        string run_id "外键 → SCAN_RUN"
        string observed_at
        string purpose "SCN-STATIC-001 scan evidence bundle"
        string input_sha256
        int exit_code
    }
    MANIFEST_FILE {
        string path
        string sha256
        int bytes
    }
    EVIDENCE_INDEX {
        string generated_at
    }
    EVIDENCE_ARTIFACT {
        string path
        string sha256
        int bytes
        string producer "ampkit-static-m0"
        string retention "project-policy"
    }
    CACHE_METADATA {
        string status "complete|degraded"
        string coverage
        int source_files
        string errors
    }
    COMMAND_SNAPSHOT {
        string arg "CLI 参数逐项"
    }
```

---

## 3. 实体字段字典

### 3.1 核心数据流实体

#### SCAN_RUN —— `run.json`（`schema_version: run/v1`）

| 字段 | 类型 | 说明 |
|---|---|---|
| `scan_id` | str | `scan-` + ISO 时间戳，主键 |
| `started_at` / `finished_at` | str | ISO 时间 |
| `state` | enum | 见 §4.1 |
| `profile` | str | 扫描 profile |
| `scenario_pack` | str | 外键 → SCENARIO_PACK.pack_id |
| `artifact` | ARTIFACT | 内嵌 preflight 结果 |
| `tool_lock` | TOOL_LOCK | 内嵌，见 §3.2 |
| `host` | HOST | 内嵌，见 §3.2 |
| `timing` | TIMING | 内嵌，见 §3.2 |
| `stages` | STAGE[] | 阶段摘要数组 |
| `process_events` | PROCESS_EVENT[] | 内嵌，见 §3.2 |
| `fault_injection` | str\|null | 故障注入标签（测试用） |
| `jadx_args_override` | str\|null | jadx 参数覆盖 |

#### ARTIFACT —— preflight（内嵌于 `run.artifact`，不独立落盘）

来自 `preflight()` 对 APK 的检查：

| 字段 | 说明 |
|---|---|
| `sha256` | APK 文件 SHA-256（全流水线的事实锚点） |
| `bytes` / `uncompressed_bytes` | 压缩/解压后大小 |
| `zip_entries` | ZIP 条目数 |
| `dex` | DEX profile 数组 `{name, bytes, method_ids}` |
| `dex_count` / `method_ids_total` / `native_library_count` | 聚合统计 |

#### STAGE —— `run.stages[]`

**统一字段**：`stage`, `status`, `coverage`, `elapsed_ms`, `peak_rss_kb`, `errors[]`, `producer{name,version}`

**阶段特有字段**：

| stage | 特有字段 |
|---|---|
| `manifest` | `facts{package, exported_browsable, component_name_candidates[]}` |
| `jadx` | `source_files`, `warning_count`, `cache{hit,key}` |
| `semgrep` | `fact_count`, `parse_error_count`, `cache{hit,key}` |
| `selector` | `selected`, `reason`, `rule_ids[]`, `fact_counts{}`, `coverage_complete` |
| `appshark` | `path_count`, `process_start_count`, `rule_ids[]`, `cache{hit,key}` |
| `judge/*` | 仅 `complete` 摘要（无 producer） |

#### FACT —— `facts.jsonl`（`schema_version: fact/v1`）

semgrep 原始结果经 `normalize_semgrep()` 归一化，**全扫描共享**（不做 per-scenario 拆分）：

| 字段 | 说明 |
|---|---|
| `fact_id` | `fact_` + `stable_hash(artifact_sha, check_id, path, line)` |
| `kind` | `source` / `sink` / `guard` / `other`（由 rule_id 后缀推断） |
| `rule_id` | semgrep check_id |
| `anchor` | `{engine:"semgrep", rule_id, path, line, column}` |
| `evidence_ref` | `stage/semgrep/results.json` |
| `coverage_ref` | `coverage.json` |

#### CANDIDATE —— `candidates.jsonl`（`schema_version: candidate/v1`）

**每个 scenario 一条**，记录"该场景是否被选中进入深扫（AppShark）"：

| 字段 | 说明 |
|---|---|
| `candidate_id` | `cand_` + `stable_hash(artifact_sha, scenario_id)` |
| `scenario_id` | 外键 → SCENARIO |
| `facts` | `fact_id[]` — **注意**：源码为 `[f["fact_id"] for f in facts]`，即**每个 candidate 都引用同一份全量 fact 列表**，并非按场景过滤的子集（非外键约束，仅关联） |
| `coverage` | `{manifest, jadx, semgrep}` 三阶段覆盖快照 |
| `deep_rule_ids` | 选中时触发的 AppShark rule |
| `selected` | bool（selector 判定） |
| `selection_reason` | 见 §4.2 |

#### FINDING —— `findings.json`（`schema_version: finding/v1`）

每个 AppShark path（或 incomplete）产出**一条** finding：

| 字段 | 说明 |
|---|---|
| `finding_id` | `fnd_` + `stable_hash(artifact_sha, scenario_id, position, source, sink)` |
| `scenario_id` | 外键 → SCENARIO |
| `verdict` | enum，见 §4.3 |
| `evidence_level` | `static_taint_path` \| `static_incomplete` |
| `artifact_sha256` | 外键 → ARTIFACT |
| `entry` | `{package, method?, exported_browsable}` |
| `source` | `{engine_anchor, display}`（display 来自 FACT.anchor） |
| `sink` | `{method_signature, engine_anchor, display}` |
| `taint_path` | AppShark `target[]` 污染路径 |
| `guard` | `{status, policy, evidence_ref}` |
| `coverage_gaps` / `evidence_refs` | 缺口与证据文件引用 |
| `title` / `remediation` | 人类文案（来自 SCENARIO 配置） |

#### APPSHARK_PATH —— AppShark `results.json`（逻辑实体，无独立 schema）

由 `appshark_paths()` 从 `SecurityInfo.<category>.<rule>.vulners[]` 抽取：

| 字段 | 说明 |
|---|---|
| `position` / `entry_method` | 入口定位 / 方法签名 |
| `source` / `sink` | 污染源 / 汇 |
| `target[]` | 完整调用链 |
| `manifest{}` | 关联 manifest 信息 |
| `hash` | AppShark 内部哈希 |

#### GUARD_TRACE —— `stage/{scenario}/judge/guard-traces.json`

由 `judge()` 生成，每个 path 一条：

| 字段 | 说明 |
|---|---|
| `path_identity` | `stable_hash(position, source, sink)` |
| `policy` / `status` / `proven` | guard 评估结果，见 §4.4 |
| `source_file` | 反编译 Java 源路径 |
| `source_evidence_ref` | 复制进证据包后的引用 |
| `proof_obligations{}` | 场景化证明义务（6 项布尔） |
| `trace[]` | 逐 if-block 的评估明细 |

#### COVERAGE —— `coverage.json`（`schema_version: coverage/v1`）

| 字段 | 说明 |
|---|---|
| `scenario_ids` | 本包全部场景 |
| `stages` | `{stage: coverage}` 映射（含 per-scenario appshark） |
| `gaps[]` | `{stage, errors[]}` 覆盖缺口 |
| `scope` | 场景范围说明文案 |

#### SCENARIO / SCENARIO_PACK —— `scenario-pack.json`（静态配置）

**SCENARIO_PACK**（`schema_version: scenario-pack/v1`）：`pack_id`, `scenarios[]`

**SCENARIO** 关键字段：

| 字段 | 说明 |
|---|---|
| `scenario_id` / `title` | 标识 + 标题 |
| `semgrep_rules` / `appshark_rules` | 引擎规则引用 `{rule_file, rule_name, category, slice_mode}` |
| `selector` | 深扫判定 `{manifest_required[], semgrep_required_kinds[], force_deep_on_coverage_degraded}` |
| `guard` | `{policy, sink_method_signature, ...}` |
| `verdicts` / `titles` | guard_status → verdict/title 映射（状态机，见 §4.3） |
| `remediation` / `inconclusive_*` | 修复与兜底文案 |

### 3.2 元数据 / 证据链实体

#### TOOL_LOCK —— 内嵌于 `run.tool_lock` 与 `manifest.tool_lock`

| 字段 | 说明 |
|---|---|
| `ampkit` | 自身版本（当前 `0.1.0`） |
| `appshark_commit` | AppShark git 提交（`APPSHARK_COMMIT` 常量） |
| `scenario_pack` | 场景包 pack_id |

> 作用：把"本次结果由哪套工具链产出"钉死，是缓存 key 与结果复现的依据。

#### HOST —— 内嵌于 `run.host` 与 `manifest.host`

| 字段 | 说明 |
|---|---|
| `platform` | `platform.platform()` |
| `machine` | `platform.machine()` |
| `cpu_count` | `os.cpu_count()` |
| `python` | `platform.python_version()` |

#### TIMING —— 内嵌于 `run.timing`

| 字段 | 说明 |
|---|---|
| `partial_elapsed_ms` | shared stages（preflight+manifest+jadx+semgrep）结束时的耗时 |
| `total_elapsed_ms` | 全流程（含全部场景）耗时 |

#### PROCESS_EVENT —— `run.process_events[]`

每条记录一次 AppShark 子进程启动（每场景一条）：

| 字段 | 说明 |
|---|---|
| `event` | 固定 `process_start` |
| `engine` | 固定 `AppShark` |
| `count` | `process_start_count`（缓存命中为 0） |
| `rule_ids` | 触发的 rule |
| `cache_hit` | 是否命中缓存 |
| `scenario_id` | 所属场景 |

#### APPSHARK_COMPLETION —— `stage/{scenario}/appshark/completion.json`（`schema_version: appshark-completion/v1`）

AppShark 结果"是否可信"的**完成度判定**，是 `appshark.status` 从 `inconclusive` 翻转为 `complete` 的依据：

| 字段 | 说明 |
|---|---|
| `complete` | 核心布尔：`not timed_out and raw and parse_error is None and complete_markers and package_ok` |
| `exit_code` | 子进程退出码 |
| `timed_out` | 是否超时被杀 |
| `expected_package` / `actual_package` | 期望/实际包名（不匹配则不可信） |
| `rule_ids` | 目标 rule |
| `rule_completion_markers` | 日志中出现 `process rule <name>` + `write json to` 且无 `dropped` |
| `path_count` | 解析出的路径数 |
| `errors[]` | 各类失败原因（超时/解析错误/缺 marker/包名不匹配） |

#### MANIFEST —— `manifest.json`（`schema_version: evidence-manifest/v1`）

证据包的"可信交付声明"：

| 字段 | 说明 |
|---|---|
| `run_id` | 外键 → SCAN_RUN.scan_id |
| `observed_at` | 打包时间 |
| `purpose` | 固定 `SCN-STATIC-001 scan evidence bundle` |
| `host` | 内嵌 HOST |
| `input_sha256` | 外键 → ARTIFACT.sha256 |
| `tool_lock` | 内嵌 TOOL_LOCK |
| `command` | COMMAND_SNAPSHOT[]（复现命令） |
| `exit_code` | 固定 0 |
| `files` | MANIFEST_FILE[] |

#### MANIFEST_FILE —— `manifest.files[]`

| 字段 | 说明 |
|---|---|
| `path` | 相对 output 路径 |
| `sha256` | 文件哈希 |
| `bytes` | 大小 |

#### EVIDENCE_INDEX —— `evidence-index.json`（`schema_version: evidence-index/v1`）

| 字段 | 说明 |
|---|---|
| `generated_at` | 生成时间 |
| `artifacts` | EVIDENCE_ARTIFACT[] |

#### EVIDENCE_ARTIFACT —— `evidence-index.artifacts[]`

与 MANIFEST_FILE 字段重叠，但多了保留策略语义：

| 字段 | 说明 |
|---|---|
| `path` / `sha256` / `bytes` | 同 MANIFEST_FILE |
| `producer` | 固定 `ampkit-static-m0` |
| `retention` | 固定 `project-policy` |

> **MANIFEST_FILE vs EVIDENCE_ARTIFACT**：两者描述同一批文件，但视角不同——前者是"交付时的清单"（供审计/复现），后者是"保留策略索引"（供归档/清理）。当前实现里 manifest 排除了 `manifest.json` 与 `evidence-index.json` 自身，evidence-index 排除了 `evidence-index.json` 自身。

#### CACHE_METADATA —— `.ampkit-cache/**/ampkit-cache.json`

jadx 缓存的元数据（semgrep/AppShark 缓存放的是完整 `results.json`/`completion.json`，不单独存元数据）：

| 字段 | 说明 |
|---|---|
| `status` / `coverage` | 缓存时的阶段状态 |
| `source_files` | 反编译出的 .java 数量 |
| `errors` | 阶段错误 |

#### COMMAND_SNAPSHOT —— `manifest.command[]`

复现本次扫描的完整 CLI 调用（逐参数），例如：
```
./ampkit scan <apk> --profile <p> --output <dir> [--always-deep] [--inject-fault <f>]
```

---

## 4. 状态机 / 枚举汇总

### 4.1 `run.state`

| 值 | 条件 |
|---|---|
| `COMPLETED` | 无 inconclusive finding 且无覆盖缺口 |
| `COMPLETED_PARTIAL` | 存在 inconclusive finding **或** 覆盖缺口 |

### 4.2 `stage.status` / `stage.coverage` / `selection_reason`

| stage.status | 含义 |
|---|---|
| `complete` | 阶段完整完成 |
| `degraded` | 有错误但部分可用 |
| `unavailable` | 工具链缺失（aapt2/jadx/semgrep/AppShark/JDK） |
| `skipped` | 被 selector 跳过（仅 appshark） |
| `inconclusive` | AppShark 跑完但判定不完整（仅 appshark） |

| stage.coverage | 含义 |
|---|---|
| `complete` | 全覆盖 |
| `degraded` / `incomplete` | 部分/不完整覆盖 |
| `not_applicable` | 跳过场景（仅 appshark） |

| selection_reason | 条件 |
|---|---|
| `always_on_baseline` | `--always-deep` |
| `fast_gate_match` | manifest + semgrep 门槛命中 |
| `coverage_degraded_force_deep` | 覆盖降级且 forced |
| `complete_coverage_no_candidate` | 覆盖完整但未命中 |

### 4.3 `finding.verdict`（guard_status → verdict，来自 scenario.verdicts）

| guard_status | verdict | 语义 |
|---|---|---|
| `proven` | `suppressed` | 已被 fail-closed allowlist 控制 |
| `seen_not_proven` | `needs_review` | guard 存在但未证明有效 |
| `not_seen` | `actionable_static` | 无 guard，可行动 |
| `not_proven` | `needs_review`（默认兜底） | 反编译源不可用 |
| —（AppShark incomplete） | `inconclusive` | 深扫未完成 |

> ⚠️ **两层枚举语义区分（易混淆点）**：
> - **当前实现态**：`guard.status`（4 值，GuardEvaluator 输出，§4.4）与 `finding.verdict`（4 值，映射结果）是**两层不同枚举**。`proven`/`not_seen`/`seen_not_proven` 属于 `guard.status`，**不是** verdict。
> - **目标态**（`project-state.yaml` concepts 段）：verdict 状态机为 `{needs_review, info, heuristic_only, not_seen, proven, suppressed}` —— 6 值，与当前 4 值**不一致**。目标态把 `proven`/`suppressed`/`not_seen` 直接并入 verdict 空间。
> - 读代码/读图时先确认面对的是哪个态：当前 checkout 只有 static-m0 单场景 slice，`findings.json` 里只会出现 `suppressed/needs_review/actionable_static/inconclusive` 四值。

### 4.4 `guard.status`（GuardEvaluator 输出）

| 值 | 含义 |
|---|---|
| `proven` | 全部 proof_obligations 满足 |
| `seen_not_proven` | 有 sink + guard 迹象但未证明 |
| `not_seen` | 未找到 sink |
| `not_proven` | 反编译源缺失 |

---

## 5. 关键关联链（数据如何串起来）

```
SCAN_RUN ──pack_id──▶ SCENARIO_PACK ──▶ SCENARIO（配置）
   │
   ├─ artifact.sha256 ──(stable_hash 的盐)──▶ 所有 fact_/cand_/fnd_ ID
   │
   ├─ run.stages[] ──▶ STAGE（preflight→manifest→jadx→semgrep→[selector→appshark→judge]*N）
   │
   ├─ tool_lock + host + timing + process_events（运行环境元数据，内嵌）
   │
   ├─ facts.jsonl ──▶ FACT（semgrep 全局事实，被 CANDIDATE.facts[] 引用）
   │
   ├─ candidates.jsonl ──▶ CANDIDATE（每场景 1 条）
   │                            └─ selected=true ──▶ appshark 深扫 ──▶ APPSHARK_PATH[]
   │                                                     │  └─▶ APPSHARK_COMPLETION（完成度判定）
   │                                                     └─ judge ──▶ FINDING + GUARD_TRACE
   │
   └─ manifest.json ──▶ MANIFEST（TOOL_LOCK + HOST + COMMAND_SNAPSHOT + MANIFEST_FILE[]）
        evidence-index.json ──▶ EVIDENCE_INDEX ──▶ EVIDENCE_ARTIFACT[]
```

**一条 finding 的诞生**（数据血缘）：
1. `preflight` 生成 `ARTIFACT.sha256`
2. `manifest`/`jadx`/`semgrep` 生成共享 `FACT[]`
3. `selector` 判定 → `CANDIDATE.selected`
4. 选中则 `AppShark` 产出 `APPSHARK_PATH[]` + `APPSHARK_COMPLETION`（`complete=false` 则直接产 inconclusive finding，跳过 5-6）
5. `judge` 对每个 path 定位源文件 → `evaluate_guard` → `GUARD_TRACE`
6. `verdict_for_guard(status)` 查 `SCENARIO.verdicts` → `FINDING.verdict`
7. `manifest` + `evidence-index` 打包全部文件 → 证据链闭合

---

## 6. 事实锚点：`stable_hash` 是全局唯一性的基石

所有 ID 都通过 `stable_hash(*parts)`（SHA-256 前 20 位）生成，`\0` 连接输入：

| ID | 输入 parts |
|---|---|
| `fact_*` | `(artifact_sha, check_id, path, line)` |
| `cand_*` | `(artifact_sha, scenario_id)` |
| `fnd_*` | `(artifact_sha, scenario_id, position, json.dumps(source), json.dumps(sink))` |
| `path_identity` | `(position, source, sink)` |
| jadx cache key | `(artifact_sha, version, args_key)` — **args 非 rule_sha** |
| semgrep cache key | `(artifact_sha, version, rule_sha)` |
| appshark cache key | `(artifact_sha, engine_sha(jar), rule_sha, "maxThread=1")` — **engine 用 jar 的 sha256** |

这意味着：**同一 APK + 同一工具链 + 同一规则 → 可复现的 ID 与缓存命中**，是整套证据链可验证性的根基。

---

## 7. 实体清单（拆细后全集）

| # | 实体 | 载体 | 簇 |
|---|---|---|---|
| 1 | SCAN_RUN | run.json | 核心 |
| 2 | ARTIFACT | 内嵌（preflight） | 核心 |
| 3 | STAGE | run.stages[] | 核心 |
| 4 | PRODUCER | stage.producer | 核心 |
| 5 | FACT | facts.jsonl | 核心 |
| 6 | CANDIDATE | candidates.jsonl | 核心 |
| 7 | FINDING | findings.json | 核心 |
| 8 | APPSHARK_PATH | appshark/results.json | 核心 |
| 9 | GUARD_TRACE | judge/guard-traces.json | 核心 |
| 10 | SCENARIO_PACK | scenario-pack.json | 核心（配置） |
| 11 | SCENARIO | scenario-pack.json | 核心（配置） |
| 12 | COVERAGE | coverage.json | 核心 |
| 13 | TOOL_LOCK | run.json + manifest.json（内嵌） | 元数据 |
| 14 | HOST | run.json + manifest.json（内嵌） | 元数据 |
| 15 | TIMING | run.json（内嵌） | 元数据 |
| 16 | PROCESS_EVENT | run.process_events[] | 元数据 |
| 17 | APPSHARK_COMPLETION | appshark/completion.json | 元数据 |
| 18 | MANIFEST | manifest.json | 元数据 |
| 19 | MANIFEST_FILE | manifest.files[] | 元数据 |
| 20 | EVIDENCE_INDEX | evidence-index.json | 元数据 |
| 21 | EVIDENCE_ARTIFACT | evidence-index.artifacts[] | 元数据 |
| 22 | CACHE_METADATA | .ampkit-cache/**/ampkit-cache.json | 元数据 |
| 23 | COMMAND_SNAPSHOT | manifest.command[] | 元数据 |
