package com.bytedance.sdk.component.cw.j;

import com.netease.nimlib.sdk.ResponseCode;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
final class tj {
    public static final Charset j = Charset.forName("UTF-8");

    public static int j(int i) {
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    public static short j(short s) {
        int i = s & ResponseCode.RES_UNKNOWN;
        return (short) (((i & 255) << 8) | ((65280 & i) >>> 8));
    }

    public static void j(long j2, long j3, long j4) {
        if ((j3 | j4) < 0 || j3 > j2 || j2 - j3 < j4) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4)));
        }
    }

    private static <T extends Throwable> void xt(Throwable th) throws Throwable {
        throw th;
    }

    public static void j(Throwable th) throws Throwable {
        xt(th);
    }

    public static boolean j(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }
}
