package freemarker.core;

import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class y6 extends w7 {
    y6(x7 x7Var) {
        n0(x7Var);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        return L();
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        if (!z) {
            return q();
        }
        return "<" + q() + "\">" + N() + "</" + q() + ">";
    }

    @Override // freemarker.core.w7
    boolean d0(boolean z) {
        return M() == 0;
    }

    @Override // freemarker.core.z7
    String q() {
        return "#noautoesc";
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
