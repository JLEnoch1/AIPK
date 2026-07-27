package com.bytedance.sdk.openadsdk.core.up.up.j;

import com.bytedance.sdk.openadsdk.core.tj.tl;
import com.bytedance.sdk.openadsdk.core.up.up.up;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j extends xt {
    private final AtomicBoolean j = new AtomicBoolean(false);
    private final AtomicBoolean xt = new AtomicBoolean(false);
    private final AtomicBoolean cw = new AtomicBoolean(false);
    private final AtomicBoolean r = new AtomicBoolean(false);

    public j(tl.j jVar) {
        this.up = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.up.j.xt
    public void cw() {
        this.r.set(true);
        xt();
    }

    public abstract void j();

    @Override // com.bytedance.sdk.openadsdk.core.up.up.j.xt
    public void j(up upVar, int i, String str) {
        this.tl = upVar;
        this.g = i;
        this.oq = str;
        this.r.set(true);
        xt();
    }

    public void xt() {
        com.bytedance.sdk.openadsdk.core.up.up.cw cwVar;
        if (this.cw.get() && (cwVar = this.ae) != null) {
            j(cwVar, 2);
            return;
        }
        if (this.r.get()) {
            com.bytedance.sdk.openadsdk.core.up.up.cw cwVar2 = this.m;
            if (cwVar2 != null) {
                j(cwVar2, 1);
            } else {
                j(null, 3);
            }
        }
    }

    private void j(com.bytedance.sdk.openadsdk.core.up.up.cw cwVar, int i) {
        if (this.j.compareAndSet(false, true)) {
            if (i != 3) {
                if (cwVar != null) {
                    cwVar.j();
                }
            } else {
                up upVar = this.tl;
                if (upVar != null) {
                    upVar.j(this.g, this.oq);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.up.j.xt
    public void j(boolean z) {
        if (z) {
            this.cw.set(true);
            xt();
        } else {
            this.xt.set(true);
            j();
        }
    }
}
