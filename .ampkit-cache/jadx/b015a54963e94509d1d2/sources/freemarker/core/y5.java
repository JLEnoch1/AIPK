package freemarker.core;

import defpackage.yi4;
import freemarker.core.z5;
import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class y5 extends w7 {
    private final String j;
    private final String k;

    y5(String str, String str2, x7 x7Var) {
        this.j = str;
        this.k = str2;
        n0(x7Var);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        z5.a aVarU1 = environment.U1();
        if (aVarU1 == null) {
            throw new _MiscTemplateException(environment, q(), " without iteration in context");
        }
        aVarU1.j(environment, L(), this.j, this.k);
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append(q());
        sb.append(" as ");
        sb.append(yi4.e(this.j));
        if (this.k != null) {
            sb.append(", ");
            sb.append(yi4.e(this.k));
        }
        if (z) {
            sb.append('>');
            sb.append(N());
            sb.append("</");
            sb.append(q());
            sb.append('>');
        }
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return "#items";
    }

    @Override // freemarker.core.z7
    int s() {
        return this.k != null ? 2 : 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            if (this.j != null) {
                return h7.u;
            }
            throw new IndexOutOfBoundsException();
        }
        if (i != 1) {
            throw new IndexOutOfBoundsException();
        }
        if (this.k != null) {
            return h7.u;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            String str = this.j;
            if (str != null) {
                return str;
            }
            throw new IndexOutOfBoundsException();
        }
        if (i != 1) {
            throw new IndexOutOfBoundsException();
        }
        String str2 = this.k;
        if (str2 != null) {
            return str2;
        }
        throw new IndexOutOfBoundsException();
    }
}
