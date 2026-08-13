# 调研报告：100MB APK 污点分析工具可行性

> **核心问题**：在100MB APK背景下，有无开源工具或组合可以证明数据流（source→sink taint path）和无guard，让漏洞进入 `proven` 级别报告？
>
> 调研日期：2026-08-12

---

## 1. 结论先行

**当前没有单一开源工具能在100MB APK上可靠地完成污点分析并产出形式化的taint path。** 但存在**多层组合策略**可达 proven：

| 路径 | 可行性 | 代价 | 预期效果 |
|------|--------|------|----------|
| **A: DEC-028 callgraph_verified_llm** | 🟢 高 | 已有设计文档，实现 1-2 周 | 不依赖taint solver，用Callgraph验证LLM产出，达到 dataflow=1 / needs_review |
| **B: Sahti compositional taint** | 🟡 中高 | 新适配器，评估 2-3 周 | 按方法分片做taint分析，内存按最大方法而非整个app缩放，**可能产出dataflow=2** |
| **C: AppCallGraph + targeted IFDS** | 🟡 中 | 新适配器，评估 2-3 周 | 组件感知callgraph + 按需IFDS查询，**可能产出dataflow=2** |
| **D: 修复 AppShark exit 249** | 🟢 高 | ~1周 | on-demand架构天然适合大APK，**可能产出dataflow=2** |
| **E: 升级 FlowDroid 3.0 (SootUp)** | 🟡 中等 | 迁移适配 2-4 周 | 内存优化 + lazy heap abstraction，可能解决大APK的OOM/NPE |

**关键洞察**：proven 需要 dataflow=2（taint path with propagation）。**最务实的策略是多层组合**：

```
Layer 1: AppCallGraph (精确组件感知callgraph)     → 2-5 min, 2-4 GB
Layer 2: Sahti compositional taint (按方法分片)    → 5-15 min, 4-8 GB
Layer 3: DEC-028 (LLM产出 + Callgraph验证)        → 5-10 min, <1 GB
Layer 4: Targeted IFDS (对critical pair精炼)       → 5-10 min, 4-8 GB
```

**预估总时间**：17-40 min（并行可压缩到 15-25 min），**内存 8-16 GB**，在 24GB 限制内可行。

---

## 2. 工具全景评估

### 2.1 能产出 taint path 的工具（形式化证据）

| 工具 | 版本 | 维护状态 | 100MB APK | 产出taint path | 内存需求 | 关键限制 |
|------|------|----------|-----------|----------------|----------|----------|
| **FlowDroid** | 2.15.1 (当前) | ✅ 活跃 | ❌ NPE/OOM | ✅ IFDS solver | 10-24GB | solver NPE on large APKs |
| **FlowDroid** | 3.0 (SootUp) | 🟡 开发中 | 🟡 可能改善 | ✅ IFDS solver | 预计更低 | 尚未正式release，SootUp迁移不完全 |
| **AppShark** | bytedance | ✅ 活跃 | 🟡 exit 249 | ✅ on-demand taint | 8-16GB | exit 249 (Jimple签名错误)，但on-demand架构天然适合大APK |
| **Sahti** | ECOOP 2023 | 🟡 学术/开源 | 🟢 **最有潜力** | ✅ compositional | 4-8GB | 内存按最大方法缩放，非整个app；学术原型需验证 |
| **AppCallGraph** | PACMPL 2024 | 🟡 学术/开源 | 🟢 callgraph层 | ❌ (callgraph only) | 2-4GB | 组件感知callgraph，2.3x更多可达方法；WALA-based |
| **IDEAL** | CROSSINGTUD | 🟡 学术/开源 | 🟡 demand-driven | ✅ targeted IFDS | 中等 | 按需IFDS查询，仍依赖Soot callgraph |
| **Amandroid/Argus-SAF** | — | ❌ 停更 | ❌ 50MB+超时 | ✅ 整体数据流 | 16GB+ | 2020年后无更新，大APK超时 |
| **DroidSafe** | — | ❌ 停更 | ❌ 不可用 | ✅ WALA backend | — | 2014年论文，完全停更 |
| **SoCell** | ICSE 2025 | 🟡 学术原型 | 🟡 理论可 | ✅ demand-driven | 预计更低 | 代码可能不完整，无生产化验证 |
| **Doop/Souffle** | 活跃 | ✅ 活跃 | 🟡 实验性 | ✅ Datalog-based | 中等 | Android支持实验性，dex-fact-generator依赖Soot |

