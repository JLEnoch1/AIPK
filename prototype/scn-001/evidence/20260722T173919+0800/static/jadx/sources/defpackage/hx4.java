package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class hx4 extends bh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f22026c;

    public hx4(boolean z, int i, byte[] bArr) {
        this.f22024a = z;
        this.f22025b = i;
        this.f22026c = fo4.c(bArr);
    }

    @Override // defpackage.wd5
    public int hashCode() {
        boolean z = this.f22024a;
        return ((z ? 1 : 0) ^ this.f22025b) ^ fo4.f(this.f22026c);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.d(this.f22024a ? 96 : 64, this.f22025b, this.f22026c);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (!(bh5Var instanceof hx4)) {
            return false;
        }
        hx4 hx4Var = (hx4) bh5Var;
        return this.f22024a == hx4Var.f22024a && this.f22025b == hx4Var.f22025b && fo4.b(this.f22026c, hx4Var.f22026c);
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f22026c.length) + wl5.c(this.f22025b) + this.f22026c.length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return this.f22024a;
    }
}
