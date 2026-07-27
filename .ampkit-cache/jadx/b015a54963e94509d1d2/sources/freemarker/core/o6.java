package freemarker.core;

import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class o6 extends w7 {
    private final z5 j;
    private final b5 k;

    public o6(z5 z5Var, b5 b5Var) {
        m0(2);
        H(z5Var);
        H(b5Var);
        this.j = z5Var;
        this.k = b5Var;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        if (this.j.p0(environment)) {
            return null;
        }
        return this.k.F(environment);
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        if (!z) {
            return q();
        }
        StringBuilder sb = new StringBuilder();
        int iM = M();
        for (int i = 0; i < iM; i++) {
            sb.append(K(i).J(z));
        }
        sb.append("</#list>");
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return "#list-#else-container";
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
