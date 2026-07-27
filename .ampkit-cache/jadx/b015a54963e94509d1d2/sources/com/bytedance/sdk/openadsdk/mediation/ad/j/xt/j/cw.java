package com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j;

import android.util.SparseArray;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    private final Function<SparseArray<Object>, Object> j;

    public cw(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public String cw() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 267003);
        sparseArray.put(-99999985, String.class);
        return (String) this.j.apply(sparseArray);
    }

    public String j() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 267001);
        sparseArray.put(-99999985, String.class);
        return (String) this.j.apply(sparseArray);
    }

    public String r() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 267004);
        sparseArray.put(-99999985, String.class);
        return (String) this.j.apply(sparseArray);
    }

    public String xt() {
        SparseArray sparseArray = new SparseArray(2);
        sparseArray.put(-99999987, 267002);
        sparseArray.put(-99999985, String.class);
        return (String) this.j.apply(sparseArray);
    }
}
