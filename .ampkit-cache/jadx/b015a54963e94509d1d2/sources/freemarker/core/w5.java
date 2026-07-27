package freemarker.core;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
abstract class w5 extends w7 {
    w5() {
    }

    @Override // freemarker.core.w7
    protected final String J(boolean z) {
        return q0(z, false);
    }

    @Override // freemarker.core.w7
    boolean f0() {
        return true;
    }

    protected abstract Object p0(Environment environment) throws TemplateException;

    protected abstract String q0(boolean z, boolean z2);

    final String r0() {
        return q0(true, true);
    }
}
