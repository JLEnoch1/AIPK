package com.bytedance.sdk.component.tl.xt.xt.cw;

import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    protected final com.bytedance.sdk.component.tl.xt.xt.xt cw;
    private volatile r j;
    protected final com.bytedance.sdk.component.tl.j.up xt;

    public up(com.bytedance.sdk.component.tl.j.up upVar, com.bytedance.sdk.component.tl.xt.xt.xt xtVar) {
        this.xt = upVar;
        this.cw = xtVar;
    }

    public Looper ae() {
        com.bytedance.sdk.component.tl.j.r rVarR = this.xt.r();
        return (rVarR == null || rVarR.az() == null) ? up().getLooper() : rVarR.az();
    }

    public void cw() {
    }

    public void m() {
        com.bytedance.sdk.component.tl.j.r rVarR = this.xt.r();
        if (rVarR != null && rVarR.az() != null) {
            cw();
            return;
        }
        r rVarUp = up();
        rVarUp.j(this);
        rVarUp.start();
    }

    public r up() {
        if (this.j == null) {
            synchronized (this) {
                if (this.j == null) {
                    this.j = new r();
                }
            }
        }
        return this.j;
    }
}
