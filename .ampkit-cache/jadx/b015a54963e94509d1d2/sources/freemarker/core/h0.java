package freemarker.core;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
abstract class h0 extends o {
    private h0() {
    }

    protected freemarker.template.l p0(Environment environment) throws TemplateException {
        f5 f5Var = this.g;
        if (!(f5Var instanceof i7)) {
            return f5Var.K(environment);
        }
        boolean zM3 = environment.M3(true);
        try {
            freemarker.template.l lVarK = this.g.K(environment);
            environment.M3(zM3);
            return lVarK;
        } catch (InvalidReferenceException unused) {
            environment.M3(zM3);
            return null;
        } catch (Throwable th) {
            environment.M3(zM3);
            throw th;
        }
    }
}
