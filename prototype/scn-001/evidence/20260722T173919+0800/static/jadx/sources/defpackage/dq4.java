package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class dq4 extends vd5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f20245b = {-1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f20246c = {0};
    public static final dq4 d = new dq4(false);
    public static final dq4 e = new dq4(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f20247a;

    public dq4(boolean z) {
        this.f20247a = z ? f20245b : f20246c;
    }

    public dq4(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("byte value should have 1 byte in it");
        }
        byte b2 = bArr[0];
        if (b2 == 0) {
            this.f20247a = f20246c;
        } else if ((b2 & 255) == 255) {
            this.f20247a = f20245b;
        } else {
            this.f20247a = ip4.c(bArr);
        }
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.e(1, this.f20247a);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        return (vd5Var instanceof dq4) && this.f20247a[0] == ((dq4) vd5Var).f20247a[0];
    }

    @Override // defpackage.pa5
    public int hashCode() {
        return this.f20247a[0];
    }

    @Override // defpackage.vd5
    public int i() {
        return 3;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public String toString() {
        return this.f20247a[0] != 0 ? "TRUE" : "FALSE";
    }
}
