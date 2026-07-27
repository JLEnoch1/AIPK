package freemarker.core;

import defpackage.au3;
import defpackage.iq3;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class h3 extends z {

    class a implements au3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21062a;

        a(String str) {
            this.f21062a = str;
        }

        @Override // defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            String[] strArrSplit;
            int size = list.size();
            h3.this.e0(size, 1, 2);
            String str = (String) list.get(0);
            long jF = size > 1 ? n7.f((String) list.get(1)) : 0L;
            if ((4294967296L & jF) == 0) {
                n7.a(h3.this.h, jF);
                strArrSplit = iq3.Z(this.f21062a, str, (jF & n7.f) != 0);
            } else {
                strArrSplit = n7.c(str, (int) jF).split(this.f21062a);
            }
            return freemarker.template.h.f21329c.b(strArrSplit);
        }
    }

    h3() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateModelException {
        return new a(str);
    }
}
