package defpackage;

import androidx.annotation.Nullable;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class jd2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f23021a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f23022b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f23023c = new Object();
    private static int[] d = new int[10];

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f23025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23026c;
        public final int d;
        public final int[] e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final float j;

        public a(int i, boolean z, int i2, int i3, int[] iArr, int i4, int i5, int i6, int i7, float f) {
            this.f23024a = i;
            this.f23025b = z;
            this.f23026c = i2;
            this.d = i3;
            this.e = iArr;
            this.f = i4;
            this.g = i5;
            this.h = i6;
            this.i = i7;
            this.j = f;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23028b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f23029c;

        public b(int i, int i2, boolean z) {
            this.f23027a = i;
            this.f23028b = i2;
            this.f23029c = z;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f23031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23032c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final float h;
        public final boolean i;
        public final boolean j;
        public final int k;
        public final int l;
        public final int m;
        public final boolean n;

        public c(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, boolean z, boolean z2, int i8, int i9, int i10, boolean z3) {
            this.f23030a = i;
            this.f23031b = i2;
            this.f23032c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = f;
            this.i = z;
            this.j = z2;
            this.k = i8;
            this.l = i9;
            this.m = i10;
            this.n = z3;
        }
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i4 = byteBuffer.get(i) & 255;
            if (i2 == 3) {
                if (i4 == 1 && (byteBuffer.get(i3) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i4 == 0) {
                i2++;
            }
            if (i4 != 0) {
                i2 = 0;
            }
            i = i3;
        }
    }

    public static int c(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        mf.g(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            a(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            a(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            a(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b2 = bArr[i5];
            if ((b2 & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b2 == 1) {
                    a(zArr);
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    private static int d(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int e(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }

    public static int f(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    public static boolean g(@Nullable String str, byte b2) {
        if ("video/avc".equals(str) && (b2 & 31) == 6) {
            return true;
        }
        return "video/hevc".equals(str) && ((b2 & 126) >> 1) == 39;
    }

    public static a h(byte[] bArr, int i, int i2) {
        return i(bArr, i + 2, i2);
    }

    public static a i(byte[] bArr, int i, int i2) {
        dq2 dq2Var = new dq2(bArr, i, i2);
        dq2Var.l(4);
        int iE = dq2Var.e(3);
        dq2Var.k();
        int iE2 = dq2Var.e(2);
        boolean zD = dq2Var.d();
        int iE3 = dq2Var.e(5);
        int i3 = 0;
        for (int i4 = 0; i4 < 32; i4++) {
            if (dq2Var.d()) {
                i3 |= 1 << i4;
            }
        }
        int[] iArr = new int[6];
        for (int i5 = 0; i5 < 6; i5++) {
            iArr[i5] = dq2Var.e(8);
        }
        int iE4 = dq2Var.e(8);
        int i6 = 0;
        for (int i7 = 0; i7 < iE; i7++) {
            if (dq2Var.d()) {
                i6 += 89;
            }
            if (dq2Var.d()) {
                i6 += 8;
            }
        }
        dq2Var.l(i6);
        if (iE > 0) {
            dq2Var.l((8 - iE) * 2);
        }
        int iH = dq2Var.h();
        int iH2 = dq2Var.h();
        if (iH2 == 3) {
            dq2Var.k();
        }
        int iH3 = dq2Var.h();
        int iH4 = dq2Var.h();
        if (dq2Var.d()) {
            int iH5 = dq2Var.h();
            int iH6 = dq2Var.h();
            int iH7 = dq2Var.h();
            int iH8 = dq2Var.h();
            iH3 -= ((iH2 == 1 || iH2 == 2) ? 2 : 1) * (iH5 + iH6);
            iH4 -= (iH2 == 1 ? 2 : 1) * (iH7 + iH8);
        }
        dq2Var.h();
        dq2Var.h();
        int iH9 = dq2Var.h();
        for (int i8 = dq2Var.d() ? 0 : iE; i8 <= iE; i8++) {
            dq2Var.h();
            dq2Var.h();
            dq2Var.h();
        }
        dq2Var.h();
        dq2Var.h();
        dq2Var.h();
        dq2Var.h();
        dq2Var.h();
        dq2Var.h();
        if (dq2Var.d() && dq2Var.d()) {
            n(dq2Var);
        }
        dq2Var.l(2);
        if (dq2Var.d()) {
            dq2Var.l(8);
            dq2Var.h();
            dq2Var.h();
            dq2Var.k();
        }
        p(dq2Var);
        if (dq2Var.d()) {
            for (int i9 = 0; i9 < dq2Var.h(); i9++) {
                dq2Var.l(iH9 + 4 + 1);
            }
        }
        dq2Var.l(2);
        float f = 1.0f;
        if (dq2Var.d()) {
            if (dq2Var.d()) {
                int iE5 = dq2Var.e(8);
                if (iE5 == 255) {
                    int iE6 = dq2Var.e(16);
                    int iE7 = dq2Var.e(16);
                    if (iE6 != 0 && iE7 != 0) {
                        f = iE6 / iE7;
                    }
                } else {
                    float[] fArr = f23022b;
                    if (iE5 < fArr.length) {
                        f = fArr[iE5];
                    } else {
                        yy1.i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iE5);
                    }
                }
            }
            if (dq2Var.d()) {
                dq2Var.k();
            }
            if (dq2Var.d()) {
                dq2Var.l(4);
                if (dq2Var.d()) {
                    dq2Var.l(24);
                }
            }
            if (dq2Var.d()) {
                dq2Var.h();
                dq2Var.h();
            }
            dq2Var.k();
            if (dq2Var.d()) {
                iH4 *= 2;
            }
        }
        return new a(iE2, zD, iE3, i3, iArr, iE4, iH, iH3, iH4, f);
    }

    public static b j(byte[] bArr, int i, int i2) {
        return k(bArr, i + 1, i2);
    }

    public static b k(byte[] bArr, int i, int i2) {
        dq2 dq2Var = new dq2(bArr, i, i2);
        int iH = dq2Var.h();
        int iH2 = dq2Var.h();
        dq2Var.k();
        return new b(iH, iH2, dq2Var.d());
    }

    public static c l(byte[] bArr, int i, int i2) {
        return m(bArr, i + 1, i2);
    }

    public static c m(byte[] bArr, int i, int i2) {
        int iH;
        boolean zD;
        int i3;
        boolean z;
        boolean z2;
        int iH2;
        float f;
        int i4;
        dq2 dq2Var = new dq2(bArr, i, i2);
        int iE = dq2Var.e(8);
        int iE2 = dq2Var.e(8);
        int iE3 = dq2Var.e(8);
        int iH3 = dq2Var.h();
        if (iE == 100 || iE == 110 || iE == 122 || iE == 244 || iE == 44 || iE == 83 || iE == 86 || iE == 118 || iE == 128 || iE == 138) {
            iH = dq2Var.h();
            zD = iH == 3 ? dq2Var.d() : false;
            dq2Var.h();
            dq2Var.h();
            dq2Var.k();
            if (dq2Var.d()) {
                int i5 = iH != 3 ? 8 : 12;
                int i6 = 0;
                while (i6 < i5) {
                    if (dq2Var.d()) {
                        o(dq2Var, i6 < 6 ? 16 : 64);
                    }
                    i6++;
                }
            }
        } else {
            iH = 1;
            zD = false;
        }
        int iH4 = dq2Var.h() + 4;
        int iH5 = dq2Var.h();
        if (iH5 == 0) {
            i3 = iH;
            z = zD;
            iH2 = dq2Var.h() + 4;
            z2 = false;
        } else {
            if (iH5 == 1) {
                boolean zD2 = dq2Var.d();
                dq2Var.g();
                dq2Var.g();
                z = zD;
                long jH = dq2Var.h();
                i3 = iH;
                for (int i7 = 0; i7 < jH; i7++) {
                    dq2Var.h();
                }
                z2 = zD2;
            } else {
                i3 = iH;
                z = zD;
                z2 = false;
            }
            iH2 = 0;
        }
        int iH6 = dq2Var.h();
        dq2Var.k();
        int iH7 = dq2Var.h() + 1;
        int iH8 = dq2Var.h() + 1;
        boolean zD3 = dq2Var.d();
        int i8 = (2 - (zD3 ? 1 : 0)) * iH8;
        if (!zD3) {
            dq2Var.k();
        }
        dq2Var.k();
        int i9 = iH7 * 16;
        int i10 = i8 * 16;
        if (dq2Var.d()) {
            int iH9 = dq2Var.h();
            int iH10 = dq2Var.h();
            int iH11 = dq2Var.h();
            int iH12 = dq2Var.h();
            if (i3 == 0) {
                i4 = 2 - (zD3 ? 1 : 0);
            } else {
                int i11 = i3;
                i = i11 == 3 ? 1 : 2;
                i4 = (2 - (zD3 ? 1 : 0)) * (i11 == 1 ? 2 : 1);
            }
            i9 -= (iH9 + iH10) * i;
            i10 -= (iH11 + iH12) * i4;
        }
        int i12 = i9;
        int i13 = i10;
        float f2 = 1.0f;
        if (dq2Var.d() && dq2Var.d()) {
            int iE4 = dq2Var.e(8);
            if (iE4 == 255) {
                int iE5 = dq2Var.e(16);
                int iE6 = dq2Var.e(16);
                if (iE5 != 0 && iE6 != 0) {
                    f2 = iE5 / iE6;
                }
                f = f2;
            } else {
                float[] fArr = f23022b;
                if (iE4 < fArr.length) {
                    f = fArr[iE4];
                } else {
                    yy1.i("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iE4);
                    f = 1.0f;
                }
            }
        } else {
            f = 1.0f;
        }
        return new c(iE, iE2, iE3, iH3, iH6, i12, i13, f, z, zD3, iH4, iH5, iH2, z2);
    }

    private static void n(dq2 dq2Var) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                int i3 = 1;
                if (dq2Var.d()) {
                    int iMin = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        dq2Var.g();
                    }
                    for (int i4 = 0; i4 < iMin; i4++) {
                        dq2Var.g();
                    }
                } else {
                    dq2Var.h();
                }
                if (i == 3) {
                    i3 = 3;
                }
                i2 += i3;
            }
        }
    }

    private static void o(dq2 dq2Var, int i) {
        int iG = 8;
        int i2 = 8;
        for (int i3 = 0; i3 < i; i3++) {
            if (iG != 0) {
                iG = ((dq2Var.g() + i2) + 256) % 256;
            }
            if (iG != 0) {
                i2 = iG;
            }
        }
    }

    private static void p(dq2 dq2Var) {
        int iH = dq2Var.h();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        while (i3 < iH) {
            if (i3 != 0 && dq2Var.d()) {
                int i4 = i + i2;
                int iH2 = (1 - ((dq2Var.d() ? 1 : 0) * 2)) * (dq2Var.h() + 1);
                int i5 = i4 + 1;
                boolean[] zArr = new boolean[i5];
                for (int i6 = 0; i6 <= i4; i6++) {
                    if (dq2Var.d()) {
                        zArr[i6] = true;
                    } else {
                        zArr[i6] = dq2Var.d();
                    }
                }
                int[] iArr2 = new int[i5];
                int[] iArr3 = new int[i5];
                int i7 = 0;
                for (int i8 = i2 - 1; i8 >= 0; i8--) {
                    int i9 = iArrCopyOf[i8] + iH2;
                    if (i9 < 0 && zArr[i + i8]) {
                        iArr2[i7] = i9;
                        i7++;
                    }
                }
                if (iH2 < 0 && zArr[i4]) {
                    iArr2[i7] = iH2;
                    i7++;
                }
                for (int i10 = 0; i10 < i; i10++) {
                    int i11 = iArr[i10] + iH2;
                    if (i11 < 0 && zArr[i10]) {
                        iArr2[i7] = i11;
                        i7++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr2, i7);
                int i12 = 0;
                for (int i13 = i - 1; i13 >= 0; i13--) {
                    int i14 = iArr[i13] + iH2;
                    if (i14 > 0 && zArr[i13]) {
                        iArr3[i12] = i14;
                        i12++;
                    }
                }
                if (iH2 > 0 && zArr[i4]) {
                    iArr3[i12] = iH2;
                    i12++;
                }
                for (int i15 = 0; i15 < i2; i15++) {
                    int i16 = iArrCopyOf[i15] + iH2;
                    if (i16 > 0 && zArr[i + i15]) {
                        iArr3[i12] = i16;
                        i12++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr3, i12);
                iArr = iArrCopyOf2;
                i = i7;
                i2 = i12;
            } else {
                int iH3 = dq2Var.h();
                int iH4 = dq2Var.h();
                int[] iArr4 = new int[iH3];
                for (int i17 = 0; i17 < iH3; i17++) {
                    iArr4[i17] = dq2Var.h() + 1;
                    dq2Var.k();
                }
                int[] iArr5 = new int[iH4];
                for (int i18 = 0; i18 < iH4; i18++) {
                    iArr5[i18] = dq2Var.h() + 1;
                    dq2Var.k();
                }
                i = iH3;
                iArr = iArr4;
                i2 = iH4;
                iArrCopyOf = iArr5;
            }
            i3++;
        }
    }

    public static int q(byte[] bArr, int i) {
        int i2;
        synchronized (f23023c) {
            int iD = 0;
            int i3 = 0;
            while (iD < i) {
                try {
                    iD = d(bArr, iD, i);
                    if (iD < i) {
                        int[] iArr = d;
                        if (iArr.length <= i3) {
                            d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        d[i3] = iD;
                        iD += 3;
                        i3++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = i - i3;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = d[i6] - i5;
                System.arraycopy(bArr, i5, bArr, i4, i7);
                int i8 = i4 + i7;
                int i9 = i8 + 1;
                bArr[i8] = 0;
                i4 = i9 + 1;
                bArr[i9] = 0;
                i5 += i7 + 3;
            }
            System.arraycopy(bArr, i5, bArr, i4, i2 - i4);
        }
        return i2;
    }
}
