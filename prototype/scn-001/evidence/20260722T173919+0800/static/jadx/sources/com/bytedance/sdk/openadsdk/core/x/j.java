package com.bytedance.sdk.openadsdk.core.x;

import com.bytedance.sdk.openadsdk.core.oq;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    Boolean j = null;
    Boolean xt = null;
    Boolean cw = null;

    public boolean cw() {
        if (this.cw == null) {
            com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
            this.cw = Boolean.valueOf(rVarW == null || rVarW.j());
        }
        return this.cw.booleanValue();
    }

    public boolean j() {
        if (this.j == null) {
            com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
            this.j = Boolean.valueOf(rVarW == null || rVarW.cw());
        }
        return this.j.booleanValue();
    }

    public boolean xt() {
        if (this.xt == null) {
            com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
            this.xt = Boolean.valueOf(rVarW == null || rVarW.r());
        }
        return this.xt.booleanValue();
    }
}
