package com.bytedance.sdk.component.utils;

import com.umeng.analytics.pro.ei;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static final int ae;
    private static final byte[] cw;
    private static final byte[] j;
    private static final byte[] m;
    private static final byte[] r;
    private static final byte[] up;
    private static final byte[] xt;

    static {
        byte[] bArr = {-1, -40, -1};
        j = bArr;
        byte[] bArr2 = {-119, 80, 78, 71, ei.k, 10, 26, 10};
        xt = bArr2;
        byte[] bArr3 = {0, 0, 1, 0};
        cw = bArr3;
        byte[] bArrJ = j("BM");
        r = bArrJ;
        up = j("GIF87a");
        m = j("GIF89a");
        ae = ((Integer) Collections.max(Arrays.asList(Integer.valueOf(bArr.length), Integer.valueOf(bArr2.length), Integer.valueOf(bArr3.length), Integer.valueOf(bArrJ.length), 6))).intValue();
    }

    private static boolean cw(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = xt;
        return length >= bArr2.length && j(bArr, bArr2);
    }

    public static int j() {
        return ae;
    }

    private static boolean m(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = cw;
        return length >= bArr2.length && j(bArr, bArr2);
    }

    private static boolean r(byte[] bArr) {
        return (bArr.length >= 6 && j(bArr, up)) || j(bArr, m);
    }

    private static boolean up(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = r;
        return length >= bArr2.length && j(bArr, bArr2);
    }

    private static boolean xt(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = j;
        return length >= bArr2.length && j(bArr, bArr2);
    }

    public static final String j(byte[] bArr) {
        return xt(bArr) ? "jpeg" : cw(bArr) ? "png" : r(bArr) ? "gif" : up(bArr) ? "bmp" : m(bArr) ? "ico" : "other";
    }

    private static boolean j(byte[] bArr, byte[] bArr2) {
        return j(bArr, bArr2, 0);
    }

    private static boolean j(byte[] bArr, byte[] bArr2, int i) {
        if (bArr2.length + i > bArr.length) {
            return false;
        }
        for (int i2 = 0; i2 < bArr2.length; i2++) {
            if (bArr[i + i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }

    private static byte[] j(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("ASCII not found!", e);
        }
    }
}
