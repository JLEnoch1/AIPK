package freemarker.core;

import defpackage.vt3;

/* JADX INFO: loaded from: classes5.dex */
public class NonExtendedHashException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {vt3.class};

    public NonExtendedHashException(Environment environment) {
        super(environment, "Expecting extended hash value here");
    }

    public NonExtendedHashException(String str, Environment environment) {
        super(environment, str);
    }

    NonExtendedHashException(Environment environment, j8 j8Var) {
        super(environment, j8Var);
    }

    NonExtendedHashException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "extended hash", EXPECTED_TYPES, environment);
    }

    NonExtendedHashException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "extended hash", EXPECTED_TYPES, str, environment);
    }

    NonExtendedHashException(f5 f5Var, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "extended hash", EXPECTED_TYPES, strArr, environment);
    }
}
