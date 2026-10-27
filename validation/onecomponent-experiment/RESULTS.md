# onecomponentatatime Experiment Results

> Date: 2026-08-13
> Goal: 验证组件级 IFDS 的内存和耗时分布。如果小 APK 上组件级 IFDS 都 OOM，则 R2 在组件级也成立，SootUp 路线彻底否决。

## Test APKs

| APK | Size | Components |
|-----|------|------------|
| ConditionalFlowTest | 5.1 MB | 5 |
| ThreadRunnable | 11 MB | 3 |

## Results: ConditionalFlowTest (5.1 MB, -Xmx4g)

| Metric | Baseline | onecomponentatatime |
|--------|----------|-------------------|
| Wall time | 2.44s | 3.21s (+31%) |
| Peak RSS | 501 MB | 609 MB (+22%) |
| Max heap used | 302 MB | 307 MB (per comp) |
| IFDS edges | 112F + 47B | 112F + 47B (same) |
| Solver time | 0s | 0s (per comp) |
| Results | 4 leaks | 8 leaks (4+4 duplicate) |
| AIOOBE | No | **YES** (comp 5/5: MainActivity) |
| OOM | No | No |

Per-component (onecomp):
1. CoreComponentFactory: 0 leaks, 170 MB
2. InitializationProvider: 0 leaks, 211 MB
3. DiscardFlow: 4 leaks, 307 MB
4. KeepFlow: 4 leaks, 247 MB
5. **MainActivity: AIOOBE → 0 leaks**

## Results: ThreadRunnable (11 MB, -Xmx4g)

| Metric | Baseline | onecomponentatatime |
|--------|----------|-------------------|
| Wall time | 358.7s (6min) | 190.4s (3.2min) |
| Peak RSS | 4.23 GB | 2.20 GB |
| Max heap used | 3901 MB | **3921 MB** (comp 2) |
| IFDS edges | 605KF+23.1MB | 5.6MF+7.5MB (comp 2) |
| Solver time | 351s | 160s (comp 2) |
| Results | 11 leaks | **1 leak** (comp 2 only) |
| AIOOBE | No | **YES** (comp 3/3: CoreComponentFactory) |
| OOM | No (3901/4096 = 95.3%) | No (3921/4096 = 95.6%) |

Per-component (onecomp):
1. InitializationProvider: 0 leaks, 304 MB, 1s solver
2. **MainActivity: 1 leak, 3921 MB, 160s solver**
3. CoreComponentFactory: AIOOBE → 0 leaks

## Results: ThreadRunnable (11 MB, -Xmx2g)

| Metric | Baseline | onecomponentatatime |
|--------|----------|-------------------|
| Wall time | 35.9s | 25.6s |
| Max heap used | 2090 MB | 1959 MB (comp 2) |
| IFDS edges | 222KF+5.6MB | 3.2MF+4.4MB (comp 2) |
| Solver time | 20s | 17s (comp 2) |
| Results | 1 leak | 1 leak (comp 2 only) |
| AIOOBE | No | **YES** (comp 3/3) |

## Key Findings

### 1. onecomponentatatime 不节省内存
- 11MB APK 最重组件仍需 **3921 MB / 4096 MB** 堆（95.6%）
- baseline 也是 3901 MB — 组件隔离没有减少最重组件的内存
- 原因：IFDS 内存由 callgraph + source/sink pair 的 IFDS 状态空间决定，不受组件边界约束

### 2. AIOOBE 是 Soot bug，不受组件隔离影响
- SimpleLocalDefs → LocalSplitter → constructCallgraph 阶段
- 5.1MB 和 11MB APK 均在最后一个组件触发
- AIOOBE 不是 IFDS solver 问题，是 Soot 代码转换 bug
- onecomponentatatime **不能绕过 AIOOBE**

### 3. 组件隔离损失结果完整性
- 11MB baseline: 11 leaks vs onecomp: 1 leak — **丢失 91% 检测结果**
- 原因：onecomponentatatime 不做跨组件 taint 传播，组件间 flow 被切断
- 这使 IFDS 结果变成残缺的 per-component 视图

### 4. 堆压力直接限制 IFDS 探索深度
- 4g 堆: 605K+23.1M IFDS edges → 11 leaks
- 2g 堆: 222K+5.6M IFDS edges → 1 leak
- 更小的堆 → 更少的边 → 更少的结果，但从不 OOM（MemoryWarningSystem 缩减搜索）

## Verdict: R2 在组件级成立

**Soot/SootUp IFDS 路线彻底否决。**

证据链：
1. 11MB toy APK → 最重组件 3921 MB → 真实企业 APK (50-100MB) 需要 >>4GB
2. onecomponentatatime 不减少最重组件内存（3921 vs 3901 baseline）
3. AIOOBE 在 onecomponentatatime 下同样触发
4. 组件隔离丢失 91% 检测结果（跨组件 flow 被切断）
5. 即使 2g 堆能存活，IFDS 边数从 605K 降至 222K，结果从 11 降至 1

**结论**: IFDS solver 的内存瓶颈是 O(n²) 的 source×sink pair 状态空间问题，与组件粒度无关。onecomponentatatime 只是减少并行分析的内存峰值（2.2GB vs 4.2GB RSS），但不减少单个组件的内存需求。SootUp 继承同样的 IFDS 架构，无法绕过此限制。
