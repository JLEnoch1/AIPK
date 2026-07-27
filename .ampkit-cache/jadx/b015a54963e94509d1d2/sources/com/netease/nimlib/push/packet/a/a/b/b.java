package com.netease.nimlib.push.packet.a.a.b;

import com.facebook.stetho.dumpapp.Framer;
import com.netease.nimlib.push.packet.a.a.c.j;
import com.netease.nimlib.push.packet.a.a.d;
import com.netease.nimlib.push.packet.a.a.h;
import com.netease.nimlib.push.packet.a.c.e;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f16055a = {-42, -112, -23, -2, -52, -31, 61, -73, 22, -74, 20, -62, 40, -5, 44, 5, 43, 103, -102, 118, 42, -66, 4, -61, -86, 68, 19, 38, 73, -122, 6, -103, -100, 66, 80, -12, -111, -17, -104, 122, 51, 84, 11, 67, -19, -49, -84, 98, -28, -77, 28, -87, -55, 8, -24, -107, -128, -33, -108, -6, 117, -113, 63, -90, 71, 7, -89, -4, -13, 115, 23, -70, -125, 89, 60, 25, -26, -123, 79, -88, 104, 107, -127, -78, 113, 100, -38, -117, -8, -21, ei.m, 75, 112, 86, -99, 53, 30, 36, ei.l, 94, 99, 88, -47, -94, 37, 34, 124, 59, 1, Framer.ENTER_FRAME_PREFIX, Framer.EXIT_FRAME_PREFIX, -121, -44, 0, 70, 87, -97, -45, 39, 82, 76, 54, 2, -25, -96, -60, -56, -98, -22, -65, -118, -46, 64, -57, 56, -75, -93, -9, -14, -50, -7, 97, 21, -95, -32, -82, 93, -92, -101, 52, 26, 85, -83, -109, Framer.STDERR_FRAME_PREFIX, 48, -11, -116, -79, -29, 29, -10, -30, 46, -126, 102, -54, 96, -64, 41, 35, -85, ei.k, 83, 78, 111, -43, -37, 55, 69, -34, -3, -114, 47, 3, -1, 106, 114, 109, 108, 91, 81, -115, 27, -81, -110, -69, -35, -68, 127, 17, -39, 92, 65, 31, 16, 90, -40, 10, -63, Framer.STDOUT_FRAME_PREFIX, -120, -91, -51, 123, -67, Framer.STDIN_FRAME_PREFIX, 116, -48, 18, -72, -27, -76, -80, -119, 105, -105, 74, 12, -106, 119, 126, 101, -71, -15, 9, -59, 110, -58, -124, 24, -16, 125, -20, 58, -36, 77, 32, 121, -18, Framer.STDIN_REQUEST_FRAME_PREFIX, 62, -41, -53, 57, 72};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f16056b = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f16057c = {-1548633402, 1453994832, 1736282519, -1301273892};
    private final int[] d = new int[4];
    private int[] e;

    private int a(int i) {
        byte[] bArr = f16055a;
        return (bArr[i & 255] & 255) | ((bArr[(i >> 24) & 255] & 255) << 24) | ((bArr[(i >> 16) & 255] & 255) << 16) | ((bArr[(i >> 8) & 255] & 255) << 8);
    }

    private int a(int i, int i2) {
        return (i >>> (-i2)) | (i << i2);
    }

    private int b(int i) {
        return a(i, 23) ^ (a(i, 13) ^ i);
    }

    private int c(int i) {
        return b(a(i));
    }

    private int d(int i) {
        return a(i, 24) ^ (((a(i, 2) ^ i) ^ a(i, 10)) ^ a(i, 18));
    }

    private int e(int i) {
        return d(a(i));
    }

    private int b(int[] iArr, int i) {
        return e((iArr[0] ^ (iArr[2] ^ iArr[3])) ^ i) ^ iArr[1];
    }

    private int c(int[] iArr, int i) {
        return e((iArr[1] ^ (iArr[3] ^ iArr[0])) ^ i) ^ iArr[2];
    }

    private int d(int[] iArr, int i) {
        return e((iArr[2] ^ (iArr[0] ^ iArr[1])) ^ i) ^ iArr[3];
    }

    private int[] a(boolean z, byte[] bArr) {
        int[] iArr = new int[32];
        int iA = e.a(bArr, 12);
        int[] iArr2 = {e.a(bArr, 0), e.a(bArr, 4), e.a(bArr, 8), iA};
        int i = iArr2[0];
        int[] iArr3 = f16057c;
        int i2 = i ^ iArr3[0];
        int i3 = iArr2[1] ^ iArr3[1];
        int i4 = iArr2[2] ^ iArr3[2];
        int i5 = iA ^ iArr3[3];
        int[] iArr4 = {i2, i3, i4, i5};
        if (z) {
            int i6 = (i3 ^ i4) ^ i5;
            int[] iArr5 = f16056b;
            int iC = c(i6 ^ iArr5[0]) ^ i2;
            iArr[0] = iC;
            int iC2 = c((iC ^ (iArr4[2] ^ iArr4[3])) ^ iArr5[1]) ^ iArr4[1];
            iArr[1] = iC2;
            int iC3 = c((iC2 ^ (iArr4[3] ^ iArr[0])) ^ iArr5[2]) ^ iArr4[2];
            iArr[2] = iC3;
            iArr[3] = c((iC3 ^ (iArr[0] ^ iArr[1])) ^ iArr5[3]) ^ iArr4[3];
            for (int i7 = 4; i7 < 32; i7++) {
                iArr[i7] = iArr[i7 - 4] ^ c(((iArr[i7 - 3] ^ iArr[i7 - 2]) ^ iArr[i7 - 1]) ^ f16056b[i7]);
            }
        } else {
            int i8 = (i3 ^ i4) ^ i5;
            int[] iArr6 = f16056b;
            int iC4 = c(i8 ^ iArr6[0]) ^ i2;
            iArr[31] = iC4;
            int iC5 = c((iC4 ^ (iArr4[2] ^ iArr4[3])) ^ iArr6[1]) ^ iArr4[1];
            iArr[30] = iC5;
            int iC6 = c((iC5 ^ (iArr4[3] ^ iArr[31])) ^ iArr6[2]) ^ iArr4[2];
            iArr[29] = iC6;
            iArr[28] = c((iC6 ^ (iArr[31] ^ iArr[30])) ^ iArr6[3]) ^ iArr4[3];
            for (int i9 = 27; i9 >= 0; i9--) {
                iArr[i9] = iArr[i9 + 4] ^ c(((iArr[i9 + 3] ^ iArr[i9 + 2]) ^ iArr[i9 + 1]) ^ f16056b[31 - i9]);
            }
        }
        return iArr;
    }

    private int a(int[] iArr, int i) {
        return e((iArr[3] ^ (iArr[1] ^ iArr[2])) ^ i) ^ iArr[0];
    }

    public void a(boolean z, com.netease.nimlib.push.packet.a.a.a aVar) throws IllegalArgumentException {
        if (aVar instanceof j) {
            byte[] bArrA = ((j) aVar).a();
            if (bArrA.length == 16) {
                this.e = a(z, bArrA);
                return;
            }
            throw new IllegalArgumentException("SM4 requires a 128 bit key");
        }
        throw new IllegalArgumentException("invalid parameter passed to SM4 init - " + aVar.getClass().getName());
    }

    public int a(byte[] bArr, int i, byte[] bArr2, int i2) throws d, IllegalStateException {
        if (this.e != null) {
            if (i + 16 <= bArr.length) {
                if (i2 + 16 <= bArr2.length) {
                    this.d[0] = e.a(bArr, i);
                    this.d[1] = e.a(bArr, i + 4);
                    this.d[2] = e.a(bArr, i + 8);
                    this.d[3] = e.a(bArr, i + 12);
                    for (int i3 = 0; i3 < 32; i3 += 4) {
                        int[] iArr = this.d;
                        iArr[0] = a(iArr, this.e[i3]);
                        int[] iArr2 = this.d;
                        iArr2[1] = b(iArr2, this.e[i3 + 1]);
                        int[] iArr3 = this.d;
                        iArr3[2] = c(iArr3, this.e[i3 + 2]);
                        int[] iArr4 = this.d;
                        iArr4[3] = d(iArr4, this.e[i3 + 3]);
                    }
                    e.a(this.d[3], bArr2, i2);
                    e.a(this.d[2], bArr2, i2 + 4);
                    e.a(this.d[1], bArr2, i2 + 8);
                    e.a(this.d[0], bArr2, i2 + 12);
                    return 16;
                }
                throw new h("output buffer too short");
            }
            throw new d("input buffer too short");
        }
        throw new IllegalStateException("SM4 not initialised");
    }
}
