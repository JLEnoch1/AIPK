# AIPK 架构文档 → Notion 导入指南

> 目标：把本目录三层架构文档（肉身/骨架/血液）沉淀到 Notion/Wiki，作为团队的长期认知源。
> 本文档给出页面层级、导入步骤、渲染注意事项。

## 1. 页面层级建议（Notion 侧）

```
AIPK · 架构认知
├── 0. 认知方法论            ← 本目录 README 的「认知方法论」段
├── 1. 数据（肉身）
│   └── 1.1 数据模型        ← data-model.md（ER 图 + 字段字典 + 状态机）
├── 2. 结构（骨架）
│   └── 2.1 C4 架构图       ← structure-c4.md
├── 3. 流程（血液）
│   └── 3.1 时序图与链路追踪 ← flow-sequence.md
├── 4. 认知主线（贯穿三层）  ← 本目录 README「贯穿三层的认知主线」段
└── 5. 索引与阅读路径        ← 本目录 README「阅读路径建议」+「指向既有认知源」
```

> 层级用 Notion 的**子页面（sub-page）**实现，顶层 `AIPK · 架构认知` 是总入口。

## 2. 逐篇导入步骤

### 2.1 data-model.md（数据/肉身）

**难点**：含 3 张 Mermaid ER 图 + 多张字段表。Notion 原生不渲染 Mermaid，需处理。

| 内容块 | 导入方式 |
|---|---|
| §0 文件全景表 | 直接贴 → Notion 表格（自动识别 Markdown 表格） |
| §1/§2 ER 图（Mermaid） | 见 §3「Mermaid 处理三选一」 |
| §3 字段字典表 | 贴 Markdown 表格（Notion 自动转） |
| §4 状态机表 | 同上 |
| §5/§6 关联链 + stable_hash | 贴正文 |

### 2.2 structure-c4.md（结构/骨架）

| 内容块 | 导入方式 |
|---|---|
| 4 张 Mermaid 图（Context/Container/Component/依赖） | 见 §3 |
| 容器清单 / 引擎查找表 | 贴 Markdown 表格 |
| §5 实现态 vs 目标态 gap 表 | **重点**，贴表格；这是团队最需共识的内容 |
| §4.3 配置三角 | 贴正文 + 代码块 |

### 2.3 flow-sequence.md（流程/血液）

| 内容块 | 导入方式 |
|---|---|
| 6 张 Mermaid 图（时序/缓存/selector/完成度/judge/guard） | 见 §3 |
| §3 缓存差异表 / §7 状态翻转表 | 贴 Markdown 表格 |
| §8 链路追踪锚点（代码块） | 贴 Notion 代码块 |

## 3. Mermaid 处理三选一（关键决策）

Notion **不原生渲染 Mermaid**，三种方案按团队情况选：

| 方案 | 做法 | 优点 | 缺点 |
|---|---|---|---|
| **A. Mermaid 嵌入块（推荐）** | Notion 已内置「Mermaid」块（新版本），直接新建 Mermaid block 粘贴源码 | 图可交互、可编辑 | 需 Notion 版本支持 |
| **B. 导出图片** | 用 `mermaid-cli`（`mmdc`）把 `.mmd` 渲染成 PNG/SVG，贴进 Notion | 任何 Notion 版本可用、稳定 | 图不可编辑，改文档要重导 |
| **C. 保留代码块** | 把 Mermaid 源码粘进 Notion 代码块，注明「复制到 mermaid.live 查看」 | 无工具依赖 | 阅读体验差，非图 |

**建议**：若 Notion 已有 Mermaid 块 → 方案 A；否则 → 方案 B，用脚本批量导出：

```bash
# 把文档里的 mermaid 代码块抽成 .mmd 后批量渲染（需先 npm i -g @mermaid-js/mermaid-cli）
mmdc -i data-model-er-a.mmd -o data-model-er-a.png
```

## 4. 双向链接与版本同步

- **链接既有认知源**：在 Notion 顶层页面加一个「关联源」区块，链接回：
  - 仓库 `project-state.yaml`（知识图谱）
  - 仓库 `decision_log.md`（决策日志）
  - `evidence/`（实验证据）
  - 用 Notion 的 `/link to page` 或仓库 URL 引用。

- **版本同步策略**（重要，避免 Notion 与仓库双源漂移）：
  - **仓库为源**（source of truth）：Markdown 在仓库里随代码版本化，Notion 是「快照展示」。
  - 每次架构变更，在仓库改 Markdown → 重新导入对应页面 → 在 Notion 页面顶部记「同步于 commit X」。
  - 不建议在 Notion 里反向编辑架构细节（易漂移）；讨论/评论可在 Notion 评论区进行。

## 5. 导入后的验收清单

- [ ] 顶层页面层级与 §1 一致
- [ ] 三篇的表格均正常渲染（无 Markdown 残留 `|`）
- [ ] Mermaid 图（方案 A/B）能看、能点
- [ ] §2.2 的「实现态 vs 目标态 gap 表」醒目呈现（团队共识重点）
- [ ] §4 的「关联源」链接可回跳仓库
- [ ] 页面顶部标注了「同步于 commit」

## 6. 迁移时点建议

当前是「认知文档刚建成」阶段，建议在以下节点做首次 Notion 沉淀：
1. **现在**：先把三层文档 + 索引同步上去，作为「认知基线」。
2. **下次架构变更后**：改完代码 + Markdown，再同步一次，验证 §4 的同步策略是否顺畅。
3. **团队 onboarding**：新成员按 `README.md` 阅读路径读 Notion 版本，省去读源码的时间。
