package com.bytedance.sdk.openadsdk.core.component.reward.up;

import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.j;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class r implements j.xt {
    private long cw;
    long j;
    private long xt;

    public r() {
        oq.i().j(this);
    }

    public void cw() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.xt;
        if (j != 0) {
            this.j += jCurrentTimeMillis - j;
        }
        this.xt = jCurrentTimeMillis;
    }

    public long j(TimeUnit timeUnit) {
        return timeUnit != null ? timeUnit.convert(this.j, TimeUnit.MILLISECONDS) : this.j;
    }

    public void r() {
        if (this.xt == 0) {
            return;
        }
        this.j += System.currentTimeMillis() - this.xt;
        this.xt = 0L;
        this.cw = 0L;
    }

    public void up() {
        this.xt = 0L;
        this.cw = 0L;
        this.j = 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.rn.j.xt
    public void xt() {
        r();
    }

    @Override // com.bytedance.sdk.openadsdk.core.rn.j.xt
    public void j() {
        cw();
    }
}
