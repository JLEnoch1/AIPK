package freemarker.core;

import defpackage.bu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes5.dex */
class a3 extends z {

    class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21017a;

        a(String str) {
            this.f21017a = str;
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            int iStart;
            int size = list.size();
            a3.this.e0(size, 1, 2);
            String strK0 = a3.this.k0(list, 0);
            long jF = size > 1 ? n7.f(a3.this.k0(list, 1)) : 0L;
            if ((4294967296L & jF) == 0) {
                n7.b(a3.this.h, jF, true);
                iStart = (jF & n7.f) == 0 ? this.f21017a.indexOf(strK0) : this.f21017a.toLowerCase().indexOf(strK0.toLowerCase());
            } else {
                Matcher matcher = n7.c(strK0, (int) jF).matcher(this.f21017a);
                iStart = matcher.find() ? matcher.start() : -1;
            }
            return iStart == -1 ? new SimpleScalar(this.f21017a) : new SimpleScalar(this.f21017a.substring(0, iStart));
        }
    }

    a3() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateModelException {
        return new a(str);
    }
}
