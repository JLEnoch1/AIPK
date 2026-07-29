/*
 * AppShark Patch 2: newFunctionSignature — try-catch 容错返回 placeholder
 *
 * 目标文件: src/main/kotlin/net/bytedance/security/app/util/helper.kt
 *           src/main/kotlin/net/bytedance/security/app/AnalyzeStepByStep.kt
 *
 * 修改内容:
 *   - 在 newFunctionSignature() 的所有调用点添加 try-catch
 *   - 解析失败时返回 placeholder FunctionSignature，而非抛出异常导致协程取消
 *   - placeholder 使用特殊类名，确保下游污点分析安全跳过
 *
 * 依赖: 补丁 1 (ExitTrap) — 需要 SignatureParseError 和 PlaceholderSignature
 *
 * 效果:
 *   - 混淆 APK 中不可解析的 Jimple 签名不再导致分析失败
 *   - 不可解析的方法被跳过，其他方法的分析继续正常进行
 *   - placeholder 签名不会匹配任何真实方法，不影响 taint 分析结果
 *
 * 用法: 在所有调用 newFunctionSignature() 的代码中包裹 try-catch
 */

// ─── helper.kt: 修改后的 newFunctionSignature() ───

/**
 * 安全版 newFunctionSignature：解析失败时返回 placeholder 而非抛异常。
 * 供需要容错的调用点使用（如分析循环中处理大量方法签名时）。
 *
 * 对于确实需要严格解析的场景（如规则配置解析），继续使用
 * 原始 newFunctionSignature()，其会抛出 SignatureParseError。
 */
fun newFunctionSignatureSafe(methodSig: String): FunctionSignature {
    return try {
        newFunctionSignature(methodSig)
    } catch (e: SignatureParseError) {
        Log.logWarn("Skipping unparseable method signature: ${e.malformedSignature} (state=${e.parseState})")
        FunctionSignature(
            PlaceholderSignature.CLASS_NAME,
            PlaceholderSignature.RETURN_TYPE,
            PlaceholderSignature.FUNCTION_NAME,
            ArrayList()
        )
    }
}

// ─── 调用点修改说明 ───

/*
 * 在 AppShark 中，newFunctionSignature() 的主要调用点有：
 *
 * 1. MethodFinder.kt — 查找入口方法时解析签名
 *    修改: 使用 newFunctionSignatureSafe() 替代 newFunctionSignature()
 *    效果: 不可解析的入口方法被跳过，其他入口方法正常处理
 *
 * 2. PLUtils.kt — 创建自定义类时解析方法签名
 *    修改: 使用 newFunctionSignatureSafe() 替代 newFunctionSignature()
 *    效果: 不可解析的方法被标记为 placeholder，不参与分析
 *
 * 3. PreAnalyzeContext.kt — 构建调用图时解析签名
 *    修改: 使用 newFunctionSignatureSafe() 替代 newFunctionSignature()
 *    效果: 不可解析的调用关系被跳过
 *
 * 4. TaintFlowRuleProcessor.kt — 处理规则时解析签名
 *    修改: 使用 newFunctionSignatureSafe() 替代 newFunctionSignature()
 *    效果: 规则中不可解析的签名被跳过
 *
 * 注意: 在规则配置解析阶段（Config 加载），应继续使用严格的
 * newFunctionSignature()，因为配置中的签名应该是正确的。
 * 只在运行时分析阶段使用 newFunctionSignatureSafe()。
 */
