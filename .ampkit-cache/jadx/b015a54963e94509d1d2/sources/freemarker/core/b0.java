package freemarker.core;

import freemarker.core.f5;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
abstract class b0 extends r7 {
    b0() {
    }

    @Override // freemarker.core.o, freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        f5 f5VarI = super.I(str, f5Var, aVar);
        r0(f5VarI, str, f5Var, aVar);
        return f5VarI;
    }

    @Override // freemarker.core.o, freemarker.core.z7
    public String n() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.n());
        sb.append("(");
        List<f5> listT0 = t0();
        int size = listT0.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(listT0.get(i).n());
        }
        sb.append(")");
        return sb.toString();
    }

    abstract void p0(List<f5> list, Token token, Token token2) throws ParseException;

    @Override // freemarker.core.o, freemarker.core.z7
    String q() {
        return super.q() + "(...)";
    }

    protected final void q0(r6 r6Var, int i) throws ParseException {
        int size = r6Var.d0().c().size();
        if (size != i) {
            StringBuilder sb = new StringBuilder();
            sb.append("?");
            sb.append(this.h);
            sb.append("(...) parameter lambda expression must declare exactly ");
            sb.append(i);
            sb.append(" parameter");
            sb.append(i > 1 ? "s" : "");
            sb.append(", but it declared ");
            sb.append(size);
            sb.append(".");
            throw new ParseException(sb.toString(), r6Var);
        }
    }

    protected abstract void r0(f5 f5Var, String str, f5 f5Var2, f5.a aVar);

    @Override // freemarker.core.o, freemarker.core.z7
    int s() {
        return super.s() + u0();
    }

    protected abstract f5 s0(int i);

    @Override // freemarker.core.o, freemarker.core.z7
    h7 t(int i) {
        int iS = super.s();
        if (i < iS) {
            return super.t(i);
        }
        if (i - iS < u0()) {
            return h7.D;
        }
        throw new IndexOutOfBoundsException();
    }

    protected abstract List<f5> t0();

    @Override // freemarker.core.o, freemarker.core.z7
    Object u(int i) {
        int iS = super.s();
        return i < iS ? super.u(i) : s0(i - iS);
    }

    protected abstract int u0();

    protected boolean v0() {
        return false;
    }

    protected final ParseException w0(String str, Token token, Token token2) {
        return new ParseException("?" + this.h + "(...) " + str + " parameters", y(), token.beginLine, token.beginColumn, token2.endLine, token2.endColumn);
    }
}
