package com.bytedance.pangle.util.xt.xt;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private int ae;
    private long g;
    private int j;
    private int m;
    private String tl;
    private int up;
    private long xt = 0;
    private long cw = 0;
    private long r = 0;
    private final long oq = 30;

    public long ae() {
        return this.xt;
    }

    public long cw() {
        return r() + xt();
    }

    public long g() {
        return this.r;
    }

    public int j() {
        return this.j;
    }

    public long jy() {
        return this.g;
    }

    public int m() {
        return this.ae;
    }

    public int oq() {
        return this.up;
    }

    public int qv() {
        return this.m;
    }

    public long r() {
        return ((long) this.up) + 30 + ((long) this.ae);
    }

    public long tl() {
        return this.cw;
    }

    public long up() {
        return 28L;
    }

    public String vl() {
        return this.tl;
    }

    public long xt() {
        long j = this.cw;
        return j > 0 ? j : this.r;
    }

    public void cw(long j) {
        this.r = j;
    }

    public void j(int i) {
        this.j = i;
    }

    public void r(int i) {
        this.m = i;
    }

    public void cw(int i) {
        this.up = i;
    }

    public void j(long j) {
        this.xt = j;
    }

    public void r(long j) {
        this.g = j;
    }

    public void xt(int i) {
        this.ae = i;
    }

    public void j(String str) {
        this.tl = str;
    }

    public void xt(long j) {
        this.cw = j;
    }
}
