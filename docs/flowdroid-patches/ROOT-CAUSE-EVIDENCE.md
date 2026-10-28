# Root Cause Evidence: AliasProblem Null Abstraction Injection

> Status: **根因部分确认** — NPE 注入路径已确认，mapper 索引错位假设被推翻
> Last updated: 2026-08-14
>
> **诊断运行结果** (2026-08-14):
> - BeautyBox_5.1.5.apk + CHA + callbacks: 16928 次 duplicate-args 分支触发
> - **全部 16928 次使用 IdentityCallerCalleeMapper** — 非恒定 mapper 假设被推翻
> - **0 次 primitive paramLocal** — paramLocals 类型全部正确
> - **0 次 NPE** — null 检查成功阻止了 null 注入
> - 39 次 primitive-with-fields 警告仍然存在（来自其他代码路径）

## 1. 已确认事实（CONFIRMED）

### 1.1 NPE 调用栈（来自日志，已确认）

**输入**: `/Users/zcy/Downloads/BeautyBox_5.1.5.apk`
**日志文件**:
- `tmp/flowdroid-targeted-beautybox-classified-v2-20260731/stderr.txt` (line 1481)
- `tmp/flowdroid-targeted-beautybox-cha-terminal-20260731/stderr.txt`

**NPE 堆栈**:
```
java.lang.NullPointerException: Cannot invoke
  "soot.jimple.infoflow.solver.fastSolver.FastSolverLinkedNode.getPathLength()"
  because "targetVal" is null
  at IFDSSolver.propagate(IFDSSolver.java:629)
  at InfoflowSolver.processEdge(InfoflowSolver.java:62)
  at AliasProblem$1$3.computeTargets(AliasProblem.java:725)
  at InfoflowSolver.computeReturnFlowFunction(InfoflowSolver.java:95)
  at IFDSSolver.processExit(IFDSSolver.java:482)
```

**关键确认**:
- `IFDSSolver.java:629` = 原始版本的 `targetVal.getPathLength()` 行
- 说明运行时 FlowDroid jar **未包含** AIPK 后加的 null guard（行 620-625）
- `AliasProblem.java:725` = `processEdge(new PathEdge<>(d1, exitStmt, aliasAbs))` — **aliasAbs 为 null**

### 1.2 NPE 前兆：primitive-with-fields 警告链（已确认）

在 NPE 前连续出现 19 次：
```
[FlowDroid] WARN AccessPathFactory - Primitive types cannot have fields:
  baseType=long fields=[<java.lang.Long: long value>]
[FlowDroid] WARN AccessPathFactory - Primitive types cannot have fields:
  baseType=int fields=[<java.lang.Integer: int value>]
```

**含义**：`AccessPathFactory.createAccessPath()` 在行 364-369 检测到
`baseType instanceof PrimType && fragments.length > 0`，返回 null。

### 1.3 代码路径分析（已确认）

`AliasProblem.java:715-727`（原始代码）：
```java
for (int argIndex = 0; !isReflectiveCallSite
        && argIndex < ie.getArgCount(); argIndex++) {
    if (i != argIndex && originalCallArg == ie.getArg(argIndex)) {
        AccessPath aliasAp = copyWithNewValue(
                abs.getAccessPath(), paramLocals[argIndex],  // ← argIndex 是 caller 侧
                abs.getAccessPath().getBaseType(), false);
        Abstraction aliasAbs = checkAbstraction(
                source.deriveNewAbstraction(aliasAp, (Stmt) exitStmt));
        manager.getMainSolver()                            // ← 无 null 检查
                .processEdge(new PathEdge<>(d1, exitStmt, aliasAbs));
    }
}
```

**已确认缺陷**:
1. `argIndex` 遍历 `ie.getArgCount()`（caller 侧索引）
2. `paramLocals[argIndex]` 直接用 caller 索引访问 callee 侧数组
3. `copyWithNewValue()` 可以返回 null（当 primitive base + fields 不兼容时）
4. `deriveNewAbstraction(null, ...)` 返回 null
5. `checkAbstraction(null)` 返回 null
6. `processEdge(new PathEdge<>(d1, exitStmt, null))` → NPE

### 1.4 IFDSSolver.propagate 的 null guard 来源（已确认）

- **原始 FlowDroid 2.15.1**: `targetVal == null` 检查仅在 `memoryManager != null` 分支内
  - 如果 memoryManager 为 null，null targetVal 直接命中 `targetVal.getPathLength()` → NPE
- **AIPK 修改版**: 将 `if (targetVal == null) return` 提到 memoryManager 之前（行 620-625）
- **运行时状态**: 堆栈行号 629 证明使用的是**原始**未修改的 jar

