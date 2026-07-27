package freemarker.core;

import defpackage.bs1;
import defpackage.bu3;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class x6 extends o {
    static Class<?> l;

    class a implements bu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f21188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Environment f21189b;

        public a(String str, Environment environment, Template template) throws TemplateException {
            this.f21189b = environment;
            Class<?> clsA = environment.R().a(str, environment, template);
            this.f21188a = clsA;
            if (!freemarker.template.l.class.isAssignableFrom(clsA)) {
                throw new _MiscTemplateException(x6.this, environment, "Class ", clsA.getName(), " does not implement freemarker.template.TemplateModel");
            }
            if (freemarker.ext.beans.d.class.isAssignableFrom(clsA)) {
                throw new _MiscTemplateException(x6.this, environment, "Bean Models cannot be instantiated using the ?", x6.this.h, " built-in");
            }
            Class<?> cls = x6.l;
            if (cls != null && cls.isAssignableFrom(clsA)) {
                throw new _MiscTemplateException(x6.this, environment, "Jython Models cannot be instantiated using the ?", x6.this.h, " built-in");
            }
        }

        @Override // defpackage.bu3, defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            freemarker.template.h hVarY = this.f21189b.Y();
            return (hVarY instanceof freemarker.ext.beans.f ? (freemarker.ext.beans.f) hVarY : freemarker.ext.beans.f.p()).F(this.f21188a, list);
        }
    }

    static {
        try {
            int i = bs1.d;
            l = bs1.class;
        } catch (Throwable unused) {
            l = null;
        }
    }

    x6() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        return new a(this.g.L(environment), environment, this.g.y());
    }
}
