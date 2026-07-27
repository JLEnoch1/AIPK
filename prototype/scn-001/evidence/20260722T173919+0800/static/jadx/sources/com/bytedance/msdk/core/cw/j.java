package com.bytedance.msdk.core.cw;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private double cw;
    private double j;
    private int m;
    private String oq;
    private String qv;
    private double r;
    private String up;
    private double xt;
    private int ae = 0;
    private int tl = 0;
    private int g = 0;

    public j(double d, double d2, double d3, double d4, int i, String str) {
        this.j = d;
        this.xt = d2;
        this.cw = d3;
        this.r = d4;
        this.up = str;
        this.m = i;
    }

    private boolean r() {
        return j(this.j, this.cw);
    }

    private boolean up() {
        return j(this.xt, this.r);
    }

    public double cw() {
        return this.xt;
    }

    public boolean j() {
        return r();
    }

    public String toString() {
        return "adnName = " + this.oq + " adnRit = " + this.qv + ", send = " + this.ae + ", fill = " + this.tl + ", show = " + this.g + " localSsr = " + this.j + ", serviceSsr = " + this.cw + ", localSrr = " + this.xt + ", serviceSrr = " + this.r + ", opt = " + this.up + ", condition = " + this.m + ", compareBehaviorSsr = " + r() + ", compareBehaviorSrr = " + up() + ", checkBehaviorRule = " + j();
    }

    public double xt() {
        return this.j;
    }

    private boolean j(double d, double d2) {
        String str = this.up;
        str.hashCode();
        switch (str) {
            case "1":
                if (d > d2) {
                }
                break;
            case "2":
                if (d < d2) {
                }
                break;
            case "3":
                if (d >= d2) {
                }
                break;
            case "4":
                if (d <= d2) {
                }
                break;
            case "5":
                if (d == d2) {
                }
                break;
        }
        return true;
    }

    public void cw(int i) {
        this.g = i;
    }

    public void xt(int i) {
        this.tl = i;
    }

    public void j(int i) {
        this.ae = i;
    }

    public void xt(String str) {
        this.qv = str;
    }

    public void j(String str) {
        this.oq = str;
    }
}
