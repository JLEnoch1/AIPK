package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class se5 extends vd5 implements yh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f26171a;

    public se5(byte[] bArr) {
        this.f26171a = bArr;
    }

    @Override // defpackage.yh5
    public String c() {
        return lx4.b(this.f26171a);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.e(22, this.f26171a);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof se5) {
            return ip4.b(this.f26171a, ((se5) vd5Var).f26171a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return ip4.d(this.f26171a);
    }

    @Override // defpackage.vd5
    public int i() {
        return ue5.a(this.f26171a.length) + 1 + this.f26171a.length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public String toString() {
        return lx4.b(this.f26171a);
    }
}
