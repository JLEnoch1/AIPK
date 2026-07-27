package freemarker.core;

import freemarker.core.f5;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class k7 extends f5 {
    final f5 g;
    final f5 h;
    final int i;

    k7(f5 f5Var, f5 f5Var2, int i) {
        this.g = f5Var;
        this.h = f5Var2;
        this.i = i;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        int iIntValue = this.g.W(environment).intValue();
        if (this.i == 2) {
            return freemarker.template.n.j(this) >= freemarker.template.n.d ? new ListableRightUnboundedRangeModel(iIntValue) : new NonListableRightUnboundedRangeModel(iIntValue);
        }
        int iIntValue2 = this.h.W(environment).intValue();
        int i = this.i;
        if (i == 3) {
            iIntValue2 += iIntValue;
        }
        return new BoundedRangeModel(iIntValue, iIntValue2, i == 0, i == 3);
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new k7(this.g.H(str, f5Var, aVar), this.h.H(str, f5Var, aVar), this.i);
    }

    @Override // freemarker.core.f5
    boolean O(Environment environment) throws TemplateException {
        throw new NonBooleanException(this, new BoundedRangeModel(0, 0, false, false), environment);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        f5 f5Var = this.h;
        return this.f != null || (this.g.Y() && (f5Var == null || f5Var.Y()));
    }

    @Override // freemarker.core.z7
    public String n() {
        f5 f5Var = this.h;
        return this.g.n() + q() + (f5Var != null ? f5Var.n() : "");
    }

    @Override // freemarker.core.z7
    String q() {
        int i = this.i;
        if (i == 0) {
            return "..";
        }
        if (i == 1) {
            return "..<";
        }
        if (i == 2) {
            return "..";
        }
        if (i == 3) {
            return "..*";
        }
        throw new BugException(this.i);
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        return h7.a(i);
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.g;
        }
        if (i == 1) {
            return this.h;
        }
        throw new IndexOutOfBoundsException();
    }
}
