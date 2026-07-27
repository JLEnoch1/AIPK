package freemarker.core;

import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class t4 extends w7 {
    final f5 j;
    private final int k;

    t4(f5 f5Var, x7 x7Var, int i) {
        this.j = f5Var;
        n0(x7Var);
        this.k = i;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        f5 f5Var = this.j;
        if (f5Var == null || f5Var.O(environment)) {
            return L();
        }
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append(q());
        if (this.j != null) {
            sb.append(' ');
            sb.append(this.j.n());
        }
        if (z) {
            sb.append(">");
            sb.append(N());
            if (!(Z() instanceof t5)) {
                sb.append("</#if>");
            }
        }
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        int i = this.k;
        if (i == 1) {
            return "#else";
        }
        if (i == 0) {
            return "#if";
        }
        if (i == 2) {
            return "#elseif";
        }
        throw new BugException("Unknown type");
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.o;
        }
        if (i == 1) {
            return h7.q;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        if (i == 1) {
            return Integer.valueOf(this.k);
        }
        throw new IndexOutOfBoundsException();
    }
}
