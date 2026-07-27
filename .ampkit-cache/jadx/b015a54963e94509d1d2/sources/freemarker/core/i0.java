package freemarker.core;

import defpackage.bu3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class i0 extends h0 {
    private static final bu3 l = new a();

    static class a implements bu3 {
        a() {
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            int size = list.size();
            if (size == 0) {
                throw k8.k("?default", size, 1, Integer.MAX_VALUE);
            }
            for (int i = 0; i < size; i++) {
                freemarker.template.l lVar = (freemarker.template.l) list.get(i);
                if (lVar != null) {
                    return lVar;
                }
            }
            return null;
        }
    }

    private static class b implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final freemarker.template.l f21069a;

        b(freemarker.template.l lVar) {
            this.f21069a = lVar;
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) {
            return this.f21069a;
        }
    }

    i0() {
        super();
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarP0 = p0(environment);
        return lVarP0 == null ? l : new b(lVarP0);
    }
}
