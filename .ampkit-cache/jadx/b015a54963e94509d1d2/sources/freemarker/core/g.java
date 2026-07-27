package freemarker.core;

import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class g extends w7 {
    private w7 j;
    private l7 k;

    g(x7 x7Var, l7 l7Var) {
        w7 w7VarA = x7Var.a();
        this.j = w7VarA;
        this.k = l7Var;
        m0(2);
        H(w7VarA);
        H(l7Var);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        environment.b4(this, this.j, this.k);
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        if (!z) {
            return q();
        }
        return "<" + q() + ">" + N() + "</" + q() + ">";
    }

    @Override // freemarker.core.z7
    String q() {
        return "#attempt";
    }

    @Override // freemarker.core.z7
    int s() {
        return 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.m;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.k;
        }
        throw new IndexOutOfBoundsException();
    }
}
