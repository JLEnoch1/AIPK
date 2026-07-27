package com.bytedance.sdk.component.tl.xt.xt.cw;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes2.dex */
public class r extends HandlerThread {
    private up j;

    public r() {
        super("csj_openlog");
    }

    public void j(up upVar) {
        this.j = upVar;
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        super.onLooperPrepared();
        up upVar = this.j;
        if (upVar != null) {
            upVar.cw();
        }
    }
}
