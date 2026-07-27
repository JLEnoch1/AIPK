package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class w75 extends bh5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static w75[] f27316b = new w75[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27317a;

    public w75(byte[] bArr) {
        if (bArr.length > 1) {
            byte b2 = bArr[0];
            if (b2 == 0 && (bArr[1] & 128) == 0) {
                throw new IllegalArgumentException("malformed enumerated");
            }
            if (b2 == -1 && (bArr[1] & 128) != 0) {
                throw new IllegalArgumentException("malformed enumerated");
            }
        }
        this.f27317a = fo4.c(bArr);
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return fo4.f(this.f27317a);
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.e(10, this.f27317a);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (bh5Var instanceof w75) {
            return fo4.b(this.f27317a, ((w75) bh5Var).f27317a);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        return wl5.a(this.f27317a.length) + 1 + this.f27317a.length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }
}
