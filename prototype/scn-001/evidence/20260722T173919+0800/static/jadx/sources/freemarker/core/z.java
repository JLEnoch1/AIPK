package freemarker.core;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
abstract class z extends o {
    z() {
    }

    static String q0(f5 f5Var, Environment environment) throws TemplateException {
        return f5Var.M(environment);
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        return p0(q0(this.g, environment), environment);
    }

    abstract freemarker.template.l p0(String str, Environment environment) throws TemplateException;
}
