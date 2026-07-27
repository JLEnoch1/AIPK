package com.bouncycastle.math.ec.rfc7748;

import com.bouncycastle.math.ec.custom.sec.a;
import com.bouncycastle.math.ec.custom.sec.b;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class X448Field {
    private static final int M28 = 268435455;
    public static final int SIZE = 16;

    private X448Field() {
    }

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i = 0; i < 16; i++) {
            iArr3[i] = iArr[i] + iArr2[i];
        }
    }

    public static void carry(int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int i13 = iArr[12];
        int i14 = iArr[13];
        int i15 = i3 + (i2 >>> 28);
        int i16 = i7 + (i6 >>> 28);
        int i17 = i11 + (i10 >>> 28);
        int i18 = iArr[14] + (i14 >>> 28);
        int i19 = i4 + (i15 >>> 28);
        int i20 = i8 + (i16 >>> 28);
        int i21 = i12 + (i17 >>> 28);
        int i22 = iArr[15] + (i18 >>> 28);
        int i23 = i22 >>> 28;
        int i24 = i + i23;
        int i25 = i5 + (i19 >>> 28);
        int i26 = i9 + i23 + (i20 >>> 28);
        int i27 = i13 + (i21 >>> 28);
        iArr[0] = i24 & 268435455;
        iArr[1] = (i2 & 268435455) + (i24 >>> 28);
        iArr[2] = i15 & 268435455;
        iArr[3] = i19 & 268435455;
        iArr[4] = i25 & 268435455;
        iArr[5] = (i6 & 268435455) + (i25 >>> 28);
        iArr[6] = i16 & 268435455;
        iArr[7] = i20 & 268435455;
        iArr[8] = i26 & 268435455;
        iArr[9] = (i10 & 268435455) + (i26 >>> 28);
        iArr[10] = i17 & 268435455;
        iArr[11] = i21 & 268435455;
        iArr[12] = i27 & 268435455;
        iArr[13] = (i14 & 268435455) + (i27 >>> 28);
        iArr[14] = i18 & 268435455;
        iArr[15] = i22 & 268435455;
    }

    public static void copy(int[] iArr, int i, int[] iArr2, int i2) {
        for (int i3 = 0; i3 < 16; i3++) {
            iArr2[i2 + i3] = iArr[i + i3];
        }
    }

    public static int[] create() {
        return new int[16];
    }

    public static void cswap(int i, int[] iArr, int[] iArr2) {
        int i2 = 0 - i;
        for (int i3 = 0; i3 < 16; i3++) {
            int i4 = iArr[i3];
            int i5 = iArr2[i3];
            int i6 = (i4 ^ i5) & i2;
            iArr[i3] = i4 ^ i6;
            iArr2[i3] = i5 ^ i6;
        }
    }

    public static void decode(byte[] bArr, int i, int[] iArr) {
        decode56(bArr, i, iArr, 0);
        decode56(bArr, i + 7, iArr, 2);
        decode56(bArr, i + 14, iArr, 4);
        decode56(bArr, i + 21, iArr, 6);
        decode56(bArr, i + 28, iArr, 8);
        decode56(bArr, i + 35, iArr, 10);
        decode56(bArr, i + 42, iArr, 12);
        decode56(bArr, i + 49, iArr, 14);
    }

    private static int decode24(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = i + 1;
        return ((bArr[i3 + 1] & 255) << 16) | i2 | ((bArr[i3] & 255) << 8);
    }

    private static int decode32(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = i + 1;
        int i4 = i2 | ((bArr[i3] & 255) << 8);
        int i5 = i3 + 1;
        return (bArr[i5 + 1] << 24) | i4 | ((bArr[i5] & 255) << 16);
    }

    private static void decode56(byte[] bArr, int i, int[] iArr, int i2) {
        int iDecode32 = decode32(bArr, i);
        int iDecode24 = decode24(bArr, i + 4);
        iArr[i2] = 268435455 & iDecode32;
        iArr[i2 + 1] = (iDecode24 << 4) | (iDecode32 >>> 28);
    }

    public static void encode(int[] iArr, byte[] bArr, int i) {
        encode56(iArr, 0, bArr, i);
        encode56(iArr, 2, bArr, i + 7);
        encode56(iArr, 4, bArr, i + 14);
        encode56(iArr, 6, bArr, i + 21);
        encode56(iArr, 8, bArr, i + 28);
        encode56(iArr, 10, bArr, i + 35);
        encode56(iArr, 12, bArr, i + 42);
        encode56(iArr, 14, bArr, i + 49);
    }

    private static void encode24(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        bArr[i3 + 1] = (byte) (i >>> 16);
    }

    private static void encode32(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        int i3 = i2 + 1;
        bArr[i3] = (byte) (i >>> 8);
        int i4 = i3 + 1;
        bArr[i4] = (byte) (i >>> 16);
        bArr[i4 + 1] = (byte) (i >>> 24);
    }

    private static void encode56(int[] iArr, int i, byte[] bArr, int i2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        encode32((i4 << 28) | i3, bArr, i2);
        encode24(i4 >>> 4, bArr, i2 + 4);
    }

    public static void inv(int[] iArr, int[] iArr2) {
        int[] iArrCreate = create();
        sqr(iArr, iArrCreate);
        mul(iArr, iArrCreate, iArrCreate);
        int[] iArrCreate2 = create();
        sqr(iArrCreate, iArrCreate2);
        mul(iArr, iArrCreate2, iArrCreate2);
        int[] iArrCreate3 = create();
        sqr(iArrCreate2, 3, iArrCreate3);
        mul(iArrCreate2, iArrCreate3, iArrCreate3);
        int[] iArrCreate4 = create();
        sqr(iArrCreate3, 3, iArrCreate4);
        mul(iArrCreate2, iArrCreate4, iArrCreate4);
        int[] iArrCreate5 = create();
        sqr(iArrCreate4, 9, iArrCreate5);
        mul(iArrCreate4, iArrCreate5, iArrCreate5);
        int[] iArrCreate6 = create();
        sqr(iArrCreate5, iArrCreate6);
        mul(iArr, iArrCreate6, iArrCreate6);
        int[] iArrCreate7 = create();
        sqr(iArrCreate6, 18, iArrCreate7);
        mul(iArrCreate5, iArrCreate7, iArrCreate7);
        int[] iArrCreate8 = create();
        sqr(iArrCreate7, 37, iArrCreate8);
        mul(iArrCreate7, iArrCreate8, iArrCreate8);
        int[] iArrCreate9 = create();
        sqr(iArrCreate8, 37, iArrCreate9);
        mul(iArrCreate7, iArrCreate9, iArrCreate9);
        int[] iArrCreate10 = create();
        sqr(iArrCreate9, 111, iArrCreate10);
        mul(iArrCreate9, iArrCreate10, iArrCreate10);
        int[] iArrCreate11 = create();
        sqr(iArrCreate10, iArrCreate11);
        mul(iArr, iArrCreate11, iArrCreate11);
        int[] iArrCreate12 = create();
        sqr(iArrCreate11, MediaPlayer.MEDIA_PLAYER_OPTION_OUTPUT_LOG, iArrCreate12);
        mul(iArrCreate12, iArrCreate10, iArrCreate12);
        sqr(iArrCreate12, 2, iArrCreate12);
        mul(iArrCreate12, iArr, iArr2);
    }

    public static void mul(int[] iArr, int i, int[] iArr2) {
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        int i10 = iArr[8];
        int i11 = iArr[9];
        int i12 = iArr[10];
        int i13 = iArr[11];
        int i14 = iArr[12];
        int i15 = iArr[13];
        int i16 = iArr[14];
        int i17 = iArr[15];
        long j = i3;
        long j2 = i;
        long j3 = j * j2;
        int i18 = ((int) j3) & 268435455;
        long j4 = ((long) i7) * j2;
        int i19 = ((int) j4) & 268435455;
        long j5 = ((long) i11) * j2;
        long j6 = ((long) i15) * j2;
        long j7 = (((long) i4) * j2) + (j3 >>> 28);
        iArr2[2] = ((int) j7) & 268435455;
        long j8 = (((long) i8) * j2) + (j4 >>> 28);
        iArr2[6] = ((int) j8) & 268435455;
        long j9 = (((long) i12) * j2) + (j5 >>> 28);
        iArr2[10] = ((int) j9) & 268435455;
        long j10 = (((long) i16) * j2) + (j6 >>> 28);
        iArr2[14] = ((int) j10) & 268435455;
        long j11 = (((long) i5) * j2) + (j7 >>> 28);
        iArr2[3] = ((int) j11) & 268435455;
        long j12 = j11 >>> 28;
        long j13 = (((long) i9) * j2) + (j8 >>> 28);
        iArr2[7] = ((int) j13) & 268435455;
        long j14 = (((long) i13) * j2) + (j9 >>> 28);
        iArr2[11] = ((int) j14) & 268435455;
        long j15 = j14 >>> 28;
        long j16 = (((long) i17) * j2) + (j10 >>> 28);
        iArr2[15] = ((int) j16) & 268435455;
        long j17 = j16 >>> 28;
        long j18 = (((long) i6) * j2) + j12;
        iArr2[4] = ((int) j18) & 268435455;
        long j19 = j18 >>> 28;
        long j20 = (((long) i10) * j2) + (j13 >>> 28) + j17;
        iArr2[8] = ((int) j20) & 268435455;
        long j21 = j20 >>> 28;
        long j22 = (((long) i14) * j2) + j15;
        iArr2[12] = ((int) j22) & 268435455;
        long j23 = j22 >>> 28;
        long j24 = (((long) i2) * j2) + j17;
        iArr2[0] = ((int) j24) & 268435455;
        iArr2[1] = i18 + ((int) (j24 >>> 28));
        iArr2[5] = i19 + ((int) j19);
        iArr2[9] = (((int) j5) & 268435455) + ((int) j21);
        iArr2[13] = (((int) j6) & 268435455) + ((int) j23);
    }

    public static void normalize(int[] iArr) {
        reduce(iArr, 1);
        reduce(iArr, -1);
    }

    private static void reduce(int[] iArr, int i) {
        int i2 = iArr[15];
        int i3 = i2 & 268435455;
        int i4 = (i2 >> 28) + i;
        iArr[8] = iArr[8] + i4;
        for (int i5 = 0; i5 < 15; i5++) {
            int i6 = i4 + iArr[i5];
            iArr[i5] = i6 & 268435455;
            i4 = i6 >> 28;
        }
        iArr[15] = i3 + i4;
    }

    public static void sqr(int[] iArr, int[] iArr2) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int i13 = iArr[12];
        int i14 = iArr[13];
        int i15 = iArr[14];
        int i16 = iArr[15];
        int i17 = i * 2;
        int i18 = i2 * 2;
        int i19 = i3 * 2;
        int i20 = i4 * 2;
        int i21 = i5 * 2;
        int i22 = i6 * 2;
        int i23 = i7 * 2;
        int i24 = i9 * 2;
        int i25 = i10 * 2;
        int i26 = i11 * 2;
        int i27 = i12 * 2;
        int i28 = i13 * 2;
        int i29 = i14 * 2;
        int i30 = i15 * 2;
        int i31 = i + i9;
        int i32 = i2 + i10;
        int i33 = i3 + i11;
        int i34 = i4 + i12;
        int i35 = i5 + i13;
        int i36 = i6 + i14;
        int i37 = i7 + i15;
        int i38 = i8 + i16;
        int i39 = i31 * 2;
        int i40 = i32 * 2;
        int i41 = i33 * 2;
        int i42 = i34 * 2;
        int i43 = i35 * 2;
        int i44 = i36 * 2;
        long j = i;
        long j2 = j * j;
        long j3 = i8;
        long j4 = i18;
        long j5 = j3 * j4;
        long j6 = i7;
        long j7 = i19;
        long j8 = (j6 * j7) + j5;
        long j9 = i6;
        long j10 = i20;
        long j11 = i5;
        long j12 = (j11 * j11) + (j9 * j10) + j8;
        long j13 = i9;
        long j14 = i16;
        long j15 = i25;
        long j16 = j14 * j15;
        long j17 = i15;
        long j18 = i26;
        long j19 = (j17 * j18) + j16;
        long j20 = i14;
        long j21 = i27;
        long j22 = (j20 * j21) + j19;
        long j23 = i13;
        long j24 = i31;
        long j25 = i38;
        long j26 = i40;
        long j27 = j25 * j26;
        long j28 = i37;
        long j29 = i41;
        long j30 = (j28 * j29) + j27;
        long j31 = i36;
        long j32 = i42;
        long j33 = (j31 * j32) + j30;
        long j34 = i35;
        long j35 = (j34 * j34) + j33;
        long j36 = ((j2 + (j13 * j13)) + j35) - j12;
        int i45 = ((int) j36) & 268435455;
        long j37 = j36 >>> 28;
        long jA = a.a((j23 * j23) + j22, j24 * j24, j2, j35);
        int i46 = ((int) jA) & 268435455;
        long j38 = i2;
        long j39 = i17;
        long j40 = j38 * j39;
        long j41 = j6 * j10;
        long j42 = i21;
        long j43 = j9 * j42;
        long j44 = i10;
        long j45 = i24;
        long j46 = j44 * j45;
        long j47 = (j17 * j21) + (j14 * j18);
        long j48 = i28;
        long j49 = (j20 * j48) + j47;
        long j50 = i32;
        long j51 = i39;
        long j52 = (j28 * j32) + (j25 * j29);
        long j53 = i43;
        long j54 = (j31 * j53) + j52;
        long jA2 = b.a(j40, j46, j54, j43 + j41 + (j3 * j7), j37);
        int i47 = ((int) jA2) & 268435455;
        long j55 = jA2 >>> 28;
        long j56 = ((j49 + (j50 * j51)) - j40) + j54 + (jA >>> 28);
        int i48 = ((int) j56) & 268435455;
        long j57 = i3;
        long j58 = (j38 * j38) + (j57 * j39);
        long j59 = i11;
        long j60 = (j44 * j44) + (j59 * j45);
        long j61 = i33;
        long j62 = (j31 * j31) + (j28 * j53) + (j25 * j32);
        long jA3 = b.a(j58, j60, j62, (j9 * j9) + (j6 * j42) + (j3 * j10), j55);
        int i49 = ((int) jA3) & 268435455;
        long j63 = jA3 >>> 28;
        long j64 = ((((j20 * j20) + ((j17 * j48) + (j14 * j21))) + ((j50 * j50) + (j61 * j51))) - j58) + j62 + (j56 >>> 28);
        int i50 = ((int) j64) & 268435455;
        long j65 = i4;
        long j66 = (j57 * j4) + (j65 * j39);
        long j67 = i22;
        long j68 = (j6 * j67) + (j3 * j42);
        long j69 = i12;
        long j70 = (j59 * j15) + (j69 * j45);
        long j71 = i29;
        long j72 = (j17 * j71) + (j14 * j48);
        long j73 = i34;
        long j74 = j25 * j53;
        long j75 = i44;
        long j76 = (j28 * j75) + j74;
        long jA4 = b.a(j66, j70, j76, j68, j63);
        int i51 = ((int) jA4) & 268435455;
        long j77 = jA4 >>> 28;
        long j78 = ((j72 + ((j61 * j26) + (j73 * j51))) - j66) + j76 + (j64 >>> 28);
        int i52 = ((int) j78) & 268435455;
        long j79 = (j57 * j57) + (j65 * j4) + (j11 * j39);
        long j80 = (j59 * j59) + (j69 * j15) + (j23 * j45);
        long j81 = (j61 * j61) + (j73 * j26) + (j34 * j51);
        long j82 = (j28 * j28) + (j25 * j75);
        long jA5 = b.a(j79, j80, j82, (j6 * j6) + (j67 * j3), j77);
        int i53 = ((int) jA5) & 268435455;
        long j83 = jA5 >>> 28;
        long j84 = ((((j17 * j17) + (j14 * j71)) + j81) - j79) + j82 + (j78 >>> 28);
        int i54 = ((int) j84) & 268435455;
        long j85 = (j65 * j7) + (j11 * j4) + (j9 * j39);
        long j86 = (j69 * j18) + (j23 * j15) + (j20 * j45);
        long j87 = (j73 * j29) + (j34 * j26) + (j31 * j51);
        long j88 = ((long) (i37 * 2)) * j25;
        long jA6 = b.a(j85, j86, j88, j3 * ((long) i23), j83);
        int i55 = ((int) jA6) & 268435455;
        long j89 = jA6 >>> 28;
        long j90 = (((((long) i30) * j14) + j87) - j85) + j88 + (j84 >>> 28);
        int i56 = ((int) j90) & 268435455;
        long j91 = (j65 * j65) + (j11 * j7) + (j9 * j4) + (j6 * j39);
        long j92 = (j69 * j69) + (j23 * j18) + (j20 * j15) + (j17 * j45);
        long j93 = (j73 * j73) + (j34 * j29) + (j31 * j26) + (j28 * j51);
        long j94 = j25 * j25;
        long jA7 = b.a(j91, j92, j94, j3 * j3, j89);
        int i57 = ((int) jA7) & 268435455;
        long j95 = (((j14 * j14) + j93) - j91) + j94 + (j90 >>> 28);
        int i58 = ((int) j95) & 268435455;
        long j96 = (j11 * j10) + (j9 * j7) + (j6 * j4) + (j3 * j39);
        long j97 = (j23 * j21) + (j20 * j18) + (j17 * j15) + (j14 * j45);
        long j98 = (j31 * j29) + (j28 * j26) + (j25 * j51);
        long j99 = j97 + j96 + (jA7 >>> 28);
        long j100 = (((j34 * j32) + j98) - j96) + (j95 >>> 28);
        int i59 = ((int) j100) & 268435455;
        long j101 = j100 >>> 28;
        long j102 = (j99 >>> 28) + j101 + ((long) i46);
        long j103 = j101 + ((long) i45);
        iArr2[0] = ((int) j103) & 268435455;
        iArr2[1] = i47 + ((int) (j103 >>> 28));
        iArr2[2] = i49;
        iArr2[3] = i51;
        iArr2[4] = i53;
        iArr2[5] = i55;
        iArr2[6] = i57;
        iArr2[7] = ((int) j99) & 268435455;
        iArr2[8] = ((int) j102) & 268435455;
        iArr2[9] = i48 + ((int) (j102 >>> 28));
        iArr2[10] = i50;
        iArr2[11] = i52;
        iArr2[12] = i54;
        iArr2[13] = i56;
        iArr2[14] = i58;
        iArr2[15] = i59;
    }

    public static void sub(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int i13 = iArr[12];
        int i14 = iArr[13];
        int i15 = iArr[14];
        int i16 = iArr[15];
        int i17 = iArr2[0];
        int i18 = iArr2[1];
        int i19 = iArr2[2];
        int i20 = iArr2[3];
        int i21 = iArr2[4];
        int i22 = iArr2[5];
        int i23 = iArr2[6];
        int i24 = iArr2[7];
        int i25 = iArr2[8];
        int i26 = iArr2[9];
        int i27 = iArr2[10];
        int i28 = iArr2[11];
        int i29 = iArr2[12];
        int i30 = iArr2[13];
        int i31 = (i2 + 536870910) - i18;
        int i32 = (i6 + 536870910) - i22;
        int i33 = (i10 + 536870910) - i26;
        int i34 = (i14 + 536870910) - i30;
        int i35 = ((i3 + 536870910) - i19) + (i31 >>> 28);
        int i36 = ((i7 + 536870910) - i23) + (i32 >>> 28);
        int i37 = ((i11 + 536870910) - i27) + (i33 >>> 28);
        int i38 = ((i15 + 536870910) - iArr2[14]) + (i34 >>> 28);
        int i39 = ((i4 + 536870910) - i20) + (i35 >>> 28);
        int i40 = ((i8 + 536870910) - i24) + (i36 >>> 28);
        int i41 = ((i12 + 536870910) - i28) + (i37 >>> 28);
        int i42 = ((i16 + 536870910) - iArr2[15]) + (i38 >>> 28);
        int i43 = i42 >>> 28;
        int i44 = ((i + 536870910) - i17) + i43;
        int i45 = ((i5 + 536870910) - i21) + (i39 >>> 28);
        int i46 = ((i9 + 536870908) - i25) + i43 + (i40 >>> 28);
        int i47 = ((i13 + 536870910) - i29) + (i41 >>> 28);
        iArr3[0] = i44 & 268435455;
        iArr3[1] = (i31 & 268435455) + (i44 >>> 28);
        iArr3[2] = i35 & 268435455;
        iArr3[3] = i39 & 268435455;
        iArr3[4] = i45 & 268435455;
        iArr3[5] = (i32 & 268435455) + (i45 >>> 28);
        iArr3[6] = i36 & 268435455;
        iArr3[7] = i40 & 268435455;
        iArr3[8] = i46 & 268435455;
        iArr3[9] = (i33 & 268435455) + (i46 >>> 28);
        iArr3[10] = i37 & 268435455;
        iArr3[11] = i41 & 268435455;
        iArr3[12] = i47 & 268435455;
        iArr3[13] = (i34 & 268435455) + (i47 >>> 28);
        iArr3[14] = i38 & 268435455;
        iArr3[15] = i42 & 268435455;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        int i11 = iArr[10];
        int i12 = iArr[11];
        int i13 = iArr[12];
        int i14 = iArr[13];
        int i15 = iArr[14];
        int i16 = iArr[15];
        int i17 = iArr2[0];
        int i18 = iArr2[1];
        int i19 = iArr2[2];
        int i20 = iArr2[3];
        int i21 = iArr2[4];
        int i22 = iArr2[5];
        int i23 = iArr2[6];
        int i24 = iArr2[7];
        int i25 = iArr2[8];
        int i26 = iArr2[9];
        int i27 = iArr2[10];
        int i28 = iArr2[11];
        int i29 = iArr2[12];
        int i30 = iArr2[13];
        int i31 = iArr2[14];
        int i32 = iArr2[15];
        int i33 = i + i9;
        int i34 = i3 + i11;
        int i35 = i4 + i12;
        int i36 = i5 + i13;
        int i37 = i6 + i14;
        int i38 = i7 + i15;
        int i39 = i17 + i25;
        int i40 = i18 + i26;
        int i41 = i19 + i27;
        int i42 = i20 + i28;
        int i43 = i21 + i29;
        int i44 = i22 + i30;
        int i45 = i23 + i31;
        int i46 = i24 + i32;
        long j = i;
        long j2 = i17;
        long j3 = j * j2;
        long j4 = i8;
        long j5 = i18;
        long j6 = j4 * j5;
        long j7 = i7;
        long j8 = i19;
        long j9 = (j7 * j8) + j6;
        long j10 = i6;
        long j11 = i20;
        long j12 = (j10 * j11) + j9;
        long j13 = i5;
        long j14 = i21;
        long j15 = (j13 * j14) + j12;
        long j16 = i4;
        long j17 = i22;
        long j18 = (j16 * j17) + j15;
        long j19 = i3;
        long j20 = i23;
        long j21 = (j19 * j20) + j18;
        long j22 = i2;
        long j23 = i24;
        long j24 = (j22 * j23) + j21;
        long j25 = i9;
        long j26 = i25;
        long j27 = j25 * j26;
        long j28 = i16;
        long j29 = i26;
        long j30 = j28 * j29;
        long j31 = i15;
        long j32 = i27;
        long j33 = (j31 * j32) + j30;
        long j34 = i14;
        long j35 = i28;
        long j36 = (j34 * j35) + j33;
        long j37 = i13;
        long j38 = i29;
        long j39 = (j37 * j38) + j36;
        long j40 = i12;
        long j41 = i30;
        long j42 = (j40 * j41) + j39;
        long j43 = i11;
        long j44 = i31;
        long j45 = (j43 * j44) + j42;
        long j46 = i10;
        long j47 = i32;
        long j48 = (j46 * j47) + j45;
        long j49 = i33;
        long j50 = i39;
        long j51 = j49 * j50;
        long j52 = i8 + i16;
        long j53 = i40;
        long j54 = j52 * j53;
        long j55 = i38;
        long j56 = i41;
        long j57 = (j55 * j56) + j54;
        long j58 = i37;
        long j59 = i42;
        long j60 = (j58 * j59) + j57;
        long j61 = i36;
        long j62 = i43;
        long j63 = (j61 * j62) + j60;
        long j64 = i35;
        long j65 = i44;
        long j66 = (j64 * j65) + j63;
        long j67 = i34;
        long j68 = i45;
        long j69 = (j67 * j68) + j66;
        long j70 = i2 + i10;
        long j71 = i46;
        long j72 = (j70 * j71) + j69;
        long j73 = ((j3 + j27) + j72) - j24;
        int i47 = ((int) j73) & 268435455;
        long j74 = j73 >>> 28;
        long jA = a.a(j48, j51, j3, j72);
        int i48 = ((int) jA) & 268435455;
        long j75 = (j * j5) + (j22 * j2);
        long j76 = (j25 * j29) + (j46 * j26);
        long j77 = (j43 * j47) + (j40 * j44) + (j37 * j41) + (j34 * j38) + (j31 * j35) + (j28 * j32);
        long j78 = (j49 * j53) + (j70 * j50);
        long j79 = (j67 * j71) + (j64 * j68) + (j61 * j65) + (j58 * j62) + (j55 * j59) + (j52 * j56);
        long jA2 = b.a(j75, j76, j79, (j19 * j23) + (j16 * j20) + (j13 * j17) + (j10 * j14) + (j7 * j11) + (j4 * j8), j74);
        int i49 = ((int) jA2) & 268435455;
        long j80 = jA2 >>> 28;
        long j81 = ((j77 + j78) - j75) + j79 + (jA >>> 28);
        int i50 = ((int) j81) & 268435455;
        long j82 = (j * j8) + (j22 * j5) + (j19 * j2);
        long j83 = (j25 * j32) + (j46 * j29) + (j43 * j26);
        long j84 = (j40 * j47) + (j37 * j44) + (j34 * j41) + (j31 * j38) + (j28 * j35);
        long j85 = (j49 * j56) + (j70 * j53) + (j67 * j50);
        long j86 = (j64 * j71) + (j61 * j68) + (j58 * j65) + (j55 * j62) + (j52 * j59);
        long jA3 = b.a(j82, j83, j86, (j16 * j23) + (j13 * j20) + (j10 * j17) + (j7 * j14) + (j4 * j11), j80);
        int i51 = ((int) jA3) & 268435455;
        long j87 = jA3 >>> 28;
        long j88 = ((j84 + j85) - j82) + j86 + (j81 >>> 28);
        int i52 = ((int) j88) & 268435455;
        long j89 = (j * j11) + (j22 * j8) + (j19 * j5) + (j16 * j2);
        long j90 = (j25 * j35) + (j46 * j32) + (j43 * j29) + (j40 * j26);
        long j91 = (j37 * j47) + (j34 * j44) + (j31 * j41) + (j28 * j38);
        long j92 = (j49 * j59) + (j70 * j56) + (j67 * j53) + (j64 * j50);
        long j93 = (j61 * j71) + (j58 * j68) + (j55 * j65) + (j52 * j62);
        long jA4 = b.a(j89, j90, j93, (j13 * j23) + (j10 * j20) + (j7 * j17) + (j4 * j14), j87);
        int i53 = ((int) jA4) & 268435455;
        long j94 = jA4 >>> 28;
        long j95 = ((j91 + j92) - j89) + j93 + (j88 >>> 28);
        int i54 = ((int) j95) & 268435455;
        long j96 = (j * j14) + (j22 * j11) + (j19 * j8) + (j16 * j5) + (j13 * j2);
        long j97 = (j25 * j38) + (j46 * j35) + (j43 * j32) + (j40 * j29) + (j37 * j26);
        long j98 = (j34 * j47) + (j31 * j44) + (j28 * j41);
        long j99 = (j49 * j62) + (j70 * j59) + (j67 * j56) + (j64 * j53) + (j61 * j50);
        long j100 = (j58 * j71) + (j55 * j68) + (j52 * j65);
        long jA5 = b.a(j96, j97, j100, (j10 * j23) + (j7 * j20) + (j4 * j17), j94);
        int i55 = ((int) jA5) & 268435455;
        long j101 = jA5 >>> 28;
        long j102 = ((j98 + j99) - j96) + j100 + (j95 >>> 28);
        int i56 = ((int) j102) & 268435455;
        long j103 = (j * j17) + (j22 * j14) + (j19 * j11) + (j16 * j8) + (j13 * j5) + (j10 * j2);
        long j104 = (j25 * j41) + (j46 * j38) + (j43 * j35) + (j40 * j32) + (j37 * j29) + (j34 * j26);
        long j105 = (j31 * j47) + (j28 * j44);
        long j106 = (j49 * j65) + (j70 * j62) + (j67 * j59) + (j64 * j56) + (j61 * j53) + (j58 * j50);
        long j107 = (j55 * j71) + (j52 * j68);
        long jA6 = b.a(j103, j104, j107, (j7 * j23) + (j4 * j20), j101);
        int i57 = ((int) jA6) & 268435455;
        long j108 = jA6 >>> 28;
        long j109 = ((j105 + j106) - j103) + j107 + (j102 >>> 28);
        int i58 = ((int) j109) & 268435455;
        long j110 = (j * j20) + (j22 * j17) + (j19 * j14) + (j16 * j11) + (j13 * j8) + (j10 * j5) + (j7 * j2);
        long j111 = j28 * j47;
        long j112 = (j49 * j68) + (j70 * j65) + (j67 * j62) + (j64 * j59) + (j61 * j56) + (j58 * j53) + (j55 * j50);
        long j113 = j52 * j71;
        long jA7 = b.a(j110, (j25 * j44) + (j46 * j41) + (j43 * j38) + (j40 * j35) + (j37 * j32) + (j34 * j29) + (j31 * j26), j113, j4 * j23, j108);
        long j114 = ((j111 + j112) - j110) + j113 + (j109 >>> 28);
        long j115 = (j * j23) + (j22 * j20) + (j19 * j17) + (j16 * j14) + (j13 * j11) + (j10 * j8) + (j5 * j7) + (j2 * j4);
        long j116 = j115 + (j25 * j47) + (j46 * j44) + (j43 * j41) + (j40 * j38) + (j37 * j35) + (j32 * j34) + (j29 * j31) + (j28 * j26) + (jA7 >>> 28);
        long j117 = (((j49 * j71) + ((j70 * j68) + ((j67 * j65) + ((j64 * j62) + ((j61 * j59) + ((j58 * j56) + ((j55 * j53) + (j52 * j50)))))))) - j115) + (j114 >>> 28);
        int i59 = ((int) j117) & 268435455;
        long j118 = j117 >>> 28;
        long j119 = (j116 >>> 28) + j118 + ((long) i48);
        long j120 = j118 + ((long) i47);
        iArr3[0] = ((int) j120) & 268435455;
        iArr3[1] = i49 + ((int) (j120 >>> 28));
        iArr3[2] = i51;
        iArr3[3] = i53;
        iArr3[4] = i55;
        iArr3[5] = i57;
        iArr3[6] = ((int) jA7) & 268435455;
        iArr3[7] = ((int) j116) & 268435455;
        iArr3[8] = ((int) j119) & 268435455;
        iArr3[9] = i50 + ((int) (j119 >>> 28));
        iArr3[10] = i52;
        iArr3[11] = i54;
        iArr3[12] = i56;
        iArr3[13] = i58;
        iArr3[14] = ((int) j114) & 268435455;
        iArr3[15] = i59;
    }

    public static void sqr(int[] iArr, int i, int[] iArr2) {
        sqr(iArr, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            } else {
                sqr(iArr2, iArr2);
            }
        }
    }
}
