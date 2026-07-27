package freemarker.core;

import defpackage.fj4;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
public class InvalidReferenceException extends TemplateException {
    static final InvalidReferenceException FAST_INSTANCE;
    private static final Object[] TIP;
    private static final String TIP_JSP_TAGLIBS = "The \"JspTaglibs\" variable isn't a core FreeMarker feature; it's only available when templates are invoked through freemarker.ext.servlet.FreemarkerServlet (or other custom FreeMarker-JSP integration solution).";
    private static final String TIP_LAST_STEP_DOT = "It's the step after the last dot that caused this error, not those before it.";
    private static final String TIP_LAST_STEP_SQUARE_BRACKET = "It's the final [] step that caused this error, not those before it.";
    private static final Object[] TIP_MISSING_ASSIGNMENT_TARGET;
    private static final String TIP_NO_DOLLAR = "Variable references must not start with \"$\", unless the \"$\" is really part of the variable name.";

    static {
        Environment environmentF2 = Environment.f2();
        try {
            Environment.K3(null);
            FAST_INSTANCE = new InvalidReferenceException("Invalid reference. Details are unavilable, as this should have been handled by an FTL construct. If it wasn't, that's problably a bug in FreeMarker.", null);
            Environment.K3(environmentF2);
            TIP = new Object[]{"If the failing expression is known to legally refer to something that's sometimes null or missing, either specify a default value like myOptionalVar!myDefault, or use ", "<#if myOptionalVar??>", "when-present", "<#else>", "when-missing", "</#if>", ". (These only cover the last step of the expression; to cover the whole expression, use parenthesis: (myOptionalVar.foo)!myDefault, (myOptionalVar.foo)??"};
            TIP_MISSING_ASSIGNMENT_TARGET = new Object[]{"If the target variable is known to be legally null or missing sometimes, instead of something like ", "<#assign x += 1>", ", you could write ", "<#if x??>", "<#assign x += 1>", "</#if>", " or ", "<#assign x = (x!0) + 1>"};
        } catch (Throwable th) {
            Environment.K3(environmentF2);
            throw th;
        }
    }

    public InvalidReferenceException(Environment environment) {
        super("Invalid reference: The expression has evaluated to null or refers to something that doesn't exist.", environment);
    }

    private static boolean endsWithDollarVariable(f5 f5Var) {
        return ((f5Var instanceof s5) && ((s5) f5Var).d0().startsWith("$")) || ((f5Var instanceof z4) && ((z4) f5Var).d0().startsWith("$"));
    }

    static InvalidReferenceException getInstance(f5 f5Var, Environment environment) {
        if (environment != null && environment.q2()) {
            return FAST_INSTANCE;
        }
        if (f5Var == null) {
            return new InvalidReferenceException(environment);
        }
        j8 j8VarB = new j8("The following has evaluated to null or missing:").b(f5Var);
        if (endsWithDollarVariable(f5Var)) {
            j8VarB.j(TIP_NO_DOLLAR, TIP);
        } else if (f5Var instanceof z4) {
            String strD0 = ((z4) f5Var).d0();
            String str = "size".equals(strD0) ? "To query the size of a collection or map use ?size, like myList?size" : "length".equals(strD0) ? "To query the length of a string use ?length, like myString?size" : null;
            j8VarB.j(str == null ? new Object[]{TIP_LAST_STEP_DOT, TIP} : new Object[]{TIP_LAST_STEP_DOT, str, TIP});
        } else if (f5Var instanceof a5) {
            j8VarB.j(TIP_LAST_STEP_SQUARE_BRACKET, TIP);
        } else if ((f5Var instanceof s5) && ((s5) f5Var).d0().equals("JspTaglibs")) {
            j8VarB.j(TIP_JSP_TAGLIBS, TIP);
        } else {
            j8VarB.i(TIP);
        }
        return new InvalidReferenceException(j8VarB, environment, f5Var);
    }

    public InvalidReferenceException(String str, Environment environment) {
        super(str, environment);
    }

    InvalidReferenceException(j8 j8Var, Environment environment, f5 f5Var) {
        super(null, environment, f5Var, j8Var);
    }

    static InvalidReferenceException getInstance(int i, String str, String str2, Environment environment) {
        if (environment != null && environment.q2()) {
            return FAST_INSTANCE;
        }
        j8 j8Var = new j8("The target variable of the assignment, ", new fj4(str), ", was null or missing in the " + e.r0(i) + ", and the \"", str2, "\" operator must get its value from there before assigning to it.");
        if (str.startsWith("$")) {
            j8Var.j(TIP_NO_DOLLAR, TIP_MISSING_ASSIGNMENT_TARGET);
        } else {
            j8Var.i(TIP_MISSING_ASSIGNMENT_TARGET);
        }
        return new InvalidReferenceException(j8Var, environment, null);
    }
}
