package defpackage;

import freemarker.core.Environment;
import freemarker.core._MiscTemplateException;
import freemarker.core.k8;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.utility.ClassUtil;

/* JADX INFO: loaded from: classes5.dex */
public interface it3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final it3 f22857a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final it3 f22858b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final it3 f22859c = new c();

    static class a implements it3 {
        a() {
        }

        @Override // defpackage.it3
        public Class a(String str, Environment environment, Template template) throws TemplateException {
            try {
                return ClassUtil.d(str);
            } catch (ClassNotFoundException e) {
                throw new _MiscTemplateException(e, environment);
            }
        }
    }

    static class b implements it3 {
        b() {
        }

        @Override // defpackage.it3
        public Class a(String str, Environment environment, Template template) throws TemplateException {
            if (str.equals(dl2.class.getName()) || str.equals(tq0.class.getName()) || str.equals("freemarker.template.utility.JythonRuntime")) {
                throw k8.o(str, environment);
            }
            try {
                return ClassUtil.d(str);
            } catch (ClassNotFoundException e) {
                throw new _MiscTemplateException(e, environment);
            }
        }
    }

    static class c implements it3 {
        c() {
        }

        @Override // defpackage.it3
        public Class a(String str, Environment environment, Template template) throws TemplateException {
            throw k8.o(str, environment);
        }
    }

    Class a(String str, Environment environment, Template template) throws TemplateException;
}
