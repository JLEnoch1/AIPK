package com.bytedance.sdk.openadsdk.i;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private final SparseArray<Object> j = new SparseArray<>();

    private up() {
    }

    public static up j() {
        return new up();
    }

    public SparseArray<Object> xt() {
        return this.j;
    }

    public up j(int i) {
        this.j.put(-999900, Integer.valueOf(i));
        return this;
    }

    public up j(String str) {
        this.j.put(-999901, str);
        return this;
    }

    public up j(boolean z) {
        this.j.put(-999903, Boolean.valueOf(z));
        return this;
    }

    public up j(SparseArray<Object> sparseArray) {
        this.j.put(-999902, sparseArray);
        return this;
    }
}
