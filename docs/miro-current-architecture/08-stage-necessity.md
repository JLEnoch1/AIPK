# 阶段必要性分析

本表用两个独立问题判断阶段价值：

1. **当前代码依赖**：`mandatory`（主流程总会调用）、`conditional`（满足场景/证据条件时调用）、`optional`（显式 opt-in）、`superseded`（仅保留兼容记录）。
2. **source→sink 目标角色**：`core`（最小闭环不可缺）、`evidence-quality`（提高定位、佐证或质量）、`coverage-governance`（管理覆盖与成本）、`optional`（辅助解释，不拥有机器结论）。

“当前必跑”不等于“目标最小主干”。例如 Semgrep 在当前代码中每 APK 必跑，但纯 source→sink reachability 可以由版本化模型和 FlowDroid 完成；Semgrep 的核心增量是候选/定位、15 个 heuristic 场景、Guard anchors 和应用方法 source 增强。

## 最小主干

最小闭环为：

`Preflight → Manifest → JADX → 场景 source/sink 模型 → FlowDroid → source+sink 双端路由 → 路径规范化 → JADX 源码映射 → Guard → Judge → Evidence grading → Report fields → Evidence bundle`

这条主干保证：机器证明 source→sink 可达；报告能定位 source、sink 和传播节点；Guard 只在义务被证明时降级；最终结论、修复建议和证据索引可审计。

## 完整判断表