### 2.2 只能产出 heuristic/pattern 的工具（非形式化证据）

| 工具 | 类型 | 100MB APK | 产出taint path | 关键限制 |
|------|------|-----------|----------------|----------|
| **Semgrep** | Pattern matching | ✅ | ❌ | 只能检测source+sink co-location，无法证明数据流 |
| **CodeQL** | Taint tracking | 🟡 | 🟡 | 需要decompiled Java；Android lifecycle建模缺失；大APK OOM |
| **Joern** | CPG analysis | 🟡 | ❌ | 不原生支持DEX/Android；需要手动建模 |
| **MobSF** | Androguard+Soot | ❌ | 🟡 | Soot backend同样OOM；主要用于自动化合规检查 |
| **Androguard** | Python/DEX | ✅ | ❌ | 只做API pattern匹配，不做taint分析 |

### 2.3 各工具对 AIPK verdict 体系的影响

| 工具 | 可达 verdict | dataflow 评分 | 说明 |
|------|-------------|---------------|------|
| FlowDroid (solver正常) | **proven** | 2 | IFDS taint path with propagation |
| FlowDroid (solver崩溃/nocallbacks) | needs_review | 0 | 只有callgraph，无taint path |
| AppShark (正常) | needs_review → proven | 1-2 | 需要cross-validation支持 |
| SoCell (如果可用) | needs_review → proven | 1-2 | 需要验证路径质量 |
| CodeQL (decompiled) | needs_review | 1 | 不够形式化，Android生命周期建模缺失 |
| LLM semantic (当前) | needs_review | 0 | dataflow=0，仅语义推理 |
| LLM + Callgraph验证 (DEC-028) | needs_review | 1 | callgraph_verified → dataflow=1 |

---

## 3. 重点工具深度分析

### 3.1 FlowDroid 3.0 (SootUp) — 最有希望的升级路径

**现状**：
- FlowDroid 3.0 是从 Soot 到 SootUp 的完整迁移
- GSoC 2022 开始，目标是解决大APK的scalability问题
- 关键改进：**lazy heap abstraction**、**memory-optimized callgraph construction**、模块化架构
- 研究论文：arXiv:2305.08746

**对AIPK的意义**：
- 当前 FlowDroid 2.15.1 在大APK上 IFDS solver NPE 的根本原因是 Soot 的内存模型
- SootUp 的 lazy loading 机制可能直接解决这个瓶颈
- **但**：FlowDroid 3.0 尚未正式发布，SootUp迁移仍在进行中
- 我们在 2.15.1 上的 3 个 patch（NPE guard）可能需要在新版本上重新实现

**风险评估**：
- 🟡 中等风险 — FlowDroid 3.0 可能需要 2-4 周适配
- 即使升级成功，不保证100MB APK不OOM — SootUp的内存优化是渐进的，不是革命性的
- 如果SootUp迁移的JAR可获取，可以先在现有fixture上测试

**行动建议**：
1. 检查 FlowDroid GitHub releases 是否有 v3.0.0 tag
2. 下载 SootUp 版本，在 fixture APK 上运行对比测试
3. 在 BeautyBox (46MB) 上测试，观察内存使用和solver行为
4. 如果solver仍NPE，DEC-028 仍然是必要的backstop

### 3.2 SoCell (ICSE 2025) — 理论最优但不可靠

**现状**：
- ICSE 2025 论文，demand-driven taint analysis
- 只分析特定source→sink路径，不做whole-program分析
- 理论上内存占用远低于FlowDroid
- 代码仓库：github.com/shunguo/SoCell

**关键问题**：
- 🔴 学术原型，可能只在小APK上测试过
- 🔴 依赖Soot/SootUp作为底层框架，可能继承同样的scalability问题
- 🔴 不确定是否支持AIPK需要的source/sink模型
- 🔴 不确定是否能产出结构化的taint path（还是只有yes/no判断）

