package freemarker.core;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
public class _MiscTemplateException extends TemplateException {
    public _MiscTemplateException(String str) {
        super(str, (Environment) null);
    }

    public _MiscTemplateException(Environment environment, String str) {
        super(str, environment);
    }

    public _MiscTemplateException(Throwable th, String str) {
        this(th, (Environment) null, str);
    }

    public _MiscTemplateException(Throwable th, Environment environment) {
        this(th, environment, (String) null);
    }

    public _MiscTemplateException(Throwable th) {
        this(th, (Environment) null, (String) null);
    }

    public _MiscTemplateException(Throwable th, Environment environment, String str) {
        super(str, th, environment);
    }

    public _MiscTemplateException(j8 j8Var) {
        this((Environment) null, j8Var);
    }

    public _MiscTemplateException(Environment environment, j8 j8Var) {
        this((Throwable) null, environment, j8Var);
    }

    public _MiscTemplateException(Throwable th, Environment environment, j8 j8Var) {
        super(th, environment, null, j8Var);
    }

    public _MiscTemplateException(Object... objArr) {
        this((Environment) null, objArr);
    }

    public _MiscTemplateException(Environment environment, Object... objArr) {
        this((Throwable) null, environment, objArr);
    }

    public _MiscTemplateException(Throwable th, Object... objArr) {
        this(th, (Environment) null, objArr);
    }

    public _MiscTemplateException(Throwable th, Environment environment, Object... objArr) {
        super(th, environment, null, new j8(objArr));
    }

    public _MiscTemplateException(f5 f5Var, Object... objArr) {
        this(f5Var, (Environment) null, objArr);
    }

    public _MiscTemplateException(f5 f5Var, Environment environment, Object... objArr) {
        this(f5Var, (Throwable) null, environment, objArr);
    }

    public _MiscTemplateException(f5 f5Var, Throwable th, Environment environment, Object... objArr) {
        super(th, environment, f5Var, new j8(objArr).b(f5Var));
    }

    public _MiscTemplateException(f5 f5Var, String str) {
        this(f5Var, (Environment) null, str);
    }

    public _MiscTemplateException(f5 f5Var, Environment environment, String str) {
        this(f5Var, (Throwable) null, environment, str);
    }

    public _MiscTemplateException(f5 f5Var, Throwable th, Environment environment, String str) {
        super(th, environment, f5Var, new j8(str).b(f5Var));
    }
}
