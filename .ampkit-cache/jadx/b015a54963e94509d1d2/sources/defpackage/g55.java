package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class g55 extends vd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f21454a;

    public g55(byte[] bArr) {
        this.f21454a = bArr;
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.e(24, this.f21454a);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof g55) {
            return ip4.b(this.f21454a, ((g55) vd5Var).f21454a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return ip4.d(this.f21454a);
    }

    @Override // defpackage.vd5
    public int i() {
        int length = this.f21454a.length;
        return ue5.a(length) + 1 + length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }
}
