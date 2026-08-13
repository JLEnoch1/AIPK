# AMPKIT 流水线任务分解表

> 每行是一个步骤，列是：做什么、依赖什么输入、产出什么中间结果、不确定和假设、相关文档和代码。

---

## 一、扫描流水线步骤

| # | 步骤 | 做什么 | 依赖输入 | 产出（中间结果） | 不确定与假设 | 相关文档 |
|---|------|--------|---------|-----------------|-------------|---------|
| 1 | **Gateway** | 校验 APK ZIP 边界、计算 SHA-256、生成 scan_id、验证 profile | APK 文件、profile 名 | `ScanRequest` (scan_id, artifact_sha256, profile) | 假设 APK 是本企业自有且明确授权审计的；不校验授权本身 | `03_system_design.md` C01; `01_product_brief.md` IN-001; `ampkit_static/cli.py` |
| 2 | **aapt2 → Manifest 解析** | 提取 AndroidManifest.xml 中的组件、权限、intent-filter、exported 状态 | APK 文件 | `ArtifactFacts`: exported Activity/Service/Receiver/Provider 列表、权限声明、intent-filter、网络/备份配置 | 假设 aapt2 能正确解析所有 Manifest 变体；含 shell 资源的 APK 可能部分失败 | `03_system_design.md` C03, DES-001; `ampkit_static/pipeline.py` |
| 3 | **JADX 反编译** | 固定参数将 DEX → Java 源码，记录反编译错误率，建立展示位置索引 | APK 文件 | 源码树、`JadxCoverage` (error_rate, bad_code_count)、location map | **JADX 不保证 100% 反编译成功**；混淆、内联、版本变化会改变生成行号；行号只用于展示，不用于 finding identity | `03_system_design.md` C04, DES-002, EXP-004; `ampkit_static/pipeline.py` |
| 4 | **Semgrep 快速扫描** | 在 JADX 源码上运行 96 条规则，发现 source/sink/guard/config 锚点 | JADX 源码树（必须原子完成）、Semgrep 规则子集 | `Fact[]`: source/sink/guard 锚点 + parse coverage | **Semgrep CE 只做单函数分析**，不能声称跨函数数据流可达性；parse error 可能导致部分文件跳过 | `03_system_design.md` C05, DES-003, EXP-003; `rules/semgrep/`; `ampkit_static/pipeline.py` |
| 5 | **方法声明锚点发现** | 从 Semgrep source fact 中，锚在方法声明行的提取为可追溯 app source signature | Semgrep source facts | 应用方法签名 → 可追溯的 Soot source | 只有方法声明行的 source 才能转为 app method signature；方法体内普通 API source 不会过度污点化 enclosing method | `11_tool_llm_orchestration.md` §3 变化 3; `ampkit_static/signature_discovery.py` |
| 6 | **Scenario Selector** | 按场景策略合并入口/快扫/coverage，选择深扫规则批次；对 taint-required 场景默认 `candidate_gate=false` | Manifest facts、Semgrep facts、coverage、scenario-pack | `DeepAnalysisRequest` 或 skip reason | taint-required 场景无论 Semgrep 有无命中都运行 FlowDroid；Semgrep 没命中只是候选为空，不是跳过理由 | `03_system_design.md` C06; `11_tool_llm_orchestration.md` §3 变化 1; `ampkit_static/scenario_pack.py` |
| 7 | **FlowDroid 污点分析** | 对 14 类 taint-required 场景全部调度，IFDS 数据流分析，验证 source→sink 可达性 | APK、platform JARs、版本化 source/sink 模型（从 scenario-pack） | Jimple source→sink paths、求解完成诊断（path_count, zero_path_reason, solver diagnostics） | solver 可能在大型 APK 上 NPE → nocallbacks fallback；生命周期/库模型不完整可能漏报；反射/native/动态加载不覆盖 | `10_goal_scope_taint_llm.md` §4.5; `11_tool_llm_orchestration.md` §2; `ampkit_static/flowdroid_adapter.py`; memory: `flowdroid-solver-npe-fallback.md` |
| 8 | **AppShark 污点分析** | 已支持场景（B01/B02/C01）的 secondary corroboration | APK、AppShark rules、JDK 11 | 已支持规则的 paths、运行诊断 | AppShark 降级为 secondary，只覆盖 3 个场景；exit-code-0 异常、APP_LABEL_PARSE_ERROR 需 completion gate 验证 | `11_tool_llm_orchestration.md` §2; `03_system_design.md` §2.3, DES-004; `ampkit_static/pipeline.py`; `appshark-patches/` |
| 9 | **Source+Sink 双端路由** | 将 FlowDroid/AppShark 的路径按 source 和 sink 双端匹配回各场景 | FlowDroid/AppShark 路径、scenario-pack 中各场景的 source/sink 定义 | 按场景分组的路径集合 | 共享 sink（如 `startActivity`、`rawQuery`）可能串场 → 必须同时匹配 source 和 sink | `11_tool_llm_orchestration.md` §3 变化 2; `ampkit_static/pipeline.py` |
| 10 | **JADX 语句映射** | 将 Jimple 路径节点映射到 JADX 文件/方法/行/语句定位 | FlowDroid/AppShark 路径节点、JADX 源码树和索引 | 每节点的 `display` (file, method, line, statement, precision) | `$` 内部类、方法重载、同 API 多字面量需要确定性消歧；正则猜行不能标 `statement` 精度 | `11_tool_llm_orchestration.md` §2; `03_system_design.md` §4.2; `ampkit_static/source_mapper.py` |
| 11 | **Path 规范化 + UNION 聚合** | 嵌套路径折叠到最长 witness，保留 `corroborating_engines`；多引擎 finding 取并集 | 按场景分组的映射后路径 | 去重后的 `FindingEnvelope[]`，每条含 engines 字段 | 同一链的后缀路径折叠避免重复计数；聚合器不删除任何 finding（Judge 铁律） | `11_tool_llm_orchestration.md` §3 变化 4; `ampkit_static/union_aggregator.py` |
| 12 | **Guard Evaluator** | 验证防护是否真正有效，检查 5 项证明义务 | 路径、Manifest facts、guard policy | guard status: `not_seen` / `seen_not_proven` / `proven` | 通用 guard pattern 只允许 `not_seen`/`seen_not_proven`；只有正式 evaluator 满足全部 proof obligations 才能给 `proven` 并 suppress | `03_system_design.md` §5.3 guard 剪枝; `01_product_brief.md` RISK-003; `ampkit_static/guard_evaluators.py` |
| 13 | **Judge** | 合并所有证据（Manifest + Semgrep + FlowDroid + AppShark + guard），去重、证据准入、保守剪枝 | 全部 facts/results、guard 评估结果 | `FindingEnvelope[]` 带 verdict、confidence、guard status | 永远不删真阳性；入口剪枝只在 Manifest 完整且组件不可外部触发已被证明时才抑制 | `03_system_design.md` C08, §5.3; `10_goal_scope_taint_llm.md` §7; `ampkit_static/pipeline.py` |
| 14 | **LLM 旁注复核**（可选） | 消费有界 evidence bundle + 锚点源码，给语义意见 | 路径、selector 决策、Semgrep facts、FlowDroid/AppShark diagnostics、锚点源码 | `llm_semantic_reviews` 附注（不进入 UNION、不改 verdict） | **必须显式 `--llm` 且配置 API Key**；LLM 不创建 finding、不改 verdict/confidence、不进入 UNION | `10_goal_scope_taint_llm.md` §5; `11_tool_llm_orchestration.md` §3 变化 6; `ampkit_static/llm_adapter.py` |
| 15 | **Evidence Chain + Verdict 分级** | 构建每条 finding 的完整证据链，输出五级 verdict | Judge 输出、guard 评估、路径证据 | `proven` / `suppressed` / `needs_review` / `heuristic_only` / `not_seen` | 无 `confirmed`（纯静态，无运行时 PoC）；`inconclusive` 不等于安全 | `03_system_design.md` §5.2; `11_tool_llm_orchestration.md` §5; `ampkit_static/evidence_chain.py` |
| 16 | **Report Builder** | 输出研发报告、JSON findings、coverage manifest、evidence index；遮罩 secret | Findings、ledger、artifacts | `findings.json`、`report.md`、`run.json`、`facts.jsonl` | 报告只使用静态 verdict，不出现运行时 `confirmed`；"本次未产生 actionable finding"必须与"应用安全"明确区分 | `03_system_design.md` C09; `01_product_brief.md` §5; `ampkit_static/pipeline.py` |

