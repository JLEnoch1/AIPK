package freemarker.core;

import defpackage.pt3;
import defpackage.rl3;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class d0 extends o {
    private final int l;

    d0(int i) {
        this.l = i;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (!(lVarK instanceof pt3)) {
            throw q.q0(environment, lVarK, this.g);
        }
        pt3 pt3Var = (pt3) lVarK;
        return pt3Var.i() != 0 ? pt3Var : new rl3(d5.o(pt3Var, this.g), this.l);
    }
}
