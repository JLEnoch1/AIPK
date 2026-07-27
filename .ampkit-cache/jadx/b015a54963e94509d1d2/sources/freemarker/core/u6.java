package freemarker.core;

import defpackage.au3;
import defpackage.bu3;
import freemarker.core.f5;
import freemarker.template.TemplateException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
final class u6 extends f5 {
    private final f5 g;
    private final p6 h;

    u6(f5 f5Var, ArrayList arrayList) {
        this(f5Var, new p6(arrayList));
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof au3) {
            au3 au3Var = (au3) lVarK;
            return environment.Y().b(au3Var.exec(au3Var instanceof bu3 ? this.h.f0(environment) : this.h.g0(environment)));
        }
        if (lVarK instanceof s6) {
            return environment.r3(environment, (s6) lVarK, this.h.g, this);
        }
        throw new NonMethodException(this.g, lVarK, true, false, null, environment);
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new u6(this.g.H(str, f5Var, aVar), (p6) this.h.H(str, f5Var, aVar));
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return false;
    }

    @Override // freemarker.core.z7
    public String n() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.g.n());
        sb.append("(");
        String strN = this.h.n();
        sb.append(strN.substring(1, strN.length() - 1));
        sb.append(")");
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return "...(...)";
    }

    @Override // freemarker.core.z7
    int s() {
        return this.h.g.size() + 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.K;
        }
        if (i < s()) {
            return h7.D;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.g;
        }
        if (i < s()) {
            return this.h.g.get(i - 1);
        }
        throw new IndexOutOfBoundsException();
    }

    private u6(f5 f5Var, p6 p6Var) {
        this.g = f5Var;
        this.h = p6Var;
    }
}
