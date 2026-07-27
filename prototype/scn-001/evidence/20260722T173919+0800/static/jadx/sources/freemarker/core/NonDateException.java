package freemarker.core;

import defpackage.pt3;

/* JADX INFO: loaded from: classes5.dex */
public class NonDateException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {pt3.class};

    public NonDateException(Environment environment) {
        super(environment, "Expecting date/time value here");
    }

    public NonDateException(String str, Environment environment) {
        super(environment, str);
    }

    NonDateException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "date/time", EXPECTED_TYPES, environment);
    }

    NonDateException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "date/time", EXPECTED_TYPES, str, environment);
    }

    NonDateException(f5 f5Var, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "date/time", EXPECTED_TYPES, strArr, environment);
    }
}
