package com.bytedance.sdk.openadsdk.kt.j.xt.j;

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
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 244101);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void xt() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 244103);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(int i, String str, boolean z) {
        SparseArray sparseArray = new SparseArray(5);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(2, Boolean.valueOf(z));
        sparseArray.put(-99999987, 244102);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
