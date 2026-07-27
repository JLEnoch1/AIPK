package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class j33 extends m02 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f22934c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;

    public j33(int i, int i2, int[] iArr) {
        super(i, i2);
        this.d = i;
        this.e = i2;
        this.f = 0;
        this.g = 0;
        int i3 = i * i2;
        this.f22934c = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iArr[i4];
            this.f22934c[i4] = (byte) (((((i5 >> 16) & 255) + ((i5 >> 7) & 510)) + (i5 & 255)) / 4);
        }
    }

    @Override // defpackage.m02
    public m02 a(int i, int i2, int i3, int i4) {
        return new j33(this.f22934c, this.d, this.e, this.f + i, this.g + i2, i3, i4);
    }

    @Override // defpackage.m02
    public byte[] c() {
        int iE = e();
        int iB = b();
        int i = this.d;
        if (iE == i && iB == this.e) {
            return this.f22934c;
        }
        int i2 = iE * iB;
        byte[] bArr = new byte[i2];
        int i3 = (this.g * i) + this.f;
        if (iE == i) {
            System.arraycopy(this.f22934c, i3, bArr, 0, i2);
            return bArr;
        }
        for (int i4 = 0; i4 < iB; i4++) {
            System.arraycopy(this.f22934c, i3, bArr, i4 * iE, iE);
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
        System.arraycopy(this.f22934c, ((i + this.g) * this.d) + this.f, bArr, 0, iE);
        return bArr;
    }

    private j33(byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6) {
        super(i5, i6);
        if (i5 + i3 <= i && i6 + i4 <= i2) {
            this.f22934c = bArr;
            this.d = i;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }
}
