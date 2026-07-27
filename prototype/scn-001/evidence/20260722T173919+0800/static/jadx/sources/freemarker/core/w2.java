package freemarker.core;

import defpackage.bu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class w2 extends z {

    private class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21178a;

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            boolean zStartsWith;
            String str;
            w2.this.g0(list, 1, 3);
            String strK0 = w2.this.k0(list, 0);
            if (list.size() > 1) {
                String strK02 = w2.this.k0(list, 1);
                long jF = list.size() > 2 ? n7.f(w2.this.k0(list, 2)) : 4294967296L;
                if ((jF & 4294967296L) == 0) {
                    n7.b(w2.this.h, jF, true);
                    zStartsWith = (n7.f & jF) == 0 ? this.f21178a.startsWith(strK0) : this.f21178a.toLowerCase().startsWith(strK0.toLowerCase());
                } else {
                    zStartsWith = n7.c(strK0, (int) jF).matcher(this.f21178a).lookingAt();
                }
                strK0 = strK02;
            } else {
                zStartsWith = this.f21178a.startsWith(strK0);
            }
            if (zStartsWith) {
                str = this.f21178a;
            } else {
                str = strK0 + this.f21178a;
            }
            return new SimpleScalar(str);
        }

        private a(String str) {
            this.f21178a = str;
        }
    }

    w2() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        return new a(str);
    }
}
