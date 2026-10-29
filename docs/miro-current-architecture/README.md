# AMPKIT 当前架构 Miro 图集

本目录是 AMPKIT 静态扫描器当前实现（AS-IS）的架构事实图集。图集回答四个问题：工具依赖什么数据、阶段如何真实运行、一个 finding 如何从 observation 变为报告结论、哪些阶段属于 source→sink 目标的最小主干。

## 事实基线

- 生成日期：2026-08-05（Asia/Shanghai）。
- Git HEAD：`146542e3916907c3d46a127e6879a60ce8699b39`。
- 工作区口径：**HEAD + 当日未提交工作区内容**。这不是纯 HEAD 架构快照。
- 场景包：`static-m2@2.0.0`，28 个场景（13 taint + 15 heuristic）；14 个 taint taxonomy 项映射到 13 个场景。
- 运行口径：共享 Manifest/JADX/Semgrep 各一次；AppShark 对 3 条受支持规则单批次一次；FlowDroid 对 13 个场景模型的 source/sink 并集单进程一次，再按 source 与 sink 双端路由。
- LLM 口径：显式 `--llm` opt-in 的有界语义 reviewer；输出在 Judge 后附着到工具 finding，不进入 finding UNION，也不拥有 verdict。

## 图表索引

| 图 | 评审问题 | Mermaid 规范源 | Miro SVG 兜底 |
|---|---|---|---|
| 01 | 工具之间通过什么产物依赖？ | [`01-tool-artifact-dataflow.mmd`](01-tool-artifact-dataflow.mmd) | [`01-tool-artifact-dataflow.svg`](01-tool-artifact-dataflow.svg) |
| 02 | 架构阶段内的真实工具时序是什么？ | [`02-stage-embedded-tool-sequence.mmd`](02-stage-embedded-tool-sequence.mmd) | [`02-stage-embedded-tool-sequence.svg`](02-stage-embedded-tool-sequence.svg) |
| 03 | Python 模块之间如何调用和反向依赖？ | [`03-module-dependency.mmd`](03-module-dependency.mmd) | [`03-module-dependency.svg`](03-module-dependency.svg) |
| 04 | DeepLink→WebView finding 如何完整流转？ | [`04-deeplink-single-scenario-sequence.mmd`](04-deeplink-single-scenario-sequence.mmd) | [`04-deeplink-single-scenario-sequence.svg`](04-deeplink-single-scenario-sequence.svg) |
| 05 | static-m2 的 28 场景如何共享与分流？ | [`05-static-m2-multi-scenario-sequence.mmd`](05-static-m2-multi-scenario-sequence.mmd) | [`05-static-m2-multi-scenario-sequence.svg`](05-static-m2-multi-scenario-sequence.svg) |
| 06 | observation、finding、review 和机器状态如何区分？ | [`06-finding-lifecycle.mmd`](06-finding-lifecycle.mmd) | [`06-finding-lifecycle.svg`](06-finding-lifecycle.svg) |
| 07 | 工具共同恢复了哪些项目内部结构，哪些会落盘？ | [`07-project-internal-structure.mmd`](07-project-internal-structure.mmd) | [`07-project-internal-structure.svg`](07-project-internal-structure.svg) |

阶段必要性结论见 [`08-stage-necessity.md`](08-stage-necessity.md)，机器可读版本见 [`08-stage-necessity.csv`](08-stage-necessity.csv)。

## 图间稳定编号

| 前缀 | 含义 | 示例 |
|---|---|---|
| `IN-*` | 外部输入或配置 | `IN-APK`、`IN-PACK` |
| `TOOL-*` | 可执行工具或确定性处理器 | `TOOL-FD`、`TOOL-JUDGE` |
| `ART-*` | 落盘或内存数据契约 | `ART-FDPATH`、`ART-FINDING` |
| `STG-*` | 架构运行阶段 | `STG-04` 共享深扫 |
| `MOD-*` | Python 模块 | `MOD-PIPELINE` |
| `FND-*` | finding 生命周期状态 | `FND-PATH`、`FND-REPORT` |

同一编号在不同图中表示同一职责。节点第一行是中文职责，第二行保留真实模块、函数、数据类型或产物路径。颜色只区分类别，形状和线型同时承担语义：平行四边形是输入、圆角矩形是工具、圆柱是产物、六边形是可选处理、灰色虚线是兼容记录或非权威依赖。

## Miro 导入

1. 可编辑方式：在 Miro 安装 Mermaid 应用，复制任一 `.mmd` 的完整内容并生成图。Miro 会把结果加入白板，并可通过 Mermaid 应用继续编辑。参见 [Mermaid diagrams for Miro](https://help.miro.com/hc/en-us/articles/7004628130962-Mermaid-diagrams-for-Miro)。
2. 无插件方式：直接把同名 `.svg` 拖入 Miro。SVG 是固态图片，规范源仍是 `.mmd`。Miro 的文件格式和尺寸限制见 [Supported file formats](https://help.miro.com/hc/en-us/articles/360017731613-Supported-file-formats)。
3. 更新图时只修改 `.mmd`，运行 `./render.sh` 重新生成全部 SVG；不要手工编辑 SVG。

## 重复渲染与验收

依赖 Node.js/npm。脚本固定使用 `@mermaid-js/mermaid-cli@11.16.0`，不会向项目写入 `package.json` 或 `node_modules`。

```bash
cd docs/miro-current-architecture
./render.sh
```

`render.sh` 会批量渲染 7 个透明背景 SVG，再执行 `validate.mjs`。校验覆盖 Mermaid/SVG 数量、SVG XML 与画布/文件限制、主边标签、过期口径、场景包计数、代码中的单批次/单进程/双端路由、LLM opt-in 与 superseded 兼容状态，以及 DeepLink finding 的 18/20/26 行事实。

## 事实来源

- 运行编排：[`ampkit_static/pipeline.py`](../../ampkit_static/pipeline.py)
- FlowDroid 命令、解析与导出请求：[`ampkit_static/flowdroid_adapter.py`](../../ampkit_static/flowdroid_adapter.py)
- 场景数据契约：[`scenario-pack.json`](../../scenario-pack.json)
- 模块角色：[`ampkit_static/`](../../ampkit_static)
- 覆盖目标与工具定位：[`11_tool_llm_orchestration.md`](../../11_tool_llm_orchestration.md)
- DeepLink 真值 finding：`tmp/orchestration-smoke-m2-vulnerable-v1/findings.json` 及同一证据包中的 JADX source（工作区证据，不作为长期稳定仓库接口）。

## 当前实现观察（不是目标态能力）

- AppShark 与 FlowDroid 是两个独立 Soot/Jimple 引擎，会分别构建内部模型；当前没有共享 Soot scene。
- 批处理只启动一次，但兼容输出会把共享 AppShark/FlowDroid 结果复制到多个场景目录，增加存储和溯源噪声。
- FlowDroid 命令请求 `-wj`/`-cf` 导出目录；当前可审计主产物仍是 `SourcesAndSinks.txt`、XML/JSON paths、stdout/stderr 和 diagnostics。现有证据没有证明一个完整、稳定、下游可消费的 callgraph 已落盘。
- `collect_structured_context()` 已存在，但当前 LLM 主路径仍调用 `collect_source_files()`；LLM 未形成“发现新 source/sink → 更新版本化模型 → 机器引擎复测”的反馈闭环。
- `llm_gap` 与 `cross_validation` 继续输出兼容状态记录，但均为 `superseded/not_applicable`。

本图集只描述上述当前实现，不包含目标态重跑、共享图引擎或自动规则更新设计。
