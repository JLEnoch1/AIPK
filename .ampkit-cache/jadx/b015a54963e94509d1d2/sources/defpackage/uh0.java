package defpackage;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class uh0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f26793a = {0, 4, 1, 5};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f26794b = {6, 2, 7, 3};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f26795c = {8, 1, 1, 1, 1, 1, 1, 3};
    private static final int[] d = {7, 1, 1, 3, 1, 1, 1, 2, 1};

    private static void a(q83[] q83VarArr, q83[] q83VarArr2, int[] iArr) {
        for (int i = 0; i < iArr.length; i++) {
            q83VarArr[iArr[i]] = q83VarArr2[i];
        }
    }

    public static dp2 b(vl vlVar, Map<DecodeHintType, ?> map, boolean z) throws NotFoundException {
        qm qmVarB = vlVar.b();
        List<q83[]> listC = c(z, qmVarB);
        if (listC.isEmpty()) {
            qmVarB = qmVarB.clone();
            qmVarB.l();
            listC = c(z, qmVarB);
        }
        return new dp2(qmVarB, listC);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (r4 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
    
        r3 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
    
        if (r3.hasNext() == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        r4 = (defpackage.q83[]) r3.next();
        r7 = r4[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r7 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        r2 = (int) java.lang.Math.max(r2, r7.d());
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        r4 = r4[3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if (r4 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        r2 = java.lang.Math.max(r2, (int) r4.d());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static List<q83[]> c(boolean z, qm qmVar) {
        int iC;
        float fD;
        ArrayList arrayList = new ArrayList();
        int iMax = 0;
        loop0: while (true) {
            int i = 0;
            boolean z2 = false;
            while (true) {
                if (iMax >= qmVar.g()) {
                    break loop0;
                }
                q83[] q83VarArrF = f(qmVar, iMax, i);
                if (q83VarArrF[0] != null || q83VarArrF[3] != null) {
                    arrayList.add(q83VarArrF);
                    if (!z) {
                        break loop0;
                    }
                    q83 q83Var = q83VarArrF[2];
                    if (q83Var != null) {
                        iC = (int) q83Var.c();
                        fD = q83VarArrF[2].d();
                    } else {
                        iC = (int) q83VarArrF[4].c();
                        fD = q83VarArrF[4].d();
                    }
                    iMax = (int) fD;
                    i = iC;
                    z2 = true;
                } else {
                    break;
                }
            }
            iMax += 5;
        }
        return arrayList;
    }

    private static int[] d(qm qmVar, int i, int i2, int i3, boolean z, int[] iArr, int[] iArr2) {
        Arrays.fill(iArr2, 0, iArr2.length, 0);
        int i4 = 0;
        while (qmVar.d(i, i2) && i > 0) {
            int i5 = i4 + 1;
            if (i4 >= 3) {
                break;
            }
            i--;
            i4 = i5;
        }
        int length = iArr.length;
        boolean z2 = z;
        int i6 = 0;
        int i7 = i;
        while (i < i3) {
            if (qmVar.d(i, i2) ^ z2) {
                iArr2[i6] = iArr2[i6] + 1;
            } else {
                int i8 = length - 1;
                if (i6 != i8) {
                    i6++;
                } else {
                    if (g(iArr2, iArr, 0.8f) < 0.42f) {
                        return new int[]{i7, i};
                    }
                    i7 += iArr2[0] + iArr2[1];
                    int i9 = length - 2;
                    System.arraycopy(iArr2, 2, iArr2, 0, i9);
                    iArr2[i9] = 0;
                    iArr2[i8] = 0;
                    i6--;
                }
                iArr2[i6] = 1;
                z2 = !z2;
            }
            i++;
        }
        if (i6 != length - 1 || g(iArr2, iArr, 0.8f) >= 0.42f) {
            return null;
        }
        return new int[]{i7, i - 1};
    }

    private static q83[] e(qm qmVar, int i, int i2, int i3, int i4, int[] iArr) {
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        q83[] q83VarArr = new q83[4];
        int[] iArr2 = new int[iArr.length];
        int i9 = i3;
        while (true) {
            if (i9 >= i) {
                z = false;
                break;
            }
            int[] iArrD = d(qmVar, i4, i9, i2, false, iArr, iArr2);
            if (iArrD != null) {
                int i10 = i9;
                int[] iArr3 = iArrD;
                int i11 = i10;
                while (true) {
                    if (i11 <= 0) {
                        i8 = i11;
                        break;
                    }
                    int i12 = i11 - 1;
                    int[] iArrD2 = d(qmVar, i4, i12, i2, false, iArr, iArr2);
                    if (iArrD2 == null) {
                        i8 = i12 + 1;
                        break;
                    }
                    iArr3 = iArrD2;
                    i11 = i12;
                }
                float f = i8;
                q83VarArr[0] = new q83(iArr3[0], f);
                q83VarArr[1] = new q83(iArr3[1], f);
                i9 = i8;
                z = true;
            } else {
                i9 += 5;
            }
        }
        int i13 = i9 + 1;
        if (z) {
            int[] iArr4 = {(int) q83VarArr[0].c(), (int) q83VarArr[1].c()};
            int i14 = i13;
            int i15 = 0;
            while (true) {
                if (i14 >= i) {
                    i6 = i15;
                    i7 = i14;
                    break;
                }
                i6 = i15;
                i7 = i14;
                int[] iArrD3 = d(qmVar, iArr4[0], i14, i2, false, iArr, iArr2);
                if (iArrD3 != null && Math.abs(iArr4[0] - iArrD3[0]) < 5 && Math.abs(iArr4[1] - iArrD3[1]) < 5) {
                    iArr4 = iArrD3;
                    i15 = 0;
                } else {
                    if (i6 > 25) {
                        break;
                    }
                    i15 = i6 + 1;
                }
                i14 = i7 + 1;
            }
            i13 = i7 - (i6 + 1);
            float f2 = i13;
            q83VarArr[2] = new q83(iArr4[0], f2);
            q83VarArr[3] = new q83(iArr4[1], f2);
        }
        if (i13 - i9 < 10) {
            for (i5 = 0; i5 < 4; i5++) {
                q83VarArr[i5] = null;
            }
        }
        return q83VarArr;
    }

    private static q83[] f(qm qmVar, int i, int i2) {
        int iG = qmVar.g();
        int iK = qmVar.k();
        q83[] q83VarArr = new q83[8];
        a(q83VarArr, e(qmVar, iG, iK, i, i2, f26795c), f26793a);
        q83 q83Var = q83VarArr[4];
        if (q83Var != null) {
            i2 = (int) q83Var.c();
            i = (int) q83VarArr[4].d();
        }
        a(q83VarArr, e(qmVar, iG, iK, i, i2, d), f26794b);
        return q83VarArr;
    }

    private static float g(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            i += iArr[i3];
            i2 += iArr2[i3];
        }
        if (i < i2) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i2;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i4 = 0; i4 < length; i4++) {
            float f6 = iArr2[i4] * f3;
            float f7 = iArr[i4];
            float f8 = f7 > f6 ? f7 - f6 : f6 - f7;
            if (f8 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f8;
        }
        return f5 / f2;
    }
}
