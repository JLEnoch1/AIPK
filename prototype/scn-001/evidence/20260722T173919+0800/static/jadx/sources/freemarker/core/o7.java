package freemarker.core;

import freemarker.core.z5;
import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class o7 extends w7 {
    public o7(x7 x7Var) {
        n0(x7Var);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        z5.a aVarU1 = environment.U1();
        if (aVarU1 == null) {
            throw new _MiscTemplateException(environment, q(), " without iteration in context");
        }
        if (aVarU1.h()) {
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
        return "#sep";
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
