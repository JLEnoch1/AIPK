package com.bytedance.sdk.openadsdk.core.multipro;

import com.bytedance.sdk.openadsdk.core.rn.h;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    public static boolean j;
    public static boolean xt;

    static class j {
        static final com.bytedance.sdk.component.r.j.xt j = h.j("sp_multi_info");
    }

    public static boolean cw() {
        if (!xt) {
            j = j.j.xt("is_support_multi_process", false);
            xt = true;
        }
        return j;
    }

    public static void j() {
        if (!xt) {
            j.j.j("is_support_multi_process", true);
        }
        j = true;
        xt = true;
    }

    public static void xt() {
        if (xt) {
            j.j.j("is_support_multi_process", false);
        }
        j = false;
    }
}
