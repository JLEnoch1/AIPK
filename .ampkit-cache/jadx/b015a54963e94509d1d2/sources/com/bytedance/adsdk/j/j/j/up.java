package com.bytedance.adsdk.j.j.j;

import android.text.TextUtils;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class up {
    int ae;
    int m;
    int r;
    int up;

    up() {
    }

    static int j(String str) {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return -1159790593;
        }
        return ((str.charAt(3) & 255) << 24) | (str.charAt(0) & 255) | ((str.charAt(1) & 255) << 8) | ((str.charAt(2) & 255) << 16);
    }

    void j(com.bytedance.adsdk.j.j.xt.j jVar) throws IOException {
    }

    void xt(com.bytedance.adsdk.j.j.xt.j jVar) throws IOException {
        int iR = jVar.r();
        j(jVar);
        int iR2 = iR - jVar.r();
        int i = this.r;
        if (iR2 > i) {
            throw new IOException("Out of chunk area");
        }
        if (iR2 < i) {
            jVar.j(i - iR2);
        }
    }
}
