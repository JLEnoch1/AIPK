package s3;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f13538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13540c;

    public c(byte[] bArr) {
        this.f13538a = bArr;
    }

    public int a() {
        return ((this.f13538a.length - this.f13539b) * 8) - this.f13540c;
    }

    public int b(int i6) {
        if (i6 <= 0 || i6 > 32 || i6 > a()) {
            throw new IllegalArgumentException(String.valueOf(i6));
        }
        int i7 = this.f13540c;
        int i8 = 0;
        if (i7 > 0) {
            int i9 = 8 - i7;
            int i10 = i6 < i9 ? i6 : i9;
            int i11 = i9 - i10;
            byte[] bArr = this.f13538a;
            int i12 = this.f13539b;
            int i13 = (((255 >> (8 - i10)) << i11) & bArr[i12]) >> i11;
            i6 -= i10;
            int i14 = i7 + i10;
            this.f13540c = i14;
            if (i14 == 8) {
                this.f13540c = 0;
                this.f13539b = i12 + 1;
            }
            i8 = i13;
        }
        if (i6 <= 0) {
            return i8;
        }
        while (i6 >= 8) {
            int i15 = i8 << 8;
            byte[] bArr2 = this.f13538a;
            int i16 = this.f13539b;
            i8 = (bArr2[i16] & 255) | i15;
            this.f13539b = i16 + 1;
            i6 -= 8;
        }
        if (i6 <= 0) {
            return i8;
        }
        int i17 = 8 - i6;
        int i18 = (i8 << i6) | ((((255 >> i17) << i17) & this.f13538a[this.f13539b]) >> i17);
        this.f13540c += i6;
        return i18;
    }
}
