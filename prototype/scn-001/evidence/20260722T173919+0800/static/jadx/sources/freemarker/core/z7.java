package freemarker.core;

import freemarker.template.Template;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class z7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Template f21201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f21202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f21203c;
    int d;
    int e;

    final void A(Template template, z7 z7Var, z7 z7Var2) {
        z(template, z7Var.f21202b, z7Var.f21203c, z7Var2.d, z7Var2.e);
    }

    final void B(Template template, z7 z7Var, Token token) {
        z(template, z7Var.f21202b, z7Var.f21203c, token.endColumn, token.endLine);
    }

    final void C(Template template, Token token, z7 z7Var) {
        z(template, token.beginColumn, token.beginLine, z7Var.d, z7Var.e);
    }

    final void D(Template template, Token token, Token token2) {
        z(template, token.beginColumn, token.beginLine, token2.endColumn, token2.endLine);
    }

    final void E(Template template, Token token, Token token2, x7 x7Var) {
        w7 w7VarD = x7Var.d();
        if (w7VarD != null) {
            C(template, token, w7VarD);
        } else {
            D(template, token, token2);
        }
    }

    z7 e(z7 z7Var) {
        this.f21201a = z7Var.f21201a;
        this.f21202b = z7Var.f21202b;
        this.f21203c = z7Var.f21203c;
        this.d = z7Var.d;
        this.e = z7Var.e;
        return this;
    }

    public final int g() {
        return this.f21202b;
    }

    public final int h() {
        return this.f21203c;
    }

    public abstract String n();

    public final int o() {
        return this.d;
    }

    public final int p() {
        return this.e;
    }

    abstract String q();

    abstract int s();

    abstract h7 t(int i);

    public String toString() {
        String strV;
        try {
            strV = v();
        } catch (Exception unused) {
            strV = null;
        }
        return strV != null ? strV : n();
    }

    abstract Object u(int i);

    public final String v() {
        Template template = this.f21201a;
        String strC2 = template != null ? template.c2(this.f21202b, this.f21203c, this.d, this.e) : null;
        return strC2 != null ? strC2 : n();
    }

    public String w() {
        return k8.f(this.f21201a, this.f21203c, this.f21202b);
    }

    public String x() {
        return w();
    }

    public Template y() {
        return this.f21201a;
    }

    void z(Template template, int i, int i2, int i3, int i4) {
        this.f21201a = template;
        this.f21202b = i;
        this.f21203c = i2;
        this.d = i3;
        this.e = i4;
    }
}
