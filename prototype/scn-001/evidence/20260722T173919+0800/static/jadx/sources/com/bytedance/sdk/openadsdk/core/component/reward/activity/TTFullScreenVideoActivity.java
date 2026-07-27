package com.bytedance.sdk.openadsdk.core.component.reward.activity;

import com.bytedance.sdk.openadsdk.core.component.reward.j.j;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public boolean ch() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    protected void cw(boolean z) {
        byte b2 = -1;
        if (this.ch) {
            if (v.xt().mp() == 1) {
                b2 = 2000;
            }
        } else if (z) {
            b2 = 0;
        }
        if (b2 < 0 || this.f.get()) {
            return;
        }
        if (b2 != 0) {
            this.xt.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    if (TTFullScreenVideoActivity.this.f.getAndSet(true)) {
                        return;
                    }
                    j.j().j(String.valueOf(TTFullScreenVideoActivity.this.rh));
                }
            }, 2000L);
        } else {
            if (this.f.getAndSet(true)) {
                return;
            }
            j.j().j(String.valueOf(this.rh));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    public void ol() {
        String str;
        super.ol();
        if (e.i(this.up) || this.wq.p()) {
            return;
        }
        if (this.ed.rn()) {
            this.rn.j(false, null, null, true, true);
            return;
        }
        int iH = ((int) this.ed.h()) / 1000;
        String str2 = this.n.m(false) + "s";
        boolean z = iH >= this.n.hl();
        if (z) {
            str = "跳过";
        } else if (v.xt().up(String.valueOf(this.rh))) {
            str = (this.n.hl() - iH) + "s后可跳过";
        } else {
            str = null;
        }
        this.rn.j(false, str2, str, false, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    protected void r(String str) {
        com.bytedance.sdk.openadsdk.core.component.reward.j.j(1, this.ol, str, null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity
    protected void s() {
        if (this.cw.getAndSet(true)) {
            return;
        }
        r("onAdClose");
    }
}
