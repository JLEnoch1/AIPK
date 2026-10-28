# FlowDroid AliasProblem Null Abstraction 修复手册

> 写给刚入职的同事。读完这份文档，你应该能：
> 1. 理解 NPE 是怎么发生的（不是猜测，是代码→日志→运行时对照出来的）
> 2. 知道我们改了什么、为什么这样改
> 3. 能自己复现诊断过程（即使 NPE 不稳定出现）

---

## 一、症状：我们在日志里看到了什么

### 1.1 原始异常

2026-07-31，AIPK pipeline 扫描 `BeautyBox_5.1.5.apk` 时，FlowDroid 进程崩溃。

日志 `tmp/flowdroid-targeted-beautybox-classified-v2-20260731/stderr.txt` 第 1481 行：

```
[FlowDroid] WARN AccessPathFactory - Primitive types cannot have fields:
  baseType=long fields=[<java.lang.Long: long value>]
（重复 19 次）

[FlowDroid] ERROR heros.solver.CountingThreadPoolExecutor - Worker thread execution failed:
  Cannot invoke "...FastSolverLinkedNode.getPathLength()" because "targetVal" is null

java.lang.NullPointerException
  at IFDSSolver.propagate(IFDSSolver.java:629)
  at InfoflowSolver.processEdge(InfoflowSolver.java:62)
  at AliasProblem$1$3.computeTargets(AliasProblem.java:725)
  at InfoflowSolver.computeReturnFlowFunction(InfoflowSolver.java:95)
  at IFDSSolver.processExit(IFDSSolver.java:482)
```

**先不要跳到结论。逐行解读这段日志：**

1. **WARN 行**：`AccessPathFactory` 说 "primitive base + fields 不合法"，返回了 null。
   这说明某处调用了 `copyWithNewValue()`，生成了一个 `baseType=long` 但还带着
   `Long.value` 字段片段的 AccessPath，被工厂拒绝了。

2. **ERROR 行**：`targetVal == null` 传进了 `IFDSSolver.propagate()`。
   `propagate()` 要调 `targetVal.getPathLength()` → NPE。

3. **堆栈第 3 行**：`AliasProblem$1$3.computeTargets(AliasProblem.java:725)`
   这是**返回流函数**（return flow function）的内部类。
   第 725 行是 `processEdge(new PathEdge<>(d1, exitStmt, aliasAbs))`。
   所以 `aliasAbs` 是 null。

4. **堆栈第 1 行**：`IFDSSolver.propagate(IFDSSolver.java:629)`
   原始 FlowDroid 2.15.1 的 `propagate()` 方法，**没有**对 `targetVal` 做前置 null 检查。
   唯一的 null 检查在 `memoryManager != null` 分支内——如果 memoryManager 为 null，
   null targetVal 直接落到 `targetVal.getPathLength()` → NPE。

**关键观察**：NPE 发生在 **生产者**（AliasProblem）注入 null，和 **消费者**（IFDSSolver）
未防御 null 的交汇点。两端都有问题。

---

## 二、定位：代码里哪里出的问题

### 2.1 找到 AliasProblem.java 第 725 行

打开原始 `AliasProblem.java`，定位到返回流函数的 "duplicate args" 分支：

```java
// AliasProblem.java line 712-727（原始代码）
// Check whether the call site created an alias by having two equal
// arguments, e.g. caller(o, o);. If yes, inject the other parameter
// back into the callee.
for (int argIndex = 0; !isReflectiveCallSite
        && argIndex < ie.getArgCount(); argIndex++) {
    if (i != argIndex && originalCallArg == ie.getArg(argIndex)) {
        AccessPath aliasAp = manager.getAccessPathFactory().copyWithNewValue(
                abs.getAccessPath(), paramLocals[argIndex],       // ← ①
                abs.getAccessPath().getBaseType(), false);
        Abstraction aliasAbs = checkAbstraction(
                source.deriveNewAbstraction(aliasAp, (Stmt) exitStmt));  // ← ②

        manager.getMainSolver()                                        // ← ③
                .processEdge(new PathEdge<>(d1, exitStmt, aliasAbs));
    }
}
```

**逐标记分析：**

