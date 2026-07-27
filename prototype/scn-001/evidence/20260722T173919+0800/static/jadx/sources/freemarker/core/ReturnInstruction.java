package freemarker.core;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
public final class ReturnInstruction extends w7 {
    private f5 j;

    public static class Return extends FlowControlException {
        static final Return INSTANCE = new Return();

        private Return() {
        }
    }

    ReturnInstruction(f5 f5Var) {
        this.j = f5Var;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException {
        f5 f5Var = this.j;
        if (f5Var != null) {
            environment.O3(f5Var.K(environment));
        }
        if (g0() == null && (Z() instanceof s6)) {
            return null;
        }
        throw Return.INSTANCE;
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
        return "#return";
    }

    @Override // freemarker.core.z7
    int s() {
        return 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.p;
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
