package defpackage;

import com.google.zxing.NotFoundException;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes4.dex */
public final class qe1 extends ua1 {
    private qm e;

    public qe1(m02 m02Var) {
        super(m02Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008e A[PHI: r4
      0x008e: PHI (r4v3 int) = (r4v2 int), (r4v6 int), (r4v6 int) binds: [B:32:0x006d, B:34:0x0071, B:35:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int[][] i(byte[] bArr, int i, int i2, int i3, int i4) {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i2, i);
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 << 3;
            int i7 = i4 - 8;
            if (i6 > i7) {
                i6 = i7;
            }
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = i8 << 3;
                int i10 = i3 - 8;
                if (i9 > i10) {
                    i9 = i10;
                }
                int i11 = (i6 * i3) + i9;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 255;
                while (i12 < 8) {
                    for (int i16 = 0; i16 < 8; i16++) {
                        int i17 = bArr[i11 + i16] & 255;
                        i13 += i17;
                        if (i17 < i15) {
                            i15 = i17;
                        }
                        if (i17 > i14) {
                            i14 = i17;
                        }
                    }
                    if (i14 - i15 > 24) {
                        while (true) {
                            i12++;
                            i11 += i3;
                            if (i12 < 8) {
                                for (int i18 = 0; i18 < 8; i18++) {
                                    i13 += bArr[i11 + i18] & 255;
                                }
                            }
                        }
                    }
                    i12++;
                    i11 += i3;
                }
                int i19 = i13 >> 6;
                if (i14 - i15 <= 24) {
                    i19 = i15 / 2;
                    if (i5 > 0 && i8 > 0) {
                        int[] iArr2 = iArr[i5 - 1];
                        int i20 = i8 - 1;
                        int i21 = ((iArr2[i8] + (iArr[i5][i20] * 2)) + iArr2[i20]) / 4;
                        if (i15 < i21) {
                            i19 = i21;
                        }
                    }
                }
                iArr[i5][i8] = i19;
            }
        }
        return iArr;
    }

    private static void j(byte[] bArr, int i, int i2, int i3, int i4, int[][] iArr, qm qmVar) {
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = i5 << 3;
            int i7 = i4 - 8;
            if (i6 > i7) {
                i6 = i7;
            }
            for (int i8 = 0; i8 < i; i8++) {
                int i9 = i8 << 3;
                int i10 = i3 - 8;
                if (i9 <= i10) {
                    i10 = i9;
                }
                int iK = k(i8, 2, i - 3);
                int iK2 = k(i5, 2, i2 - 3);
                int i11 = 0;
                for (int i12 = -2; i12 <= 2; i12++) {
                    int[] iArr2 = iArr[iK2 + i12];
                    i11 += iArr2[iK - 2] + iArr2[iK - 1] + iArr2[iK] + iArr2[iK + 1] + iArr2[iK + 2];
                }
                l(bArr, i10, i6, i11 / 25, i3, qmVar);
            }
        }
    }

    private static int k(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    private static void l(byte[] bArr, int i, int i2, int i3, int i4, qm qmVar) {
        int i5 = (i2 * i4) + i;
        int i6 = 0;
        while (i6 < 8) {
            for (int i7 = 0; i7 < 8; i7++) {
                if ((bArr[i5 + i7] & 255) <= i3) {
                    qmVar.n(i + i7, i2 + i6);
                }
            }
            i6++;
            i5 += i4;
        }
    }

    @Override // defpackage.ul
    public ul a(m02 m02Var) {
        return new qe1(m02Var);
    }

    @Override // defpackage.ua1, defpackage.ul
    public qm b() throws NotFoundException {
        qm qmVar = this.e;
        if (qmVar != null) {
            return qmVar;
        }
        m02 m02VarE = e();
        int iE = m02VarE.e();
        int iB = m02VarE.b();
        if (iE < 40 || iB < 40) {
            this.e = super.b();
        } else {
            byte[] bArrC = m02VarE.c();
            int i = iE >> 3;
            if ((iE & 7) != 0) {
                i++;
            }
            int i2 = i;
            int i3 = iB >> 3;
            if ((iB & 7) != 0) {
                i3++;
            }
            int i4 = i3;
            int[][] iArrI = i(bArrC, i2, i4, iE, iB);
            qm qmVar2 = new qm(iE, iB);
            j(bArrC, i2, i4, iE, iB, iArrI, qmVar2);
            this.e = qmVar2;
        }
        return this.e;
    }
}
