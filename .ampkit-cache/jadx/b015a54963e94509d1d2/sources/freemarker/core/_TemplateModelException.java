package freemarker.core;

import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;

/* JADX INFO: loaded from: classes5.dex */
public class _TemplateModelException extends TemplateModelException {
    public _TemplateModelException(String str) {
        super(str);
    }

    static Object[] modelHasStoredNullDescription(Class cls, freemarker.template.l lVar) {
        Object[] objArr = new Object[5];
        objArr[0] = "The FreeMarker value exists, but has nothing inside it; the TemplateModel object (class: ";
        objArr[1] = lVar.getClass().getName();
        objArr[2] = ") has returned a null";
        objArr[3] = cls != null ? new Object[]{" instead of a ", ClassUtil.g(cls)} : "";
        objArr[4] = ". This is possibly a bug in the non-FreeMarker code that builds the data-model.";
        return objArr;
    }

    public _TemplateModelException(Throwable th, String str) {
        this(th, (Environment) null, str);
    }

    public _TemplateModelException(Environment environment, String str) {
        this((Throwable) null, environment, str);
    }

    public _TemplateModelException(Throwable th, Environment environment) {
        this(th, environment, (String) null);
    }

    public _TemplateModelException(Throwable th) {
        this(th, (Environment) null, (String) null);
    }

    public _TemplateModelException(Throwable th, Environment environment, String str) {
        super(th, environment, str, true);
    }

    public _TemplateModelException(j8 j8Var) {
        this((Environment) null, j8Var);
    }

    public _TemplateModelException(Environment environment, j8 j8Var) {
        this((Throwable) null, environment, j8Var);
    }

    public _TemplateModelException(Throwable th, Environment environment, j8 j8Var) {
        super(th, environment, j8Var, true);
    }

    public _TemplateModelException(Object... objArr) {
        this((Environment) null, objArr);
    }

    public _TemplateModelException(Environment environment, Object... objArr) {
        this((Throwable) null, environment, objArr);
    }

    public _TemplateModelException(Throwable th, Object... objArr) {
        this(th, (Environment) null, objArr);
    }

    public _TemplateModelException(Throwable th, Environment environment, Object... objArr) {
        super(th, environment, new j8(objArr), true);
    }

    public _TemplateModelException(f5 f5Var, Object... objArr) {
        this(f5Var, (Environment) null, objArr);
    }

    public _TemplateModelException(f5 f5Var, Environment environment, Object... objArr) {
        this(f5Var, (Throwable) null, environment, objArr);
    }

    public _TemplateModelException(f5 f5Var, Throwable th, Environment environment, Object... objArr) {
        super(th, environment, new j8(objArr).b(f5Var), true);
    }

    public _TemplateModelException(f5 f5Var, String str) {
        this(f5Var, (Environment) null, str);
    }

    public _TemplateModelException(f5 f5Var, Environment environment, String str) {
        this(f5Var, (Throwable) null, environment, str);
    }

    public _TemplateModelException(f5 f5Var, Throwable th, Environment environment, String str) {
        super(th, environment, new j8(str).b(f5Var), true);
    }
}
