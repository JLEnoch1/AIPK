package freemarker.core;

import freemarker.core.f5;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class d extends f5 {
    private static final char[] j = {'-', '*', '/', '%'};
    private final f5 g;
    private final f5 h;
    private final int i;

    d(f5 f5Var, f5 f5Var2, int i) {
        this.g = f5Var;
        this.h = f5Var2;
        this.i = i;
    }

    static freemarker.template.l d0(Environment environment, z7 z7Var, Number number, int i, Number number2) throws TemplateException {
        c cVarM = d5.m(environment, z7Var);
        try {
            if (i == 0) {
                return new SimpleNumber(cVarM.h(number, number2));
            }
            if (i == 1) {
                return new SimpleNumber(cVarM.g(number, number2));
            }
            if (i == 2) {
                return new SimpleNumber(cVarM.e(number, number2));
            }
            if (i == 3) {
                return new SimpleNumber(cVarM.f(number, number2));
            }
            if (z7Var instanceof f5) {
                throw new _MiscTemplateException((f5) z7Var, "Unknown operation: ", Integer.valueOf(i));
            }
            throw new _MiscTemplateException("Unknown operation: ", Integer.valueOf(i));
        } catch (ArithmeticException e) {
            Object[] objArr = new Object[2];
            objArr[0] = "Arithmetic operation failed";
            objArr[1] = e.getMessage() != null ? new String[]{": ", e.getMessage()} : " (see cause exception)";
            throw new _MiscTemplateException(e, environment, objArr);
        }
    }

    static char e0(int i) {
        return j[i];
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        return d0(environment, this, this.g.W(environment), this.i, this.h.W(environment));
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new d(this.g.H(str, f5Var, aVar), this.h.H(str, f5Var, aVar), this.i);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return this.f != null || (this.g.Y() && this.h.Y());
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.g.n() + ' ' + e0(this.i) + ' ' + this.h.n();
    }

    @Override // freemarker.core.z7
    String q() {
        return String.valueOf(e0(this.i));
    }

    @Override // freemarker.core.z7
    int s() {
        return 3;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.f21066c;
        }
        if (i == 1) {
            return h7.d;
        }
        if (i == 2) {
            return h7.q;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.g;
        }
        if (i == 1) {
            return this.h;
        }
        if (i == 2) {
            return Integer.valueOf(this.i);
        }
        throw new IndexOutOfBoundsException();
    }
}
