package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class az {
    private double ae;
    private int cw;
    private int j;
    private double m;
    private double r;
    private String up;
    private String xt;

    public double ae() {
        return this.ae;
    }

    public int cw() {
        return this.cw;
    }

    public int j() {
        return this.j;
    }

    public double m() {
        return this.m;
    }

    public double r() {
        return this.r;
    }

    public boolean tl() {
        return !TextUtils.isEmpty(this.up);
    }

    public String up() {
        return this.up;
    }

    public String xt() {
        return this.xt;
    }

    public void cw(double d) {
        this.ae = d;
    }

    public void j(int i) {
        this.j = i;
    }

    public void xt(int i) {
        this.cw = i;
    }

    public void j(String str) {
        this.xt = str;
    }

    public void xt(String str) {
        this.up = str;
    }

    public void j(double d) {
        this.r = d;
    }

    public void xt(double d) {
        this.m = d;
    }
}
