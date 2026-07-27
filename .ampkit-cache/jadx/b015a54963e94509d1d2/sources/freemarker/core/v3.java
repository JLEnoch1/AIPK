package freemarker.core;

import defpackage.iq3;
import freemarker.template.SimpleScalar;

/* JADX INFO: loaded from: classes5.dex */
class v3 extends s implements n5 {
    private final a l = new a();

    static class a extends s {
        a() {
        }

        @Override // freemarker.core.s
        freemarker.template.l p0(String str, Environment environment) {
            return new SimpleScalar(iq3.d(str));
        }
    }

    v3() {
    }

    @Override // freemarker.core.n5
    public int b() {
        return freemarker.template.n.f21332c;
    }

    @Override // freemarker.core.n5
    public Object d() {
        return this.l;
    }

    @Override // freemarker.core.s
    freemarker.template.l p0(String str, Environment environment) {
        return new SimpleScalar(iq3.j(str));
    }
}
