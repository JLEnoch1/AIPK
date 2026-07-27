package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.bykv.vk.openvk.component.video.api.r.cw;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.xt.jy;
import com.bytedance.sdk.component.adexpress.xt.oq;
import com.bytedance.sdk.component.qv.j.xt;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.rn;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.ya;
import com.bytedance.sdk.openadsdk.core.uf;
import com.bytedance.sdk.openadsdk.core.ugeno.express.xt;
import com.bytedance.sdk.openadsdk.core.xt.r;
import com.bytedance.sdk.openadsdk.upie.image.lottie.UpieImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class NativeExpressView extends FrameLayout implements com.bytedance.sdk.component.adexpress.dynamic.r, com.bytedance.sdk.component.adexpress.theme.j, com.bytedance.sdk.component.adexpress.xt.az, com.bytedance.sdk.component.adexpress.xt.tl, qv {
    public static int w = 500;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.m.j f8150a;
    protected String ae;
    private float aq;
    protected com.bytedance.sdk.component.adexpress.xt.cw av;
    protected boolean az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile com.bytedance.sdk.component.adexpress.xt.ws f8151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ThemeStatusBroadcastReceiver f8152c;
    private float ch;
    private com.bytedance.sdk.openadsdk.core.dislike.ui.j cw;
    private com.bytedance.sdk.component.adexpress.xt.g e;
    private final Runnable ed;
    private com.bytedance.sdk.openadsdk.core.xt.xt f;
    private boolean ff;
    protected n g;
    private FrameLayout gq;
    private s gx;
    private com.bytedance.sdk.openadsdk.core.ugeno.oq.j h;
    private com.bytedance.sdk.component.adexpress.xt.xt hh;
    private com.bytedance.sdk.openadsdk.core.ugeno.express.up hl;
    protected boolean i;
    private boolean j;
    protected FrameLayout jy;
    private com.bytedance.sdk.openadsdk.core.component.splash.countdown.cw k;
    private float kc;
    protected FrameLayout kt;
    private boolean l;
    private FrameLayout la;
    protected final Context m;
    protected boolean mi;
    private com.bytedance.sdk.openadsdk.core.ugeno.express.m n;
    private oq.j nd;
    private com.bytedance.sdk.component.adexpress.xt.av ol;
    protected ExpressVideoView oq;
    private ya p;
    private View pz;
    private com.bytedance.sdk.component.adexpress.xt.r<? extends View> q;
    private com.bytedance.sdk.component.adexpress.xt.jy qb;
    protected cw.r qv;
    private Dialog r;
    private List<com.bytedance.sdk.component.adexpress.xt.oq> rh;
    private final ViewTreeObserver.OnScrollChangedListener rn;
    private float rr;
    private SparseArray<r.j> ry;
    private float s;
    private boolean sm;
    private long st;
    private com.bytedance.sdk.openadsdk.core.xt.j tj;
    protected com.bytedance.sdk.openadsdk.i.cw.cw.xt tl;
    private final Runnable uf;
    private j up;
    private final AtomicBoolean v;
    protected cw.InterfaceC0184cw vl;
    private final Runnable wq;
    protected boolean ws;
    private String x;
    private f xq;
    private int xt;
    private i ya;
    private com.bytedance.sdk.component.adexpress.xt.m z;
    private float zz;

    public NativeExpressView(Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str) {
        super(context);
        this.j = true;
        this.xt = 0;
        this.ae = "embeded_ad";
        this.v = new AtomicBoolean(false);
        this.x = null;
        this.az = false;
        this.i = false;
        this.mi = false;
        this.l = false;
        this.rn = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.wq);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.wq, 500L);
            }
        };
        this.wq = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.2
            @Override // java.lang.Runnable
            public void run() {
                if (!uf.xt(NativeExpressView.this, 0, 5)) {
                    NativeExpressView.this.r(8);
                } else {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.r(nativeExpressView.getVisibility());
                }
            }
        };
        this.uf = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.3
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.r(0);
            }
        };
        this.ed = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.4
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.r(8);
            }
        };
        this.ry = new SparseArray<>();
        this.zz = -1.0f;
        this.kc = -1.0f;
        this.aq = -1.0f;
        this.rr = -1.0f;
        this.st = 0L;
        this.ae = str;
        this.m = context;
        this.g = nVar;
        this.tl = xtVar;
        vl();
    }

    private boolean a() {
        return com.bytedance.sdk.openadsdk.core.v.xt().g(com.bytedance.sdk.openadsdk.core.rn.uf.g(this.g)) == 4 && h();
    }

    private boolean az() {
        return h() && hh.j(this.g) == 1;
    }

    private void ch() {
        jy.j jVar;
        List<h> listFp;
        h hVar;
        boolean zTl = hh.tl(this.g);
        JSONObject jSONObjectJ = null;
        if (!az()) {
            if (zTl) {
                jSONObjectJ = com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.j(this.g, com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.j(this.ch, this.s, this.az), com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.j(this.g), false);
            } else if (!com.bytedance.sdk.openadsdk.core.ugeno.oq.g(this.g)) {
                jSONObjectJ = com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.j(this.ch, this.s, this.az, this.g);
            } else if (hh.m(this.g) != null && !TextUtils.isEmpty(hh.m(this.g).g())) {
                jSONObjectJ = com.bytedance.sdk.openadsdk.core.ugeno.oq.xt(hh.m(this.g).oq(), hh.m(this.g).g());
            }
            if (hh.m(this.g) != null) {
                com.bytedance.sdk.openadsdk.core.r.j().j(hh.m(this.g).xt());
            }
            if (hh.ae(this.g) != null) {
                com.bytedance.sdk.openadsdk.core.r.j().j(hh.ae(this.g).j());
            }
        }
        this.f8150a = p();
        if (az()) {
            this.e = new kt();
        } else {
            this.e = new oq(this.f8150a, this.ae, this.g, this.x);
        }
        boolean zL = l();
        if (com.bytedance.sdk.openadsdk.core.ugeno.oq.g(this.g) || com.bytedance.sdk.openadsdk.core.ugeno.oq.oq(this.g) || com.bytedance.sdk.openadsdk.core.ugeno.j.j.xt(this.g) || s()) {
            xt.j jVar2 = new xt.j();
            jVar2.up(com.bytedance.sdk.openadsdk.core.ugeno.oq.j(this.g, (View) this, false));
            jVar2.j((com.bytedance.adsdk.ugeno.cw.f) this.e);
            jVar2.j(this.ch);
            jVar2.xt(this.s);
            jVar2.r(s());
            jVar = jVar2;
        } else {
            jVar = new jy.j();
        }
        jVar.cw(zTl);
        if (TextUtils.equals(this.ae, "splash_ad")) {
            jVar.m(com.bytedance.sdk.openadsdk.l.g.up());
        }
        if (hh.xt(this.g) == 3 && com.bytedance.sdk.openadsdk.up.j.r(this.g) && (listFp = this.g.fp()) != null && !listFp.isEmpty() && (hVar = listFp.get(0)) != null) {
            jVar.g(hVar.j());
            jVar.j(new UpieImageView(this.m, com.bytedance.sdk.openadsdk.up.j.g(this.g), com.bytedance.sdk.openadsdk.up.j.oq(this.g)));
        }
        this.qb = jVar.j(this.ae).xt(this.g.fs()).cw(com.bytedance.sdk.openadsdk.core.rn.uf.av(this.g)).r(this.g.os()).j(jSONObjectJ).j(this.e).j(com.bytedance.sdk.openadsdk.core.v.xt().j(this.ae, hh.xt(this.g))).xt(zL).xt(this.g.ry()).cw(this.g.jl()).up(com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.r(this.g)).j(com.bytedance.sdk.openadsdk.core.nativeexpress.xt.xt.up(this.g)).r(getRenderThread()).up(this.g.si()).m(this.g.ho()).ae(this.g.km()).xt(this.g.mt()).cw(this.g.xn()).r(this.g.lr()).g(this.g.qo()).tl(this.g.wo()).ae(this.g.ek()).tl("https://sf3-fe-tos.pglstatp-toutiao.com/obj/csj-sdk-static/csj_assets/").j(com.bytedance.sdk.openadsdk.core.oq.i().up()).oq(this.g.ae()).j();
    }

    private int getRenderThread() {
        if (a()) {
            return 1;
        }
        if ((com.bytedance.sdk.openadsdk.core.cw.up.j().vl() & 2) == 2) {
            return 1;
        }
        return hh.r(this.g);
    }

    private void gq() {
        if (az()) {
            return;
        }
        x();
    }

    private boolean h() {
        return TextUtils.equals(this.ae, "splash_ad") || TextUtils.equals(this.ae, "cache_splash_ad");
    }

    private boolean l() {
        if (TextUtils.equals(this.ae, "rewarded_video") || TextUtils.equals(this.ae, "fullscreen_interstitial_ad")) {
            return this.g.xa();
        }
        return true;
    }

    private void la() {
        this.xt = hh.xt(this.g);
        if (h() && hh.j(this.g) == 1) {
            this.xt = 1000;
        }
        com.bytedance.sdk.openadsdk.core.vl.j.j jVar = new com.bytedance.sdk.openadsdk.core.vl.j.j(this.g, new WeakReference(this));
        int i = this.xt;
        if (i == 3) {
            com.bytedance.sdk.component.adexpress.xt.xt xtVar = new com.bytedance.sdk.component.adexpress.xt.xt(this.m, this.qb, this.f8152c, this.mi, new com.bytedance.sdk.component.adexpress.dynamic.r.ae(), this, jVar);
            this.hh = xtVar;
            this.rh.add(xtVar);
            this.hh.j(com.bytedance.sdk.openadsdk.core.v.xt().ot());
        } else if (i == 7) {
            com.bytedance.sdk.openadsdk.core.ugeno.express.r rVar = new com.bytedance.sdk.openadsdk.core.ugeno.express.r(this.m, this.g, (com.bytedance.sdk.openadsdk.core.ugeno.express.xt) this.qb, this);
            this.l = rVar.g();
            com.bytedance.sdk.openadsdk.core.ugeno.express.up upVar = new com.bytedance.sdk.openadsdk.core.ugeno.express.up(this.m, rVar, this, this.qb);
            this.hl = upVar;
            this.rh.add(upVar);
        } else if (i == 10) {
            com.bytedance.sdk.openadsdk.core.ugeno.express.m mVar = new com.bytedance.sdk.openadsdk.core.ugeno.express.m(this.m, this.g, (com.bytedance.sdk.openadsdk.core.ugeno.express.xt) this.qb, this);
            this.n = mVar;
            this.l = mVar.g();
            com.bytedance.sdk.openadsdk.core.ugeno.express.up upVar2 = new com.bytedance.sdk.openadsdk.core.ugeno.express.up(this.m, this.n, this, this.qb);
            this.hl = upVar2;
            this.rh.add(upVar2);
        } else if (i != 1000) {
            s sVar = new s(this.m, this.qb, this.f8152c, this.f8150a, this.g, this.e);
            this.gx = sVar;
            com.bytedance.sdk.component.adexpress.xt.av avVar = new com.bytedance.sdk.component.adexpress.xt.av(this.m, this.qb, sVar, this);
            this.ol = avVar;
            this.rh.add(avVar);
        }
        int iCw = hh.cw(this.g);
        if (iCw > 0 && s() && TextUtils.equals(this.ae, "embeded_ad")) {
            this.rh.add(new com.bytedance.sdk.openadsdk.core.ugeno.express.up(this.m, new com.bytedance.sdk.openadsdk.core.ugeno.j.cw(this.m, this.g, (com.bytedance.sdk.openadsdk.core.ugeno.express.xt) this.qb, this), this, this.qb));
        } else {
            boolean z = iCw == 1;
            this.j = z;
            if (z || this.xt == 1000) {
                com.bytedance.sdk.component.adexpress.xt.m mVar2 = new com.bytedance.sdk.component.adexpress.xt.m(this.m, this.qb, new mi(this, this.f8152c, this.qb));
                this.z = mVar2;
                this.rh.add(mVar2);
            } else if (com.bytedance.sdk.openadsdk.core.ugeno.j.j.xt(this.g)) {
                this.rh.add(new com.bytedance.sdk.openadsdk.core.ugeno.express.up(this.m, new com.bytedance.sdk.openadsdk.core.ugeno.j.cw(this.m, this.g, (com.bytedance.sdk.openadsdk.core.ugeno.express.xt) this.qb, this), this, this.qb));
            }
        }
        this.nd = new com.bytedance.sdk.component.adexpress.xt.vl(this.rh, this.e);
    }

    private com.bytedance.sdk.openadsdk.m.j p() {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.core.jy.tl tlVar = new com.bytedance.sdk.openadsdk.core.jy.tl(this.ae, this.g, jSONObject);
        tlVar.j(jSONObject, "webview_source", (Object) 1);
        return tlVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rn() {
        com.bytedance.sdk.openadsdk.m.j jVar = this.f8150a;
        if (jVar instanceof com.bytedance.sdk.openadsdk.core.jy.tl) {
            ((com.bytedance.sdk.openadsdk.core.jy.tl) jVar).xt(this.qb.tl());
        }
        this.f8150a.j();
        this.nd.j(this);
        this.nd.j();
    }

    private boolean s() {
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar = this.tl;
        return xtVar != null && com.bytedance.sdk.openadsdk.core.h.xt >= 5900 && xtVar.s();
    }

    private boolean uf() {
        n nVar = this.g;
        return nVar != null && nVar.k() == 1 && n.xt(this.g);
    }

    private void v() {
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar;
        if (TextUtils.equals(this.ae, "splash_ad") && (xtVar = this.tl) != null && this.s == xtVar.ae() && this.ch == this.tl.m()) {
            this.s = ed.r(this.m, this.s);
            int iR = ed.r(this.m);
            if (this.ch < iR) {
                this.ch = ed.r(this.m, r0);
            } else {
                this.ch = ed.r(this.m, r1);
            }
        }
    }

    private void wq() {
        Dialog dialog = this.r;
        if (dialog != null) {
            dialog.show();
            return;
        }
        com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar = this.cw;
        if (jVar != null) {
            jVar.j();
        } else {
            TTDelegateActivity.j(getContext(), this.g);
        }
    }

    private void ws() {
        ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = new ThemeStatusBroadcastReceiver();
        this.f8152c = themeStatusBroadcastReceiver;
        themeStatusBroadcastReceiver.j(this);
    }

    private void x() {
        try {
            if (this.f8152c == null) {
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.bytedance.openadsdk.themeTypeChangeReceiver");
            this.m.registerReceiver(this.f8152c, intentFilter, com.bytedance.sdk.openadsdk.core.rn.uf.s(), null);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.az
    public void a_(final int i) {
        this.ff = true;
        if (!this.j) {
            this.e.qv();
        }
        this.e.vl();
        com.bytedance.sdk.component.adexpress.xt.g gVar = this.e;
        if (gVar instanceof oq) {
            ((oq) gVar).ws();
        }
        if (this.up != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.up.j(this, com.bytedance.sdk.openadsdk.core.g.j(i), i);
            } else {
                com.bytedance.sdk.openadsdk.core.tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.8
                    @Override // java.lang.Runnable
                    public void run() {
                        if (NativeExpressView.this.up != null) {
                            NativeExpressView.this.up.j(NativeExpressView.this, com.bytedance.sdk.openadsdk.core.g.j(i), i);
                        }
                    }
                });
            }
        }
    }

    public void ae() {
        com.bytedance.sdk.openadsdk.core.component.splash.countdown.cw cwVar = this.k;
        if (cwVar != null) {
            cwVar.j();
        }
    }

    public void av() {
        com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
        if (rVar instanceof ws) {
            ((ws) rVar).tl();
        }
        gq();
    }

    @Override // com.bytedance.sdk.component.adexpress.theme.j
    public void b_(int i) {
        com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
        if (rVar == null || !(rVar instanceof ws)) {
            return;
        }
        ((ws) rVar).b_(i);
    }

    public int cw() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        com.bytedance.sdk.openadsdk.core.xt.j jVar = this.tj;
        if (jVar != null) {
            jVar.cw(motionEvent.getDeviceId());
            this.tj.xt(motionEvent.getSource());
            this.tj.r(motionEvent.getToolType(0));
        }
        com.bytedance.sdk.openadsdk.core.xt.xt xtVar = this.f;
        if (xtVar != null) {
            xtVar.cw(motionEvent.getDeviceId());
            this.f.xt(motionEvent.getSource());
            this.f.r(motionEvent.getToolType(0));
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.zz = motionEvent.getRawX();
            this.kc = motionEvent.getRawY();
            this.st = System.currentTimeMillis();
            i = 0;
        } else if (actionMasked == 1) {
            i = 3;
        } else if (actionMasked != 2) {
            i = actionMasked != 3 ? -1 : 4;
        } else {
            this.aq += Math.abs(motionEvent.getX() - this.zz);
            this.rr += Math.abs(motionEvent.getY() - this.kc);
            this.zz = motionEvent.getX();
            this.kc = motionEvent.getY();
            i = (System.currentTimeMillis() - this.st <= 200 || (this.aq <= 8.0f && this.rr <= 8.0f)) ? 2 : 1;
        }
        SparseArray<r.j> sparseArray = this.ry;
        if (sparseArray != null) {
            sparseArray.put(motionEvent.getActionMasked(), new r.j(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void f() {
        f fVar = this.xq;
        if (fVar != null) {
            fVar.r();
        }
    }

    public void g() {
    }

    public long getActualPlayDuration() {
        return 0L;
    }

    public com.bytedance.sdk.openadsdk.core.xt.j getClickCreativeListener() {
        return this.tj;
    }

    public com.bytedance.sdk.openadsdk.core.xt.xt getClickListener() {
        return this.f;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
        if (rVar != null) {
            return rVar.cw();
        }
        return 0;
    }

    public FrameLayout getEasyPlayableLayout() {
        return this.gq;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.s).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.ch).intValue();
    }

    public j getExpressInteractionListener() {
        return this.up;
    }

    public rn getJsObject() {
        s sVar = this.gx;
        if (sVar != null) {
            return sVar.D_();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        ae aeVarAz;
        com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
        if (!(rVar instanceof s) || (aeVarAz = ((s) rVar).az()) == null) {
            return 0;
        }
        return aeVarAz.j();
    }

    public com.bytedance.sdk.openadsdk.core.ugeno.express.m getUGenV3Render() {
        return this.n;
    }

    public ViewGroup getVideoContainer() {
        return this.jy;
    }

    public com.bykv.vk.openvk.component.video.api.r.cw getVideoController() {
        return null;
    }

    public SSWebView getWebView() {
        s sVar = this.gx;
        if (sVar == null) {
            return null;
        }
        return sVar.j();
    }

    public void i() {
        if (!com.bytedance.sdk.openadsdk.core.v.xt().fs() || !this.ff) {
            if (com.bytedance.sdk.openadsdk.core.v.xt().ot() && com.bytedance.sdk.openadsdk.l.ae.j()) {
                com.bytedance.sdk.component.utils.tl.cw().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.6
                    @Override // java.lang.Runnable
                    public void run() {
                        NativeExpressView.this.rn();
                    }
                });
                return;
            } else {
                rn();
                return;
            }
        }
        if (this.up != null) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.up.j(this, com.bytedance.sdk.openadsdk.core.g.j(-16), -16);
            } else {
                com.bytedance.sdk.openadsdk.core.tj.m().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (NativeExpressView.this.up != null) {
                            NativeExpressView.this.up.j(NativeExpressView.this, com.bytedance.sdk.openadsdk.core.g.j(-16), -16);
                        }
                    }
                });
            }
        }
    }

    public long j() {
        return 0L;
    }

    public void j(float f) {
    }

    public void j(float f, float f2, float f3, float f4, int i) {
    }

    public void j(int i) {
    }

    public void j(int i, String str) {
    }

    public void jy() {
        ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver;
        try {
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            Iterator<com.bytedance.sdk.component.adexpress.xt.oq> it = this.rh.iterator();
            while (it.hasNext()) {
                it.next().j();
            }
            this.cw = null;
            this.r = null;
            this.tl = null;
            this.g = null;
            this.tj = null;
            this.av = null;
            this.f = null;
            this.qv = null;
            this.vl = null;
            this.up = null;
            Context context = this.m;
            if (context != null && (themeStatusBroadcastReceiver = this.f8152c) != null) {
                context.unregisterReceiver(themeStatusBroadcastReceiver);
            }
            ExpressVideoView expressVideoView = this.oq;
            if (expressVideoView != null) {
                expressVideoView.mi();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.cw("NativeExpressView", "detach error", th);
        }
    }

    public void kt() {
        com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
        if (!(rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r) || (rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.m)) {
            return;
        }
        ((com.bytedance.sdk.openadsdk.core.ugeno.express.r) rVar).xt();
    }

    public void m() {
    }

    public void mi() {
        try {
            FrameLayout frameLayout = this.jy;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.jy);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.component.utils.vl.r("webviewpool", "onAttachedToWindow+++");
        getViewTreeObserver().addOnScrollChangedListener(this.rn);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            com.bytedance.sdk.openadsdk.m.j jVar = this.f8150a;
            if (jVar != null) {
                jVar.xt(true);
            }
            getViewTreeObserver().removeOnScrollChangedListener(this.rn);
        } catch (Exception unused) {
        }
        com.bytedance.sdk.component.utils.vl.r("webviewpool", "onDetachedFromWindow===");
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.bytedance.sdk.component.utils.vl.r("webviewpool", "onFinishTemporaryDetach+++");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i iVar;
        return (!s() || (iVar = this.ya) == null) ? super.onInterceptTouchEvent(motionEvent) : iVar.j(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        com.bytedance.sdk.component.utils.vl.r("webviewpool", "onStartTemporaryDetach===");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        i iVar;
        return (!s() || (iVar = this.ya) == null) ? super.onTouchEvent(motionEvent) : iVar.xt(motionEvent);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            onWindowVisibilityChanged(z ? getVisibility() : 8);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        removeCallbacks(this.ed);
        removeCallbacks(this.uf);
        if (i == 0) {
            postDelayed(this.uf, 50L);
        } else {
            postDelayed(this.ed, 50L);
        }
    }

    public void oq() {
    }

    public void qv() {
    }

    public void r() {
    }

    public void r(int i) {
        com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
        if (rVar == null || !(rVar instanceof ws)) {
            return;
        }
        ((ws) rVar).xt(i);
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.xt.cw cwVar) {
        this.av = cwVar;
        com.bytedance.sdk.component.adexpress.xt.m mVar = this.z;
        if (mVar != null) {
            mVar.j(cwVar);
        }
    }

    public void setClickCreativeListener(com.bytedance.sdk.openadsdk.core.xt.j jVar) {
        this.tj = jVar;
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.xt.xt xtVar) {
        this.f = xtVar;
    }

    public void setDislike(com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar) {
        BackupView backupView;
        com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
        if (rVar != null && (rVar instanceof mi) && (backupView = (BackupView) rVar.ae()) != null) {
            backupView.setDislikeInner(jVar);
        }
        this.cw = jVar;
    }

    public void setDynamicSkipListener(com.bytedance.sdk.openadsdk.core.component.splash.countdown.cw cwVar) {
        this.k = cwVar;
    }

    public void setEasyPlayableSender(com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae aeVar) {
        ExpressVideoView expressVideoView = this.oq;
        if (expressVideoView == null) {
            return;
        }
        expressVideoView.setEasyPlayableEventSender(aeVar);
    }

    public void setExpressInteractionListener(j jVar) {
        this.up = jVar;
    }

    public void setOuterDislike(Dialog dialog) {
        BackupView backupView;
        com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
        if (rVar != null && (rVar instanceof mi) && (backupView = (BackupView) rVar.ae()) != null) {
            backupView.setDislikeOuter(dialog);
        }
        this.r = dialog;
    }

    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.r
    public void setSoundMute(boolean z) {
        this.mi = z;
        com.bytedance.sdk.component.adexpress.xt.xt xtVar = this.hh;
        if (xtVar != null && xtVar.xt() != null) {
            this.hh.xt().setSoundMute(z);
        }
        if (this.q.cw() == 7) {
            com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
            if (rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r) {
                ((com.bytedance.sdk.component.adexpress.dynamic.r) rVar).setSoundMute(z);
            }
        }
    }

    public void setTimeUpdate(int i) {
    }

    public void setVideoAdInteractionListener(cw.InterfaceC0184cw interfaceC0184cw) {
        this.vl = interfaceC0184cw;
    }

    public void setVideoAdListener(cw.r rVar) {
        this.qv = rVar;
    }

    public boolean tj() {
        com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
        return rVar != null && rVar.cw() == 1;
    }

    public void tl() {
        if (s() && TextUtils.equals(this.ae, "embeded_ad")) {
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            com.bytedance.sdk.openadsdk.core.dislike.cw.xt xtVar = new com.bytedance.sdk.openadsdk.core.dislike.cw.xt(this.g.tv(), com.bytedance.sdk.openadsdk.core.dislike.r.j());
            xtVar.xt("dislike");
            com.bytedance.sdk.openadsdk.core.dislike.j.j.j().j(this.m, xtVar, "close_success");
        }
    }

    public void up() {
    }

    public void up(int i) {
        this.qb.j(i);
    }

    protected void vl() {
        this.kt = new FrameLayout(this.m);
        this.la = new FrameLayout(this.m);
        this.gq = new FrameLayout(this.m);
        addView(this.kt);
        addView(this.la);
        addView(this.gq);
        this.rh = new ArrayList();
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar = this.tl;
        if (xtVar != null) {
            this.ch = xtVar.tl();
            this.s = this.tl.g();
            v();
            this.x = this.tl.r();
        }
        if (!az()) {
            setBackgroundColor(0);
            setBackgroundResource(R.color.transparent);
            ws();
        }
        ch();
        la();
        com.bytedance.sdk.component.adexpress.xt.av avVar = this.ol;
        if (avVar != null) {
            this.gx = (s) avVar.xt();
        }
        if (s()) {
            this.ya = new i(this);
        }
    }

    public void w() {
        s sVar = this.gx;
        if (sVar == null || sVar.ae() == null) {
            return;
        }
        this.gx.up();
    }

    public int xt() {
        return 0;
    }

    public void xt(int i) {
    }

    private void cw(n nVar, Context context, String str) {
        if (nVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.j(context, nVar, str);
    }

    private void xt(View view, com.bytedance.sdk.openadsdk.core.tj.x xVar, com.bytedance.sdk.openadsdk.core.tj.qv qvVar, int i, String str, int i2) {
        if (n.up(this.g)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.xt.xt xtVar = this.f;
        if (xtVar != null) {
            xtVar.j(xVar);
            com.bytedance.sdk.openadsdk.core.xt.j.cw.j jVar = (com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.f.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class);
            j(jVar);
            jVar.xt(str);
            this.f.j(qvVar);
            Map<String, Object> mapJ = com.bytedance.sdk.component.qv.up.j.j().j(this.g.hashCode() + this.g.ej());
            mapJ.put("convert_tag", xVar.i);
            j(xVar, mapJ);
            this.f.j(view, qvVar);
        }
        j jVar2 = this.up;
        if (jVar2 != null) {
            jVar2.j(this, i2);
        }
    }

    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar, ya yaVar) {
        this.p = yaVar;
        j(view, i, cwVar);
        this.p = null;
    }

    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar) {
        com.bytedance.sdk.openadsdk.core.tj.qv qvVar;
        com.bytedance.sdk.openadsdk.core.xt.j.cw.j jVar;
        com.bytedance.sdk.openadsdk.core.xt.j jVar2;
        com.bytedance.sdk.openadsdk.core.xt.xt xtVar;
        if (i == -1 || cwVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.tj.x xVar = (com.bytedance.sdk.openadsdk.core.tj.x) cwVar;
        com.bytedance.sdk.openadsdk.core.xt.j jVar3 = this.tj;
        if (jVar3 != null) {
            jVar3.up(getDynamicShowType());
        }
        com.bytedance.sdk.openadsdk.core.xt.xt xtVar2 = this.f;
        if (xtVar2 != null) {
            xtVar2.up(getDynamicShowType());
        }
        if (i != 1 || (xtVar = this.f) == null) {
            qvVar = null;
            jVar = null;
        } else {
            qvVar = xtVar.xt();
            jVar = (com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.f.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class);
            jVar.j(jVar.up());
        }
        if (i == 2 && (jVar2 = this.tj) != null) {
            qvVar = jVar2.xt();
            jVar = (com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.tj.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class);
            jVar.j(jVar.up());
        }
        try {
            Object obj = xVar.j().get("click_extra_map");
            if (jVar != null && (obj instanceof Map)) {
                jVar.j((Map<String, Object>) obj);
            }
        } catch (JSONException unused) {
        }
        if (qvVar == null) {
            qvVar = new com.bytedance.sdk.openadsdk.core.tj.qv();
        }
        if (this.p != null) {
            qvVar.xt(this);
        }
        qvVar.j(xVar.j);
        qvVar.xt(xVar.xt);
        qvVar.cw(xVar.cw);
        qvVar.r(xVar.r);
        qvVar.j(xVar.az);
        qvVar.ae(xVar.w);
        qvVar.j(com.bytedance.sdk.openadsdk.core.tj.v.r(this.g, xVar.i));
        qvVar.xt(xVar.i);
        SparseArray<r.j> sparseArray = xVar.av;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.ry;
        }
        qvVar.j(sparseArray);
        JSONObject jSONObjectJ = xVar.j();
        qvVar.cw(jSONObjectJ.optBoolean("is_compliant_download"));
        String strOptString = jSONObjectJ.optString("uchain_event_name");
        qvVar.cw(strOptString);
        int iOptInt = jSONObjectJ.optInt("convertActionType", Integer.MIN_VALUE);
        if (iOptInt == 1) {
            if (i == 2) {
                com.bytedance.sdk.openadsdk.core.xt.j jVar4 = this.tj;
                if (jVar4 != null) {
                    jVar4.cw();
                }
            } else {
                com.bytedance.sdk.openadsdk.core.xt.xt xtVar3 = this.f;
                if (xtVar3 != null) {
                    xtVar3.cw();
                }
            }
        } else if (iOptInt == 2) {
            if (i == 2) {
                com.bytedance.sdk.openadsdk.core.xt.j jVar5 = this.tj;
                if (jVar5 != null) {
                    jVar5.r();
                }
            } else {
                com.bytedance.sdk.openadsdk.core.xt.xt xtVar4 = this.f;
                if (xtVar4 != null) {
                    xtVar4.r();
                }
            }
        }
        View view2 = view == null ? this : view;
        String str = xVar.qv;
        n nVar = this.g;
        int iJl = nVar != null ? nVar.jl() : 0;
        switch (i) {
            case 1:
                FrameLayout frameLayout = this.jy;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                xt(view2, xVar, qvVar, 0, str, iJl);
                break;
            case 2:
                j(view2, xVar, qvVar, 0, str, iJl);
                break;
            case 3:
                wq();
                break;
            case 4:
                FrameLayout frameLayout2 = this.jy;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                com.bytedance.sdk.openadsdk.core.rn.uf.tj(this.g);
                if ("embeded_ad".equals(this.ae) && uf() && !this.ws && com.bytedance.sdk.openadsdk.core.rn.uf.tj(this.g)) {
                    j(view2, xVar, qvVar, 0, str, iJl);
                } else {
                    xt(view2, xVar, qvVar, 0, str, iJl);
                }
                break;
            case 5:
                j(!this.mi);
                break;
            case 6:
                ae();
                break;
            case 7:
                if (!j(strOptString)) {
                    com.bytedance.sdk.openadsdk.core.rn.m.j(this.m, this.g);
                }
                break;
            case 8:
                tl();
                break;
            case 9:
                xt(this.g, this.m, this.ae);
                break;
            case 10:
                j(this.g, this.m, this.ae);
                break;
            case 12:
                cw(this.g, this.m, this.ae);
                break;
            case 13:
                String strOptString2 = jSONObjectJ.optString("openCommonWebUrl", "");
                String strOptString3 = jSONObjectJ.optString("openCommonWebTitle", "");
                if (!TextUtils.isEmpty(strOptString2)) {
                    TTDelegateActivity.r(this.m, strOptString2, strOptString3);
                }
                break;
        }
    }

    private void xt(View view, int i, com.bytedance.sdk.openadsdk.core.tj.x xVar, com.bytedance.sdk.openadsdk.core.tj.qv qvVar, int i2) {
        if (n.up(this.g)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.xt.j jVar = this.tj;
        if (jVar != null) {
            j(((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(), i);
            this.tj.j(xVar);
            this.tj.j(qvVar);
            this.tj.j(view, qvVar);
        }
        j jVar2 = this.up;
        if (jVar2 != null) {
            jVar2.j(this, i2);
        }
    }

    public void xt(com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar, com.bytedance.sdk.component.adexpress.xt.ws wsVar) {
        try {
            this.q = rVar;
            this.f8151b = wsVar;
            if (rVar.cw() != 1) {
                View viewAe = rVar.ae();
                this.pz = viewAe;
                if (viewAe.getParent() != null) {
                    ((ViewGroup) this.pz.getParent()).removeView(this.pz);
                }
                this.la.addView(this.pz);
                ViewGroup.LayoutParams layoutParams = this.pz.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
                }
                if (this.xq != null && (rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r) && !(rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.m)) {
                    this.xq.j(((com.bytedance.sdk.openadsdk.core.ugeno.express.r) rVar).tl());
                    this.xq.j(this);
                }
            }
            com.bytedance.sdk.component.adexpress.xt.g gVar = this.e;
            if (gVar instanceof oq) {
                ((oq) gVar).ws();
            }
            if (this.f8150a != null && rVar.cw() != 0) {
                this.f8150a.j(rVar.cw(), wsVar.qv(), wsVar.oq());
            }
            com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar2 = this.q;
            if ((rVar2 instanceof az) && ((az) rVar2).D_() != null) {
                ((az) this.q).D_().j((qv) this);
            }
            if (wsVar.xt() == 10 && (wsVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.cw)) {
                this.h = ((com.bytedance.sdk.openadsdk.core.ugeno.express.cw) wsVar).w();
            }
            j jVar = this.up;
            if (jVar != null) {
                jVar.j(this, (float) wsVar.r(), (float) wsVar.up());
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public NativeExpressView(boolean z, Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str, boolean z2) {
        super(context);
        this.j = true;
        this.xt = 0;
        this.ae = "embeded_ad";
        this.v = new AtomicBoolean(false);
        this.x = null;
        this.az = false;
        this.i = false;
        this.mi = false;
        this.l = false;
        this.rn = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.wq);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.wq, 500L);
            }
        };
        this.wq = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.2
            @Override // java.lang.Runnable
            public void run() {
                if (!uf.xt(NativeExpressView.this, 0, 5)) {
                    NativeExpressView.this.r(8);
                } else {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.r(nativeExpressView.getVisibility());
                }
            }
        };
        this.uf = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.3
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.r(0);
            }
        };
        this.ed = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.4
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.r(8);
            }
        };
        this.ry = new SparseArray<>();
        this.zz = -1.0f;
        this.kc = -1.0f;
        this.aq = -1.0f;
        this.rr = -1.0f;
        this.st = 0L;
        this.ae = str;
        this.m = context;
        this.g = nVar;
        this.tl = xtVar;
        this.az = z;
        this.mi = z2;
        vl();
    }

    private void xt(n nVar, Context context, String str) {
        if (nVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.xt(nVar, context, str);
    }

    public NativeExpressView(Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str, boolean z) {
        super(context);
        this.j = true;
        this.xt = 0;
        this.ae = "embeded_ad";
        this.v = new AtomicBoolean(false);
        this.x = null;
        this.az = false;
        this.i = false;
        this.mi = false;
        this.l = false;
        this.rn = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                NativeExpressView nativeExpressView = NativeExpressView.this;
                nativeExpressView.removeCallbacks(nativeExpressView.wq);
                NativeExpressView nativeExpressView2 = NativeExpressView.this;
                nativeExpressView2.postDelayed(nativeExpressView2.wq, 500L);
            }
        };
        this.wq = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.2
            @Override // java.lang.Runnable
            public void run() {
                if (!uf.xt(NativeExpressView.this, 0, 5)) {
                    NativeExpressView.this.r(8);
                } else {
                    NativeExpressView nativeExpressView = NativeExpressView.this;
                    nativeExpressView.r(nativeExpressView.getVisibility());
                }
            }
        };
        this.uf = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.3
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.r(0);
            }
        };
        this.ed = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.4
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.r(8);
            }
        };
        this.ry = new SparseArray<>();
        this.zz = -1.0f;
        this.kc = -1.0f;
        this.aq = -1.0f;
        this.rr = -1.0f;
        this.st = 0L;
        this.ae = str;
        this.m = context;
        this.g = nVar;
        this.tl = xtVar;
        this.mi = z;
        if (xtVar.kt() == 9) {
            this.az = xtVar.az() == 2;
        }
        vl();
    }

    public void xt(int i, String str) {
        rn rnVarD_;
        com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
        if (rVar == null || !(rVar instanceof s) || (rnVarD_ = ((s) rVar).D_()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", i);
            jSONObject.put(AgooConstants.MESSAGE_FLAG, str);
            rnVarD_.j("onVideoPaused", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public void xt(int i, int i2) {
        com.bytedance.sdk.openadsdk.core.ugeno.oq.j jVar = this.h;
        if (jVar != null) {
            jVar.j(i, i2);
        }
    }

    private void j(View view, com.bytedance.sdk.openadsdk.core.tj.x xVar, com.bytedance.sdk.openadsdk.core.tj.qv qvVar, int i, String str, int i2) {
        if (n.up(this.g)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.xt.j jVar = this.tj;
        if (jVar != null) {
            jVar.j(xVar);
            com.bytedance.sdk.openadsdk.core.xt.j.cw.j jVar2 = (com.bytedance.sdk.openadsdk.core.xt.j.cw.j) this.tj.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class);
            j(jVar2);
            jVar2.xt(str);
            this.tj.j(qvVar);
            Map<String, Object> mapJ = com.bytedance.sdk.component.qv.up.j.j().j(this.g.hashCode() + this.g.ej());
            mapJ.put("convert_tag", xVar.i);
            j(xVar, mapJ);
            this.tj.j(view, qvVar);
        }
        j jVar3 = this.up;
        if (jVar3 != null) {
            jVar3.j(this, i2);
        }
    }

    public void j(com.bytedance.sdk.openadsdk.core.tj.x xVar, Map<String, Object> map) {
        try {
            map.put("live_saas_interaction_type", Integer.valueOf(xVar.j().optInt("live_saas_param_interaction_type", -1)));
        } catch (Exception unused) {
        }
    }

    private void j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j jVar) {
        ya yaVar = this.p;
        if (yaVar != null) {
            HashMap map = new HashMap();
            map.put("custom_express_gesture", 1);
            map.put("express_gesture_type", Integer.valueOf(yaVar.xt()));
            map.put("express_slide_direction", Integer.valueOf(yaVar.r()));
            map.put("express_slide_threshold", Double.valueOf(yaVar.cw()));
            jVar.j(map);
        }
    }

    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar, int i2) {
        if (i == -1 || cwVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.tj.x xVar = (com.bytedance.sdk.openadsdk.core.tj.x) cwVar;
        com.bytedance.sdk.openadsdk.core.tj.qv qvVar = new com.bytedance.sdk.openadsdk.core.tj.qv();
        qvVar.j(xVar.av);
        qvVar.j(xVar.j);
        qvVar.xt(xVar.xt);
        qvVar.cw(xVar.cw);
        qvVar.r(xVar.r);
        qvVar.j(xVar.az);
        JSONObject jSONObjectJ = xVar.j();
        int iOptInt = jSONObjectJ.optInt("convertActionType", Integer.MIN_VALUE);
        qvVar.cw(jSONObjectJ.optBoolean("is_compliant_download"));
        if (iOptInt == 1) {
            if (i == 2) {
                this.tj.cw();
            } else {
                this.f.cw();
            }
        } else if (iOptInt == 2) {
            if (i == 2) {
                this.tj.r();
            } else {
                this.f.r();
            }
        }
        View view2 = view == null ? this : view;
        com.bytedance.sdk.openadsdk.core.xt.j jVar = this.tj;
        if (jVar != null) {
            jVar.up(getDynamicShowType());
        }
        com.bytedance.sdk.openadsdk.core.xt.xt xtVar = this.f;
        if (xtVar != null) {
            xtVar.up(getDynamicShowType());
        }
        n nVar = this.g;
        int iJl = nVar != null ? nVar.jl() : 0;
        switch (i) {
            case 1:
                FrameLayout frameLayout = this.jy;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                j(view2, i2, xVar, qvVar, iJl);
                break;
            case 2:
                xt(view2, i2, xVar, qvVar, iJl);
                break;
            case 3:
                wq();
                break;
            case 4:
                FrameLayout frameLayout2 = this.jy;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                com.bytedance.sdk.openadsdk.core.rn.uf.tj(this.g);
                if ("embeded_ad".equals(this.ae) && uf() && !this.ws && com.bytedance.sdk.openadsdk.core.rn.uf.tj(this.g)) {
                    xt(view2, i2, xVar, qvVar, iJl);
                } else {
                    j(view2, i2, xVar, qvVar, iJl);
                }
                break;
            case 5:
                j(!this.mi);
                break;
            case 6:
                ae();
                break;
            case 8:
                tl();
                break;
        }
    }

    private boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.rn.uf.a();
        HashMap map = new HashMap();
        map.put("material_meta", this.g);
        map.put(com.umeng.analytics.pro.f.X, this.m);
        new xt.j(str).j(this.g.tv()).j(map).j().j();
        return true;
    }

    private void j(View view, int i, com.bytedance.sdk.openadsdk.core.tj.x xVar, com.bytedance.sdk.openadsdk.core.tj.qv qvVar, int i2) {
        if (n.up(this.g)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.xt.xt xtVar = this.f;
        if (xtVar != null) {
            j(((com.bytedance.sdk.openadsdk.core.xt.j.j.j) xtVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(), i);
            this.f.j(xVar);
            this.f.j(qvVar);
            this.f.j(view, qvVar);
        }
        j jVar = this.up;
        if (jVar != null) {
            jVar.j(this, i2);
        }
    }

    private void j(com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar, int i) {
        if (cwVar != null && (cwVar instanceof com.bytedance.sdk.openadsdk.core.qv.cw.up)) {
            com.bytedance.sdk.openadsdk.core.qv.cw.cw.cw cwVarTl = ((com.bytedance.sdk.openadsdk.core.qv.cw.up) cwVar).tl();
            cwVarTl.xt(true);
            cwVarTl.j(i);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.xt.az
    public void j(final com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar, final com.bytedance.sdk.component.adexpress.xt.ws wsVar) {
        this.ff = true;
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView.7
            @Override // java.lang.Runnable
            public void run() {
                NativeExpressView.this.xt(rVar, wsVar);
            }
        });
    }

    public void j(MotionEvent motionEvent) {
        View view = this.pz;
        if (view != null) {
            view.dispatchTouchEvent(motionEvent);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.r
    public void j(CharSequence charSequence, int i, int i2, boolean z) {
        j(Integer.parseInt(String.valueOf(charSequence)), i, z);
    }

    protected void j(int i, int i2, boolean z) {
        int iUp;
        if (TextUtils.equals(this.ae, "fullscreen_interstitial_ad")) {
            iUp = rn.j(this.tl.kt(), this.g) ? 0 : com.bytedance.sdk.openadsdk.core.v.xt().m(Integer.parseInt(this.x));
        } else if (!TextUtils.equals(this.ae, "rewarded_video")) {
            return;
        } else {
            iUp = com.bytedance.sdk.openadsdk.core.v.xt().up(Integer.parseInt(this.x));
        }
        int i3 = (i2 >= iUp || z) ? 1 : 0;
        int i4 = i2 <= iUp ? iUp - i2 : 0;
        com.bytedance.sdk.component.adexpress.xt.xt xtVar = this.hh;
        if (xtVar != null && xtVar.xt() != null) {
            this.hh.xt().j(String.valueOf(i), i3, i4, z);
        }
        if (this.q.cw() == 7 || this.q.cw() == 10) {
            com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
            if (rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r) {
                ((com.bytedance.sdk.component.adexpress.dynamic.r) rVar).j(String.valueOf(i), i3, i4, z);
            }
        }
    }

    private void j(n nVar, Context context, String str) {
        if (nVar == null || context == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rn.m.cw(nVar, context, str);
    }

    public void j(boolean z) {
        if (this.q.cw() == 7) {
            com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar = this.q;
            if (rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r) {
                ((com.bytedance.sdk.component.adexpress.dynamic.r) rVar).setSoundMute(z);
            }
        }
    }

    public void j(JSONObject jSONObject) {
        boolean zWs = com.bytedance.sdk.openadsdk.core.v.xt().ws();
        this.sm = zWs;
        if (zWs && com.bytedance.sdk.openadsdk.core.rn.uf.r(this.g)) {
            this.xq = new f(this.g, jSONObject, this);
        }
    }
}
