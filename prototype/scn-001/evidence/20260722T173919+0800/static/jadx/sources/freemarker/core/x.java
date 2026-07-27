package freemarker.core;

import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
abstract class x extends o {
    x() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        return p0(this.g.c0(lVarK, environment), lVarK);
    }

    abstract freemarker.template.l p0(Number number, freemarker.template.l lVar) throws TemplateModelException;
}
