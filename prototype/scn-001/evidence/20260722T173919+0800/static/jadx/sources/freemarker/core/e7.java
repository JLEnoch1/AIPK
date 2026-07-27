package freemarker.core;

import freemarker.core.f5;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class e7 extends l {
    private final f5 g;
    private final f5 h;

    e7(f5 f5Var, f5 f5Var2) {
        this.g = f5Var;
        this.h = f5Var2;
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new e7(this.g.H(str, f5Var, aVar), this.h.H(str, f5Var, aVar));
    }

    @Override // freemarker.core.f5
    boolean O(Environment environment) throws TemplateException {
        return this.g.O(environment) || this.h.O(environment);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return this.f != null || (this.g.Y() && this.h.Y());
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.g.n() + " || " + this.h.n();
    }

    @Override // freemarker.core.z7
    String q() {
        return "||";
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
        if (i == 0) {
            return this.g;
        }
        if (i == 1) {
            return this.h;
        }
        throw new IndexOutOfBoundsException();
    }
}
