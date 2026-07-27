package freemarker.core;

import com.xiaomi.mipush.sdk.Constants;
import defpackage.bj4;
import defpackage.fj4;
import defpackage.jt3;
import defpackage.kt3;
import defpackage.ou3;
import defpackage.vj4;
import defpackage.zi4;
import freemarker.template.TemplateException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class UnexpectedTypeException extends TemplateException {
    public UnexpectedTypeException(Environment environment, String str) {
        super(str, environment);
    }

    private static j8 newDescriptionBuilder(f5 f5Var, String str, freemarker.template.l lVar, String str2, Class[] clsArr, Environment environment) throws InvalidReferenceException {
        Object[] objArrExplainTypeError;
        if (lVar == null) {
            throw InvalidReferenceException.getInstance(f5Var, environment);
        }
        j8 j8VarE = new j8(unexpectedTypeErrorDescription(str2, f5Var, str, lVar)).b(f5Var).e(true);
        if ((lVar instanceof vj4) && (objArrExplainTypeError = ((vj4) lVar).explainTypeError(clsArr)) != null) {
            j8VarE.i(objArrExplainTypeError);
        }
        if ((lVar instanceof jt3) && (Arrays.asList(clsArr).contains(ou3.class) || Arrays.asList(clsArr).contains(kt3.class))) {
            j8VarE.h("As the problematic value contains a collection of items, you could convert it to a sequence like someValue?sequence. Be sure though that you won't have a large number of items, as all will be held in memory the same time.");
        }
        return j8VarE;
    }

    private static Object[] unexpectedTypeErrorDescription(String str, f5 f5Var, String str2, freemarker.template.l lVar) {
        Object[] objArr = new Object[7];
        objArr[0] = "Expected ";
        objArr[1] = new zi4(str);
        objArr[2] = ", but ";
        objArr[3] = str2 == null ? f5Var != null ? "this" : "the expression" : new Object[]{"assignment target variable ", new fj4(str2)};
        objArr[4] = " has evaluated to ";
        objArr[5] = new zi4(new bj4(lVar));
        objArr[6] = f5Var != null ? Constants.COLON_SEPARATOR : ".";
        return objArr;
    }

    UnexpectedTypeException(Environment environment, j8 j8Var) {
        super(null, environment, null, j8Var);
    }

    UnexpectedTypeException(f5 f5Var, freemarker.template.l lVar, String str, Class[] clsArr, Environment environment) throws InvalidReferenceException {
        super(null, environment, f5Var, newDescriptionBuilder(f5Var, null, lVar, str, clsArr, environment));
    }

    UnexpectedTypeException(f5 f5Var, freemarker.template.l lVar, String str, Class[] clsArr, String str2, Environment environment) throws InvalidReferenceException {
        super(null, environment, f5Var, newDescriptionBuilder(f5Var, null, lVar, str, clsArr, environment).h(str2));
    }

    UnexpectedTypeException(f5 f5Var, freemarker.template.l lVar, String str, Class[] clsArr, Object[] objArr, Environment environment) throws InvalidReferenceException {
        super(null, environment, f5Var, newDescriptionBuilder(f5Var, null, lVar, str, clsArr, environment).j(objArr));
    }

    UnexpectedTypeException(String str, freemarker.template.l lVar, String str2, Class[] clsArr, Object[] objArr, Environment environment) throws InvalidReferenceException {
        super(null, environment, null, newDescriptionBuilder(null, str, lVar, str2, clsArr, environment).j(objArr));
    }
}
