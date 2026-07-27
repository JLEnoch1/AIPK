package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class gj5 extends vd5 implements bc5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f21588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public wx4 f21589c;

    public gj5(boolean z, int i, wx4 wx4Var) {
        this.f21588b = true;
        this.f21589c = null;
        if (wx4Var instanceof lu4) {
            this.f21588b = true;
        } else {
            this.f21588b = z;
        }
        this.f21587a = i;
        if (!this.f21588b) {
            boolean z2 = wx4Var.b() instanceof xf5;
        }
        this.f21589c = wx4Var;
    }

    @Override // defpackage.bc5
    public vd5 d() {
        return this;
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (!(vd5Var instanceof gj5)) {
            return false;
        }
        gj5 gj5Var = (gj5) vd5Var;
        if (this.f21587a != gj5Var.f21587a || this.f21588b != gj5Var.f21588b) {
            return false;
        }
        wx4 wx4Var = this.f21589c;
        return wx4Var == null ? gj5Var.f21589c == null : wx4Var.b().equals(gj5Var.f21589c.b());
    }

    @Override // defpackage.pa5
    public int hashCode() {
        int i = this.f21587a;
        wx4 wx4Var = this.f21589c;
        return wx4Var != null ? i ^ wx4Var.hashCode() : i;
    }

    @Override // defpackage.vd5
    public vd5 k() {
        return new ax4(this.f21588b, this.f21587a, this.f21589c);
    }

    @Override // defpackage.vd5
    public vd5 l() {
        return new r95(this.f21588b, this.f21587a, this.f21589c);
    }

    public vd5 m() {
        wx4 wx4Var = this.f21589c;
        if (wx4Var != null) {
            return wx4Var.b();
        }
        return null;
    }

    public int n() {
        return this.f21587a;
    }

    public String toString() {
        StringBuilder sbA = ko4.a("[");
        sbA.append(this.f21587a);
        sbA.append("]");
        sbA.append(this.f21589c);
        return sbA.toString();
    }
}
