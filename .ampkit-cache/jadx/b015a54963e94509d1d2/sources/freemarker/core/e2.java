package freemarker.core;

import defpackage.hu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class e2 extends v {
    e2() {
    }

    @Override // freemarker.core.v
    freemarker.template.l p0(hu3 hu3Var, Environment environment) throws TemplateModelException {
        return new SimpleScalar(hu3Var.getNodeName());
    }
}
