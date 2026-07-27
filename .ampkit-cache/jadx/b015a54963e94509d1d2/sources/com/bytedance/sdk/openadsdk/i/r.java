package com.bytedance.sdk.openadsdk.i;

import android.util.SparseArray;
import defpackage.ua5;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    private final SparseArray<Object> j;

    private r() {
        this.j = new SparseArray<>();
    }

    public static r j() {
        return new r();
    }

    public SparseArray<Object> xt() {
        return this.j;
    }

    public static r j(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
        }
        return new r(sparseArray);
    }

    public r(SparseArray<Object> sparseArray) {
        this.j = ua5.a().c() < 6803 ? new xt(sparseArray) : sparseArray;
    }

    public r j(int i) {
        this.j.put(-99999987, Integer.valueOf(i));
        return this;
    }

    public r j(Class<?> cls) {
        this.j.put(-99999985, cls);
        return this;
    }

    public r j(int i, Object obj) {
        this.j.put(i, obj);
        return this;
    }
}
