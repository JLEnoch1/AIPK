package freemarker.core;

import defpackage.bu3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class t2 extends o {

    private class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21163a;

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            t2.this.f0(list, 1);
            return this.f21163a.indexOf(t2.this.k0(list, 0)) != -1 ? freemarker.template.j.l0 : freemarker.template.j.j0;
        }

        private a(String str) {
            this.f21163a = str;
        }
    }

    t2() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        return new a(this.g.N(environment, "For sequences/collections (lists and such) use \"?seq_contains\" instead."));
    }
}
