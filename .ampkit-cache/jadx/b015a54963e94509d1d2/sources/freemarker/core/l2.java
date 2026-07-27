package freemarker.core;

import defpackage.ij4;
import defpackage.j12;
import defpackage.zt3;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
abstract class l2 extends t6 {
    l2() {
    }

    @Override // freemarker.core.t6
    protected freemarker.template.l q0(Environment environment) throws TemplateException {
        Object objE = d5.e(this.g.K(environment), this.g, null, environment);
        j12 j12Var = this.l;
        if (objE instanceof String) {
            return r0((String) objE, j12Var, environment);
        }
        zt3 zt3Var = (zt3) objE;
        j12 j12VarF = zt3Var.f();
        if (j12VarF == j12Var || j12Var.c()) {
            return zt3Var;
        }
        String strJ = j12VarF.j(zt3Var);
        if (strJ != null) {
            return j12Var.h(strJ);
        }
        throw new _TemplateModelException(this.g, "The left side operand of ?", this.h, " is in ", new ij4(j12VarF), " format, which differs from the current output format, ", new ij4(j12Var), ". Conversion wasn't possible.");
    }

    protected abstract freemarker.template.l r0(String str, j12 j12Var, Environment environment) throws TemplateException;
}
