package freemarker.core;

import freemarker.core.Environment;

/* JADX INFO: loaded from: classes5.dex */
class NonNamespaceException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {Environment.Namespace.class};

    public NonNamespaceException(Environment environment) {
        super(environment, "Expecting namespace value here");
    }

    public NonNamespaceException(String str, Environment environment) {
        super(environment, str);
    }

    NonNamespaceException(Environment environment, j8 j8Var) {
        super(environment, j8Var);
    }

    NonNamespaceException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "namespace", EXPECTED_TYPES, environment);
    }

    NonNamespaceException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "namespace", EXPECTED_TYPES, str, environment);
    }

    NonNamespaceException(f5 f5Var, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "namespace", EXPECTED_TYPES, strArr, environment);
    }
}
