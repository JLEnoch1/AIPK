package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class f55 extends vd5 implements yh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f20704a;

    public f55(byte[] bArr) {
        this.f20704a = bArr;
    }

    @Override // defpackage.yh5
    public String c() {
        return lx4.b(this.f20704a);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.e(26, this.f20704a);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof f55) {
            return ip4.b(this.f20704a, ((f55) vd5Var).f20704a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return ip4.d(this.f20704a);
    }

    @Override // defpackage.vd5
    public int i() {
        return ue5.a(this.f20704a.length) + 1 + this.f20704a.length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public String toString() {
        return lx4.b(this.f20704a);
    }
}
