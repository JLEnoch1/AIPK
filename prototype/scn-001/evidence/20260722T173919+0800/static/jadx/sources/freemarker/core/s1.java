package freemarker.core;

import defpackage.au3;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class s1 extends o {
    s1() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        this.g.G(lVarK, environment);
        return lVarK instanceof au3 ? freemarker.template.j.l0 : freemarker.template.j.j0;
    }
}
