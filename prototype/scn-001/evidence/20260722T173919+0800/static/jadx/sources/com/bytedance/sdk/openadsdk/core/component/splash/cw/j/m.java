package com.bytedance.sdk.openadsdk.core.component.splash.cw.j;

/* JADX INFO: loaded from: classes3.dex */
public class m extends j {
    private long ae;
    private long g;
    private long m;
    private com.bytedance.sdk.openadsdk.core.tj.j r;
    private long tl;
    private boolean up;

    public m(com.bytedance.sdk.openadsdk.core.tj.j jVar, boolean z) {
        this.r = jVar;
        if (jVar != null && jVar.xt() != null && !this.r.xt().isEmpty()) {
            this.xt = this.r.xt().get(0);
        }
        this.up = z;
    }

    public long ae() {
        return this.ae;
    }

    public void cw(long j) {
        this.ae = j;
    }

    public long g() {
        return this.g;
    }

    public long m() {
        return this.m;
    }

    public com.bytedance.sdk.openadsdk.core.tj.j r() {
        return this.r;
    }

    public long tl() {
        return this.tl;
    }

    public boolean up() {
        return this.up;
    }

    public void xt(long j) {
        this.m = j;
    }

    public void r(long j) {
        this.tl = j;
    }

    public void up(long j) {
        this.g = j;
    }
}
