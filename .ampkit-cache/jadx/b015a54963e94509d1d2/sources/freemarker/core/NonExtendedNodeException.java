package freemarker.core;

import defpackage.iu3;

/* JADX INFO: loaded from: classes5.dex */
public class NonExtendedNodeException extends UnexpectedTypeException {
    private static final Class<?>[] EXPECTED_TYPES = {iu3.class};

    public NonExtendedNodeException(Environment environment) {
        super(environment, "Expecting extended node value here");
    }

    public NonExtendedNodeException(String str, Environment environment) {
        super(environment, str);
    }

    NonExtendedNodeException(Environment environment, j8 j8Var) {
        super(environment, j8Var);
    }

    NonExtendedNodeException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "extended node", EXPECTED_TYPES, environment);
    }

    NonExtendedNodeException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "extended node", EXPECTED_TYPES, str, environment);
    }

    NonExtendedNodeException(f5 f5Var, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "extended node", EXPECTED_TYPES, strArr, environment);
    }
}
