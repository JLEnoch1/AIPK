package freemarker.core;

import defpackage.zt3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class a1 extends u {
    a1() {
    }

    @Override // freemarker.core.u
    protected freemarker.template.l p0(zt3 zt3Var) throws TemplateModelException {
        return new SimpleScalar(zt3Var.f().i(zt3Var));
    }
}
