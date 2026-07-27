package freemarker.core;

import freemarker.core.z5;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class z0 extends t {
    private static final SimpleScalar m = new SimpleScalar("Odd");
    private static final SimpleScalar n = new SimpleScalar("Even");

    z0() {
    }

    @Override // freemarker.core.t
    freemarker.template.l q0(z5.a aVar, Environment environment) throws TemplateException {
        return aVar.g() % 2 == 0 ? m : n;
    }
}
