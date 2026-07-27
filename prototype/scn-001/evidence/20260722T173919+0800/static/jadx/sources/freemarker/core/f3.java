package freemarker.core;

import defpackage.bu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class f3 extends z {

    private class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21056a;

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            f3.this.f0(list, 1);
            String strK0 = f3.this.k0(list, 0);
            return new SimpleScalar(this.f21056a.startsWith(strK0) ? this.f21056a.substring(strK0.length()) : this.f21056a);
        }

        private a(String str) {
            this.f21056a = str;
        }
    }

    f3() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        return new a(str);
    }
}
