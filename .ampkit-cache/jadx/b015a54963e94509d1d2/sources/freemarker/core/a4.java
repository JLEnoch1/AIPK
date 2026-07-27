package freemarker.core;

import defpackage.iq3;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes5.dex */
class a4 extends z {

    static class a extends u3 {
        protected a(o oVar, String str, Environment environment) {
            super(oVar, str, environment);
        }

        @Override // freemarker.core.u3
        protected String b(String str) throws UnsupportedEncodingException {
            return iq3.g(this.f21168b, str);
        }
    }

    a4() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) {
        return new a(this, str, environment);
    }
}
