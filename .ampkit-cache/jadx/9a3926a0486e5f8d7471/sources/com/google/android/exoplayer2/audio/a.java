package com.google.android.exoplayer2.audio;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f3440a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f3441b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3443b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3444c;

        private b(int i6, int i7, String str) {
            this.f3442a = i6;
            this.f3443b = i7;
            this.f3444c = str;
        }
    }

    public static byte[] a(int i6, int i7) {
        int i8 = 0;
        int i9 = 0;
        int i10 = -1;
        while (true) {
            int[] iArr = f3440a;
            if (i9 >= iArr.length) {
                break;
            }
            if (i6 == iArr[i9]) {
                i10 = i9;
            }
            i9++;
        }
        int i11 = -1;
        while (true) {
            int[] iArr2 = f3441b;
            if (i8 >= iArr2.length) {
                break;
            }
            if (i7 == iArr2[i8]) {
                i11 = i8;
            }
            i8++;
        }
        if (i6 != -1 && i11 != -1) {
            return b(2, i10, i11);
        }
        StringBuilder sb = new StringBuilder(67);
        sb.append("Invalid sample rate or number of channels: ");
        sb.append(i6);
        sb.append(", ");
        sb.append(i7);
        throw new IllegalArgumentException(sb.toString());
    }

    public static byte[] b(int i6, int i7, int i8) {
        return new byte[]{(byte) (((i6 << 3) & 248) | ((i7 >> 1) & 7)), (byte) (((i7 << 7) & 128) | ((i8 << 3) & 120))};
    }

    private static int c(com.google.android.exoplayer2.util.x xVar) {
        int iH = xVar.h(5);
        return iH == 31 ? xVar.h(6) + 32 : iH;
    }

    public static int d(int i6) {
        if (i6 == 2) {
            return 10;
        }
        if (i6 == 5) {
            return 11;
        }
        if (i6 == 29) {
            return 12;
        }
        if (i6 == 42) {
            return 16;
        }
        if (i6 != 22) {
            return i6 != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    private static int e(com.google.android.exoplayer2.util.x xVar) {
        int iH = xVar.h(4);
        if (iH == 15) {
            return xVar.h(24);
        }
        com.google.android.exoplayer2.util.a.a(iH < 13);
        return f3440a[iH];
    }

    public static b f(com.google.android.exoplayer2.util.x xVar, boolean z5) throws com.google.android.exoplayer2.f1 {
        int iC = c(xVar);
        int iE = e(xVar);
        int iH = xVar.h(4);
        StringBuilder sb = new StringBuilder(19);
        sb.append("mp4a.40.");
        sb.append(iC);
        String string = sb.toString();
        if (iC == 5 || iC == 29) {
            iE = e(xVar);
            iC = c(xVar);
            if (iC == 22) {
                iH = xVar.h(4);
            }
        }
        if (z5) {
            if (iC != 1 && iC != 2 && iC != 3 && iC != 4 && iC != 6 && iC != 7 && iC != 17) {
                switch (iC) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder(42);
                        sb2.append("Unsupported audio object type: ");
                        sb2.append(iC);
                        throw new com.google.android.exoplayer2.f1(sb2.toString());
                }
            }
            h(xVar, iC, iH);
            switch (iC) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iH2 = xVar.h(2);
                    if (iH2 == 2 || iH2 == 3) {
                        StringBuilder sb3 = new StringBuilder(33);
                        sb3.append("Unsupported epConfig: ");
                        sb3.append(iH2);
                        throw new com.google.android.exoplayer2.f1(sb3.toString());
                    }
                    break;
            }
        }
        int i6 = f3441b[iH];
        com.google.android.exoplayer2.util.a.a(i6 != -1);
        return new b(iE, i6, string);
    }

    public static b g(byte[] bArr) {
        return f(new com.google.android.exoplayer2.util.x(bArr), false);
    }

    private static void h(com.google.android.exoplayer2.util.x xVar, int i6, int i7) {
        if (xVar.g()) {
            com.google.android.exoplayer2.util.n.h("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (xVar.g()) {
            xVar.r(14);
        }
        boolean zG = xVar.g();
        if (i7 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i6 == 6 || i6 == 20) {
            xVar.r(3);
        }
        if (zG) {
            if (i6 == 22) {
                xVar.r(16);
            }
            if (i6 == 17 || i6 == 19 || i6 == 20 || i6 == 23) {
                xVar.r(3);
            }
            xVar.r(1);
        }
    }
}
