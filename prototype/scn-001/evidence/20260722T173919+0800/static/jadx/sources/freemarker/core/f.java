package freemarker.core;

import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class f extends w7 {
    private int j;
    private f5 k;

    f(int i) {
        this.j = i;
        m0(1);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        return L();
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append(e.p0(this.j));
        if (z) {
            sb.append(' ');
            int iM = M();
            for (int i = 0; i < iM; i++) {
                if (i != 0) {
                    sb.append(", ");
                }
                sb.append(((e) K(i)).n());
            }
        } else {
            sb.append("-container");
        }
        if (this.k != null) {
            sb.append(" in ");
            sb.append(this.k.n());
        }
        if (z) {
            sb.append(">");
        }
        return sb.toString();
    }

    void p0(e eVar) {
        H(eVar);
    }

    @Override // freemarker.core.z7
    String q() {
        return e.p0(this.j);
    }

    void q0(f5 f5Var) {
        this.k = f5Var;
        int iM = M();
        for (int i = 0; i < iM; i++) {
            ((e) K(i)).s0(f5Var);
        }
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.k;
        }
        if (i != 1) {
            return null;
        }
        return h7.l;
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return Integer.valueOf(this.j);
        }
        if (i != 1) {
            return null;
        }
        return this.k;
    }
}
