package freemarker.core;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class s7 extends w7 {
    private f5 j;

    s7(f5 f5Var) {
        this.j = f5Var;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException {
        if (this.j == null) {
            throw new StopException(environment);
        }
        throw new StopException(environment, this.j.L(environment));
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
            sb.append("/>");
        }
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return "#stop";
    }

    @Override // freemarker.core.z7
    int s() {
        return 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.L;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        throw new IndexOutOfBoundsException();
    }
}