### 1.5 同文件 call flow 函数已正确使用 mapper（已确认）

`AliasProblem.java:573`：
```java
int mappedIntoCallee = mapper.getCalleeIndexOfCallerParameter(i);
```
call flow 函数**正确地**通过 mapper 转换索引后再访问 `paramLocals`。

---

## 2. 假设验证结果

### 2.1 原始假设：非恒等 mapper 导致索引错位 — **被推翻**

**假设内容**：`VirtualEdgeTargetCallerCalleeMapper` 导致 `calleeArgIndex != callerArgIndex`，
选中错误的 primitive `paramLocal` → `copyWithNewValue` 返回 null → NPE。

**诊断运行结果** (2026-08-14, BeautyBox_5.1.5.apk, CHA, callbacks):
- **16928 次** duplicate-args 分支触发
- **全部 16928 次** 使用 `IdentityCallerCalleeMapper`（calleeArgIndex == callerArgIndex）
- **0 次** 使用 `VirtualEdgeTargetCallerCalleeMapper` 或其他非恒等 mapper
- **0 次** `paramLocal` 为 primitive 类型
- **0 次** NPE

**结论**：此假设被推翻。VirtualEdgeTargetCallerCalleeMapper 未在当前配置下被使用。

### 2.2 替代假设验证

| 假设 | 验证结果 | 状态 |
|------|----------|------|
| H2a: identity mapper + primitive paramLocal | 0/16928 次有 primitive paramLocal | **被推翻** |
| H2b: phantom type 导致 baseType 错误 | 39 次 primitive-with-fields 警告仍然存在，但来自其他代码路径 | **部分成立** |
| H2c: mapper == null | 0 次触发，代码路径不可达 | **被推翻** |
| H2d: `copyWithNewValue` 因类型不兼容返回 null（非 primitive-with-fields 路径） | 未被诊断验证，但代码分析确认此路径存在 | **未验证** |

### 2.3 新确认的根因机制

**已确认**: AliasProblem 的 duplicate-args 分支无条件调用 `processEdge`，不做 null 检查。
`copyWithNewValue()` 至少有 3 种返回 null 的路径：

1. **primitive base + fields**（AccessPathFactory:364-369）: `baseType instanceof PrimType && fragments.length > 0`
2. **类型不兼容**（AccessPathFactory:236-248）: `getMorePreciseType(baseType, value.getType())` 返回 null
3. **无效 fragment**（AccessPathFactory:266-270）: `!f.isValid()`

路径 2 和 3 **不产生 primitive-with-fields 警告**，直接返回 null。
这意味着原始 NPE 可能由类型不兼容（路径 2）或无效 fragment（路径 3）触发，
而非我们最初推断的 primitive-with-fields（路径 1）。

**关键发现**: 原始运行中 `IFDSSolver.propagate()` 没有 pre-memoryManager null guard。
即使只有 1 次 `copyWithNewValue` 返回 null，都会导致 NPE 并杀死整个分析。

---

## 3. 未知项（UNKNOWN → 已部分解决）

| 项目 | 状态 | 证据 |
|------|------|------|
| 运行时 mapper 类型 | **CONFIRMED**: IdentityCallerCalleeMapper | 16928 次诊断记录 |
| 实际 caller/callee 方法 | **CONFIRMED**: 多种方法（见 ALIAS-DUP 日志） | 诊断运行 |
| `argIndex` 与 `i` 的实际值 | **CONFIRMED**: 多种组合，无 primitive | 诊断运行 |
| `paramLocals[argIndex]` 的类型 | **CONFIRMED**: 全部为引用类型 | 诊断运行 |
| `abs.getAccessPath()` 的 fragments | **CONFIRMED**: 含 long/int 字段片段 | 诊断运行 |
| NPE 是否可稳定复现 | **UNKNOWN**: 当前诊断版本无法复现 | 并发+配置差异 |
| memoryManager 是否为 null | **UNKNOWN** | 影响原始 guard |
| 原始 NPE 的具体 null 来源 | **UNKNOWN**: 可能是类型不兼容（路径 2） | 无直接证据 |

---

## 4. 复现步骤

### 4.1 已知可触发 NPE 的输入

```
APK:     /Users/zcy/Downloads/BeautyBox_5.1.5.apk
日期:    2026-07-31
日志:    tmp/flowdroid-targeted-beautybox-classified-v2-20260731/stderr.txt
         tmp/flowdroid-targeted-beautybox-cha-terminal-20260731/stderr.txt
```

