package com.bytedance.adsdk.j.j.xt;

import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class j extends up {
    private static ThreadLocal<byte[]> xt = new ThreadLocal<>();

    public j(m mVar) {
        super(mVar);
    }

    protected static byte[] j() {
        byte[] bArr = xt.get();
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[4];
        xt.set(bArr2);
        return bArr2;
    }

    public short a_() throws IOException {
        byte[] bArrJ = j();
        j(bArrJ, 0, 2);
        return (short) (((bArrJ[0] & 255) << 8) | (bArrJ[1] & 255));
    }

    public int b_() throws IOException {
        byte[] bArrJ = j();
        j(bArrJ, 0, 4);
        return ((bArrJ[3] & 255) << 24) | (bArrJ[0] & 255) | ((bArrJ[1] & 255) << 8) | ((bArrJ[2] & 255) << 16);
    }

    public int xt() throws IOException {
        byte[] bArrJ = j();
        j(bArrJ, 0, 4);
        return ((bArrJ[0] & 255) << 24) | (bArrJ[3] & 255) | ((bArrJ[2] & 255) << 8) | ((bArrJ[1] & 255) << 16);
    }

    public boolean j(String str) throws IOException {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return false;
        }
        int iB_ = b_();
        for (int i = 0; i < 4; i++) {
            if (((iB_ >> (i * 8)) & 255) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}
