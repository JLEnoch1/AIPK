/*
 * AppShark Patch 1: ExitTrap — 抛 SignatureParseError 而非 exitProcess()
 *
 * 目标文件: src/main/kotlin/net/bytedance/security/app/util/helper.kt
 *
 * 修改内容:
 *   - 将 newFunctionSignature() 中所有 exitProcess(-2/-7/-8/-9/-10) 替换为
 *     throw SignatureParseError()，从源头消除 System.exit() 调用
 *   - 将 Log.logFatal() 中 exitProcess(-11) 替换为抛出异常
 *   - 将 TaskQueue.kt 中 oomHandler 的 exitProcess(37/38) 替换为抛出异常
 *
 * 效果:
 *   - AppShark 不再因格式异常 Jimple 签名而终止 JVM 进程
 *   - ExitTrap SecurityManager 仍作为兜底，但源码层不再调用 System.exit()
 *   - 与 ExitTrap SecurityManager 不冲突：SecurityManager 拦截的是 JVM 层面的
 *     System.exit()，源码补丁从源头消除调用
 *
 * 用法: 将此文件内容替换 helper.kt 对应函数
 */

// ─── helper.kt: newFunctionSignature() 修改后的版本 ───

/*
 * 原始代码:
 *   ':' -> if (state != MethodSignatureParseState.Class) {
 *       exitProcess(-2)
 *   }
 *   ' ' -> { ... else -> exitProcess(-7) }
 *   ',' -> { ... else -> exitProcess(-8) }
 *   '(' -> { ... else -> exitProcess(-9) }
 *   ')' -> { ... else -> exitProcess(-10) }
 *
 * 修改后:
 *   所有 exitProcess() 替换为 throw SignatureParseError()
 */

fun newFunctionSignature(methodSig: String): FunctionSignature {
    if (!(methodSig.startsWith("<") && methodSig.endsWith(">") && methodSig.contains(": "))) {
        Log.logErr("Format Error in newFunctionSignature: $methodSig")
        throw SignatureParseError(methodSig, "format_check", "Format Error: $methodSig")
    }
    var s = ""
    val fd = FunctionSignature("", "", "", ArrayList())
    var state = MethodSignatureParseState.Class
    for (i in 1 until methodSig.length - 1) {
        try {
            when (val c = methodSig[i]) {
                ':' -> if (state != MethodSignatureParseState.Class) {
                    throw SignatureParseError(methodSig, state.name, "Unexpected colon at pos $i in state $state: $methodSig")
                } else {
                    // state = ParseState.Space
                }

                ' ' -> {
                    when (state) {
                        MethodSignatureParseState.Class -> {
                            fd.className = s
                            state = MethodSignatureParseState.ReturnType
                            s = ""
                        }

                        MethodSignatureParseState.ReturnType -> {
                            fd.returnType = s
                            s = ""
                            state = MethodSignatureParseState.FunctionName
                        }

                        else -> throw SignatureParseError(methodSig, state.name, "Unexpected space at pos $i in state $state: $methodSig")
                    }
                }

                ',' -> {
                    when (state) {
                        MethodSignatureParseState.Argument -> {
                            fd.args.add(s)
                            s = ""
                        }

                        else -> throw SignatureParseError(methodSig, state.name, "Unexpected comma at pos $i in state $state: $methodSig")
                    }
                }

                '(' -> {
                    when (state) {
                        MethodSignatureParseState.FunctionName -> {
                            fd.functionName = s
                            s = ""
                            state = MethodSignatureParseState.Argument
                        }

                        else -> throw SignatureParseError(methodSig, state.name, "Unexpected open paren at pos $i in state $state: $methodSig")
                    }
                }

                ')' -> {
                    when (state) {
                        MethodSignatureParseState.Argument -> {
                            fd.args.add(s)
                            s = ""
                        }

                        else -> throw SignatureParseError(methodSig, state.name, "Unexpected close paren at pos $i in state $state: $methodSig")
                    }
                }

                else -> s += c
            }
        } catch (e: SignatureParseError) {
            // Re-throw with context
            throw e
        }
    }

    return fd
}

// ─── Log.kt: logFatal() 修改后的版本 ───

/*
 * 原始代码:
 *   fun logFatal(str: String) {
 *       logErr(str)
 *       flushAndClose()
 *       exitProcess(-11)
 *   }
 *
 * 修改后:
 *   抛出 RuntimeException 而非 exitProcess(-11)
 *   保留 flushAndClose() 以确保日志写入
 */

// In Log object:
// fun logFatal(str: String) {
//     logErr(str)
//     flushAndClose()
//     throw RuntimeException("AppShark logFatal: $str")
// }

// ─── TaskQueue.kt: oomHandler 修改后的版本 ───

/*
 * 原始代码:
 *   val oomHandler = CoroutineExceptionHandler { ctx, exception ->
 *       if (exception is OutOfMemoryError) {
 *           Log.logErr("${coroutineName} CoroutineException because of oom")
 *           exitProcess(37)
 *       }
 *       if (exception is StackOverflowError) {
 *           Log.logErr("${coroutineName} CoroutineException because of oom")
 *           exitProcess(38)
 *       }
 *       throw exception
 *   }
 *
 * 修改后:
 *   OOM 和 StackOverflow 不再 exitProcess，而是记录错误并让协程失败
 *   上层分析循环（补丁 3）会捕获这些错误
 */

// val oomHandler = CoroutineExceptionHandler { ctx, exception ->
//     val coroutineName = ctx[CoroutineName]?.name
//     if (exception is OutOfMemoryError) {
//         Log.logErr("$coroutineName CoroutineException because of oom")
//         // 不再 exitProcess(37)，让协程失败但其他任务继续
//         return@CoroutineExceptionHandler
//     }
//     if (exception is StackOverflowError) {
//         Log.logErr("$coroutineName CoroutineException because of stack overflow")
//         // 不再 exitProcess(38)，让协程失败但其他任务继续
//         return@CoroutineExceptionHandler
//     }
//     throw exception
// }
