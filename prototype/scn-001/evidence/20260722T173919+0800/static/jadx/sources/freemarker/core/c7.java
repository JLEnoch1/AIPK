package freemarker.core;

import defpackage.lu3;
import freemarker.core.f5;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class c7 extends f5 implements lu3 {
    private final Number g;

    public c7(Number number) {
        this.g = number;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) {
        return new SimpleNumber(this.g);
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new c7(this.g);
    }

    @Override // freemarker.core.f5
    public String L(Environment environment) throws TemplateException {
        return environment.a2(this, this, false);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return true;
    }

    @Override // defpackage.lu3
    public Number getAsNumber() {
        return this.g;
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.g.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return n();
    }

    @Override // freemarker.core.z7
    int s() {
        return 0;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        throw new IndexOutOfBoundsException();
    }
}
