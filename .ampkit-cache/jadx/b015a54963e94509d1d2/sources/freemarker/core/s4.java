package freemarker.core;

import defpackage.yo3;
import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class s4 extends w7 {
    s4(x7 x7Var) {
        n0(x7Var);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        w7[] w7VarArrL = L();
        if (w7VarArrL != null) {
            environment.a4(w7VarArrL, yo3.f28471b, null);
        }
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        if (!z) {
            return q();
        }
        return "<" + q() + ">" + N() + "</" + q() + ">";
    }

    @Override // freemarker.core.w7
    boolean d0(boolean z) {
        return M() == 0 && s() == 0;
    }

    @Override // freemarker.core.z7
    String q() {
        return "#compress";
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
