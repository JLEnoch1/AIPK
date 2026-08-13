# FlowDroid onecomponentatatime 诊断实验结果

> 日期: 2026-08-13
> APK: 1__prod__ONLINE__testing_main_20260421__20260422174319.apk (89 MB, 7 DEX)
> FlowDroid: 2.15.1-patched (Soot 4.7.1), JDK 26.0.2
> -Xmx: 10g, --cgalgo CHA

## 三组实验

| # | 配置 | 组件数 | 结果 |
|---|------|--------|------|
| 1 | `--onecomponentatatime` + callbacks | 233 | ❌ 第1个组件的 callback 分析即 AIOOBE，整个运行终止 |
| 2 | `--onecomponentatatime` + `--nocallbacks` | 216 | ❌ 每个组件都在 solver 阶段 AIOOBE，36/216 组件 0 leaks |
| 3 | `--nocallbacks`（标准模式，无 per-component）| 1 (全局) | ❌ 全局 solver AIOOBE，0 leaks |

## 关键发现

### 1. AIOOBE 是根本阻塞，不是 OOM

之前以为 IFDS solver 的核心问题是 OOM（内存不足导致状态空间爆炸）。
**实验证明：真正的阻塞是 Soot 的 `SimpleLocalDefs` / `AbstractHost.getOrComputeTag` 的 `ArrayIndexOutOfBoundsException`**。

三组实验中的 AIOOBE 位置：

| 实验 | AIOOBE 位置 | 触发路径 |
|------|-------------|----------|
| 1 (callbacks) | `SimpleLocalDefs.init:589` + `AbstractHost.getOrComputeTag:186` | callback 分析 → `findClassLayoutMappings` → `SimpleLocalDefs` |
| 2 (nocallbacks, per-component) | `SimpleLocalDefs.init:589` + `LocalSplitter` | 每个组件的 solver 启动 → `patchCode` → `LocalSplitter` → `SimpleLocalDefs` |
| 3 (nocallbacks, global) | `AbstractHost.getOrComputeTag:186` | solver 运行中 → `AliasProblem.computeTargetsInternal` → `isExcluded` → `getOrComputeTag` |

**这是两个不同的 Soot bug**：
- Bug A: `SimpleLocalDefs.init` 数组越界 — 影响所有含 callbacks 的配置
- Bug B: `AbstractHost.getOrComputeTag` tag list 并发修改 — 影响 IFDS solver 并行执行

### 2. onecomponentatatime 不能解决 AIOOBE

**每个组件独立运行 solver 时，SimpleLocalDefs 仍然 AIOOBE**。这证明问题不是全局 callgraph 太大导致 solver 状态空间爆炸，而是 Soot 内部对 APK 中某些 Jimple 方法体的局部类型推断有 bug。

这意味着：
- ❌ 方案 A（onecomponentatatime）无法绕过 AIOOBE
- ❌ 方案 A 的 nocallbacks 变体也无法绕过（AIOOBE 在 LocalSplitter 阶段）
- ❌ 进一步缩小子图（更细粒度切割）同样无法绕过

### 3. onecomponentatatime + callbacks 的额外问题

实验 1 显示 FlowDroid 识别出 233 个组件（vs 无 callbacks 时 216 个），这是因为 callbacks 分析发现了额外的入口点。但 callback 分析本身就在第一个组件上 AIOOBE 崩溃，导致整个 per-component 循环提前终止。

### 4. onecomponentatatime + nocallbacks 的行为

实验 2 成功启动了 per-component 循环，每个组件：
- 独立构建 callgraph（~9-11 秒/组件）
- 尝试运行 solver
- solver 在 `LocalSplitter.internalTransform` 中 AIOOBE
- FlowDroid 记录 "Found 0 leaks" 并继续下一个组件

**没有 OOM**（RSS ~3.3GB 稳定），但也没有任何组件产出 leak。

### 5. 方案 B（F∩B callsite 切片）的前提被否决

方案 B 的步骤 5（受限 solver）假设"如果能缩小 solver 的搜索子图，solver 就能成功"。
实验证明：**即使缩小到单组件级别，solver 仍然 AIOOBE 崩溃**。
因此，方案 B 的"受限 solver"方向不可行——问题不在子图大小，而在 Soot 本身的 bug。

## 结论

```
问题层级：
  Level 0: OOM（之前以为的原因）    ← 已排除（per-component 不 OOM）
  Level 1: AIOOBE in Soot           ← 真正的阻塞
  Level 2: Callgraph 拓扑过大        ← 不是当前瓶颈（即使单组件也崩）
```

**FlowDroid IFDS solver 对此 APK 不可行** — 原因不是内存或 callgraph 拓扑，而是 Soot 4.7.1 的两个并发/类型推断 bug：

1. `SimpleLocalDefs.init` 在多 DEX 混淆代码上的数组越界
2. `AbstractHost.getOrComputeTag` 的 tag list 在并行 solver 中的并发修改

## 下一步（对应分析的建议 4）

既然 FlowDroid IFDS solver 不可行，唯一可行的路径是：

**callgraph_only + LLM 语义审查（DEC-028 已实现）**

即：
1. FlowDroid 仅构建 callgraph + 导出 Jimple（`-x` flag）— 此步骤不触发 AIOOBE
2. Python 层 F∩B 计算 callsite 可达性（scenario_reachability.py）
3. LLM 读取 Jimple + Callgraph 产出 taint trace（callgraph_verified_llm）
4. Callgraph 验证 LLM trace 的方法签名可达性

这正是 CLAUDE.md 中已记录的"根本路径"：**如果单组件也 OOM → FlowDroid IFDS solver 对此 APK 不可行 → 走 callgraph_only + LLM 语义审查路径**

现在我们有实验证据确认：不是 OOM，是 AIOOBE。结论不变：solver 不可行，callgraph_only 是正确方向。

## 实验日志

- 实验 1: `tmp/onecomponent-experiment/experiment1_with_callbacks.log`
- 实验 2: `tmp/onecomponent-experiment-nocallbacks/experiment2_nocallbacks.log`
- 实验 3: `tmp/onecomponent-experiment-control/experiment3_control_nocallbacks_no_onecomp.log`
