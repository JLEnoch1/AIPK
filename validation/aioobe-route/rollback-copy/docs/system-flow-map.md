# AIPK 系统流程全景图

> 目标：把整个项目从 APK 输入到报告输出，用时间序、逻辑关系、依赖关系三维视角全部外部化
> 基准：`ampkit_static/` 代码实际实现，不含 LLM（LLM 已标记为 superseded/disabled）

---

## 一、时间序：从 APK 到报告的 12 步

```
 t=0     t=1s     t=5s     t=5min    t=6min    t=6min    t=30min   t=30min    t=31min   t=31min   t=31min   t=32min
  │        │        │        │         │         │         │         │          │         │         │         │
  ▼        ▼        ▼        ▼         ▼         ▼         ▼         ▼          ▼         ▼         ▼         ▼
┌───┐  ┌──────┐  ┌──────┐  ┌──────┐  ┌──────┐  ┌──────┐  ┌──────────┐ ┌──────┐  ┌──────┐  ┌──────┐  ┌──────┐  ┌──────┐
│ 1 │  │  2   │  │  3   │  │  4   │  │  5   │  │  6   │  │    7     │ │  8   │  │  9   │  │ 10   │  │ 11   │  │ 12   │
│APK│→│Prefl.│→│Manif.│→│JADX  │→│Semgr.│→│Selec.│→│FlowDroid │→│AppSh.│→│Judge │→│UNION │→│Evid. │→│Report│
│In │  │      │  │      │  │      │  │      │  │      │  │          │ │      │  │      │  │      │  │Chain │  │      │
└───┘  └──────┘  └──────┘  └──────┘  └──────┘  └──────┘  └──────────┘ └──────┘  └──────┘  └──────┘  └──────┘  └──────┘

  步骤 1-3: 串行（每步依赖前一步完成）
  步骤 4: 依赖步骤 3（JADX 源码树）
  步骤 5: 依赖步骤 2+3+4（manifest + jadx + semgrep facts）
  步骤 6+7: 依赖步骤 5（selected scenarios），可并行
  步骤 8: 依赖步骤 6+7（taint paths）
  步骤 9: 依赖步骤 8（合并后 findings）
  步骤 10: 依赖步骤 9（graded findings）
  步骤 11: 依赖步骤 10（enriched findings + detection matrix）
  步骤 12: 依赖步骤 11（所有输出物）
```

---

## 二、数据流图：每个模块的输入与输出

