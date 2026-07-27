package com.bytedance.sdk.openadsdk.core.component.reward.r;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;

/* JADX INFO: loaded from: classes3.dex */
public class m extends j {
    public m(TTBaseVideoActivity tTBaseVideoActivity, n nVar) {
        super(tTBaseVideoActivity, nVar);
    }

    public static boolean j(n nVar) {
        return (nVar == null || nVar.uo() == 100.0f) ? false : true;
    }

    private boolean kc() {
        return com.bytedance.sdk.openadsdk.l.oq.j(this.xt);
    }

    public static int xt(n nVar) {
        return 4;
    }

    private boolean zz() {
        return n.xt(this.xt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void av() {
        super.av();
        this.mi.xt(this.xt.xa());
        if (zz() || kc()) {
            this.mi.up(true);
        }
        if (!zz()) {
            this.mi.j(false, null, null, true, true);
        }
        if (!zz()) {
            this.g.m(8);
            this.g.up(8);
        } else {
            this.g.m(0);
            this.g.up(0);
            this.g.cw(0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void cw(boolean z) {
        super.cw(z);
        if (v.xt().qv(uf.g(this.xt)) || this.ws) {
            if (com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.cw && com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.xt && cw(this.xt)) {
                com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.xt = false;
                com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.cw = false;
                this.j.finish();
            } else if (z && !com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.cw) {
                this.j.finish();
            } else {
                if (!this.tj.h() || com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.cw) {
                    return;
                }
                this.j.finish();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean e() {
        return q() && hh.j(this.xt) == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public void ff() {
        this.g.up(8);
        this.g.m(8);
        if (m()) {
            this.mi.j(false);
            return;
        }
        this.mi.xt(this.xt.xa());
        this.mi.up(zz() || kc());
        if (zz()) {
            return;
        }
        this.mi.j(false, null, null, true, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public View g() {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.xt)) {
            return com.bytedance.sdk.openadsdk.res.up.f(this.j);
        }
        int i = (int) (this.r * 1000.0f);
        return this.cw == 1 ? i != 666 ? i != 1000 ? i != 1500 ? i != 1777 ? com.bytedance.sdk.openadsdk.res.up.a(this.j) : com.bytedance.sdk.openadsdk.res.up.s(this.j) : com.bytedance.sdk.openadsdk.res.up.x(this.j) : com.bytedance.sdk.openadsdk.res.up.ch(this.j) : com.bytedance.sdk.openadsdk.res.up.v(this.j) : i != 562 ? i != 666 ? i != 1000 ? i != 1500 ? com.bytedance.sdk.openadsdk.res.up.la(this.j) : com.bytedance.sdk.openadsdk.res.up.p(this.j) : com.bytedance.sdk.openadsdk.res.up.ch(this.j) : com.bytedance.sdk.openadsdk.res.up.l(this.j) : com.bytedance.sdk.openadsdk.res.up.h(this.j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public boolean ol() {
        return this.cw == 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public int p() {
        return xt(this.xt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean q() {
        return zz();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean qb() {
        return zz() || kc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void r(boolean z) {
        int i = (int) (this.r * 1000.0f);
        if (this.cw != 1) {
            this.g.r(8);
            return;
        }
        if (i == 666 || i == 1000 || i == 1500 || i == 1777) {
            this.g.r(8);
        } else {
            this.g.r(z ? 0 : 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void ry() {
        com.bytedance.sdk.openadsdk.core.nativeexpress.m mVar = this.v;
        if (mVar != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) mVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j((Object) this.j);
        }
        com.bytedance.sdk.openadsdk.core.nativeexpress.up upVar = this.x;
        if (upVar != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) upVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j((Object) this.j);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void tl() {
        super.tl();
        rh();
        try {
            final View decorView = this.j.getWindow().getDecorView();
            if (decorView != null) {
                decorView.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.m.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int iQv = (int) (ed.qv((Context) m.this.j) / 2.0f);
                        int paddingLeft = decorView.getPaddingLeft();
                        int paddingRight = decorView.getPaddingRight();
                        int paddingTop = decorView.getPaddingTop();
                        int paddingBottom = decorView.getPaddingBottom();
                        if (m.this.cw == 1 && !ed.xt()) {
                            paddingTop += iQv;
                            paddingBottom += iQv;
                        }
                        if (m.this.cw == 2 && !ed.xt()) {
                            paddingLeft += iQv;
                            paddingRight += iQv;
                        }
                        decorView.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                    }
                });
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public com.bytedance.sdk.openadsdk.core.component.reward.layout.xt j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.ae aeVar = new com.bytedance.sdk.openadsdk.core.component.reward.layout.ae(this.j, this.xt, z);
        this.g = aeVar;
        return aeVar;
    }

    private boolean cw(n nVar) {
        return (nVar.jl() == 4) && !TextUtils.isEmpty(nVar.vm());
    }
}
