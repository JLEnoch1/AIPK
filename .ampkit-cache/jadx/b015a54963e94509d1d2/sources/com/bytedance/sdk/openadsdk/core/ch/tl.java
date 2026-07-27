package com.bytedance.sdk.openadsdk.core.ch;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public class tl {
    private SparseArray<Object> cw;
    private int j;
    private com.bytedance.sdk.openadsdk.i.j xt;

    public tl(SparseArray<Object> sparseArray, int i) {
        this.j = i;
        this.cw = sparseArray != null ? sparseArray : new SparseArray<>();
        this.xt = new com.bytedance.sdk.openadsdk.i.j(sparseArray);
    }

    public com.bytedance.sdk.openadsdk.i.j cw() {
        return this.xt;
    }

    public int getType() {
        return this.j;
    }

    public SparseArray<Object> r() {
        return this.cw;
    }

    public void setResult(SparseArray<Object> sparseArray) {
        this.xt = new com.bytedance.sdk.openadsdk.i.j(sparseArray);
    }
}
