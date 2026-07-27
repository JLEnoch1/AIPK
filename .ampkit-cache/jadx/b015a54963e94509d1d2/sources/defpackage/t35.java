package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class t35 extends vd5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static t35[] f26377b = new t35[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f26378a;

    public t35(byte[] bArr) {
        this.f26378a = bArr;
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.e(10, this.f26378a);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof t35) {
            return ip4.b(this.f26378a, ((t35) vd5Var).f26378a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return ip4.d(this.f26378a);
    }

    @Override // defpackage.vd5
    public int i() {
        return ue5.a(this.f26378a.length) + 1 + this.f26378a.length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }
}
