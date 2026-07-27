package com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j;

import android.util.SparseArray;
import android.view.View;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    private final Function<SparseArray<Object>, Object> j;

    public xt(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public View j(com.bytedance.sdk.openadsdk.mediation.ad.j.xt.xt.j jVar) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, jVar);
        sparseArray.put(-99999987, 266013);
        sparseArray.put(-99999985, View.class);
        return (View) this.j.apply(sparseArray);
    }
}
