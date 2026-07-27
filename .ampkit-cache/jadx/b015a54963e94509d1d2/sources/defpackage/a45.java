package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class a45 extends bh5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f1170b = {-1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f1171c = {0};
    public static final a45 d = new a45(false);
    public static final a45 e = new a45(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f1172a;

    public a45(byte[] bArr) {
        if (bArr.length != 1) {
            throw new IllegalArgumentException("byte value should have 1 byte in it");
        }
        byte b2 = bArr[0];
        if (b2 == 0) {
            this.f1172a = f1171c;
        } else if ((b2 & 255) == 255) {
            this.f1172a = f1170b;
        } else {
            this.f1172a = fo4.c(bArr);
        }
    }

    @Override // defpackage.wd5
    public int hashCode() {
        return this.f1172a[0];
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        tg5Var.e(1, this.f1172a);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        return (bh5Var instanceof a45) && this.f1172a[0] == ((a45) bh5Var).f1172a[0];
    }

    @Override // defpackage.bh5
    public int k() {
        return 3;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return false;
    }

    public String toString() {
        return this.f1172a[0] != 0 ? "TRUE" : "FALSE";
    }

    public a45(boolean z) {
        this.f1172a = z ? f1170b : f1171c;
    }
}
