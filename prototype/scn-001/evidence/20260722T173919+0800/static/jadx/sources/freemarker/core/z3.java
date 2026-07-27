package freemarker.core;

import defpackage.iq3;
import freemarker.template.SimpleScalar;

/* JADX INFO: loaded from: classes5.dex */
class z3 extends s {
    z3() {
    }

    @Override // freemarker.core.s
    freemarker.template.l p0(String str, Environment environment) {
        return new SimpleScalar(iq3.e(str));
    }
}
