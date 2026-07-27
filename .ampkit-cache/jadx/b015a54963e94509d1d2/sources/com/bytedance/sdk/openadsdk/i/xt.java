package com.bytedance.sdk.openadsdk.i;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public class xt<E> extends SparseArray<E> {
    private final SparseArray<Object> j;

    public xt(SparseArray<Object> sparseArray) {
        this.j = sparseArray;
    }

    @Override // android.util.SparseArray
    public boolean contains(int i) {
        if (super.contains(i)) {
            return true;
        }
        SparseArray<Object> sparseArray = this.j;
        return sparseArray != null && sparseArray.indexOfKey(i) >= 0;
    }

    @Override // android.util.SparseArray
    public E get(int i, E e) {
        Object obj;
        E e2 = (E) super.get(i, null);
        if (e2 != null) {
            return e2;
        }
        SparseArray<Object> sparseArray = this.j;
        if (sparseArray != null && (obj = sparseArray.get(i, null)) != null) {
            e2 = (E) obj;
        }
        return e2 != null ? e2 : e;
    }

    public SparseArray<Object> j() {
        return this.j;
    }
}
