package com.bytedance.sdk.openadsdk.core.component.splash.cw.j;

import com.bytedance.sdk.openadsdk.core.tj.nd;

/* JADX INFO: loaded from: classes3.dex */
public class up extends j {
    public static int r = 1;
    public static int up = 2;
    private nd ae;
    private com.bytedance.sdk.openadsdk.i.cw.cw.xt m;
    private String tl;

    public up(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar) {
        this.m = xtVar;
        this.ae = ndVar;
        if (xtVar != null) {
            this.tl = xtVar.r();
        }
    }

    public String m() {
        return this.tl;
    }

    public com.bytedance.sdk.openadsdk.i.cw.cw.xt r() {
        return this.m;
    }

    public nd up() {
        return this.ae;
    }
}
