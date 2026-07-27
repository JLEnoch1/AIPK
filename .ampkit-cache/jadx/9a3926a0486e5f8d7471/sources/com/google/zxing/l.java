package com.google.zxing;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f5964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f5965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f5967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f5968g;

    public l(int i6, int i7, int[] iArr) {
        super(i6, i7);
        this.f5965d = i6;
        this.f5966e = i7;
        this.f5967f = 0;
        this.f5968g = 0;
        int i8 = i6 * i7;
        this.f5964c = new byte[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = iArr[i9];
            this.f5964c[i9] = (byte) (((((i10 >> 16) & 255) + ((i10 >> 7) & 510)) + (i10 & 255)) / 4);
        }
    }

    @Override // com.google.zxing.i
    public byte[] b() {
        int iD = d();
        int iA = a();
        int i6 = this.f5965d;
        if (iD == i6 && iA == this.f5966e) {
            return this.f5964c;
        }
        int i7 = iD * iA;
        byte[] bArr = new byte[i7];
        int i8 = (this.f5968g * i6) + this.f5967f;
        if (iD == i6) {
            System.arraycopy(this.f5964c, i8, bArr, 0, i7);
            return bArr;
        }
        for (int i9 = 0; i9 < iA; i9++) {
            System.arraycopy(this.f5964c, i8, bArr, i9 * iD, iD);
            i8 += this.f5965d;
        }
        return bArr;
    }

    @Override // com.google.zxing.i
    public byte[] c(int i6, byte[] bArr) {
        if (i6 < 0 || i6 >= a()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i6);
        }
        int iD = d();
        if (bArr == null || bArr.length < iD) {
            bArr = new byte[iD];
        }
        System.arraycopy(this.f5964c, ((i6 + this.f5968g) * this.f5965d) + this.f5967f, bArr, 0, iD);
        return bArr;
    }
}
