package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class pg5 extends vd5 implements yh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f25243a;

    public pg5(byte[] bArr) {
        this.f25243a = bArr;
    }

    @Override // defpackage.yh5
    public String c() {
        return lx4.b(this.f25243a);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.e(18, this.f25243a);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof pg5) {
            return ip4.b(this.f25243a, ((pg5) vd5Var).f25243a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return ip4.d(this.f25243a);
    }

    @Override // defpackage.vd5
    public int i() {
        return ue5.a(this.f25243a.length) + 1 + this.f25243a.length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public String toString() {
        return lx4.b(this.f25243a);
    }
}
