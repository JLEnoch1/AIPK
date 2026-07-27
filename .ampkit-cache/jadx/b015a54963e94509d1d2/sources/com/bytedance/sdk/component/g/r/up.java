package com.bytedance.sdk.component.g.r;

import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private static boolean j = false;
    private static int xt = 4;

    public static boolean j() {
        return j;
    }

    public static void j(String str, String str2) {
        if (j && str2 != null && xt <= 4) {
            vl.j(vl.r(str), str2);
        }
    }
}
