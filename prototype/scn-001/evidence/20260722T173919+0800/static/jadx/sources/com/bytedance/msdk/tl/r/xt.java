package com.bytedance.msdk.tl.r;

import android.util.SparseArray;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static Function<SparseArray<Object>, Object> j;

    public static void j(Function<SparseArray<Object>, Object> function) {
        j = function;
    }

    private static void xt(com.bytedance.msdk.up.j jVar, boolean z) {
        if (j != null) {
            com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j();
            if (z) {
                rVarJ.j(10002).j(Void.class);
                rVarJ.j(20003, jVar.cw());
                j.apply(rVarJ.xt());
            } else {
                rVarJ.j(10002).j(Void.class);
                rVarJ.j(20002, jVar.cw());
                j.apply(rVarJ.xt());
            }
        }
    }

    public static void j(com.bytedance.msdk.up.j jVar, boolean z) {
        if (jVar != null && com.bytedance.msdk.core.j.qv().ch()) {
            xt(jVar, z);
        }
    }
}
