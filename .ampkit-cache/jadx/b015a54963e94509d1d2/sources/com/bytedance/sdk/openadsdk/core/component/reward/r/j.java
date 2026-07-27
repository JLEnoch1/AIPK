package com.bytedance.sdk.openadsdk.core.component.reward.r;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.component.reward.activity.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.core.component.reward.cw.xt;
import com.bytedance.sdk.openadsdk.core.component.reward.endcard.layout.AbstractEndCardFrameLayout;
import com.bytedance.sdk.openadsdk.core.component.reward.endcard.layout.CommonEndCardFrameLayout;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.a;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j extends xt implements l.j {
    protected boolean av;
    com.bytedance.sdk.openadsdk.core.component.reward.xt.j ch;
    protected int cw;
    protected com.bytedance.sdk.openadsdk.core.component.reward.xt.r f;
    public com.bytedance.sdk.openadsdk.core.component.reward.layout.xt g;
    protected com.bytedance.sdk.openadsdk.core.component.reward.up.cw gq;
    protected boolean i;
    protected final TTBaseVideoActivity j;
    protected boolean jy;
    protected com.bytedance.sdk.openadsdk.core.component.reward.xt.m kt;
    protected int m;
    protected com.bytedance.sdk.openadsdk.core.component.reward.xt.up mi;
    protected com.bytedance.sdk.openadsdk.core.component.reward.layout.up oq;
    protected AbstractEndCardFrameLayout qv;
    protected float r;
    protected com.bytedance.sdk.openadsdk.core.component.reward.xt.xt tj;
    protected com.bytedance.sdk.openadsdk.core.xt.up tl;
    protected int up;
    protected com.bytedance.sdk.openadsdk.core.nativeexpress.m v;
    protected String vl;
    protected boolean w;
    protected boolean ws;
    protected com.bytedance.sdk.openadsdk.core.nativeexpress.up x;
    protected n xt;
    protected int ae = -1;
    protected AtomicBoolean az = new AtomicBoolean(false);
    protected int s = -5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f8133a = false;
    protected boolean l = false;
    protected final l p = new l(Looper.getMainLooper(), this);
    protected int h = Integer.MIN_VALUE;
    private com.bytedance.sdk.openadsdk.core.nativeexpress.qv rn = new com.bytedance.sdk.openadsdk.core.nativeexpress.qv() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.j.1
        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void ae() {
            ws.j().cw(j.this.xt, "stats_reward_full_click_express_close");
            j.this.mi.j();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public int cw() {
            return j.this.ch();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void g() {
            j.this.j.sm();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public long getActualPlayDuration() {
            return j.this.kt.gq().hh();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void j(int i, String str) {
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void j(boolean z) {
            j jVar = j.this;
            if (jVar.jy != z) {
                jVar.jy = z;
                jVar.mi.xt();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void m() {
            j jVar = j.this;
            jVar.l = true;
            jVar.j.xq();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void oq() {
            j.this.mi.cw();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void qv() {
            j.this.j.tl(3);
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void r() {
            j.this.f8133a = true;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void setPauseFromExpressView(boolean z) {
            j.this.j.az(1);
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void tl() {
            ws.j().cw(j.this.xt, "stats_reward_full_click_express_close");
            j.this.j.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void up() {
            j.this.f8133a = false;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public int xt() {
            if (j.this.oq.xt()) {
                return 4;
            }
            if (j.this.oq.cw()) {
                return 5;
            }
            if (j.this.kt.r()) {
                return 1;
            }
            if (j.this.kt.xt()) {
                return 2;
            }
            j.this.kt.cw();
            return 3;
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void j(int i) {
            if (i != 1) {
                if (i == 2) {
                    j.this.kt.s();
                    return;
                }
                if (i == 3) {
                    j.this.kt.a();
                    return;
                } else if (i == 4) {
                    j.this.kt.ae();
                    return;
                } else if (i != 5) {
                    return;
                }
            }
            if (j.this.kt.xt() || j.this.kt.cw() || j.this.kt.n()) {
                return;
            }
            j.this.j.xt(0L, false);
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void xt(int i) {
            if (e.up(j.this.xt)) {
                j.this.j.r(1);
            } else {
                j.this.j.j(i, false);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public long j() {
            j jVar = j.this;
            jVar.xt(jVar.m(true));
            return j.this.gq.j();
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void j(float f, float f2, float f3, float f4, int i) {
            j.this.j.j(f, f2, f3, f4, i);
        }

        @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
        public void j(float f) {
            j.this.cw((int) (1000.0f / f));
            j.this.j.hl().j(f);
        }
    };
    public int la = 1000;

    public j(TTBaseVideoActivity tTBaseVideoActivity, n nVar) {
        this.j = tTBaseVideoActivity;
        this.xt = nVar;
        this.cw = nVar.zw();
        this.r = nVar.uo();
    }

    private int kc() {
        long jMax = Math.max(((long) (this.kt.l() * 1000.0d)) - this.kt.h(), 0L);
        return Math.max((((int) (jMax / 1000)) + (((int) (jMax % 1000)) > 500 ? 1 : 0)) - z(), 0);
    }

    private void zz() {
        this.mi.j(false);
        this.g.m(8);
        this.g.up(8);
        this.g.cw(8);
        ff();
    }

    protected void a() {
        if (this.s < 0) {
            this.s = this.tj.gx();
        }
        int i = this.s;
        if (i <= 0) {
            if (i == 0) {
                this.j.r(0);
                this.mi.j(false, "奖励已领取", null, true, true);
                return;
            }
            return;
        }
        this.s = i - 1;
        this.mi.j(false, this.s + "s", null, true, true);
    }

    public boolean ae() {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar;
        return m() && (upVar = this.oq) != null && upVar.m();
    }

    public void av() {
        this.g.av();
    }

    public void az() {
        AbstractEndCardFrameLayout abstractEndCardFrameLayout = this.qv;
        if (abstractEndCardFrameLayout != null) {
            abstractEndCardFrameLayout.xt();
        }
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = this.oq;
        if (upVar != null) {
            upVar.r();
        }
        if (q() || this.tj.rn()) {
            return;
        }
        this.tj.f();
    }

    public boolean b() {
        return this.l;
    }

    public int c() {
        int i = this.h;
        return i == Integer.MIN_VALUE ? m(true) : i;
    }

    protected int ch() {
        return this.gq.cw() + this.gq.r();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.reward.r.xt
    protected void cw() {
        r();
    }

    public void cw(boolean z) {
    }

    protected int ed() {
        return tl(true);
    }

    public void f() {
        if (!this.az.get() || this.p.hasMessages(11)) {
            return;
        }
        this.p.sendEmptyMessageDelayed(11, this.la);
    }

    public View g() {
        int iKc = this.xt.kc();
        return iKc != 1 ? iKc != 3 ? com.bytedance.sdk.openadsdk.res.up.j(this.j) : com.bytedance.sdk.openadsdk.res.up.r(this.j) : com.bytedance.sdk.openadsdk.res.up.cw(this.j);
    }

    public void gq() {
    }

    protected int gx() {
        return (int) (this.kt.h() / 1000);
    }

    public boolean h() {
        return false;
    }

    public com.bytedance.sdk.openadsdk.core.nativeexpress.qv hh() {
        return this.rn;
    }

    public int hl() {
        return this.gq.up();
    }

    public boolean i() {
        return false;
    }

    public void j(int i) {
    }

    public void j(int i, int i2, Intent intent) {
    }

    public void j(View view) {
    }

    public void j(com.bytedance.sdk.openadsdk.core.component.reward.xt.up upVar, com.bytedance.sdk.openadsdk.core.component.reward.xt.m mVar, com.bytedance.sdk.openadsdk.core.component.reward.xt.xt xtVar, com.bytedance.sdk.openadsdk.core.component.reward.xt.r rVar, com.bytedance.sdk.openadsdk.core.component.reward.xt.j jVar) {
        this.mi = upVar;
        this.kt = mVar;
        this.tj = xtVar;
        this.f = rVar;
        this.ch = jVar;
    }

    public void j(Map<String, Object> map) {
    }

    public void j(JSONObject jSONObject) {
    }

    public AbstractEndCardFrameLayout jy() {
        return this.qv;
    }

    public void kt() {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = this.oq;
        if (upVar != null) {
            upVar.j(this.gq);
        }
        if (this.ws) {
            this.g.xt((int) (this.kt.h() / 1000));
        }
    }

    public void l() {
        this.av = true;
    }

    public boolean la() {
        return true;
    }

    public boolean m() {
        return hh.j(this.xt) == 2;
    }

    protected float[] mi() {
        TTBaseVideoActivity tTBaseVideoActivity = this.j;
        int iR = ed.r(tTBaseVideoActivity, ed.qv((Context) tTBaseVideoActivity));
        float f = this.m;
        float f2 = this.up;
        int i = this.cw;
        if ((i == 1) != (f > f2)) {
            float f3 = f + f2;
            f2 = f3 - f2;
            f = f3 - f2;
        }
        if (i == 1) {
            f -= iR;
        } else {
            f2 -= iR;
        }
        return new float[]{f2, f};
    }

    protected int n() {
        return tj.cw(this.xt) ? tj.up(this.xt) : e.az(this.xt);
    }

    protected void nd() {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = this.oq;
        if (upVar != null) {
            upVar.j(this.gq);
        }
        if (sm() && this.tj.c()) {
            a();
        } else {
            k();
        }
    }

    public boolean ol() {
        return !this.ws && e.v(this.xt) && this.cw == 1;
    }

    public View oq() {
        if (this.qv == null) {
            this.qv = new CommonEndCardFrameLayout(this.j, this.xt);
        }
        return this.qv;
    }

    public int p() {
        return 0;
    }

    public View qv() {
        return com.bytedance.sdk.openadsdk.res.up.up(this.j);
    }

    protected void r() {
        boolean zM = this.oq.m();
        if (!this.tj.rn() && !zM) {
            av();
        }
        this.tj.j(this.oq.qv());
        if (zM) {
            this.oq.j().setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        this.g.cw(!zM);
        this.oq.cw(zM);
        this.mi.j(ya() || !zM);
        this.j.up();
        if (e.i(this.xt)) {
            s();
        }
    }

    protected void rh() {
        if (this.w || Build.VERSION.SDK_INT == 26) {
            return;
        }
        TTBaseVideoActivity tTBaseVideoActivity = this.j;
        tTBaseVideoActivity.setTheme(kt.tl(tTBaseVideoActivity, "tt_full_screen_interaction"));
        ed.ae((Activity) this.j);
        this.w = true;
    }

    public com.bytedance.sdk.openadsdk.core.video.xt.xt rn() {
        return null;
    }

    protected void s() {
        if (this.az.getAndSet(true)) {
            return;
        }
        this.p.sendEmptyMessage(11);
    }

    public void tj() {
        this.p.removeMessages(11);
    }

    public void tl() {
        if ((this.ws || !e.v(this.xt)) && !(this instanceof qv)) {
            return;
        }
        rh();
    }

    public int uf() {
        if (sm() && this.tj.c()) {
            return this.s;
        }
        if (!xq() || !e.i(this.xt)) {
            return ed();
        }
        return (int) Math.max((n() * (this.xt.nw() / 100.0f)) - ch(), 0.0f);
    }

    protected void up() {
        this.j.ae(0);
        this.mi.j(ya());
        float f = this.up;
        float f2 = this.m;
        float[] fArrMi = {f, f2};
        if (f < 10.0f || f2 < 10.0f) {
            fArrMi = mi();
        }
        this.oq.j(this.xt, a.j(this.j.ch() ? 7 : 8, String.valueOf(uf.g(this.xt)), fArrMi[0], fArrMi[1]), this.vl, this.jy);
        this.g.cw(false);
        this.oq.cw(true);
        this.oq.j(this.rn);
        this.oq.j(new com.bytedance.sdk.openadsdk.core.nativeexpress.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.j.4
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void j(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void j(View view, String str, int i) {
                if (j.this.tj.rn()) {
                    return;
                }
                j.this.tj.j();
                j.this.j.mi();
                j.this.j.ae(8);
                j.this.mi.j(true);
                j.this.p.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.j.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        j.this.j.w();
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void xt(View view, int i) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void j(View view, float f3, float f4) {
                if (j.this.tj.rn()) {
                    return;
                }
                j.this.tj.j();
                j.this.j.mi();
                j.this.j.ae(8);
                j jVar = j.this;
                jVar.ae = jVar.oq.g();
                j jVar2 = j.this;
                if (jVar2.ae == 0) {
                    e.xt(jVar2.xt, true);
                }
                j.this.cw();
            }
        });
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.v.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(this.j.nd());
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.x.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(this.j.nd());
        this.j.j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) this.v.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class));
        this.j.j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) this.x.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class));
        this.oq.j(this.v, this.x);
        this.oq.tl();
    }

    public final int v() {
        return this.ae;
    }

    public com.bytedance.sdk.openadsdk.core.component.reward.layout.up vl() {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = new com.bytedance.sdk.openadsdk.core.component.reward.layout.up(this.j);
        this.oq = upVar;
        return upVar;
    }

    public FrameLayout w() {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar;
        return com.bytedance.sdk.openadsdk.core.tj.kt.r(this.xt) ? this.qv.getVideoArea() : (m() && (upVar = this.oq) != null && upVar.m()) ? this.oq.j() : this.g.vl();
    }

    public int wq() {
        return (xq() && e.i(this.xt)) ? ch() : gx() + z();
    }

    public void ws() {
    }

    public void x() {
        if (e.i(this.xt)) {
            f();
        }
        if (this.tj.c()) {
            s();
        }
    }

    public void xt() {
        zz();
        ry();
        if (xq()) {
            e.j(this.xt, true);
        }
        if (e()) {
            this.tj.j();
        }
        if (m()) {
            up();
        } else {
            this.j.mi();
            cw();
        }
    }

    public void xt(Map<String, Object> map) {
    }

    public int z() {
        return this.gq.r();
    }

    protected int ae(boolean z) {
        return z ? tl(false) : kc();
    }

    public void cw(int i) {
        this.la = i;
    }

    public int m(boolean z) {
        return (sm() && this.tj.c()) ? this.s : (xq() && e.i(this.xt)) ? Math.max(n() - ch(), 0) : ae(z);
    }

    private int tl(boolean z) {
        long jH = this.kt.h();
        if (z) {
            long jMax = Math.max(Math.min(e.j(), (long) ((this.kt.l() * 1000.0d) * ((double) (this.xt.nw() / 100.0f)))) - (jH + (((long) z()) * 1000)), 0L);
            return (int) Math.max(((long) ((int) (jMax / 1000))) + (((int) (jMax % 1000)) > 500 ? 1L : 0L), 0L);
        }
        long jMin = Math.min(e.j(), (long) (this.kt.l() * 1000.0d));
        long jZ = ((long) z()) * 1000;
        long jL = (long) ((this.kt.l() % 1.0d) * 1000.0d);
        if (jL > 0) {
            jH -= 1000 - jL;
        }
        return Math.round((jMin - (jH + jZ)) / 1000.0f);
    }

    public void j(String str, boolean z, boolean z2) {
        this.vl = str;
        this.jy = z;
        this.ws = z2;
        this.gq = new com.bytedance.sdk.openadsdk.core.component.reward.up.cw(z2, this.xt, this.kt, this);
    }

    public com.bytedance.sdk.openadsdk.core.component.reward.xt.up j() {
        return this.mi;
    }

    public final void j(com.bytedance.sdk.openadsdk.core.xt.up upVar) {
        this.tl = upVar;
        TTBaseVideoActivity tTBaseVideoActivity = this.j;
        n nVar = this.xt;
        String str = this.vl;
        this.v = new com.bytedance.sdk.openadsdk.core.nativeexpress.m(tTBaseVideoActivity, nVar, str, uf.xt(str)) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.j.2
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.m, com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
            public void j(View view, com.bytedance.sdk.openadsdk.core.tj.qv qvVar) {
                if (n.up(this.j)) {
                    return;
                }
                super.j(view, qvVar);
                j.this.j.j(2);
            }
        };
        TTBaseVideoActivity tTBaseVideoActivity2 = this.j;
        n nVar2 = this.xt;
        String str2 = this.vl;
        this.x = new com.bytedance.sdk.openadsdk.core.nativeexpress.up(tTBaseVideoActivity2, nVar2, str2, uf.xt(str2)) { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.j.3
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.up, com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
            public void j(View view, com.bytedance.sdk.openadsdk.core.tj.qv qvVar) {
                if (n.up(this.j)) {
                    return;
                }
                super.j(view, qvVar);
                com.bytedance.sdk.openadsdk.core.xt.j.xt xtVar = (com.bytedance.sdk.openadsdk.core.xt.j.xt) this.tl.j(com.bytedance.sdk.openadsdk.core.xt.j.xt.class);
                if (xtVar == null || !xtVar.xt(view)) {
                    return;
                }
                j.this.j.j(2);
            }
        };
        this.qv.setClickListener(this.tl);
    }

    public void xt(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.up upVar = this.oq;
        if (upVar != null) {
            upVar.up();
        }
    }

    public void r(boolean z) {
        if (z) {
            if (this.cw == 1) {
                this.g.r(0);
            }
            if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.xt)) {
                this.g.m(0);
                return;
            }
            return;
        }
        if (this.cw == 1) {
            this.g.r(8);
        }
    }

    public void xt(int i) {
        this.h = i;
    }

    public com.bytedance.sdk.openadsdk.core.component.reward.layout.xt j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.reward.layout.cw cwVar = new com.bytedance.sdk.openadsdk.core.component.reward.layout.cw(this.j, this.xt, z);
        this.g = cwVar;
        return cwVar;
    }

    public void j(int i, int i2) {
        this.up = i;
        this.m = i2;
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what == 11) {
            if (!this.i) {
                this.gq.xt();
            }
            nd();
            this.p.sendEmptyMessageDelayed(11, this.la);
        }
    }

    public void r(int i) {
        this.gq.j(i);
    }

    public void up(boolean z) {
        this.jy = z;
        this.kt.cw(z);
    }

    public xt.j j(final com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar) {
        com.bytedance.sdk.openadsdk.core.component.reward.cw.cw cwVar = new com.bytedance.sdk.openadsdk.core.component.reward.cw.cw(this.j, this.xt);
        cwVar.j(c());
        cwVar.xt(wq());
        cwVar.cw(this.j.h());
        cwVar.r(this.j.la());
        cwVar.cw(this.f8133a);
        cwVar.r(e.s(this.xt) && !this.j.tl.get());
        this.j.gx();
        return cwVar.xt(new com.bytedance.sdk.openadsdk.core.component.reward.cw.oq() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.r.j.5
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void cw() {
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.cw();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void j() {
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.j();
                }
                j.this.j.n();
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void xt() {
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.xt();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.cw.oq
            public void j(int i) {
                com.bytedance.sdk.openadsdk.core.component.reward.cw.oq oqVar2 = oqVar;
                if (oqVar2 != null) {
                    oqVar2.j(i);
                }
            }
        });
    }
}
