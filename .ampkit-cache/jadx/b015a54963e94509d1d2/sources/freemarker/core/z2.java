package freemarker.core;

import defpackage.bu3;
import defpackage.nu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes5.dex */
class z2 extends z {

    class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21196a;

        a(String str) {
            this.f21196a = str;
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            int length;
            int size = list.size();
            z2.this.e0(size, 1, 2);
            String strK0 = z2.this.k0(list, 0);
            long jF = size > 1 ? n7.f(z2.this.k0(list, 1)) : 0L;
            if ((4294967296L & jF) == 0) {
                n7.b(z2.this.h, jF, true);
                length = (n7.f & jF) == 0 ? this.f21196a.lastIndexOf(strK0) : this.f21196a.toLowerCase().lastIndexOf(strK0.toLowerCase());
                if (length >= 0) {
                    length += strK0.length();
                }
            } else if (strK0.length() == 0) {
                length = this.f21196a.length();
            } else {
                Matcher matcher = n7.c(strK0, (int) jF).matcher(this.f21196a);
                if (matcher.find()) {
                    int iEnd = matcher.end();
                    while (matcher.find(matcher.start() + 1)) {
                        iEnd = matcher.end();
                    }
                    length = iEnd;
                } else {
                    length = -1;
                }
            }
            return length == -1 ? nu3.g0 : new SimpleScalar(this.f21196a.substring(length));
        }
    }

    z2() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateModelException {
        return new a(str);
    }
}
