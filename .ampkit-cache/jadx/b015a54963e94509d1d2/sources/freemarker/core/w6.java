package freemarker.core;

import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class w6 extends w7 {
    w6() {
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        return L();
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        return z ? N() : Z() == null ? "root" : q();
    }

    @Override // freemarker.core.w7
    boolean d0(boolean z) {
        return M() == 0;
    }

    @Override // freemarker.core.w7
    w7 i0(boolean z) throws ParseException {
        super.i0(z);
        return M() == 1 ? K(0) : this;
    }

    @Override // freemarker.core.z7
    String q() {
        return "#mixed_content";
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
