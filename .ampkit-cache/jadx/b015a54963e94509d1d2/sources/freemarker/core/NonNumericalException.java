package freemarker.core;

import defpackage.fj4;
import defpackage.lu3;

/* JADX INFO: loaded from: classes5.dex */
public class NonNumericalException extends UnexpectedTypeException {
    private static final Class[] EXPECTED_TYPES = {lu3.class};

    public NonNumericalException(Environment environment) {
        super(environment, "Expecting numerical value here");
    }

    static NonNumericalException newMalformedNumberException(f5 f5Var, String str, Environment environment) {
        return new NonNumericalException(new j8("Can't convert this string to number: ", new fj4(str)).b(f5Var), environment);
    }

    public NonNumericalException(String str, Environment environment) {
        super(environment, str);
    }

    NonNumericalException(j8 j8Var, Environment environment) {
        super(environment, j8Var);
    }

    NonNumericalException(f5 f5Var, freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "number", EXPECTED_TYPES, environment);
    }

    NonNumericalException(f5 f5Var, freemarker.template.l lVar, String str, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "number", EXPECTED_TYPES, str, environment);
    }

    NonNumericalException(f5 f5Var, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(f5Var, lVar, "number", EXPECTED_TYPES, strArr, environment);
    }

    NonNumericalException(String str, freemarker.template.l lVar, String[] strArr, Environment environment) throws InvalidReferenceException {
        super(str, lVar, "number", EXPECTED_TYPES, strArr, environment);
    }
}
