# AppShark Patches — 混淆 APK 污点分析恢复

**Created**: 2026-07-29
**AppShark Commit**: 60ab8911eabd6b93c0967dbcf634468d274402b0
**DEC Reference**: DEC-018
**Status**: Patch 1-3 已集成并重建 JAR（2026-07-30）

## 问题

AppShark 遇到格式异常 Jimple 签名时调用 `System.exit(-2/-7/-8/-9/-10)`，导致：
1. JVM 进程终止（exit code 249）
2. 即使 ExitTrap SecurityManager 拦截了 System.exit()，协程仍被取消
3. 3 个 taint-path 场景全部退化为 heuristic-only

## 补丁概览

| # | 补丁文件 | 目标文件 | 修改内容 | 状态 |
|---|---------|---------|---------|------|
| 1 | `01-ExitTrap.patch.kt` | `util/helper.kt` + `Log.kt` + `TaskQueue.kt` | 将 `exitProcess()` 替换为 `throw SignatureParseError` | ✅ 已集成（源码级 + SecurityManager 兜底） |
| 2 | `02-newFunctionSignature.patch.kt` | `util/helper.kt` | try-catch 容错返回 placeholder，跳过不可解析签名 | ✅ 已集成并重建 JAR（2026-07-30） |
| 3 | `03-AnalysisLoop.patch.kt` | `SliceAnalyzeWrapper.kt` + `AnalyzeStepByStep.kt` + `TaskQueue.kt` | per-method 错误隔离，单个方法失败不取消整个分析 | ✅ 已集成并重建 JAR（2026-07-30） |

### 补丁 1 当前实现方式

Patch 1 通过 **ExitTrap SecurityManager**（JVM 级拦截）实现，而非源码修改：
- `ExitTrapSecurityManager.java` 拦截 `System.exit(-2/-7/-8/-9/-10)`，转换为 `ExitTrappedException`
- 通过 `-Djava.security.manager` + `-classpath` 注入，无需修改 AppShark JAR
- 已集成到 `pipeline.py` 的 `find_appshark()` 和 `run_appshark()` 中

### 补丁 2-3 实现方式

Patch 2-3 需要修改 AppShark Kotlin 源码并重新编译。已写好的补丁文件在 `appshark-patches/` 目录：
- `PlaceholderSignature.kt` — 不可解析签名时的占位符
- `01-ExitTrap.patch.kt` — 源码级 ExitTrap（替代 SecurityManager 方式）
- `02-newFunctionSignature.patch.kt` — `newFunctionSignatureSafe()` 容错函数
- `03-AnalysisLoop.patch.kt` — per-method/per-rule 错误隔离

## 应用顺序

**必须按 1→2→3 顺序应用**，因为补丁 2 依赖补丁 1 定义的 `SignatureParseError` 类。

### 应用方法

```bash
# 1. 克隆 AppShark 源码
git clone https://github.com/bytedance/AppShark.git
cd AppShark
git checkout 60ab8911eabd6b93c0967dbcf634468d274402b0

# 2. 应用补丁（参考 /tmp/appshark-patched/ 中的已修改文件）
#    - helper.kt: exitProcess → SignatureParseError, 新增 newFunctionSignatureSafe()
#    - Log.kt: logFatal → throw RuntimeException
#    - TaskQueue.kt: oomHandler → 不再 exitProcess
#    - SliceAnalyzeWrapper.kt: per-method try-catch
#    - AnalyzeStepByStep.kt: per-rule try-catch

# 3. 重新构建
./gradlew shadowJar

# 4. 替换 JAR
cp build/libs/AppShark-*-all.jar .tools/appshark/build/libs/
```

## 设计原则

- **不修改核心分析逻辑**：只改错误处理和容错
- **最小侵入**：每个补丁只修改必要的代码
- **向后兼容**：对正常签名的解析行为不变
- **可观测性**：跳过的签名会记录到日志

## 与 ExitTrap SecurityManager 的关系

ExitTrap SecurityManager (`appshark-exit-trap.jar`) 是 JVM 级别的兜底方案：
- 它拦截 `System.exit()` 调用，将它们转换为异常
- 在源码补丁应用后，它仍然作为安全网保留
- 源码补丁从源头消除 `System.exit()` 调用，SecurityManager 只处理未预期的退出

## 验证结果

### ExitTrap SecurityManager 验证（2026-07-29）

| APK | exit_code | path_count | analyzers | rule_completion_markers | 备注 |
|-----|-----------|------------|-----------|------------------------|------|
| cn.gov.zcy.gpcclient (实测) | 0 | 0 | 3 | true | 分析完成，但 DeepLinkWebView 规则匹配不到混淆类名 |
| com.secret.prettyhezi (实测) | 0 | 0 | 0 | true | analyzers=0，规则模式无法匹配混淆代码 |

**结论**: ExitTrap SecurityManager 有效防止 System.exit(-7)，AppShark 正常退出。
taint path 产出为 0 的根因是混淆代码的类名/方法名不匹配规则模式，而非 System.exit 崩溃。
此问题需 FlowDroid + LLM 引擎补偿（DEC-018, DEC-020）。

### M0 回归验证（2026-07-29）

```
./scripts/verify_static_slice.sh evidence/e2e/vulnerable evidence/e2e/safe
→ status: PASS
→ gate_recall: 1.0 (4/4 paths recalled)
→ guard_pruning: 4/4 verdicts correct
→ one_process_per_apk_batch: PASS
```

**M0 回归全 PASS**，ExitTrap SecurityManager 不影响现有功能。

### Spec-001 完成条件检查

- [x] 三个补丁文件已写好（`appshark-patches/` 目录，含 PlaceholderSignature.kt）
- [x] AppShark 能正常 exit（不再 System.exit(-7)，exit code = 0）
- [x] 对 2 个实测 APK 运行，记录 taint path 产出数量（均为 0）
- [x] 即使产出仍为 0，也标记为完成（FlowDroid + LLM 补偿，DEC-018）
