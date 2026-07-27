package freemarker.core;

import defpackage.au3;

/* JADX INFO: loaded from: classes5.dex */
public class NonMethodException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {au3.class};
    private static final Class[] EXPECTED_TYPES_WITH_FUNCTION = {au3.class, s6.class};

    public NonMethodException(Environment environment) {
        super(environment, "Expecting method value here");
    }

    public NonMethodException(String str, Environment environment) {
        super(environment, str);
    }

    NonMethodException(Environment environment, j8 j8Var) {
        super(environment, j8Var);
    }

    NonMethodException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "method", EXPECTED_TYPES, environment);
    }

    NonMethodException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "method", EXPECTED_TYPES, str, environment);
    }

    NonMethodException(f5 f5Var, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        this(f5Var, lVar, false, false, strArr, environment);
    }

    NonMethodException(f5 f5Var, freemarker.template.l lVar, boolean z, boolean z2, String[] strArr, Environment environment) throws InvalidReferenceException {
        StringBuilder sb = new StringBuilder();
        sb.append("method");
        sb.append(z ? " or function" : "");
        sb.append(z2 ? " or lambda expression" : "");
        super(f5Var, lVar, sb.toString(), z ? EXPECTED_TYPES_WITH_FUNCTION : EXPECTED_TYPES, strArr, environment);
    }
}
