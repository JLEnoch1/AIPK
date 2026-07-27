package com.bytedance.sdk.openadsdk.core.live.up;

import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.h;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private static com.bytedance.sdk.component.r.j.xt j;

    public static boolean cw(String str) {
        xt();
        com.bytedance.sdk.component.r.j.xt xtVar = j;
        return (xtVar != null ? xtVar.xt("live_init_".concat(String.valueOf(str)), 0) : 0) < 5;
    }

    public static void j(String str) {
        xt();
        try {
            com.bytedance.sdk.component.r.j.xt xtVar = j;
            if (xtVar != null) {
                j.j("live_init_".concat(String.valueOf(str)), xtVar.xt("live_init_".concat(String.valueOf(str)), 0) + 1);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static void r(String str) {
        j();
        xt(str);
    }

    private static void xt() {
        if (j == null) {
            j = h.j("csj_live");
        }
    }

    public static void xt(String str) {
        xt();
        try {
            com.bytedance.sdk.component.r.j.xt xtVar = j;
            if (xtVar != null) {
                xtVar.j("live_init_".concat(String.valueOf(str)), 0);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static void j() {
        try {
            Function<SparseArray<Object>, Object> functionM = oq.i().m(4);
            if (functionM != null) {
                functionM.apply(com.bytedance.sdk.openadsdk.i.r.j().j(100).j(Void.class).j(0, "com.byted.live.lite").xt());
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }
}
