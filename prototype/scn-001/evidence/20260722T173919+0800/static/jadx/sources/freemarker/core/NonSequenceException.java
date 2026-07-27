package freemarker.core;

import defpackage.ou3;
import defpackage.oy;

/* JADX INFO: loaded from: classes5.dex */
public class NonSequenceException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {ou3.class};

    public NonSequenceException(Environment environment) {
        super(environment, "Expecting sequence value here");
    }

    public NonSequenceException(String str, Environment environment) {
        super(environment, str);
    }

    NonSequenceException(Environment environment, j8 j8Var) {
        super(environment, j8Var);
    }

    NonSequenceException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        this(f5Var, lVar, oy.f25080a, environment);
    }

    NonSequenceException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        this(f5Var, lVar, new Object[]{str}, environment);
    }

    NonSequenceException(f5 f5Var, freemarker.template.l lVar, Object[] objArr, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "sequence", EXPECTED_TYPES, objArr, environment);
    }
}
