package com.bytedance.msdk.core.oq;

/* JADX INFO: loaded from: classes2.dex */
public class up implements Comparable<up> {
    private int cw;
    private String j;
    private int r;
    private double xt;

    public up(String str, double d, int i, int i2) {
        this.j = str;
        this.xt = d;
        this.cw = i;
        this.r = i2;
    }

    public int cw() {
        return this.cw;
    }

    public String j() {
        return this.j;
    }

    public int r() {
        return this.r;
    }

    public String toString() {
        return "{mCsjRitId:" + this.j + ",mEcpm:" + this.xt + ",mLoadSort:" + this.cw + ",mShowSort:" + this.r + "}";
    }

    public double xt() {
        return this.xt;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(up upVar) {
        if (upVar == null) {
            return 1;
        }
        if (this.xt > upVar.xt()) {
            return -1;
        }
        if (this.xt < upVar.xt() || this.cw > upVar.cw()) {
            return 1;
        }
        if (this.cw < upVar.cw()) {
            return -1;
        }
        if (this.r > upVar.r()) {
            return 1;
        }
        return this.r < upVar.r() ? -1 : 0;
    }
}
