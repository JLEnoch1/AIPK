package freemarker.core;

import defpackage.yi4;
import freemarker.core.f5;
import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class c5 extends w7 {
    private final String j;
    private final f5 k;
    private f5 l;

    c5(String str, f5 f5Var, f5 f5Var2) {
        this.j = str;
        this.k = f5Var;
        this.l = f5Var2;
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
        sb.append(q());
        sb.append(' ');
        sb.append(yi4.e(this.j));
        sb.append(" as ");
        sb.append(this.k.n());
        if (z) {
            sb.append('>');
            sb.append(N());
            sb.append("</");
            sb.append(q());
            sb.append('>');
        }
        return sb.toString();
    }

    f5 p0(f5 f5Var) {
        return this.l.H(this.j, f5Var, new f5.a());
    }

    @Override // freemarker.core.z7
    String q() {
        return "#escape";
    }

    void q0(x7 x7Var) {
        n0(x7Var);
        this.l = null;
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.r;
        }
        if (i == 1) {
            return h7.s;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        if (i == 1) {
            return this.k;
        }
        throw new IndexOutOfBoundsException();
    }
}
