package com.bytedance.sdk.component.adexpress.r;

import com.bytedance.sdk.component.utils.vl;
import com.umeng.analytics.pro.ei;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static final byte[] j = {-119, 80, 78, 71, ei.k, 10, 26, 10};
    private static final byte[] xt = {97, 99, 84, 76};

    public static boolean j(byte[] bArr) {
        try {
            if (!j(bArr, j)) {
                return false;
            }
            int i = 8;
            while (i >= 0) {
                if (i + 12 > bArr.length) {
                    break;
                }
                int iJ = j(bArr, i);
                int i2 = i + 4;
                byte[] bArr2 = new byte[4];
                System.arraycopy(bArr, i2, bArr2, 0, 4);
                int i3 = i2 + 4;
                if (Arrays.equals(bArr2, xt)) {
                    return true;
                }
                i = i3 + iJ + 4;
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return false;
    }

    private static boolean j(byte[] bArr, byte[] bArr2) {
        if (bArr.length < bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr2.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    private static int j(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
