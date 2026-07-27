package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wa4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f27341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f27343c;
    private int d;

    public wa4(byte[] bArr) {
        this.f27341a = bArr;
        this.f27342b = bArr.length;
    }

    private void a() {
        int i;
        int i2 = this.f27343c;
        mf.g(i2 >= 0 && (i2 < (i = this.f27342b) || (i2 == i && this.d == 0)));
    }

    public int b() {
        return (this.f27343c * 8) + this.d;
    }

    public boolean c() {
        boolean z = (((this.f27341a[this.f27343c] & 255) >> this.d) & 1) == 1;
        e(1);
        return z;
    }

    public int d(int i) {
        int i2 = this.f27343c;
        int iMin = Math.min(i, 8 - this.d);
        int i3 = i2 + 1;
        int i4 = ((this.f27341a[i2] & 255) >> this.d) & (255 >> (8 - iMin));
        while (iMin < i) {
            i4 |= (this.f27341a[i3] & 255) << iMin;
            iMin += 8;
            i3++;
        }
        int i5 = i4 & ((-1) >>> (32 - i));
        e(i);
        return i5;
    }

    public void e(int i) {
        int i2 = i / 8;
        int i3 = this.f27343c + i2;
        this.f27343c = i3;
        int i4 = this.d + (i - (i2 * 8));
        this.d = i4;
        if (i4 > 7) {
            this.f27343c = i3 + 1;
            this.d = i4 - 8;
        }
        a();
    }
}
