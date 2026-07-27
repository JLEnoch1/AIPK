package com.icinfo.fastjson.util;

import com.tencent.mm.opensdk.constants.Build;
import defpackage.ku4;

/* JADX INFO: loaded from: classes4.dex */
public final class RyuFloat {
    private static final int[][] POW5_SPLIT = {new int[]{536870912, 0}, new int[]{Build.SUPPORT_SEND_MUSIC_VIDEO_MESSAGE, 0}, new int[]{838860800, 0}, new int[]{1048576000, 0}, new int[]{655360000, 0}, new int[]{819200000, 0}, new int[]{1024000000, 0}, new int[]{640000000, 0}, new int[]{800000000, 0}, new int[]{1000000000, 0}, new int[]{625000000, 0}, new int[]{781250000, 0}, new int[]{976562500, 0}, new int[]{610351562, 1073741824}, new int[]{762939453, 268435456}, new int[]{953674316, 872415232}, new int[]{596046447, 1619001344}, new int[]{745058059, 1486880768}, new int[]{931322574, 1321730048}, new int[]{582076609, 289210368}, new int[]{727595761, 898383872}, new int[]{909494701, 1659850752}, new int[]{568434188, 1305842176}, new int[]{710542735, 1632302720}, new int[]{888178419, 1503507488}, new int[]{555111512, 671256724}, new int[]{693889390, 839070905}, new int[]{867361737, 2122580455}, new int[]{542101086, 521306416}, new int[]{677626357, 1725374844}, new int[]{847032947, 546105819}, new int[]{1058791184, 145761362}, new int[]{661744490, 91100851}, new int[]{827180612, 1187617888}, new int[]{1033975765, 1484522360}, new int[]{646234853, 1196261931}, new int[]{807793566, 2032198326}, new int[]{1009741958, 1466506084}, new int[]{631088724, 379695390}, new int[]{788860905, 474619238}, new int[]{986076131, 1130144959}, new int[]{616297582, 437905143}, new int[]{770371977, 1621123253}, new int[]{962964972, 415791331}, new int[]{601853107, 1333611405}, new int[]{752316384, 1130143345}, new int[]{940395480, 1412679181}};
    private static final int[][] POW5_INV_SPLIT = {new int[]{268435456, 1}, new int[]{214748364, 1717986919}, new int[]{171798691, 1803886265}, new int[]{137438953, 1013612282}, new int[]{219902325, 1192282922}, new int[]{175921860, 953826338}, new int[]{140737488, 763061070}, new int[]{225179981, 791400982}, new int[]{180143985, 203624056}, new int[]{144115188, 162899245}, new int[]{230584300, 1978625710}, new int[]{184467440, 1582900568}, new int[]{147573952, 1266320455}, new int[]{236118324, 308125809}, new int[]{188894659, 675997377}, new int[]{151115727, 970294631}, new int[]{241785163, 1981968139}, new int[]{193428131, 297084323}, new int[]{154742504, 1955654377}, new int[]{247588007, 1840556814}, new int[]{198070406, 613451992}, new int[]{158456325, 61264864}, new int[]{253530120, 98023782}, new int[]{202824096, 78419026}, new int[]{162259276, 1780722139}, new int[]{259614842, 1990161963}, new int[]{207691874, 733136111}, new int[]{166153499, 1016005619}, new int[]{265845599, 337118801}, new int[]{212676479, 699191770}, new int[]{170141183, 988850146}};

    public static String toString(float f) {
        char[] cArr = new char[15];
        return new String(cArr, 0, toString(f, cArr, 0));
    }

