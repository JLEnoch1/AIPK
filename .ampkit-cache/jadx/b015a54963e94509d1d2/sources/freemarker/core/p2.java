package freemarker.core;

import defpackage.bu3;
import defpackage.nu3;
import defpackage.x04;
import defpackage.zt3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
abstract class p2 extends z {

    class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Environment f21145a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f21146b;

        a(Environment environment, String str) {
            this.f21145a = environment;
            this.f21146b = str;
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            freemarker.template.l lVar;
            Integer num;
            int size = list.size();
            p2.this.e0(size, 1, 3);
            int iIntValue = p2.this.h0(list, 0).intValue();
            if (iIntValue < 0) {
                throw new _TemplateModelException("?", p2.this.h, "(...) argument #1 can't be negative.");
            }
            if (size > 1) {
                freemarker.template.l lVar2 = (freemarker.template.l) list.get(1);
                if (!(lVar2 instanceof nu3)) {
                    if (!p2.this.r0()) {
                        throw k8.u("?" + p2.this.h, 1, lVar2);
                    }
                    if (!(lVar2 instanceof zt3)) {
                        throw k8.v("?" + p2.this.h, 1, lVar2);
                    }
                }
                Number numberI0 = p2.this.i0(list, 2);
                Integer numValueOf = numberI0 != null ? Integer.valueOf(numberI0.intValue()) : null;
                if (numValueOf != null && numValueOf.intValue() < 0) {
                    throw new _TemplateModelException("?", p2.this.h, "(...) argument #3 can't be negative.");
                }
                lVar = lVar2;
                num = numValueOf;
            } else {
                lVar = null;
                num = null;
            }
            try {
                return p2.this.s0(this.f21145a.k0(), this.f21146b, iIntValue, lVar, num, this.f21145a);
            } catch (TemplateException e) {
                throw new _TemplateModelException(p2.this, e, this.f21145a, "Truncation failed; see cause exception");
            }
        }
    }

    p2() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) {
        return new a(environment, str);
    }

    protected abstract boolean r0();

    protected abstract freemarker.template.l s0(x04 x04Var, String str, int i, freemarker.template.l lVar, Integer num, Environment environment) throws TemplateException;
}
