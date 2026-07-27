package com.google.zxing.qrcode.detector;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import defpackage.dx0;
import defpackage.q83;
import defpackage.qm;
import defpackage.r83;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class FinderPatternFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qm f11899a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11901c;
    private final r83 e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<d> f11900b = new ArrayList();
    private final int[] d = new int[5];

    private static final class CenterComparator implements Serializable, Comparator<d> {
        private final float average;

        private CenterComparator(float f) {
            this.average = f;
        }

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            if (dVar2.h() != dVar.h()) {
                return dVar2.h() - dVar.h();
            }
            float fAbs = Math.abs(dVar2.i() - this.average);
            float fAbs2 = Math.abs(dVar.i() - this.average);
            if (fAbs < fAbs2) {
                return 1;
            }
            return fAbs == fAbs2 ? 0 : -1;
        }
    }

    private static final class FurthestFromAverageComparator implements Serializable, Comparator<d> {
        private final float average;

        private FurthestFromAverageComparator(float f) {
            this.average = f;
        }

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            float fAbs = Math.abs(dVar2.i() - this.average);
            float fAbs2 = Math.abs(dVar.i() - this.average);
            if (fAbs < fAbs2) {
                return -1;
            }
            return fAbs == fAbs2 ? 0 : 1;
        }
    }

    public FinderPatternFinder(qm qmVar, r83 r83Var) {
        this.f11899a = qmVar;
        this.e = r83Var;
    }

    private static float a(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    private boolean b(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int[] iArrH = h();
        int i12 = 0;
        while (i >= i12 && i2 >= i12 && this.f11899a.d(i2 - i12, i - i12)) {
            iArrH[2] = iArrH[2] + 1;
            i12++;
        }
        if (i >= i12 && i2 >= i12) {
            while (i >= i12 && i2 >= i12 && !this.f11899a.d(i2 - i12, i - i12)) {
                int i13 = iArrH[1];
                if (i13 > i3) {
                    break;
                }
                iArrH[1] = i13 + 1;
                i12++;
            }
            if (i >= i12 && i2 >= i12 && iArrH[1] <= i3) {
                while (i >= i12 && i2 >= i12 && this.f11899a.d(i2 - i12, i - i12)) {
                    int i14 = iArrH[0];
                    if (i14 > i3) {
                        break;
                    }
                    iArrH[0] = i14 + 1;
                    i12++;
                }
                if (iArrH[0] > i3) {
                    return false;
                }
                int iG = this.f11899a.g();
                int iK = this.f11899a.k();
                int i15 = 1;
                while (true) {
                    i5 = i + i15;
                    if (i5 >= iG || (i11 = i2 + i15) >= iK || !this.f11899a.d(i11, i5)) {
                        break;
                    }
                    iArrH[2] = iArrH[2] + 1;
                    i15++;
                }
                if (i5 < iG && i2 + i15 < iK) {
                    while (true) {
                        i6 = i + i15;
                        if (i6 >= iG || (i9 = i2 + i15) >= iK || this.f11899a.d(i9, i6) || (i10 = iArrH[3]) >= i3) {
                            break;
                        }
                        iArrH[3] = i10 + 1;
                        i15++;
                    }
                    if (i6 < iG && i2 + i15 < iK && iArrH[3] < i3) {
                        while (true) {
                            int i16 = i + i15;
                            if (i16 >= iG || (i7 = i2 + i15) >= iK || !this.f11899a.d(i7, i16) || (i8 = iArrH[4]) >= i3) {
                                break;
                            }
                            iArrH[4] = i8 + 1;
                            i15++;
                        }
                        int i17 = iArrH[4];
                        if (i17 < i3 && Math.abs(((((iArrH[0] + iArrH[1]) + iArrH[2]) + iArrH[3]) + i17) - i4) < i4 * 2 && g(iArrH)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private float c(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        qm qmVar = this.f11899a;
        int iK = qmVar.k();
        int[] iArrH = h();
        int i8 = i;
        while (i8 >= 0 && qmVar.d(i8, i2)) {
            iArrH[2] = iArrH[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !qmVar.d(i8, i2)) {
            int i9 = iArrH[1];
            if (i9 > i3) {
                break;
            }
            iArrH[1] = i9 + 1;
            i8--;
        }
        if (i8 >= 0 && iArrH[1] <= i3) {
            while (i8 >= 0 && qmVar.d(i8, i2) && (i7 = iArrH[0]) <= i3) {
                iArrH[0] = i7 + 1;
                i8--;
            }
            if (iArrH[0] > i3) {
                return Float.NaN;
            }
            int i10 = i + 1;
            while (i10 < iK && qmVar.d(i10, i2)) {
                iArrH[2] = iArrH[2] + 1;
                i10++;
            }
            if (i10 == iK) {
                return Float.NaN;
            }
            while (i10 < iK && !qmVar.d(i10, i2) && (i6 = iArrH[3]) < i3) {
                iArrH[3] = i6 + 1;
                i10++;
            }
            if (i10 != iK && iArrH[3] < i3) {
                while (i10 < iK && qmVar.d(i10, i2) && (i5 = iArrH[4]) < i3) {
                    iArrH[4] = i5 + 1;
                    i10++;
                }
                int i11 = iArrH[4];
                if (i11 < i3 && Math.abs(((((iArrH[0] + iArrH[1]) + iArrH[2]) + iArrH[3]) + i11) - i4) * 5 < i4 && g(iArrH)) {
                    return a(iArrH, i10);
                }
            }
        }
        return Float.NaN;
    }

    private float d(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        qm qmVar = this.f11899a;
        int iG = qmVar.g();
        int[] iArrH = h();
        int i8 = i;
        while (i8 >= 0 && qmVar.d(i2, i8)) {
            iArrH[2] = iArrH[2] + 1;
            i8--;
        }
        if (i8 < 0) {
            return Float.NaN;
        }
        while (i8 >= 0 && !qmVar.d(i2, i8)) {
            int i9 = iArrH[1];
            if (i9 > i3) {
                break;
            }
            iArrH[1] = i9 + 1;
            i8--;
        }
        if (i8 >= 0 && iArrH[1] <= i3) {
            while (i8 >= 0 && qmVar.d(i2, i8) && (i7 = iArrH[0]) <= i3) {
                iArrH[0] = i7 + 1;
                i8--;
            }
            if (iArrH[0] > i3) {
                return Float.NaN;
            }
            int i10 = i + 1;
            while (i10 < iG && qmVar.d(i2, i10)) {
                iArrH[2] = iArrH[2] + 1;
                i10++;
            }
            if (i10 == iG) {
                return Float.NaN;
            }
            while (i10 < iG && !qmVar.d(i2, i10) && (i6 = iArrH[3]) < i3) {
                iArrH[3] = i6 + 1;
                i10++;
            }
            if (i10 != iG && iArrH[3] < i3) {
                while (i10 < iG && qmVar.d(i2, i10) && (i5 = iArrH[4]) < i3) {
                    iArrH[4] = i5 + 1;
                    i10++;
                }
                int i11 = iArrH[4];
                if (i11 < i3 && Math.abs(((((iArrH[0] + iArrH[1]) + iArrH[2]) + iArrH[3]) + i11) - i4) * 5 < i4 * 2 && g(iArrH)) {
                    return a(iArrH, i10);
                }
            }
        }
        return Float.NaN;
    }

    private int f() {
        if (this.f11900b.size() <= 1) {
            return 0;
        }
        d dVar = null;
        for (d dVar2 : this.f11900b) {
            if (dVar2.h() >= 2) {
                if (dVar != null) {
                    this.f11901c = true;
                    return ((int) (Math.abs(dVar.c() - dVar2.c()) - Math.abs(dVar.d() - dVar2.d()))) / 2;
                }
                dVar = dVar2;
            }
        }
        return 0;
    }

    protected static boolean g(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i < 7) {
            return false;
        }
        float f = i / 7.0f;
        float f2 = f / 2.0f;
        return Math.abs(f - ((float) iArr[0])) < f2 && Math.abs(f - ((float) iArr[1])) < f2 && Math.abs((f * 3.0f) - ((float) iArr[2])) < 3.0f * f2 && Math.abs(f - ((float) iArr[3])) < f2 && Math.abs(f - ((float) iArr[4])) < f2;
    }

    private int[] h() {
        int[] iArr = this.d;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        return iArr;
    }

    private boolean j() {
        int size = this.f11900b.size();
        float fAbs = 0.0f;
        int i = 0;
        float fI = 0.0f;
        for (d dVar : this.f11900b) {
            if (dVar.h() >= 2) {
                i++;
                fI += dVar.i();
            }
        }
        if (i < 3) {
            return false;
        }
        float f = fI / size;
        Iterator<d> it = this.f11900b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(it.next().i() - f);
        }
        return fAbs <= fI * 0.05f;
    }

    private d[] k() throws NotFoundException {
        int size = this.f11900b.size();
        if (size < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        float fI = 0.0f;
        if (size > 3) {
            Iterator<d> it = this.f11900b.iterator();
            float f = 0.0f;
            float f2 = 0.0f;
            while (it.hasNext()) {
                float fI2 = it.next().i();
                f += fI2;
                f2 += fI2 * fI2;
            }
            float f3 = f / size;
            float fSqrt = (float) Math.sqrt((f2 / r0) - (f3 * f3));
            Collections.sort(this.f11900b, new FurthestFromAverageComparator(f3));
            float fMax = Math.max(0.2f * f3, fSqrt);
            int i = 0;
            while (i < this.f11900b.size() && this.f11900b.size() > 3) {
                if (Math.abs(this.f11900b.get(i).i() - f3) > fMax) {
                    this.f11900b.remove(i);
                    i--;
                }
                i++;
            }
        }
        if (this.f11900b.size() > 3) {
            Iterator<d> it2 = this.f11900b.iterator();
            while (it2.hasNext()) {
                fI += it2.next().i();
            }
            Collections.sort(this.f11900b, new CenterComparator(fI / this.f11900b.size()));
            List<d> list = this.f11900b;
            list.subList(3, list.size()).clear();
        }
        return new d[]{this.f11900b.get(0), this.f11900b.get(1), this.f11900b.get(2)};
    }

    final dx0 e(Map<DecodeHintType, ?> map) throws NotFoundException {
        boolean z = map != null && map.containsKey(DecodeHintType.TRY_HARDER);
        boolean z2 = map != null && map.containsKey(DecodeHintType.PURE_BARCODE);
        int iG = this.f11899a.g();
        int iK = this.f11899a.k();
        int i = (iG * 3) / 228;
        if (i < 3 || z) {
            i = 3;
        }
        int[] iArr = new int[5];
        int i2 = i - 1;
        boolean zJ = false;
        while (i2 < iG && !zJ) {
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            iArr[4] = 0;
            int i3 = 0;
            int i4 = 0;
            while (i3 < iK) {
                if (this.f11899a.d(i3, i2)) {
                    if ((i4 & 1) == 1) {
                        i4++;
                    }
                    iArr[i4] = iArr[i4] + 1;
                } else if ((i4 & 1) != 0) {
                    iArr[i4] = iArr[i4] + 1;
                } else if (i4 != 4) {
                    i4++;
                    iArr[i4] = iArr[i4] + 1;
                } else if (g(iArr) && i(iArr, i2, i3, z2)) {
                    if (this.f11901c) {
                        zJ = j();
                    } else {
                        int iF = f();
                        int i5 = iArr[2];
                        if (iF > i5) {
                            i2 += (iF - i5) - 2;
                            i3 = iK - 1;
                        }
                    }
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = 0;
                    iArr[3] = 0;
                    iArr[4] = 0;
                    i = 2;
                    i4 = 0;
                } else {
                    iArr[0] = iArr[2];
                    iArr[1] = iArr[3];
                    iArr[2] = iArr[4];
                    iArr[3] = 1;
                    iArr[4] = 0;
                    i4 = 3;
                }
                i3++;
            }
            if (g(iArr) && i(iArr, i2, iK, z2)) {
                i = iArr[0];
                if (this.f11901c) {
                    zJ = j();
                }
            }
            i2 += i;
        }
        d[] dVarArrK = k();
        q83.e(dVarArrK);
        return new dx0(dVarArrK);
    }

    protected final boolean i(int[] iArr, int i, int i2, boolean z) {
        boolean z2 = false;
        int i3 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i2);
        float fD = d(i, iA, iArr[2], i3);
        if (!Float.isNaN(fD)) {
            int i4 = (int) fD;
            float fC = c(iA, i4, iArr[2], i3);
            if (!Float.isNaN(fC) && (!z || b(i4, (int) fC, iArr[2], i3))) {
                float f = i3 / 7.0f;
                int i5 = 0;
                while (true) {
                    if (i5 >= this.f11900b.size()) {
                        break;
                    }
                    d dVar = this.f11900b.get(i5);
                    if (dVar.f(f, fD, fC)) {
                        this.f11900b.set(i5, dVar.g(fD, fC, f));
                        z2 = true;
                        break;
                    }
                    i5++;
                }
                if (!z2) {
                    d dVar2 = new d(fC, fD, f);
                    this.f11900b.add(dVar2);
                    r83 r83Var = this.e;
                    if (r83Var != null) {
                        r83Var.a(dVar2);
                    }
                }
                return true;
            }
        }
        return false;
    }
}
