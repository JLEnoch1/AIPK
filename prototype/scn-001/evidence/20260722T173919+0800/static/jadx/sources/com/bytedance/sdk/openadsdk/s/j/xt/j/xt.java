package com.bytedance.sdk.openadsdk.s.j.xt.j;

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

    public void j(View view, int i) {
        SparseArray sparseArray = new SparseArray(4);
        sparseArray.put(0, view);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(-99999987, 151101);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void xt(View view, int i) {
        SparseArray sparseArray = new SparseArray(4);
        sparseArray.put(0, view);
        sparseArray.put(1, Integer.valueOf(i));
        sparseArray.put(-99999987, 151102);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(View view, String str, int i) {
        SparseArray sparseArray = new SparseArray(5);
        sparseArray.put(0, view);
        sparseArray.put(1, str);
        sparseArray.put(2, Integer.valueOf(i));
        sparseArray.put(-99999987, 151103);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(View view, float f, float f2) {
        SparseArray sparseArray = new SparseArray(5);
        sparseArray.put(0, view);
        sparseArray.put(1, Float.valueOf(f));
        sparseArray.put(2, Float.valueOf(f2));
        sparseArray.put(-99999987, 151104);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
