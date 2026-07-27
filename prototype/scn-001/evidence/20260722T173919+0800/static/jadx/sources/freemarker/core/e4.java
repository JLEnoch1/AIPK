package freemarker.core;

import defpackage.bu3;
import defpackage.fj4;
import defpackage.nu3;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class e4 extends z {

    private class a implements nu3, bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Environment f21053b;

        public a(String str, Environment environment) {
            this.f21052a = str;
            this.f21053b = environment;
        }

        private String b(String str) throws TemplateModelException {
            try {
                Environment environment = this.f21053b;
                return environment.J3(environment.V3(str, this.f21052a));
            } catch (MalformedTemplateNameException e) {
                throw new _TemplateModelException(e, "Can't resolve ", new fj4(this.f21052a), "to absolute template name using base ", new fj4(str), "; see cause exception");
            }
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            e4.this.f0(list, 1);
            return b(e4.this.k0(list, 0));
        }

        @Override // defpackage.nu3
        public String getAsString() throws TemplateModelException {
            return b(e4.this.y().W1());
        }
    }

    e4() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        return new a(str, environment);
    }
}
