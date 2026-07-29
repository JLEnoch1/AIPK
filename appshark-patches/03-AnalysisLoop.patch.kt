/*
 * AppShark Patch 3: AnalysisLoop — per-method 错误隔离
 *
 * 目标文件: src/main/kotlin/net/bytedance/security/app/SliceAnalyzeWrapper.kt
 *           src/main/kotlin/net/bytedance/security/app/util/TaskQueue.kt
 *           src/main/kotlin/net/bytedance/security/app/AnalyzeStepByStep.kt
 *
 * 修改内容:
 *   - SliceAnalyzeWrapper.run() 中为每个 analyzer group 添加 try-catch
 *   - 单个方法分析失败不取消整个 TaskQueue 的其他任务
 *   - AnalyzeStepByStep.parseRules() 中为每个规则处理添加错误隔离
 *   - 记录失败的方法/规则到日志，便于调试
 *
 * 依赖: 补丁 1 (ExitTrap) + 补丁 2 (newFunctionSignature)
 *       需要 SignatureParseError 和 newFunctionSignatureSafe()
 *
 * 效果:
 *   - 单个方法的 taint 分析失败（如 SignatureParseError）不再取消整个协程
 *   - 混淆 APK 中部分方法不可解析时，其他方法的分析继续进行
 *   - 失败的方法被记录到日志，不影响最终 SecurityInfo 产出
 *   - analyzers 数量不再为 0（部分成功的方法仍会产生 taint path）
 *
 * 用法: 替换 SliceAnalyzeWrapper.kt 和 TaskQueue.kt 对应代码
 */

// ─── SliceAnalyzeWrapper.kt: 修改后的 run() ───

/*
 * 原始代码:
 *   suspend fun run() {
 *       ...
 *       val q = TaskQueue<AnalyzersAndDepth>(...) { ad, _ ->
 *           // 无 try-catch: 一个方法失败 → 整个 TaskQueue worker 协程失败
 *           val tsp = TwoStagePointerAnalyze(...)
 *           tsp.doPointerAnalyze()
 *           ...
 *           for (analyzer in ad.analyzers) {
 *               val finder = TaintPathFinder(...)
 *               finder.findPath()
 *           }
 *       }
 *       ...
 *   }
 *
 * 修改后:
 *   每个 analyzer group 包裹在 try-catch 中
 *   单个方法失败不影响其他方法的分析
 */

// 在 SliceAnalyzeWrapper.run() 的 TaskQueue action 中:

