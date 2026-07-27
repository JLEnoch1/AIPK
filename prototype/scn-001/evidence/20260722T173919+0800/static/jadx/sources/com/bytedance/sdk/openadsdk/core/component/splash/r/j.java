package com.bytedance.sdk.openadsdk.core.component.splash.r;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.EmptyView;
import com.bytedance.sdk.openadsdk.core.av.j;
import com.bytedance.sdk.openadsdk.core.component.splash.SplashClickBarBtn;
import com.bytedance.sdk.openadsdk.core.component.splash.TsView;
import com.bytedance.sdk.openadsdk.core.component.splash.ae;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.cw.r;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.ae;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.g;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.m;
import com.bytedance.sdk.openadsdk.core.component.splash.cw.j.tl;
import com.bytedance.sdk.openadsdk.core.component.splash.up;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.qv.xt.cw;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.j;
import com.bytedance.sdk.openadsdk.core.rn.rn;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.ff;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.qv;
import com.bytedance.sdk.openadsdk.core.tj.xq;
import com.bytedance.sdk.openadsdk.core.tj.zz;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.core.xt.j.cw.cw;
import com.bytedance.sdk.openadsdk.core.xt.j.j.j;
import com.bytedance.sdk.openadsdk.mediation.MediationSplashManagerDefault;
import defpackage.o95;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j extends com.bytedance.sdk.openadsdk.i.cw.xt.xt implements l.j, TsView.j {
    protected xt ae;
    private com.bytedance.sdk.openadsdk.core.component.splash.j.j aq;
    protected ae ch;
    protected cw cw;
    private boolean e;
    protected boolean f;
    private Context gx;
    protected m i;
    protected TsView j;
    private boolean k;
    private r<g, ae> kc;
    protected com.bytedance.sdk.openadsdk.core.v.j.xt l;
    protected com.bytedance.sdk.openadsdk.core.video.nativevideo.r la;
    protected View.OnTouchListener m;
    private String n;
    private float nd;
    protected boolean p;
    protected SoftReference<com.bytedance.sdk.openadsdk.i.cw.j.cw> r;
    private float rh;
    private com.bytedance.sdk.openadsdk.core.component.splash.ae ry;
    private com.bytedance.sdk.openadsdk.r.j.xt.j.xt sm;
    protected boolean tj;
    protected com.bytedance.sdk.openadsdk.r.j.xt.j.j tl;
    protected com.bytedance.sdk.openadsdk.core.xt.j up;
    protected tl w;
    private Activity xq;
    protected n xt;
    private com.bytedance.sdk.openadsdk.i.cw.cw.xt zz;
    protected AtomicBoolean g = new AtomicBoolean(false);
    protected final Map<String, Object> oq = new HashMap();
    private Double ol = null;
    private boolean hh = false;
    private boolean z = false;
    protected boolean qv = false;
    protected int vl = 3;
    protected int jy = -1;
    private final l hl = new l(Looper.getMainLooper(), this);
    protected boolean ws = false;
    protected boolean az = false;
    protected long av = 0;
    protected Map<String, Object> mi = new HashMap();
    protected AtomicBoolean kt = new AtomicBoolean(false);
    protected boolean v = true;
    protected boolean x = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.component.splash.j f8140b = new com.bytedance.sdk.openadsdk.core.component.splash.j();
    private boolean q = false;
    private long qb = 0;
    private long ya = 5;
    protected AtomicBoolean s = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected AtomicBoolean f8139a = new AtomicBoolean(false);
    protected AtomicBoolean h = new AtomicBoolean(false);
    private boolean ff = true;
    protected AtomicBoolean gq = new AtomicBoolean(false);
    protected int rn = -1;
    protected int wq = -1;
    protected final AtomicBoolean uf = new AtomicBoolean(false);
    private final AtomicBoolean rr = new AtomicBoolean(false);
    protected final AtomicInteger ed = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected com.bytedance.sdk.openadsdk.core.component.splash.countdown.xt f8141c = null;
    private boolean st = false;
    private int pz = 0;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.component.splash.r.j$j, reason: collision with other inner class name */
    private static class C0328j implements j.xt {
        n j;

        public C0328j(n nVar) {
            this.j = nVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.rn.j.xt
        public void j() {
            com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.j, "splash_ad", "splash_enter_foreground", System.currentTimeMillis());
        }

        @Override // com.bytedance.sdk.openadsdk.core.rn.j.xt
        public void xt() {
            com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.j, "splash_ad", "splash_enter_background", System.currentTimeMillis());
        }
    }

    public interface xt {
        void w_();
    }

    private void av() {
        if (!this.p || this.j == null) {
            return;
        }
        n nVar = this.xt;
        if ((nVar == null || nVar.bw() == null || this.xt.bw().xt() != 0) ? false : true) {
            this.j.setVideoViewVisibility(8);
        } else {
            this.j.setVideoViewVisibility(0);
            this.j.setVoiceViewListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    j.this.j.setVoiceViewImageDrawable(j.this.ff ? kt.cw(j.this.gx, "tt_splash_unmute") : kt.cw(j.this.gx, "tt_splash_mute"));
                    j.this.ff = !r2.ff;
                    j jVar = j.this;
                    com.bytedance.sdk.openadsdk.core.video.nativevideo.r rVar = jVar.la;
                    if (rVar != null) {
                        rVar.xt(jVar.ff);
                    }
                }
            });
        }
    }

    private void f() {
        boolean z = false;
        this.k = false;
        com.bytedance.sdk.openadsdk.core.component.splash.ae aeVar = new com.bytedance.sdk.openadsdk.core.component.splash.ae();
        this.ry = aeVar;
        aeVar.j(this.gx, this.xt);
        if (!this.f8140b.cw() && tj()) {
            z = true;
        }
        if (z) {
            SoftReference<com.bytedance.sdk.openadsdk.i.cw.j.cw> softReference = this.r;
            if (softReference == null) {
                this.ry.j(this.n, this.jy, this.f8140b, null);
            } else {
                this.ry.j(this.n, this.jy, this.f8140b, softReference.get());
            }
            this.f = true;
            this.ry.j(2);
            com.bytedance.sdk.openadsdk.core.component.splash.j jVar = this.f8140b;
            if (jVar != null) {
                jVar.j(this);
            }
        }
    }

    private void i() {
        EmptyView emptyView = new EmptyView(this.gx, this.j, this.xt.at());
        emptyView.j(this.xt, this.n);
        emptyView.setAdType(3);
        this.j.addView(emptyView);
        emptyView.setCallback(new EmptyView.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.4
            private volatile boolean xt = false;

            private void cw() {
                boolean z = true;
                if (!this.xt) {
                    this.xt = true;
                    if (j.this.xt.jl() == 4) {
                        com.bytedance.sdk.openadsdk.l.ae.j(new com.bytedance.sdk.component.oq.g("splash_register_download") { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                TsView tsView;
                                Context context;
                                j jVar = j.this;
                                jVar.up(hh.j(jVar.xt) != 1);
                                cw cwVar = j.this.cw;
                                if (cwVar != null) {
                                    cwVar.j(false);
                                }
                                j jVar2 = j.this;
                                if (jVar2.cw == null || (tsView = jVar2.j) == null || tsView.getParent() == null) {
                                    return;
                                }
                                try {
                                    context = ((View) j.this.j.getParent()).getContext();
                                } catch (Exception unused) {
                                    context = null;
                                }
                                if (context instanceof Activity) {
                                    j.this.cw.j((Activity) context);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                cw cwVar = j.this.cw;
                if (cwVar != null) {
                    try {
                        cwVar.j(false);
                        j jVar = j.this;
                        if (hh.j(jVar.xt) == 1) {
                            z = false;
                        }
                        jVar.m(z);
                    } catch (Exception unused) {
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j(boolean z) {
                cw cwVar = j.this.cw;
                if (cwVar == null || !z) {
                    return;
                }
                cwVar.j();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void xt() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j() {
                cw();
            }

            @Override // com.bytedance.sdk.openadsdk.core.EmptyView.j
            public void j(View view, Map<String, Object> map) {
                m mVar;
                cw();
                j.this.av = System.currentTimeMillis();
                xt xtVar = j.this.ae;
                if (xtVar != null) {
                    xtVar.w_();
                }
                j jVar = j.this;
                n nVar = jVar.xt;
                if (nVar != null && (mVar = jVar.i) != null) {
                    nVar.tl(mVar.up());
                    j.this.mi.put("cache_type", Integer.valueOf(v.xt().g(uf.g(j.this.xt))));
                    j jVar2 = j.this;
                    jVar2.mi.put("splash_show_time_type", Integer.valueOf(jVar2.wq));
                }
                if (map != null && map.containsKey("show_send_type")) {
                    j.this.mi.put("show_send_type", map.get("show_send_type"));
                }
                j jVar3 = j.this;
                jVar3.mi.put("is_repeat", Boolean.valueOf(jVar3.kt.get()));
                j.this.uf.set(true);
                if (!j.this.rr.get()) {
                    j.this.rr.set(true);
                    j jVar4 = j.this;
                    n nVar2 = jVar4.xt;
                    String str = jVar4.n;
                    j jVar5 = j.this;
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(nVar2, str, jVar5.mi, jVar5.ol);
                    com.bytedance.sdk.openadsdk.core.a.j.j().r();
                    n nVar3 = j.this.xt;
                    rn.j(nVar3 != null ? nVar3.ae() : 0);
                }
                j.this.kt();
                if (!j.this.st) {
                    j.this.mi();
                }
                j jVar6 = j.this;
                jVar6.r(jVar6.g.get());
                boolean zRs = v.xt().rs();
                j jVar7 = j.this;
                if (jVar7.tl != null && (!jVar7.kt.getAndSet(true) || zRs)) {
                    j jVar8 = j.this;
                    jVar8.tl.j(jVar8);
                    n nVar4 = j.this.xt;
                    if (nVar4 != null && nVar4.up() && j.this.xt.m125if() != null) {
                        com.bytedance.sdk.openadsdk.ae.j.j().j(j.this.gx, j.this.xt.m125if().xt());
                    }
                }
                j.this.w();
                j.this.h.set(true);
                TsView tsView = j.this.j;
                if (tsView != null) {
                    tsView.setIsShowSuccess(true);
                }
                j.this.cw(true);
            }
        });
        if (!this.st) {
            emptyView.setNeedCheckingShow(true);
        }
        this.oq.put("splash_show_type", Integer.valueOf(this.jy));
        com.bytedance.sdk.openadsdk.core.xt.j jVar = new com.bytedance.sdk.openadsdk.core.xt.j(this.gx, this.xt, this.n, 4) { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.5
            @Override // com.bytedance.sdk.openadsdk.core.xt.xt, com.bytedance.sdk.openadsdk.core.xt.r
            public void j(View view, qv qvVar) {
                if ((view instanceof SplashClickBarBtn) && j.this.qv) {
                    return;
                }
                super.j(view, qvVar);
            }
        };
        this.up = jVar;
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this);
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.up.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(this.oq);
        j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) this.up.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class), emptyView);
        this.up.xt(this.j.getDislikeView());
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.up.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(new j.InterfaceC0376j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.6
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.j.j.InterfaceC0376j
            public void j(View view, int i) {
                j jVar2 = j.this;
                com.bytedance.sdk.openadsdk.core.jy.cw.xt(jVar2.av, jVar2.xt);
                j jVar3 = j.this;
                com.bytedance.sdk.openadsdk.r.j.xt.j.j jVar4 = jVar3.tl;
                if (jVar4 != null) {
                    jVar4.xt(jVar3);
                }
                j.this.qv();
            }
        });
        this.j.setSkipListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                j.this.oq();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kt() {
        TsView tsView = this.j;
        if (tsView != null) {
            tsView.j(this.xt.im(), this.up);
            if (hh.j(this.xt) == 1) {
                vl();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mi() {
        TsView tsView = this.j;
        if (tsView != null && tsView.getChildCount() > 0) {
            for (int i = 0; i < this.j.getChildCount(); i++) {
                View childAt = this.j.getChildAt(i);
                if (childAt != null && (childAt instanceof EmptyView)) {
                    this.j.removeView(childAt);
                    return;
                }
            }
        }
    }

    private boolean tj() {
        return (!xq.j(this.xt) || this.ws || this.az || this.tj) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (!this.e) {
            this.v = false;
            return;
        }
        if (this.q) {
            return;
        }
        this.q = true;
        com.bytedance.sdk.openadsdk.core.component.splash.j jVar = this.f8140b;
        if (jVar != null) {
            jVar.j();
            this.f8140b = null;
        }
        com.bytedance.sdk.openadsdk.core.video.nativevideo.r rVar = this.la;
        if (rVar != null) {
            rVar.oq();
        }
        this.tl = null;
        this.cw = null;
        this.xq = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        oq.i().r().xt(new C0328j(this.xt));
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public void j(ViewGroup viewGroup) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public View xt() {
        return null;
    }

    private void az() {
        if (this.xt == null) {
            return;
        }
        try {
            this.qv = false;
            TsView tsView = new TsView(this.gx, this.n, this.xt);
            this.j = tsView;
            tsView.setAttachedToWindowListener(this);
            av();
            this.j.setCountDownViewPosition(this.xt);
            if (this.xt.zz() == 0) {
                TsView tsView2 = this.j;
                if (tsView2 != null) {
                    tsView2.setAdlogoViewVisibility(8);
                }
            } else {
                TsView tsView3 = this.j;
                if (tsView3 != null) {
                    tsView3.setAdlogoViewVisibility(0);
                }
            }
            if (this.xt.fz() <= 0) {
                xt(3);
            } else {
                int iFz = this.xt.fz();
                this.vl = iFz;
                xt(iFz);
            }
            j(this.xt);
            i();
        } catch (ArrayIndexOutOfBoundsException e) {
            vl.r("sbr", e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(final boolean z) {
        final String strFs = this.xt.fs();
        this.cw.j(new com.bytedance.sdk.openadsdk.core.qv.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.2
            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void cw(long j, long j2, String str, String str2) {
                SoftReference<com.bytedance.sdk.openadsdk.i.cw.j.cw> softReference = j.this.r;
                if (softReference != null && softReference.get() != null) {
                    j.this.r.get().cw(j, j2, str, str2);
                }
                if (!z || j <= 0) {
                    return;
                }
                j.C0308j.j(strFs, 4, (int) ((j2 * 100) / j));
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j() {
                SoftReference<com.bytedance.sdk.openadsdk.i.cw.j.cw> softReference = j.this.r;
                if (softReference != null && softReference.get() != null) {
                    j.this.r.get().j();
                }
                if (z) {
                    j.C0308j.j(strFs, 1, 0);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void xt(long j, long j2, String str, String str2) {
                SoftReference<com.bytedance.sdk.openadsdk.i.cw.j.cw> softReference = j.this.r;
                if (softReference != null && softReference.get() != null) {
                    j.this.r.get().xt(j, j2, str, str2);
                }
                if (!z || j <= 0) {
                    return;
                }
                j.C0308j.j(strFs, 2, (int) ((j2 * 100) / j));
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(long j, long j2, String str, String str2) {
                SoftReference<com.bytedance.sdk.openadsdk.i.cw.j.cw> softReference = j.this.r;
                if (softReference != null && softReference.get() != null) {
                    j.this.r.get().j(j, j2, str, str2);
                }
                if (!z || j <= 0) {
                    return;
                }
                j.C0308j.j(strFs, 3, (int) ((j2 * 100) / j));
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(long j, String str, String str2) {
                SoftReference<com.bytedance.sdk.openadsdk.i.cw.j.cw> softReference = j.this.r;
                if (softReference != null && softReference.get() != null) {
                    j.this.r.get().j(j, str, str2);
                }
                if (z) {
                    j.C0308j.j(strFs, 5, 100);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.qv.xt.j
            public void j(String str, String str2) {
                SoftReference<com.bytedance.sdk.openadsdk.i.cw.j.cw> softReference = j.this.r;
                if (softReference != null && softReference.get() != null) {
                    j.this.r.get().j(str, str2);
                }
                if (z) {
                    j.C0308j.j(strFs, 6, 100);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void up(boolean z) {
        this.cw = com.bytedance.sdk.openadsdk.core.qv.tl.j(this.gx, this.xt, this.n, false);
        m(z);
        com.bytedance.sdk.openadsdk.core.xt.j jVar = this.up;
        if (jVar != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(this.cw);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.ae ae() {
        return new MediationSplashManagerDefault();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.TsView.j
    public void g() {
        cw cwVar = this.cw;
        if (cwVar != null) {
            cwVar.xt();
        }
        n nVar = this.xt;
        if (nVar != null) {
            x.j(nVar.uv());
        }
        n nVar2 = this.xt;
        rn.xt(nVar2 != null ? nVar2.ae() : 0);
        com.bytedance.sdk.openadsdk.core.component.splash.countdown.xt xtVar = this.f8141c;
        if (xtVar != null) {
            xtVar.j();
        }
        up.j(1, this.xt, this.n, this.pz);
    }

    protected void jy() {
        f();
        com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.av, this.xt);
        com.bytedance.sdk.openadsdk.r.j.xt.j.j jVar = this.tl;
        if (jVar != null && !this.qv) {
            this.qv = true;
            jVar.j(this, 2);
            cw(false);
        }
        ws();
    }

    protected void oq() {
        if (!this.az) {
            this.az = true;
            this.qv = true;
            if (!TextUtils.isEmpty(this.xt.os())) {
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.av > 0 ? System.currentTimeMillis() - this.av : 0L, this.xt);
            }
            f();
            com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.av, this.xt);
            cw(false);
            ws();
        }
        com.bytedance.sdk.openadsdk.r.j.xt.j.j jVar = this.tl;
        if (jVar != null) {
            jVar.j(this, 1);
        }
    }

    protected void qv() {
        this.hl.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.9
            @Override // java.lang.Runnable
            public void run() {
                j.this.ws = true;
                if (!com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.j) {
                    if (j.this.ry != null) {
                        j.this.ry.xt();
                    }
                } else {
                    com.bytedance.sdk.openadsdk.core.qv.cw.cw.m.j = false;
                    cw cwVar = j.this.cw;
                    if (cwVar instanceof com.bytedance.sdk.openadsdk.core.qv.cw.up) {
                        ((com.bytedance.sdk.openadsdk.core.qv.cw.up) cwVar).tl().j(new com.bytedance.sdk.openadsdk.core.qv.cw.j.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.9.1
                            @Override // com.bytedance.sdk.openadsdk.core.qv.cw.j.j
                            public void j() {
                                if (j.this.ry != null) {
                                    j.this.ry.xt();
                                }
                            }
                        });
                    }
                }
            }
        }, 100L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.TsView.j
    public void tl() {
        AtomicBoolean atomicBoolean = this.h;
        if (atomicBoolean != null && atomicBoolean.get()) {
            vl.cw("开屏view重复展示");
            TsView tsView = this.j;
            if (tsView != null && tsView.getCountDownView() != null && this.j.getCountDownView().getView() != null) {
                this.j.getCountDownView().getView().setVisibility(0);
            }
            r(this.g.get());
        }
        this.pz = 1;
    }

    protected void vl() {
        ff ffVarGr;
        n nVar = this.xt;
        if (nVar == null || (ffVarGr = nVar.gr()) == null || ffVarGr.g() != 5) {
            return;
        }
        final int iAz = ffVarGr.az();
        final ff.j jVarWs = ffVarGr.ws();
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.10
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                j jVar;
                com.bytedance.sdk.openadsdk.core.xt.j jVar2;
                TsView tsView;
                int iR = ed.r(j.this.gx, view.getWidth());
                int iR2 = ed.r(j.this.gx, view.getHeight());
                int iR3 = ed.r(j.this.gx, motionEvent.getX());
                int iR4 = ed.r(j.this.gx, motionEvent.getY());
                boolean z = iR3 >= jVarWs.j() && iR4 >= jVarWs.cw() && iR - iR3 >= jVarWs.xt() && iR2 - iR4 >= jVarWs.r();
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            j.this.rh = motionEvent.getY();
                        }
                    } else {
                        if (!z) {
                            return false;
                        }
                        j.this.rh = motionEvent.getY();
                        int iR5 = ed.r(j.this.gx, Math.abs(j.this.rh - j.this.nd));
                        if (j.this.rh - j.this.nd < 0.0f && iR5 > iAz && (jVar2 = (jVar = j.this).up) != null && (tsView = jVar.j) != null) {
                            jVar2.onClick(tsView);
                        }
                    }
                } else {
                    if (!z) {
                        return false;
                    }
                    j.this.nd = motionEvent.getY();
                }
                return true;
            }
        };
        this.m = onTouchListener;
        TsView tsView = this.j;
        if (tsView != null) {
            tsView.setSlideUpTouchListener(onTouchListener);
        }
    }

    protected void ws() {
        oq.i().g(true);
        com.bytedance.sdk.openadsdk.core.rn.j jVarR = oq.i().r();
        if (jVarR == null) {
            return;
        }
        jVarR.xt((j.xt) null);
    }

    protected void cw(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.splash.j.j jVar = this.aq;
        if (jVar != null) {
            jVar.j(this.kc, this.xt, this.zz, z);
        }
    }

    protected void r(boolean z) {
        if (z || this.j == null) {
            return;
        }
        if (this.ed.get() == 2 && zz.j(this.xt)) {
            com.bytedance.sdk.openadsdk.core.component.splash.countdown.xt xtVar = this.f8141c;
            if (xtVar != null) {
                xtVar.xt();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.component.splash.countdown.r countDownView = this.j.getCountDownView();
        if (countDownView != null) {
            countDownView.setCountdownListener(new com.bytedance.sdk.openadsdk.core.component.splash.countdown.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.11
                @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.j
                public void j() {
                    j.this.jy();
                }
            });
            countDownView.j(false);
            countDownView.j();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public void m() {
        if (!this.g.getAndSet(true)) {
            up.j(2, this.xt, this.n, 0);
        }
        TsView tsView = this.j;
        if (tsView != null) {
            tsView.setSkipIconVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public View cw() {
        com.bytedance.sdk.openadsdk.core.component.splash.ae aeVar;
        if (this.f && (aeVar = this.ry) != null) {
            return aeVar.j();
        }
        return null;
    }

    protected void j(com.bytedance.sdk.openadsdk.core.component.splash.cw.j.cw cwVar, r<g, ae> rVar, com.bytedance.sdk.openadsdk.core.component.splash.j.j jVar) {
        if (cwVar == null || rVar == null) {
            return;
        }
        this.aq = jVar;
        this.gq.set(cwVar.g());
        this.kc = rVar;
        ae aeVar = new ae();
        this.ch = aeVar;
        aeVar.xt(cwVar.g());
        this.ch.j(cwVar.xt());
        this.ch.j(this);
        this.gx = cwVar.getContext();
        this.n = cwVar.m();
        this.i = cwVar.r();
        boolean z = true;
        j(cwVar.up(), true);
        this.zz = cwVar.ae();
        m mVar = this.i;
        if (mVar == null) {
            this.ch.xt(3);
            this.ch.j("render splash ad model is null");
            rVar.j(this.ch);
        } else {
            if (this.w == null) {
                this.ch.xt(3);
                this.ch.j("render splash material is null");
                rVar.j(this.ch);
                return;
            }
            this.xt = mVar.xt();
            boolean zLv = v.xt().lv();
            if (!v.xt().ua() && !zLv) {
                z = false;
            }
            this.st = z;
            az();
        }
    }

    public void xt(boolean z) {
        this.p = z;
        av();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public Map<String, Object> up() {
        n nVar = this.xt;
        if (nVar == null) {
            return null;
        }
        h hVar = nVar.fp().get(0);
        if (hVar == null) {
            return this.xt.lg();
        }
        if (!hVar.m()) {
            return this.xt.lg();
        }
        String strJ = hVar.j();
        Map<String, Object> mapLg = this.xt.lg();
        mapLg.put("image_url", strJ);
        return mapLg;
    }

    private void xt(int i) {
        TsView tsView = this.j;
        if (tsView != null) {
            tsView.setCountDownTime(i);
        }
    }

    private void xt(ViewGroup viewGroup) {
        TsView tsView;
        if (!this.f || (tsView = this.j) == null || this.xt == null || this.ry == null || this.e) {
            return;
        }
        ViewParent parent = tsView.getParent();
        this.e = true;
        ViewGroup viewGroupJ = this.ry.j();
        if (viewGroupJ == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.video.nativevideo.r rVar = this.la;
        if (rVar != null) {
            rVar.m();
        }
        if (viewGroupJ.getParent() != null) {
            ((ViewGroup) viewGroupJ.getParent()).removeView(viewGroupJ);
        }
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).addView(viewGroupJ);
            ed.tl(this.j);
            this.j.removeAllViews();
            this.j = null;
        }
        viewGroupJ.setOnClickListener(null);
        viewGroupJ.setOnTouchListener(null);
        if (this.x) {
            com.bytedance.sdk.openadsdk.core.video.nativevideo.r rVar2 = this.la;
            if (rVar2 != null) {
                rVar2.oq();
            }
            this.la = null;
        }
        this.ry.j(this.la, new ae.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.3
            @Override // com.bytedance.sdk.openadsdk.core.component.splash.ae.j
            public Context getActivity() {
                return j.this.xq;
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.ae.j
            public void j(long j) {
                j.this.hl.removeMessages(1);
                if (j < 0) {
                    j.this.hl.sendEmptyMessageDelayed(1, 1000L);
                } else {
                    if (j == 0) {
                        j.this.hl.sendEmptyMessage(2);
                        return;
                    }
                    j.this.ya = j;
                    j.this.qb = 0L;
                    j.this.hl.sendEmptyMessageDelayed(1, 1000L);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.ae.j
            public void xt() {
                j.this.k = true;
                j.this.v();
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.splash.ae.j
            public void j() {
                j.this.hl.removeMessages(1);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public int r() {
        n nVar = this.xt;
        if (nVar == null) {
            return -1;
        }
        return nVar.jl();
    }

    public synchronized void j(tl tlVar, boolean z) {
        if (this.w == null || !z) {
            this.w = tlVar;
            if (tlVar != null) {
                xt(tlVar.up());
                this.l = tlVar.r();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void xt(Double d) {
        this.ol = d;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public PluginValueSet j() {
        return o95.j(super.j()).e(1, com.bytedance.sdk.openadsdk.core.h.xt).k();
    }

    protected void j(xt xtVar) {
        this.ae = xtVar;
    }

    private void j(n nVar) {
        TsView tsView;
        if (nVar == null || (tsView = this.j) == null) {
            return;
        }
        tsView.j(nVar);
    }

    public void j(final com.bytedance.sdk.openadsdk.core.xt.j.cw.cw cwVar, final EmptyView emptyView) {
        cwVar.j(new cw.j() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.r.j.8
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.j
            public boolean j() {
                cwVar.j(emptyView);
                cwVar.j(j.this.mi);
                cwVar.j(j.this.n);
                cwVar.j(j.this.ol);
                return j.this.uf.get();
            }
        });
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        int i = message.what;
        if (i == 1) {
            long j = this.qb + 1;
            this.qb = j;
            if (j >= this.ya) {
                this.hl.sendEmptyMessage(2);
                return;
            } else {
                this.hl.sendEmptyMessageDelayed(1, 1000L);
                return;
            }
        }
        if (i != 2) {
            return;
        }
        if (!this.k && xq.j(this.xt)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("splash_card_close_type", 0);
                com.bytedance.sdk.openadsdk.core.jy.cw.xt(this.xt, "splash_ad", "splash_card_close", jSONObject);
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        v();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.TsView.j
    public void j(boolean z) {
        com.bytedance.sdk.openadsdk.core.component.splash.countdown.xt xtVar = this.f8141c;
        if (xtVar != null) {
            xtVar.j(z);
        }
        this.pz++;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public void j(com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
        if (cwVar == null) {
            return;
        }
        this.r = new SoftReference<>(cwVar);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public void j(com.bytedance.sdk.openadsdk.r.j.xt.j.j jVar) {
        this.tl = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public void j(com.bytedance.sdk.openadsdk.r.j.xt.j.xt xtVar) {
        this.sm = xtVar;
        com.bytedance.sdk.openadsdk.core.component.splash.j jVar = this.f8140b;
        if (jVar != null) {
            jVar.j(xtVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.xt
    public void j(ViewGroup viewGroup, Activity activity) {
        this.xq = activity;
        xt(viewGroup);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d) {
        if (this.hh) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.l.j(this.xt, d);
        this.hh = true;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d, String str, String str2) {
        if (this.z) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.l.j(this.xt, d, str, str2);
        this.z = true;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
        n nVar = this.xt;
        if (nVar != null) {
            x.j(nVar.uv(), xtVar, com.bytedance.sdk.openadsdk.i.cw.j.xt.class);
        }
    }

    public void j(int i) {
        this.rn = i;
    }
}