```
                          ┌─────────────────────────────────────────────────────────────────────┐
                          │                        输入: APK 文件                              │
                          └─────────────────────────────┬───────────────────────────────────┘
                                                        │
                          ┌─────────────────────────────▼───────────────────────────────────┐
                          │ Step 1: preflight()                                            │
                          │ ┌──────────────────────────────────────────────────────────────┐ │
                          │ │ 输入: APK path                                               │ │
                          │ │ 处理: ZIP 校验 / SHA-256 / DEX header / 大小限制              │ │
                          │ │ 输出: ArtifactFacts {sha256, bytes, dex_profile, zip_entries} │ │
                          │ │ 耗时: <1s                                                     │ │
                          │ └──────────────────────────────────────────────────────────────┘ │
                          └─────────────────────────────┬───────────────────────────────────┘
                                                        │
                    ┌───────────────────────────────────┼───────────────────────────────────┐
                    │                                   │                                   │
    ┌───────────────▼──────────────┐   ┌───────────────▼──────────────┐                    │
    │ Step 2: inspect_manifest()   │   │ Step 3: run_jadx()           │                    │
    │ ┌──────────────────────────┐ │   │ ┌──────────────────────────┐ │                    │
    │ │ 输入: APK path           │ │   │ │ 输入: APK + ArtifactFacts│ │                    │
    │ │ 处理: aapt2 dump xmltree │ │   │ │ 处理: jadx CLI 反编译    │ │                    │
    │ │ 输出: ManifestFacts {    │ │   │ │ 输出: ① sources/ 目录   │ │                    │
    │ │   package, components,   │ │   │ │       ② JadxCoverage    │ │                    │
    │ │   exported_*, browsable, │ │   │ │ 耗时: 3-5min            │ │                    │
    │ │   debuggable, backup,    │ │   │ └──────────────────────────┘ │                    │
    │ │   permissions, task_risk │ │   │             │                 │                    │
    │ │ }                        │ │   │             │                 │                    │
    │ │ 耗时: <1s                │ │   │             ▼                 │                    │
    │ └──────────────────────────┘ │   │ ┌──────────────────────────┐ │                    │
    └───────────────┬──────────────┘   │ │ Step 4: run_semgrep()   │ │                    │
                    │                  │ │ ┌──────────────────────┐ │ │                    │
                    │                  │ │ │ 输入: ① sources/    │ │ │                    │
                    │                  │ │ │       ② 96条规则    │ │ │                    │
                    │                  │ │ │       ③ ScenarioPack │ │ │                    │
                    │                  │ │ │ 处理: AST pattern   │ │ │                    │
                    │                  │ │ │ 输出: Fact[] {       │ │ │                    │
                    │                  │ │ │   fact_id, kind,     │ │ │                    │
                    │                  │ │ │   scenario_id,       │ │ │                    │
                    │                  │ │ │   anchor, rule_id    │ │ │                    │
                    │                  │ │ │ }                    │ │ │                    │
                    │                  │ │ │ 耗时: 10-30s        │ │ │                    │
                    │                  │ │ └──────────────────────┘ │ │                    │
                    │                  │ └───────────────┬──────────┘ │                    │
                    │                  └─────────────────┼────────────┘                    │
                    │                                    │                                 │
                    │        ┌───────────────────────────┼───────────────────────────┐     │
                    │        │ Step 5: select_deep() × N scenarios                    │     │
                    │        │ ┌──────────────────────────────────────────────────────┐│     │
                    │        │ │ 输入: ① ManifestFacts     ② JadxCoverage           ││     │
                    │        │ │       ③ SemgrepCoverage   ④ Fact[]                  ││     │
                    │        │ │       ⑤ ScenarioConfig (per scenario)               ││     │
                    │        │ │ 处理: manifest门控 + semgrep门控 + taint默认全扫     ││     │
                    │        │ │ 输出: SelectorResult {selected, rule_ids, reason}    ││     │
                    │        │ │ 耗时: <1s                                             ││     │
                    │        │ └──────────────────────────────────────────────────────┘│     │
                    │        └───────────────────────────┬───────────────────────────┘     │
                    │                                    │                                 │
                    │          ┌─────────────────────────┼─────────────────────────┐       │
                    │          │                         │                         │       │
    ┌───────────────▼──────────▼───┐  ┌─────────────────▼───────────────────────┐       │
    │ Step 6: signature_discovery() │  │ Step 7: FlowDroid + AppShark (并行)    │       │
    │ ┌──────────────────────────┐ │  │ ┌─────────────────────────────────────┐ │       │
    │ │ 输入: ① sources/ (JADX) │ │  │ │ FlowDroid:                         │ │       │
    │ │       ② Fact[] (source)  │ │  │ │   输入: APK + platform +           │ │       │
    │ │       ③ ScenarioConfig   │ │  │ │         source/sink signatures     │ │       │
    │ │ 处理: Semgrep锚点→       │ │  │ │   输出: TaintPath[] (XML→归一化)  │ │       │
    │ │       Soot方法签名       │ │  │ │   耗时: 10-30min                   │ │       │
    │ │ 输出: source_signatures[]│ │  │ │   路由: source+sink双端→per scenario│ │       │
    │ │ 耗时: <1s                │ │  │ ├─────────────────────────────────────┤ │       │
    │ └──────────────────────────┘ │  │ │ AppShark:                          │ │       │
    └───────────────┬──────────────┘  │ │   输入: APK + rule JSON + JDK11    │ │       │
                    │                  │ │   输出: TaintPath[] (per rule)     │ │       │
                    │                  │ │   耗时: 2-5min                     │ │       │
                    │                  │ │   范围: B01/B02/C01 only           │ │       │
                    │                  │ └─────────────────────────────────────┘ │       │
                    │                  └─────────────────────────┬───────────────┘       │
                    │                                            │                       │
                    │              ┌─────────────────────────────▼─────────────────────┐   │
                    │              │ Step 8: judge() × N scenarios (per-scenario)      │   │
                    │              │ ┌─────────────────────────────────────────────────┐│   │
                    │              │ │ 输入: ① ArtifactFacts   ② ManifestFacts        ││   │
                    │              │ │       ③ Fact[]          ④ TaintPath[]           ││   │
                    │              │ │       ⑤ sources/ (JADX) ⑥ SelectorResult        ││   │
                    │              │ │       ⑦ ScenarioConfig                           ││   │
                    │              │ │                                                   ││   │
                    │              │ │ 处理:                                              ││   │
                    │              │ │   8a. source_mapper: Jimple→JADX 行号映射       ││   │
                    │              │ │   8b. guard_evaluators: 证明义务检查             ││   │
                    │              │ │   8c. heuristic fallback: AppShark失败时的兜底  ││   │
                    │              │ │                                                   ││   │
                    │              │ │ 输出: Finding[] {                                 ││   │
                    │              │ │   finding_id, scenario_id, verdict,              ││   │
                    │              │ │   evidence_level, source, sink, taint_path,     ││   │
                    │              │ │   guard, location, engines                       ││   │
                    │              │ │ }                                                 ││   │
                    │              │ │ 耗时: 秒级 (per finding)                         ││   │
                    │              │ └─────────────────────────────────────────────────┘│   │
                    │              └─────────────────────────┬───────────────────────────┘   │
                    │                                        │                               │
                    │              ┌─────────────────────────▼───────────────────────────┐   │
                    │              │ Step 9: union_aggregator (UNION 合并)                │   │
                    │              │ ┌─────────────────────────────────────────────────┐ │   │
                    │              │ │ 输入: all_findings[] (from all scenarios)        │ │   │
                    │              │ │ 处理: 按 (scenario_id, source, sink) 去重合并    │ │   │
                    │              │ │       取最高 verdict + 最高 evidence_level       │ │   │
                    │              │ │       合并 engines[] + evidence_refs[]           │ │   │
                    │              │ │ 输出: merged_findings[] (去重后)                 │ │   │
                    │              │ │ 铁律: 只合并不删除                               │ │   │
                    │              │ └─────────────────────────────────────────────────┘ │   │
                    │              └─────────────────────────┬───────────────────────────┘   │
                    │                                        │                               │
                    │              ┌─────────────────────────▼───────────────────────────┐   │
                    │              │ Step 10: evidence_chain + grade_verdict               │   │
                    │              │ ┌─────────────────────────────────────────────────┐ │   │
                    │              │ │ 输入: merged_findings[]                           │ │   │
                    │              │ │                                                   │ │   │
                    │              │ │ 处理 A: 4维证据评分 (每维 0-2):                   │ │   │
                    │              │ │   ┌──────────┬────────────────────────────────┐ │ │   │
                    │              │ │   │ exposure │ 组件是否暴露 (exported/browsable)│ │ │   │
                    │              │ │   │ dataflow │ 是否有 source→sink 路径         │ │ │   │
                    │              │ │   │ guard    │ 防护是否有效 (无=2, 证明有效=0) │ │ │   │
                    │              │ │   │complete  │ 分析是否完整完成                 │ │ │   │
                    │              │ │   └──────────┴────────────────────────────────┘ │ │   │
                    │              │ │                                                   │ │   │
                    │              │ │ 处理 B: Verdict 定级:                             │ │   │
                    │              │ │   proven:       4维均≥1, total≥6, dataflow=2    │ │   │
                    │              │ │   suppressed:   taint path + guard 证明有效      │ │   │
                    │              │ │   needs_review: 有证据但不充分                    │ │   │
                    │              │ │   heuristic_only: 仅有模式匹配                    │ │   │
                    │              │ │   not_seen:     无证据                            │ │   │
                    │              │ │   inconclusive: 分析未完成                         │ │   │
                    │              │ │                                                   │ │   │
                    │              │ │ 输出: graded_findings[] (含 evidence_chain)      │ │   │
                    │              │ └─────────────────────────────────────────────────┘ │   │
                    │              └─────────────────────────┬───────────────────────────┘   │
                    │                                        │                               │
                    │              ┌─────────────────────────▼───────────────────────────┐   │
                    │              │ Step 11: report_fields + full_validation             │   │
                    │              │ ┌─────────────────────────────────────────────────┐ │   │
                    │              │ │ report_fields:                                    │ │   │
                    │              │ │   OWASP M1-M10 映射                               │ │   │
                    │              │ │   CVSS 3.1 Base Score 计算                       │ │   │
                    │              │ │   severity / description / impact / remediation   │ │   │
                    │              │ │                                                   │ │   │
                    │              │ │ full_validation:                                  │ │   │
                    │              │ │   70 项检测矩阵 (detection matrix)                │ │   │
                    │              │ │   catalog resolution / evidence coverage          │ │   │
                    │              │ │   coverage_contract_pass                          │ │   │
                    │              │ └─────────────────────────────────────────────────┘ │   │
                    │              └─────────────────────────┬───────────────────────────┘   │
                    │                                        │                               │
                    │              ┌─────────────────────────▼───────────────────────────┐   │
                    │              │ Step 12: 输出产物                                     │   │
                    │              │ ┌─────────────────────────────────────────────────┐ │   │
                    │              │ │ run.json          — 扫描元数据 + 阶段状态       │ │   │
                    │              │ │ findings.json     — 合并后 graded findings       │ │   │
                    │              │ │ findings-raw.json — UNION 前 findings (重放)     │ │   │
                    │              │ │ facts.jsonl       — Semgrep 原始 facts           │ │   │
                    │              │ │ candidates.jsonl  — 候选记录                     │ │   │
                    │              │ │ coverage.json     — 覆盖率 + 缺口               │ │   │
                    │              │ │ detection-matrix.json — 70 项检测矩阵            │ │   │
                    │              │ │ evidence-index.json — 证据索引                   │ │   │
                    │              │ │ report/           — Markdown/HTML/JSON 报告      │ │   │
                    │              │ └─────────────────────────────────────────────────┘ │   │
                    │              └─────────────────────────────────────────────────────┘   │
                    └──────────────────────────────────────────────────────────────────────────┘
```

