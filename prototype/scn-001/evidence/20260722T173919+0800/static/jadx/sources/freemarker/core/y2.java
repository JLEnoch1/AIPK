package freemarker.core;

import defpackage.bu3;
import defpackage.nu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes5.dex */
class y2 extends z {

    class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21194a;

        a(String str) {
            this.f21194a = str;
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            int iEnd;
            int size = list.size();
            y2.this.e0(size, 1, 2);
            String strK0 = y2.this.k0(list, 0);
            long jF = size > 1 ? n7.f(y2.this.k0(list, 1)) : 0L;
            if ((4294967296L & jF) == 0) {
                n7.b(y2.this.h, jF, true);
                iEnd = (n7.f & jF) == 0 ? this.f21194a.indexOf(strK0) : this.f21194a.toLowerCase().indexOf(strK0.toLowerCase());
                if (iEnd >= 0) {
                    iEnd += strK0.length();
                }
            } else {
                Matcher matcher = n7.c(strK0, (int) jF).matcher(this.f21194a);
                iEnd = matcher.find() ? matcher.end() : -1;
            }
            return iEnd == -1 ? nu3.g0 : new SimpleScalar(this.f21194a.substring(iEnd));
        }
    }

    y2() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateModelException {
        return new a(str);
    }
}