---

## 二、关键数据契约

| 契约 | 生产者 | 消费者 | 核心字段 | 不变式 |
|------|--------|--------|---------|--------|
| `ScanRequest v1` | Gateway | Orchestrator | scan_id, artifact_sha256, profile | 新增可选字段向后兼容；语义变化升 major |
| `StageResult v1` | 各 stage adapter | Orchestrator/Judge | stage, status, producer, timing, coverage | status 枚举只增不改 |
| `Fact v1` | aapt2/Semgrep | Selector/Judge | fact_id, kind, rule_id, anchor | 引擎私有字段放 extensions |
| `DeepAnalysisRequest v1` | Selector | FlowDroid/AppShark | APK sha, rule IDs, source/sink models | **禁止携带 Semgrep 行号作为 source/sink** |
| `DeepAnalysisResult v1` | FlowDroid/AppShark | Judge | completion, paths, diagnostics, coverage | 保留原生 anchor |
| `FindingEnvelope v1` | Judge | Report | finding identity, verdict, guard, evidence | 动态层只追加 evidence，不改静态事实 |
| `EvidenceIndex v1` | Report | 审计/重放 | path, sha256, producer, schema | 不可变追加 |

---

## 三、Finding 稳定身份公式

```text
finding_id = hash(
  APK_SHA256
  + scenario_id
  + source.semantic_anchor (class_descriptor + method_signature)
  + sink.semantic_anchor (class_descriptor + method_signature)
  + rule_pack_major
)
```

**不参与 identity 的字段**：JADX file/line、display_location、precision、engine_anchor

**推理**：JADX 明确不能保证 100% 反编译成功，版本/选项/内联/混淆会改变生成行号；AppShark 规则与输出基于 Jimple 方法签名、SSA 变量和 call site。统一用语义锚点做 identity，展示坐标只做 display。

---

*文档版本：2026-08-04 | 基于 AMPKIT v2.0.0 / static-m2@2.0.0*
