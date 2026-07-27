package freemarker.core;

import freemarker.core.z5;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class q0 extends t {
    q0() {
    }

    @Override // freemarker.core.t
    freemarker.template.l q0(z5.a aVar, Environment environment) throws TemplateException {
        return new SimpleNumber(aVar.g() + 1);
    }
}
