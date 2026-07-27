package com.bytedance.sdk.gromore.j.j.r;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class jy extends com.bytedance.sdk.openadsdk.i.cw.xt.vl {
    private int cw;
    private String j;
    private int xt;

    public jy(String str) {
        this.j = str;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
    public String cw() {
        return !TextUtils.isEmpty(this.j) ? this.j : "";
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
    public int j() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
    public double r() {
        return 0.0d;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
    public boolean up() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
    public int xt() {
        return this.xt;
    }

    public jy(String str, int i, int i2) {
        this.j = str;
        this.xt = i;
        this.cw = i2;
    }
}
