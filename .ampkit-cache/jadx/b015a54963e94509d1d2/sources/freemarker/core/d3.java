package freemarker.core;

import freemarker.template.SimpleScalar;

/* JADX INFO: loaded from: classes5.dex */
class d3 extends z {
    d3() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) {
        return new SimpleScalar(str.toLowerCase(environment.P()));
    }
}
