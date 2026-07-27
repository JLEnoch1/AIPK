package freemarker.core;

import defpackage.gu3;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class f1 extends o {
    f1() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        this.g.G(lVarK, environment);
        return lVarK instanceof gu3 ? freemarker.template.j.l0 : freemarker.template.j.j0;
    }
}
