package com.bytedance.sdk.openadsdk.core.component.reward.xt;

import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.r.g;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.video.xt.j;
import com.bytedance.sdk.openadsdk.l.oq;
import com.bytedance.sdk.openadsdk.m.cw.i;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    com.bykv.vk.openvk.component.video.api.r.cw ae;
    private com.bykv.vk.openvk.component.video.api.cw.r av;
    private com.bytedance.sdk.openadsdk.core.xt.j az;
    private String jy;
    boolean m;
    private TTBaseVideoActivity oq;
    private n qv;
    protected long r;
    long tl;
    protected int up;
    private FrameLayout vl;
    private long ws;
    private final int g = 210;
    boolean j = false;
    protected boolean xt = false;
    protected boolean cw = false;
    private boolean i = false;

    public m(TTBaseVideoActivity tTBaseVideoActivity) {
        this.oq = tTBaseVideoActivity;
    }

    private void ol() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar == null || cwVar.i() == null) {
            return;
        }
        this.tl = this.ae.qv();
        if (this.ae.i().oq() || !this.ae.i().g()) {
            this.ae.m();
            this.ae.g();
            this.xt = true;
        }
    }

    public void a() {
        try {
            this.oq.ws(1);
        } catch (Throwable th) {
            vl.r("TTBaseVideoActivity", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void ae() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar == null) {
            return;
        }
        cwVar.g();
        this.ae = null;
    }

    public long av() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        return cwVar != null ? cwVar.qv() : this.tl;
    }

    public int az() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            return cwVar.az();
        }
        return 0;
    }

    public com.bykv.vk.openvk.component.video.api.r.cw c() {
        return this.ae;
    }

    public void ch() {
        ae();
    }

    public boolean cw() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        return (cwVar == null || cwVar.i() == null || !this.ae.i().ws()) ? false : true;
    }

    public boolean ed() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar == null || cwVar.i() == null) {
            return false;
        }
        return this.ae.i().m();
    }

    public boolean f() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            if (cwVar.i() != null) {
                com.bykv.vk.openvk.component.video.api.j jVarI = this.ae.i();
                if (jVarI.ws() || jVarI.az()) {
                    ((com.bytedance.sdk.openadsdk.core.video.xt.j) this.ae).e();
                    return true;
                }
            } else if (up()) {
                j(false);
                ((com.bytedance.sdk.openadsdk.core.video.xt.j) this.ae).e();
                return true;
            }
        }
        return false;
    }

    public void g() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            cwVar.oq();
        }
    }

    public com.bytedance.sdk.openadsdk.core.video.xt.j gq() {
        return (com.bytedance.sdk.openadsdk.core.video.xt.j) c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void gx() {
        boolean zJ;
        i.j jVar = new i.j();
        long jKt = kt();
        long jAv = av();
        if (gq() != null) {
            jVar.j(gq().j(jAv, jKt));
        }
        jVar.cw(jKt);
        jVar.xt(i());
        jVar.up(3);
        jVar.m(w());
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar instanceof com.bytedance.sdk.openadsdk.core.video.xt.j) {
            ((com.bytedance.sdk.openadsdk.core.video.xt.j) cwVar).tj.cw(32);
            zJ = ((com.bytedance.sdk.openadsdk.core.video.xt.j) this.ae).tj.j(2);
        } else {
            zJ = 0;
        }
        com.bytedance.sdk.openadsdk.m.xt.r.j(uf(), jVar, this.oq.ae(), !zJ);
    }

    public long h() {
        long jLa = la();
        com.bytedance.sdk.openadsdk.core.video.xt.j jVarGq = gq();
        return (jVarGq == null || !jVarGq.rn()) ? jLa : jVarGq.j(this.r, tj());
    }

    public long i() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            return cwVar.vl();
        }
        return 0L;
    }

    public void j(n nVar) {
        this.qv = nVar;
    }

    public boolean jy() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            return cwVar.mi();
        }
        return false;
    }

    public long kt() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            return cwVar.ws() + this.ae.vl();
        }
        return 0L;
    }

    public double l() {
        if (ln.ws(this.qv) == null) {
            return 0.0d;
        }
        double dM = ln.m(this.qv);
        if (this.qv.to() != 2 || dM <= 60.0d) {
            return dM;
        }
        return 60.0d;
    }

    public long la() {
        if (qv()) {
            double dM = ln.av(this.qv).m() * 1000.0d * ((double) gq().hl());
            long j = this.r;
            if (dM - j > 210.0d) {
                long j2 = (long) (j + dM);
                this.ws = j2;
                return j2;
            }
        }
        return Math.max(this.r, this.ws);
    }

    public long m() {
        return this.tl;
    }

    public void mi() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar == null || cwVar.i() == null) {
            return;
        }
        this.ae.i().r();
    }

    public boolean n() {
        return this.cw;
    }

    public void nd() {
        this.cw = true;
    }

    public void oq() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            cwVar.xt();
        }
    }

    public int p() {
        return this.up;
    }

    public boolean qv() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            return cwVar.r();
        }
        return false;
    }

    public boolean r() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        return cwVar != null && cwVar.f();
    }

    public void rh() {
        try {
            com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
            if (cwVar instanceof com.bytedance.sdk.openadsdk.core.video.xt.j) {
                ((com.bytedance.sdk.openadsdk.core.video.xt.j) cwVar).ry();
            }
        } catch (Throwable unused) {
        }
    }

    public boolean rn() {
        com.bytedance.sdk.openadsdk.core.video.xt.j jVarGq = gq();
        if (jVarGq == null) {
            return false;
        }
        return jVarGq.k();
    }

    public void s() {
        try {
            this.oq.jy(1);
        } catch (Throwable th) {
            vl.r("TTBaseVideoActivity", "onPause throw Exception :" + th.getMessage());
        }
    }

    public long tj() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            return cwVar.ws();
        }
        return 0L;
    }

    public void tl() {
        if (this.ae != null && xt()) {
            this.ae.xt(true);
        }
    }

    public com.bykv.vk.openvk.component.video.api.r.xt uf() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            return cwVar.w();
        }
        return null;
    }

    public boolean up() {
        return this.xt;
    }

    public boolean v() {
        return this.ae != null;
    }

    public boolean vl() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            return cwVar.up();
        }
        return false;
    }

    public int w() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            return cwVar.jy();
        }
        return 0;
    }

    public boolean wq() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar == null) {
            return false;
        }
        return cwVar.cw();
    }

    public long ws() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            return cwVar.ws();
        }
        return 0L;
    }

    public boolean x() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        return cwVar != null && cwVar.i() == null;
    }

    public boolean xt() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        return (cwVar == null || cwVar.i() == null || !this.ae.i().jy()) ? false : true;
    }

    public void cw(boolean z) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            cwVar.xt(z);
        }
    }

    public void j(FrameLayout frameLayout, String str, boolean z) {
        if (this.i) {
            return;
        }
        this.i = true;
        this.vl = frameLayout;
        this.jy = str;
        this.m = z;
        if (z) {
            this.ae = new com.bytedance.sdk.openadsdk.core.component.reward.m.xt(this.oq, frameLayout, this.qv, this.az);
        } else {
            this.ae = new com.bytedance.sdk.openadsdk.core.component.reward.m.j(this.oq, frameLayout, this.qv, this.az);
        }
        this.up = (int) l();
    }

    public void xt(boolean z) {
        if (this.ae == null) {
            return;
        }
        int i = z ? ed() ? 2 : 4 : ed() ? 0 : 1;
        i.j jVar = new i.j();
        jVar.xt(i());
        long jKt = kt();
        jVar.cw(jKt);
        long jAv = av();
        if (gq() != null) {
            jVar.j(gq().j(jAv, jKt));
        }
        jVar.cw(1 ^ (ed() ? 1 : 0));
        jVar.r(i);
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (!(cwVar instanceof com.bytedance.sdk.openadsdk.core.video.xt.j) || ((com.bytedance.sdk.openadsdk.core.video.xt.j) cwVar).tj.j(128)) {
            return;
        }
        ((com.bytedance.sdk.openadsdk.core.video.xt.j) this.ae).tj.cw(128);
        com.bytedance.sdk.openadsdk.m.xt.r.cw(this.ae.w(), jVar);
    }

    public boolean j() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        return (cwVar == null || cwVar.i() == null || !this.ae.i().g()) ? false : true;
    }

    public void j(boolean z) {
        this.xt = z;
    }

    public void j(long j) {
        this.tl = j;
    }

    public void j(long j, boolean z) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar == null || this.cw) {
            return;
        }
        if (j != 0) {
            cwVar.j(j);
            this.ae.xt(z);
        } else {
            cwVar.tl();
        }
    }

    public void j(Map<String, Object> map) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar == null || this.cw) {
            return;
        }
        cwVar.j(map);
    }

    public void xt(Map<String, Object> map) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            cwVar.xt(map);
        }
    }

    public void j(j.InterfaceC0371j interfaceC0371j) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar instanceof com.bytedance.sdk.openadsdk.core.video.xt.j) {
            ((com.bytedance.sdk.openadsdk.core.video.xt.j) cwVar).j(interfaceC0371j);
        }
    }

    public void xt(long j) {
        this.r = j;
        com.bytedance.sdk.openadsdk.core.video.xt.j jVarGq = gq();
        if (!vl() && qv()) {
            this.up = (int) Math.max(0L, Math.round(l() - ((this.r + (ln.av(this.qv).m() * 1000.0d)) / 1000.0d)));
        } else if (jVarGq != null && !(this.oq.e() instanceof g)) {
            this.up = Math.max(0, (int) (l() - (jVarGq.hh() / 1000)));
        } else {
            this.up = Math.max(0, (int) (l() - (this.r / 1000)));
        }
    }

    public boolean j(long j, boolean z, int i) {
        if (this.ae == null || ln.ws(this.qv) == null) {
            return false;
        }
        com.bykv.vk.openvk.component.video.api.cw.r rVarJ = this.av;
        if (rVarJ == null) {
            File file = new File(com.bytedance.sdk.openadsdk.l.g.j(this.qv.ly()).j(), ln.ae(this.qv));
            if (file.exists() && file.length() > 0) {
                this.j = true;
            }
            rVarJ = ln.j(1, this.qv);
            rVarJ.xt(this.qv.fs());
            FrameLayout frameLayout = this.vl;
            rVarJ.xt(frameLayout == null ? 100 : frameLayout.getWidth());
            FrameLayout frameLayout2 = this.vl;
            rVarJ.cw(frameLayout2 != null ? frameLayout2.getHeight() : 100);
            rVarJ.cw(this.qv.os());
            rVarJ.j(j);
            rVarJ.xt(z);
            if (oq.j(this.qv)) {
                rVarJ.j(true);
            }
        }
        return this.ae.j(rVarJ);
    }

    public void j(boolean z, TTBaseVideoActivity tTBaseVideoActivity, boolean z2) {
        boolean zR;
        long jUp;
        boolean zM;
        if (!z2 || z || this.oq.qb()) {
            return;
        }
        if (cw()) {
            com.bytedance.sdk.openadsdk.core.video.xt.xt xtVarRn = this.oq.e().rn();
            if (xtVarRn != null) {
                zR = xtVarRn.r();
                jUp = xtVarRn.up();
                zM = xtVarRn.m();
            } else {
                zR = false;
                jUp = 0;
                zM = false;
            }
            if (zR) {
                ol();
                j(tTBaseVideoActivity);
            } else {
                j(jUp, zM);
            }
            vl.j("TTBaseVideoActivity", "resumeOrRestartVideo: continue play");
            return;
        }
        ol();
        j(tTBaseVideoActivity);
        vl.j("TTBaseVideoActivity", "resumeOrRestartVideo: recreate video player & exec play");
    }

    protected void j(TTBaseVideoActivity tTBaseVideoActivity) {
        if (!f() || tTBaseVideoActivity == null) {
            return;
        }
        tTBaseVideoActivity.xt(m(), true);
    }

    public void j(int i) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.ae;
        if (cwVar != null) {
            cwVar.j(i);
        }
    }

    public void j(n nVar, com.bykv.vk.openvk.component.video.api.r.cw cwVar, com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        this.qv = nVar;
        this.ae = cwVar;
        this.av = rVar;
    }

    public void j(com.bytedance.sdk.openadsdk.core.xt.j jVar) {
        this.az = jVar;
    }

    public void j(float f) {
        if (this.ae.i() != null) {
            this.ae.i().j(f);
        }
    }
}
