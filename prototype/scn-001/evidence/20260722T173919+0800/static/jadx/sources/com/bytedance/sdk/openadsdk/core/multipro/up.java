package com.bytedance.sdk.openadsdk.core.multipro;

import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    public static String j = "com.bytedance.openadsdk";
    public static String xt = "content://" + j + ".TTMultiProvider";

    static {
        j();
    }

    public static void j() {
        if (v.getContext() != null) {
            j = v.getContext().getPackageName();
            xt = "content://" + j + ".TTMultiProvider";
        }
    }
}