**行动建议**：
- 下载代码，评估代码质量和可集成性
- 如果代码质量高，可以作为demand-driven的参考实现
- **不建议**将其作为主要依赖，风险太高

### 3.3 CodeQL — 互补但非替代

**现状**：
- GitHub官方维护，工业级质量
- 支持Java taint tracking，可分析decompiled APK
- 自定义查询能力强，可编写Android-specific source/sink模型

**关键限制**：
- 需要JADX decompiled Java → CodeQL database pipeline
- Android lifecycle回调建模缺失 → 需要手动编写
- 大APK database creation OOM
- 混淆代码严重降低taint tracking精度
- **不产出IFDS级别的形式化taint path** — 它的dataflow是启发式的

**对AIPK的意义**：
- 可作为第三引擎（tool↔tool cross-validation）
- 但其evidence_level不能等同于FlowDroid的static_taint_path
- 如果实现，只能达到 semgrep_source_sink 或略高的水平

### 3.4 AppShark — 当前已集成，on-demand 架构更有潜力

**现状**：
- ByteDance 开源，2024-2025有持续更新
- 内存优化改进，支持并行处理
- AIPK已集成，但exit 249问题导致大量APK分析失败

**关键发现（本次调研补充）**：
- **AppShark 的 on-demand 分析架构**比 FlowDroid 的 whole-program IFDS 在理论上更可扩展
- ByteDance 在 TikTok 规模的 APK 上使用 AppShark — 说明它为大APK设计
- 不做 whole-program IFDS，而是从配置的 source/sink 出发，按需分析
- 产出完整的 taint path（source → intermediate methods → sink）

**对AIPK的意义**：
- **当前 DEC-018 定位 AppShark 为 secondary engine 是错误的** — 应该反过来
- 在大APK上，AppShark 的 on-demand 方式比 FlowDroid 更可能成功
- 修复 exit 249 是高优先级 — 修复后 AppShark 可能成为大APK的主引擎
- **但**：AppShark 的 taint 分析是 soundness-for-scalability tradeoff — 不保证形式化完备性

**行动建议**：
1. 修复 exit 249（Jimple签名解析错误）— 高优先级
2. 修复后，在 BeautyBox (46MB) 上测试 AppShark 作为主引擎
3. 考虑 DEC-018 修订：大APK → AppShark primary, FlowDroid secondary

### 3.5 Sahti — 最有潜力的 compositional taint 工具

**现状**：
- ECOOP 2023 论文，开源：github.com/saba-alimadadi/Sahti
- **Per-method compositional taint analysis** — 每个方法独立生成taint summary，然后组合
- 内存按最大方法缩放，**不是整个app** — 这是根本性的可扩展性优势
- 论文：arXiv:2305.02890

**对AIPK的意义**：
- **这是本次调研中发现的最有潜力的工具** — 直接解决了whole-program IFDS的内存爆炸问题
- 如果Sahti能在100MB APK上运行，它可能产出形式化的taint path → dataflow=2 → proven
- **关键风险**：学术原型，需验证代码质量和可集成性
- 需要评估：是否支持AIPK的source/sink模型？是否产出结构化taint path？

**行动建议**：
1. 下载 Sahti 代码，评估代码质量
2. 在 fixture APK 上运行测试
3. 在 BeautyBox (46MB) 上测试可扩展性
4. 如果可行，创建 `sahti_adapter.py`

### 3.6 AppCallGraph — 精确的组件感知callgraph

**现状**：
- PACMPL/OOPSLA 2024 论文，开源：github.com/appcallgraph/appcallgraph
- **组件感知callgraph构建** — 引入component entry graphs + callback graphs
- **2.3x更多可达方法**（相比FlowDroid和Amandroid）
- 近线性缩放，WALA-based（避免Soot内存问题）
- 关键作者：Tian Tan, Yue Li（南京大学，PL领域知名）

**对AIPK的意义**：
- 可替代当前FlowDroid的CHA callgraph，用于callgraph_only模式
- 更精确的callgraph → DEC-028的callgraph验证更可靠
- WALA-based → 不依赖Soot → 可能避免Soot的内存问题
- **但**：只提供callgraph，不提供taint path — 需要配合其他工具

