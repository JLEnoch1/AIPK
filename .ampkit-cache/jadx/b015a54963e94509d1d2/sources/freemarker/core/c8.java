package freemarker.core;

/* JADX INFO: loaded from: classes5.dex */
final class c8 extends w7 {
    final boolean j;
    final boolean k;

    c8(boolean z, boolean z2) {
        this.j = z;
        this.k = z2;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) {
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
            sb.append("/>");
        }
        return sb.toString();
    }

    @Override // freemarker.core.w7
    boolean d0(boolean z) {
        return true;
    }

    @Override // freemarker.core.z7
    String q() {
        boolean z = this.j;
        return (z && this.k) ? "#t" : z ? "#lt" : this.k ? "#rt" : "#nt";
    }

    @Override // freemarker.core.z7
    int s() {
        return 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.q;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i != 0) {
            throw new IndexOutOfBoundsException();
        }
        boolean z = this.j;
        return Integer.valueOf((z && this.k) ? 0 : z ? 1 : this.k ? 2 : 3);
    }
}
