package freemarker.core;

import defpackage.jt3;
import defpackage.ou3;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class m1 extends o {
    m1() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        this.g.G(lVarK, environment);
        return (((lVarK instanceof ou3) || (lVarK instanceof jt3)) && (freemarker.template.n.j(this) < freemarker.template.n.d || !((lVarK instanceof freemarker.ext.beans.r0) || (lVarK instanceof freemarker.ext.beans.h0)))) ? freemarker.template.j.l0 : freemarker.template.j.j0;
    }
}
