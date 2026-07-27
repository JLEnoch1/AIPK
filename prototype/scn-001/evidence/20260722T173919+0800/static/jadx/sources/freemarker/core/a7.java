package freemarker.core;

import freemarker.core.f5;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class a7 extends l {
    private final f5 g;

    a7(f5 f5Var) {
        this.g = f5Var;
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new a7(this.g.H(str, f5Var, aVar));
    }

    @Override // freemarker.core.f5
    boolean O(Environment environment) throws TemplateException {
        return !this.g.O(environment);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return this.g.Y();
    }

    @Override // freemarker.core.z7
    public String n() {
        return "!" + this.g.n();
    }

    @Override // freemarker.core.z7
    String q() {
        return "!";
    }

    @Override // freemarker.core.z7
    int s() {
        return 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.d;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.g;
        }
        throw new IndexOutOfBoundsException();
    }
}
