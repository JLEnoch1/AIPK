package com.bytedance.msdk.core.j.j.xt.j.m;

import android.util.SparseArray;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private Function<SparseArray<Object>, Object> j;

    public xt(Function<SparseArray<Object>, Object> function) {
        this.j = function;
    }

    public int j() {
        if (this.j == null) {
            return -998;
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40005);
        sparseArray.put(-99999985, Integer.class);
        return ((Integer) this.j.apply(sparseArray)).intValue();
    }

    public String xt() {
        if (this.j == null) {
            return "adn no msg";
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 40006);
        sparseArray.put(-99999985, String.class);
        return (String) this.j.apply(sparseArray);
    }
}
