package com.bytedance.sdk.openadsdk.core.wq;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.h;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    private final Function<SparseArray<Object>, Object> j;
    private xt xt;

    public cw(Function<SparseArray<Object>, Object> function) {
        this.j = function;
    }

    public void j(xt xtVar) {
        this.xt = xtVar;
    }

    public void j(int i, SparseArray<Object> sparseArray) {
        xt xtVar;
        if (o95.i(sparseArray).k().booleanValue(-999903) && i == 8001 && (xtVar = this.xt) != null) {
            xtVar.j(true);
        } else if (this.j != null) {
            this.j.apply(com.bytedance.sdk.openadsdk.i.cw.r.j(h.xt) ? com.bytedance.sdk.openadsdk.i.r.j(sparseArray).j(i).j(Void.class).xt() : com.bytedance.sdk.openadsdk.i.r.j().j(i).j(Void.class).j(-99999979, sparseArray).xt());
        }
    }
}
