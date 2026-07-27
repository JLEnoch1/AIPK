package com.netease.nimlib.push.packet.a.b.c;

import com.netease.nimlib.push.packet.a.c.e;
import io.flutter.embedding.android.KeyboardMap;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static int a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & KeyboardMap.kValueMask) + (((long) iArr2[0]) & KeyboardMap.kValueMask) + 0;
        iArr3[0] = (int) j;
        long j2 = (j >>> 32) + (((long) iArr[1]) & KeyboardMap.kValueMask) + (((long) iArr2[1]) & KeyboardMap.kValueMask);
        iArr3[1] = (int) j2;
        long j3 = (j2 >>> 32) + (((long) iArr[2]) & KeyboardMap.kValueMask) + (((long) iArr2[2]) & KeyboardMap.kValueMask);
        iArr3[2] = (int) j3;
        long j4 = (j3 >>> 32) + (((long) iArr[3]) & KeyboardMap.kValueMask) + (((long) iArr2[3]) & KeyboardMap.kValueMask);
        iArr3[3] = (int) j4;
        long j5 = (j4 >>> 32) + (((long) iArr[4]) & KeyboardMap.kValueMask) + (((long) iArr2[4]) & KeyboardMap.kValueMask);
        iArr3[4] = (int) j5;
        long j6 = (j5 >>> 32) + (((long) iArr[5]) & KeyboardMap.kValueMask) + (((long) iArr2[5]) & KeyboardMap.kValueMask);
        iArr3[5] = (int) j6;
        long j7 = (j6 >>> 32) + (((long) iArr[6]) & KeyboardMap.kValueMask) + (((long) iArr2[6]) & KeyboardMap.kValueMask);
        iArr3[6] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[7]) & KeyboardMap.kValueMask) + (((long) iArr2[7]) & KeyboardMap.kValueMask);
        iArr3[7] = (int) j8;
        return (int) (j8 >>> 32);
    }

    public static int[] a() {
        return new int[8];
    }

    public static int b(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & KeyboardMap.kValueMask) + (((long) iArr2[0]) & KeyboardMap.kValueMask) + (((long) iArr3[0]) & KeyboardMap.kValueMask) + 0;
        iArr3[0] = (int) j;
        long j2 = (j >>> 32) + (((long) iArr[1]) & KeyboardMap.kValueMask) + (((long) iArr2[1]) & KeyboardMap.kValueMask) + (((long) iArr3[1]) & KeyboardMap.kValueMask);
        iArr3[1] = (int) j2;
        long j3 = (j2 >>> 32) + (((long) iArr[2]) & KeyboardMap.kValueMask) + (((long) iArr2[2]) & KeyboardMap.kValueMask) + (((long) iArr3[2]) & KeyboardMap.kValueMask);
        iArr3[2] = (int) j3;
        long j4 = (j3 >>> 32) + (((long) iArr[3]) & KeyboardMap.kValueMask) + (((long) iArr2[3]) & KeyboardMap.kValueMask) + (((long) iArr3[3]) & KeyboardMap.kValueMask);
        iArr3[3] = (int) j4;
        long j5 = (j4 >>> 32) + (((long) iArr[4]) & KeyboardMap.kValueMask) + (((long) iArr2[4]) & KeyboardMap.kValueMask) + (((long) iArr3[4]) & KeyboardMap.kValueMask);
        iArr3[4] = (int) j5;
        long j6 = (j5 >>> 32) + (((long) iArr[5]) & KeyboardMap.kValueMask) + (((long) iArr2[5]) & KeyboardMap.kValueMask) + (((long) iArr3[5]) & KeyboardMap.kValueMask);
        iArr3[5] = (int) j6;
        long j7 = (j6 >>> 32) + (((long) iArr[6]) & KeyboardMap.kValueMask) + (((long) iArr2[6]) & KeyboardMap.kValueMask) + (((long) iArr3[6]) & KeyboardMap.kValueMask);
        iArr3[6] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[7]) & KeyboardMap.kValueMask) + (((long) iArr2[7]) & KeyboardMap.kValueMask) + (((long) iArr3[7]) & KeyboardMap.kValueMask);
        iArr3[7] = (int) j8;
        return (int) (j8 >>> 32);
    }

    public static int[] b() {
        return new int[16];
    }

    public static void c(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & KeyboardMap.kValueMask;
        long j2 = ((long) iArr2[1]) & KeyboardMap.kValueMask;
        long j3 = ((long) iArr2[2]) & KeyboardMap.kValueMask;
        long j4 = ((long) iArr2[3]) & KeyboardMap.kValueMask;
        long j5 = ((long) iArr2[4]) & KeyboardMap.kValueMask;
        long j6 = ((long) iArr2[5]) & KeyboardMap.kValueMask;
        long j7 = ((long) iArr2[6]) & KeyboardMap.kValueMask;
        long j8 = ((long) iArr2[7]) & KeyboardMap.kValueMask;
        long j9 = ((long) iArr[0]) & KeyboardMap.kValueMask;
        long j10 = (j9 * j) + 0;
        iArr3[0] = (int) j10;
        long j11 = (j10 >>> 32) + (j9 * j2);
        iArr3[1] = (int) j11;
        long j12 = (j11 >>> 32) + (j9 * j3);
        iArr3[2] = (int) j12;
        long j13 = (j12 >>> 32) + (j9 * j4);
        iArr3[3] = (int) j13;
        long j14 = (j13 >>> 32) + (j9 * j5);
        iArr3[4] = (int) j14;
        long j15 = (j14 >>> 32) + (j9 * j6);
        iArr3[5] = (int) j15;
        long j16 = (j15 >>> 32) + (j9 * j7);
        iArr3[6] = (int) j16;
        long j17 = (j16 >>> 32) + (j9 * j8);
        iArr3[7] = (int) j17;
        int i = (int) (j17 >>> 32);
        iArr3[8] = i;
        int i2 = 1;
        for (int i3 = 8; i2 < i3; i3 = 8) {
            long j18 = ((long) iArr[i2]) & KeyboardMap.kValueMask;
            int i4 = i2 + 0;
            long j19 = (j18 * j) + (((long) iArr3[i4]) & KeyboardMap.kValueMask) + 0;
            iArr3[i4] = (int) j19;
            int i5 = i2 + 1;
            long j20 = j2;
            long j21 = (j19 >>> 32) + (j18 * j2) + (((long) iArr3[i5]) & KeyboardMap.kValueMask);
            iArr3[i5] = (int) j21;
            int i6 = i2 + 2;
            long j22 = j6;
            long j23 = (j21 >>> 32) + (j18 * j3) + (((long) iArr3[i6]) & KeyboardMap.kValueMask);
            iArr3[i6] = (int) j23;
            int i7 = i2 + 3;
            long j24 = (j23 >>> 32) + (j18 * j4) + (((long) iArr3[i7]) & KeyboardMap.kValueMask);
            iArr3[i7] = (int) j24;
            int i8 = i2 + 4;
            long j25 = (j24 >>> 32) + (j18 * j5) + (((long) iArr3[i8]) & KeyboardMap.kValueMask);
            iArr3[i8] = (int) j25;
            int i9 = i2 + 5;
            long j26 = (j25 >>> 32) + (j18 * j22) + (((long) iArr3[i9]) & KeyboardMap.kValueMask);
            iArr3[i9] = (int) j26;
            int i10 = i2 + 6;
            long j27 = (j26 >>> 32) + (j18 * j7) + (((long) iArr3[i10]) & KeyboardMap.kValueMask);
            iArr3[i10] = (int) j27;
            int i11 = i2 + 7;
            long j28 = (j27 >>> 32) + (j18 * j8) + (((long) iArr3[i11]) & KeyboardMap.kValueMask);
            iArr3[i11] = (int) j28;
            iArr3[i2 + 8] = (int) (j28 >>> 32);
            i2 = i5;
            j = j;
            j2 = j20;
            j6 = j22;
        }
    }

    public static int d(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = iArr2[0];
        long j2 = KeyboardMap.kValueMask;
        long j3 = j & KeyboardMap.kValueMask;
        long j4 = ((long) iArr2[1]) & KeyboardMap.kValueMask;
        long j5 = ((long) iArr2[2]) & KeyboardMap.kValueMask;
        long j6 = ((long) iArr2[3]) & KeyboardMap.kValueMask;
        long j7 = ((long) iArr2[4]) & KeyboardMap.kValueMask;
        long j8 = ((long) iArr2[5]) & KeyboardMap.kValueMask;
        long j9 = ((long) iArr2[6]) & KeyboardMap.kValueMask;
        long j10 = ((long) iArr2[7]) & KeyboardMap.kValueMask;
        long j11 = 0;
        int i = 0;
        while (i < 8) {
            long j12 = j10;
            long j13 = ((long) iArr[i]) & j2;
            int i2 = i + 0;
            long j14 = j8;
            long j15 = (j13 * j3) + (((long) iArr3[i2]) & j2) + 0;
            iArr3[i2] = (int) j15;
            int i3 = i + 1;
            long j16 = j4;
            long j17 = (j15 >>> 32) + (j13 * j4) + (((long) iArr3[i3]) & j2);
            iArr3[i3] = (int) j17;
            int i4 = i + 2;
            long j18 = (j17 >>> 32) + (j13 * j5) + (((long) iArr3[i4]) & j2);
            iArr3[i4] = (int) j18;
            int i5 = i + 3;
            long j19 = (j18 >>> 32) + (j13 * j6) + (((long) iArr3[i5]) & j2);
            iArr3[i5] = (int) j19;
            int i6 = i + 4;
            long j20 = (j19 >>> 32) + (j13 * j7) + (((long) iArr3[i6]) & j2);
            iArr3[i6] = (int) j20;
            int i7 = i + 5;
            long j21 = (j20 >>> 32) + (j13 * j14) + (((long) iArr3[i7]) & j2);
            iArr3[i7] = (int) j21;
            int i8 = i + 6;
            long j22 = (j21 >>> 32) + (j13 * j9) + (((long) iArr3[i8]) & j2);
            iArr3[i8] = (int) j22;
            int i9 = i + 7;
            long j23 = (j22 >>> 32) + (j13 * j12) + (((long) iArr3[i9]) & j2);
            iArr3[i9] = (int) j23;
            int i10 = i + 8;
            long j24 = (j23 >>> 32) + j11 + (((long) iArr3[i10]) & j2);
            iArr3[i10] = (int) j24;
            j11 = j24 >>> 32;
            i = i3;
            j10 = j12;
            j8 = j14;
            j4 = j16;
            j2 = KeyboardMap.kValueMask;
        }
        return (int) j11;
    }

    public static int e(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((((long) iArr[0]) & KeyboardMap.kValueMask) - (((long) iArr2[0]) & KeyboardMap.kValueMask)) + 0;
        iArr3[0] = (int) j;
        long j2 = (j >> 32) + ((((long) iArr[1]) & KeyboardMap.kValueMask) - (((long) iArr2[1]) & KeyboardMap.kValueMask));
        iArr3[1] = (int) j2;
        long j3 = (j2 >> 32) + ((((long) iArr[2]) & KeyboardMap.kValueMask) - (((long) iArr2[2]) & KeyboardMap.kValueMask));
        iArr3[2] = (int) j3;
        long j4 = (j3 >> 32) + ((((long) iArr[3]) & KeyboardMap.kValueMask) - (((long) iArr2[3]) & KeyboardMap.kValueMask));
        iArr3[3] = (int) j4;
        long j5 = (j4 >> 32) + ((((long) iArr[4]) & KeyboardMap.kValueMask) - (((long) iArr2[4]) & KeyboardMap.kValueMask));
        iArr3[4] = (int) j5;
        long j6 = (j5 >> 32) + ((((long) iArr[5]) & KeyboardMap.kValueMask) - (((long) iArr2[5]) & KeyboardMap.kValueMask));
        iArr3[5] = (int) j6;
        long j7 = (j6 >> 32) + ((((long) iArr[6]) & KeyboardMap.kValueMask) - (((long) iArr2[6]) & KeyboardMap.kValueMask));
        iArr3[6] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr[7]) & KeyboardMap.kValueMask) - (((long) iArr2[7]) & KeyboardMap.kValueMask));
        iArr3[7] = (int) j8;
        return (int) (j8 >> 32);
    }

    public static void a(int[] iArr, int i, int[] iArr2, int i2) {
        iArr2[i2 + 0] = iArr[i + 0];
        iArr2[i2 + 1] = iArr[i + 1];
        iArr2[i2 + 2] = iArr[i + 2];
        iArr2[i2 + 3] = iArr[i + 3];
        iArr2[i2 + 4] = iArr[i + 4];
        iArr2[i2 + 5] = iArr[i + 5];
        iArr2[i2 + 6] = iArr[i + 6];
        iArr2[i2 + 7] = iArr[i + 7];
    }

    public static boolean b(int[] iArr, int[] iArr2) {
        for (int i = 7; i >= 0; i--) {
            int i2 = iArr[i] ^ Integer.MIN_VALUE;
            int i3 = Integer.MIN_VALUE ^ iArr2[i];
            if (i2 < i3) {
                return false;
            }
            if (i2 > i3) {
                return true;
            }
        }
        return true;
    }

    public static boolean b(int[] iArr) {
        for (int i = 0; i < 8; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(int[] iArr, int[] iArr2) {
        for (int i = 7; i >= 0; i--) {
            if (iArr[i] != iArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static int[] a(BigInteger bigInteger) {
        if (bigInteger.signum() >= 0 && bigInteger.bitLength() <= 256) {
            int[] iArrA = a();
            int i = 0;
            while (bigInteger.signum() != 0) {
                iArrA[i] = bigInteger.intValue();
                bigInteger = bigInteger.shiftRight(32);
                i++;
            }
            return iArrA;
        }
        throw new IllegalArgumentException();
    }

    public static int d(int[] iArr, int[] iArr2) {
        long j = ((((long) iArr2[0]) & KeyboardMap.kValueMask) - (((long) iArr[0]) & KeyboardMap.kValueMask)) + 0;
        iArr2[0] = (int) j;
        long j2 = (j >> 32) + ((((long) iArr2[1]) & KeyboardMap.kValueMask) - (((long) iArr[1]) & KeyboardMap.kValueMask));
        iArr2[1] = (int) j2;
        long j3 = (j2 >> 32) + ((((long) iArr2[2]) & KeyboardMap.kValueMask) - (((long) iArr[2]) & KeyboardMap.kValueMask));
        iArr2[2] = (int) j3;
        long j4 = (j3 >> 32) + ((((long) iArr2[3]) & KeyboardMap.kValueMask) - (((long) iArr[3]) & KeyboardMap.kValueMask));
        iArr2[3] = (int) j4;
        long j5 = (j4 >> 32) + ((((long) iArr2[4]) & KeyboardMap.kValueMask) - (((long) iArr[4]) & KeyboardMap.kValueMask));
        iArr2[4] = (int) j5;
        long j6 = (j5 >> 32) + ((((long) iArr2[5]) & KeyboardMap.kValueMask) - (((long) iArr[5]) & KeyboardMap.kValueMask));
        iArr2[5] = (int) j6;
        long j7 = (j6 >> 32) + ((((long) iArr2[6]) & KeyboardMap.kValueMask) - (((long) iArr[6]) & KeyboardMap.kValueMask));
        iArr2[6] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr2[7]) & KeyboardMap.kValueMask) - (KeyboardMap.kValueMask & ((long) iArr[7])));
        iArr2[7] = (int) j8;
        return (int) (j8 >> 32);
    }

    public static int a(int[] iArr, int i) {
        int i2;
        if (i == 0) {
            i2 = iArr[0];
        } else {
            if ((i & 255) != i) {
                return 0;
            }
            i2 = iArr[i >>> 5] >>> (i & 31);
        }
        return i2 & 1;
    }

    public static boolean a(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 8; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void c(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & KeyboardMap.kValueMask;
        int i = 16;
        int i2 = 7;
        int i3 = 0;
        while (true) {
            int i4 = i2 - 1;
            long j2 = ((long) iArr[i2]) & KeyboardMap.kValueMask;
            long j3 = j2 * j2;
            int i5 = i - 1;
            iArr2[i5] = (i3 << 31) | ((int) (j3 >>> 33));
            i = i5 - 1;
            iArr2[i] = (int) (j3 >>> 1);
            int i6 = (int) j3;
            if (i4 <= 0) {
                long j4 = j * j;
                long j5 = (((long) (i6 << 31)) & KeyboardMap.kValueMask) | (j4 >>> 33);
                iArr2[0] = (int) j4;
                long j6 = ((long) iArr[1]) & KeyboardMap.kValueMask;
                long j7 = ((long) iArr2[2]) & KeyboardMap.kValueMask;
                long j8 = j5 + (j6 * j);
                int i7 = (int) j8;
                iArr2[1] = (i7 << 1) | (((int) (j4 >>> 32)) & 1);
                int i8 = i7 >>> 31;
                long j9 = j7 + (j8 >>> 32);
                long j10 = ((long) iArr[2]) & KeyboardMap.kValueMask;
                long j11 = ((long) iArr2[3]) & KeyboardMap.kValueMask;
                long j12 = ((long) iArr2[4]) & KeyboardMap.kValueMask;
                long j13 = j9 + (j10 * j);
                int i9 = (int) j13;
                iArr2[2] = (i9 << 1) | i8;
                long j14 = j11 + (j13 >>> 32) + (j10 * j6);
                long j15 = j12 + (j14 >>> 32);
                long j16 = j14 & KeyboardMap.kValueMask;
                long j17 = ((long) iArr[3]) & KeyboardMap.kValueMask;
                long j18 = (((long) iArr2[5]) & KeyboardMap.kValueMask) + (j15 >>> 32);
                long j19 = j15 & KeyboardMap.kValueMask;
                long j20 = (((long) iArr2[6]) & KeyboardMap.kValueMask) + (j18 >>> 32);
                long j21 = j18 & KeyboardMap.kValueMask;
                long j22 = j16 + (j17 * j);
                int i10 = (int) j22;
                iArr2[3] = (i10 << 1) | (i9 >>> 31);
                int i11 = i10 >>> 31;
                long j23 = j19 + (j22 >>> 32) + (j17 * j6);
                long j24 = j21 + (j23 >>> 32) + (j17 * j10);
                long j25 = j23 & KeyboardMap.kValueMask;
                long j26 = j20 + (j24 >>> 32);
                long j27 = j24 & KeyboardMap.kValueMask;
                long j28 = ((long) iArr[4]) & KeyboardMap.kValueMask;
                long j29 = (((long) iArr2[7]) & KeyboardMap.kValueMask) + (j26 >>> 32);
                long j30 = j26 & KeyboardMap.kValueMask;
                long j31 = (((long) iArr2[8]) & KeyboardMap.kValueMask) + (j29 >>> 32);
                long j32 = j29 & KeyboardMap.kValueMask;
                long j33 = j25 + (j28 * j);
                int i12 = (int) j33;
                iArr2[4] = (i12 << 1) | i11;
                long j34 = j27 + (j33 >>> 32) + (j28 * j6);
                long j35 = j30 + (j34 >>> 32) + (j28 * j10);
                long j36 = j34 & KeyboardMap.kValueMask;
                long j37 = j32 + (j35 >>> 32) + (j28 * j17);
                long j38 = j35 & KeyboardMap.kValueMask;
                long j39 = j31 + (j37 >>> 32);
                long j40 = j37 & KeyboardMap.kValueMask;
                long j41 = ((long) iArr[5]) & KeyboardMap.kValueMask;
                long j42 = (((long) iArr2[9]) & KeyboardMap.kValueMask) + (j39 >>> 32);
                long j43 = j39 & KeyboardMap.kValueMask;
                long j44 = (((long) iArr2[10]) & KeyboardMap.kValueMask) + (j42 >>> 32);
                long j45 = j42 & KeyboardMap.kValueMask;
                long j46 = j36 + (j41 * j);
                int i13 = (int) j46;
                iArr2[5] = (i13 << 1) | (i12 >>> 31);
                long j47 = j38 + (j46 >>> 32) + (j41 * j6);
                long j48 = j40 + (j47 >>> 32) + (j41 * j10);
                long j49 = j47 & KeyboardMap.kValueMask;
                long j50 = j43 + (j48 >>> 32) + (j41 * j17);
                long j51 = j48 & KeyboardMap.kValueMask;
                long j52 = j45 + (j50 >>> 32) + (j41 * j28);
                long j53 = j50 & KeyboardMap.kValueMask;
                long j54 = j44 + (j52 >>> 32);
                long j55 = j52 & KeyboardMap.kValueMask;
                long j56 = ((long) iArr[6]) & KeyboardMap.kValueMask;
                long j57 = (((long) iArr2[11]) & KeyboardMap.kValueMask) + (j54 >>> 32);
                long j58 = j54 & KeyboardMap.kValueMask;
                long j59 = (((long) iArr2[12]) & KeyboardMap.kValueMask) + (j57 >>> 32);
                long j60 = j57 & KeyboardMap.kValueMask;
                long j61 = j49 + (j56 * j);
                int i14 = (int) j61;
                iArr2[6] = (i14 << 1) | (i13 >>> 31);
                long j62 = j51 + (j61 >>> 32) + (j56 * j6);
                long j63 = j53 + (j62 >>> 32) + (j56 * j10);
                long j64 = j62 & KeyboardMap.kValueMask;
                long j65 = j55 + (j63 >>> 32) + (j56 * j17);
                long j66 = j63 & KeyboardMap.kValueMask;
                long j67 = j58 + (j65 >>> 32) + (j56 * j28);
                long j68 = j65 & KeyboardMap.kValueMask;
                long j69 = j60 + (j67 >>> 32) + (j56 * j41);
                long j70 = j67 & KeyboardMap.kValueMask;
                long j71 = j59 + (j69 >>> 32);
                long j72 = j69 & KeyboardMap.kValueMask;
                long j73 = ((long) iArr[7]) & KeyboardMap.kValueMask;
                long j74 = (((long) iArr2[13]) & KeyboardMap.kValueMask) + (j71 >>> 32);
                long j75 = j71 & KeyboardMap.kValueMask;
                long j76 = (((long) iArr2[14]) & KeyboardMap.kValueMask) + (j74 >>> 32);
                long j77 = KeyboardMap.kValueMask & j74;
                long j78 = j64 + (j * j73);
                int i15 = (int) j78;
                iArr2[7] = (i14 >>> 31) | (i15 << 1);
                int i16 = i15 >>> 31;
                long j79 = j66 + (j78 >>> 32) + (j73 * j6);
                long j80 = j68 + (j79 >>> 32) + (j73 * j10);
                long j81 = j70 + (j80 >>> 32) + (j73 * j17);
                long j82 = j72 + (j81 >>> 32) + (j73 * j28);
                long j83 = j75 + (j82 >>> 32) + (j73 * j41);
                long j84 = j77 + (j83 >>> 32) + (j73 * j56);
                long j85 = j76 + (j84 >>> 32);
                int i17 = (int) j79;
                iArr2[8] = i16 | (i17 << 1);
                int i18 = (int) j80;
                iArr2[9] = (i17 >>> 31) | (i18 << 1);
                int i19 = i18 >>> 31;
                int i20 = (int) j81;
                iArr2[10] = i19 | (i20 << 1);
                int i21 = (int) j82;
                iArr2[11] = (i20 >>> 31) | (i21 << 1);
                int i22 = (int) j83;
                iArr2[12] = (i21 >>> 31) | (i22 << 1);
                int i23 = i22 >>> 31;
                int i24 = (int) j84;
                iArr2[13] = i23 | (i24 << 1);
                int i25 = i24 >>> 31;
                int i26 = (int) j85;
                iArr2[14] = i25 | (i26 << 1);
                iArr2[15] = (i26 >>> 31) | ((iArr2[15] + ((int) (j85 >>> 32))) << 1);
                return;
            }
            i2 = i4;
            i3 = i6;
        }
    }

    public static void d(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        iArr[6] = 0;
        iArr[7] = 0;
    }

    public static BigInteger c(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i = 0; i < 8; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                e.a(i2, bArr, (7 - i) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }
}
