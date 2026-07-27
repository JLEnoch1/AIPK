package freemarker.core;

import anetwork.channel.util.RequestConstant;
import freemarker.core.f5;

/* JADX INFO: loaded from: classes5.dex */
final class m extends f5 {
    private final boolean g;

    public m(boolean z) {
        this.g = z;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) {
        return this.g ? freemarker.template.j.l0 : freemarker.template.j.j0;
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new m(this.g);
    }

    @Override // freemarker.core.f5
    boolean O(Environment environment) {
        return this.g;
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return true;
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.g ? RequestConstant.TRUE : RequestConstant.FALSE;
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
    public String toString() {
        return this.g ? RequestConstant.TRUE : RequestConstant.FALSE;
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        throw new IndexOutOfBoundsException();
    }
}
