package freemarker.core;

import defpackage.zt3;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
abstract class s extends p {
    s() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        Object objE = d5.e(lVarK, this.g, null, environment);
        if (objE instanceof String) {
            return p0((String) objE, environment);
        }
        zt3 zt3Var = (zt3) objE;
        if (zt3Var.f().m(this.h)) {
            return zt3Var;
        }
        throw new NonStringException(this.g, lVarK, environment);
    }

    abstract freemarker.template.l p0(String str, Environment environment) throws TemplateException;
}
