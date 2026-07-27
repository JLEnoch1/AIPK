package com.bytedance.sdk.openadsdk.core.rn;

import android.annotation.SuppressLint;
import com.bytedance.sdk.component.ae.r;

/* JADX INFO: loaded from: classes3.dex */
public final class h {
    private static volatile boolean j = false;

    static class j {

        @SuppressLint({"StaticFieldLeak"})
        static final r.j j = h.r();
    }

    public static com.bytedance.sdk.component.r.j.xt j(String str) {
        return j.j.j(xt(str)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static r.j r() {
        com.bytedance.sdk.openadsdk.core.p.oq oqVarXt = com.bytedance.sdk.openadsdk.core.v.xt();
        oqVarXt.xc();
        return new r.j().j(com.bytedance.sdk.openadsdk.core.v.getContext()).j(1).xt(oqVarXt.vu()).j(j);
    }

    public static int xt() {
        return 3;
    }

    private static String xt(String str) {
        if (j || com.bytedance.sdk.component.utils.i.j(com.bytedance.sdk.openadsdk.core.v.getContext())) {
            return str;
        }
        return str + com.bytedance.sdk.component.utils.i.xt(com.bytedance.sdk.openadsdk.core.v.getContext());
    }

    public static void j() {
        j = true;
    }
}
