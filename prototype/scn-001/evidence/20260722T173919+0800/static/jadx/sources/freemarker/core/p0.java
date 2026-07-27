package freemarker.core;

import freemarker.core.z5;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
abstract class p0 extends t {
    p0() {
    }

    @Override // freemarker.core.t
    final freemarker.template.l q0(z5.a aVar, Environment environment) throws TemplateException {
        return r0(aVar, environment) ? freemarker.template.j.l0 : freemarker.template.j.j0;
    }

    protected abstract boolean r0(z5.a aVar, Environment environment);
}
