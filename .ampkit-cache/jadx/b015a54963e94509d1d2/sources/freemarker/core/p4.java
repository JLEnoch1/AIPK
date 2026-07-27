package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
final class p4 extends w7 {
    f5 j;

    p4(f5 f5Var, x7 x7Var) {
        this.j = f5Var;
        n0(x7Var);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) {
        return L();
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
            sb.append('>');
            sb.append(N());
        }
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return this.j != null ? "#case" : "#default";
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
            return Integer.valueOf(this.j != null ? 0 : 1);
        }
        throw new IndexOutOfBoundsException();
    }
}
