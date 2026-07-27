package freemarker.core;

import defpackage.bu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class v2 extends z {

    private class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21170a;

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            String str;
            v2.this.f0(list, 1);
            String strK0 = v2.this.k0(list, 0);
            if (this.f21170a.endsWith(strK0)) {
                str = this.f21170a;
            } else {
                str = this.f21170a + strK0;
            }
            return new SimpleScalar(str);
        }

        private a(String str) {
            this.f21170a = str;
        }
    }

    v2() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        return new a(str);
    }
}
