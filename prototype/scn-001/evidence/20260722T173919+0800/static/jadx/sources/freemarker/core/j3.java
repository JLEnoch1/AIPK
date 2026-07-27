package freemarker.core;

import defpackage.bu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class j3 extends z {

    class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f21092a;

        a(String str) {
            this.f21092a = str;
        }

        private TemplateModelException b(int i, int i2, int i3) throws TemplateModelException {
            return k8.r("?" + j3.this.h, i, "The index mustn't be greater than the length of the string, ", Integer.valueOf(i3), ", but it was ", Integer.valueOf(i2), ".");
        }

        private TemplateModelException d(int i, int i2) throws TemplateModelException {
            return k8.r("?" + j3.this.h, i, "The index must be at least 0, but was ", Integer.valueOf(i2), ".");
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            int size = list.size();
            j3.this.e0(size, 1, 2);
            int iIntValue = j3.this.h0(list, 0).intValue();
            int length = this.f21092a.length();
            if (iIntValue < 0) {
                throw d(0, iIntValue);
            }
            if (iIntValue > length) {
                throw b(0, iIntValue, length);
            }
            if (size <= 1) {
                return new SimpleScalar(this.f21092a.substring(iIntValue));
            }
            int iIntValue2 = j3.this.h0(list, 1).intValue();
            if (iIntValue2 < 0) {
                throw d(1, iIntValue2);
            }
            if (iIntValue2 > length) {
                throw b(1, iIntValue2, length);
            }
            if (iIntValue <= iIntValue2) {
                return new SimpleScalar(this.f21092a.substring(iIntValue, iIntValue2));
            }
            throw k8.x("?" + j3.this.h, "The begin index argument, ", Integer.valueOf(iIntValue), ", shouldn't be greater than the end index argument, ", Integer.valueOf(iIntValue2), ".");
        }
    }

    j3() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        return new a(str);
    }
}
