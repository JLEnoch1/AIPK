package com.baidu.baidusec;

/* JADX INFO: loaded from: classes.dex */
public class SecLib {
    static {
        System.loadLibrary("baidusec");
    }

    public static int e(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return -2;
        }
        int length = bArr.length;
        byte b2 = (byte) (length % 16);
        byte b3 = b2 != 0 ? (byte) (16 - b2) : (byte) 16;
        int i = length + b3;
        if (bArr2.length < i) {
            return -1;
        }
        System.arraycopy(bArr, 0, bArr2, 0, length);
        for (int i2 = 0; i2 < b3; i2++) {
            bArr2[length + i2] = b3;
        }
        int iWbenc = wbenc(bArr2, 0, i);
        return iWbenc < 0 ? iWbenc : i;
    }

    public static int i(byte[] bArr, byte[] bArr2) {
        return wbmm(bArr, bArr2);
    }

    private static native int wbenc(byte[] bArr, int i, int i2);

    private static native int wbmm(byte[] bArr, byte[] bArr2);
}
