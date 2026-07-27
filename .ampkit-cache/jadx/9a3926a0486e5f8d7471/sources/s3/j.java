package s3;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f13555e;

    public j(com.google.zxing.i iVar) {
        super(iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009c A[PHI: r5
      0x009c: PHI (r5v3 int) = (r5v2 int), (r5v6 int), (r5v6 int) binds: [B:31:0x007b, B:33:0x007f, B:34:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int[][] e(byte[] bArr, int i6, int i7, int i8, int i9) {
        int i10 = 8;
        int i11 = i9 - 8;
        int i12 = i8 - 8;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7, i6);
        int i13 = 0;
        while (i13 < i7) {
            int i14 = i13 << 3;
            if (i14 > i11) {
                i14 = i11;
            }
            int i15 = 0;
            while (i15 < i6) {
                int i16 = i15 << 3;
                if (i16 > i12) {
                    i16 = i12;
                }
                int i17 = (i14 * i8) + i16;
                int i18 = 255;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                while (i19 < i10) {
                    int i22 = i21;
                    int i23 = 0;
                    while (i23 < i10) {
                        int i24 = bArr[i17 + i23] & 255;
                        i20 += i24;
                        if (i24 < i18) {
                            i18 = i24;
                        }
                        if (i24 > i22) {
                            i22 = i24;
                        }
                        i23++;
                        i10 = 8;
                    }
                    if (i22 - i18 > 24) {
                        while (true) {
                            i19++;
                            i17 += i8;
                            if (i19 < 8) {
                                int i25 = 0;
                                for (int i26 = 8; i25 < i26; i26 = 8) {
                                    i20 += bArr[i17 + i25] & 255;
                                    i25++;
                                }
                            }
                        }
                    }
                    i19++;
                    i17 += i8;
                    i21 = i22;
                    i10 = 8;
                }
                int i27 = i20 >> 6;
                if (i21 - i18 <= 24) {
                    i27 = i18 / 2;
                    if (i13 > 0 && i15 > 0) {
                        int[] iArr2 = iArr[i13 - 1];
                        int i28 = i15 - 1;
                        int i29 = ((iArr2[i15] + (iArr[i13][i28] * 2)) + iArr2[i28]) / 4;
                        if (i18 < i29) {
                            i27 = i29;
                        }
                    }
                }
                iArr[i13][i15] = i27;
                i15++;
                i10 = 8;
            }
            i13++;
            i10 = 8;
        }
        return iArr;
    }

    private static void f(byte[] bArr, int i6, int i7, int i8, int i9, int[][] iArr, b bVar) {
        int i10 = i9 - 8;
        int i11 = i8 - 8;
        for (int i12 = 0; i12 < i7; i12++) {
            int i13 = i12 << 3;
            int i14 = i13 > i10 ? i10 : i13;
            int iG = g(i12, 2, i7 - 3);
            for (int i15 = 0; i15 < i6; i15++) {
                int i16 = i15 << 3;
                int i17 = i16 > i11 ? i11 : i16;
                int iG2 = g(i15, 2, i6 - 3);
                int i18 = 0;
                for (int i19 = -2; i19 <= 2; i19++) {
                    int[] iArr2 = iArr[iG + i19];
                    i18 += iArr2[iG2 - 2] + iArr2[iG2 - 1] + iArr2[iG2] + iArr2[iG2 + 1] + iArr2[iG2 + 2];
                }
                h(bArr, i17, i14, i18 / 25, i8, bVar);
            }
        }
    }

    private static int g(int i6, int i7, int i8) {
        return i6 < i7 ? i7 : i6 > i8 ? i8 : i6;
    }

    private static void h(byte[] bArr, int i6, int i7, int i8, int i9, b bVar) {
        int i10 = (i7 * i9) + i6;
        int i11 = 0;
        while (i11 < 8) {
            for (int i12 = 0; i12 < 8; i12++) {
                if ((bArr[i10 + i12] & 255) <= i8) {
                    bVar.j(i6 + i12, i7 + i11);
                }
            }
            i11++;
            i10 += i9;
        }
    }

    @Override // s3.h, com.google.zxing.b
    public b a() throws com.google.zxing.k {
        b bVarA;
        b bVar = this.f13555e;
        if (bVar != null) {
            return bVar;
        }
        com.google.zxing.i iVarB = b();
        int iD = iVarB.d();
        int iA = iVarB.a();
        if (iD < 40 || iA < 40) {
            bVarA = super.a();
        } else {
            byte[] bArrB = iVarB.b();
            int i6 = iD >> 3;
            if ((iD & 7) != 0) {
                i6++;
            }
            int i7 = i6;
            int i8 = iA >> 3;
            if ((iA & 7) != 0) {
                i8++;
            }
            int i9 = i8;
            int[][] iArrE = e(bArrB, i7, i9, iD, iA);
            bVarA = new b(iD, iA);
            f(bArrB, i7, i9, iD, iA, iArrE, bVarA);
        }
        this.f13555e = bVarA;
        return this.f13555e;
    }
}
