package com.bytedance.sdk.openadsdk.core.component.splash;

import com.bytedance.sdk.openadsdk.core.h;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private com.bytedance.sdk.openadsdk.r.j.xt.j.xt j;

    public boolean cw() {
        return h.xt < 4700 || this.j == null;
    }

    public void j(com.bytedance.sdk.openadsdk.r.j.xt.j.xt xtVar) {
        this.j = xtVar;
    }

    public void xt() {
        com.bytedance.sdk.openadsdk.r.j.xt.j.xt xtVar;
        if (h.xt < 4700 || (xtVar = this.j) == null) {
            return;
        }
        xtVar.j();
    }

    public void j() {
        com.bytedance.sdk.openadsdk.r.j.xt.j.xt xtVar;
        if (h.xt < 4700 || (xtVar = this.j) == null) {
            return;
        }
        xtVar.xt();
        this.j = null;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar) {
        com.bytedance.sdk.openadsdk.r.j.xt.j.xt xtVar2;
        if (h.xt < 4700 || (xtVar2 = this.j) == null) {
            return;
        }
        xtVar2.j(xtVar);
    }
}
