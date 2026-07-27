package freemarker.core;

import defpackage.au3;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class k4 extends z {

    class a implements au3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f21105a;

        a(String str) throws TemplateModelException {
            this.f21105a = str;
        }

        @Override // defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            int size = list.size();
            k4.this.e0(size, 1, 2);
            String str = (String) list.get(0);
            long jF = size > 1 ? n7.f((String) list.get(1)) : 0L;
            if ((8589934592L & jF) != 0) {
                n7.e("?" + k4.this.h + " doesn't support the \"f\" flag.");
            }
            return new i4(n7.c(str, (int) jF), this.f21105a);
        }
    }

    k4() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateModelException {
        return new a(str);
    }
}
