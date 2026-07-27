package freemarker.core;

import defpackage.iq3;
import freemarker.template.SimpleScalar;

/* JADX INFO: loaded from: classes5.dex */
class s2 extends z {
    s2() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) {
        return new SimpleScalar(iq3.t(str));
    }
}
