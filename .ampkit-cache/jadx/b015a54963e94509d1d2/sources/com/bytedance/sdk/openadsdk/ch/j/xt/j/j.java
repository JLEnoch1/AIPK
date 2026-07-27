package com.bytedance.sdk.openadsdk.ch.j.xt.j;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.i.cw.xt.jy;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private final Function<SparseArray<Object>, Object> j;

    public j(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public void j(View view, jy jyVar) {
        SparseArray sparseArray = new SparseArray(4);
        sparseArray.put(0, view);
        sparseArray.put(1, jyVar);
        sparseArray.put(-99999987, 141101);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void xt(View view, jy jyVar) {
        SparseArray sparseArray = new SparseArray(4);
        sparseArray.put(0, view);
        sparseArray.put(1, jyVar);
        sparseArray.put(-99999987, 141102);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(jy jyVar) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, jyVar);
        sparseArray.put(-99999987, 141103);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
