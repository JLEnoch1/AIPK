package freemarker.core;

import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class t5 extends w7 {
    t5(t4 t4Var) {
        m0(1);
        p0(t4Var);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        int iM = M();
        for (int i = 0; i < iM; i++) {
            t4 t4Var = (t4) K(i);
            f5 f5Var = t4Var.j;
            environment.I3(t4Var);
            if (f5Var == null || f5Var.O(environment)) {
                return t4Var.L();
            }
        }
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        if (!z) {
            return q();
        }
        StringBuilder sb = new StringBuilder();
        int iM = M();
        for (int i = 0; i < iM; i++) {
            sb.append(((t4) K(i)).J(z));
        }
        sb.append("</#if>");
        return sb.toString();
    }

    @Override // freemarker.core.w7
    w7 i0(boolean z) throws ParseException {
        if (M() != 1) {
            return super.i0(z);
        }
        t4 t4Var = (t4) K(0);
        t4Var.A(y(), t4Var, this);
        return t4Var.i0(z);
    }

    void p0(t4 t4Var) {
        H(t4Var);
    }

    @Override // freemarker.core.z7
    String q() {
        return "#if-#elseif-#else-container";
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
