package freemarker.core;

import defpackage.nu3;
import defpackage.x04;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class p3 extends p2 {
    p3() {
    }

    @Override // freemarker.core.p2
    protected boolean r0() {
        return false;
    }

    @Override // freemarker.core.p2
    protected freemarker.template.l s0(x04 x04Var, String str, int i, freemarker.template.l lVar, Integer num, Environment environment) throws TemplateException {
        return x04Var.e(str, i, (nu3) lVar, num, environment);
    }
}
