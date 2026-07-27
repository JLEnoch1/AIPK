package com.bytedance.sdk.openadsdk.cw;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.cw.j;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements j.InterfaceC0377j {
    private Function<SparseArray<Object>, Object> j;

    public xt(Function<SparseArray<Object>, Object> function) {
        this.j = function;
    }

    @Override // com.bytedance.sdk.openadsdk.cw.j.InterfaceC0377j
    public void j() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 0);
        Function<SparseArray<Object>, Object> function = this.j;
        if (function != null) {
            function.apply(sparseArray);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.cw.j.InterfaceC0377j
    public void xt() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(-99999987, 1);
        Function<SparseArray<Object>, Object> function = this.j;
        if (function != null) {
            function.apply(sparseArray);
        }
    }
}
