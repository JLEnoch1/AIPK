package com.bytedance.sdk.openadsdk.tj.j.xt.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.i.cw.xt.az;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class ae {
    private final Function<SparseArray<Object>, Object> j;

    public ae(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public void j(int i, String str) {
        SparseArray sparseArray = new SparseArray(4);
        sparseArray.put(0, Integer.valueOf(i));
        sparseArray.put(1, str);
        sparseArray.put(-99999987, 124101);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void xt(az azVar) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, azVar);
        sparseArray.put(-99999987, 124103);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j(az azVar) {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(0, azVar);
        sparseArray.put(-99999987, 124102);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }

    public void j() {
        SparseArray sparseArray = new SparseArray(3);
        sparseArray.put(-99999987, 124104);
        sparseArray.put(-99999985, Void.class);
        this.j.apply(sparseArray);
    }
}
