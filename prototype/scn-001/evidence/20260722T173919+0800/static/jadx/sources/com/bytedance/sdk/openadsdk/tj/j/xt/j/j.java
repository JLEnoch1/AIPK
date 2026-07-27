package com.bytedance.sdk.openadsdk.tj.j.xt.j;

import android.util.SparseArray;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private final Function<SparseArray<Object>, Object> j;

    public j(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, xtVar);
        sparseArray.put(-99999987, 114102);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void xt(com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, xtVar);
        sparseArray.put(-99999987, 114104);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.xt.j jVar) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, jVar);
        sparseArray.put(-99999987, 114103);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar, com.bytedance.sdk.openadsdk.i.cw.xt.j jVar) {
        SparseArray sparseArray = new SparseArray(4);
        sparseArray.put(0, xtVar);
        sparseArray.put(1, jVar);
        sparseArray.put(-99999987, 114105);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
