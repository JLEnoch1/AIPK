package net.bytedance.security.app.util

import net.bytedance.security.app.Log

/**
 * Placeholder signature returned when newFunctionSignature() encounters
 * a malformed Jimple method signature.  Instead of calling System.exit(),
 * the parser returns this placeholder so the analysis can skip the
 * unparseable method and continue processing other methods.
 *
 * The placeholder uses a well-known class name that will never match
 * any real method in the APK, ensuring downstream taint analysis
 * safely ignores it.
 */
object PlaceholderSignature {
    const val CLASS_NAME = "net.bytedance.security.app.patch.UNPARSEABLE"
    const val RETURN_TYPE = "void"
    const val FUNCTION_NAME = "unparseableSignature"
    const val DISPLAY = "<${CLASS_NAME}: ${RETURN_TYPE} ${FUNCTION_NAME}()>"
}

/**
 * Wraps a parsing error in newFunctionSignature() with context about
 * the malformed signature and the state at which parsing failed.
 */
class SignatureParseError(
    val malformedSignature: String,
    val parseState: String,
    message: String
) : RuntimeException(message)
