package com.google.zxing.qrcode.detector;

import com.google.zxing.k;
import com.google.zxing.q;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s3.b f6002a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f6007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f6008g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f6003b = new ArrayList(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f6009h = new int[3];

    b(s3.b bVar, int i6, int i7, int i8, int i9, float f6, q qVar) {
        this.f6002a = bVar;
        this.f6004c = i6;
        this.f6005d = i7;
        this.f6006e = i8;
        this.f6007f = i9;
        this.f6008g = f6;
    }

    private static float a(int[] iArr, int i6) {
        return (i6 - iArr[2]) - (iArr[1] / 2.0f);
    }

    private float b(int i6, int i7, int i8, int i9) {
        s3.b bVar = this.f6002a;
        int iG = bVar.g();
        int[] iArr = this.f6009h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i10 = i6;
        while (i10 >= 0 && bVar.e(i7, i10)) {
            int i11 = iArr[1];
            if (i11 > i8) {
                break;
            }
            iArr[1] = i11 + 1;
            i10--;
        }
        if (i10 >= 0 && iArr[1] <= i8) {
            while (i10 >= 0 && !bVar.e(i7, i10)) {
                int i12 = iArr[0];
                if (i12 > i8) {
                    break;
                }
                iArr[0] = i12 + 1;
                i10--;
            }
            if (iArr[0] > i8) {
                return Float.NaN;
            }
            int i13 = i6 + 1;
            while (i13 < iG && bVar.e(i7, i13)) {
                int i14 = iArr[1];
                if (i14 > i8) {
                    break;
                }
                iArr[1] = i14 + 1;
                i13++;
            }
            if (i13 != iG && iArr[1] <= i8) {
                while (i13 < iG && !bVar.e(i7, i13)) {
                    int i15 = iArr[2];
                    if (i15 > i8) {
                        break;
                    }
                    iArr[2] = i15 + 1;
                    i13++;
                }
                int i16 = iArr[2];
                if (i16 <= i8 && Math.abs(((iArr[0] + iArr[1]) + i16) - i9) * 5 < i9 * 2 && d(iArr)) {
                    return a(iArr, i13);
                }
            }
        }
        return Float.NaN;
    }

    private boolean d(int[] iArr) {
        float f6 = this.f6008g;
        float f7 = f6 / 2.0f;
        for (int i6 = 0; i6 < 3; i6++) {
            if (Math.abs(f6 - iArr[i6]) >= f7) {
                return false;
            }
        }
        return true;
    }

    private a e(int[] iArr, int i6, int i7) {
        int i8 = iArr[0] + iArr[1] + iArr[2];
        float fA = a(iArr, i7);
        float fB = b(i6, (int) fA, iArr[1] * 2, i8);
        if (Float.isNaN(fB)) {
            return null;
        }
        float f6 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (a aVar : this.f6003b) {
            if (aVar.f(f6, fB, fA)) {
                return aVar.g(fB, fA, f6);
            }
        }
        this.f6003b.add(new a(fA, fB, f6));
        return null;
    }

    a c() throws k {
        a aVarE;
        a aVarE2;
        int i6 = this.f6004c;
        int i7 = this.f6007f;
        int i8 = this.f6006e + i6;
        int i9 = this.f6005d + (i7 / 2);
        int[] iArr = new int[3];
        for (int i10 = 0; i10 < i7; i10++) {
            int i11 = ((i10 & 1) == 0 ? (i10 + 1) / 2 : -((i10 + 1) / 2)) + i9;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i12 = i6;
            while (i12 < i8 && !this.f6002a.e(i12, i11)) {
                i12++;
            }
            int i13 = 0;
            while (i12 < i8) {
                if (!this.f6002a.e(i12, i11)) {
                    if (i13 == 1) {
                        i13++;
                    }
                    iArr[i13] = iArr[i13] + 1;
                } else if (i13 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i13 != 2) {
                    i13++;
                    iArr[i13] = iArr[i13] + 1;
                } else {
                    if (d(iArr) && (aVarE2 = e(iArr, i11, i12)) != null) {
                        return aVarE2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i13 = 1;
                }
                i12++;
            }
            if (d(iArr) && (aVarE = e(iArr, i11, i8)) != null) {
                return aVarE;
            }
        }
        if (this.f6003b.isEmpty()) {
            throw k.getNotFoundInstance();
        }
        return (a) this.f6003b.get(0);
    }
}
