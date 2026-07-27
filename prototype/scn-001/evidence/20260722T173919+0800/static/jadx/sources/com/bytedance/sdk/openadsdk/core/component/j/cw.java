package com.bytedance.sdk.openadsdk.core.component.j;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.baidu.mapapi.SDKInitializer;
import com.bykv.vk.openvk.component.video.api.r.cw;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.f.r;
import com.bytedance.sdk.openadsdk.core.live.EcMallWebView;
import com.bytedance.sdk.openadsdk.core.multipro.xt.j;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.rn;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.ed;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeDrawVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.i.cw.xt.jy;
import com.bytedance.sdk.openadsdk.l.ae;
import com.bytedance.sdk.openadsdk.m.cw.i;
import com.bytedance.sdk.openadsdk.mediation.MediationNativeManagerDefault;
import com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.up;
import com.bytedance.sdk.openadsdk.res.layout.LazeLayout;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends com.bytedance.sdk.openadsdk.i.cw.xt implements cw.InterfaceC0184cw, cw.r, com.bykv.vk.openvk.component.video.api.xt.j, j.InterfaceC0343j, LazeLayout.j<NativeVideoTsView>, com.bytedance.sdk.openadsdk.res.layout.j<NativeVideoTsView> {
    private int ae;
    private n av;
    private volatile boolean az;
    int cw;
    private boolean g;
    private com.bytedance.sdk.openadsdk.ch.j.xt.j.j i;
    protected com.bytedance.sdk.openadsdk.core.multipro.xt.j j;
    private com.bytedance.sdk.openadsdk.v.j.xt.j.xt jy;
    private r m;
    private LazeLayout oq;
    private volatile WeakReference<NativeVideoTsView> qv;
    private int[] r;
    private com.bytedance.sdk.openadsdk.v.j.xt.xt.j tl;
    private com.bytedance.sdk.openadsdk.v.j.xt.j.j up;
    private WeakReference<View> vl;
    private volatile int ws;
    com.bytedance.sdk.openadsdk.i.cw.cw.xt xt;

    cw(Context context, n nVar, int i, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        super(new r(context, nVar, i, xtVar, true));
        this.r = null;
        this.g = false;
        this.oq = null;
        this.qv = null;
        this.vl = null;
        this.i = new com.bytedance.sdk.openadsdk.ch.j.xt.j.j(null) { // from class: com.bytedance.sdk.openadsdk.core.component.j.cw.4
            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void j(View view, jy jyVar) {
                if (cw.this.qv == null || cw.this.qv.get() == null) {
                    return;
                }
                ((NativeVideoTsView) cw.this.qv.get()).oq();
            }

            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void j(jy jyVar) {
            }

            @Override // com.bytedance.sdk.openadsdk.ch.j.xt.j.j
            public void xt(View view, jy jyVar) {
                if (cw.this.qv == null || cw.this.qv.get() == null) {
                    return;
                }
                ((NativeVideoTsView) cw.this.qv.get()).oq();
            }
        };
        r rVar = (r) gq();
        this.m = rVar;
        rVar.r().j(this);
        this.cw = i;
        this.xt = xtVar;
        this.j = new com.bytedance.sdk.openadsdk.core.multipro.xt.j();
        this.av = nVar;
        int iG = uf.g(nVar);
        this.ae = iG;
        j(iG);
        this.m.j(this.i);
    }

    private View rn() {
        View view;
        WeakReference<View> weakReference = this.vl;
        if (weakReference != null && (view = weakReference.get()) != null) {
            return view;
        }
        EcMallWebView ecMallWebView = new EcMallWebView(this.m.getContext(), this.m.s(), this.cw == 9 ? 6 : 1);
        ecMallWebView.setMaterialMeta(rn.j(this.av));
        this.vl = new WeakReference<>(ecMallWebView);
        return ecMallWebView;
    }

    private boolean uf() {
        if (this.m.s() == null || this.jy == null) {
            return false;
        }
        int iFf = this.m.s().ff();
        return iFf == 1 || iFf == 2;
    }

    private int[] wq() {
        if (this.m.s() == null) {
            return null;
        }
        if (this.m.s().ve() == 166 && ed.j(this.m.s())) {
            return new int[]{ed.vl(this.m.s()), ed.jy(this.m.s())};
        }
        if (this.m.s().ly() == 1 && this.m.s().qg() == 1 && ln.az(this.m.s()) != null) {
            return ln.az(this.m.s()).oq();
        }
        if (ln.ws(this.m.s()) != null) {
            return ln.ws(this.m.s()).oq();
        }
        return null;
    }

    public int a() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public up ch() {
        return new MediationNativeManagerDefault();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt, com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public Map<String, Object> f() {
        Map<String, Object> mapF = this.m.f();
        if (this.m.s() == null || this.m.s().ve() != 166) {
            return mapF;
        }
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.m.s())) {
            int iR = ed.r(this.m.s());
            int iUp = ed.up(this.m.s());
            if (mapF == null) {
                mapF = new HashMap<>();
            }
            mapF.put("live_author_follower_count", Integer.valueOf(iR));
            mapF.put("live_watch_count", Integer.valueOf(iUp));
        }
        return mapF;
    }

    boolean h() {
        return n.xt(this.m.s());
    }

    public int l() {
        return this.ae;
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.xt.j.InterfaceC0343j
    public com.bytedance.sdk.openadsdk.core.multipro.xt.j la() {
        return this.j;
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.xt.j.InterfaceC0343j
    public boolean p() {
        return this.g;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.r
    public void p_() {
        com.bytedance.sdk.openadsdk.v.j.xt.j.j jVar = this.up;
        if (jVar != null) {
            jVar.j(this);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.InterfaceC0184cw
    public void q_() {
        com.bytedance.sdk.openadsdk.v.j.xt.j.j jVar = this.up;
        if (jVar != null) {
            jVar.xt(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.oq
    public int r() {
        r rVar = this.m;
        if (rVar != null) {
            n nVarS = rVar.s();
            int i = this.m.i();
            if (com.bytedance.sdk.openadsdk.up.j.tl(nVarS) && (i == 5 || i == 15)) {
                return nVarS.fp().get(0).cw();
            }
        }
        try {
            if (this.r == null) {
                this.r = wq();
            }
            int[] iArr = this.r;
            if (iArr != null && iArr.length >= 2) {
                return iArr[1];
            }
            return 720;
        } catch (Throwable th) {
            vl.cw("TTFeedAdImpl", "getAdViewHeight error", th);
            return 720;
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.InterfaceC0184cw
    public void r_() {
        com.bytedance.sdk.openadsdk.v.j.xt.j.j jVar = this.up;
        if (jVar != null) {
            jVar.cw(this);
        }
    }

    public NativeVideoTsView s() {
        if (this.qv != null) {
            return this.qv.get();
        }
        return null;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.InterfaceC0184cw
    public void s_() {
        com.bytedance.sdk.openadsdk.v.j.xt.j.j jVar = this.up;
        if (jVar != null) {
            jVar.r(this);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.InterfaceC0184cw
    public void t_() {
        com.bytedance.sdk.openadsdk.v.j.xt.j.j jVar = this.up;
        if (jVar != null) {
            jVar.up(this);
        }
        if (!uf() || this.az) {
            return;
        }
        this.jy.j(0);
        this.az = true;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt, com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public View tj() {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsViewXt = null;
        if (this.m.s() == null || this.m.getContext() == null) {
            return null;
        }
        if (com.bytedance.sdk.openadsdk.core.live.up.r.j(this.m.s())) {
            return rn();
        }
        Context context = this.m.getContext();
        if (!h()) {
            n nVarS = this.m.s();
            if (context != null && nVarS != null && com.bytedance.sdk.openadsdk.up.j.tl(this.m.s())) {
                return new UpieImageView(context, com.bytedance.sdk.openadsdk.up.j.g(nVarS), null);
            }
        } else {
            if (!ae.j() || !v.xt().fk().xt) {
                try {
                    nativeVideoTsViewXt = xt(context);
                } catch (Throwable unused) {
                }
                if (nativeVideoTsViewXt != null) {
                    j(nativeVideoTsViewXt);
                }
                return nativeVideoTsViewXt;
            }
            if (this.qv != null && (nativeVideoTsView = this.qv.get()) != null) {
                return nativeVideoTsView;
            }
            this.oq = new LazeLayout(context, this, this);
        }
        com.bytedance.sdk.openadsdk.core.ae.r.j().j(this.m.s()).j(this.cw).xt(this.ae);
        return this.oq;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt, com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void x() {
        NativeVideoTsView nativeVideoTsView;
        if (this.qv != null && (nativeVideoTsView = this.qv.get()) != null) {
            nativeVideoTsView.mi();
        }
        LazeLayout lazeLayout = this.oq;
        if (lazeLayout != null) {
            lazeLayout.j();
        }
        super.x();
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.oq
    public int cw() {
        r rVar = this.m;
        if (rVar != null) {
            n nVarS = rVar.s();
            int i = this.m.i();
            if (com.bytedance.sdk.openadsdk.up.j.tl(nVarS) && (i == 5 || i == 15)) {
                return nVarS.fp().get(0).xt();
            }
        }
        try {
            if (this.r == null) {
                this.r = wq();
            }
            int[] iArr = this.r;
            if (iArr != null && iArr.length >= 2) {
                return iArr[0];
            }
            return 1280;
        } catch (Throwable th) {
            vl.cw("TTFeedAdImpl", "getAdViewWidth error", th);
            return 1280;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.oq
    public com.bytedance.sdk.openadsdk.v.j.xt.xt.j xt() {
        if (!n.j(this.m.s())) {
            return null;
        }
        if (this.tl == null) {
            this.tl = new com.bytedance.sdk.openadsdk.v.j.xt.xt.j() { // from class: com.bytedance.sdk.openadsdk.core.component.j.cw.3
                private long xt = 0;

                @Override // com.bytedance.sdk.openadsdk.v.j.xt.xt.j
                public void cw() {
                    if (this.xt == 0) {
                        this.xt = SystemClock.elapsedRealtime();
                    }
                    long j = ((long) cw.this.j()) * 1000;
                    long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.xt) - j;
                    long j2 = jElapsedRealtime >= 0 ? jElapsedRealtime : 0L;
                    i.j jVar = new i.j();
                    jVar.j(j);
                    jVar.cw(j);
                    jVar.xt(j2);
                    jVar.m(0);
                    jVar.j(true);
                    com.bytedance.sdk.openadsdk.m.xt.r.r(cw.this, jVar);
                }

                @Override // com.bytedance.sdk.openadsdk.v.j.xt.xt.j
                public String j() {
                    if (cw.this.m.s() == null || cw.this.m.s().ol() != 1 || ln.ws(cw.this.m.s()) == null) {
                        return null;
                    }
                    if (!cw.this.g) {
                        cw.this.g = true;
                    }
                    return ln.j(cw.this.m.s());
                }

                @Override // com.bytedance.sdk.openadsdk.v.j.xt.xt.j
                public void r() {
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(cw.this.m.s(), uf.xt(cw.this.m.s()), "feed_auto_play", 0L, 0, (Map<String, Object>) null);
                    if (ln.ws(cw.this.m.s()) != null) {
                        com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(4, cw.this.m.s());
                        rVarJ.j("material_meta", cw.this.m.s());
                        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr = cw.this.m.s().rr();
                        rVarJ.j("ad_slot", Integer.valueOf(xtVarRr != null ? xtVarRr.kt() : 0));
                        rVarJ.up(-1);
                        com.bytedance.sdk.openadsdk.m.xt.r.j(cw.this.m.s(), (com.bykv.vk.openvk.component.video.api.xt.j) cw.this, rVarJ, true);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.v.j.xt.xt.j
                public void xt() {
                    this.xt = SystemClock.elapsedRealtime();
                    i.j jVar = new i.j();
                    jVar.xt(true);
                    jVar.j(true);
                    com.bytedance.sdk.openadsdk.m.xt.r.j(cw.this, jVar);
                }

                @Override // com.bytedance.sdk.openadsdk.v.j.xt.xt.j
                public void xt(long j) {
                    if (this.xt == 0) {
                        this.xt = SystemClock.elapsedRealtime();
                    }
                    long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.xt) - j;
                    long j2 = jElapsedRealtime >= 0 ? jElapsedRealtime : 0L;
                    i.j jVar = new i.j();
                    jVar.j(j);
                    jVar.cw(((long) cw.this.j()) * 1000);
                    jVar.xt(j2);
                    jVar.j(true);
                    com.bytedance.sdk.openadsdk.m.xt.r.xt(cw.this, jVar);
                }

                @Override // com.bytedance.sdk.openadsdk.v.j.xt.xt.j
                public void j(long j) {
                    if (this.xt == 0) {
                        this.xt = SystemClock.elapsedRealtime();
                    }
                    long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.xt) - j;
                    long j2 = jElapsedRealtime >= 0 ? jElapsedRealtime : 0L;
                    i.j jVar = new i.j();
                    jVar.j(j);
                    jVar.cw(((long) cw.this.j()) * 1000);
                    jVar.xt(j2);
                    jVar.j(true);
                    com.bytedance.sdk.openadsdk.m.xt.r.j(cw.this, jVar, -1);
                }

                @Override // com.bytedance.sdk.openadsdk.v.j.xt.xt.j
                public void cw(long j) {
                    if (this.xt == 0) {
                        this.xt = SystemClock.elapsedRealtime();
                    }
                    long j2 = ((long) cw.this.j()) * 1000;
                    long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.xt) - j;
                    long j3 = jElapsedRealtime >= 0 ? jElapsedRealtime : 0L;
                    i.j jVar = new i.j();
                    jVar.j(j);
                    jVar.cw(j2);
                    jVar.xt(j3);
                    jVar.up(0);
                    jVar.m(0);
                    jVar.j(true);
                    com.bytedance.sdk.openadsdk.m.xt.r.j(cw.this, jVar, (Map<String, Object>) null, -1);
                }

                @Override // com.bytedance.sdk.openadsdk.v.j.xt.xt.j
                public void j(int i, int i2) {
                    HashMap map = new HashMap();
                    map.put("creative_id", cw.this.m.s().fs());
                    map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(i));
                    map.put("extra_error_code", Integer.valueOf(i2));
                    map.put("is_customer", 1);
                    com.bykv.vk.openvk.component.video.api.cw.cw cwVarWs = ln.ws(cw.this.m.s());
                    if (cwVarWs != null) {
                        map.put("video_size", Long.valueOf(cwVarWs.up()));
                        map.put("video_resolution", cwVarWs.g());
                    }
                    com.bytedance.sdk.openadsdk.core.jy.cw.cw(cw.this.m.s(), uf.xt(cw.this.m.s()), "play_start_error", map);
                }

                @Override // com.bytedance.sdk.openadsdk.v.j.xt.xt.j
                public void j(long j, int i, int i2) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (this.xt == 0) {
                        this.xt = jElapsedRealtime;
                    }
                    long j2 = jElapsedRealtime - this.xt;
                    long j3 = ((long) cw.this.j()) * 1000;
                    long j4 = j2 - j;
                    if (j4 < 0) {
                        j4 = 0;
                    }
                    int i3 = j2 == 0 ? 1 : 0;
                    i.j jVar = new i.j();
                    jVar.xt(j4);
                    jVar.cw(j3);
                    jVar.j(j);
                    jVar.j(i);
                    jVar.xt(i2);
                    jVar.j(true);
                    com.bytedance.sdk.openadsdk.m.xt.r.j(cw.this, jVar, "customer error", i3, false);
                }
            };
        }
        return this.tl;
    }

    public NativeVideoTsView j(boolean z) {
        NativeVideoTsView nativeVideoTsView;
        if (z) {
            nativeVideoTsView = new NativeDrawVideoTsView(this.m.getContext(), this.m.s());
        } else {
            nativeVideoTsView = new NativeVideoTsView(this.m.getContext(), this.m.s(), false, false, uf.xt(this.cw), false, false);
        }
        this.qv = new WeakReference<>(nativeVideoTsView);
        this.m.j(this.qv);
        this.m.xt();
        return nativeVideoTsView;
    }

    private void xt(long j, long j2) {
        int i;
        if (uf() && !this.az) {
            int iFf = this.m.s().ff();
            long j3 = iFf == 1 ? 15000L : iFf == 2 ? 30000L : 0L;
            if (j2 <= j3) {
                i = (int) ((j2 - j) / 1000);
            } else {
                i = (int) ((j3 - j) / 1000);
            }
            if (i < 0) {
                i = 0;
            }
            if (i == this.ws) {
                return;
            }
            this.ws = i;
            if (this.ws == 0) {
                this.az = true;
            }
            this.jy.j(this.ws);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.res.layout.j
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public NativeVideoTsView xt(Context context) {
        NativeVideoTsView nativeVideoTsViewJ = j(false);
        nativeVideoTsViewJ.setVideoAdClickListenerTTNativeAd(this);
        nativeVideoTsViewJ.setAdCreativeClickListener(new NativeVideoTsView.j() { // from class: com.bytedance.sdk.openadsdk.core.component.j.cw.1
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.j
            public void j(View view, int i) {
                if (cw.this.m.r() != null) {
                    cw.this.m.r().j(view, i);
                }
            }
        });
        oq.i().j(-1L);
        nativeVideoTsViewJ.setControllerStatusCallBack(new NativeVideoTsView.r() { // from class: com.bytedance.sdk.openadsdk.core.component.j.cw.2
            @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.r
            public void j(boolean z, long j, long j2, long j3, boolean z2, boolean z3) {
                com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar = cw.this.j;
                if (jVar != null) {
                    jVar.j = z;
                    jVar.up = j;
                    jVar.m = j2;
                    jVar.ae = j3;
                    jVar.r = z2;
                    jVar.tl = z3;
                }
            }
        });
        nativeVideoTsViewJ.setVideoAdLoadListener(this);
        nativeVideoTsViewJ.setVideoAdInteractionListener(this);
        if (5 == this.cw) {
            nativeVideoTsViewJ.setIsAutoPlay(this.m.l() ? this.xt.up() : this.m.a());
        } else {
            nativeVideoTsViewJ.setIsAutoPlay(this.m.a());
        }
        nativeVideoTsViewJ.setIsQuiet(v.xt().r(this.ae));
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVarJ = this.m.r().j();
        if (cwVarJ != null) {
            cwVarJ.j(this);
        }
        return nativeVideoTsViewJ;
    }

    @Override // com.bytedance.sdk.openadsdk.res.layout.LazeLayout.j
    public void j(NativeVideoTsView nativeVideoTsView) {
        if (nativeVideoTsView != null) {
            nativeVideoTsView.j(0L, true, false);
        }
    }

    private void j(int i) {
        int iAe = v.xt().ae(i);
        if (3 == iAe) {
            this.m.xt(false);
            this.m.j(false);
            return;
        }
        if (1 == iAe && ws.r(this.m.getContext())) {
            this.m.xt(false);
        } else if (2 == iAe) {
            if (!ws.up(this.m.getContext()) && !ws.r(this.m.getContext()) && !ws.m(this.m.getContext())) {
                return;
            } else {
                this.m.xt(false);
            }
        } else if (4 == iAe) {
            this.m.xt(true);
            return;
        } else {
            if (5 != iAe) {
                return;
            }
            if (!ws.r(this.m.getContext()) && !ws.m(this.m.getContext())) {
                return;
            }
        }
        this.m.j(true);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.oq
    public void j(com.bytedance.sdk.openadsdk.v.j.xt.j.j jVar) {
        this.up = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.oq
    public double j() {
        if (com.bytedance.sdk.openadsdk.l.oq.j(this.m.s())) {
            return 0.0d;
        }
        return ln.m(this.m.s());
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.oq
    public void j(com.bytedance.sdk.openadsdk.v.j.xt.j.xt xtVar) {
        this.jy = xtVar;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.r
    public void j(int i, int i2) {
        com.bytedance.sdk.openadsdk.v.j.xt.j.j jVar = this.up;
        if (jVar != null) {
            jVar.j(i, i2);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.InterfaceC0184cw
    public void j(long j, long j2) {
        com.bytedance.sdk.openadsdk.v.j.xt.j.j jVar = this.up;
        if (jVar != null) {
            jVar.j(j, j2);
        }
        xt(j, j2);
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.sdk.openadsdk.ch.j.xt.j.j jVar, com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.r rVar) {
        View viewTj;
        try {
            j(viewGroup, (List<View>) null, list, list2, list3, (View) null, jVar);
            if (rVar != null) {
                View viewFindViewById = viewGroup.findViewById(rVar.vl());
                if (viewFindViewById != null && m() != null) {
                    viewFindViewById.setVisibility(0);
                    if (viewFindViewById instanceof ViewGroup) {
                        ((ViewGroup) viewFindViewById).removeAllViews();
                        ImageView imageView = new ImageView(viewGroup.getContext());
                        imageView.setImageBitmap(m());
                        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                        layoutParams.width = com.bytedance.sdk.openadsdk.core.rn.ed.cw(viewGroup.getContext(), 38.0f);
                        layoutParams.height = com.bytedance.sdk.openadsdk.core.rn.ed.cw(viewGroup.getContext(), 38.0f);
                        viewFindViewById.setLayoutParams(layoutParams);
                        ((ViewGroup) viewFindViewById).addView(imageView, -1, -1);
                    } else if (viewFindViewById instanceof ImageView) {
                        ((ImageView) viewFindViewById).setImageBitmap(m());
                    }
                }
                FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(rVar.ae());
                if (frameLayout == null || (viewTj = tj()) == null) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.rn.ed.tl(viewTj);
                frameLayout.removeAllViews();
                frameLayout.addView(viewTj, -1, -1);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public void j(com.bytedance.sdk.openadsdk.ch.j.xt.j.xt xtVar) {
        r rVar = this.m;
        if (rVar != null) {
            rVar.j(xtVar);
        }
    }
}