**行动建议**：
1. 下载 AppCallGraph，评估集成可行性
2. 对比当前FlowDroid CHA callgraph的覆盖率
3. 如果显著更好，创建 `appcallgraph_adapter.py`

### 3.7 IDEAL — 按需IFDS查询

**现状**：
- CROSSINGTUD 开源：github.com/CROSSINGTUD/IDEAL
- Demand-driven IFDS — 只分析特定source→sink pair，不做whole-program
- 增量更新比全量重分析快数个数量级
- 仍依赖Soot callgraph，但solver只运行targeted queries

**对AIPK的意义**：
- 可替代当前FlowDroid的whole-program IFDS
- 对每个scenario只运行相关source→sink的查询 → 内存大幅减少
- **但**：仍依赖Soot callgraph → 大APK的callgraph构建可能仍是瓶颈

### 3.8 HornDroid — 理论上形式化证明，但不可用

**现状**：
- TU Darmstadt 开发，CCS 2016 论文
- 将 taint analysis 编码为 Horn clauses，用 SMT solver 求解
- **第一个有形式化 soundness 证明的 Android taint analysis 工具**
- 代码仓库：github.com/SecUSy/HornDroid

**关键问题**：
- 🔴 2016-2018 年后停更
- 🔴 Scala 实现，集成困难
- 🔴 SMT solver 在大约束系统上可能同样不可扩展
- 🔴 不支持现代 Android API

**对AIPK的意义**：
- 形式化 soundness 的思路值得借鉴
- 但工具本身完全不可用

### 3.6 其他工具一览

| 工具 | 状态 | 关键问题 | 对AIPK价值 |
|------|------|----------|-----------|
| **IccTA** | 停更 | 继承FlowDroid IFDS问题 | ❌ 无 |
| **DroidSafe** | 停更(2014) | SPARK OOM | ❌ 无 |
| **SVF/SABER** | 活跃(C/C++) | LLVM-based，不适用于Android | 🟡 value-flow概念可借鉴 |
| **MobSF** | 活跃 | Soot backend同样OOM | ❌ 无额外价值 |
| **Androguard** | 活跃 | 只做API pattern，不做taint | ❌ 无 |

### 3.7 可扩展性技术（非工具）

除了换工具，以下技术可以改善现有 FlowDroid 的行为：

| 技术 | 描述 | 可扩展性影响 | Soundness 影响 |
|------|------|-------------|---------------|
| **Demand-driven IFDS** | 只计算特定source→sink的taint | 大幅减少solver状态 | 对查询的pair保持sound |
| **Component-based decomposition** | 独立分析每个Android组件 | 减少每次分析的问题规模 | 可能miss跨组件flow |
| **Source filtering** | 只分析scenario相关的source | 减少tabulation大小 | 对查询的source保持sound |
| **Access path length limiting** | 截断深access path | 减少抽象域 | Unsound（可能miss深层field flow） |
| **On-demand CFG construction** | 分析时lazy构建CFG | 减少内存 | 对探索的path保持sound |

**对AIPK的启示**：FlowDroid 的 `--nocallbacks` 已经是 source filtering 的一种。但**demand-driven IFDS** 是更根本的解决方案 — 这正是 SoCell 的思路。

---

## 4. 核心问题分析：为什么100MB APK这么难？

### 4.1 根本原因

```
APK Size → DEX Size → Soot Jimple IR Size → Callgraph Nodes → IFDS Solver State Space
   100MB     ~60MB      ~200MB in memory      336K+ methods     指数爆炸
```

1. **Soot内存模型**：Soot将整个Jimple IR加载到内存（Scene singleton），100MB APK的Jimple IR可能需要200-400MB内存
2. **Callgraph爆炸**：CHA callgraph在336K+方法上产生数百万条边，SPARK更精确但需要更多内存
3. **IFDS solver**：状态空间随方法数和callgraph边数指数增长，large APK导致solver NPE/timeout
4. **Android lifecycle**：回调模型增加虚拟call edge，进一步扩大搜索空间

