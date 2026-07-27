package freemarker.core;

import defpackage.au3;
import defpackage.iq3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateModelException;
import java.util.List;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes5.dex */
class l4 extends z {

    class a implements au3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21110a;

        a(String str) {
            this.f21110a = str;
        }

        @Override // defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            String strReplaceFirst;
            int size = list.size();
            l4.this.e0(size, 2, 3);
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            long jF = size > 2 ? n7.f((String) list.get(2)) : 0L;
            if ((4294967296L & jF) == 0) {
                n7.a("replace", jF);
                strReplaceFirst = iq3.S(this.f21110a, str, str2, (n7.f & jF) != 0, (jF & 8589934592L) != 0);
            } else {
                Matcher matcher = n7.c(str, (int) jF).matcher(this.f21110a);
                strReplaceFirst = (jF & 8589934592L) != 0 ? matcher.replaceFirst(str2) : matcher.replaceAll(str2);
            }
            return new SimpleScalar(strReplaceFirst);
        }
    }

    l4() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateModelException {
        return new a(str);
    }
}
