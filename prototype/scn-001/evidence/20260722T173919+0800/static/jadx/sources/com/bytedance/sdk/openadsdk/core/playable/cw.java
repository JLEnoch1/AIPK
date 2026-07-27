package com.bytedance.sdk.openadsdk.core.playable;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.l.oq;

/* JADX INFO: loaded from: classes3.dex */
class cw extends com.bytedance.sdk.openadsdk.core.video.xt.j {
    private boolean rn;

    protected cw(Context context, ViewGroup viewGroup, n nVar, com.bytedance.sdk.openadsdk.core.xt.j jVar) {
        super(context, viewGroup, nVar, jVar);
        this.rn = true;
        j(false);
    }

    public void ae(boolean z) {
        this.rn = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.xt.j
    protected void m(boolean z) {
        super.m(z);
        if (this.rn) {
            if (!oq.j(this.m) || up()) {
                xt();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.xt.j
    protected int v() {
        return 5;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.xt.j
    protected boolean v_() {
        return false;
    }

    public void x() {
        b();
    }
}
