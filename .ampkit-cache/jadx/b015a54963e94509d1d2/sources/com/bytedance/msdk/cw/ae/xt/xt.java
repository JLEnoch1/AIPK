package com.bytedance.msdk.cw.ae.xt;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements Runnable {
    private boolean cw = false;
    private com.bytedance.msdk.core.oq.xt j;
    private Runnable xt;

    public xt(com.bytedance.msdk.core.oq.xt xtVar, Runnable runnable) {
        this.j = xtVar;
        this.xt = runnable;
    }

    public boolean j() {
        return this.cw;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bytedance.msdk.core.oq.xt xtVar = this.j;
        if (xtVar != null && xtVar.m() == 4) {
            this.j.up().put("serverBidding_timeout", Boolean.TRUE);
        }
        this.cw = true;
        Runnable runnable = this.xt;
        if (runnable != null) {
            runnable.run();
        }
    }
}
