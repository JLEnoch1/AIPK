package freemarker.core;

import defpackage.ou3;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class v1 extends o {
    v1() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        this.g.G(lVarK, environment);
        return (!(lVarK instanceof ou3) || (((lVarK instanceof freemarker.ext.beans.h0) || (lVarK instanceof freemarker.ext.beans.r0)) && environment.x3())) ? freemarker.template.j.j0 : freemarker.template.j.l0;
    }
}