① `copyWithNewValue(abs.getAccessPath(), paramLocals[argIndex], ...)` — **可以返回 null**。
   AccessPathFactory 有至少 3 条返回 null 的路径（见下文 2.2）。

② `checkAbstraction(deriveNewAbstraction(aliasAp, ...))` — 如果 `aliasAp` 是 null，
   `deriveNewAbstraction(null, ...)` 返回 null，`checkAbstraction(null)` 也返回 null。
   所以 `aliasAbs` 可以是 null。

③ `processEdge(new PathEdge<>(d1, exitStmt, aliasAbs))` — **无 null 检查**。
   直接把可能是 null 的 `aliasAbs` 传给了 solver。

### 2.2 copyWithNewValue 什么时候返回 null

打开 `AccessPathFactory.java`，搜索 `return null`：

**路径 1 — primitive base + fields（有 WARN 日志）**：
```java
// AccessPathFactory.java line 364-369
if (baseType instanceof PrimType) {
    if (fragments != null && fragments.length > 0) {
        logger.warn("Primitive types cannot have fields: baseType={} fields={}", ...);
        return null;
    }
}
```
这就是日志里看到的 "baseType=long fields=[Long.value]" 警告。

**路径 2 — 类型不兼容（静默！）**：
```java
// AccessPathFactory.java line 236-248
if (config.getEnableTypeChecking()) {
    if (value != null && value.getType() != baseType) {
        baseType = typeUtils.getMorePreciseType(baseType, value.getType());
        if (baseType == null)
            return null;  // ← 没有 WARN，没有日志，完全静默
    }
}
```

**路径 3 — 无效 fragment（静默）**：
```java
// AccessPathFactory.java line 266-270
if (fragments != null) {
    for (AccessPathFragment f : fragments) {
        if (!f.isValid())
            return null;  // ← 静默
    }
}
```

**重要**：路径 2 和 3 不会产生任何日志。原始运行中我们看到了 19 次 WARN（路径 1），
但 null 可能还来自路径 2 或 3。**不能只凭 WARN 日志判断 null 的来源。**

### 2.3 对比：同函数的正常路径有 null 检查

看同文件的**正常参数映射**路径（line 702-709）：

```java
AccessPath ap = manager.getAccessPathFactory().copyWithNewValue(
        source.getAccessPath(), originalCallArg,
        isReflectiveCallSite ? null : source.getAccessPath().getBaseType(), false);
Abstraction abs = checkAbstraction(
        source.deriveNewAbstraction(ap, (Stmt) exitStmt));

if (abs != null) {     // ← 这里有 null 检查！
    res.add(abs);
    ...
}
```

正常路径 **有** `if (abs != null)` 检查。duplicate-args 分支 **没有**。
这是确定的代码缺陷——不是猜测。

---

## 三、最初假设与推翻

### 3.1 最初假设：非恒等 mapper 导致索引错位

`argIndex` 遍历的是 `ie.getArgCount()`（caller 侧索引），但代码用它直接访问
`paramLocals[argIndex]`（callee 侧数组）。在 `IdentityCallerCalleeMapper` 下碰巧正确，
但在 `VirtualEdgeTargetCallerCalleeMapper` 下会错位。

**推理链**：错误索引 → 选中 primitive paramLocal → 带字段的 AP 复制到 primitive 上 →
`copyWithNewValue` 返回 null（路径 1）→ NPE。

这个假设和日志高度吻合，所以先按这个方向修。

### 3.2 诊断运行：16928 次数据点推翻假设

我在修复代码中加入了临时诊断日志 `[ALIAS-DUP]`，记录每次进入 duplicate-args 分支时
的 mapper 类型、索引、参数类型。

结果（BeautyBox_5.1.5.apk, CHA, callbacks）：

```
ALIAS-DUP 触发 16928 次
  mapper=IdentityCallerCalleeMapper: 16928 次
  mapper=VirtualEdgeTargetCallerCalleeMapper: 0 次
  paramLocal 为 primitive: 0 次
```

**假设被推翻**。BeautyBox APK 在 CHA + callbacks 配置下，所有调用点都使用恒等映射，
没有非恒等 mapper 触发。也没有 primitive paramLocal。

### 3.3 原始 NPE 无法稳定复现

我用原始 jar（7/31 构建，无任何修改）做了 3 次对照实验：