---

## 三、依赖关系矩阵

**行 = 消费者（需要输入），列 = 生产者（提供输出），✓ = 依赖**

| 消费者 ↓ \\ 生产者 → | preflight | manifest | jadx | semgrep | scenario_pack | selector | sig_discovery | flowdroid | appshark | source_mapper | guard_eval | union_agg | evidence_chain |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| **manifest** | ✓ | | | | | | | | | | | | |
| **jadx** | ✓ | | | | | | | | | | | | |
| **semgrep** | | | ✓ | | ✓ | | | | | | | | |
| **selector** | | ✓ | ✓ | ✓ | ✓ | | | | | | | | |
| **sig_discovery** | | | ✓ | ✓ | ✓ | | | | | | | | |
| **flowdroid** | ✓ | | | | ✓ | ✓ | ✓ | | | | | | |
| **appshark** | ✓ | ✓ | | | ✓ | ✓ | | | | | | | |
| **judge** | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | | ✓ | ✓ | ✓ | ✓ | | |
| **union_agg** | | | | | | | | | | | | | |
| **evidence_chain** | | ✓ | | | | | | | | | | ✓ | |
| **report_fields** | | | | | | | | | | | | ✓ | |
| **full_validation** | | ✓ | | ✓ | ✓ | | | | | | | ✓ | |

