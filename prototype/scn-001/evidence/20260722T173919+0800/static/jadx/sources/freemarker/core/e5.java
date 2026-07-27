package freemarker.core;

import freemarker.core.f5;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class e5 extends f5 {
    protected final f5 g;

    e5(f5 f5Var) {
        this.g = f5Var;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK;
        f5 f5Var = this.g;
        if (f5Var instanceof i7) {
            boolean zM3 = environment.M3(true);
            try {
                lVarK = this.g.K(environment);
                environment.M3(zM3);
            } catch (InvalidReferenceException unused) {
                environment.M3(zM3);
                lVarK = null;
            } catch (Throwable th) {
                environment.M3(zM3);
                throw th;
            }
        } else {
            lVarK = f5Var.K(environment);
        }
        return lVarK == null ? freemarker.template.j.j0 : freemarker.template.j.l0;
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new e5(this.g.H(str, f5Var, aVar));
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return false;
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.g.n() + q();
    }

    @Override // freemarker.core.z7
    String q() {
        return "??";
    }

    @Override // freemarker.core.z7
    int s() {
        return 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        return h7.f21066c;
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        return this.g;
    }
}
