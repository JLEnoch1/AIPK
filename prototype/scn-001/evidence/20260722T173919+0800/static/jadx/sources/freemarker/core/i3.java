package freemarker.core;

import defpackage.bu3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class i3 extends z {

    private class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21070a;

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            i3.this.f0(list, 1);
            return this.f21070a.startsWith(i3.this.k0(list, 0)) ? freemarker.template.j.l0 : freemarker.template.j.j0;
        }

        private a(String str) {
            this.f21070a = str;
        }
    }

    i3() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        return new a(str);
    }
}