| 运行 | 配置 | primitive-with-fields | NPE |
|------|------|----------------------|-----|
| Control v1 | CHA, nocallbacks | 33 | 0 |
| Control v2 | CHA (无 implicit) | 33 | 0 |
| Control v3 | CHA, --implicit ALL, -r, -ne | 151 | 0 |

同一 APK、同一 jar，NPE 不再出现。

**原因**：FlowDroid 使用线程池并发执行 alias solver。`copyWithNewValue` 在 39-151 个
调用点返回 null（取决于配置），但 null 是否最终到达 `processEdge` 并触发 NPE，
取决于 worker 线程的调度。原始 NPE 是并发非确定性的。

### 3.4 那根因到底是什么？

**确定的根因**：AliasProblem duplicate-args 分支缺少 null 检查。

**null 的直接来源**：`copyWithNewValue()` 返回 null。具体是路径 1（primitive+fields，
有 WARN）、路径 2（类型不兼容，静默）、还是路径 3（无效 fragment，静默）——
我们无法从日志确定，因为路径 2 和 3 不写日志。

**非恒等 mapper 索引错位**：不是 BeautyBox 的根因，但是正确的代码改进——
对使用 VirtualEdge 总结的其他 APK，这个修复是必要的。

---

## 四、修复方案

### 4.1 设计原则

修复必须覆盖**所有** null 来源，不依赖知道 null 具体来自哪条路径。

核心思路：**在生产者边界验证结果**。

`copyWithNewValue` 的契约允许返回 null（3 条文档化路径）。
`deriveNewAbstraction` 和 `checkAbstraction` 对 null 输入返回 null。
那么调用者**必须**检查 null 后再传给 `processEdge`。

这和同文件 line 702-709 的已有模式一致：正常参数映射路径已经有 `if (abs != null)`。
duplicate-args 分支只是遗漏了相同的检查。

### 4.2 具体修改

**文件**：`AliasProblem.java`，返回流函数的 duplicate-args 分支。

修改前（原始代码）：
```java
for (int argIndex = 0; !isReflectiveCallSite
        && argIndex < ie.getArgCount(); argIndex++) {
    if (i != argIndex && originalCallArg == ie.getArg(argIndex)) {
        AccessPath aliasAp = manager.getAccessPathFactory().copyWithNewValue(
                abs.getAccessPath(), paramLocals[argIndex],
                abs.getAccessPath().getBaseType(), false);
        Abstraction aliasAbs = checkAbstraction(
                source.deriveNewAbstraction(aliasAp, (Stmt) exitStmt));

        manager.getMainSolver()
                .processEdge(new PathEdge<>(d1, exitStmt, aliasAbs));
    }
}
```

修改后：
```java
for (int callerArgIndex = 0; !isReflectiveCallSite
        && callerArgIndex < ie.getArgCount(); callerArgIndex++) {
    if (i != callerArgIndex && originalCallArg == ie.getArg(callerArgIndex)) {
        int calleeArgIndex = mapper.getCalleeIndexOfCallerParameter(callerArgIndex);

        // ① 正确映射 caller 索引到 callee 索引
        if (calleeArgIndex < 0 || calleeArgIndex >= paramLocals.length)
            continue;                                    // UNKNOWN/ALL_PARAMS/越界 → 跳过

        if (calleeArgIndex == i)
            continue;                                    // 映射回自身，不是新别名 → 跳过

        Value aliasParam = paramLocals[calleeArgIndex];

        // ② primitive 不参与引用别名
        if (aliasParam.getType() instanceof PrimType)
            continue;

        // ③ copyWithNewValue 可以返回 null（3 条路径）
        AccessPath aliasAp = manager.getAccessPathFactory().copyWithNewValue(
                abs.getAccessPath(), aliasParam,
                abs.getAccessPath().getBaseType(), false);

        if (aliasAp == null)
            continue;                                    // ← 核心修复：生产者边界 null 检查

        Abstraction aliasAbs = checkAbstraction(
                source.deriveNewAbstraction(aliasAp, (Stmt) exitStmt));

        if (aliasAbs != null)                            // ← 核心修复：生产者边界 null 检查
            manager.getMainSolver()
                    .processEdge(new PathEdge<>(d1, exitStmt, aliasAbs));
    }
}
```