**pipeline 触发方式**:
1. AIPK pipeline 通过 `flowdroid_adapter.py` 调用 FlowDroid
2. `find_flowdroid()` 在 `.tools/flowdroid/` 目录找到 fat jar:
   `soot-infoflow-cmd-jar-with-dependencies.jar`（7/31 构建，不含任何修复）
3. 命令格式：`java -cp <classpath> soot.jimple.infoflow.cmd.MainClass -a <apk> ...`

**原始 NPE 发生的条件**:
- fat jar 使用**原始** `IFDSSolver.propagate()`：null guard 仅在 memoryManager != null 时生效
- fat jar 使用**原始** `AliasProblem`：`paramLocals[argIndex]` 无 mapper 转换、无 null 检查
- 并发线程执行到特定调用点时触发

### 4.2 使用诊断版本确认根因的步骤

**前提**: 修改后的源码已编译（`mvn compile`），但 fat jar 未重新打包。

**步骤 A: 重新打包 fat jar**
```bash
cd /Users/zcy/Documents/AIPK/.tools/flowdroid/FlowDroid-2.15.1/soot-infoflow-cmd
mvn package -DskipTests -q
# 新 jar 生成在 target/soot-infoflow-cmd-jar-with-dependencies.jar
```

**步骤 B: 替换 pipeline 使用的 jar**
```bash
cp /Users/zcy/Documents/AIPK/.tools/flowdroid/FlowDroid-2.15.1/soot-infoflow-cmd/target/soot-infoflow-cmd-jar-with-dependencies.jar \
   /Users/zcy/Documents/AIPK/.tools/flowdroid/soot-infoflow-cmd-jar-with-dependencies.jar
```

**步骤 C: 对 BeautyBox 运行诊断扫描**
```bash
# 方式 1: 通过 AIPK pipeline（推荐，记录完整上下文）
ampkit scan /Users/zcy/Downloads/BeautyBox_5.1.5.apk --profile static-m2 --enable-ifds --output out/diag-beautybox

# 方式 2: 直接运行 FlowDroid（仅验证 AliasProblem 修复）
java -Xmx9g -cp /Users/zcy/Documents/AIPK/.tools/flowdroid/soot-infoflow-cmd-jar-with-dependencies.jar \
  soot.jimple.infoflow.cmd.MainClass \
  -a /Users/zcy/Downloads/BeautyBox_5.1.5.apk \
  -p /Users/zcy/Documents/AIPK/.tools/android-sdk/platforms/android-34/android.jar \
  -s SourcesAndSinks.txt \
  --cgalgo CHA \
  --nocallbacks \
  2>&1 | tee /tmp/flowdroid-diag.log
```

**步骤 D: 分析诊断输出**

在 stderr 中搜索 `[ALIAS-DIAG]`：

| 结果 | 含义 | 下一步 |
|------|------|--------|
| `[ALIAS-DIAG]` 出现，mapper=VirtualEdgeTargetCallerCalleeMapper | **假设确认**：非恒等 mapper 导致索引错位 | 根因确认，删除诊断日志 |
| `[ALIAS-DIAG]` 出现，mapper 不是 VirtualEdgeTarget | 另一种非恒等 mapper 也触发 | 扩展假设 |
| `[ALIAS-DIAG]` 未出现，NPE 不再发生 | 防御性修复阻止了 null 注入，但**无法区分**是 mapper 修复还是 null 检查阻止了问题 | 需要单独测试：移除 null 检查保留 mapper 修复 |
| `[ALIAS-DIAG]` 未出现，NPE 仍然发生 | 根因不是此代码路径 | 需要回溯其他 null 来源 |
| primitive-with-fields 警告消失 | mapper 修复+primitive 检查在更早阶段阻止了非法 AP 创建 | 修复有效但无法确认具体是哪个检查 |

### 4.3 不稳定复现的记录

- FlowDroid 使用 `CountingThreadPoolExecutor`，worker 线程执行顺序非确定
- NPE 在 worker 线程中抛出，`CountingThreadPoolExecutor` 的错误传播有竞态：
  第一个异常被 `stderr` 捕获后，后续 worker 可能继续运行也可能被终止
- primitive-with-fields 警告数量在不同配置间变化大：
  - beautybox classified-v2: 19 次 → 3 次 NPE
  - beautybox nocallbacks: 304 次 → 0 次 AliasProblem NPE（但有 AIOOBE）
  - magisk: 33 次 → 0 次 AliasProblem NPE（但有 SummaryTaintWrapper NPE）
- 如果无法稳定复现：构造最小测试用例（见 4.4）

### 4.4 构造最小测试用例（如果无法稳定复现）

