package com.bytedance.sdk.openadsdk.core.component.reward.up;

import com.bytedance.sdk.openadsdk.core.component.reward.xt.m;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    private int cw;
    private final int j;
    private final m r;
    private final com.bytedance.sdk.openadsdk.core.component.reward.r.j up;
    private int xt;

    public cw(boolean z, n nVar, m mVar, com.bytedance.sdk.openadsdk.core.component.reward.r.j jVar) {
        this.r = mVar;
        this.up = jVar;
        this.j = z ? v.xt().up(uf.g(nVar)) : v.xt().m(uf.g(nVar));
    }

    public int cw() {
        return this.xt;
    }

    public long j() {
        return this.r.h();
    }

    public int m() {
        return this.up.uf();
    }

    public int r() {
        return this.cw;
    }

    public int up() {
        return this.j;
    }

    public void xt() {
        this.xt++;
    }

    public void j(int i) {
        this.cw += i;
    }
}
