package com.bytedance.sdk.openadsdk.mediation.xt.xt;

import android.util.SparseArray;
import defpackage.o95;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private Function<SparseArray<Object>, Object> j;

    public up(Function<SparseArray<Object>, Object> function) {
        this.j = function == null ? o95.d : function;
    }

    public List<String> cw() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 271046);
        sparseArray.put(-99999985, List.class);
        return (List) this.j.apply(sparseArray);
    }

    public int j() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 271044);
        sparseArray.put(-99999985, Integer.TYPE);
        return ((Integer) this.j.apply(sparseArray)).intValue();
    }

    public j xt() {
        Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(271045).j(SparseArray.class).xt());
        if (objApply instanceof SparseArray) {
            return new j((SparseArray) objApply);
        }
        return null;
    }
}
