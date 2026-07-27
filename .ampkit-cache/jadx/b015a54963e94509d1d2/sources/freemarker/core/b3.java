package freemarker.core;

import defpackage.bu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes5.dex */
class b3 extends z {

    class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21023a;

        a(String str) {
            this.f21023a = str;
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            int length;
            int size = list.size();
            b3.this.e0(size, 1, 2);
            String strK0 = b3.this.k0(list, 0);
            long jF = size > 1 ? n7.f(b3.this.k0(list, 1)) : 0L;
            if ((4294967296L & jF) == 0) {
                n7.b(b3.this.h, jF, true);
                length = (jF & n7.f) == 0 ? this.f21023a.lastIndexOf(strK0) : this.f21023a.toLowerCase().lastIndexOf(strK0.toLowerCase());
            } else if (strK0.length() == 0) {
                length = this.f21023a.length();
            } else {
                Matcher matcher = n7.c(strK0, (int) jF).matcher(this.f21023a);
                if (matcher.find()) {
                    int iStart = matcher.start();
                    while (matcher.find(iStart + 1)) {
                        iStart = matcher.start();
                    }
                    length = iStart;
                } else {
                    length = -1;
                }
            }
            return length == -1 ? new SimpleScalar(this.f21023a) : new SimpleScalar(this.f21023a.substring(0, length));
        }
    }

    b3() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateModelException {
        return new a(str);
    }
}
