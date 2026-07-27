package freemarker.core;

import defpackage.bu3;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class x2 extends o {
    private final boolean l;

    private class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21182a;

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            int size = list.size();
            x2.this.e0(size, 1, 2);
            String strK0 = x2.this.k0(list, 0);
            if (size <= 1) {
                return new SimpleNumber(x2.this.l ? this.f21182a.lastIndexOf(strK0) : this.f21182a.indexOf(strK0));
            }
            int iIntValue = x2.this.h0(list, 1).intValue();
            return new SimpleNumber(x2.this.l ? this.f21182a.lastIndexOf(strK0, iIntValue) : this.f21182a.indexOf(strK0, iIntValue));
        }

        private a(String str) {
            this.f21182a = str;
        }
    }

    x2(boolean z) {
        this.l = z;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        return new a(this.g.N(environment, "For sequences/collections (lists and such) use \"?seq_index_of\" instead."));
    }
}
