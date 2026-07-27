package freemarker.core;

import defpackage.j12;
import freemarker.template.TemplateException;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: loaded from: classes5.dex */
abstract class t6 extends r7 {
    protected j12 l;

    t6() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        if (this.l != null) {
            return q0(environment);
        }
        throw new NullPointerException("outputFormat was null");
    }

    void p0(j12 j12Var) {
        NullArgumentException.check(j12Var);
        this.l = j12Var;
    }

    protected abstract freemarker.template.l q0(Environment environment) throws TemplateException;
}
