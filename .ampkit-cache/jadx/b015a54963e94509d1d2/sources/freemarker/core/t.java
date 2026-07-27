package freemarker.core;

import defpackage.fj4;
import freemarker.core.z5;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
abstract class t extends r7 {
    private String l;

    t() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        z5.a aVarW1 = environment.W1(this.l);
        if (aVarW1 != null) {
            return q0(aVarW1, environment);
        }
        throw new _MiscTemplateException(this, environment, "There's no iteration in context that uses loop variable ", new fj4(this.l), ".");
    }

    void p0(String str) {
        this.l = str;
    }

    abstract freemarker.template.l q0(z5.a aVar, Environment environment) throws TemplateException;
}
