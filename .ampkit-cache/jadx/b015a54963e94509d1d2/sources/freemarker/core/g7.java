package freemarker.core;

import defpackage.ap2;
import freemarker.template.TemplateException;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: loaded from: classes5.dex */
abstract class g7 extends r7 {
    protected ap2 l;
    protected int m;

    g7() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        if (this.l != null) {
            return q0(environment);
        }
        throw new NullPointerException("outputFormat was null");
    }

    void p0(ap2 ap2Var, int i) {
        NullArgumentException.check(ap2Var);
        this.l = ap2Var;
        this.m = i;
    }

    protected abstract freemarker.template.l q0(Environment environment) throws TemplateException;
}
