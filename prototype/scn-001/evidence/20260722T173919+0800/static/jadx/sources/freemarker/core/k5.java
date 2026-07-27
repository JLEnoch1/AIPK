package freemarker.core;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class k5 extends w7 {
    k5() {
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws IOException {
        environment.K2().flush();
        return null;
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
        return "#flush";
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
