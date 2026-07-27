package freemarker.core;

import com.xiaomi.mipush.sdk.Constants;
import defpackage.lu3;
import freemarker.core.f5;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class d8 extends f5 {
    private static final Integer i = -1;
    private final f5 g;
    private final boolean h;

    d8(f5 f5Var, boolean z) {
        this.g = f5Var;
        this.h = z;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        try {
            lu3 lu3Var = (lu3) lVarK;
            if (!this.h) {
                return lu3Var;
            }
            this.g.G(lu3Var, environment);
            return new SimpleNumber(c.e.g(i, lu3Var.getAsNumber()));
        } catch (ClassCastException unused) {
            throw new NonNumericalException(this.g, lVarK, environment);
        }
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new d8(this.g.H(str, f5Var, aVar), this.h);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return this.g.Y();
    }

    @Override // freemarker.core.z7
    public String n() {
        return (this.h ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : "+") + this.g.n();
    }

    @Override // freemarker.core.z7
    String q() {
        return this.h ? "-..." : "+...";
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i2) {
        if (i2 == 0) {
            return h7.d;
        }
        if (i2 == 1) {
            return h7.q;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i2) {
        if (i2 == 0) {
            return this.g;
        }
        if (i2 == 1) {
            return Integer.valueOf(!this.h ? 1 : 0);
        }
        throw new IndexOutOfBoundsException();
    }
}
