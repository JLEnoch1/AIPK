package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class mw2 extends m02 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f24413c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;

    public mw2(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        super(i5, i6);
        if (i3 + i5 > i || i4 + i6 > i2) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f24413c = bArr;
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        if (z) {
            i(i5, i6);
        }
    }

    private void i(int i, int i2) {
        byte[] bArr = this.f24413c;
        int i3 = (this.g * this.d) + this.f;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = (i / 2) + i3;
            int i6 = (i3 + i) - 1;
            int i7 = i3;
            while (i7 < i5) {
                byte b2 = bArr[i7];
                bArr[i7] = bArr[i6];
                bArr[i6] = b2;
                i7++;
                i6--;
            }
            i4++;
            i3 += this.d;
        }
    }

    @Override // defpackage.m02
    public m02 a(int i, int i2, int i3, int i4) {
        return new mw2(this.f24413c, this.d, this.e, this.f + i, this.g + i2, i3, i4, false);
    }

    @Override // defpackage.m02
    public byte[] c() {
        int iE = e();
        int iB = b();
        int i = this.d;
        if (iE == i && iB == this.e) {
            return this.f24413c;
        }
        int i2 = iE * iB;
        byte[] bArr = new byte[i2];
        int i3 = (this.g * i) + this.f;
        if (iE == i) {
            System.arraycopy(this.f24413c, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < iB; i4++) {
            System.arraycopy(this.f24413c, i3, bArr, i4 * iE, iE);
            i3 += this.d;
        }
        return bArr;
    }

    @Override // defpackage.m02
    public byte[] d(int i, byte[] bArr) {
        if (i < 0 || i >= b()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i);
        }
        int iE = e();
        if (bArr == null || bArr.length < iE) {
            bArr = new byte[iE];
        }
        System.arraycopy(this.f24413c, ((i + this.g) * this.d) + this.f, bArr, 0, iE);
        return bArr;
    }
}
