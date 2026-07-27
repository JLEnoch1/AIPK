package freemarker.core;

import defpackage.ap2;
import defpackage.ij4;
import defpackage.iq3;
import defpackage.j12;
import defpackage.zt3;
import freemarker.template.TemplateException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes5.dex */
final class y4 extends w5 {
    private final f5 j;
    private final f5 k;
    private final ap2 l;
    private final j12 m;
    private final boolean n;

    y4(f5 f5Var, f5 f5Var2, ap2 ap2Var, boolean z) {
        this.j = f5Var;
        this.k = f5Var2;
        this.l = ap2Var;
        this.m = (j12) (ap2Var instanceof j12 ? ap2Var : null);
        this.n = z;
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        Object objP0 = p0(environment);
        Writer writerK2 = environment.K2();
        if (objP0 instanceof String) {
            String str = (String) objP0;
            if (this.n) {
                this.m.o(str, writerK2);
                return null;
            }
            writerK2.write(str);
            return null;
        }
        zt3 zt3Var = (zt3) objP0;
        j12 j12VarF = zt3Var.f();
        ap2 ap2Var = this.l;
        if (j12VarF == ap2Var || ap2Var.c()) {
            j12VarF.n(zt3Var, writerK2);
            return null;
        }
        String strJ = j12VarF.j(zt3Var);
        if (strJ == null) {
            throw new _TemplateModelException(this.k, "The value to print is in ", new ij4(j12VarF), " format, which differs from the current output format, ", new ij4(this.l), ". Format conversion wasn't possible.");
        }
        ap2 ap2Var2 = this.l;
        if (ap2Var2 instanceof j12) {
            ((j12) ap2Var2).o(strJ, writerK2);
            return null;
        }
        writerK2.write(strJ);
        return null;
    }

    @Override // freemarker.core.w7
    boolean a0() {
        return true;
    }

    @Override // freemarker.core.w7
    boolean c0() {
        return true;
    }

    @Override // freemarker.core.w5
    protected Object p0(Environment environment) throws TemplateException {
        return d5.e(this.k.K(environment), this.k, null, environment);
    }

    @Override // freemarker.core.z7
    String q() {
        return "${...}";
    }

    @Override // freemarker.core.w5
    protected String q0(boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        int iO = y().o();
        sb.append(iO != 22 ? "${" : "[=");
        String strN = this.j.n();
        if (z2) {
            strN = iq3.b(strN, '\"');
        }
        sb.append(strN);
        sb.append(iO != 22 ? "}" : "]");
        if (!z && this.j != this.k) {
            sb.append(" auto-escaped");
        }
        return sb.toString();
    }

    @Override // freemarker.core.z7
    int s() {
        return 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.E;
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
