package com.bytedance.sdk.openadsdk.f.j.xt.j;

import android.util.SparseArray;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private final Function<SparseArray<Object>, Object> j;

    public j(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public void j() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 171102);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void xt() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 171101);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
