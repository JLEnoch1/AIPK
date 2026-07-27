package defpackage;

import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes6.dex */
public class h75 extends vd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f21768a;

    public h75(long j) {
        this.f21768a = BigInteger.valueOf(j).toByteArray();
    }

    public h75(BigInteger bigInteger) {
        this.f21768a = bigInteger.toByteArray();
    }

    public h75(byte[] bArr, boolean z) {
        this.f21768a = z ? ip4.c(bArr) : bArr;
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        pd5Var.e(2, this.f21768a);
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (vd5Var instanceof h75) {
            return ip4.b(this.f21768a, ((h75) vd5Var).f21768a);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f21768a;
            if (i == bArr.length) {
                return i2;
            }
            i2 ^= (bArr[i] & 255) << (i % 4);
            i++;
        }
    }

    @Override // defpackage.vd5
    public int i() {
        return ue5.a(this.f21768a.length) + 1 + this.f21768a.length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return false;
    }

    public BigInteger m() {
        return new BigInteger(this.f21768a);
    }

    public String toString() {
        return m().toString();
    }
}
