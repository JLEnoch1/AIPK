package com.netease.nimlib.push.packet.a.b.a.a.a;

import io.flutter.embedding.android.KeyboardMap;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int[] f16085a = {-1, -1, 0, -1, -1, -1, -1, -2};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f16086b = {1, 0, -2, 1, 1, -2, 0, 2, -2, -3, 3, -2, -1, -1, 0, -2};

    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (com.netease.nimlib.push.packet.a.b.c.c.a(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= Integer.MAX_VALUE && com.netease.nimlib.push.packet.a.b.c.c.b(iArr3, f16085a))) {
            a(iArr3);
        }
    }

    public static void b(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrB = com.netease.nimlib.push.packet.a.b.c.c.b();
        com.netease.nimlib.push.packet.a.b.c.c.c(iArr, iArr2, iArrB);
        b(iArrB, iArr3);
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        if (com.netease.nimlib.push.packet.a.b.c.c.d(iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && com.netease.nimlib.push.packet.a.b.c.b.b(16, iArr3, f16086b))) {
            com.netease.nimlib.push.packet.a.b.c.b.c(16, f16086b, iArr3);
        }
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        if (com.netease.nimlib.push.packet.a.b.c.c.e(iArr, iArr2, iArr3) != 0) {
            b(iArr3);
        }
    }

    public static void d(int[] iArr, int[] iArr2) {
        if (com.netease.nimlib.push.packet.a.b.c.b.a(8, iArr, 0, iArr2) != 0 || ((iArr2[7] >>> 1) >= Integer.MAX_VALUE && com.netease.nimlib.push.packet.a.b.c.c.b(iArr2, f16085a))) {
            a(iArr2);
        }
    }

    public static int[] a(BigInteger bigInteger) {
        int[] iArrA = com.netease.nimlib.push.packet.a.b.c.c.a(bigInteger);
        if ((iArrA[7] >>> 1) >= Integer.MAX_VALUE) {
            int[] iArr = f16085a;
            if (com.netease.nimlib.push.packet.a.b.c.c.b(iArrA, iArr)) {
                com.netease.nimlib.push.packet.a.b.c.c.d(iArr, iArrA);
            }
        }
        return iArrA;
    }

    public static void b(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[8]) & KeyboardMap.kValueMask;
        long j2 = ((long) iArr[9]) & KeyboardMap.kValueMask;
        long j3 = ((long) iArr[10]) & KeyboardMap.kValueMask;
        long j4 = ((long) iArr[11]) & KeyboardMap.kValueMask;
        long j5 = ((long) iArr[12]) & KeyboardMap.kValueMask;
        long j6 = ((long) iArr[13]) & KeyboardMap.kValueMask;
        long j7 = ((long) iArr[14]) & KeyboardMap.kValueMask;
        long j8 = ((long) iArr[15]) & KeyboardMap.kValueMask;
        long j9 = j3 + j4;
        long j10 = j6 + j7;
        long j11 = j10 + (j8 << 1);
        long j12 = j + j2 + j10;
        long j13 = j9 + j5 + j8 + j12;
        long j14 = (((long) iArr[0]) & KeyboardMap.kValueMask) + j13 + j6 + j7 + j8 + 0;
        iArr2[0] = (int) j14;
        long j15 = (j14 >> 32) + (((((long) iArr[1]) & KeyboardMap.kValueMask) + j13) - j) + j7 + j8;
        iArr2[1] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr[2]) & KeyboardMap.kValueMask) - j12);
        iArr2[2] = (int) j16;
        long j17 = (j16 >> 32) + ((((((long) iArr[3]) & KeyboardMap.kValueMask) + j13) - j2) - j3) + j6;
        iArr2[3] = (int) j17;
        long j18 = (j17 >> 32) + ((((((long) iArr[4]) & KeyboardMap.kValueMask) + j13) - j9) - j) + j7;
        iArr2[4] = (int) j18;
        long j19 = (j18 >> 32) + (((long) iArr[5]) & KeyboardMap.kValueMask) + j11 + j3;
        iArr2[5] = (int) j19;
        long j20 = (j19 >> 32) + (((long) iArr[6]) & KeyboardMap.kValueMask) + j4 + j7 + j8;
        iArr2[6] = (int) j20;
        long j21 = (j20 >> 32) + (KeyboardMap.kValueMask & ((long) iArr[7])) + j13 + j11 + j5;
        iArr2[7] = (int) j21;
        a((int) (j21 >> 32), iArr2);
    }

    public static void c(int[] iArr, int[] iArr2) {
        int[] iArrB = com.netease.nimlib.push.packet.a.b.c.c.b();
        com.netease.nimlib.push.packet.a.b.c.c.c(iArr, iArrB);
        b(iArrB, iArr2);
    }

    public static void a(int[] iArr, int[] iArr2) {
        if (com.netease.nimlib.push.packet.a.b.c.c.b(iArr)) {
            com.netease.nimlib.push.packet.a.b.c.c.d(iArr2);
        } else {
            com.netease.nimlib.push.packet.a.b.c.c.e(f16085a, iArr, iArr2);
        }
    }

    public static void a(int i, int[] iArr) {
        long j;
        if (i != 0) {
            long j2 = ((long) i) & KeyboardMap.kValueMask;
            long j3 = (((long) iArr[0]) & KeyboardMap.kValueMask) + j2 + 0;
            iArr[0] = (int) j3;
            long j4 = j3 >> 32;
            if (j4 != 0) {
                long j5 = j4 + (((long) iArr[1]) & KeyboardMap.kValueMask);
                iArr[1] = (int) j5;
                j4 = j5 >> 32;
            }
            long j6 = j4 + ((((long) iArr[2]) & KeyboardMap.kValueMask) - j2);
            iArr[2] = (int) j6;
            long j7 = (j6 >> 32) + (((long) iArr[3]) & KeyboardMap.kValueMask) + j2;
            iArr[3] = (int) j7;
            long j8 = j7 >> 32;
            if (j8 != 0) {
                long j9 = j8 + (((long) iArr[4]) & KeyboardMap.kValueMask);
                iArr[4] = (int) j9;
                long j10 = (j9 >> 32) + (((long) iArr[5]) & KeyboardMap.kValueMask);
                iArr[5] = (int) j10;
                long j11 = (j10 >> 32) + (((long) iArr[6]) & KeyboardMap.kValueMask);
                iArr[6] = (int) j11;
                j8 = j11 >> 32;
            }
            long j12 = j8 + (KeyboardMap.kValueMask & ((long) iArr[7])) + j2;
            iArr[7] = (int) j12;
            j = j12 >> 32;
        } else {
            j = 0;
        }
        if (j != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && com.netease.nimlib.push.packet.a.b.c.c.b(iArr, f16085a))) {
            a(iArr);
        }
    }

    private static void b(int[] iArr) {
        long j = (((long) iArr[0]) & KeyboardMap.kValueMask) - 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (((long) iArr[1]) & KeyboardMap.kValueMask);
            iArr[1] = (int) j3;
            j2 = j3 >> 32;
        }
        long j4 = j2 + (((long) iArr[2]) & KeyboardMap.kValueMask) + 1;
        iArr[2] = (int) j4;
        long j5 = (j4 >> 32) + ((((long) iArr[3]) & KeyboardMap.kValueMask) - 1);
        iArr[3] = (int) j5;
        long j6 = j5 >> 32;
        if (j6 != 0) {
            long j7 = j6 + (((long) iArr[4]) & KeyboardMap.kValueMask);
            iArr[4] = (int) j7;
            long j8 = (j7 >> 32) + (((long) iArr[5]) & KeyboardMap.kValueMask);
            iArr[5] = (int) j8;
            long j9 = (j8 >> 32) + (((long) iArr[6]) & KeyboardMap.kValueMask);
            iArr[6] = (int) j9;
            j6 = j9 >> 32;
        }
        iArr[7] = (int) (j6 + ((KeyboardMap.kValueMask & ((long) iArr[7])) - 1));
    }

    public static void a(int[] iArr, int i, int[] iArr2) {
        int[] iArrB = com.netease.nimlib.push.packet.a.b.c.c.b();
        com.netease.nimlib.push.packet.a.b.c.c.c(iArr, iArrB);
        b(iArrB, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            }
            com.netease.nimlib.push.packet.a.b.c.c.c(iArr2, iArrB);
            b(iArrB, iArr2);
        }
    }

    private static void a(int[] iArr) {
        long j = (((long) iArr[0]) & KeyboardMap.kValueMask) + 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (((long) iArr[1]) & KeyboardMap.kValueMask);
            iArr[1] = (int) j3;
            j2 = j3 >> 32;
        }
        long j4 = j2 + ((((long) iArr[2]) & KeyboardMap.kValueMask) - 1);
        iArr[2] = (int) j4;
        long j5 = (j4 >> 32) + (((long) iArr[3]) & KeyboardMap.kValueMask) + 1;
        iArr[3] = (int) j5;
        long j6 = j5 >> 32;
        if (j6 != 0) {
            long j7 = j6 + (((long) iArr[4]) & KeyboardMap.kValueMask);
            iArr[4] = (int) j7;
            long j8 = (j7 >> 32) + (((long) iArr[5]) & KeyboardMap.kValueMask);
            iArr[5] = (int) j8;
            long j9 = (j8 >> 32) + (((long) iArr[6]) & KeyboardMap.kValueMask);
            iArr[6] = (int) j9;
            j6 = j9 >> 32;
        }
        iArr[7] = (int) (j6 + (KeyboardMap.kValueMask & ((long) iArr[7])) + 1);
    }
}
