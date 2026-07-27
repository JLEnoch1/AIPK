package com.bytedance.msdk.api.xt;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends com.bytedance.msdk.api.j {
    private String m;
    private String up;

    public xt(int i, String str, String str2, String str3) {
        super(i, str);
        this.up = str2;
        this.m = str3;
    }

    @Nullable
    public String j() {
        return this.up;
    }

    @Nullable
    public String xt() {
        return this.m;
    }
}
