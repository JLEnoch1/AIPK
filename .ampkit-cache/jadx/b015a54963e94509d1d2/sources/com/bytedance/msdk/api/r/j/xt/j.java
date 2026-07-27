package com.bytedance.msdk.api.r.j.xt;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private int j;
    private String xt;

    public j(int i, String str) {
        this.j = i;
        this.xt = str;
    }

    public int j() {
        return this.j;
    }

    public String toString() {
        return "GMCustomAdError{mCode=" + this.j + ", mMessage='" + this.xt + "'}";
    }

    @Nullable
    public String xt() {
        return this.xt;
    }
}