---

## 四、逻辑关系：模块间的三种关系

### 4.1 串行依赖（必须等前一步完成）

```
preflight ──→ manifest ──→ jadx ──→ semgrep ──→ selector ──→ [flowdroid + appshark] ──→ judge ──→ union ──→ evidence_chain ──→ report
```

| 串行对 | 原因 |
|--------|------|
| preflight → manifest | 需要 SHA-256 和 ZIP 校验结果 |
| jadx → semgrep | Semgrep 必须扫描完整的 JADX 源码树，不能边写边扫 |
| semgrep → selector | Selector 需要 Fact[] 来做门控决策 |
| selector → flowdroid/appshark | 需要知道哪些场景被选中 |
| flowdroid/appshark → judge | Judge 需要 taint paths 来做裁决 |
| judge → union | UNION 需要 judge 产出的 findings |
| union → evidence_chain | 评分需要合并后的 findings |

### 4.2 并行关系（可同时执行）

```
                    ┌─ manifest ──┐
preflight ──→       │             │ ──→ selector ──→ ┌─ flowdroid ──┐ ──→ judge
                    └─ jadx ─────┘                   └─ appshark ───┘
                          │
                          └─→ semgrep
```

| 并行对 | 条件 |
|--------|------|
| manifest ∥ jadx | 两者都只依赖 preflight，互不依赖 |
| flowdroid ∥ appshark | 两者都依赖 selector，互不依赖 |

