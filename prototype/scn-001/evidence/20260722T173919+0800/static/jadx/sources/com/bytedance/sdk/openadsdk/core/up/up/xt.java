package com.bytedance.sdk.openadsdk.core.up.up;

import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.tl;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class xt {
    protected tl.j j;
    protected int xt;
    protected com.bytedance.sdk.openadsdk.core.up.cw.j cw = xt();
    protected com.bytedance.sdk.openadsdk.core.up.j.xt r = cw();

    public xt(int i) {
        this.xt = i;
        this.j = j(i);
    }

    private com.bytedance.sdk.openadsdk.core.up.j.xt cw() {
        int i = this.xt;
        if (i == 7) {
            return new com.bytedance.sdk.openadsdk.core.up.j.cw(this);
        }
        if (i != 8) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.core.up.j.j(this);
    }

    public static tl.j j(int i) {
        if (i == 7) {
            return tl.j();
        }
        if (i != 8) {
            return null;
        }
        return tl.xt();
    }

    private int r() {
        tl.j jVar = this.j;
        if (jVar == null) {
            return -2;
        }
        if (jVar.ae() && v.xt().vm()) {
            return this.j.r();
        }
        return -1;
    }

    private com.bytedance.sdk.openadsdk.core.up.cw.j xt() {
        int iR = r();
        return iR != -1 ? iR != 0 ? iR != 1 ? iR != 3 ? j.xt(this.xt) : new com.bytedance.sdk.openadsdk.core.up.cw.r(this.xt) : new com.bytedance.sdk.openadsdk.core.up.cw.up(this.xt) : new com.bytedance.sdk.openadsdk.core.up.cw.xt(this.xt) : new com.bytedance.sdk.openadsdk.core.up.cw.cw(this.xt);
    }

    protected boolean j(n nVar) {
        return com.bytedance.sdk.openadsdk.core.live.xt.j().cw(nVar) != 3;
    }

    public com.bytedance.sdk.openadsdk.core.up.cw.j j() {
        return this.cw;
    }
}
