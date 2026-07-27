package c1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f3288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3291d;

    public b0(byte[] bArr) {
        this.f3288a = bArr;
        this.f3289b = bArr.length;
    }

    private void a() {
        int i6;
        int i7 = this.f3290c;
        com.google.android.exoplayer2.util.a.g(i7 >= 0 && (i7 < (i6 = this.f3289b) || (i7 == i6 && this.f3291d == 0)));
    }

    public int b() {
        return (this.f3290c * 8) + this.f3291d;
    }

    public boolean c() {
        boolean z5 = (((this.f3288a[this.f3290c] & 255) >> this.f3291d) & 1) == 1;
        e(1);
        return z5;
    }

    public int d(int i6) {
        int i7 = this.f3290c;
        int iMin = Math.min(i6, 8 - this.f3291d);
        int i8 = i7 + 1;
        int i9 = ((this.f3288a[i7] & 255) >> this.f3291d) & (255 >> (8 - iMin));
        while (iMin < i6) {
            i9 |= (this.f3288a[i8] & 255) << iMin;
            iMin += 8;
            i8++;
        }
        int i10 = i9 & ((-1) >>> (32 - i6));
        e(i6);
        return i10;
    }

    public void e(int i6) {
        int i7 = i6 / 8;
        int i8 = this.f3290c + i7;
        this.f3290c = i8;
        int i9 = this.f3291d + (i6 - (i7 * 8));
        this.f3291d = i9;
        if (i9 > 7) {
            this.f3290c = i8 + 1;
            this.f3291d = i9 - 8;
        }
        a();
    }
}
