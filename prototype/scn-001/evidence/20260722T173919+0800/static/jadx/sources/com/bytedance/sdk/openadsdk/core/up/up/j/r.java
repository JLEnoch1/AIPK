package com.bytedance.sdk.openadsdk.core.up.up.j;

import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.openadsdk.core.tj.tl;
import com.bytedance.sdk.openadsdk.core.up.up.up;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class r extends xt implements Runnable {
    private final AtomicBoolean j = new AtomicBoolean(false);
    private final AtomicBoolean xt = new AtomicBoolean(false);
    private final AtomicBoolean cw = new AtomicBoolean(false);
    private final AtomicBoolean r = new AtomicBoolean(false);
    private final AtomicBoolean vl = new AtomicBoolean(false);

    public r(tl.j jVar) {
        this.up = jVar;
    }

    private long r() {
        tl.j jVar = this.up;
        return (jVar == null || jVar.m() <= 0) ? ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT : this.up.m();
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.up.j.xt
    public void cw() {
        this.vl.set(true);
        xt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.up.j.xt
    public void j(up upVar, int i, String str) {
        this.tl = upVar;
        this.g = i;
        this.oq = str;
        this.cw.set(true);
        this.vl.set(true);
        xt();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.j.set(true);
        xt();
    }

    public void xt() {
        if (!this.vl.get()) {
            if (this.j.get() && this.r.get()) {
                com.bytedance.sdk.openadsdk.core.up.up.cw cwVar = this.ae;
                j(cwVar, cwVar != null ? 2 : 3);
                return;
            }
            return;
        }
        com.bytedance.sdk.component.utils.tl.xt().removeCallbacks(this);
        com.bytedance.sdk.openadsdk.core.up.up.cw cwVar2 = this.m;
        if (cwVar2 != null) {
            j(cwVar2, 1);
            return;
        }
        if (this.r.get()) {
            com.bytedance.sdk.openadsdk.core.up.up.cw cwVar3 = this.ae;
            if (cwVar3 != null) {
                j(cwVar3, 2);
            } else {
                j(null, 3);
            }
        }
    }

    public void j() {
        com.bytedance.sdk.component.utils.tl.xt().postDelayed(this, r());
    }

    private void j(com.bytedance.sdk.openadsdk.core.up.up.cw cwVar, int i) {
        com.bytedance.sdk.openadsdk.core.up.up.cw cwVar2;
        com.bytedance.sdk.openadsdk.core.up.up.cw cwVar3;
        if (this.xt.compareAndSet(false, true)) {
            this.qv = i;
            if (i == 3) {
                up upVar = this.tl;
                if (upVar != null) {
                    upVar.j(this.g, this.oq);
                }
            } else if (cwVar != null) {
                cwVar.j();
            }
            if (i == 1 && (cwVar3 = this.ae) != null) {
                cwVar3.cw();
            }
            if (i != 2 || (cwVar2 = this.m) == null) {
                return;
            }
            cwVar2.cw();
            return;
        }
        if (i == this.qv || cwVar == null) {
            return;
        }
        cwVar.cw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.up.up.j.xt
    public void j(boolean z) {
        this.r.set(true);
        xt();
    }
}
