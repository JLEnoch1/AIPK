package freemarker.core;

import defpackage.r90;
import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class w4 extends w7 {
    public w4(w7 w7Var) {
        H(w7Var);
        e(w7Var);
    }

    @Override // freemarker.core.w7
    protected w7[] F(Environment environment) throws TemplateException, IOException {
        if (r90.d(environment, y().d2(), K(0).h())) {
            throw new StopException(environment, "Stopped by debugger");
        }
        return K(0).F(environment);
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        if (!z) {
            return "debug break";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("<#-- ");
        sb.append("debug break");
        if (M() == 0) {
            sb.append(" /-->");
        } else {
            sb.append(" -->");
            sb.append(K(0).n());
            sb.append("<#--/ debug break -->");
        }
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return "#debug_break";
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