### 4.3 共享资源（多消费者读同一生产者）

```
┌─────────────────────────────────────────────────────────────┐
│                    共享资源                                   │
│                                                              │
│  ┌─────────────┐    ┌─────────────┐    ┌─────────────────┐ │
│  │  sources/   │    │ ScenarioPack│    │ ManifestFacts    │ │
│  │  (JADX 产)  │    │ (配置中心)  │    │ (aapt2 产)      │ │
│  └──────┬──────┘    └──────┬──────┘    └──────┬──────────┘ │
│         │                  │                  │             │
│    ┌────┼────┐        ┌────┼────┐        ┌────┼────┐      │
│    │    │    │        │    │    │        │    │    │      │
│    ▼    ▼    ▼        ▼    ▼    ▼        ▼    ▼    ▼      │
│  semgrep guard source  select flowdroid  select judge  │
│          eval. mapper  or   appshark   or   heuristic  │
│                      deep  sig_disc.  deep              │
└─────────────────────────────────────────────────────────────┘
```

---

## 五、黑板推演：一条 Finding 的诞生全过程

> 以 `android.intent-redirect` 场景为例，追踪从 APK 输入到最终报告的完整路径

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                              黑板 (Blackboard)                               │
│                                                                              │
│  时间线    │  数据结构              │  模块                │  变化            │
│  ─────────┼────────────────────────┼──────────────────────┼─────────────────│
│  t=0      │  APK 文件              │  (外部输入)          │  初始状态        │
│  t=1s     │  ArtifactFacts         │  preflight()         │  +sha256, +dex  │
│  t=2s     │  ManifestFacts         │  inspect_manifest()  │  +exported,     │
│           │  {exported_activity:   │                      │   +browsable,   │
│           │   true, browsable:true}│                      │   +permissions  │
│  t=5min   │  sources/ 目录         │  run_jadx()          │  +Java源码树    │
│  t=6min   │  Fact[] +=             │  run_semgrep()       │  +source锚点    │
│           │    {kind:"source",     │                      │  +sink锚点      │
│           │     rule:"intent-      │                      │  +guard锚点     │
│           │      redirect.source"} │                      │                 │
│           │    {kind:"sink",       │                      │                 │
│           │     rule:"intent-      │                      │                 │
│           │      redirect.sink"}   │                      │                 │
│           │    {kind:"guard",      │                      │                 │
│           │     rule:"intent-      │                      │                 │
│           │      redirect.guard"}  │                      │                 │
│  t=6min   │  SelectorResult        │  select_deep()       │  +selected=true │
│           │  {selected: true,      │                      │  +reason=       │
│           │   reason: "taint_      │                      │   "taint_model_ │
│           │   model_full_scan"}    │                      │    full_scan"   │
│  t=6min   │  source_signatures[]   │  signature_discovery │  +Soot签名      │
│           │  (from Semgrep锚点)    │                      │                 │
│  t=30min  │  TaintPath[] (FlowDroid)│ run_flowdroid()    │  +路径节点列表   │
│           │  [{source: getIntent(), │                      │  +source_stmt   │
│           │    sink: startActivity()│                      │  +sink_stmt     │
│           │    path: [node1, ...]}] │                      │  +access_path   │
│  t=30min  │  TaintPath[] (AppShark) │ run_appshark()     │  +路径(可能为空) │
│  t=30min  │  MappedNodes[]         │  source_mapper       │  +file:line     │
│           │  [{class: "JumpAct.",  │                      │  +precision:    │
│           │    method: "onCreate", │                      │   "statement"   │
│           │    line: 42,           │                      │                 │
│           │    precision:          │                      │                 │
│           │     "statement"}]      │                      │                 │
│  t=31min  │  GuardResult           │  guard_evaluators    │  +status:       │
│           │  {policy: "intent-     │  (IntentRedirect     │   "not_seen"    │
│           │   target-allowlist/v1",│   GuardEvaluator)    │  +proven: false  │
│           │   status: "not_seen",  │                      │  +obligations:  │
│           │   proven: false,       │                      │   all False     │
│           │   obligations: {       │                      │                 │
│           │    same_tainted: true, │                      │                 │
│           │    guard_seen: false,  │                      │                 │
│           │    ...}}               │                      │                 │
│  t=31min  │  Finding (pre-union)   │  judge()             │  +verdict:      │
│           │  {scenario_id:         │                      │   "actionable_  │
│           │   "android.intent-     │                      │    static"      │
│           │    redirect",           │                      │  +evidence:     │
│           │   verdict: "actionable │                      │   "static_taint │
│           │    _static",           │                      │    _path"       │
│           │   evidence_level:      │                      │                 │
│           │    "static_taint_path"}│                      │                 │
│  t=31min  │  MergedFinding         │  union_aggregator    │  +engines:      │
│           │  (UNION 合并后)        │                      │   ["flowdroid"] │
│           │                        │                      │  (如果AppShark  │
│           │                        │                      │   也有路径则    │
│           │                        │                      │   合并)         │
│  t=31min  │  GradedFinding         │  evidence_chain      │  +4维评分:      │
│           │  {evidence_chain: [...],│  + grade_verdict    │   exp=2,df=2,   │
│           │   verdict_grading: {    │                      │   guard=2,comp=2│
│           │     dimensions: {       │                      │  +total=8       │
│           │       exposure: 2,      │                      │  +verdict:      │
│           │       dataflow: 2,      │                      │   "proven"      │
│           │       guard: 2,         │                      │  (从actionable  │
│           │       completeness: 2}, │                      │   升级)         │
│           │     total: 8}}          │                      │                 │
│  t=31min  │  EnrichedFinding        │  report_fields       │  +OWASP: M3,M4  │
│           │  {report: {             │                      │  +CVSS: 6.5     │
│           │    severity: "Medium",  │                      │  +description   │
│           │    owasp: [...],        │                      │  +remediation   │
│           │    cvss: {...}}}         │                      │                 │
│  t=32min  │  最终输出               │  写入文件系统        │  findings.json  │
│           │                        │                      │  report/        │
└─────────────────────────────────────────────────────────────────────────────┘
```

---

## 六、模块依赖关系图（Mermaid）

```mermaid
graph TD
    subgraph 输入
        APK["APK 文件"]
        SP["scenario-pack.json"]
        RULES["rules/ (Semgrep + AppShark)"]
    end

    subgraph "Phase 0: Preflight"
        PF["preflight()"]
    end

    subgraph "Phase 1: Static Analysis"
        MANIFEST["inspect_manifest()"]
        JADX["run_jadx()"]
        SEMGREP["run_semgrep()"]
    end

    subgraph "Phase 2: Deep Analysis"
        SELECT["select_deep() ×N"]
        SIGDISC["signature_discovery()"]
        FD["run_flowdroid()"]
        AS["run_appshark()"]
    end

    subgraph "Phase 3: Judge & Aggregation"
        SMAP["source_mapper"]
        GUARD["guard_evaluators"]
        JUDGE["judge()"]
        UNION["union_aggregator"]
        ECHAIN["evidence_chain<br/>+ grade_verdict"]
    end

    subgraph "Phase 4: Reporting"
        RF["report_fields"]
        FV["full_validation"]
        OUTPUT["输出产物"]
    end

    %% 输入
    APK --> PF
    SP --> SEMGREP
    SP --> SELECT
    SP --> FD
    SP --> AS
    SP --> GUARD
    SP --> FV
    RULES --> SEMGREP
    RULES --> AS

    %% Phase 0 → 1
    PF --> MANIFEST
    PF --> JADX

    %% Phase 1 内部
    JADX --> SEMGREP
    MANIFEST --> SELECT
    JADX --> SELECT
    SEMGREP --> SELECT

    %% Phase 1 → 2
    SEMGREP --> SIGDISC
    JADX --> SIGDISC
    SELECT --> FD
    SELECT --> AS
    SIGDISC --> FD
    MANIFEST --> AS

    %% Phase 2 → 3
    FD --> JUDGE
    AS --> JUDGE
    JADX --> SMAP
    FD --> SMAP
    AS --> SMAP
    SMAP --> JUDGE
    JADX --> GUARD
    GUARD --> JUDGE
    MANIFEST --> JUDGE
    SEMGREP --> JUDGE

    %% Phase 3 内部
    JUDGE --> UNION
    UNION --> ECHAIN

    %% Phase 3 → 4
    ECHAIN --> RF
    ECHAIN --> FV
    SEMGREP --> FV
    MANIFEST --> FV
    RF --> OUTPUT
    FV --> OUTPUT

    %% 样式
    style PF fill:#e8f5e9
    style MANIFEST fill:#e3f2fd
    style JADX fill:#e3f2fd
    style SEMGREP fill:#e3f2fd
    style SELECT fill:#fff3e0
    style SIGDISC fill:#fff3e0
    style FD fill:#fff3e0
    style AS fill:#fff3e0
    style SMAP fill:#f3e5f5
    style GUARD fill:#f3e5f5
    style JUDGE fill:#f3e5f5
    style UNION fill:#f3e5f5
    style ECHAIN fill:#f3e5f5
    style RF fill:#fce4ec
    style FV fill:#fce4ec
    style OUTPUT fill:#fce4ec
```

---

## 七、数据契约流转表

| 步骤 | 生产者 | 产出数据结构 | 消费者 | 生命周期 |
|------|--------|-------------|--------|---------|
| 1 | preflight | `ArtifactFacts{sha256, bytes, dex_profile}` | manifest, jadx, flowdroid, appshark | 不可变 |
| 2 | inspect_manifest | `ManifestFacts{package, components, exported_*, permissions}` | selector, judge, appshark, evidence_chain, full_validation | 不可变 |
| 3 | run_jadx | `sources/ (文件树) + JadxCoverage` | semgrep, sig_discovery, source_mapper, guard_eval, judge | 不可变 |
| 4 | run_semgrep | `Fact[]{fact_id, kind, scenario_id, anchor, rule_id}` | selector, sig_discovery, judge, union, full_validation | 不可变 |
| 5 | select_deep | `SelectorResult{selected, rule_ids, reason}` | flowdroid, appshark, judge | 不可变 |
| 6 | signature_discovery | `source_signatures[]{signature, anchor, fact_id}` | flowdroid | 不可变 |
| 7a | run_flowdroid | `TaintPath[]{source, sink, path_nodes, engine}` | source_mapper, judge | 不可变 |
| 7b | run_appshark | `TaintPath[]{rule_id, source, sink, target}` | source_mapper, judge | 不可变 |
| 8a | source_mapper | `MappedNode[]{file, line, method, precision}` | judge, report | 不可变 |
| 8b | guard_evaluators | `GuardResult{policy, status, proven, obligations}` | judge, evidence_chain | 不可变 |
| 8c | judge | `Finding[]{finding_id, verdict, evidence_level, source, sink, guard}` | union_aggregator | 可变(verdict会被覆盖) |
| 9 | union_aggregator | `MergedFinding[]{engines[], union_meta}` | evidence_chain | 不可变 |
| 10 | evidence_chain | `GradedFinding{verdict, evidence_chain, verdict_grading, confidence}` | report_fields, full_validation | 可变(verdict被grade_verdict覆盖) |
| 11a | report_fields | `ReportFields{severity, owasp, cvss, description, remediation}` | 输出 | 不可变 |
| 11b | full_validation | `DetectionMatrix{70 items, coverage_contract_pass}` | 输出 | 不可变 |

---

## 八、关键不变量（铁律）

| # | 不变量 | 代码保障 |
|---|--------|---------|
| 1 | **UNION 不删除** — 合并只去重，不丢失任何 observation | `union_aggregator.py` 铁律 |
| 2 | **Judge 只降级不删除** — verdict 可以从 proven 降到 needs_review，不能反过来删 finding | `evidence_chain.py` grade_verdict |
| 3 | **Guard proven 必须全部义务满足** — 任何一项未证明，只能给 seen_not_proven | `guard_evaluators.py` proof_obligations |
| 4 | **LLM 不进 UNION** — LLM 输出挂到 `llm_semantic_reviews`，不参与聚合和定级 | `pipeline.py` attach_llm_semantic_reviews |
| 5 | **0 path ≠ 安全** — FlowDroid/AppShark 完整无路径是 analyzed_no_path，timeout/OOM 是 inconclusive | `evidence_chain.py` completeness 评分 |
| 6 | **proven 需 4 维门槛** — 不能只靠引擎计数，共享 callgraph 的引擎不算独立证据 | DEC-026, 4维证据评分 |
| 7 | **报告不修改 finding** — report_fields 只读 finding，不回写 verdict/confidence | `report_fields.py` 只追加 report 字段 |
