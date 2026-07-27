package freemarker.core;

import defpackage.hu3;

/* JADX INFO: loaded from: classes5.dex */
public class NonNodeException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {hu3.class};

    public NonNodeException(Environment environment) {
        super(environment, "Expecting node value here");
    }

    public NonNodeException(String str, Environment environment) {
        super(environment, str);
    }

    NonNodeException(Environment environment, j8 j8Var) {
        super(environment, j8Var);
    }

    NonNodeException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "node", EXPECTED_TYPES, environment);
    }

    NonNodeException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "node", EXPECTED_TYPES, str, environment);
    }

    NonNodeException(f5 f5Var, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "node", EXPECTED_TYPES, strArr, environment);
    }
}
