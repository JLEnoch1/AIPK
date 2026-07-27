package com.bytedance.msdk.api;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private String cw;
    private String j;
    private String m;
    private String r;
    private int up;
    private String xt;

    @Nullable
    public String cw() {
        return this.xt;
    }

    @Nullable
    public String j() {
        return this.r;
    }

    @Nullable
    public String m() {
        return this.m;
    }

    @Nullable
    public String r() {
        return this.cw;
    }

    public String toString() {
        return "{mediationRit='" + this.j + "', adnName='" + this.xt + "', customAdnName='" + this.cw + "', adType='" + this.r + "', errCode=" + this.up + ", errMsg=" + this.m + '}';
    }

    public int up() {
        return this.up;
    }

    @Nullable
    public String xt() {
        return this.j;
    }

    public xt cw(String str) {
        this.xt = str;
        return this;
    }

    public xt j(String str) {
        this.r = str;
        return this;
    }

    public xt r(String str) {
        this.cw = str;
        return this;
    }

    public xt up(String str) {
        this.m = str;
        return this;
    }

    public xt xt(String str) {
        this.j = str;
        return this;
    }

    public xt j(int i) {
        this.up = i;
        return this;
    }
}