| 阶段 ID | 职责 | 实现符号 | 输入 | 输出 | 当前代码依赖 | 当前运行条件 | 删除对当前代码的影响 | source→sink 目标角色 | 最小主干 | 判断依据 |
|---|---|---|---|---|---|---|---|---|---|---|
| STG-00 | APK 预检与复现标识 | `pipeline.preflight` | APK Binary | sha256/size/dex metadata | mandatory | 每次 `scan_apk` 开始 | 失去稳定哈希和证据绑定 | core | 是 | 所有结论必须绑定同一 APK |
| STG-01A | Manifest 组件与暴露事实 | `pipeline.inspect_manifest` | APK + aapt2 | component/exposure facts | mandatory | 每 APK 尝试一次，可降级 | selector、入口暴露和 coverage 失真 | core | 是 | 可达性必须结合外部入口解释 |
| STG-01B | JADX 源码树 | `pipeline.run_jadx` | DEX | `.java` tree | mandatory | 每 APK 尝试一次，可部分成功 | 映射、Guard、报告、Semgrep/LLM 失去输入 | core | 是 | 报告必须给源码位置和修复上下文 |
| STG-01C | Semgrep Facts | `pipeline.run_semgrep` | JADX source + rules | source/sink/guard/config anchors | mandatory | 所有 profile 每 APK 一次 | heuristic、anchor、custom-source 覆盖下降 | evidence-quality | 否 | 当前必跑；纯 reachability 不以其作 allow-list |
| STG-02A | 版本化场景与模型 | `ScenarioPack` | `scenario-pack.json` | 28 configs / 13 taint models | mandatory | 按 profile 加载 | 无法定义场景语义、路由、Guard | core | 是 | source 与 sink 共同定义漏洞类型 |
| STG-02B | 逐场景选择 | `pipeline.select_deep` | Manifest/JADX/Semgrep coverage + config | `selected/skip_deep/reason × 28` | mandatory | 每 active scenario | 无法形成当前批处理计划 | coverage-governance | 否 | 最小主干可固定跑全量 taint models |
| STG-02C | 应用方法 source 发现 | `discover_scenario_source_signatures` | source tree + Semgrep source anchor | additional Soot signatures | mandatory | selected taint scenarios | custom wrapper/callback recall 下降 | evidence-quality | 否 | 增强而不替代版本化基线 |
| STG-03 | AppShark 辅助深扫 | `pipeline.run_appshark` | APK + 3 JSON rules | corroborating paths | conditional | B01/B02/C01 selected 时单批次 | 失去第二引擎佐证，主路径仍在 | optional | 否 | secondary corroboration，不是 coverage owner |
| STG-04A | FlowDroid 主引擎 | `flowdroid_adapter.run_flowdroid` | APK + platforms + union model | IFDS paths/diagnostics | conditional | 有 selected taint scenario 时 | 13 taint 场景无机器 witness | core | 是 | 14 taxonomy 项的 reachability owner |
| STG-04B | 双端场景路由 | `path_matches_source_sink_model` | shared paths + per-scenario models | scenario paths | conditional | FlowDroid 结束后 | shared sink 导致误分类 | core | 是 | 必须同时匹配 source 和 sink |
| STG-04C | 路径规范化 | `normalize_flowdroid_results` / `appshark_paths` | XML/JSON native paths | canonical path | conditional | 任一引擎有 path | 下游契约不一致 | core | 是 | 路径必须由机器产生且结构稳定 |
| STG-05 | LLM 语义审阅 | `run_llm_multi_scenario` | bounded source + deterministic evidence | advisory review | optional | 显式 `--llm` | 工具 finding 和 verdict 不受影响 | optional | 否 | 解释复杂语义，不是 taint engine |
| STG-06A | Jimple→JADX 映射 | `map_path_nodes_to_jadx` | canonical path + source tree | file/method/line/statement | conditional | taint path 进入 Judge 前 | 无法满足代码定位目标 | core | 是 | source/sink/传播节点均须定位 |
| STG-06B | Guard 证明 | `GuardEvaluator` | mapped source + guard facts | obligation proof/status | conditional | taint Judge | 无法区分漏洞与 fail-closed 防护 | core | 是 | 证明义务优先于降级结论 |
| STG-06C | Judge 准入 | `judge` / `judge_heuristic` | facts/paths/mapping/guard | FindingEnvelope | mandatory | 28 个场景逐个执行 | observation 冒充漏洞或没有 finding | core | 是 | Fact→Evidence→Admission 边界 |
| STG-07A | 工具 finding UNION | `union_merge` | Judge findings | dedup + engines | mandatory | Judge 后 | 重复报告；单引擎仍可运行 | evidence-quality | 否 | 合并佐证，不生成 reachability |
| STG-07B | 证据链与定级 | `apply_evidence_chain_and_verdict` | merged findings | dimensions/confidence/verdict | mandatory | 每次扫描尝试 | 缺统一最终结论 | core | 是 | 路径还需变成可审计漏洞结论 |
| STG-07C | 70 项检测矩阵 | `build_detection_matrix` | findings + coverage + taxonomy | per-item status | conditional | `static-m2` only | 无法证明覆盖完整性 | coverage-governance | 否 | 管覆盖缺口，不生成单条 path |
| STG-07D | 报告字段 | `enrich_findings_for_report` | finding + matrix item | title/impact/remediation/CVSS | mandatory | 输出前尝试 | 缺修复建议和统一展示 | core | 是 | 直接满足报告交付目标 |
| STG-07E | 报告与证据包 | `render_report` / `build_evidence_index` | findings + coverage + stages | JSON/Markdown/index | mandatory | 扫描末尾 | 不可交付和复现 | core | 是 | 输出必须可追溯 |
| STG-COMP-01 | LLM Gap 兼容记录 | `gap_per_scenario` | scenario IDs | superseded record | superseded | 不再调用模型 | 仅旧字段兼容受影响 | optional | 否 | 重复源码审阅无独立信号 |
| STG-COMP-02 | Cross-validation 兼容记录 | `cv_stage_result` | finding IDs | not_applicable field | superseded | 不再调用模型 | 仅旧字段兼容受影响 | optional | 否 | 同模态复核不独立且不应改 verdict |

完整、无缩写的机器可读字段见 [`08-stage-necessity.csv`](08-stage-necessity.csv)。

## 剥离顺序建议（仅分析，不改运行代码）

若只保留 source→sink 主干，可优先从主干外剥离：`LLM Gap/Cross-validation compatibility → LLM reviewer → AppShark corroboration → detection matrix → UNION 独立层 → signature discovery/Semgrep 增强 → selector 成本治理`。每次剥离必须保留明确的 coverage gap，不能把“没有运行”写成“没有漏洞”。
