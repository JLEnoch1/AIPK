package com.bytedance.sdk.openadsdk.core.component.reward.r;

import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class jy extends j {
    public jy(TTBaseVideoActivity tTBaseVideoActivity, n nVar) {
        super(tTBaseVideoActivity, nVar);
    }

    public static boolean j(n nVar) {
        return true;
    }

    public static int xt(n nVar) {
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void av() {
        super.av();
        this.mi.xt(this.xt.xa());
        this.mi.up(true);
        this.g.m(0);
        this.g.up(0);
        this.j.ol();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean e() {
        return q();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void f() {
        super.f();
        nd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public void ff() {
        this.mi.xt(this.xt.xa());
        if (m()) {
            this.g.up(8);
            this.g.m(8);
            this.mi.j(false);
        } else {
            this.g.up(0);
            this.g.m(0);
            this.mi.up(true);
            this.j.ol();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void k() {
        if (e.i(this.xt)) {
            boolean z = !e.cw();
            boolean zCw = e.cw();
            this.j.cw(0);
            if (ch() > n() || this.av) {
                com.bytedance.sdk.openadsdk.core.tl.r.j = 0;
                com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar = this.mi;
                boolean z2 = this.ws;
                upVar.j(z2, z2 ? "领取成功" : "", z ? "跳过" : "", zCw, true);
                this.j.hh();
                return;
            }
            int iM = m(true);
            int iM2 = m(false);
            com.bytedance.sdk.openadsdk.core.tl.r.j = iM;
            boolean z3 = ch() > this.gq.up() || this.j.z();
            boolean z4 = z && z3;
            boolean z5 = zCw && z3;
            com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar2 = this.mi;
            boolean z6 = this.ws;
            StringBuilder sb = new StringBuilder();
            sb.append(iM2);
            sb.append("s");
            sb.append(this.ws ? "后可领取奖励" : "");
            upVar2.j(z6, sb.toString(), z4 ? "跳过" : "", z5, z3);
            xt(iM);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public int p() {
        return xt(this.xt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean q() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean qb() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected boolean sm() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected boolean xq() {
        if (!this.ws) {
            return false;
        }
        if (hh.j(this.xt) == 2 && hh.xt(this.xt) == 3) {
            return false;
        }
        return (hh.j(this.xt) == 2 && hh.xt(this.xt) == 7) ? false : true;
    }
}
