package com.bytedance.sdk.openadsdk.core.component.reward.r;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.n;

/* JADX INFO: loaded from: classes3.dex */
public class up extends j {
    public up(TTBaseVideoActivity tTBaseVideoActivity, n nVar) {
        super(tTBaseVideoActivity, nVar);
    }

    public static int xt(n nVar) {
        return 3;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean e() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public void ff() {
        this.g.up(8);
        this.g.m(8);
        this.mi.up(com.bytedance.sdk.openadsdk.l.oq.j(this.xt));
        this.mi.xt(this.xt.xa());
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public View g() {
        if (this.cw == 2) {
            int iVe = this.xt.ve();
            return iVe != 3 ? iVe != 33 ? com.bytedance.sdk.openadsdk.res.up.w(this.j) : com.bytedance.sdk.openadsdk.res.up.i(this.j) : com.bytedance.sdk.openadsdk.res.up.av(this.j);
        }
        int iVe2 = this.xt.ve();
        return iVe2 != 3 ? iVe2 != 33 ? com.bytedance.sdk.openadsdk.res.up.tj(this.j) : com.bytedance.sdk.openadsdk.res.up.kt(this.j) : com.bytedance.sdk.openadsdk.res.up.mi(this.j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public com.bytedance.sdk.openadsdk.core.component.reward.layout.xt j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.m mVar = new com.bytedance.sdk.openadsdk.core.component.reward.layout.m(this.j, this.xt, z);
        this.g = mVar;
        return mVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void k() {
        super.k();
        if (e.i(this.xt)) {
            this.j.cw(0);
            int iCh = ch();
            if (iCh > n() || this.av) {
                com.bytedance.sdk.openadsdk.core.tl.r.j = 0;
                com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar = this.mi;
                boolean z = this.ws;
                upVar.j(z, z ? "领取成功" : "", null, true, true);
                this.j.hh();
                if (this.oq == null || v() != 7) {
                    return;
                }
                this.oq.j((CharSequence) "0", iCh, 0, false);
                return;
            }
            int iM = m(true);
            int iM2 = m(false);
            com.bytedance.sdk.openadsdk.core.tl.r.j = iM;
            boolean z2 = iCh > this.gq.up() || this.j.z();
            com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar2 = this.mi;
            boolean z3 = this.ws;
            StringBuilder sb = new StringBuilder();
            sb.append(iM2);
            sb.append("s");
            sb.append(this.ws ? "后可领取奖励" : "");
            upVar2.j(z3, sb.toString(), null, z2, z2);
            xt(iM);
            if (this.oq == null || v() != 7) {
                return;
            }
            this.oq.j((CharSequence) String.valueOf(iM2), iCh, 0, false);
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
        if (this.oq.m()) {
            return this.oq.oq();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected boolean sm() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected boolean xq() {
        return true;
    }

    public static boolean j(n nVar) {
        return (nVar == null || n.xt(nVar)) ? false : true;
    }
}
