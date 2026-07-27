package z3;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f14772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14773b = 0;

    b(int i6) {
        this.f14772a = new byte[i6];
    }

    private void c(int i6, boolean z5) {
        this.f14772a[i6] = z5 ? (byte) 1 : (byte) 0;
    }

    void a(boolean z5, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            int i8 = this.f14773b;
            this.f14773b = i8 + 1;
            c(i8, z5);
        }
    }

    byte[] b(int i6) {
        int length = this.f14772a.length * i6;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < length; i7++) {
            bArr[i7] = this.f14772a[i7 / i6];
        }
        return bArr;
    }
}
