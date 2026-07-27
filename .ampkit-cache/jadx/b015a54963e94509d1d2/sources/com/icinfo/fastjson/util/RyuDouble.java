package com.icinfo.fastjson.util;

import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bykv.vk.component.ttvideo.player.C;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import defpackage.ku4;
import defpackage.xo4;
import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public final class RyuDouble {
    private static final int[][] POW5_INV_SPLIT;
    private static final int[][] POW5_SPLIT;

    static {
        int[] iArr = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_VIDEO_PROBESIZE, 4};
        Class cls = Integer.TYPE;
        POW5_SPLIT = (int[][]) Array.newInstance((Class<?>) cls, iArr);
        POW5_INV_SPLIT = (int[][]) Array.newInstance((Class<?>) cls, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_OPEN_TIMEOUT, 4);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigInteger.shiftLeft(31).subtract(bigInteger);
        BigInteger bigIntegerSubtract2 = bigInteger.shiftLeft(31).subtract(bigInteger);
        int i = 0;
        while (i < 326) {
            BigInteger bigIntegerPow = BigInteger.valueOf(5L).pow(i);
            int iBitLength = bigIntegerPow.bitLength();
            int i2 = i == 0 ? 1 : (int) ((((((long) i) * 23219280) + 10000000) - 1) / 10000000);
            if (i2 != iBitLength) {
                throw new IllegalStateException(iBitLength + " != " + i2);
            }
            if (i < POW5_SPLIT.length) {
                for (int i3 = 0; i3 < 4; i3++) {
                    POW5_SPLIT[i][i3] = bigIntegerPow.shiftRight(((3 - i3) * 31) + (iBitLength - 121)).and(bigIntegerSubtract).intValue();
                }
            }
            if (i < POW5_INV_SPLIT.length) {
                BigInteger bigInteger2 = BigInteger.ONE;
                BigInteger bigIntegerAdd = bigInteger2.shiftLeft(iBitLength + 121).divide(bigIntegerPow).add(bigInteger2);
                for (int i4 = 0; i4 < 4; i4++) {
                    if (i4 == 0) {
                        POW5_INV_SPLIT[i][i4] = bigIntegerAdd.shiftRight((3 - i4) * 31).intValue();
                    } else {
                        POW5_INV_SPLIT[i][i4] = bigIntegerAdd.shiftRight((3 - i4) * 31).and(bigIntegerSubtract2).intValue();
                    }
                }
            }
            i++;
        }
    }

    public static String toString(double d) {
        char[] cArr = new char[24];
        return new String(cArr, 0, toString(d, cArr, 0));
    }

    public static int toString(double d, char[] cArr, int i) {
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        int i3;
        long j2;
        long j3;
        long j4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        if (!Double.isNaN(d)) {
            if (d == Double.POSITIVE_INFINITY) {
                int i13 = i + 1;
                cArr[i] = 'I';
                int i14 = i13 + 1;
                cArr[i13] = 'n';
                int i15 = i14 + 1;
                cArr[i14] = 'f';
                int i16 = i15 + 1;
                cArr[i15] = 'i';
                int i17 = i16 + 1;
                cArr[i16] = 'n';
                int i18 = i17 + 1;
                cArr[i17] = 'i';
                int i19 = i18 + 1;
                cArr[i18] = 't';
                i8 = i19 + 1;
                cArr[i19] = 'y';
            } else if (d == Double.NEGATIVE_INFINITY) {
                int i20 = i + 1;
                cArr[i] = '-';
                int i21 = i20 + 1;
                cArr[i20] = 'I';
                int i22 = i21 + 1;
                cArr[i21] = 'n';
                int i23 = i22 + 1;
                cArr[i22] = 'f';
                int i24 = i23 + 1;
                cArr[i23] = 'i';
                int i25 = i24 + 1;
                cArr[i24] = 'n';
                int i26 = i25 + 1;
                cArr[i25] = 'i';
                int i27 = i26 + 1;
                cArr[i26] = 't';
                i12 = i27 + 1;
                cArr[i27] = 'y';
            } else {
                long jDoubleToLongBits = Double.doubleToLongBits(d);
                if (jDoubleToLongBits == 0) {
                    int i28 = i + 1;
                    cArr[i] = '0';
                    int i29 = i28 + 1;
                    cArr[i28] = '.';
                    i12 = i29 + 1;
                    cArr[i29] = '0';
                } else if (jDoubleToLongBits == Long.MIN_VALUE) {
                    int i30 = i + 1;
                    cArr[i] = '-';
                    int i31 = i30 + 1;
                    cArr[i30] = '0';
                    int i32 = i31 + 1;
                    cArr[i31] = '.';
                    i8 = i32 + 1;
                    cArr[i32] = '0';
                } else {
                    int i33 = (int) ((jDoubleToLongBits >>> 52) & 2047);
                    long j5 = jDoubleToLongBits & 4503599627370495L;
                    if (i33 == 0) {
                        i2 = -1074;
                    } else {
                        i2 = (i33 - 1023) - 52;
                        j5 |= 4503599627370496L;
                    }
                    boolean z6 = jDoubleToLongBits < 0;
                    boolean z7 = (j5 & 1) == 0;
                    long j6 = 4 * j5;
                    long j7 = j6 + 2;
                    int i34 = (j5 != 4503599627370496L || i33 <= 1) ? 1 : 0;
                    long j8 = (j6 - 1) - ((long) i34);
                    int i35 = i2 - 2;
                    if (i35 >= 0) {
                        int iMax = Math.max(0, ((int) ((((long) i35) * 3010299) / 10000000)) - 1);
                        int i36 = ((((-i35) + iMax) + (((iMax == 0 ? 1 : (int) ((((((long) iMax) * 23219280) + 10000000) - 1) / 10000000)) + 122) - 1)) - 93) - 21;
                        if (i36 >= 0) {
                            int[] iArr = POW5_INV_SPLIT[iMax];
                            long j9 = j6 >>> 31;
                            long j10 = j6 & 2147483647L;
                            int i37 = iArr[0];
                            z = z6;
                            int i38 = iArr[1];
                            int i39 = iArr[2];
                            int i40 = iArr[3];
                            z2 = z7;
                            long j11 = j7 >>> 31;
                            long j12 = j7 & 2147483647L;
                            j = ((((((((((((j10 * ((long) i40)) >>> 31) + (((long) i39) * j10)) + (j9 * ((long) i40))) >>> 31) + (((long) i38) * j10)) + (((long) i39) * j9)) >>> 31) + (((long) i37) * j10)) + (((long) i38) * j9)) >>> 21) + ((((long) i37) * j9) << 10)) >>> i36;
                            long j13 = ((((((((((((j12 * ((long) i40)) >>> 31) + (((long) i39) * j12)) + (j11 * ((long) i40))) >>> 31) + (((long) i38) * j12)) + (((long) i39) * j11)) >>> 31) + (((long) i37) * j12)) + (((long) i38) * j11)) >>> 21) + ((((long) i37) * j11) << 10)) >>> i36;
                            long j14 = j8 >>> 31;
                            long j15 = j8 & 2147483647L;
                            long j16 = ((((((((((((j15 * ((long) i40)) >>> 31) + (((long) i39) * j15)) + (j14 * ((long) i40))) >>> 31) + (((long) i38) * j15)) + (((long) i39) * j14)) >>> 31) + (((long) i37) * j15)) + (((long) i38) * j14)) >>> 21) + ((((long) i37) * j14) << 10)) >>> i36;
                            if (iMax <= 21) {
                                long j17 = j6 % 5;
                                if (j17 == 0) {
                                    if (j17 != 0) {
                                        i11 = 0;
                                    } else if (j6 % 25 != 0) {
                                        i11 = 1;
                                    } else if (j6 % 125 != 0) {
                                        i11 = 2;
                                    } else if (j6 % 625 != 0) {
                                        i11 = 3;
                                    } else {
                                        long j18 = j6 / 625;
                                        i11 = 4;
                                        for (long j19 = 0; j18 > j19 && j18 % 5 == j19; j19 = 0) {
                                            j18 /= 5;
                                            i11++;
                                        }
                                    }
                                    if (i11 >= iMax) {
                                        i3 = iMax;
                                        z4 = false;
                                        z5 = true;
                                        j2 = j16;
                                        j3 = j13;
                                    }
                                } else if (z2) {
                                    if (j8 % 5 != 0) {
                                        i10 = 0;
                                    } else if (j8 % 25 != 0) {
                                        i10 = 1;
                                    } else if (j8 % 125 != 0) {
                                        i10 = 2;
                                    } else if (j8 % 625 != 0) {
                                        i10 = 3;
                                    } else {
                                        long j20 = j8 / 625;
                                        i10 = 4;
                                        for (long j21 = 0; j20 > j21 && j20 % 5 == j21; j21 = 0) {
                                            j20 /= 5;
                                            i10++;
                                        }
                                    }
                                    if (i10 >= iMax) {
                                        i3 = iMax;
                                        z4 = true;
                                    }
                                    z5 = false;
                                    j2 = j16;
                                    j3 = j13;
                                } else {
                                    if (j7 % 5 != 0) {
                                        i9 = 0;
                                    } else if (j7 % 25 != 0) {
                                        i9 = 1;
                                    } else if (j7 % 125 != 0) {
                                        i9 = 2;
                                    } else if (j7 % 625 != 0) {
                                        i9 = 3;
                                    } else {
                                        long j22 = j7 / 625;
                                        i9 = 4;
                                        for (long j23 = 0; j22 > j23 && j22 % 5 == j23; j23 = 0) {
                                            j22 /= 5;
                                            i9++;
                                        }
                                    }
                                    if (i9 >= iMax) {
                                        z4 = false;
                                        z5 = false;
                                        i3 = iMax;
                                        j2 = j16;
                                        j3 = j13 - 1;
                                    }
                                }
                                i3 = iMax;
                                z4 = false;
                                z5 = false;
                                j2 = j16;
                                j3 = j13;
                            } else {
                                i3 = iMax;
                                z4 = false;
                                z5 = false;
                                j2 = j16;
                                j3 = j13;
                            }
                        } else {
                            throw new IllegalArgumentException(xo4.a("", i36));
                        }
                    } else {
                        z = z6;
                        z2 = z7;
                        int i41 = -i35;
                        int iMax2 = Math.max(0, ((int) ((((long) i41) * 6989700) / 10000000)) - 1);
                        int i42 = i41 - iMax2;
                        int i43 = ((iMax2 - ((i42 == 0 ? 1 : (int) ((((((long) i42) * 23219280) + 10000000) - 1) / 10000000)) - 121)) - 93) - 21;
                        if (i43 >= 0) {
                            int[] iArr2 = POW5_SPLIT[i42];
                            long j24 = j6 >>> 31;
                            long j25 = j6 & 2147483647L;
                            int i44 = iArr2[0];
                            int i45 = iArr2[1];
                            int i46 = i34;
                            int i47 = iArr2[2];
                            int i48 = iArr2[3];
                            long j26 = ((((((((((((j25 * ((long) i48)) >>> 31) + (((long) i47) * j25)) + (j24 * ((long) i48))) >>> 31) + (((long) i45) * j25)) + (((long) i47) * j24)) >>> 31) + (((long) i44) * j25)) + (((long) i45) * j24)) >>> 21) + ((((long) i44) * j24) << 10)) >>> i43;
                            long j27 = j7 >>> 31;
                            long j28 = j7 & 2147483647L;
                            long j29 = ((((((((((((j28 * ((long) i48)) >>> 31) + (((long) i47) * j28)) + (j27 * ((long) i48))) >>> 31) + (((long) i45) * j28)) + (((long) i47) * j27)) >>> 31) + (((long) i44) * j28)) + (((long) i45) * j27)) >>> 21) + ((((long) i44) * j27) << 10)) >>> i43;
                            long j30 = j8 >>> 31;
                            long j31 = j8 & 2147483647L;
                            long j32 = ((((((((((((j31 * ((long) i48)) >>> 31) + (((long) i47) * j31)) + (j30 * ((long) i48))) >>> 31) + (((long) i45) * j31)) + (((long) i47) * j30)) >>> 31) + (((long) i44) * j31)) + (((long) i45) * j30)) >>> 21) + ((((long) i44) * j30) << 10)) >>> i43;
                            int i49 = iMax2 + i35;
                            boolean z8 = true;
                            if (iMax2 <= 1) {
                                if (z2) {
                                    if (i46 != 1) {
                                    }
                                    z3 = true;
                                    z4 = z8;
                                    z5 = z3;
                                    j = j26;
                                    i3 = i49;
                                    j2 = j32;
                                    j3 = j29;
                                } else {
                                    long j33 = j29 - 1;
                                    j = j26;
                                    z5 = true;
                                    i3 = i49;
                                    j2 = j32;
                                    j3 = j33;
                                    z4 = false;
                                }
                            } else if (iMax2 >= 63 || (j6 & ((1 << (iMax2 - 1)) - 1)) != 0) {
                                z8 = false;
                                z3 = false;
                                z4 = z8;
                                z5 = z3;
                                j = j26;
                                i3 = i49;
                                j2 = j32;
                                j3 = j29;
                            }
                            z8 = false;
                            z3 = true;
                            z4 = z8;
                            z5 = z3;
                            j = j26;
                            i3 = i49;
                            j2 = j32;
                            j3 = j29;
                        } else {
                            throw new IllegalArgumentException(xo4.a("", i43));
                        }
                    }
                    int i50 = j3 >= 1000000000000000000L ? 19 : j3 >= 100000000000000000L ? 18 : j3 >= 10000000000000000L ? 17 : j3 >= 1000000000000000L ? 16 : j3 >= 100000000000000L ? 15 : j3 >= 10000000000000L ? 14 : j3 >= 1000000000000L ? 13 : j3 >= 100000000000L ? 12 : j3 >= 10000000000L ? 11 : j3 >= C.NANOS_PER_SECOND ? 10 : j3 >= 100000000 ? 9 : j3 >= 10000000 ? 8 : j3 >= C.MICROS_PER_SECOND ? 7 : j3 >= 100000 ? 6 : j3 >= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT ? 5 : j3 >= 1000 ? 4 : j3 >= 100 ? 3 : j3 >= 10 ? 2 : 1;
                    int i51 = (i3 + i50) - 1;
                    boolean z9 = i51 < -3 || i51 >= 7;
                    if (z4 || z5) {
                        boolean z10 = z4;
                        boolean z11 = z5;
                        int i52 = 0;
                        int i53 = 0;
                        while (true) {
                            long j34 = j3 / 10;
                            long j35 = j2 / 10;
                            if (j34 <= j35 || (j3 < 100 && z9)) {
                                break;
                            }
                            z10 &= j2 % 10 == 0;
                            z11 &= i52 == 0;
                            i52 = (int) (j % 10);
                            j /= 10;
                            i53++;
                            j3 = j34;
                            j2 = j35;
                        }
                        if (z10 && z2) {
                            for (long j36 = 100; j2 % 10 == 0 && (j3 >= j36 || !z9); j36 = 100) {
                                z11 &= i52 == 0;
                                i52 = (int) (j % 10);
                                j3 /= 10;
                                j /= 10;
                                j2 /= 10;
                                i53++;
                            }
                        }
                        j4 = j + ((long) (((j != j2 || (z10 && z2)) && ((!z11 || i52 != 5 || ((j % 2) > 0L ? 1 : ((j % 2) == 0L ? 0 : -1)) != 0) ? i52 : 4) < 5) ? 0 : 1));
                        i4 = i53;
                    } else {
                        i4 = 0;
                        int i54 = 0;
                        while (true) {
                            long j37 = j3 / 10;
                            long j38 = j2 / 10;
                            if (j37 <= j38 || (j3 < 100 && z9)) {
                                break;
                            }
                            i54 = (int) (j % 10);
                            j /= 10;
                            i4++;
                            j3 = j37;
                            j2 = j38;
                        }
                        j4 = j + ((long) ((j == j2 || i54 >= 5) ? 1 : 0));
                    }
                    int i55 = i50 - i4;
                    if (z) {
                        i5 = i + 1;
                        cArr[i] = '-';
                    } else {
                        i5 = i;
                    }
                    if (!z9) {
                        char c2 = '0';
                        if (i51 < 0) {
                            int i56 = i5 + 1;
                            cArr[i5] = '0';
                            int i57 = i56 + 1;
                            cArr[i56] = '.';
                            int i58 = -1;
                            while (i58 > i51) {
                                cArr[i57] = c2;
                                i58--;
                                i57++;
                                c2 = '0';
                            }
                            i6 = i57;
                            for (int i59 = 0; i59 < i55; i59++) {
                                cArr[ku4.a(i57, i55, i59, 1)] = (char) ((j4 % 10) + 48);
                                j4 /= 10;
                                i6++;
                            }
                        } else {
                            int i60 = i51 + 1;
                            if (i60 >= i55) {
                                for (int i61 = 0; i61 < i55; i61++) {
                                    cArr[ku4.a(i5, i55, i61, 1)] = (char) ((j4 % 10) + 48);
                                    j4 /= 10;
                                }
                                int i62 = i5 + i55;
                                while (i55 < i60) {
                                    cArr[i62] = '0';
                                    i55++;
                                    i62++;
                                }
                                int i63 = i62 + 1;
                                cArr[i62] = '.';
                                cArr[i63] = '0';
                                i6 = i63 + 1;
                            } else {
                                int i64 = i5 + 1;
                                for (int i65 = 0; i65 < i55; i65++) {
                                    if ((i55 - i65) - 1 == i51) {
                                        cArr[ku4.a(i64, i55, i65, 1)] = '.';
                                        i64--;
                                    }
                                    cArr[ku4.a(i64, i55, i65, 1)] = (char) ((j4 % 10) + 48);
                                    j4 /= 10;
                                }
                                i6 = i55 + 1 + i5;
                            }
                        }
                        return i6 - i;
                    }
                    for (int i66 = 0; i66 < i55 - 1; i66++) {
                        int i67 = (int) (j4 % 10);
                        j4 /= 10;
                        cArr[(i5 + i55) - i66] = (char) (i67 + 48);
                    }
                    cArr[i5] = (char) ((j4 % 10) + 48);
                    cArr[i5 + 1] = '.';
                    int i68 = i55 + 1 + i5;
                    if (i55 == 1) {
                        cArr[i68] = '0';
                        i68++;
                    }
                    int i69 = i68 + 1;
                    cArr[i68] = 'E';
                    if (i51 < 0) {
                        cArr[i69] = '-';
                        i51 = -i51;
                        i69++;
                    }
                    if (i51 >= 100) {
                        int i70 = i69 + 1;
                        i7 = 48;
                        cArr[i69] = (char) ((i51 / 100) + 48);
                        i51 %= 100;
                        i69 = i70 + 1;
                        cArr[i70] = (char) ((i51 / 10) + 48);
                    } else {
                        i7 = 48;
                        if (i51 >= 10) {
                            cArr[i69] = (char) ((i51 / 10) + 48);
                            i69++;
                        }
                    }
                    i8 = i69 + 1;
                    cArr[i69] = (char) ((i51 % 10) + i7);
                }
            }
            return i8 - i;
        }
        int i71 = i + 1;
        cArr[i] = 'N';
        int i72 = i71 + 1;
        cArr[i71] = 'a';
        i12 = i72 + 1;
        cArr[i72] = 'N';
        return i12 - i;
    }
}
