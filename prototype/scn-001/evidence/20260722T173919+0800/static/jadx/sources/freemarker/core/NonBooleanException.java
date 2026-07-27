package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
public class NonBooleanException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {freemarker.template.j.class};

    public NonBooleanException(Environment environment) {
        super(environment, "Expecting boolean value here");
    }

    public NonBooleanException(String str, Environment environment) {
        super(environment, str);
    }

    NonBooleanException(Environment environment, j8 j8Var) {
        super(environment, j8Var);
    }

    NonBooleanException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "boolean", EXPECTED_TYPES, environment);
    }

    NonBooleanException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "boolean", EXPECTED_TYPES, str, environment);
    }

    NonBooleanException(f5 f5Var, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "boolean", EXPECTED_TYPES, strArr, environment);
    }
}
