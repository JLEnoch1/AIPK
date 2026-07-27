package freemarker.core;

import defpackage.hu3;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class j2 extends v {
    j2() {
    }

    @Override // freemarker.core.v
    freemarker.template.l p0(hu3 hu3Var, Environment environment) throws TemplateModelException {
        hu3 parentNode = hu3Var.getParentNode();
        while (true) {
            hu3 hu3Var2 = parentNode;
            hu3 hu3Var3 = hu3Var;
            hu3Var = hu3Var2;
            if (hu3Var == null) {
                return hu3Var3;
            }
            parentNode = hu3Var.getParentNode();
        }
    }
}
