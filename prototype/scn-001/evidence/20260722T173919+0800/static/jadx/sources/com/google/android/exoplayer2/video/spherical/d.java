package com.google.android.exoplayer2.video.spherical;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.video.spherical.c;
import defpackage.bq2;
import defpackage.cq2;
import defpackage.p54;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
final class d {
    @Nullable
    public static c a(byte[] bArr, int i) {
        ArrayList<c.a> arrayListF;
        cq2 cq2Var = new cq2(bArr);
        try {
            arrayListF = c(cq2Var) ? f(cq2Var) : e(cq2Var);
        } catch (ArrayIndexOutOfBoundsException unused) {
            arrayListF = null;
        }
        if (arrayListF == null) {
            return null;
        }
        int size = arrayListF.size();
        if (size == 1) {
            return new c(arrayListF.get(0), i);
        }
        if (size != 2) {
            return null;
        }
        return new c(arrayListF.get(0), arrayListF.get(1), i);
    }

    private static int b(int i) {
        return (-(i & 1)) ^ (i >> 1);
    }

    private static boolean c(cq2 cq2Var) {
        cq2Var.T(4);
        int iO = cq2Var.o();
        cq2Var.S(0);
        return iO == 1886547818;
    }

    @Nullable
    private static c.a d(cq2 cq2Var) {
        int iO = cq2Var.o();
        if (iO > 10000) {
            return null;
        }
        float[] fArr = new float[iO];
        for (int i = 0; i < iO; i++) {
            fArr[i] = cq2Var.n();
        }
        int iO2 = cq2Var.o();
        if (iO2 > 32000) {
            return null;
        }
        double d = 2.0d;
        double dLog = Math.log(2.0d);
        int iCeil = (int) Math.ceil(Math.log(((double) iO) * 2.0d) / dLog);
        bq2 bq2Var = new bq2(cq2Var.e());
        int i2 = 8;
        bq2Var.p(cq2Var.f() * 8);
        float[] fArr2 = new float[iO2 * 5];
        int i3 = 5;
        int[] iArr = new int[5];
        int i4 = 0;
        int i5 = 0;
        while (i4 < iO2) {
            int i6 = 0;
            while (i6 < i3) {
                int iB = iArr[i6] + b(bq2Var.h(iCeil));
                if (iB >= iO || iB < 0) {
                    return null;
                }
                fArr2[i5] = fArr[iB];
                iArr[i6] = iB;
                i6++;
                i5++;
                i3 = 5;
            }
            i4++;
            i3 = 5;
        }
        bq2Var.p((bq2Var.e() + 7) & (-8));
        int i7 = 32;
        int iH = bq2Var.h(32);
        c.b[] bVarArr = new c.b[iH];
        int i8 = 0;
        while (i8 < iH) {
            int iH2 = bq2Var.h(i2);
            int iH3 = bq2Var.h(i2);
            int iH4 = bq2Var.h(i7);
            if (iH4 > 128000) {
                return null;
            }
            int iCeil2 = (int) Math.ceil(Math.log(((double) iO2) * d) / dLog);
            float[] fArr3 = new float[iH4 * 3];
            float[] fArr4 = new float[iH4 * 2];
            int iB2 = 0;
            for (int i9 = 0; i9 < iH4; i9++) {
                iB2 += b(bq2Var.h(iCeil2));
                if (iB2 < 0 || iB2 >= iO2) {
                    return null;
                }
                int i10 = i9 * 3;
                int i11 = iB2 * 5;
                fArr3[i10] = fArr2[i11];
                fArr3[i10 + 1] = fArr2[i11 + 1];
                fArr3[i10 + 2] = fArr2[i11 + 2];
                int i12 = i9 * 2;
                fArr4[i12] = fArr2[i11 + 3];
                fArr4[i12 + 1] = fArr2[i11 + 4];
            }
            bVarArr[i8] = new c.b(iH2, fArr3, fArr4, iH3);
            i8++;
            i7 = 32;
            d = 2.0d;
            i2 = 8;
        }
        return new c.a(bVarArr);
    }

    @Nullable
    private static ArrayList<c.a> e(cq2 cq2Var) {
        if (cq2Var.F() != 0) {
            return null;
        }
        cq2Var.T(7);
        int iO = cq2Var.o();
        if (iO == 1684433976) {
            cq2 cq2Var2 = new cq2();
            Inflater inflater = new Inflater(true);
            try {
                if (!p54.s0(cq2Var, cq2Var2, inflater)) {
                    return null;
                }
                inflater.end();
                cq2Var = cq2Var2;
            } finally {
                inflater.end();
            }
        } else if (iO != 1918990112) {
            return null;
        }
        return g(cq2Var);
    }

    @Nullable
    private static ArrayList<c.a> f(cq2 cq2Var) {
        int iO;
        cq2Var.T(8);
        int iF = cq2Var.f();
        int iG = cq2Var.g();
        while (iF < iG && (iO = cq2Var.o() + iF) > iF && iO <= iG) {
            int iO2 = cq2Var.o();
            if (iO2 == 2037673328 || iO2 == 1836279920) {
                cq2Var.R(iO);
                return e(cq2Var);
            }
            cq2Var.S(iO);
            iF = iO;
        }
        return null;
    }

    @Nullable
    private static ArrayList<c.a> g(cq2 cq2Var) {
        ArrayList<c.a> arrayList = new ArrayList<>();
        int iF = cq2Var.f();
        int iG = cq2Var.g();
        while (iF < iG) {
            int iO = cq2Var.o() + iF;
            if (iO <= iF || iO > iG) {
                return null;
            }
            if (cq2Var.o() == 1835365224) {
                c.a aVarD = d(cq2Var);
                if (aVarD == null) {
                    return null;
                }
                arrayList.add(aVarD);
            }
            cq2Var.S(iO);
            iF = iO;
        }
        return arrayList;
    }
}
