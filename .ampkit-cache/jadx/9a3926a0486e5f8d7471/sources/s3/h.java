package s3;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends com.google.zxing.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f13551d = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f13552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f13553c;

    public h(com.google.zxing.i iVar) {
        super(iVar);
        this.f13552b = f13551d;
        this.f13553c = new int[32];
    }

    private static int c(int[] iArr) throws com.google.zxing.k {
        int length = iArr.length;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = iArr[i9];
            if (i10 > i6) {
                i8 = i9;
                i6 = i10;
            }
            if (i10 > i7) {
                i7 = i10;
            }
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = i13 - i8;
            int i15 = iArr[i13] * i14 * i14;
            if (i15 > i12) {
                i11 = i13;
                i12 = i15;
            }
        }
        if (i8 <= i11) {
            int i16 = i8;
            i8 = i11;
            i11 = i16;
        }
        if (i8 - i11 <= length / 16) {
            throw com.google.zxing.k.getNotFoundInstance();
        }
        int i17 = i8 - 1;
        int i18 = i17;
        int i19 = -1;
        while (i17 > i11) {
            int i20 = i17 - i11;
            int i21 = i20 * i20 * (i8 - i17) * (i7 - iArr[i17]);
            if (i21 > i19) {
                i18 = i17;
                i19 = i21;
            }
            i17--;
        }
        return i18 << 3;
    }

    private void d(int i6) {
        if (this.f13552b.length < i6) {
            this.f13552b = new byte[i6];
        }
        for (int i7 = 0; i7 < 32; i7++) {
            this.f13553c[i7] = 0;
        }
    }

    @Override // com.google.zxing.b
    public b a() throws com.google.zxing.k {
        com.google.zxing.i iVarB = b();
        int iD = iVarB.d();
        int iA = iVarB.a();
        b bVar = new b(iD, iA);
        d(iD);
        int[] iArr = this.f13553c;
        for (int i6 = 1; i6 < 5; i6++) {
            byte[] bArrC = iVarB.c((iA * i6) / 5, this.f13552b);
            int i7 = (iD << 2) / 5;
            for (int i8 = iD / 5; i8 < i7; i8++) {
                int i9 = (bArrC[i8] & 255) >> 3;
                iArr[i9] = iArr[i9] + 1;
            }
        }
        int iC = c(iArr);
        byte[] bArrB = iVarB.b();
        for (int i10 = 0; i10 < iA; i10++) {
            int i11 = i10 * iD;
            for (int i12 = 0; i12 < iD; i12++) {
                if ((bArrB[i11 + i12] & 255) < iC) {
                    bVar.j(i12, i10);
                }
            }
        }
        return bVar;
    }
}