suspend fun run() {
    val defaultPointerPropagationRule = DefaultPointerPropagationRule(EngineConfig.PointerPropagationConfig)
    val defaultVariableFlowRule = DefaultVariableFlowRule(EngineConfig.variableFlowConfig)
    val allTask = groupAnalyzers()
    val finishedTask = AtomicInteger(0)
    val failedTask = AtomicInteger(0)
    val analyzeTimeInSeconds =
        getConfig().maxPointerAnalyzeTime * 1000.toLong() / 3 * 2
    val q = TaskQueue<AnalyzersAndDepth>("SliceAnalyzeWrapper", getConfig().getMaxPointerAnalyzeThread()) { ad, _ ->
        // ─── per-method 错误隔离 ───
        // 单个方法/规则的分析失败不取消整个 TaskQueue worker
        try {
            val vfr = if (ad.rule.taintTweak != null) {
                TaintTweakTaintFlowRule(ad.rule.taintTweak, defaultVariableFlowRule)
            } else {
                defaultVariableFlowRule
            }
            val methodAnalyzeMode = if (getConfig().skipAnalyzeNonRelatedMethods) {
                PruneMethodAnalyzeMode.fromTaintAnalyzers(analyzers, ad.depth, ctx)
            } else {
                DefaultMethodAnalyzeMode
            }
            val tsp = TwoStagePointerAnalyze(
                ad.name,
                ad.analyzers.first().entryMethod, AnalyzeContext(PointerFactory()), ad.depth,
                defaultPointerPropagationRule,
                vfr,
                methodAnalyzeMode,
                analyzeTimeInSeconds
            )
            tsp.doPointerAnalyze()
            profiler.entryContext(ad.name, tsp.ctx)
            profiler.startTaintPathCalc(ad.analyzers.first().entryMethod.signature)
            for (analyzer in ad.analyzers) {
                val finder = TaintPathFinder(ctx, tsp.ctx, analyzer.rule, analyzer)
                finder.findPath()
                profiler.stopTaintPathCalc(finder.analyzer.entryMethod.signature)
            }
        } catch (e: SignatureParseError) {
            // 不可解析的方法签名 → 跳过此方法
            failedTask.addAndGet(1)
            Log.logErr("AnalysisLoop: skipping method due to SignatureParseError: ${e.malformedSignature}")
        } catch (e: Exception) {
            // 其他分析错误 → 记录但不取消其他任务
            failedTask.addAndGet(1)
            Log.logErr("AnalysisLoop: method analysis failed for ${ad.name}: ${e.message}")
            // 不重新抛出异常，让其他任务继续
        } catch (e: OutOfMemoryError) {
            // OOM → 记录但不终止进程（OOM handler 不再 exitProcess）
            failedTask.addAndGet(1)
            Log.logErr("AnalysisLoop: OOM during method analysis for ${ad.name}")
        }
        val n = finishedTask.addAndGet(1)
        logInfo("${this.javaClass.simpleName} finished $n/${allTask.size} (failed: ${failedTask.get()})")
    }

    val job = q.runTask()
    for ((_, ads) in allTask) {
        q.addTask(ads)
    }
    q.addTaskFinished()
    job.join()
}

// ─── AnalyzeStepByStep.kt: 修改后的 parseRules() ───

/*
 * 原始代码:
 *   suspend fun parseRules(ctx, rules): List<TaintAnalyzer> {
 *       val jobs = ArrayList<Job>()
 *       val analyzers = ArrayList<TaintAnalyzer>()
 *       for (r in rules.allRules) {
 *           val rp = RuleProcessorFactory.create(ctx, r.mode)
 *           val job = scope.launch(...) {
 *               rp.process(r)
 *               ...
 *               analyzers.addAll(rp.analyzers)
 *           }
 *           jobs.add(job)
 *       }
 *       jobs.joinAll()
 *       ...
 *   }
 *
 * 修改后:
 *   每个规则处理包裹在 try-catch 中
 *   单个规则失败不影响其他规则的分析
 */

// suspend fun parseRules(ctx: PreAnalyzeContext, rules: Rules): List<TaintAnalyzer> {
//     val jobs = ArrayList<Job>()
//     val analyzers = ArrayList<TaintAnalyzer>()
//     val scope = CoroutineScope(Dispatchers.Default)
//     for (r in rules.allRules) {
//         val rp = RuleProcessorFactory.create(ctx, r.mode)
//         val job = scope.launch(CoroutineName("parseRules-${r.name}")) {
//             try {
//                 rp.process(r)
//                 if (rp is TaintFlowRuleProcessor) {
//                     if (analyzers.size > getConfig().ruleMaxAnalyzer) {
//                         logInfo("rule ${r.name} has too many rules: ${analyzers.size}, dropped")
//                         return@launch
//                     }
//                     synchronized(analyzers) {
//                         analyzers.addAll(rp.analyzers)
//                     }
//                 }
//             } catch (e: SignatureParseError) {
//                 logInfo("parseRules: rule ${r.name} failed due to SignatureParseError: ${e.malformedSignature}")
//             } catch (e: Exception) {
//                 logInfo("parseRules: rule ${r.name} failed: ${e.message}")
//             }
//         }
//         jobs.add(job)
//     }
//
//     jobs.joinAll()
//     logInfo("analyzers: ${analyzers.size}")
//     profiler.setAnalyzers(analyzers)
//     ctx.callGraph.clear()
//     return analyzers
// }
