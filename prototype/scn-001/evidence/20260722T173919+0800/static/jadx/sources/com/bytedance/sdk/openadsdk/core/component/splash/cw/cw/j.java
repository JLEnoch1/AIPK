package com.bytedance.sdk.openadsdk.core.component.splash.cw.cw;

import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.g;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private r<g, ae> cw;
    private com.bytedance.sdk.openadsdk.core.component.splash.r.xt j;
    private com.bytedance.sdk.openadsdk.i.cw.xt.xt r;
    private com.bytedance.sdk.openadsdk.core.component.splash.cw.j.cw xt;

    public j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.cw cwVar, r<g, ae> rVar, com.bytedance.sdk.openadsdk.core.component.splash.j.j jVar) {
        if (cwVar == null || rVar == null) {
            return;
        }
        this.xt = cwVar;
        this.cw = rVar;
        com.bytedance.sdk.openadsdk.core.component.splash.r.xt xtVar = new com.bytedance.sdk.openadsdk.core.component.splash.r.xt(cwVar.getContext(), cwVar.ae(), cwVar.m(), this.xt.tl(), cwVar, rVar, jVar);
        this.j = xtVar;
        this.r = xtVar;
    }

    public void j(int i) {
        com.bytedance.sdk.openadsdk.core.component.splash.r.xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.xt(i);
        }
    }

    public void xt() {
        com.bytedance.sdk.openadsdk.core.component.splash.r.xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.j(this.xt, this.cw);
        }
    }

    public void j(m mVar) {
        com.bytedance.sdk.openadsdk.core.component.splash.cw.j.cw cwVar = this.xt;
        if (cwVar == null || cwVar.r == null || mVar == null) {
            return;
        }
        boolean zJ = mVar.j();
        this.xt.r.j(zJ);
        com.bytedance.sdk.openadsdk.core.component.splash.r.xt xtVar = this.j;
        if (xtVar != null) {
            xtVar.xt(zJ);
        }
    }

    public com.bytedance.sdk.openadsdk.i.cw.xt.xt j() {
        return this.r;
    }
}
