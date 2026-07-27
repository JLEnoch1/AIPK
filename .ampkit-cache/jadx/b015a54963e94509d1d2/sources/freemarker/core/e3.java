package freemarker.core;

import defpackage.bu3;
import defpackage.iq3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class e3 extends z {
    private final boolean l;

    private class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21050a;

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            int size = list.size();
            e3.this.e0(size, 1, 2);
            int iIntValue = e3.this.h0(list, 0).intValue();
            if (size <= 1) {
                return new SimpleScalar(e3.this.l ? iq3.N(this.f21050a, iIntValue) : iq3.T(this.f21050a, iIntValue));
            }
            String strK0 = e3.this.k0(list, 1);
            try {
                return new SimpleScalar(e3.this.l ? iq3.P(this.f21050a, iIntValue, strK0) : iq3.V(this.f21050a, iIntValue, strK0));
            } catch (IllegalArgumentException e) {
                if (strK0.length() == 0) {
                    throw new _TemplateModelException("?", e3.this.h, "(...) argument #2 can't be a 0-length string.");
                }
                throw new _TemplateModelException(e, "?", e3.this.h, "(...) failed: ", e);
            }
        }

        private a(String str) {
            this.f21050a = str;
        }
    }

    e3(boolean z) {
        this.l = z;
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        return new a(str);
    }
}