    public static int toString(float f, char[] cArr, int i) {
        int i2;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        if (Float.isNaN(f)) {
            int i12 = i + 1;
            cArr[i] = 'N';
            int i13 = i12 + 1;
            cArr[i12] = 'a';
            i11 = i13 + 1;
            cArr[i13] = 'N';
        } else {
            if (f == Float.POSITIVE_INFINITY) {
                int i14 = i + 1;
                cArr[i] = 'I';
                int i15 = i14 + 1;
                cArr[i14] = 'n';
                int i16 = i15 + 1;
                cArr[i15] = 'f';
                int i17 = i16 + 1;
                cArr[i16] = 'i';
                int i18 = i17 + 1;
                cArr[i17] = 'n';
                int i19 = i18 + 1;
                cArr[i18] = 'i';
                int i20 = i19 + 1;
                cArr[i19] = 't';
                cArr[i20] = 'y';
                return (i20 + 1) - i;
            }
            if (f == Float.NEGATIVE_INFINITY) {
                int i21 = i + 1;
                cArr[i] = '-';
                int i22 = i21 + 1;
                cArr[i21] = 'I';
                int i23 = i22 + 1;
                cArr[i22] = 'n';
                int i24 = i23 + 1;
                cArr[i23] = 'f';
                int i25 = i24 + 1;
                cArr[i24] = 'i';
                int i26 = i25 + 1;
                cArr[i25] = 'n';
                int i27 = i26 + 1;
                cArr[i26] = 'i';
                int i28 = i27 + 1;
                cArr[i27] = 't';
                i11 = i28 + 1;
                cArr[i28] = 'y';
            } else {
                int iFloatToIntBits = Float.floatToIntBits(f);
                if (iFloatToIntBits != 0) {
                    if (iFloatToIntBits == Integer.MIN_VALUE) {
                        int i29 = i + 1;
                        cArr[i] = '-';
                        int i30 = i29 + 1;
                        cArr[i29] = '0';
                        int i31 = i30 + 1;
                        cArr[i30] = '.';
                        cArr[i31] = '0';
                        return (i31 + 1) - i;
                    }
                    int i32 = (iFloatToIntBits >> 23) & 255;
                    int i33 = 8388607 & iFloatToIntBits;
                    if (i32 == 0) {
                        i2 = -149;
                    } else {
                        i2 = (i32 - 127) - 23;
                        i33 |= 8388608;
                    }
                    boolean z5 = iFloatToIntBits < 0;
                    boolean z6 = (i33 & 1) == 0;
                    int i34 = i33 * 4;
                    int i35 = i34 + 2;
                    int i36 = i34 - ((((long) i33) != 8388608 || i32 <= 1) ? 2 : 1);
                    int i37 = i2 - 2;
                    if (i37 >= 0) {
                        i5 = (int) ((((long) i37) * 3010299) / 10000000);
                        int i38 = i5 == 0 ? 1 : (int) ((((((long) i5) * 23219280) + 10000000) - 1) / 10000000);
                        int i39 = (-i37) + i5;
                        int[][] iArr = POW5_INV_SPLIT;
                        int[] iArr2 = iArr[i5];
                        long j = iArr2[0];
                        long j2 = iArr2[1];
                        long j3 = i34;
                        int i40 = (((i38 + 59) - 1) + i39) - 31;
                        z = z6;
                        int i41 = i34;
                        i7 = (int) (((j3 * j) + ((j3 * j2) >> 31)) >> i40);
                        long j4 = i35;
                        i4 = (int) (((j4 * j) + ((j4 * j2) >> 31)) >> i40);
                        long j5 = i36;
                        i6 = (int) (((j * j5) + ((j5 * j2) >> 31)) >> i40);
                        if (i5 == 0 || (i4 - 1) / 10 > i6 / 10) {
                            i3 = 0;
                        } else {
                            int i42 = i5 - 1;
                            int i43 = (i39 - 1) + (((i42 == 0 ? 1 : (int) ((((((long) i42) * 23219280) + 10000000) - 1) / 10000000)) + 59) - 1);
                            int[] iArr3 = iArr[i42];
                            i3 = (int) ((((((long) iArr3[0]) * j3) + ((((long) iArr3[1]) * j3) >> 31)) >> (i43 - 31)) % 10);
                        }
                        int i44 = 0;
                        while (i35 > 0 && i35 % 5 == 0) {
                            i35 /= 5;
                            i44++;
                        }
                        int i45 = 0;
                        while (i41 > 0 && i41 % 5 == 0) {
                            i41 /= 5;
                            i45++;
                        }
                        int i46 = 0;
                        while (i36 > 0 && i36 % 5 == 0) {
                            i36 /= 5;
                            i46++;
                        }
                        z4 = i44 >= i5;
                        z2 = i45 >= i5;
                        z3 = i46 >= i5;
                    } else {
                        z = z6;
                        int i47 = -i37;
                        int i48 = (int) ((((long) i47) * 6989700) / 10000000);
                        int i49 = i47 - i48;
                        int[][] iArr4 = POW5_SPLIT;
                        int[] iArr5 = iArr4[i49];
                        long j6 = iArr5[0];
                        long j7 = iArr5[1];
                        int i50 = (i48 - ((i49 == 0 ? 1 : (int) ((((((long) i49) * 23219280) + 10000000) - 1) / 10000000)) - 61)) - 31;
                        long j8 = i34;
                        int i51 = (int) (((j8 * j6) + ((j8 * j7) >> 31)) >> i50);
                        long j9 = i35;
                        int i52 = (int) (((j9 * j6) + ((j9 * j7) >> 31)) >> i50);
                        long j10 = i36;
                        int i53 = (int) (((j6 * j10) + ((j10 * j7) >> 31)) >> i50);
                        if (i48 == 0 || (i52 - 1) / 10 > i53 / 10) {
                            i3 = 0;
                        } else {
                            int i54 = i49 + 1;
                            int i55 = i48 - 1;
                            int i56 = i54 == 0 ? 1 : (int) ((((((long) i54) * 23219280) + 10000000) - 1) / 10000000);
                            int[] iArr6 = iArr4[i54];
                            i3 = (int) ((((((long) iArr6[0]) * j8) + ((((long) iArr6[1]) * j8) >> 31)) >> ((i55 - (i56 - 61)) - 31)) % 10);
                        }
                        int i57 = i37 + i48;
                        boolean z7 = 1 >= i48;
                        z2 = i48 < 23 && (((1 << (i48 + (-1))) - 1) & i34) == 0;
                        z3 = (i36 % 2 == 1 ? 0 : 1) >= i48;
                        i4 = i52;
                        i5 = i57;
                        i6 = i53;
                        z4 = z7;
                        i7 = i51;
                    }
                    int i58 = 1000000000;
                    int i59 = 10;
                    while (i59 > 0 && i4 < i58) {
                        i58 /= 10;
                        i59--;
                    }
                    int i60 = (i5 + i59) - 1;
                    boolean z8 = i60 < -3 || i60 >= 7;
                    if (z4 && !z) {
                        i4--;
                    }
                    int i61 = 0;
                    while (true) {
                        int i62 = i4 / 10;
                        int i63 = i6 / 10;
                        if (i62 <= i63 || (i4 < 100 && z8)) {
                            break;
                        }
                        z3 &= i6 % 10 == 0;
                        i3 = i7 % 10;
                        i7 /= 10;
                        i61++;
                        i4 = i62;
                        i6 = i63;
                    }
                    if (z3 && z) {
                        while (i6 % 10 == 0 && (i4 >= 100 || !z8)) {
                            i4 /= 10;
                            i3 = i7 % 10;
                            i7 /= 10;
                            i6 /= 10;
                            i61++;
                        }
                    }
                    int i64 = i7;
                    if (z2 && i3 == 5 && i64 % 2 == 0) {
                        i3 = 4;
                    }
                    int i65 = i64 + (((i64 != i6 || (z3 && z)) && i3 < 5) ? 0 : 1);
                    int i66 = i59 - i61;
                    if (z5) {
                        i8 = i + 1;
                        cArr[i] = '-';
                    } else {
                        i8 = i;
                    }
                    if (z8) {
                        int i67 = i65;
                        for (int i68 = 0; i68 < i66 - 1; i68++) {
                            int i69 = i67 % 10;
                            i67 /= 10;
                            cArr[(i8 + i66) - i68] = (char) (i69 + 48);
                        }
                        cArr[i8] = (char) ((i67 % 10) + 48);
                        cArr[i8 + 1] = '.';
                        int i70 = i66 + 1 + i8;
                        if (i66 == 1) {
                            cArr[i70] = '0';
                            i70++;
                        }
                        int i71 = i70 + 1;
                        cArr[i70] = 'E';
                        if (i60 < 0) {
                            cArr[i71] = '-';
                            i60 = -i60;
                            i71++;
                        }
                        if (i60 >= 10) {
                            i10 = 48;
                            cArr[i71] = (char) ((i60 / 10) + 48);
                            i71++;
                        } else {
                            i10 = 48;
                        }
                        i9 = i71 + 1;
                        cArr[i71] = (char) ((i60 % 10) + i10);
                    } else {
                        int i72 = 48;
                        if (i60 < 0) {
                            int i73 = i8 + 1;
                            cArr[i8] = '0';
                            int i74 = i73 + 1;
                            cArr[i73] = '.';
                            int i75 = -1;
                            while (i75 > i60) {
                                cArr[i74] = '0';
                                i75--;
                                i74++;
                            }
                            i9 = i74;
                            int i76 = i65;
                            int i77 = 0;
                            while (i77 < i66) {
                                cArr[ku4.a(i74, i66, i77, 1)] = (char) ((i76 % 10) + i72);
                                i76 /= 10;
                                i9++;
                                i77++;
                                i72 = 48;
                            }
                        } else {
                            int i78 = i60 + 1;
                            if (i78 >= i66) {
                                int i79 = i65;
                                for (int i80 = 0; i80 < i66; i80++) {
                                    cArr[ku4.a(i8, i66, i80, 1)] = (char) ((i79 % 10) + 48);
                                    i79 /= 10;
                                }
                                int i81 = i8 + i66;
                                while (i66 < i78) {
                                    cArr[i81] = '0';
                                    i66++;
                                    i81++;
                                }
                                int i82 = i81 + 1;
                                cArr[i81] = '.';
                                cArr[i82] = '0';
                                i9 = i82 + 1;
                            } else {
                                int i83 = i8 + 1;
                                int i84 = i65;
                                for (int i85 = 0; i85 < i66; i85++) {
                                    if ((i66 - i85) - 1 == i60) {
                                        cArr[ku4.a(i83, i66, i85, 1)] = '.';
                                        i83--;
                                    }
                                    cArr[ku4.a(i83, i66, i85, 1)] = (char) ((i84 % 10) + 48);
                                    i84 /= 10;
                                }
                                i9 = i66 + 1 + i8;
                            }
                        }
                    }
                    return i9 - i;
                }
                int i86 = i + 1;
                cArr[i] = '0';
                int i87 = i86 + 1;
                cArr[i86] = '.';
                i11 = i87 + 1;
                cArr[i87] = '0';
            }
        }
        return i11 - i;
    }
}
