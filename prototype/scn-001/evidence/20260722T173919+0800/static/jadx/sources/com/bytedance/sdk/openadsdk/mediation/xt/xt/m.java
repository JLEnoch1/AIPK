package com.bytedance.sdk.openadsdk.mediation.xt.xt;

import android.util.SparseArray;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private final Function<SparseArray<Object>, Object> j;

    public m(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public void j() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 270032);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(cw cwVar) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, cwVar);
        sparseArray.put(-99999987, 270033);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
