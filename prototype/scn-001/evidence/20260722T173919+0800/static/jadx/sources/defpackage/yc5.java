package defpackage;

import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public class yc5 extends bh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28378a;

    public yc5(long j) {
        this.f28378a = BigInteger.valueOf(j).toByteArray();
    }

    @Override // defpackage.wd5
    public int hashCode() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.f28378a;
            if (i == bArr.length) {
                return i2;
            }
            i2 ^= (bArr[i] & 255) << (i % 4);
            i++;
        }
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.e(2, this.f28378a);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof yc5) {
            return fo4.b(this.f28378a, ((yc5) bh5Var).f28378a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f28378a.length) + 1 + this.f28378a.length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public BigInteger o() {
        return new BigInteger(this.f28378a);
    }

    public String toString() {
        return o().toString();
    }

    public yc5(BigInteger bigInteger) {
        this.f28378a = bigInteger.toByteArray();
    }

    public yc5(byte[] bArr, boolean z) {
        this.f28378a = z ? fo4.c(bArr) : bArr;
    }
}
