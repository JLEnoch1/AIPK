package com.bytedance.sdk.openadsdk.mediation.xt.xt.j;

import android.os.Bundle;
import android.util.SparseArray;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends com.bytedance.sdk.openadsdk.x.j.xt.j.j {
    private final Function<SparseArray<Object>, Object> j;

    public xt(Function<SparseArray<Object>, Object> function) {
        super(function);
        this.j = function == null ? o95.d : function;
    }

    public void ae() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 131108);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(int i, String str) {
        SparseArray sparseArray = new SparseArray(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 131106);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void m() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 131107);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void tl() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 131109);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(Bundle bundle) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, bundle);
        sparseArray.put(-99999987, 131110);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
