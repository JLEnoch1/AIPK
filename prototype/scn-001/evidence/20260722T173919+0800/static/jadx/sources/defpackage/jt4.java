package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class jt4 extends vd5 implements yh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f23162a;

    public jt4(byte[] bArr) {
        this.f23162a = bArr;
    }

    @Override // defpackage.yh5
    public String c() {
        return lx4.b(this.f23162a);
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.e(20, this.f23162a);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof jt4) {
            return ip4.b(this.f23162a, ((jt4) vd5Var).f23162a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return ip4.d(this.f23162a);
    }

    @Override // defpackage.vd5
    public int i() {
        return ue5.a(this.f23162a.length) + 1 + this.f23162a.length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public String toString() {
        return lx4.b(this.f23162a);
    }
}
