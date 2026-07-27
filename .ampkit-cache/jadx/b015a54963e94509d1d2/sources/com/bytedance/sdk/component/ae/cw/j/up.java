package com.bytedance.sdk.component.ae.cw.j;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    public static String j = "com.bytedance.openadsdk";
    public static String xt = "content://" + j + ".TTMultiProvider";

    static {
        j();
    }

    public static void j() {
        Context context = xt.getContext();
        if (context != null) {
            j = context.getPackageName();
            xt = "content://" + j + ".TTMultiProvider";
        }
    }
}
