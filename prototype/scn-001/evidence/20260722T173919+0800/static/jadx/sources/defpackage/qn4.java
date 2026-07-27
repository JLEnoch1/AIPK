package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class qn4 extends bh5 implements zg5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f25644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l65 f25645c;

    public qn4(boolean z, int i, l65 l65Var) {
        this.f25644b = true;
        this.f25645c = null;
        if (l65Var instanceof n55) {
            this.f25644b = true;
        } else {
            this.f25644b = z;
        }
        this.f25643a = i;
        if (this.f25644b) {
            this.f25645c = l65Var;
        } else {
            boolean z2 = l65Var.b() instanceof tj5;
            this.f25645c = l65Var;
        }
    }

    @Override // defpackage.zg5
    public bh5 d() {
        return this;
    }

    @Override // defpackage.wd5
    public int hashCode() {
        int i = this.f25643a;
        l65 l65Var = this.f25645c;
        return l65Var != null ? i ^ l65Var.hashCode() : i;
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (!(bh5Var instanceof qn4)) {
            return false;
        }
        qn4 qn4Var = (qn4) bh5Var;
        if (this.f25643a != qn4Var.f25643a || this.f25644b != qn4Var.f25644b) {
            return false;
        }
        l65 l65Var = this.f25645c;
        return l65Var == null ? qn4Var.f25645c == null : l65Var.b().equals(qn4Var.f25645c.b());
    }

    @Override // defpackage.bh5
    public bh5 m() {
        return new t75(this.f25644b, this.f25643a, this.f25645c);
    }

    @Override // defpackage.bh5
    public bh5 n() {
        return new uf5(this.f25644b, this.f25643a, this.f25645c);
    }

    public bh5 o() {
        l65 l65Var = this.f25645c;
        if (l65Var != null) {
            return l65Var.b();
        }
        return null;
    }

    public int p() {
        return this.f25643a;
    }

    public String toString() {
        StringBuilder sbA = ko4.a("[");
        sbA.append(this.f25643a);
        sbA.append("]");
        sbA.append(this.f25645c);
        return sbA.toString();
    }
}