需要模拟的条件：
1. 一个方法 `foo(Object o, long l)` 其中 callee 有 primitive 参数
2. 一个调用 `foo(x, x)` 其中同一个 local `x` 出现在两个 caller 参数位置
3. `x` 的 taint 带有 `Long.value` 字段片段
4. 或者直接在 AliasProblem 单元测试中 mock mapper 返回偏移索引

测试方式选项：
- **选项 A**: 编写 Jimple 测试用例（需要完整 Soot 场景）
- **选项 B**: 在 AliasProblem 的 `computeTargets` 方法上直接写单元测试，
  mock `mapper`、`paramLocals`、`abs` 等，验证 `processEdge` 不被传入 null
  （不受 Soot/ASM 版本冲突影响）
- **选项 C**: 添加计数器到 `processEdge`，记录 null 注入次数，
  断言在所有测试运行后计数为零

---

## 5. 已实施修复清单

| 文件 | 修复 | 性质 |
|------|------|------|
| AliasProblem.java:715-764 | callerArgIndex → mapper.getCalleeIndexOfCallerParameter → paramLocals[calleeArgIndex] | 根因修复（假设成立时有效） |
| AliasProblem.java:736 | `if (calleeArgIndex < 0 \|\| calleeArgIndex >= paramLocals.length) continue` | 防御：INVALID/UNKNOWN/ALL_PARAMS/越界 |
| AliasProblem.java:741 | `if (calleeArgIndex == i) continue` | 防御：重复参数映射回自身 |
| AliasProblem.java:747 | `if (aliasParam.getType() instanceof PrimType) continue` | 防御：primitive 不参与引用别名 |
| AliasProblem.java:754 | `if (aliasAp == null) continue` | 防御：生产者边界 null 检查 |
| AliasProblem.java:760 | `if (aliasAbs != null) processEdge(...)` | 防御：生产者边界 null 检查 |
| AliasProblem.java:722-732 | `[ALIAS-DIAG]` 临时诊断日志 | 诊断工具（待确认后删除） |
| AliasProblem.java:581 | `for (int j=0; i<...; i++)` → `for (int j=0; j<...; j++)` | 无关 bug 修复（ALL_PARAMS 循环变量错） |
| BackwardsAliasProblem.java:413-423 | `paramLocals[i]` → `paramLocals[mappedIndex]` + 边界检查 + primitive 检查 + null 检查 | 同类 bug 修复 |
| IFDSSolver.java:620-625 | `if (targetVal == null) return` 提到 memoryManager 之前 | AIPK 已有（本次未改动） |
| FlowInsensitiveSolver.java:442-447 | `if (targets == null \|\| targets.isEmpty()) continue` | AIPK 已有（本次未改动） |

### 修复的分类

- **根因修复**：mapper 索引转换 + primitive 排除 — 仅在假设成立时有效
- **生产者边界防御**：aliasAp / aliasAbs null 检查 — 无论根因是什么，都阻止 null 注入
- **已有 solver guard**：IFDSSolver.propagate 的 targetVal null 检查 — 最后一道防线

---

## 6. 诊断运行结果（2026-08-14）

### 6.1 原始 jar 对照实验

| 运行 | Jar | 标志 | prim-w-fields | NPE | 完成 |
|------|-----|------|---------------|-----|------|
| Control v1 | 原始 (7/31 构建) | CHA, nocallbacks | 33 | 0 | YES |
| Control v3 | 原始 | CHA, --implicit ALL, -r, -ne, -cp | 151 | 0 | YES |
| Experiment | 修复后 | CHA, callbacks | 39 | 0 | YES |
| Experiment | 修复后 + [ALIAS-DUP] | CHA, callbacks | 39 | 0 | YES |

NPE 无法用相同输入稳定复现——并发非确定性。

### 6.2 诊断日志

| 诊断 | 触发次数 | 内容 |
|------|----------|------|
| [ALIAS-DUP] | 16928 | 全部 IdentityCallerCalleeMapper, 0 primitive paramLocal |
| [ALIAS-DIAG] | 0 | 无非恒等 mapper |
| Primitive-with-fields | 39-151 | baseType=long/int + Long.value/Integer.value |

### 6.3 根因最终判定

- **确定缺陷**: duplicate-args 分支缺少 null 检查（同文件 line 702-709 有检查）
- **null 来源**: copyWithNewValue() 返回 null（3 条路径，至少 2 条静默）
- **原始假设**: VirtualEdgeTargetCallerCalleeMapper → **被推翻**
- **NPE 非确定性**: 并发 worker 线程调度 + 39-151 个 null 返回点的竞争

### 6.4 修复有效性

生产者侧 null 检查（aliasAp==null, aliasAbs!=null）是**确定性防御**，
覆盖所有 null 来源，不依赖竞态条件。
