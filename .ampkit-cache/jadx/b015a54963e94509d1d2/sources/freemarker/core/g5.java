package freemarker.core;

import freemarker.core.f5;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class g5 extends f5 {
    private final freemarker.template.l g;
    private final f5 h;

    g5(freemarker.template.l lVar, f5 f5Var) {
        this.g = lVar;
        this.h = f5Var;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        return this.g;
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new g5(this.g, this.h.H(str, f5Var, aVar));
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return this.h.Y();
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.h.n();
    }

    @Override // freemarker.core.z7
    String q() {
        return this.h.q();
    }

    @Override // freemarker.core.z7
    int s() {
        return this.h.s();
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        return this.h.t(i);
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        return this.h.u(i);
    }
}
