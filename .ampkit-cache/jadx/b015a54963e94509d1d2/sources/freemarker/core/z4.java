package freemarker.core;

import defpackage.ut3;
import defpackage.yi4;
import freemarker.core.f5;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class z4 extends f5 {
    private final f5 g;
    private final String h;

    z4(f5 f5Var, String str) {
        this.g = f5Var;
        this.h = str;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof ut3) {
            return ((ut3) lVarK).get(this.h);
        }
        if (lVarK == null && environment.z0()) {
            return null;
        }
        throw new NonHashException(this.g, lVarK, environment);
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new z4(this.g.H(str, f5Var, aVar), this.h);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return this.g.Y();
    }

    String d0() {
        return this.h;
    }

    boolean e0() {
        f5 f5Var = this.g;
        return (f5Var instanceof s5) || ((f5Var instanceof z4) && ((z4) f5Var).e0());
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.g.n() + q() + yi4.d(this.h);
    }

    @Override // freemarker.core.z7
    String q() {
        return ".";
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        return h7.a(i);
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        return i == 0 ? this.g : this.h;
    }
}
