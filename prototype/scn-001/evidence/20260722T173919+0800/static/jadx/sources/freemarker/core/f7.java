package freemarker.core;

import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class f7 extends w7 {
    private final f5 j;

    f7(x7 x7Var, f5 f5Var) {
        this.j = f5Var;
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
        return "<" + q() + " \"" + this.j.n() + "\">" + N() + "</" + q() + ">";
    }

    @Override // freemarker.core.w7
    boolean d0(boolean z) {
        return M() == 0;
    }

    @Override // freemarker.core.z7
    String q() {
        return "#outputformat";
    }

    @Override // freemarker.core.z7
    int s() {
        return 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.p;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        throw new IndexOutOfBoundsException();
    }
}