### 4.2 为什么现有工具都解决不了

| 工具 | 瓶颈 | 根本原因 |
|------|------|----------|
| FlowDroid 2.x | IFDS solver NPE | Soot内存模型 + solver状态空间爆炸 |
| AppShark | exit 249 + 长时间 | Jimple签名解析 + 自定义taint分析内存 |
| Amandroid | timeout | Whole-program analysis + WALA内存 |
| CodeQL | OOM | Database creation + decompiled code volume |

**共同问题**：所有工具都试图做whole-program analysis，而100MB APK的代码量太大。

### 4.3 突破方向

| 方向 | 工具 | 原理 | 可行性 |
|------|------|------|--------|
| **Demand-driven** | SoCell | 只分析特定source→sink路径 | 🟡 学术原型 |
| **Compositional** | 论文方案 | 按组件分片分析再组合 | 🟡 无可用实现 |
| **Lazy loading** | FlowDroid 3.0/SootUp | 按需加载Jimple/Callgraph | 🟡 开发中 |
| **Callgraph验证** | DEC-028 | 用已有Callgraph验证LLM产出 | 🟢 可立即实现 |
| **Smali-level** | 自定义脚本 | 在Smali上做寄存器级taint追踪 | 🟡 精度低，工作量大 |

---

## 5. 推荐方案

### 5.1 短期（1-2周）：实现 DEC-028 callgraph_verified_llm

**这是投入产出比最高的方案。**

- **原理**：LLM产出结构化方法签名，用FlowDroid已构建的Callgraph验证可达性
- **优势**：
  - 不依赖IFDS solver运行成功
  - Callgraph是CHA构建的，即使solver崩溃也可用
  - 实现成本低（1-2周），设计文档已有
  - 将LLM finding从 dataflow=0 提升到 dataflow=1
- **限制**：
  - 最高只能达到 needs_review（dataflow=1），无法达到 proven
  - CHA over-approximates → 可能产生误报（假路径）
  - 依赖LLM产出的方法签名质量

**实现路径**：
1. 创建 `callgraph_verifier.py` — 解析Callgraph，验证方法签名可达性
2. 修改 `llm_adapter.py` — LLM产出时附带结构化方法签名
3. 修改 `evidence_chain.py` — 新增 `callgraph_verified_llm` evidence level
4. 修改 `pipeline.py` — 集成验证流程

### 5.2 短期（1-2周，与5.1并行）：修复 AppShark exit 249

**AppShark 的 on-demand 架构比 FlowDroid 更适合大APK。**

- exit 249 根因：`HelperKt.newFunctionSignature()` 对畸形 Jimple 签名的 System.exit(-7)
- 修复后，AppShark 可能在 100MB APK 上产出 taint path
- **如果成功，修订 DEC-018**：大APK → AppShark primary, FlowDroid secondary
- 这条路径可能让大APK达到 proven（AppShark taint path + cross-validation）

### 5.3 中期（2-4周）：评估 Sahti + AppCallGraph 组合

**这是最有希望达到 proven 的路径。**

| 层 | 工具 | 时间 | 内存 | 产出 |
|----|------|------|------|------|
| Layer 1 | AppCallGraph (精确callgraph) | 2-5 min | 2-4 GB | 组件感知callgraph |
| Layer 2 | Sahti (compositional taint) | 5-15 min | 4-8 GB | 按方法taint summary → 组合taint path |
| Layer 3 | DEC-028 (LLM + Callgraph验证) | 5-10 min | <1 GB | dataflow=1 / needs_review |
| Layer 4 | Targeted IFDS (critical pair精炼) | 5-10 min | 4-8 GB | dataflow=2 / proven |

**预估总时间**：17-40 min（Layer 2/3并行 → 15-25 min），内存 8-16 GB

**行动步骤**：
1. 下载 Sahti 和 AppCallGraph 代码
2. 在 fixture APK 上评估代码质量和集成可行性
3. 在 BeautyBox (46MB) 上测试可扩展性
4. 如果可行，创建 `sahti_adapter.py` 和 `appcallgraph_adapter.py`

### 5.4 中期（2-4周）：评估 FlowDroid 3.0 升级

