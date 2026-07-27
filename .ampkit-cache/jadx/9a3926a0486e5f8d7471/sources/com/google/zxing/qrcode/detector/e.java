package com.google.zxing.qrcode.detector;

import com.google.zxing.k;
import com.google.zxing.p;
import com.google.zxing.q;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s3.b f6013a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6015c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f6014b = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f6016d = new int[5];

    private static final class b implements Serializable, Comparator {
        private final float average;

        private b(float f6) {
            this.average = f6;
        }

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            int iCompare = Integer.compare(dVar2.h(), dVar.h());
            return iCompare == 0 ? Float.compare(Math.abs(dVar.i() - this.average), Math.abs(dVar2.i() - this.average)) : iCompare;
        }
    }

    private static final class c implements Serializable, Comparator {
        private final float average;

        private c(float f6) {
            this.average = f6;
        }

        @Override // java.util.Comparator
        public int compare(d dVar, d dVar2) {
            return Float.compare(Math.abs(dVar2.i() - this.average), Math.abs(dVar.i() - this.average));
        }
    }

    public e(s3.b bVar, q qVar) {
        this.f6013a = bVar;
    }

    private static float a(int[] iArr, int i6) {
        return ((i6 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    private boolean c(int i6, int i7) {
        int i8;
        int i9;
        int i10;
        int[] iArrJ = j();
        int i11 = 0;
        while (i6 >= i11 && i7 >= i11 && this.f6013a.e(i7 - i11, i6 - i11)) {
            iArrJ[2] = iArrJ[2] + 1;
            i11++;
        }
        if (iArrJ[2] == 0) {
            return false;
        }
        while (i6 >= i11 && i7 >= i11 && !this.f6013a.e(i7 - i11, i6 - i11)) {
            iArrJ[1] = iArrJ[1] + 1;
            i11++;
        }
        if (iArrJ[1] == 0) {
            return false;
        }
        while (i6 >= i11 && i7 >= i11 && this.f6013a.e(i7 - i11, i6 - i11)) {
            iArrJ[0] = iArrJ[0] + 1;
            i11++;
        }
        if (iArrJ[0] == 0) {
            return false;
        }
        int iG = this.f6013a.g();
        int i12 = this.f6013a.i();
        int i13 = 1;
        while (true) {
            int i14 = i6 + i13;
            if (i14 >= iG || (i10 = i7 + i13) >= i12 || !this.f6013a.e(i10, i14)) {
                break;
            }
            iArrJ[2] = iArrJ[2] + 1;
            i13++;
        }
        while (true) {
            int i15 = i6 + i13;
            if (i15 >= iG || (i9 = i7 + i13) >= i12 || this.f6013a.e(i9, i15)) {
                break;
            }
            iArrJ[3] = iArrJ[3] + 1;
            i13++;
        }
        if (iArrJ[3] == 0) {
            return false;
        }
        while (true) {
            int i16 = i6 + i13;
            if (i16 >= iG || (i8 = i7 + i13) >= i12 || !this.f6013a.e(i8, i16)) {
                break;
            }
            iArrJ[4] = iArrJ[4] + 1;
            i13++;
        }
        if (iArrJ[4] == 0) {
            return false;
        }
        return i(iArrJ);
    }

    private float d(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        s3.b bVar = this.f6013a;
        int i13 = bVar.i();
        int[] iArrJ = j();
        int i14 = i6;
        while (i14 >= 0 && bVar.e(i14, i7)) {
            iArrJ[2] = iArrJ[2] + 1;
            i14--;
        }
        if (i14 < 0) {
            return Float.NaN;
        }
        while (i14 >= 0 && !bVar.e(i14, i7)) {
            int i15 = iArrJ[1];
            if (i15 > i8) {
                break;
            }
            iArrJ[1] = i15 + 1;
            i14--;
        }
        if (i14 >= 0 && iArrJ[1] <= i8) {
            while (i14 >= 0 && bVar.e(i14, i7) && (i12 = iArrJ[0]) <= i8) {
                iArrJ[0] = i12 + 1;
                i14--;
            }
            if (iArrJ[0] > i8) {
                return Float.NaN;
            }
            int i16 = i6 + 1;
            while (i16 < i13 && bVar.e(i16, i7)) {
                iArrJ[2] = iArrJ[2] + 1;
                i16++;
            }
            if (i16 == i13) {
                return Float.NaN;
            }
            while (i16 < i13 && !bVar.e(i16, i7) && (i11 = iArrJ[3]) < i8) {
                iArrJ[3] = i11 + 1;
                i16++;
            }
            if (i16 != i13 && iArrJ[3] < i8) {
                while (i16 < i13 && bVar.e(i16, i7) && (i10 = iArrJ[4]) < i8) {
                    iArrJ[4] = i10 + 1;
                    i16++;
                }
                int i17 = iArrJ[4];
                if (i17 < i8 && Math.abs(((((iArrJ[0] + iArrJ[1]) + iArrJ[2]) + iArrJ[3]) + i17) - i9) * 5 < i9 && h(iArrJ)) {
                    return a(iArrJ, i16);
                }
            }
        }
        return Float.NaN;
    }

    private float e(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        s3.b bVar = this.f6013a;
        int iG = bVar.g();
        int[] iArrJ = j();
        int i13 = i6;
        while (i13 >= 0 && bVar.e(i7, i13)) {
            iArrJ[2] = iArrJ[2] + 1;
            i13--;
        }
        if (i13 < 0) {
            return Float.NaN;
        }
        while (i13 >= 0 && !bVar.e(i7, i13)) {
            int i14 = iArrJ[1];
            if (i14 > i8) {
                break;
            }
            iArrJ[1] = i14 + 1;
            i13--;
        }
        if (i13 >= 0 && iArrJ[1] <= i8) {
            while (i13 >= 0 && bVar.e(i7, i13) && (i12 = iArrJ[0]) <= i8) {
                iArrJ[0] = i12 + 1;
                i13--;
            }
            if (iArrJ[0] > i8) {
                return Float.NaN;
            }
            int i15 = i6 + 1;
            while (i15 < iG && bVar.e(i7, i15)) {
                iArrJ[2] = iArrJ[2] + 1;
                i15++;
            }
            if (i15 == iG) {
                return Float.NaN;
            }
            while (i15 < iG && !bVar.e(i7, i15) && (i11 = iArrJ[3]) < i8) {
                iArrJ[3] = i11 + 1;
                i15++;
            }
            if (i15 != iG && iArrJ[3] < i8) {
                while (i15 < iG && bVar.e(i7, i15) && (i10 = iArrJ[4]) < i8) {
                    iArrJ[4] = i10 + 1;
                    i15++;
                }
                int i16 = iArrJ[4];
                if (i16 < i8 && Math.abs(((((iArrJ[0] + iArrJ[1]) + iArrJ[2]) + iArrJ[3]) + i16) - i9) * 5 < i9 * 2 && h(iArrJ)) {
                    return a(iArrJ, i15);
                }
            }
        }
        return Float.NaN;
    }

    private int g() {
        if (this.f6014b.size() <= 1) {
            return 0;
        }
        d dVar = null;
        for (d dVar2 : this.f6014b) {
            if (dVar2.h() >= 2) {
                if (dVar != null) {
                    this.f6015c = true;
                    return ((int) (Math.abs(dVar.c() - dVar2.c()) - Math.abs(dVar.d() - dVar2.d()))) / 2;
                }
                dVar = dVar2;
            }
        }
        return 0;
    }

    protected static boolean h(int[] iArr) {
        int i6 = 0;
        for (int i7 = 0; i7 < 5; i7++) {
            int i8 = iArr[i7];
            if (i8 == 0) {
                return false;
            }
            i6 += i8;
        }
        if (i6 < 7) {
            return false;
        }
        float f6 = i6 / 7.0f;
        float f7 = f6 / 2.0f;
        return Math.abs(f6 - ((float) iArr[0])) < f7 && Math.abs(f6 - ((float) iArr[1])) < f7 && Math.abs((f6 * 3.0f) - ((float) iArr[2])) < 3.0f * f7 && Math.abs(f6 - ((float) iArr[3])) < f7 && Math.abs(f6 - ((float) iArr[4])) < f7;
    }

    protected static boolean i(int[] iArr) {
        int i6 = 0;
        for (int i7 = 0; i7 < 5; i7++) {
            int i8 = iArr[i7];
            if (i8 == 0) {
                return false;
            }
            i6 += i8;
        }
        if (i6 < 7) {
            return false;
        }
        float f6 = i6 / 7.0f;
        float f7 = f6 / 1.333f;
        return Math.abs(f6 - ((float) iArr[0])) < f7 && Math.abs(f6 - ((float) iArr[1])) < f7 && Math.abs((f6 * 3.0f) - ((float) iArr[2])) < 3.0f * f7 && Math.abs(f6 - ((float) iArr[3])) < f7 && Math.abs(f6 - ((float) iArr[4])) < f7;
    }

    private int[] j() {
        b(this.f6016d);
        return this.f6016d;
    }

    private boolean l() {
        int size = this.f6014b.size();
        float fAbs = 0.0f;
        int i6 = 0;
        float fI = 0.0f;
        for (d dVar : this.f6014b) {
            if (dVar.h() >= 2) {
                i6++;
                fI += dVar.i();
            }
        }
        if (i6 < 3) {
            return false;
        }
        float f6 = fI / size;
        Iterator it = this.f6014b.iterator();
        while (it.hasNext()) {
            fAbs += Math.abs(((d) it.next()).i() - f6);
        }
        return fAbs <= fI * 0.05f;
    }

    private d[] m() throws k {
        int size = this.f6014b.size();
        if (size < 3) {
            throw k.getNotFoundInstance();
        }
        float fI = 0.0f;
        if (size > 3) {
            Iterator it = this.f6014b.iterator();
            float f6 = 0.0f;
            float f7 = 0.0f;
            while (it.hasNext()) {
                float fI2 = ((d) it.next()).i();
                f6 += fI2;
                f7 += fI2 * fI2;
            }
            float f8 = f6 / size;
            float fSqrt = (float) Math.sqrt((f7 / r0) - (f8 * f8));
            Collections.sort(this.f6014b, new c(f8));
            float fMax = Math.max(0.2f * f8, fSqrt);
            int i6 = 0;
            while (i6 < this.f6014b.size() && this.f6014b.size() > 3) {
                if (Math.abs(((d) this.f6014b.get(i6)).i() - f8) > fMax) {
                    this.f6014b.remove(i6);
                    i6--;
                }
                i6++;
            }
        }
        if (this.f6014b.size() > 3) {
            Iterator it2 = this.f6014b.iterator();
            while (it2.hasNext()) {
                fI += ((d) it2.next()).i();
            }
            Collections.sort(this.f6014b, new b(fI / this.f6014b.size()));
            List list = this.f6014b;
            list.subList(3, list.size()).clear();
        }
        return new d[]{(d) this.f6014b.get(0), (d) this.f6014b.get(1), (d) this.f6014b.get(2)};
    }

    protected final void b(int[] iArr) {
        for (int i6 = 0; i6 < iArr.length; i6++) {
            iArr[i6] = 0;
        }
    }

    final f f(Map map) throws k {
        boolean z5 = map != null && map.containsKey(com.google.zxing.e.TRY_HARDER);
        int iG = this.f6013a.g();
        int i6 = this.f6013a.i();
        int i7 = (iG * 3) / 388;
        if (i7 < 3 || z5) {
            i7 = 3;
        }
        int[] iArr = new int[5];
        int i8 = i7 - 1;
        boolean zL = false;
        while (i8 < iG && !zL) {
            b(iArr);
            int i9 = 0;
            int i10 = 0;
            while (i9 < i6) {
                if (this.f6013a.e(i9, i8)) {
                    if ((i10 & 1) == 1) {
                        i10++;
                    }
                    iArr[i10] = iArr[i10] + 1;
                } else if ((i10 & 1) != 0) {
                    iArr[i10] = iArr[i10] + 1;
                } else if (i10 != 4) {
                    i10++;
                    iArr[i10] = iArr[i10] + 1;
                } else if (h(iArr) && k(iArr, i8, i9)) {
                    if (this.f6015c) {
                        zL = l();
                    } else {
                        int iG2 = g();
                        int i11 = iArr[2];
                        if (iG2 > i11) {
                            i8 += (iG2 - i11) - 2;
                            i9 = i6 - 1;
                        }
                    }
                    b(iArr);
                    i7 = 2;
                    i10 = 0;
                } else {
                    n(iArr);
                    i10 = 3;
                }
                i9++;
            }
            if (h(iArr) && k(iArr, i8, i6)) {
                i7 = iArr[0];
                if (this.f6015c) {
                    zL = l();
                }
            }
            i8 += i7;
        }
        d[] dVarArrM = m();
        p.e(dVarArrM);
        return new f(dVarArrM);
    }

    protected final boolean k(int[] iArr, int i6, int i7) {
        boolean z5 = false;
        int i8 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int iA = (int) a(iArr, i7);
        float fE = e(i6, iA, iArr[2], i8);
        if (!Float.isNaN(fE)) {
            int i9 = (int) fE;
            float fD = d(iA, i9, iArr[2], i8);
            if (!Float.isNaN(fD) && c(i9, (int) fD)) {
                float f6 = i8 / 7.0f;
                int i10 = 0;
                while (true) {
                    if (i10 >= this.f6014b.size()) {
                        break;
                    }
                    d dVar = (d) this.f6014b.get(i10);
                    if (dVar.f(f6, fE, fD)) {
                        this.f6014b.set(i10, dVar.g(fE, fD, f6));
                        z5 = true;
                        break;
                    }
                    i10++;
                }
                if (!z5) {
                    this.f6014b.add(new d(fD, fE, f6));
                }
                return true;
            }
        }
        return false;
    }

    protected final void n(int[] iArr) {
        iArr[0] = iArr[2];
        iArr[1] = iArr[3];
        iArr[2] = iArr[4];
        iArr[3] = 1;
        iArr[4] = 0;
    }
}