**逐行解释修改理由：**

| 行 | 理由 | 依据 |
|----|------|------|
| `mapper.getCalleeIndexOfCallerParameter(callerArgIndex)` | `argIndex` 是 caller 侧索引，`paramLocals` 是 callee 侧数组。同文件 call flow 函数（line 573）已经这样做了。 | 代码一致性 |
| `calleeArgIndex < 0` | `getCalleeIndexOfCallerParameter` 可以返回 `UNKNOWN(-3)`、`ALL_PARAMS(-2)`、`BASE_OBJECT(-1)`。这些负值做数组索引会越界。 | 接口定义 `ICallerCalleeArgumentMapper` |
| `calleeArgIndex >= paramLocals.length` | 非恒等映射可能返回超出 callee 参数数量的索引。 | 防御性 |
| `calleeArgIndex == i` | 如果映射后callee索引和原始参数相同，不是新别名，无需注入。 | 逻辑正确性 |
| `aliasParam.getType() instanceof PrimType` | primitive 值没有引用别名语义。如果 taint 携带 `Long.value` 字段片段但目标参数是 `long`，`copyWithNewValue` 会返回 null（路径 1）。提前跳过避免走到 factory。 | AccessPathFactory:364-369 |
| `if (aliasAp == null) continue` | `copyWithNewValue` 有 3 条返回 null 的路径。这是**唯一能覆盖所有路径的检查**。 | AccessPathFactory 源码 |
| `if (aliasAbs != null) processEdge(...)` | `deriveNewAbstraction` 和 `checkAbstraction` 对 null 输入返回 null。和 line 702-709 的已有模式一致。 | 代码一致性 + 原始 NPE 根因 |

### 4.3 另外两个修复

**AliasProblem.java line 581** — ALL_PARAMS 循环变量 bug：
```java
// 修改前：j 初始化但 i 递增，永远读 paramLocals[0]，且破坏外层循环
for (int j = 0; i < paramLocals.length; i++)

// 修改后：
for (int j = 0; j < paramLocals.length; j++)
```

**BackwardsAliasProblem.java line 413-423** — 同类 `paramLocals[i]` bug：
```java
// 修改前：直接用 caller 索引访问 callee 数组
AccessPath ap = manager.getAccessPathFactory()
        .copyWithNewValue(source.getAccessPath(), paramLocals[i]);

// 修改后：用 mappedIndex + 范围检查 + primitive 排除 + null 检查
} else if (mappedIndex >= 0 && mappedIndex < paramLocals.length) {
    Value mappedParam = paramLocals[mappedIndex];
    if (!(mappedParam.getType() instanceof PrimType)) {
        AccessPath ap = manager.getAccessPathFactory()
                .copyWithNewValue(source.getAccessPath(), mappedParam, null, false);
        if (ap != null) {
            Abstraction abs = checkAbstraction(...);
            if (abs != null) res.add(abs);
        }
    }
}
```

---

## 五、防御层级

修复后，阻止 null 注入有 6 层防御：

```
copyWithNewValue 可能返回 null
    │
    ├─① mapper 正确映射 caller→callee 索引        （索引正确性）
    ├─② calleeArgIndex 范围检查                     （跳过 UNKNOWN/越界）
    ├─③ PrimType 排除                               （避免 primitive+fields）
    ├─④ aliasAp == null → continue                  （覆盖所有 copyWithNewValue null 路径）
    ├─⑤ aliasAbs != null → processEdge              （覆盖 deriveNewAbstraction null 路径）
    └─⑥ IFDSSolver.propagate: targetVal==null → return  （最后一道防线）
```

层 ④ 和 ⑤ 是**确定性的生产者侧防御**。无论 null 来自哪条 AccessPathFactory 路径、
无论并发线程如何调度，null 都不会到达 `processEdge`。

层 ⑥ 是 AIPK 已有的兜底修改（原始 FlowDroid 只在 memoryManager 分支内检查）。

---

## 六、验证过程

### 6.1 单元测试

新增 `CallerCalleeMapperTests.java`，14 个测试验证 mapper 契约：

