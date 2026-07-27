package com.google.android.exoplayer2.util;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f4780a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f4781b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f4782c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int[] f4783d = new int[10];

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4785b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4786c;

        public a(int i6, int i7, boolean z5) {
            this.f4784a = i6;
            this.f4785b = i7;
            this.f4786c = z5;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4790d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4791e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4792f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f4793g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f4794h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f4795i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f4796j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f4797k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f4798l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f4799m;

        public b(int i6, int i7, int i8, int i9, int i10, int i11, float f6, boolean z5, boolean z6, int i12, int i13, int i14, boolean z7) {
            this.f4787a = i6;
            this.f4788b = i7;
            this.f4789c = i8;
            this.f4790d = i9;
            this.f4791e = i10;
            this.f4792f = i11;
            this.f4793g = f6;
            this.f4794h = z5;
            this.f4795i = z6;
            this.f4796j = i12;
            this.f4797k = i13;
            this.f4798l = i14;
            this.f4799m = z7;
        }
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            int i8 = i6 + 1;
            if (i8 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i9 = byteBuffer.get(i6) & 255;
            if (i7 == 3) {
                if (i9 == 1 && (byteBuffer.get(i8) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i6 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i9 == 0) {
                i7++;
            }
            if (i9 != 0) {
                i7 = 0;
            }
            i6 = i8;
        }
    }

    public static int c(byte[] bArr, int i6, int i7, boolean[] zArr) {
        int i8 = i7 - i6;
        com.google.android.exoplayer2.util.a.g(i8 >= 0);
        if (i8 == 0) {
            return i7;
        }
        if (zArr[0]) {
            a(zArr);
            return i6 - 3;
        }
        if (i8 > 1 && zArr[1] && bArr[i6] == 1) {
            a(zArr);
            return i6 - 2;
        }
        if (i8 > 2 && zArr[2] && bArr[i6] == 0 && bArr[i6 + 1] == 1) {
            a(zArr);
            return i6 - 1;
        }
        int i9 = i7 - 1;
        int i10 = i6 + 2;
        while (i10 < i9) {
            byte b6 = bArr[i10];
            if ((b6 & 254) == 0) {
                int i11 = i10 - 2;
                if (bArr[i11] == 0 && bArr[i10 - 1] == 0 && b6 == 1) {
                    a(zArr);
                    return i11;
                }
                i10 -= 2;
            }
            i10 += 3;
        }
        zArr[0] = i8 <= 2 ? !(i8 != 2 ? !(zArr[1] && bArr[i9] == 1) : !(zArr[2] && bArr[i7 + (-2)] == 0 && bArr[i9] == 1)) : bArr[i7 + (-3)] == 0 && bArr[i7 + (-2)] == 0 && bArr[i9] == 1;
        zArr[1] = i8 <= 1 ? zArr[2] && bArr[i9] == 0 : bArr[i7 + (-2)] == 0 && bArr[i9] == 0;
        zArr[2] = bArr[i9] == 0;
        return i7;
    }

    private static int d(byte[] bArr, int i6, int i7) {
        while (i6 < i7 - 2) {
            if (bArr[i6] == 0 && bArr[i6 + 1] == 0 && bArr[i6 + 2] == 3) {
                return i6;
            }
            i6++;
        }
        return i7;
    }

    public static int e(byte[] bArr, int i6) {
        return (bArr[i6 + 3] & 126) >> 1;
    }

    public static int f(byte[] bArr, int i6) {
        return bArr[i6 + 3] & 31;
    }

    public static boolean g(String str, byte b6) {
        if ("video/avc".equals(str) && (b6 & 31) == 6) {
            return true;
        }
        return "video/hevc".equals(str) && ((b6 & 126) >> 1) == 39;
    }

    public static a h(byte[] bArr, int i6, int i7) {
        z zVar = new z(bArr, i6, i7);
        zVar.l(8);
        int iH = zVar.h();
        int iH2 = zVar.h();
        zVar.k();
        return new a(iH, iH2, zVar.d());
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b i(byte[] bArr, int i6, int i7) {
        int iH;
        boolean zD;
        int i8;
        boolean z5;
        int iH2;
        boolean z6;
        boolean zD2;
        float f6;
        int i9;
        z zVar = new z(bArr, i6, i7);
        zVar.l(8);
        int iE = zVar.e(8);
        int iE2 = zVar.e(8);
        int iE3 = zVar.e(8);
        int iH3 = zVar.h();
        if (iE == 100 || iE == 110 || iE == 122 || iE == 244 || iE == 44 || iE == 83 || iE == 86 || iE == 118 || iE == 128 || iE == 138) {
            iH = zVar.h();
            zD = iH == 3 ? zVar.d() : false;
            zVar.h();
            zVar.h();
            zVar.k();
            if (zVar.d()) {
                int i10 = iH != 3 ? 8 : 12;
                int i11 = 0;
                while (i11 < i10) {
                    if (zVar.d()) {
                        j(zVar, i11 < 6 ? 16 : 64);
                    }
                    i11++;
                }
            }
        } else {
            iH = 1;
            zD = false;
        }
        int iH4 = zVar.h() + 4;
        int iH5 = zVar.h();
        if (iH5 == 0) {
            iH2 = zVar.h() + 4;
            i8 = iH;
            z5 = zD;
        } else {
            if (iH5 == 1) {
                boolean zD3 = zVar.d();
                zVar.g();
                zVar.g();
                z5 = zD;
                long jH = zVar.h();
                i8 = iH;
                for (int i12 = 0; i12 < jH; i12++) {
                    zVar.h();
                }
                z6 = zD3;
                iH2 = 0;
                zVar.h();
                zVar.k();
                int iH6 = zVar.h() + 1;
                int iH7 = zVar.h() + 1;
                zD2 = zVar.d();
                int i13 = (2 - (zD2 ? 1 : 0)) * iH7;
                if (!zD2) {
                    zVar.k();
                }
                zVar.k();
                int i14 = iH6 * 16;
                int i15 = i13 * 16;
                if (zVar.d()) {
                    int iH8 = zVar.h();
                    int iH9 = zVar.h();
                    int iH10 = zVar.h();
                    int iH11 = zVar.h();
                    if (i8 == 0) {
                        i9 = 2 - (zD2 ? 1 : 0);
                    } else {
                        int i16 = i8;
                        i = i16 == 3 ? 1 : 2;
                        i9 = (2 - (zD2 ? 1 : 0)) * (i16 == 1 ? 2 : 1);
                    }
                    i14 -= (iH8 + iH9) * i;
                    i15 -= (iH10 + iH11) * i9;
                }
                int i17 = i14;
                int i18 = i15;
                float f7 = 1.0f;
                if (zVar.d() || !zVar.d()) {
                    f6 = 1.0f;
                } else {
                    int iE4 = zVar.e(8);
                    if (iE4 == 255) {
                        int iE5 = zVar.e(16);
                        int iE6 = zVar.e(16);
                        if (iE5 != 0 && iE6 != 0) {
                            f7 = iE5 / iE6;
                        }
                        f6 = f7;
                    } else {
                        float[] fArr = f4781b;
                        if (iE4 < fArr.length) {
                            f6 = fArr[iE4];
                        } else {
                            StringBuilder sb = new StringBuilder(46);
                            sb.append("Unexpected aspect_ratio_idc value: ");
                            sb.append(iE4);
                            n.h("NalUnitUtil", sb.toString());
                            f6 = 1.0f;
                        }
                    }
                }
                return new b(iE, iE2, iE3, iH3, i17, i18, f6, z5, zD2, iH4, iH5, iH2, z6);
            }
            i8 = iH;
            z5 = zD;
            iH2 = 0;
        }
        z6 = false;
        zVar.h();
        zVar.k();
        int iH62 = zVar.h() + 1;
        int iH72 = zVar.h() + 1;
        zD2 = zVar.d();
        int i132 = (2 - (zD2 ? 1 : 0)) * iH72;
        if (!zD2) {
        }
        zVar.k();
        int i142 = iH62 * 16;
        int i152 = i132 * 16;
        if (zVar.d()) {
        }
        int i172 = i142;
        int i182 = i152;
        float f72 = 1.0f;
        if (zVar.d()) {
            f6 = 1.0f;
        }
        return new b(iE, iE2, iE3, iH3, i172, i182, f6, z5, zD2, iH4, iH5, iH2, z6);
    }

    private static void j(z zVar, int i6) {
        int iG = 8;
        int i7 = 8;
        for (int i8 = 0; i8 < i6; i8++) {
            if (iG != 0) {
                iG = ((zVar.g() + i7) + 256) % 256;
            }
            if (iG != 0) {
                i7 = iG;
            }
        }
    }

    public static int k(byte[] bArr, int i6) {
        int i7;
        synchronized (f4782c) {
            int iD = 0;
            int i8 = 0;
            while (iD < i6) {
                try {
                    iD = d(bArr, iD, i6);
                    if (iD < i6) {
                        int[] iArr = f4783d;
                        if (iArr.length <= i8) {
                            f4783d = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f4783d[i8] = iD;
                        iD += 3;
                        i8++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i7 = i6 - i8;
            int i9 = 0;
            int i10 = 0;
            for (int i11 = 0; i11 < i8; i11++) {
                int i12 = f4783d[i11] - i10;
                System.arraycopy(bArr, i10, bArr, i9, i12);
                int i13 = i9 + i12;
                int i14 = i13 + 1;
                bArr[i13] = 0;
                i9 = i14 + 1;
                bArr[i14] = 0;
                i10 += i12 + 3;
            }
            System.arraycopy(bArr, i10, bArr, i9, i7 - i9);
        }
        return i7;
    }
}
