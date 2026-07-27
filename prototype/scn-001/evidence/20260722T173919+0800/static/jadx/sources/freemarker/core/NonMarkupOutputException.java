package freemarker.core;

import defpackage.zt3;

/* JADX INFO: loaded from: classes5.dex */
public class NonMarkupOutputException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {zt3.class};

    public NonMarkupOutputException(Environment environment) {
        super(environment, "Expecting markup output value here");
    }

    public NonMarkupOutputException(String str, Environment environment) {
        super(environment, str);
    }

    NonMarkupOutputException(Environment environment, j8 j8Var) {
        super(environment, j8Var);
    }

    NonMarkupOutputException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "markup output", EXPECTED_TYPES, environment);
    }

    NonMarkupOutputException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "markup output", EXPECTED_TYPES, str, environment);
    }

    NonMarkupOutputException(f5 f5Var, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "markup output", EXPECTED_TYPES, strArr, environment);
    }
}
