package freemarker.core;

import defpackage.zt3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
abstract class u extends o {
    u() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof zt3) {
            return p0((zt3) lVarK);
        }
        throw new NonMarkupOutputException(this.g, lVarK, environment);
    }

    protected abstract freemarker.template.l p0(zt3 zt3Var) throws TemplateModelException;
}