- 下载 FlowDroid 3.0 / SootUp 版本
- 在现有 fixture APK 上运行对比测试
- 在 BeautyBox (46MB) 上测试 solver 行为
- 如果solver稳定性改善，将2.15.1-patched升级为3.0
- 如果不改善，维持2.15.1 + DEC-028 方案

### 5.5 长期（观察）：SoCell / Doop/Souffle / LLM学术进展

- **SoCell** (ICSE 2025)：demand-driven，关注代码发布和社区反馈
- **Doop/Souffle**：Datalog-based，C++执行效率高，Android支持实验性
- **LLM学术进展**：AndroByte (2025), EntailLLM (2026), Antiproof (2026) — 都验证了DEC-028的LLM+形式化验证模式
- **关键共识**：所有2024-2026的LLM+静态分析论文都确认 LLM = semantic reviewer + formal tool verifies 的模式，直接验证DEC-028

---

## 6. 对 AIPK verdict 体系的影响

### 6.1 当前状态（无DEC-028）

```
FlowDroid solver正常 → taint_path_with_propagation → dataflow=2 → proven ✅
FlowDroid solver崩溃 → callgraph_only → LLM semantic → dataflow=0 → needs_review
AppShark正常 → taint_path → dataflow=1-2 → needs_review (需cross-validation)
```

**问题**：100MB APK上，FlowDroid solver几乎必然崩溃 → 结果几乎只能是 needs_review。

### 6.2 加上 DEC-028

```
FlowDroid solver正常 → taint_path_with_propagation → dataflow=2 → proven ✅
FlowDroid solver崩溃 + callgraph_verified → dataflow=1 → needs_review ⬆️
FlowDroid solver崩溃 + unverified → dataflow=0 → needs_review (不变)
```

**改善**：LLM产出从"不可信"变为"被Callgraph验证" → needs_review 更有依据。

### 6.3 加上 FlowDroid 3.0

```
FlowDroid 3.0 solver可能正常 → taint_path_with_propagation → dataflow=2 → proven ✅
FlowDroid 3.0 solver仍崩溃 → 同DEC-028 fallback
```

**改善**：如果solver稳定性改善，大APK也能达到 proven。

### 6.4 终极目标：proven 的达成条件

```
proven = dataflow≥2 + guard≥2 + completeness≥2 + exposure≥1 + total≥6
```

要达到 proven，**必须有 taint path with propagation (dataflow=2)**。目前只有 FlowDroid solver 正常运行时才能产出。这意味着：

- **DEC-028 无法让 finding 达到 proven** — 它只能达到 needs_review
- **FlowDroid 3.0 升级是唯一可能让大APK达到 proven 的路径**
- **如果 FlowDroid 3.0 也不行，proven 在大APK上就是不可达的** — 需要接受这个现实

---

## 7. 风险矩阵

| 风险 | 概率 | 影响 | 缓解 |
|------|------|------|------|
| FlowDroid 3.0 在大APK上仍NPE | 60% | 中 — proven不可达 | DEC-028 作为 fallback |
| DEC-028 callgraph验证误报 | 40% | 低 — CHA over-approximation | 需要人工review needs_review findings |
| SoCell代码不可用 | 70% | 低 — 不依赖 | 仅作为参考 |
| AppShark exit 249持续 | 50% | 中 — 失去第二引擎 | 修复或寻找替代 |
| LLM hallucination | 30% | 中 — callgraph验证可能通过假路径 | 限制LLM输出格式，增加验证层 |

---

## 8. 最终判断

### 问题：100MB APK下有无工具能证明数据流和无guard让漏洞进入报告？

**回答**：

1. **能进入报告（needs_review级别）**：✅ **DEC-028 callgraph_verified_llm** 可以实现。LLM产出taint trace + Callgraph验证可达性 → dataflow=1 → needs_review。这比当前的 dataflow=0 是实质性的提升。

