package freemarker.core;

import defpackage.qu3;
import defpackage.rt3;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class l1 extends o {
    l1() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        this.g.G(lVarK, environment);
        return ((lVarK instanceof qu3) || (lVarK instanceof s6) || (lVarK instanceof rt3)) ? freemarker.template.j.l0 : freemarker.template.j.j0;
    }
}