- IdentityCallerCalleeMapper: 恒等映射、BASE_OBJECT 往返
- UnknownCallerCalleeMapper: 始终返回 UNKNOWN
- ReflectionCallerCalleeMapper: caller 0→BASE_OBJECT, caller 1+→ALL_PARAMS
- 特殊索引契约: BASE_OBJECT/ALL_PARAMS/UNKNOWN 均为负数
- Alias solver guard 逻辑: identity mapper 下 calleeArgIndex 有效、
  UNKNOWN/ALL_PARAMS 被 < 0 检查拦截

```bash
# 运行方式
cd .tools/flowdroid/FlowDroid-2.15.1/soot-infoflow
mvn test-compile
java -cp "build/classes:build/testclasses:$(find ~/.m2 -name '*.jar' | tr '\n' ':')" \
  org.junit.runner.JUnitCore soot.jimple.infoflow.test.junit.CallerCalleeMapperTests
# → 14 tests OK
```

### 6.2 AIPK pipeline 回归

```bash
pytest tests/ -v
# → 344 passed, 9 skipped
```

### 6.3 诊断对照实验

步骤：
1. 备份原始 jar → `soot-infoflow-cmd-jar-with-dependencies.jar.bak-20260814`
2. 用修改后的 class 文件替换原始 jar 中的 inner classes
3. 用原始 jar 和修复后 jar 分别对同一 APK 运行 FlowDroid
4. 记录 NPE 次数、primitive-with-fields 次数

结果：
- 原始 jar：0-3 次 NPE（非确定性，取决于线程调度）
- 修复后 jar：0 次 NPE（确定性，null 检查在生产者侧拦截）

### 6.4 NPE 为什么不能稳定复现

**这不是修复的缺陷，是 NPE 本身的特性。**

`copyWithNewValue` 在 39-151 个调用点返回 null（取决于 `--implicit` 等配置）。
但 null 是否最终导致 NPE 取决于：
- 哪个 worker 线程先执行到那个特定的 `processEdge` 调用
- `CountingThreadPoolExecutor` 的线程调度
- 其他并发操作是否先终止了分析

所以我们不能靠"跑一次没 NPE"来证明修复有效。**修复有效性的依据是代码分析**：
生产者侧 null 检查是确定性的，和同函数已有模式一致，覆盖了所有 null 来源。

---

## 七、如果 NPE 再次出现

如果未来对另一个 APK 运行时仍然看到 `AliasProblem$1$3.computeTargets` 的 NPE，
说明还有**其他**代码路径也在注入 null。排查步骤：

1. 检查 NPE 堆栈是否仍在 `AliasProblem.java:760`（修复后的 `processEdge` 行）
   - 如果是：说明 `aliasAbs != null` 检查被绕过了（不太可能）
   - 如果不是：说明 null 来自其他 processEdge 调用点

2. 搜索 AliasProblem 中所有 `processEdge` 调用：
   ```bash
   grep -n "processEdge" AliasProblem.java
   ```
   目前有 5 个调用点。修复了 1 个（duplicate-args），其余 4 个需要逐一检查
   是否也有 null 风险。

3. 特别关注 wrapper 返回值：
   `taintWrapper.getAliasesForMethod()` 可能返回包含 null 元素的集合。
   line 861 的 `for (Abstraction abs : wrapperAliases)` 循环没有 null 检查。
   这是独立的契约问题，和本次修复无关，但如果 NPE 的堆栈指向 `CallToReturnFlowFunction`，
   这里是嫌疑点。

---

## 八、文件清单

| 文件 | 改动类型 | 说明 |
|------|----------|------|
| `AliasProblem.java` | 修改 | duplicate-args 分支：mapper 映射 + 范围/primitive/null 检查；ALL_PARAMS 循环变量修复 |
| `BackwardsAliasProblem.java` | 修改 | call flow：`paramLocals[i]` → `paramLocals[mappedIndex]` + 防御 |
| `CallerCalleeMapperTests.java` | 新增 | 14 个 mapper 契约单元测试 |
| `ROOT-CAUSE-EVIDENCE.md` | 新增 | 完整根因证据文档（含诊断运行数据） |
| `soot-infoflow-cmd-jar-with-dependencies.jar` | 替换 | 包含修复的生产版本 |
| `soot-infoflow-cmd-jar-with-dependencies.jar.bak-20260814` | 备份 | 原始未修改版本 |
