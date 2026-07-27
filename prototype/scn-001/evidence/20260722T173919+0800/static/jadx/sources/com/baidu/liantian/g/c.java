package com.baidu.liantian.g;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long[] f3945a = new long[256];

    static {
        for (int i = 0; i < 256; i++) {
            long j = i;
            for (int i2 = 0; i2 < 8; i2++) {
                j = (j >> 1) ^ ((((int) j) & 1) != 0 ? -7661587058870466123L : 0L);
            }
            try {
                f3945a[i] = j;
            } catch (Throwable unused) {
                e.a();
                return;
            }
        }
    }

    public static String a(String str) {
        long j;
        if (str == null || str.length() == 0) {
            j = 0;
        } else {
            byte[] bArr = new byte[str.length() * 2];
            int i = 0;
            for (char c2 : str.toCharArray()) {
                int i2 = i + 1;
                bArr[i] = (byte) (c2 & 255);
                i = i2 + 1;
                bArr[i2] = (byte) (c2 >> '\b');
            }
            j = -1;
            for (byte b2 : bArr) {
                j = (j >> 8) ^ f3945a[(((int) j) ^ b2) & 255];
            }
        }
        return Long.toHexString(j);
    }
}
