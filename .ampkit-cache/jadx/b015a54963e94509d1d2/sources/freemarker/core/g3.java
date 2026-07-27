package freemarker.core;

import defpackage.bu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class g3 extends z {

    private class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21059a;

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            String strSubstring;
            g3.this.f0(list, 1);
            String strK0 = g3.this.k0(list, 0);
            if (this.f21059a.endsWith(strK0)) {
                String str = this.f21059a;
                strSubstring = str.substring(0, str.length() - strK0.length());
            } else {
                strSubstring = this.f21059a;
            }
            return new SimpleScalar(strSubstring);
        }

        private a(String str) {
            this.f21059a = str;
        }
    }

    g3() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        return new a(str);
    }
}
