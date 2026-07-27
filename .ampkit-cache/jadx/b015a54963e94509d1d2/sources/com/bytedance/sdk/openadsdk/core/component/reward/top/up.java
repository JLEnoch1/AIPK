package com.bytedance.sdk.openadsdk.core.component.reward.top;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ugeno.oq;

/* JADX INFO: loaded from: classes3.dex */
public class up extends cw {
    public up(TTBaseVideoActivity tTBaseVideoActivity, n nVar, com.bytedance.sdk.openadsdk.core.component.reward.xt.xt xtVar, com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar, boolean z) {
        super(tTBaseVideoActivity, nVar, xtVar, upVar, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.cw, com.bytedance.sdk.openadsdk.core.component.reward.top.xt
    public void cw(View view) {
        super.cw(view);
        this.up.cw("playable");
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.cw, com.bytedance.sdk.openadsdk.core.component.reward.top.xt
    public void j(View view) {
        super.j(view);
        if (j()) {
            return;
        }
        this.up.b().j();
        if (kt.qv(this.xt) || oq.up(this.xt) || oq.r(this.xt)) {
            this.up.g();
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar = new com.bytedance.sdk.openadsdk.core.component.reward.cw.oq() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.top.up.1
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void xt() {
                up.this.up.jy();
                up.this.up.j();
            }
        };
        if (this.up.j(oqVar)) {
            this.m--;
        } else {
            oqVar.xt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.cw, com.bytedance.sdk.openadsdk.core.component.reward.top.xt
    public void m(View view) {
        super.m(view);
        if (oq.up(this.xt) || oq.r(this.xt)) {
            this.up.g();
        } else {
            j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.top.cw, com.bytedance.sdk.openadsdk.core.component.reward.top.xt
    public void xt(View view) {
        super.xt(view);
        if (kt.r(this.xt)) {
            this.up.rn();
        } else {
            this.up.wq();
        }
    }
}
