package com.bytedance.sdk.component.cw.xt;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    long ae;
    long cw;
    long j = System.currentTimeMillis();
    long m;
    long r;
    long up;
    long xt;

    public long ae() {
        return this.up;
    }

    public void cw() {
        this.up = System.currentTimeMillis();
    }

    public long g() {
        return this.ae;
    }

    public void j() {
        this.cw = System.currentTimeMillis();
    }

    public long m() {
        return this.r;
    }

    public long oq() {
        return this.xt;
    }

    public void qv() {
        this.xt = System.currentTimeMillis();
    }

    public long r() {
        return this.j;
    }

    public long tl() {
        return this.m;
    }

    public String toString() {
        return "RequestHttpTime{requestBuildTs=" + this.j + ", asyncCallExecTs=" + this.xt + ", requestStartExecTs=" + this.cw + ", requestConnectStartTs=" + this.r + ", requestConnectFinishTs=" + this.up + ", reqCallServerStartTs=" + this.m + ", reqCallServerFinishTs=" + this.ae + '}';
    }

    public long up() {
        return this.cw;
    }

    public void xt() {
        this.r = System.currentTimeMillis();
    }

    public void j(long j) {
        this.m = j;
    }

    public void xt(long j) {
        this.ae = j;
    }
}
