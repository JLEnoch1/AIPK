package freemarker.core;

import defpackage.j12;
import freemarker.core.Environment;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes5.dex */
final class j extends w7 {
    private final String j;
    private final f5 k;
    private final int l;
    private final j12<?> m;

    j(x7 x7Var, String str, int i, f5 f5Var, j12<?> j12Var) {
        n0(x7Var);
        this.j = str;
        this.k = f5Var;
        this.l = i;
        this.m = j12Var;
    }

    private freemarker.template.l p0(String str) throws TemplateModelException {
        j12<?> j12Var = this.m;
        return j12Var == null ? new SimpleScalar(str) : j12Var.g(str);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        freemarker.template.l lVarP0;
        w7[] w7VarArrL = L();
        if (w7VarArrL != null) {
            StringWriter stringWriter = new StringWriter();
            environment.Z3(w7VarArrL, stringWriter);
            lVarP0 = p0(stringWriter.toString());
        } else {
            lVarP0 = p0("");
        }
        f5 f5Var = this.k;
        if (f5Var != null) {
            ((Environment.Namespace) f5Var.K(environment)).put(this.j, lVarP0);
            return null;
        }
        int i = this.l;
        if (i == 1) {
            environment.S3(this.j, lVarP0);
            return null;
        }
        if (i == 3) {
            environment.N3(this.j, lVarP0);
            return null;
        }
        if (i != 2) {
            throw new BugException("Unhandled scope");
        }
        environment.P3(this.j, lVarP0);
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("<");
        }
        sb.append(q());
        sb.append(' ');
        sb.append(this.j);
        if (this.k != null) {
            sb.append(" in ");
            sb.append(this.k.n());
        }
        if (z) {
            sb.append('>');
            sb.append(N());
            sb.append("</");
            sb.append(q());
            sb.append('>');
        } else {
            sb.append(" = .nested_output");
        }
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return e.p0(this.l);
    }

    @Override // freemarker.core.z7
    int s() {
        return 3;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.h;
        }
        if (i == 1) {
            return h7.k;
        }
        if (i == 2) {
            return h7.l;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        if (i == 1) {
            return Integer.valueOf(this.l);
        }
        if (i == 2) {
            return this.k;
        }
        throw new IndexOutOfBoundsException();
    }
}
