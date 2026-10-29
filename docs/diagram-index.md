# AMPKIT 架构图索引

## 当前事实源

当前工作区的架构评审统一使用 [`miro-current-architecture/README.md`](miro-current-architecture/README.md)。该图集以 2026-08-05 工作区（Git HEAD `146542e3…` + 未提交内容）为事实基线，包含工具—产物依赖、阶段时序、模块依赖、单/多场景、finding 生命周期、项目内部结构及阶段必要性分析。

## 历史图资产

以下文件保留用于历史追溯，不再作为当前实现事实源：

- `AIPK-data-flow.drawio`
- `AIPK-data-flow.pptx`
- `AIPK-data-flow.svg`
- `AIPK-data-flow.vsdx`
- `architecture.md`
- `module-dependency-graph.md`
- `system-flow-map.md`
- `taint-engine-internals.md`
- `taint-llm-coupling-analysis.md`
- `llm-coverage-analysis.md`

历史资产可能包含已经过期的口径，包括 LLM finding 进入 UNION、FlowDroid 按 sink 单端路由、LLM Gap/cross-validation 仍为活跃阶段，或按场景重复启动深扫引擎。引用这些图时必须同时注明其生成日期和历史状态。

## 更新规则

- 当前图集只修改 `.mmd` 规范源，并通过 `miro-current-architecture/render.sh` 重新生成 SVG。
- 运行编排、数据契约或证据门禁变化时，同步更新当前图集、必要性表和验收断言。
- 历史图不删除；如需修订，只添加醒目的历史标记，不把它重新声明为当前事实源。
