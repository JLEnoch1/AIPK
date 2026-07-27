package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class uj5 extends vd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f26815a;

    public uj5(byte[] bArr) {
        this.f26815a = bArr;
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.b(23);
        int length = this.f26815a.length;
        pd5Var.i(length);
        for (int i = 0; i != length; i++) {
            pd5Var.b(this.f26815a[i]);
        }
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof uj5) {
            return ip4.b(this.f26815a, ((uj5) vd5Var).f26815a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return ip4.d(this.f26815a);
    }

    @Override // defpackage.vd5
    public int i() {
        int length = this.f26815a.length;
        return ue5.a(length) + 1 + length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public String toString() {
        return lx4.b(this.f26815a);
    }
}
