package com.bytedance.sdk.openadsdk.core.component.reward.r;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.tj.kt;
import com.bytedance.sdk.openadsdk.core.tj.n;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class vl extends j {
    int rn;
    private com.bytedance.sdk.openadsdk.core.jy.up uf;
    int wq;

    public vl(TTBaseVideoActivity tTBaseVideoActivity, n nVar) {
        super(tTBaseVideoActivity, nVar);
        this.rn = 0;
        this.wq = 0;
        com.bytedance.sdk.openadsdk.core.jy.up upVar = new com.bytedance.sdk.openadsdk.core.jy.up(nVar);
        this.uf = upVar;
        upVar.j(true);
    }

    public static boolean j(n nVar) {
        return nVar.l() == 1 && kt.j(nVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    protected int ae(boolean z) {
        if ((this.tj.rn() && kt.j(this.xt)) || this.rn == 0) {
            return 0;
        }
        return (com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.xt) || com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.xt)) ? Math.max(this.rn - ch(), 0) : Math.max(Math.min(this.rn, 27) - ch(), 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void az() {
        super.az();
        com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar = this.g;
        if ((xtVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.layout.j) && ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) xtVar).m()) {
            this.uf.r();
        }
        this.g.oq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void cw(boolean z) {
        super.cw(z);
        com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar = this.g;
        if (xtVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.layout.j) {
            if (((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) xtVar).m()) {
                this.uf.j(((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) this.g).up().get());
            }
            ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) this.g).tl();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean e() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    protected int ed() {
        if ((this.tj.rn() && kt.j(this.xt)) || this.rn == 0) {
            return 0;
        }
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.xt) || com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.xt)) {
            return Math.max(this.rn - ch(), 0);
        }
        return Math.max(((int) Math.min((this.rn * this.xt.nw()) / 100.0f, 27.0f)) - ch(), 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void f() {
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.xt) && ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) this.g).cw()) {
            ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) this.g).j(false);
        } else {
            super.f();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public void ff() {
        this.g.up(0);
        this.mi.j(true);
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.xt)) {
            this.mi.up(true);
        }
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.xt) || com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.xt)) {
            this.mi.xt(false);
        } else {
            this.mi.xt(this.xt.xa());
        }
        if (!com.bytedance.sdk.openadsdk.core.ugeno.oq.cw(this.xt)) {
            this.mi.up(false);
            this.mi.j(false, null, null, true, true);
            return;
        }
        this.mi.cw(true);
        this.mi.up(true);
        com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar = this.mi;
        boolean z = this.ws;
        StringBuilder sb = new StringBuilder();
        sb.append(uf());
        sb.append("s");
        sb.append(this.ws ? "后可领取奖励" : "");
        upVar.j(z, sb.toString(), null, true, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public View g() {
        FrameLayout frameLayout = new FrameLayout(this.j);
        frameLayout.setId(2114387959);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void k() {
        int iCh = ch();
        int iMax = Math.max(0, this.rn - iCh);
        if (!this.tj.rn()) {
            int i = this.rn;
            if (iCh >= i) {
                if (com.bytedance.sdk.openadsdk.core.ugeno.oq.cw(this.xt)) {
                    com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar = this.mi;
                    boolean z = this.ws;
                    upVar.j(z, z ? "领取成功" : "", null, true, true);
                } else {
                    this.mi.j(false, null, null, true, true);
                }
                this.j.qv();
            } else if (this.wq >= i) {
                this.mi.j(false, String.valueOf(iMax), null, false, false);
            } else if (com.bytedance.sdk.openadsdk.core.ugeno.oq.cw(this.xt)) {
                com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar2 = this.mi;
                boolean z2 = this.ws;
                StringBuilder sb = new StringBuilder();
                sb.append(iMax);
                sb.append("s");
                sb.append(this.ws ? "后可领取奖励" : "");
                upVar2.j(z2, sb.toString(), null, this.wq <= iCh, true);
            } else if (com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.xt) || com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.xt)) {
                if (iCh >= this.wq) {
                    this.mi.j(false, null, null, true, true);
                }
            } else if (iCh >= this.wq) {
                this.mi.j(false, String.valueOf(iMax), "跳过", false, true);
            } else {
                this.mi.j(false, String.valueOf(iMax), (this.wq - iCh) + "s后可跳过", false, false);
            }
        }
        this.j.cw(0);
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.xt)) {
            ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) this.g).j(iMax);
        }
        if (iMax == 0) {
            com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar = this.g;
            if (xtVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.layout.j) {
                ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) xtVar).ae();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public boolean la() {
        if (uf() > 0) {
            return false;
        }
        if (!com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.xt)) {
            return true;
        }
        ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) this.g).j(0);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public boolean m() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public int p() {
        return xt(this.xt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean q() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean qb() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void tj() {
        super.tj();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void tl() {
        JSONObject jSONObjectCw;
        super.tl();
        com.bytedance.sdk.openadsdk.core.playable.xt.j().j(this.xt);
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.xt) || com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.xt)) {
            com.bytedance.sdk.openadsdk.core.ugeno.g.j jVarH = this.xt.h();
            this.rn = 30;
            if (jVarH != null && (jSONObjectCw = jVarH.cw()) != null) {
                this.rn = jSONObjectCw.optInt("reward_time", 30);
            }
        } else {
            this.rn = tj.up(this.xt);
        }
        this.wq = tj.m(this.xt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void up(boolean z) {
        super.up(z);
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.xt)) {
            ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) this.g).xt(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void ws() {
        super.ws();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void xt(boolean z) {
        super.xt(z);
        this.uf.cw();
        com.bytedance.sdk.openadsdk.core.component.reward.layout.xt xtVar = this.g;
        if (xtVar instanceof com.bytedance.sdk.openadsdk.core.component.reward.layout.j) {
            ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) xtVar).g();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public com.bytedance.sdk.openadsdk.core.component.reward.layout.xt j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.j jVar = new com.bytedance.sdk.openadsdk.core.component.reward.layout.j(this.j, this.xt, z, this.uf, this.mi);
        this.g = jVar;
        return jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public xt.j j(final com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar) {
        this.j.gx();
        this.j.c();
        com.bytedance.sdk.openadsdk.core.component.reward.cw.tl tlVar = new com.bytedance.sdk.openadsdk.core.component.reward.cw.tl(this.j, this.xt);
        tlVar.j(this.tj.kt());
        tlVar.j(c());
        return tlVar.xt(new com.bytedance.sdk.openadsdk.core.component.reward.cw.oq() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.vl.1
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void j() {
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.j();
                }
                if (com.bytedance.sdk.openadsdk.core.ugeno.oq.r(vl.this.xt) && ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) vl.this.g).r()) {
                    return;
                }
                vl.this.j.n();
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void xt() {
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.xt();
                }
            }
        });
    }

    public static int xt(n nVar) {
        return com.bytedance.sdk.openadsdk.core.ugeno.oq.cw(nVar) ? 6 : 7;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j, com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void cw() {
        this.mi.j(4);
        this.g.cw(true);
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.up(this.xt) || com.bytedance.sdk.openadsdk.core.ugeno.oq.r(this.xt)) {
            ((com.bytedance.sdk.openadsdk.core.component.reward.layout.j) this.g).j(Math.max(0, this.rn - ch()));
        }
        this.j.xt(true, true);
        s();
    }
}
