package freemarker.core;

import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class u7 extends w7 {
    private p4 j;
    private final f5 k;
    private int l;

    u7(f5 f5Var, w6 w6Var) {
        this.k = f5Var;
        int iM = w6Var != null ? w6Var.M() : 0;
        m0(iM + 4);
        for (int i = 0; i < iM; i++) {
            H(w6Var.K(i));
        }
        this.l = iM;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        w7 w7Var;
        boolean zI;
        int iM = M();
        try {
            boolean z = false;
            for (int i = this.l; i < iM; i++) {
                p4 p4Var = (p4) K(i);
                if (z) {
                    zI = true;
                } else {
                    f5 f5Var = p4Var.j;
                    zI = f5Var != null ? d5.i(this.k, 1, "case==", f5Var, f5Var, environment) : false;
                }
                if (zI) {
                    environment.W3(p4Var);
                    z = true;
                }
            }
            if (z || (w7Var = this.j) == null) {
                return null;
            }
            environment.W3(w7Var);
            return null;
        } catch (BreakOrContinueException unused) {
            return null;
        }
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append(q());
        sb.append(' ');
        sb.append(this.k.n());
        if (z) {
            sb.append('>');
            int iM = M();
            for (int i = 0; i < iM; i++) {
                sb.append(K(i).n());
            }
            sb.append("</");
            sb.append(q());
            sb.append('>');
        }
        return sb.toString();
    }

    @Override // freemarker.core.w7
    w7 i0(boolean z) throws ParseException {
        w7 w7VarI0 = super.i0(z);
        int iM = M();
        int i = 0;
        while (i < iM && !(K(i) instanceof p4)) {
            i++;
        }
        this.l = i;
        return w7VarI0;
    }

    void p0(p4 p4Var) {
        if (p4Var.j == null) {
            this.j = p4Var;
        }
        H(p4Var);
    }

    @Override // freemarker.core.z7
    String q() {
        return "#switch";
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
            return this.k;
        }
        throw new IndexOutOfBoundsException();
    }
}
