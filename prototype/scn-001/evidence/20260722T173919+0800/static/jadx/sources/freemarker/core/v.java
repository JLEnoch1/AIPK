package freemarker.core;

import defpackage.hu3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
abstract class v extends o {
    v() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof hu3) {
            return p0((hu3) lVarK, environment);
        }
        throw new NonNodeException(this.g, lVarK, environment);
    }

    abstract freemarker.template.l p0(hu3 hu3Var, Environment environment) throws TemplateModelException;
}
