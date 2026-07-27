package freemarker.core;

import defpackage.iq3;
import freemarker.template.SimpleScalar;

/* JADX INFO: loaded from: classes5.dex */
class r2 extends z {
    r2() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) {
        return new SimpleScalar(iq3.s(str));
    }
}
