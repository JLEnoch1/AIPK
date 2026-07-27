package com.bytedance.msdk.api.r.j;

import android.util.SparseArray;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static com.bytedance.msdk.api.j.xt j(int i, com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar, Function<SparseArray<Object>, Object> function) {
        if (jVar == null) {
            return null;
        }
        com.bytedance.msdk.core.qv.j.j().j(function);
        return new com.bytedance.msdk.api.j.xt(i, jVar.h());
    }
}
