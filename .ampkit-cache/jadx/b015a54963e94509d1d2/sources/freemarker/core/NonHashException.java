package freemarker.core;

import defpackage.ut3;

/* JADX INFO: loaded from: classes5.dex */
public class NonHashException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {ut3.class};

    public NonHashException(Environment environment) {
        super(environment, "Expecting hash value here");
    }

    public NonHashException(String str, Environment environment) {
        super(environment, str);
    }

    NonHashException(Environment environment, j8 j8Var) {
        super(environment, j8Var);
    }

    NonHashException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "hash", EXPECTED_TYPES, environment);
    }

    NonHashException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "hash", EXPECTED_TYPES, str, environment);
    }

    NonHashException(f5 f5Var, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "hash", EXPECTED_TYPES, strArr, environment);
    }
}