2. **能进入报告（proven级别）**：🟡 **有可能，通过多层组合策略。** 三条路径：
   - **路径A（最快验证）**：修复 AppShark exit 249 → on-demand taint analysis → 产出 taint path → dataflow=2 → proven（需cross-validation）
   - **路径B（最有潜力）**：Sahti compositional taint → 按方法分片避免内存爆炸 → 产出 taint path → dataflow=2 → proven
   - **路径C（传统升级）**：FlowDroid 3.0 SootUp → lazy loading → solver不崩溃 → 产出 taint path → dataflow=2 → proven
   - 路径A最可能短期内成功，路径B长期最有潜力，路径C是保守方案

3. **推荐策略（按优先级）**：
   - **P0**：修复 AppShark exit 249（1周，可能直接解决大APK taint path问题）
   - **P1**：实现 DEC-028 callgraph_verified_llm（1-2周，确定的改善）
   - **P2**：评估 Sahti + AppCallGraph 组合（2-4周，最有可能达到proven的路径）
   - **P3**：评估 FlowDroid 3.0 升级（2-4周，潜在的改善）
   - 四者不冲突，可以并行推进

4. **最坏情况**：如果所有路径都失败，proven 在100MB APK上不可达。此时需要：
   - 接受 needs_review 作为大APK的最高verdict
   - DEC-028 确保needs_review有结构化证据支撑
   - 考虑是否需要引入新的 verdict level（如 `strongly_suspected`）来区分有callgraph验证的needs_review和纯heuristic的needs_review

5. **学术共识验证**：2024-2026年的LLM+静态分析论文（AndroByte, EntailLLM, Antiproof, RECON）全部确认了 **LLM = semantic reviewer + formal tool verifies** 的模式，直接验证了DEC-028的设计方向。

---

## 附录：调研来源

### 核心工具
- [FlowDroid GitHub](https://github.com/secure-software-engineering/FlowDroid)
- [SootUp GitHub](https://github.com/soot-oss/SootUp)
- [FlowDroid 3.0 arXiv:2305.08746](https://arxiv.org/abs/2305.08746)
- [SoCell arXiv:2405.12736](https://arxiv.org/abs/2405.12736)
- [SoCell GitHub](https://github.com/shunguo/SoCell)
- [Sahti GitHub](https://github.com/saba-alimadadi/Sahti) — **compositional per-method taint, ECOOP 2023**
- [Sahti arXiv:2305.02890](https://arxiv.org/abs/2305.02890)
- [AppCallGraph GitHub](https://github.com/appcallgraph/appcallgraph) — **component-aware callgraph, PACMPL 2024**
- [IDEAL GitHub](https://github.com/CROSSINGTUD/IDEAL) — **demand-driven IFDS**
- [Amandroid/Argus-SAF](https://github.com/arguslab/Argus-SAF)
- [WALA](https://github.com/wala/WALA)
- [DroidSafe](https://github.com/droidsafe/droidsafe)
- [AppShark](https://github.com/nicholasguan/AppShark)
- [CodeQL Android](https://github.com/github/codeql)
- [MobSF](https://github.com/MobSF/Mobile-Security-Framework-MobSF)
- [Doop/Souffle](https://github.com/plast-lab/doop)
- [HornDroid](https://github.com/SecUSy/HornDroid)

### LLM+静态分析论文
- [AndroByte arXiv:2510.15112](https://arxiv.org/abs/2510.15112) — LLM+bytecode summarization for Android privacy
- [EntailLLM arXiv:2608.01763](https://arxiv.org/abs/2608.01763) — LLM验证用逻辑编程
- [Multi-Agent Taint Spec arXiv:2601.10865](https://arxiv.org/abs/2601.10865) — 多agent LLM提取taint specification
- [CPG+LLM arXiv:2603.24837](https://arxiv.org/abs/2603.24837) — CPG+LLM inter-procedural analysis
- [Antiproof arXiv:2607.12316](https://arxiv.org/abs/2607.12316) — neuro-symbolic detector + formal verification
- [RECON arXiv:2606.10264](https://arxiv.org/abs/2606.10264) — LLM+symbolic execution

### 其他
- [GSoC 2022 FlowDroid 3.0](https://summerofcode.withgoogle.com/archive/2022/sooty-smash-sootup-flowdroid-3-0)
- [FlowDroid scalability study arXiv:2104.11457](https://arxiv.org/abs/2104.11457)
