package freemarker.core;

import defpackage.hu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class f2 extends v {
    f2() {
    }

    @Override // freemarker.core.v
    freemarker.template.l p0(hu3 hu3Var, Environment environment) throws TemplateModelException {
        String strL = hu3Var.l();
        if (strL == null) {
            return null;
        }
        return new SimpleScalar(strL);
    }
}
