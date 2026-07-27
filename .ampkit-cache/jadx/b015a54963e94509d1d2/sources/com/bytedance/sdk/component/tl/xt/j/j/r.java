package com.bytedance.sdk.component.tl.xt.j.j;

import com.bytedance.sdk.component.tl.j.up;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private static String j = "com.bytedance.openadsdk";
    private static String xt = "content://" + j + ".TTMultiProvider";

    public static String j(up upVar) {
        if (upVar.getContext() != null) {
            j = upVar.getContext().getPackageName();
            xt = "content://" + j + ".TTMultiProvider";
        }
        return xt;
    }
}
