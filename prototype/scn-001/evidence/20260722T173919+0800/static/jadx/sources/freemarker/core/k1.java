package freemarker.core;

import defpackage.pt3;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class k1 extends o {
    private final int l;

    k1(int i) {
        this.l = i;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        this.g.G(lVarK, environment);
        return ((lVarK instanceof pt3) && ((pt3) lVarK).i() == this.l) ? freemarker.template.j.l0 : freemarker.template.j.j0;
    }
}
