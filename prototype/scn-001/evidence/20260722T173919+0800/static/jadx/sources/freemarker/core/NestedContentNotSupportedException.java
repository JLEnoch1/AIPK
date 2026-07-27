package freemarker.core;

import defpackage.iq3;
import defpackage.qt3;
import freemarker.core.Environment;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class NestedContentNotSupportedException extends TemplateException {
    private NestedContentNotSupportedException(Environment environment) {
        this(null, null, environment);
    }

    public static void check(qt3 qt3Var) throws NestedContentNotSupportedException {
        if (qt3Var == null) {
            return;
        }
        if (qt3Var instanceof Environment.g) {
            w7[] w7VarArrA = ((Environment.g) qt3Var).a();
            if (w7VarArrA == null || w7VarArrA.length == 0) {
                return;
            } else {
                w7 w7Var = w7VarArrA[0];
            }
        }
        throw new NestedContentNotSupportedException(Environment.f2());
    }

    private NestedContentNotSupportedException(Exception exc, Environment environment) {
        this(null, exc, environment);
    }

    private NestedContentNotSupportedException(String str, Environment environment) {
        this(str, null, environment);
    }

    private NestedContentNotSupportedException(String str, Exception exc, Environment environment) {
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("Nested content (body) not supported.");
        if (str != null) {
            str2 = " " + iq3.G(str);
        } else {
            str2 = "";
        }
        sb.append(str2);
        super(sb.toString(), exc, environment);
    }
}
