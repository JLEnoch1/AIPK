package freemarker.core;

import defpackage.pt3;
import freemarker.template.TemplateException;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
abstract class q extends o {
    q() {
    }

    static TemplateException q0(Environment environment, freemarker.template.l lVar, f5 f5Var) throws InvalidReferenceException {
        return lVar == null ? InvalidReferenceException.getInstance(f5Var, environment) : new NonDateException(f5Var, lVar, "date", environment);
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (!(lVarK instanceof pt3)) {
            throw q0(environment, lVarK, this.g);
        }
        pt3 pt3Var = (pt3) lVarK;
        return p0(d5.o(pt3Var, this.g), pt3Var.i(), environment);
    }

    protected abstract freemarker.template.l p0(Date date, int i, Environment environment) throws TemplateException;
}
