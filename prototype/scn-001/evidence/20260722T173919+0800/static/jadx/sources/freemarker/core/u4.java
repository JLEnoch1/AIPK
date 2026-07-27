package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
final class u4 extends w7 {
    u4() {
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) {
        throw BreakOrContinueException.CONTINUE_INSTANCE;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        if (!z) {
            return q();
        }
        return "<" + q() + "/>";
    }

    @Override // freemarker.core.z7
    String q() {
        return "#continue";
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
