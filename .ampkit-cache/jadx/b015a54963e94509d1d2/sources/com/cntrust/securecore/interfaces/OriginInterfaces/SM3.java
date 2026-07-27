package com.cntrust.securecore.interfaces.OriginInterfaces;

import com.cntrust.securecore.utils.Util;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes3.dex */
public class SM3 {
    public static final byte[] iv = {115, -128, 22, 111, 73, 20, -78, -71, 23, 36, 66, -41, -38, -118, 6, 0, -87, 111, 48, -68, 22, Framer.STDOUT_FRAME_PREFIX, 56, -86, -29, -115, -18, 77, -80, -5, ei.l, 78};
    public static int[] Tj = new int[64];

    static {
        int i;
        int i2 = 0;
        while (true) {
            if (i2 >= 16) {
                break;
            }
            Tj[i2] = 2043430169;
            i2++;
        }
        for (i = 16; i < 64; i++) {
            Tj[i] = 2055708042;
        }
    }

    public static byte[] CF(byte[] bArr, byte[] bArr2) {
        return convert(CF(convert(bArr), convert(bArr2)));
    }

    private static int FF1j(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    private static int FF2j(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    private static int FFj(int i, int i2, int i3, int i4) {
        return (i4 < 0 || i4 > 15) ? FF2j(i, i2, i3) : FF1j(i, i2, i3);
    }

    private static int GG1j(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    private static int GG2j(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    private static int GGj(int i, int i2, int i3, int i4) {
        return (i4 < 0 || i4 > 15) ? GG2j(i, i2, i3) : GG1j(i, i2, i3);
    }

    private static int P0(int i) {
        rotateLeft(i, 9);
        int iBitCycleLeft = bitCycleLeft(i, 9);
        rotateLeft(i, 17);
        return (i ^ iBitCycleLeft) ^ bitCycleLeft(i, 17);
    }

    private static int P1(int i) {
        return bitCycleLeft(i, 23) ^ (bitCycleLeft(i, 15) ^ i);
    }

    private static byte[] back(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i = 0; i < length; i++) {
            bArr2[i] = bArr[(length - i) - 1];
        }
        return bArr2;
    }

    private static int bigEndianByteToInt(byte[] bArr) {
        return Util.byteToInt(back(bArr));
    }

    private static byte[] bigEndianIntToByte(int i) {
        return back(Util.intToBytes(i));
    }

    private static int bitCycleLeft(int i, int i2) {
        int i3 = i2 % 32;
        byte[] bArrBigEndianIntToByte = bigEndianIntToByte(i);
        int i4 = i3 / 8;
        int i5 = i3 % 8;
        if (i4 > 0) {
            bArrBigEndianIntToByte = byteCycleLeft(bArrBigEndianIntToByte, i4);
        }
        if (i5 > 0) {
            bArrBigEndianIntToByte = bitSmall8CycleLeft(bArrBigEndianIntToByte, i5);
        }
        return bigEndianByteToInt(bArrBigEndianIntToByte);
    }

    private static byte[] bitSmall8CycleLeft(byte[] bArr, int i) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr2[i2] = (byte) (((byte) ((bArr[i2] & 255) << i)) | ((byte) ((bArr[r4 % length] & 255) >> (8 - i))));
        }
        return bArr2;
    }

    private static byte[] byteCycleLeft(byte[] bArr, int i) {
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, i, bArr2, 0, bArr.length - i);
        System.arraycopy(bArr, 0, bArr2, bArr.length - i, i);
        return bArr2;
    }

    private static int[] convert(byte[] bArr) {
        int[] iArr = new int[bArr.length / 4];
        byte[] bArr2 = new byte[4];
        for (int i = 0; i < bArr.length; i += 4) {
            System.arraycopy(bArr, i, bArr2, 0, 4);
            iArr[i / 4] = bigEndianByteToInt(bArr2);
        }
        return iArr;
    }

    private static int[][] expand(int[] iArr) {
        int[] iArr2 = new int[68];
        int[] iArr3 = new int[64];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = iArr[i];
        }
        for (int i2 = 16; i2 < 68; i2++) {
            iArr2[i2] = (P1((iArr2[i2 - 16] ^ iArr2[i2 - 9]) ^ bitCycleLeft(iArr2[i2 - 3], 15)) ^ bitCycleLeft(iArr2[i2 - 13], 7)) ^ iArr2[i2 - 6];
        }
        for (int i3 = 0; i3 < 64; i3++) {
            iArr3[i3] = iArr2[i3] ^ iArr2[i3 + 4];
        }
        return new int[][]{iArr2, iArr3};
    }

    public static byte[] padding(byte[] bArr, int i) {
        int length = 448 - (((bArr.length * 8) + 1) % 512);
        if (length < 0) {
            length = 960 - (((bArr.length * 8) + 1) % 512);
        }
        int i2 = (length + 1) / 8;
        byte[] bArr2 = new byte[i2];
        bArr2[0] = -128;
        long length2 = (i * 512) + (bArr.length * 8);
        byte[] bArr3 = new byte[bArr.length + i2 + 8];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        int length3 = bArr.length + 0;
        System.arraycopy(bArr2, 0, bArr3, length3, i2);
        int i3 = length3 + i2;
        byte[] bArrBack = back(Util.longToBytes(length2));
        System.arraycopy(bArrBack, 0, bArr3, i3, bArrBack.length);
        return bArr3;
    }

    public static int rotateLeft(int i, int i2) {
        return (i >> (32 - i2)) | (i << i2);
    }

    public static int[] CF(int[] iArr, int[] iArr2) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int iP0 = iArr[4];
        int i5 = iArr[5];
        int i6 = iArr[6];
        int i7 = iArr[7];
        int[][] iArrExpand = expand(iArr2);
        int[] iArr3 = iArrExpand[0];
        int[] iArr4 = iArrExpand[1];
        int i8 = 0;
        while (i8 < 64) {
            int iBitCycleLeft = bitCycleLeft(bitCycleLeft(i, 12) + iP0 + bitCycleLeft(Tj[i8], i8), 7);
            int iFFj = FFj(i, i2, i3, i8) + i4 + (bitCycleLeft(i, 12) ^ iBitCycleLeft) + iArr4[i8];
            int iGGj = GGj(iP0, i5, i6, i8) + i7 + iBitCycleLeft + iArr3[i8];
            int iBitCycleLeft2 = bitCycleLeft(i2, 9);
            int iBitCycleLeft3 = bitCycleLeft(i5, 19);
            i8++;
            i5 = iP0;
            iP0 = P0(iGGj);
            i7 = i6;
            i6 = iBitCycleLeft3;
            i2 = i;
            i = iFFj;
            i4 = i3;
            i3 = iBitCycleLeft2;
        }
        return new int[]{i ^ iArr[0], iArr[1] ^ i2, iArr[2] ^ i3, iArr[3] ^ i4, iArr[4] ^ iP0, iArr[5] ^ i5, iArr[6] ^ i6, iArr[7] ^ i7};
    }

    private static byte[] convert(int[] iArr) {
        byte[] bArr = new byte[iArr.length * 4];
        for (int i = 0; i < iArr.length; i++) {
            System.arraycopy(bigEndianIntToByte(iArr[i]), 0, bArr, i * 4, 4);
        }
        return bArr;
    }
}
