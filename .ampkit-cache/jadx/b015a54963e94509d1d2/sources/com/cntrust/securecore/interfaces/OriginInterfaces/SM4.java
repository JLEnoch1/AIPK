package com.cntrust.securecore.interfaces.OriginInterfaces;

import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import io.flutter.embedding.android.KeyboardMap;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class SM4 {
    public static final int SM4_DECRYPT = 0;
    public static final int SM4_ENCRYPT = 1;
    private static final String TAG = "MainActivity";
    public static final byte[] SboxTable = {-42, -112, -23, -2, -52, -31, 61, -73, 22, -74, 20, -62, 40, -5, 44, 5, 43, 103, -102, 118, 42, -66, 4, -61, -86, 68, 19, 38, 73, -122, 6, -103, -100, 66, 80, -12, -111, -17, -104, 122, 51, 84, 11, 67, -19, -49, -84, 98, -28, -77, 28, -87, -55, 8, -24, -107, -128, -33, -108, -6, 117, -113, 63, -90, 71, 7, -89, -4, -13, 115, 23, -70, -125, 89, 60, 25, -26, -123, 79, -88, 104, 107, -127, -78, 113, 100, -38, -117, -8, -21, ei.m, 75, 112, 86, -99, 53, 30, 36, ei.l, 94, 99, 88, -47, -94, 37, 34, 124, 59, 1, Framer.ENTER_FRAME_PREFIX, Framer.EXIT_FRAME_PREFIX, -121, -44, 0, 70, 87, -97, -45, 39, 82, 76, 54, 2, -25, -96, -60, -56, -98, -22, -65, -118, -46, 64, -57, 56, -75, -93, -9, -14, -50, -7, 97, 21, -95, -32, -82, 93, -92, -101, 52, 26, 85, -83, -109, Framer.STDERR_FRAME_PREFIX, 48, -11, -116, -79, -29, 29, -10, -30, 46, -126, 102, -54, 96, -64, 41, 35, -85, ei.k, 83, 78, 111, -43, -37, 55, 69, -34, -3, -114, 47, 3, -1, 106, 114, 109, 108, 91, 81, -115, 27, -81, -110, -69, -35, -68, 127, 17, -39, 92, 65, 31, 16, 90, -40, 10, -63, Framer.STDOUT_FRAME_PREFIX, -120, -91, -51, 123, -67, Framer.STDIN_FRAME_PREFIX, 116, -48, 18, -72, -27, -76, -80, -119, 105, -105, 74, 12, -106, 119, 126, 101, -71, -15, 9, -59, 110, -58, -124, 24, -16, 125, -20, 58, -36, 77, 32, 121, -18, Framer.STDIN_REQUEST_FRAME_PREFIX, 62, -41, -53, 57, 72};
    public static final int[] FK = {-1548633402, 1453994832, 1736282519, -1301273892};
    public static final int[] CK = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};

    private long GET_ULONG_BE(byte[] bArr, int i) {
        return (((long) (bArr[i + 3] & 255)) & KeyboardMap.kValueMask) | (((long) (bArr[i] & 255)) << 24) | ((long) ((bArr[i + 1] & 255) << 16)) | ((long) ((bArr[i + 2] & 255) << 8));
    }

    private void PUT_ULONG_BE(long j, byte[] bArr, int i) {
        bArr[i] = (byte) ((j >> 24) & 255);
        bArr[i + 1] = (byte) ((j >> 16) & 255);
        bArr[i + 2] = (byte) ((j >> 8) & 255);
        bArr[i + 3] = (byte) (j & 255);
    }

    private long ROTL(long j, int i) {
        return (j >> (32 - i)) | SHL(j, i);
    }

    private long SHL(long j, int i) {
        return (j & (-1)) << i;
    }

    private void SWAP(long[] jArr, int i) {
        long j = jArr[i];
        int i2 = 31 - i;
        jArr[i] = jArr[i2];
        jArr[i2] = j;
    }

    private byte[] padding(byte[] bArr, int i) {
        if (bArr == null) {
            return null;
        }
        if (i != 1) {
            int i2 = bArr[bArr.length - 1];
            byte[] bArr2 = new byte[bArr.length - i2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length - i2);
            return bArr2;
        }
        int length = 16 - (bArr.length % 16);
        byte[] bArr3 = new byte[bArr.length + length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        for (int i3 = 0; i3 < length; i3++) {
            bArr3[bArr.length + i3] = (byte) length;
        }
        return bArr3;
    }

    private long sm4CalciRK(long j) {
        byte[] bArr = new byte[4];
        PUT_ULONG_BE(j, bArr, 0);
        long jGET_ULONG_BE = GET_ULONG_BE(new byte[]{sm4Sbox(bArr[0]), sm4Sbox(bArr[1]), sm4Sbox(bArr[2]), sm4Sbox(bArr[3])}, 0);
        return ROTL(jGET_ULONG_BE, 23) ^ (ROTL(jGET_ULONG_BE, 13) ^ jGET_ULONG_BE);
    }

    private long sm4F(long j, long j2, long j3, long j4, long j5) {
        return j ^ sm4Lt(((j2 ^ j3) ^ j4) ^ j5);
    }

    private long sm4Lt(long j) {
        byte[] bArr = new byte[4];
        PUT_ULONG_BE(j, bArr, 0);
        long jGET_ULONG_BE = GET_ULONG_BE(new byte[]{sm4Sbox(bArr[0]), sm4Sbox(bArr[1]), sm4Sbox(bArr[2]), sm4Sbox(bArr[3])}, 0);
        return (((ROTL(jGET_ULONG_BE, 2) ^ jGET_ULONG_BE) ^ ROTL(jGET_ULONG_BE, 10)) ^ ROTL(jGET_ULONG_BE, 18)) ^ ROTL(jGET_ULONG_BE, 24);
    }

    private byte sm4Sbox(byte b2) {
        return SboxTable[b2 & 255];
    }

    private void sm4_one_round(long[] jArr, byte[] bArr, byte[] bArr2) {
        long[] jArr2 = new long[36];
        jArr2[0] = GET_ULONG_BE(bArr, 0);
        jArr2[1] = GET_ULONG_BE(bArr, 4);
        jArr2[2] = GET_ULONG_BE(bArr, 8);
        jArr2[3] = GET_ULONG_BE(bArr, 12);
        int i = 0;
        while (i < 32) {
            int i2 = i + 1;
            jArr2[i + 4] = sm4F(jArr2[i], jArr2[i2], jArr2[i + 2], jArr2[i + 3], jArr[i]);
            i = i2;
        }
        PUT_ULONG_BE(jArr2[35], bArr2, 0);
        PUT_ULONG_BE(jArr2[34], bArr2, 4);
        PUT_ULONG_BE(jArr2[33], bArr2, 8);
        PUT_ULONG_BE(jArr2[32], bArr2, 12);
    }

    private void sm4_setkey(long[] jArr, byte[] bArr) {
        long[] jArr2 = new long[36];
        int i = 0;
        long jGET_ULONG_BE = GET_ULONG_BE(bArr, 12);
        long[] jArr3 = {GET_ULONG_BE(bArr, 0), GET_ULONG_BE(bArr, 4), GET_ULONG_BE(bArr, 8), jGET_ULONG_BE};
        long j = jArr3[0];
        int[] iArr = FK;
        jArr2[0] = j ^ ((long) iArr[0]);
        jArr2[1] = jArr3[1] ^ ((long) iArr[1]);
        jArr2[2] = jArr3[2] ^ ((long) iArr[2]);
        jArr2[3] = ((long) iArr[3]) ^ jGET_ULONG_BE;
        while (i < 32) {
            int i2 = i + 1;
            long jSm4CalciRK = jArr2[i] ^ sm4CalciRK(((jArr2[i2] ^ jArr2[i + 2]) ^ jArr2[i + 3]) ^ ((long) CK[i]));
            jArr2[i + 4] = jSm4CalciRK;
            jArr[i] = jSm4CalciRK;
            i = i2;
        }
    }

    public byte[] sm4_crypt_cbc(SM4_Context sM4_Context, byte[] bArr, byte[] bArr2) throws Exception {
        if (bArr == null || bArr.length != 16) {
            throw new Exception("iv error!");
        }
        if (bArr2 == null) {
            throw new Exception("input is null!");
        }
        if (sM4_Context.isPadding && sM4_Context.mode == 1) {
            bArr2 = padding(bArr2, 1);
        }
        int length = bArr2.length;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr2);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (sM4_Context.mode == 1) {
            while (length > 0) {
                byte[] bArr3 = new byte[16];
                byte[] bArr4 = new byte[16];
                byte[] bArr5 = new byte[16];
                byteArrayInputStream.read(bArr3);
                for (int i = 0; i < 16; i++) {
                    bArr4[i] = (byte) (bArr3[i] ^ bArr[i]);
                }
                sm4_one_round(sM4_Context.sk, bArr4, bArr5);
                System.arraycopy(bArr5, 0, bArr, 0, 16);
                byteArrayOutputStream.write(bArr5);
                length -= 16;
            }
        } else {
            byte[] bArr6 = new byte[16];
            while (length > 0) {
                byte[] bArr7 = new byte[16];
                byte[] bArr8 = new byte[16];
                byte[] bArr9 = new byte[16];
                byteArrayInputStream.read(bArr7);
                System.arraycopy(bArr7, 0, bArr6, 0, 16);
                sm4_one_round(sM4_Context.sk, bArr7, bArr8);
                for (int i2 = 0; i2 < 16; i2++) {
                    bArr9[i2] = (byte) (bArr8[i2] ^ bArr[i2]);
                }
                System.arraycopy(bArr6, 0, bArr, 0, 16);
                byteArrayOutputStream.write(bArr9);
                length -= 16;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (sM4_Context.isPadding && sM4_Context.mode == 0) {
            byteArray = padding(byteArray, 0);
        }
        byteArrayInputStream.close();
        byteArrayOutputStream.close();
        return byteArray;
    }

    public byte[] sm4_crypt_ecb(SM4_Context sM4_Context, byte[] bArr) throws Exception {
        if (bArr == null) {
            throw new Exception("input is null!");
        }
        if (sM4_Context.isPadding && sM4_Context.mode == 1) {
            bArr = padding(bArr, 1);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int length = bArr.length; length > 0; length -= 16) {
            byte[] bArr2 = new byte[16];
            byte[] bArr3 = new byte[16];
            byteArrayInputStream.read(bArr2);
            sm4_one_round(sM4_Context.sk, bArr2, bArr3);
            byteArrayOutputStream.write(bArr3);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (sM4_Context.isPadding && sM4_Context.mode == 0) {
            byteArray = padding(byteArray, 0);
        }
        byteArrayInputStream.close();
        byteArrayOutputStream.close();
        return byteArray;
    }

    public void sm4_setkey_dec(SM4_Context sM4_Context, byte[] bArr) throws Exception {
        if (sM4_Context == null) {
            throw new Exception("ctx is null!");
        }
        if (bArr == null || bArr.length != 16) {
            throw new Exception("key error!");
        }
        sM4_Context.mode = 0;
        sm4_setkey(sM4_Context.sk, bArr);
        for (int i = 0; i < 16; i++) {
            SWAP(sM4_Context.sk, i);
        }
    }

    public void sm4_setkey_enc(SM4_Context sM4_Context, byte[] bArr) throws Exception {
        if (sM4_Context == null) {
            throw new Exception("ctx is null!");
        }
        if (bArr == null || bArr.length != 16) {
            throw new Exception("key error!");
        }
        sM4_Context.mode = 1;
        sm4_setkey(sM4_Context.sk, bArr);
    }
}
