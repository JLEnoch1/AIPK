package com.bytedance.sdk.openadsdk.core.component.reward.r;

import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.q;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public class g extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f8132c;
    private final AtomicBoolean ed;
    private final AtomicBoolean gx;
    private final AtomicBoolean n;
    private com.bytedance.sdk.openadsdk.core.component.reward.business.j.j nd;
    private final com.bytedance.sdk.openadsdk.core.video.xt.xt rh;
    protected final AtomicLong rn;
    private long uf;
    private final int wq;

    public g(TTBaseVideoActivity tTBaseVideoActivity, n nVar) {
        super(tTBaseVideoActivity, nVar);
        this.wq = 4;
        this.uf = 4L;
        this.ed = new AtomicBoolean(false);
        this.f8132c = new AtomicBoolean(false);
        this.gx = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.rn = new AtomicLong();
        this.rh = new com.bytedance.sdk.openadsdk.core.video.xt.xt() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.g.1
            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public Map<String, Object> ae() {
                HashMap map = new HashMap();
                map.put("refer", "in_video");
                return map;
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public void cw() {
                g.this.gq();
                g.this.n.set(true);
                g.this.j.qv();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public void g() {
                g.this.j.n();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public boolean j() {
                if (!g.this.gx.get() && !q.xt(g.this.xt)) {
                    return false;
                }
                g.this.kc();
                return true;
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public boolean m() {
                return g.this.f.m();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public void oq() {
                TTBaseVideoActivity tTBaseVideoActivity2 = g.this.j;
                if (tTBaseVideoActivity2 != null) {
                    tTBaseVideoActivity2.oq();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public int qv() {
                return g.this.gx.get() ? 1 : 2;
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public boolean r() {
                return g.this.n.get();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public void tl() {
                g.this.aq();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public long up() {
                return g.this.rn.get();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public void xt() {
                g.this.gx.set(false);
                g.this.g.up(8);
                if (!g.this.ae()) {
                    g.this.j.n();
                }
                g.this.j.f();
            }

            @Override // com.bytedance.sdk.openadsdk.core.video.xt.xt
            public void j(long j, long j2) {
                g.this.kt.xt(j);
                g.this.kt();
                g.this.rn.set(j);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aq() {
        this.ed.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kc() {
        this.g.up(0);
        this.j.gx();
        this.nd.cw();
        this.j.tj();
    }

    private void pz() {
        if (this.f8132c.get()) {
            long j = this.uf - 1;
            this.uf = j;
            if (j != 0) {
                if (j > 0) {
                    this.nd.j(j);
                }
            } else {
                this.nd.j(j);
                this.gx.set(true);
                if (ae()) {
                    this.nd.j(this.x);
                } else {
                    this.nd.j(this.tl);
                }
            }
        }
    }

    private void rr() {
        this.f8132c.set(true);
        this.nd.j();
    }

    private void st() {
        if (this.ed.get()) {
            zz();
            pz();
        }
    }

    public static int xt(n nVar) {
        return 10;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean e() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public void ff() {
        this.g.up(8);
        this.g.m(0);
        this.mi.up(true);
        this.mi.cw(true);
        this.mi.xt(true);
        this.mi.j(true);
        this.j.ol();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void gq() {
        super.gq();
        this.mi.j(false, "奖励已领取", "跳过", false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void k() {
        st();
        if (e.i(this.xt)) {
            this.j.cw(0);
            if (ch() > n() || this.av) {
                com.bytedance.sdk.openadsdk.core.tl.r.j = 0;
            }
            xt(m(true));
            com.bytedance.sdk.openadsdk.core.tl.r.j = c();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void kt() {
        super.kt();
        this.i = false;
        boolean z = ((int) (this.kt.h() / 1000)) >= this.gq.up() || this.j.z();
        if (this.kt.rn()) {
            this.mi.j(false, null, "跳过", false, true);
            return;
        }
        int iP = this.kt.p();
        if (this.kt.j()) {
            return;
        }
        this.mi.j(false, iP + "s", z ? "跳过" : "", false, z);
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

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public com.bytedance.sdk.openadsdk.core.video.xt.xt rn() {
        return this.rh;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void ry() {
        com.bytedance.sdk.openadsdk.core.nativeexpress.up upVar = this.x;
        if (upVar != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) upVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.rh);
            ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.x.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(this.rh);
        }
        com.bytedance.sdk.openadsdk.core.xt.up upVar2 = this.tl;
        if (upVar2 != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) upVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.rh);
            ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.tl.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(this.rh);
        }
        com.bytedance.sdk.openadsdk.core.component.reward.business.j.j jVar = new com.bytedance.sdk.openadsdk.core.component.reward.business.j.j(this.j, this.xt, this.rh);
        this.nd = jVar;
        jVar.j(this.j.gq().getSceneFrameContainer(), this.j.gq().getSceneFrame());
        this.ed.set(q.cw(this.xt) != 0);
        if (this.ed.get()) {
            s();
            this.i = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.j
    public void x() {
        super.x();
        this.mi.j(false, "奖励已领取", "跳过", false, true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean xq() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    public boolean ya() {
        return true;
    }

    public void zz() {
        if (this.f8132c.get()) {
            return;
        }
        int iH = (int) this.kt.h();
        int iTj = (int) this.kt.tj();
        int iCw = q.cw(this.xt);
        if (iCw == 1) {
            j(q.r(this.xt), iTj, 1000 * ((long) this.gq.cw()), false);
        } else if (iCw == 2) {
            j((int) (iTj * 0.001f * 0.01f * q.r(this.xt)), iTj, iH, false);
        } else {
            if (iCw != 3) {
                return;
            }
            j(uf(), iTj, iH, true);
        }
    }

    public static boolean j(n nVar) {
        return q.j(nVar);
    }

    private void j(int i, long j, long j2, boolean z) {
        if (z) {
            if (i <= 3) {
                rr();
            }
        } else if (i > 0) {
            long j3 = ((long) i) * 1000;
            if (j3 > j) {
                return;
            }
            long j4 = j3 - j2;
            if (j4 <= 0 || Math.abs(j4) > 3200) {
                return;
            }
            rr();
        }
    }
}
