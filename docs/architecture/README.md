# AIPK 架构认知文档 · 索引

> **认知方法论**（四层逆向认知，本目录依此组织）：
> 先通过 **ER 图** 认清数据（肉身） → 再通过 **C4 架构图 / IDE 依赖图** 认清结构（骨架） →
> 接着通过 **时序图 / 链路追踪** 认清流程（血液） → 最后在 **Notion/Wiki** 中沉淀为文档。

## 三层文档（本目录）

| 层 | 文档 | 认知目标 | 核心产物 |
|---|---|---|---|
| 肉身（数据） | [`data-model.md`](data-model.md) | 实体 + 关系 + 状态 | ER 图（23 实体）+ 字段字典 + 状态机汇总 |
| 骨架（结构） | [`structure-c4.md`](structure-c4.md) | 模块边界 + 依赖方向 | C4 四层图 + import/引擎依赖图 + 实现态/目标态 gap |
| 血液（流程） | [`flow-sequence.md`](flow-sequence.md) | 一次扫描的完整调用链 | 时序图 + 缓存分流 + 状态翻转全景 + 链路追踪锚点 |
| 导入 | [`notion-import-guide.md`](notion-import-guide.md) | 沉淀到 Notion/Wiki | 页面层级 + 导入步骤 |

## 贯穿三层的认知主线

1. **`stable_hash` 是肉身的骨骼** —— 所有 `fact_/cand_/fnd_` ID 由 `SHA256(salt)` 派生，
   盐 = `(artifact_sha, 规则, 定位)`，保证「同 APK + 同规则 → 可复现 ID + 缓存命中」。
2. **`evidence_refs` 是血液的血管** —— finding 通过证据引用锚定到可独立审计的文件，
   形成「可验证性闭环」，这是所有确定性调试（AliasProblem、AbstractHost 等补丁验证）的根基。
3. **配置三角是骨架的扩展轴** —— 新增场景需同时动 `scenario-pack.json` + AppShark rule +
   semgrep rule + `GuardEvaluator` 子类，是当前最脆弱的耦合点。
4. **实现态 ≠ 目标态** —— 当前 checkout 只有 static-m0 单场景 slice（4 引擎），
   `project-state.yaml` 描述的 7-stage 完整管线（FlowDroid/LLM/callgraph_only/merge）不在当前代码中。

## 指向既有认知源（本仓库的「知识沉淀」体系）

| 认知源 | 类型 | 内容 | 与本目录关系 |
|---|---|---|---|
| `project-state.yaml` | 知识图谱 | Goals / Hypotheses / Experiments / Decisions / Determinations（五视角） | 目标态架构的「单一事实源」 |
| `decision_log.md` | 决策日志 | DEC-001 ~ DEC-030 逐条决策 + 证据 + 失效条件 | 架构决策的「为什么」 |
| `evidence/` | 实验证据 | 各实验的 findings/manifest/coverage/run 快照 | 决策背后的「数据」 |
| `scripts/` | 可视化/验证 | route-map / dashboard / graph-* / verify_* | 知识图谱的「渲染与验证」 |
| `00_idea_brief.md` ~ `05_readiness_check.md` | 产品文档 | 从想法到验收的纵向切片 | 产品的「意图」 |
| `docs/flowdroid-patches/` | 补丁记录 | FlowDroid AliasProblem null 修复的证据链 | 引擎层「改造」的根因 |

## 阅读路径建议

- **快速建立全局观**：读本索引 → `structure-c4.md` §5（实现态/目标态 gap 表）→ 三篇各扫一眼图
- **要写代码/扩展场景**：`data-model.md` §3（字段字典）+ `structure-c4.md` §4.3（配置三角）→ `flow-sequence.md` §4（selector 门）
- **要审计/排查一条 finding**：`flow-sequence.md` §8（链路追踪锚点）反向回溯
- **要理解架构决策的动机**：三篇文档里的「⚠️ 诚实标注」→ 回 `decision_log.md` 对应 DEC

## 维护约定

- 三篇文档均从源码反推（`ampkit_static/pipeline.py` 等），**字段可追溯**；改代码后应同步更新对应层。
- 涉及「当前实现态 vs 目标态」的差异，用 `⚠️` 标注，避免误导。
- 状态机/枚举变更（如 verdict 从 4 值扩到 6 值）需同时更新 `data-model.md` §4 与 `flow-sequence.md` §7。
