package com.bytedance.sdk.component.oq.cw;

/* JADX INFO: loaded from: classes2.dex */
public class cw extends com.bytedance.sdk.component.oq.j.cw {
    final Runnable r;

    public cw(Runnable runnable) {
        super(runnable);
        this.r = runnable;
        xt(false);
        j(false);
    }

    @Override // com.bytedance.sdk.component.oq.j.cw, java.lang.Runnable
    public void run() {
        this.r.run();
    }
}
