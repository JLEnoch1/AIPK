package freemarker.core;

import defpackage.bu3;
import freemarker.core.z5;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class x0 extends t {

    private class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final z5.a f21180a;

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            x0.this.g0(list, 1, Integer.MAX_VALUE);
            return list.get(this.f21180a.g() % list.size());
        }

        private a(z5.a aVar) {
            this.f21180a = aVar;
        }
    }

    x0() {
    }

    @Override // freemarker.core.t
    freemarker.template.l q0(z5.a aVar, Environment environment) throws TemplateException {
        return new a(aVar);
    }
}
