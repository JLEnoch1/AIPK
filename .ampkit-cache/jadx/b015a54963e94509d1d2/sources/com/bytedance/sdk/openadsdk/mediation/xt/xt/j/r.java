package com.bytedance.sdk.openadsdk.mediation.xt.xt.j;

import android.util.SparseArray;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private final Function<SparseArray<Object>, Object> j;

    public r(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public void j(int i) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(-99999987, 270025);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
