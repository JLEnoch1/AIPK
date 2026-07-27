package com.bytedance.sdk.openadsdk.core.component.splash;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.g;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.nd;
import com.bytedance.sdk.openadsdk.core.tj.ry;
import com.bytedance.sdk.openadsdk.core.tj.sm;
import com.bytedance.sdk.openadsdk.core.v;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class r implements l.j {
    private int ae;
    private com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m av;
    private long az;
    private com.bytedance.sdk.openadsdk.core.component.splash.cw.j.r ch;
    private nd cw;
    private ry f;
    private com.bytedance.sdk.openadsdk.core.component.splash.j.j g;
    private com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m i;
    private long jy;
    private g kt;
    private final l m;
    private com.bytedance.sdk.openadsdk.i.cw.xt.xt mi;
    private com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.up n;
    private com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae nd;
    private j oq;
    private long qv;
    private g tj;
    private int tl;
    private Context up;
    private ry v;
    private long vl;
    private com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl w;
    private long ws;
    private com.bytedance.sdk.openadsdk.core.component.splash.cw.j.r x;
    private com.bytedance.sdk.openadsdk.i.cw.cw.xt xt;
    private int j = 2;
    private com.bytedance.sdk.openadsdk.tj.j.xt.j.j r = null;
    private final AtomicBoolean s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f8137a = new AtomicBoolean(false);
    private final AtomicBoolean l = new AtomicBoolean(false);
    private final AtomicBoolean p = new AtomicBoolean(false);
    private final AtomicBoolean h = new AtomicBoolean(false);
    private final AtomicBoolean la = new AtomicBoolean(false);
    private final AtomicInteger gq = new AtomicInteger(0);
    private final AtomicBoolean rn = new AtomicBoolean(false);
    private final AtomicBoolean wq = new AtomicBoolean(false);
    private final AtomicBoolean uf = new AtomicBoolean(false);
    private final AtomicBoolean ed = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f8138c = new AtomicInteger(0);
    private boolean gx = false;

    class j {
        private final AtomicBoolean xt = new AtomicBoolean(false);

        j() {
        }

        private void r(final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar) {
            if (aeVar == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.1
                @Override // java.lang.Runnable
                public void run() {
                    if (r.this.r != null) {
                        r.this.r.j(aeVar.g(), new com.bytedance.sdk.openadsdk.i.cw.cw(aeVar.r(), aeVar.up()));
                        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "onSplashRenderFail回调 true " + aeVar.r());
                    }
                }
            });
            r.this.cw();
        }

        public void cw(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar) {
            r.this.g();
            if (this.xt.get()) {
                return;
            }
            this.xt.set(true);
            up.j(aeVar.tl(), r.this.j(aeVar.tl()), r.this.xt, aeVar);
            r(aeVar);
            vl.r("SplashLoadManager", "渲染失败 code " + aeVar.r() + " msg " + aeVar.up());
        }

        public void xt(final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar) {
            if (aeVar == null) {
                return;
            }
            r.this.g();
            if (this.xt.get()) {
                return;
            }
            this.xt.set(true);
            com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.3
                @Override // java.lang.Runnable
                public void run() {
                    if (r.this.r != null) {
                        if (r.this.gq.get() > 0) {
                            r.this.r.j(null, new com.bytedance.sdk.openadsdk.i.cw.cw(1, "load splash material fail"));
                        } else {
                            r.this.r.j(new com.bytedance.sdk.openadsdk.i.cw.cw(aeVar.r(), aeVar.up()));
                        }
                    }
                }
            });
            r.this.cw();
            com.bytedance.sdk.openadsdk.core.ae.j.r("Splash_FullLink", "onSplashLoadFail 素材加载加载失败 code: " + aeVar.r());
            up.j(aeVar.tl(), r.this.j(aeVar.tl()), r.this.xt, aeVar);
        }

        public void j(final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar) {
            if (aeVar == null) {
                return;
            }
            r.this.g();
            if (this.xt.get()) {
                return;
            }
            this.xt.set(true);
            com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.2
                @Override // java.lang.Runnable
                public void run() {
                    if (r.this.r != null) {
                        if (aeVar.r() == 22) {
                            aeVar.xt(1);
                        }
                        r.this.r.j(new com.bytedance.sdk.openadsdk.i.cw.cw(aeVar.r(), aeVar.up()));
                        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "onSplashLoadFail 回调");
                    }
                }
            });
            j(false, true, (Object) null);
            r.this.cw();
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "onLoadSplashAdFail回调 广告获取失败");
            up.j(aeVar.tl(), r.this.j(aeVar.tl()), r.this.xt, aeVar);
        }

        public boolean cw() {
            return this.xt.get();
        }

        public void xt() {
            if (this.xt.get()) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "触发 buffer_time超时 开始给加载成功回调以及开始渲染");
            r.this.tl();
        }

        public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar) {
            if (this.xt.get() || tlVar == null) {
                return;
            }
            ry ryVar = tlVar.qv() ? r.this.v : r.this.f;
            if (ryVar != null) {
                ryVar.m(tlVar.j());
                ryVar.w(tlVar.ws());
                ryVar.tj(System.currentTimeMillis() - ryVar.x());
            }
            j(r.this.r, ryVar, tlVar.xt(), tlVar.vl(), tlVar.qv(), tlVar.az());
        }

        private void j(com.bytedance.sdk.openadsdk.tj.j.xt.j.j jVar, ry ryVar, n nVar, com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar, boolean z, boolean z2) {
            if (jVar == null || ryVar == null || r.this.gq.get() > 0) {
                return;
            }
            if (r.this.j(nVar)) {
                r rVar = r.this;
                up.j(z ? rVar.v : rVar.f, 2);
                r.this.g();
            }
            r.this.uf.set(z);
            r.this.gq.set(1);
            long jCurrentTimeMillis = System.currentTimeMillis();
            j(xtVar, 1);
            jVar.j(xtVar);
            r.this.gq.set(2);
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "onSplashLoadSuccess() 媒体处理完成");
            j(z, false, (Object) xtVar);
            ryVar.i(System.currentTimeMillis() - jCurrentTimeMillis);
            if (z2) {
                up.j(r.this.up, ryVar, nVar, z, jCurrentTimeMillis);
            }
        }

        public void j(final g gVar) {
            r.this.g();
            if (this.xt.get()) {
                return;
            }
            this.xt.set(true);
            boolean z = gVar != null && gVar.cw();
            r.this.j(gVar);
            r rVar = r.this;
            rVar.j(z, z ? rVar.v : rVar.f);
            com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.4
                @Override // java.lang.Runnable
                public void run() {
                    g gVar2;
                    if (r.this.r == null || (gVar2 = gVar) == null) {
                        return;
                    }
                    j.this.j(gVar2.j(), 2);
                    r.this.r.xt(gVar.j());
                }
            });
        }

        public void j() {
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "onTimeOut start");
            r.this.s.set(true);
            if (this.xt.get()) {
                return;
            }
            this.xt.set(true);
            if (r.this.n != null) {
                r.this.n.j();
            }
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "开屏超时");
            if (r.this.r != null) {
                if (r.this.gq.get() > 0) {
                    r.this.r.j(null, new com.bytedance.sdk.openadsdk.i.cw.cw(3, "load success but render fail"));
                } else {
                    r.this.r.j(new com.bytedance.sdk.openadsdk.i.cw.cw(23, "load splash time out"));
                }
                com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "回调开屏超时 true");
                r.this.cw();
            }
            boolean z = r.this.gx;
            r rVar = r.this;
            up.j(z, rVar.j(rVar.gx), r.this.xt, new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae(23, "load splash time out", r.this.gx));
            boolean z2 = r.this.gx;
            r rVar2 = r.this;
            up.j(z2, rVar2.j(rVar2.gx), r.this.xt);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar, int i) {
            if (xtVar instanceof com.bytedance.sdk.openadsdk.core.component.splash.r.j) {
                ((com.bytedance.sdk.openadsdk.core.component.splash.r.j) xtVar).j(i);
            }
        }

        private void j(boolean z, boolean z2, Object obj) {
            n nVarJ = r.this.j(true);
            if (r.this.g == null || nVarJ == null) {
                return;
            }
            String strEj = nVarJ.ej();
            r.this.g.j(r.this.xt.r(), strEj, z, z2, obj);
        }
    }

    private r(Context context) {
        if (context != null) {
            this.up = context.getApplicationContext();
        } else {
            this.up = v.getContext();
        }
        this.m = new l(Looper.getMainLooper(), this);
        this.oq = new j();
        oq.i().g(false);
        qv();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ae() {
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "startCallBackWhenBufferTimeout ");
        this.oq.j(this.w);
        this.wq.set(true);
        if (!this.p.get() || this.rn.get()) {
            return;
        }
        this.rn.set(true);
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "素材加载和渲染并发 buffer_time超时 缓存素材加载成功，渲染成功开始给 onRenderSplashSuccess回调");
        this.oq.j(this.tj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        l lVar = this.m;
        if (lVar != null) {
            lVar.removeMessages(4);
        }
        l lVar2 = this.m;
        if (lVar2 != null) {
            lVar2.removeMessages(2);
        }
    }

    private boolean jy() {
        return (com.bytedance.sdk.openadsdk.core.cw.up.j().qv() & 4) == 4;
    }

    private void m() {
        l lVar = this.m;
        if (lVar != null) {
            lVar.removeMessages(4);
        }
        j jVar = this.oq;
        if (jVar != null) {
            jVar.xt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq() {
        if (com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.up.j(this.xt, this.cw)) {
            return;
        }
        this.g.j(new sm(this.av.r(), this.av.xt(), null), this.xt, true);
    }

    private void qv() {
        this.f = new ry();
        ry ryVar = new ry();
        this.v = ryVar;
        up.j(this.f, ryVar);
        this.x = new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.r();
        this.ch = new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tl() {
        if (this.oq == null) {
            return;
        }
        if (xt(j(true), true)) {
            AtomicBoolean atomicBoolean = this.f8137a;
            if (atomicBoolean == null || !atomicBoolean.get()) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "buffer_time超时-并发 缓存素材加载成功，开始给加载成功回调");
            com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar = this.w;
            if (tlVar != null) {
                tlVar.j(this.mi);
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.4
                @Override // java.lang.Runnable
                public void run() {
                    up.r(r.this.v, jCurrentTimeMillis);
                    r.this.ae();
                }
            });
            return;
        }
        AtomicBoolean atomicBoolean2 = this.f8137a;
        if (atomicBoolean2 == null || !atomicBoolean2.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "buffer_time超时-串行 缓存素材加载成功，开始给加载成功回调以及开始渲染");
        final com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.j jVarXt = xt(this.i, this.w, this.oq);
        com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar2 = this.w;
        if (tlVar2 != null) {
            tlVar2.j(jVarXt.j());
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.5
            @Override // java.lang.Runnable
            public void run() {
                up.r(r.this.v, jCurrentTimeMillis2);
                r.this.oq.j(r.this.w);
                r rVar = r.this;
                rVar.j(rVar.i, jVarXt, r.this.w.up());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean vl() {
        return this.j == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up() {
        int iOptInt;
        com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar = this.i;
        if (mVar != null && mVar.xt() != null && this.i.xt().qf() != null && (iOptInt = this.i.xt().qf().optInt("real_drop_cache_type", 0)) == 1) {
            com.bytedance.sdk.openadsdk.core.ae.j.j("SplashLoadManager", "loadCacheWhenRealAdDrop - 缓存兜底返回配置 realDropCacheType： " + iOptInt);
            m();
            return;
        }
        j jVar = this.oq;
        if (jVar != null) {
            jVar.j(this.nd);
        }
    }

    private void r() {
        com.bytedance.sdk.openadsdk.core.component.splash.j.j jVar = this.g;
        if (jVar != null) {
            jVar.xt(this.xt, this.cw);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cw() {
        int i;
        if (com.bytedance.sdk.openadsdk.core.component.splash.j.j.j(this.j) && ((i = this.j) == 1 || i == 3)) {
            return;
        }
        r();
    }

    private void m(boolean z) {
        if (this.m != null) {
            if (vl()) {
                if (z) {
                    return;
                } else {
                    this.m.removeMessages(4);
                }
            }
            this.m.removeMessages(2);
        }
    }

    private void r(boolean z) {
        if (z) {
            this.az = System.currentTimeMillis();
        } else {
            this.ws = System.currentTimeMillis();
        }
    }

    private void xt() {
        this.s.set(false);
        this.f8137a.set(false);
        this.l.set(false);
        this.p.set(false);
        this.rn.set(false);
        this.wq.set(false);
        this.h.set(false);
        this.la.set(false);
        this.uf.set(false);
        this.ed.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean cw(boolean z) {
        return z && vl();
    }

    private int cw(n nVar) {
        return Math.max(com.bytedance.sdk.openadsdk.core.cw.up.j().ws(), (this.tl - ((int) (System.currentTimeMillis() - this.qv))) - (nVar != null ? hh.up(nVar) : 100));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up(boolean z) {
        if (z) {
            this.ch.cw(System.currentTimeMillis() - this.az);
        } else {
            this.x.cw(System.currentTimeMillis() - this.ws);
        }
    }

    public static r j(Context context) {
        return new r(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean xt(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar;
        return (z || this.g == null || (mVar = this.av) == null || mVar.r() == null || this.av.xt() == null || !com.bytedance.sdk.openadsdk.core.up.r.r.j(this.av.xt())) ? false : true;
    }

    public void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, com.bytedance.sdk.openadsdk.tj.j.xt.j.j jVar, int i) {
        this.r = jVar;
        j(xtVar, i);
    }

    private void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, int i) {
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "加载开屏广告--begin ");
        this.qv = System.currentTimeMillis();
        this.cw = xt(xtVar);
        this.xt = xtVar;
        this.ae = uf.xt(xtVar);
        this.g = com.bytedance.sdk.openadsdk.core.component.splash.j.j.j();
        int iG = v.xt().g(this.ae);
        this.j = iG;
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "当前rit位 " + this.ae);
        int iM = v.xt().m(xtVar.r());
        j(xtVar.r(), iM, i);
        nd ndVar = this.cw;
        long j2 = i;
        ndVar.g = j2;
        ndVar.oq = iM;
        ndVar.qv = this.tl;
        up.j(xtVar, j2);
        xt();
        j(xtVar, this.cw, iG);
    }

    private void xt(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, long j2) {
        if (tlVar.qv()) {
            if (this.la.get()) {
                return;
            }
            this.ch.xt(j2 - this.jy);
            this.v.cw(tlVar.m());
            this.v.xt(tlVar.up());
            return;
        }
        if (this.h.get()) {
            return;
        }
        this.x.xt(j2 - this.vl);
        this.f.cw(tlVar.m());
        this.f.xt(tlVar.up());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, j jVar) {
        if (mVar == null || jVar == null) {
            return;
        }
        n nVarXt = mVar.xt();
        boolean zUp = mVar.up();
        com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.j jVarJ = j(mVar, new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl(nVarXt, zUp), jVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt xtVar = new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt(nVarXt, zUp);
        xtVar.j(zUp);
        xtVar.j(mVar.r());
        xtVar.j(mVar.j());
        xtVar.j(mVar.cw());
        com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.m mVarJ = j(mVar, jVar, jVarJ.j(), xtVar, jElapsedRealtime);
        jVarJ.j(mVarJ);
        up.cw(zUp ? this.v : this.f, System.currentTimeMillis());
        mVarJ.xt();
        int iCw = cw(nVarXt);
        if (this.s.get()) {
            return;
        }
        if (j(nVarXt, xtVar.r()) && this.m != null && iCw <= 0) {
            iCw = 0;
        }
        j(zUp, 1);
        j(jVarJ, zUp, iCw);
    }

    private void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, int i) {
        if (xtVar == null) {
            return;
        }
        up.j(this.f, this.v, ndVar, this.j, i);
        j(xtVar, ndVar, this.oq);
    }

    private void j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, nd ndVar, final j jVar) {
        if (jVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.up upVar = new com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.up(new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.up(xtVar, ndVar), new com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.xt<com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae>() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.1
            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.xt
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void xt(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar) {
                if (mVar == null || mVar.xt() == null) {
                    jVar.j(new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae(1, "no ad model", false));
                    return;
                }
                n nVarXt = mVar.xt();
                if (mVar.up()) {
                    r.this.f8138c.set(1);
                    r.this.i = mVar;
                    if (!r.this.vl()) {
                        r.this.gx = true;
                    }
                } else {
                    r.this.av = mVar;
                    r.this.gx = false;
                }
                if (r.this.s.get() || r.this.oq.cw() || r.this.gq.get() > 0) {
                    r.this.j(mVar, mVar.up(), true);
                    return;
                }
                r.this.j(mVar);
                if (r.this.xt(nVarXt, mVar.up())) {
                    com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "开始并发加载素材 ");
                    r.this.xt(mVar, jVar);
                } else {
                    com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "开始串行加载素材 getReqId " + mVar.xt().ej());
                    r.this.j(mVar, jVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.xt
            public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar) {
                boolean zTl = aeVar.tl();
                if (zTl) {
                    r.this.f8138c.set(-1);
                }
                if (!r.this.cw(zTl)) {
                    r.this.nd = aeVar;
                    if (r.this.vl()) {
                        if (r.this.f8138c.get() != -1) {
                            if (r.this.f8138c.get() == 1) {
                                r.this.up();
                            }
                        } else {
                            jVar.j(aeVar);
                        }
                        r.this.ed.set(true);
                        return;
                    }
                    jVar.j(aeVar);
                    return;
                }
                if (r.this.ed.get()) {
                    jVar.j(r.this.nd);
                }
            }
        }, this.g);
        this.n = upVar;
        upVar.j(this.j);
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what == 2) {
            j jVar = this.oq;
            if (jVar != null) {
                jVar.j();
            }
            l lVar = this.m;
            if (lVar != null) {
                lVar.removeMessages(2);
            }
        }
        if (message.what == 4) {
            m();
        }
    }

    private boolean j(n nVar, boolean z) {
        return (nVar == null || z || nVar.xp() != 3) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(n nVar) {
        return (nVar != null ? nVar.xp() : 0) == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean xt(n nVar, boolean z) {
        if (nVar == null) {
            return false;
        }
        if (vl() && z && jy()) {
            return false;
        }
        if ((com.bytedance.sdk.openadsdk.core.cw.up.j().jy() & 1) == 1) {
            return true;
        }
        return m.xt(nVar) && xt(nVar) && nVar.u() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public n j(boolean z) {
        if (z) {
            com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar = this.i;
            if (mVar == null) {
                return null;
            }
            return mVar.xt();
        }
        com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar2 = this.av;
        if (mVar2 == null) {
            return null;
        }
        return mVar2.xt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final boolean z, final ry ryVar) {
        com.bytedance.sdk.openadsdk.l.ae.j(new com.bytedance.sdk.component.oq.g("preloadSplash") { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.6
            @Override // java.lang.Runnable
            public void run() {
                if (r.this.xt(z)) {
                    r.this.oq();
                } else {
                    r.this.cw();
                }
                ry ryVar2 = ryVar;
                boolean z2 = ryVar2 != null && ryVar2.wq();
                ry ryVar3 = ryVar;
                boolean z3 = ryVar3 != null && ryVar3.gq();
                boolean z4 = z;
                up.j(z4, r.this.j(z4), r.this.xt, z2, z3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar) {
        boolean zUp = mVar.up();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - this.qv;
        if (zUp) {
            up.j(this.v);
            this.ch.j(hh.j(j(zUp)));
            this.ch.xt(hh.xt(j(zUp)));
            this.ch.j(j2);
            this.jy = jCurrentTimeMillis;
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "缓存加载物料--end 耗时S1： " + j2);
            return;
        }
        up.j(this.f);
        this.x.j(hh.j(j(zUp)));
        this.x.xt(hh.xt(j(zUp)));
        this.x.j(j2);
        this.vl = jCurrentTimeMillis;
        up.j(this.f, mVar);
        com.bytedance.sdk.openadsdk.core.v.up.j().cw().j(this.f);
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "实时加载物料--end 耗时S1： " + j2);
    }

    private boolean xt(n nVar) {
        return nVar != null && hh.j(nVar) == 2;
    }

    private com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.j xt(final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, final j jVar) {
        if (mVar == null || tlVar == null || jVar == null) {
            return null;
        }
        return new com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.j(new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.cw(this.up, "splash_ad", mVar, tlVar, this.xt), new com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r<g, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae>() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.3
            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void xt(g gVar) {
                r.this.up(mVar.up());
                if (r.this.uf.get()) {
                    if (mVar.up()) {
                        jVar.j(gVar);
                    }
                } else {
                    if (mVar.up()) {
                        return;
                    }
                    jVar.j(gVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r
            public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar) {
                jVar.cw(aeVar);
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r
            public void j() {
                r.this.xt(mVar);
            }
        }, this.g);
    }

    private nd xt(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        nd ndVar = new nd();
        ndVar.ae = jCurrentTimeMillis;
        ndVar.jy = oq.i().xq();
        Object obj = this.r;
        if (obj != null && (obj instanceof com.bytedance.sdk.openadsdk.core.j.xt)) {
            ndVar.tl = ((com.bytedance.sdk.openadsdk.core.j.xt) obj).xt();
        }
        return ndVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar) {
        if (mVar != null && mVar.up()) {
            return;
        }
        r();
    }

    private void j(final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, final j jVar) {
        if (tlVar != null && this.gq.get() <= 0) {
            final boolean zQv = tlVar.qv();
            final com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.j jVarXt = xt(mVar, tlVar, jVar);
            tlVar.j(jVarXt.j());
            if (!cw(tlVar.qv())) {
                com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "不需要等待实时广告 isCacheAd " + zQv);
                if (j()) {
                    jVar.j(tlVar);
                    j(mVar, jVarXt, tlVar.up());
                    return;
                } else {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.7
                        @Override // java.lang.Runnable
                        public void run() {
                            up.r(zQv ? r.this.v : r.this.f, jCurrentTimeMillis);
                            jVar.j(tlVar);
                            r.this.j(mVar, jVarXt, tlVar.up());
                        }
                    });
                    return;
                }
            }
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "缓存素材加载成功，等待实时广告 isCacheAd " + zQv);
            this.w = tlVar;
            this.mi = jVarXt.j();
            this.f8137a.set(true);
            if (this.ed.get()) {
                up();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, final j jVar) {
        if (mVar == null || jVar == null) {
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        up.cw(mVar.up() ? this.v : this.f, System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt xtVar = new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt(mVar.xt(), mVar.up());
        xtVar.j(mVar.r());
        xtVar.j(mVar.up());
        xtVar.j(mVar.j());
        xtVar.j(mVar.cw());
        new com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.m(xtVar, new com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw<com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae>() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.8
            private com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl up;

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void cw(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar) {
                this.up = tlVar;
                r.this.j(tlVar, mVar, jVar, (com.bytedance.sdk.openadsdk.i.cw.xt.xt) null, true);
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw
            public void xt(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar) {
                com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar2 = this.up;
                if (tlVar2 != null) {
                    tlVar2.up(true);
                }
                r.this.j(tlVar, mVar, jVar, (com.bytedance.sdk.openadsdk.i.cw.xt.xt) null, jElapsedRealtime, true);
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw
            public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar) {
                r.this.j(mVar, aeVar, jVar, jElapsedRealtime);
            }
        }).xt();
        j(mVar.up(), 0);
    }

    private void j(final com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.j jVar, boolean z, final int i) {
        r(z);
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.9
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.j jVar2 = jVar;
                if (jVar2 == null) {
                    return;
                }
                jVar2.j(i);
                jVar.xt();
            }
        });
    }

    private void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zQv = tlVar.qv();
        if (zQv) {
            up.j(this.v, tlVar);
            up.j(this.v, tlVar, j2, j(zQv));
            up.j(j(zQv), this.v, tlVar);
            j(zQv, tlVar, jCurrentTimeMillis - this.jy);
            com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar2 = this.w;
            if (tlVar2 != null) {
                tlVar2.up(true);
            }
        } else {
            up.j(this.f, tlVar);
            up.j(this.f, tlVar, j2, j(zQv));
            up.j(j(zQv), this.f, tlVar);
            j(zQv, tlVar, jCurrentTimeMillis - this.vl);
        }
        xt(tlVar, jCurrentTimeMillis);
        if (this.gq.get() <= 0 || this.s.get()) {
            return;
        }
        if (this.uf.get()) {
            if (zQv) {
                up.j(this.up, this.v, tlVar.xt(), true, jCurrentTimeMillis);
            }
        } else {
            if (zQv) {
                return;
            }
            up.j(this.up, this.f, tlVar.xt(), false, jCurrentTimeMillis);
        }
    }

    private void j(boolean z, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, long j2) {
        String str = z ? "缓存广告" : "实时广告";
        if (tlVar.up()) {
            if (tlVar.oq()) {
                com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", str + "： 加载缓存视频素材--end, 耗时S2： " + j2);
                return;
            }
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", str + "： 加载网络视频素材--end, 耗时S2： " + j2);
            return;
        }
        if (tlVar.m()) {
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", str + "： 加载缓存图片素材--end, 耗时S2： " + j2);
            return;
        }
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", str + "： 加载网络图片素材--end, 耗时S2：" + j2);
    }

    private void j(final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, final j jVar, com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar) {
        if (tlVar != null && this.gq.get() <= 0) {
            final boolean zQv = tlVar.qv();
            if (!cw(zQv)) {
                com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "实时素材加载成功，不需要等待实时广告, 此时渲染结果: " + this.l.get());
                tlVar.j(xtVar);
                if (j()) {
                    jVar.j(tlVar);
                    if (this.l.get()) {
                        jVar.j(this.kt);
                        return;
                    }
                    return;
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.10
                    @Override // java.lang.Runnable
                    public void run() {
                        up.r(zQv ? r.this.v : r.this.f, jCurrentTimeMillis);
                        jVar.j(tlVar);
                        if (r.this.l.get()) {
                            jVar.j(r.this.kt);
                        }
                    }
                });
                return;
            }
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "缓存广告: 素材加载成功，需要等待实时广告");
            this.w = tlVar;
            this.mi = xtVar;
            this.f8137a.set(true);
            if (this.ed.get()) {
                up();
            }
        }
    }

    private com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.m j(final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, final j jVar, final com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.xt xtVar2, final long j2) {
        return new com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.m(xtVar2, new com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw<com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae>() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.11
            private com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl m;

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void cw(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar) {
                this.m = tlVar;
                r.this.j(tlVar, mVar, jVar, xtVar, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw
            public void xt(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar) {
                com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar2 = this.m;
                if (tlVar2 != null) {
                    tlVar2.up(true);
                }
                r.this.j(tlVar, mVar, jVar, xtVar, j2, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.cw
            public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar) {
                r.this.j(mVar, aeVar, jVar, j2);
            }
        });
    }

    private com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.j j(final com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, final j jVar) {
        return new com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.j(new com.bytedance.sdk.openadsdk.core.component.splash.cw.j.cw(this.up, "splash_ad", mVar, tlVar, this.xt), new com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r<g, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae>() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.2
            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public void xt(g gVar) {
                r.this.up(mVar.up());
                if (r.this.cw(gVar.cw())) {
                    com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "缓存渲染成功 需要等待实时广告: ");
                    if (r.this.wq.get() && !r.this.rn.get()) {
                        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "已经超时走缓存广告");
                        r.this.rn.set(true);
                        jVar.j(gVar);
                    }
                    r.this.p.set(true);
                    r.this.tj = gVar;
                    return;
                }
                r.this.l.set(true);
                r.this.kt = gVar;
                if (r.this.gq.get() == 2) {
                    if (!r.this.vl()) {
                        jVar.j(gVar);
                    } else {
                        if (r.this.uf.get()) {
                            return;
                        }
                        jVar.j(gVar);
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r
            public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar) {
                if (!r.this.cw(aeVar.tl())) {
                    r.this.l.set(false);
                    jVar.cw(aeVar);
                } else {
                    r.this.p.set(false);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r
            public void j() {
                r.this.xt(mVar);
            }
        }, this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.j jVar, boolean z) {
        if (jVar == null) {
            return;
        }
        int iCw = cw(j(mVar.up()));
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "渲染 timeout " + iCw);
        if (this.s.get()) {
            return;
        }
        if (j(mVar.xt(), z) && this.m != null && iCw <= 0) {
            iCw = 0;
        }
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "开始渲染 isCache " + mVar.up());
        j(jVar, mVar.up(), iCw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(g gVar) {
        if (gVar == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zCw = gVar.cw();
        if (zCw) {
            up.j(j(zCw), this.ch, gVar);
            this.ch.r(jCurrentTimeMillis - this.qv);
            this.ch.r(this.j);
            this.ch.j(zCw);
            up.j(j(zCw), this.ch);
            up.xt(j(zCw), this.ch);
        } else {
            up.j(j(zCw), this.x, gVar);
            this.x.r(jCurrentTimeMillis - this.qv);
            this.x.r(this.j);
            this.x.j(zCw);
            up.j(j(zCw), this.x);
            up.xt(j(zCw), this.x);
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "开屏广告渲染--end, 耗时S3： " + (jCurrentTimeMillis - this.ws));
        }
        StringBuilder sb = new StringBuilder("渲染成功回调 开屏广告类型： ");
        sb.append(zCw ? "缓存" : "实时");
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", sb.toString());
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "加载开屏广告--end，总耗时： " + (jCurrentTimeMillis - this.qv));
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "加载开屏广告--end，getReqId： " + j(zCw).ej());
    }

    private void j(String str, int i, int i2) {
        int iAz = v.xt().az(str);
        if (iAz == 1) {
            this.tl = i > 0 ? Math.min(i, i2) : Math.max(i2, 500);
        } else if (iAz != 2) {
            this.tl = i > 0 ? Math.max(i, i2) : Math.max(i2, 500);
        } else {
            this.tl = i > 0 ? i : Math.max(i2, 500);
        }
        int iCurrentTimeMillis = (int) (((long) this.tl) - (System.currentTimeMillis() - this.cw.tl));
        if (iCurrentTimeMillis <= 0) {
            iCurrentTimeMillis = this.tl;
        }
        this.tl = iCurrentTimeMillis;
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "splashTimeOutControlType = " + iAz + "; devTimeOut = " + i2 + "; cloudTimeOut = " + i + "; realTimeOut = " + this.tl);
        this.m.sendEmptyMessageDelayed(2, (long) this.tl);
        j(this.tl);
    }

    private void j(int i) {
        int iOq = v.xt().oq(this.ae);
        if (iOq >= i || iOq <= 0 || !vl() || this.m == null) {
            return;
        }
        int i2 = i - iOq;
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "buffer time: " + iOq + "  减去buffer time后超时时间：" + i2);
        this.m.sendEmptyMessageDelayed(4, (long) i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, j jVar, com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar, boolean z) {
        if (this.s.get()) {
            return;
        }
        xt(tlVar, System.currentTimeMillis());
        if (tlVar.qv()) {
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "缓存广告： 素材首包回调");
            this.la.set(true);
        } else {
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "实时广告： 素材首包回调");
            this.h.set(true);
        }
        up.j(tlVar.qv() ? this.v : this.f, 3);
        m(tlVar.qv());
        if (z) {
            j(tlVar, mVar, jVar);
        } else {
            j(tlVar, mVar, jVar, xtVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl tlVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, j jVar, com.bytedance.sdk.openadsdk.i.cw.xt.xt xtVar, long j2, boolean z) {
        if (tlVar == null) {
            return;
        }
        j(mVar, mVar.up(), false);
        if (this.s.get()) {
            return;
        }
        if (xtVar instanceof com.bytedance.sdk.openadsdk.core.component.splash.r.j) {
            ((com.bytedance.sdk.openadsdk.core.component.splash.r.j) xtVar).j(tlVar, false);
        }
        j(tlVar, j2);
        if (tlVar.qv() && this.la.get()) {
            return;
        }
        if (tlVar.qv() || !this.h.get()) {
            if (j(tlVar.xt(), tlVar.up()) || j(mVar.xt())) {
                up.j(tlVar.qv() ? this.v : this.f, 2);
                m(tlVar.qv());
            }
            if (z) {
                j(tlVar, mVar, jVar);
            } else {
                j(tlVar, mVar, jVar, xtVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae aeVar, j jVar, long j2) {
        if (aeVar == null) {
            return;
        }
        boolean zTl = aeVar.tl();
        if (!cw(zTl)) {
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "实时cac广告: 素材加载失败，直接给回调");
            jVar.xt(aeVar);
        } else {
            com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", "缓存广告: 素材加载失败");
            this.f8137a.set(false);
            if (this.ed.get()) {
                jVar.xt(aeVar);
            }
        }
        j(mVar, zTl, false);
        int i = aeVar.m() ? -14 : -7;
        if (!aeVar.m()) {
            m.j(j2, false, false, j(aeVar.tl()), i, aeVar.up());
        }
        com.bytedance.sdk.openadsdk.core.ae.j.j("Splash_FullLink", (zTl ? "缓存广告" : "实时广告") + "加载素材失败 " + aeVar.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m mVar, boolean z, boolean z2) {
        if (z) {
            return;
        }
        try {
            if (this.gq.get() > 0 && !this.uf.get()) {
                com.bytedance.sdk.openadsdk.core.ae.j.j("lqmt", "该实时广告已回调媒体");
            } else {
                if (com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.up.j(this.xt, this.cw)) {
                    return;
                }
                if (this.gq.get() > 0 || this.oq.cw()) {
                    this.g.j(mVar, this.xt, z2, this.j);
                }
            }
        } catch (Exception unused) {
        }
    }

    private void j(boolean z, int i) {
        (z ? this.ch : this.x).up(i);
    }

    public static boolean j() {
        return (com.bytedance.sdk.openadsdk.core.cw.up.j().vl() & 256) == 256;
    }

    public static boolean j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        return com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.up.j(xtVar, new nd()) && (com.bytedance.sdk.openadsdk.core.cw.up.j().vl() & 4) == 4;
    }
}
