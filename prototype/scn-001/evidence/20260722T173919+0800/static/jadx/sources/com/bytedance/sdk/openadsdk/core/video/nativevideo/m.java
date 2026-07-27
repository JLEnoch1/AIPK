package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bykv.vk.openvk.component.video.api.r.xt;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bykv.vk.openvk.component.video.j.up.xt;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.f;
import com.bytedance.sdk.openadsdk.core.multipro.xt.j;
import com.bytedance.sdk.openadsdk.core.qv.tl;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.az;
import com.bytedance.sdk.openadsdk.core.widget.ws;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.core.xt.j.j.j;
import com.bytedance.sdk.openadsdk.i.cw.xt.jy;
import com.bytedance.sdk.openadsdk.res.layout.TTViewStub;
import com.bytedance.sdk.openadsdk.upie.video.lottie.TTLottieVideoContainer;
import com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView;
import com.bytedance.sdk.openadsdk.widget.RoundImageView;
import com.bytedance.sdk.openadsdk.widget.TTProgressBar;
import java.lang.ref.WeakReference;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class m implements com.bykv.vk.openvk.component.video.api.r.xt<n>, com.bykv.vk.openvk.component.video.api.renderview.j, l.j, az.xt, ws.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    az f8178a;
    protected TTViewStub ae;
    private final int aq;
    protected TTViewStub av;
    TTProgressBar az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RelativeLayout f8179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f8180c;
    n ch;
    ImageView cw;
    private RoundImageView e;
    private View ed;
    volatile boolean f;
    private j.InterfaceC0343j ff;
    ImageView g;
    com.bytedance.sdk.openadsdk.core.xt.j gq;
    private TextView gx;
    com.bytedance.sdk.openadsdk.core.qv.xt.cw h;
    private RelativeLayout hh;
    private View hl;
    int i;
    View j;
    TextView jy;
    private com.bytedance.sdk.openadsdk.core.xt.j k;
    private final int kc;
    int kt;
    xt l;
    com.bykv.vk.openvk.component.video.api.r.cw la;
    ImageView m;
    int mi;
    private NativeVideoTsView.j n;
    private RelativeLayout nd;
    private TextView ol;
    View oq;
    boolean p;
    private TextView q;
    private TextView qb;
    RoundImageView qv;
    View r;
    private RoundImageView rh;
    com.bytedance.sdk.openadsdk.core.xt.j rn;
    private AtomicBoolean rr;
    private ae ry;
    Context s;
    private int sm;
    boolean tj;
    View tl;
    boolean uf;
    View up;
    int v;
    TextView vl;
    int w;
    com.bytedance.sdk.openadsdk.f.j.xt.j.j wq;
    TextView ws;
    EnumSet<xt.j> x;
    private boolean xq;
    com.bykv.vk.openvk.component.video.api.renderview.xt xt;
    private String ya;
    private TTViewStub z;
    private final int zz;

    public m(Context context, View view, boolean z, EnumSet<xt.j> enumSet, n nVar, com.bykv.vk.openvk.component.video.api.r.cw cwVar, boolean z2, com.bytedance.sdk.openadsdk.core.xt.j jVar) {
        this.tj = true;
        this.p = true;
        this.uf = true;
        this.zz = 1;
        this.kc = 2;
        this.aq = 3;
        this.rr = new AtomicBoolean(false);
        if (this instanceof up) {
            return;
        }
        this.s = v.getContext().getApplicationContext();
        r(z2);
        this.j = view;
        this.tj = z;
        this.x = enumSet == null ? EnumSet.noneOf(xt.j.class) : enumSet;
        this.la = cwVar;
        this.k = jVar;
        this.ch = nVar;
        p();
        r(8);
        j(context, this.j, nVar);
        r();
        av();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        try {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            layoutParams.addRule(15);
            View view = this.oq;
            if (view != null) {
                view.setLayoutParams(layoutParams);
            }
            View view2 = this.j;
            if (view2 == null) {
                return;
            }
            int measuredWidth = view2.getMeasuredWidth();
            int measuredHeight = this.j.getMeasuredHeight();
            int iCw = ed.cw(this.s, 200.0f);
            int iCw2 = ed.cw(this.s, 331.0f);
            int iCw3 = ed.cw(this.s, 110.0f);
            int iCw4 = ed.cw(this.s, 100.0f);
            if (measuredWidth >= iCw && measuredHeight >= iCw2) {
                m(1);
                return;
            }
            if (measuredWidth > iCw3 && measuredHeight > iCw4) {
                m(3);
                return;
            }
            m(2);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    private void ed() {
        if (uf()) {
            ed.j((View) this.cw, 8);
            if (!v.xt().px()) {
                ed.j(this.r, 8);
                ed.j(this.up, 8);
                ed.j((View) this.m, 8);
                return;
            }
        }
        ed.j(this.r, 0);
        ed.j((View) this.nd, 8);
        ed.m(this.r);
        if (uf() && v.xt().px()) {
            ed.j(this.up, 8);
        } else {
            ed.m(this.up);
        }
        if (this.m == null || TextUtils.isEmpty(ln.xt(this.ch))) {
            return;
        }
        ed.m(this.m);
        com.bytedance.sdk.openadsdk.g.xt.j(ln.xt(this.ch)).j(this.m);
        j(this.m, ln.xt(this.ch));
    }

    private void gq() {
        if (this.s == null || this.j == null) {
            return;
        }
        View view = new View(this.s) { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.8
            private final AtomicBoolean xt = new AtomicBoolean(true);

            private void j() {
                if (this.xt.getAndSet(false) && (com.bytedance.sdk.openadsdk.core.video.cw.j.j(m.this.ch) || m.this.ch.jl() == 4)) {
                    m.this.h();
                }
                x.j(m.this.ch.hm(), m.this.ry, ae.class);
            }

            private void xt() {
                com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar;
                if (this.xt.getAndSet(true) || (cwVar = m.this.h) == null) {
                    return;
                }
                cwVar.xt();
            }

            @Override // android.view.View
            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                m.this.rr.set(false);
                j();
            }

            @Override // android.view.View
            protected void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                m.this.rr.set(true);
                xt();
            }

            @Override // android.view.View
            public void onFinishTemporaryDetach() {
                super.onFinishTemporaryDetach();
                j();
            }

            @Override // android.view.View
            protected void onMeasure(int i, int i2) {
                super.onMeasure(0, 0);
            }

            @Override // android.view.View
            public void onStartTemporaryDetach() {
                super.onStartTemporaryDetach();
                xt();
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = m.this.h;
                if (cwVar == null || !z) {
                    return;
                }
                cwVar.j();
            }
        };
        View view2 = this.j;
        if (view2 instanceof ViewGroup) {
            ((ViewGroup) view2).addView(view, 0, new RelativeLayout.LayoutParams(0, 0));
        }
    }

    private boolean gx() {
        n nVar;
        return this.p && this.oq != null && (nVar = this.ch) != null && nVar.rh() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        com.bytedance.sdk.openadsdk.l.ae.j(new g("native_video_layout_download_listener") { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.1
            @Override // java.lang.Runnable
            public void run() {
                m mVar = m.this;
                if (mVar.h == null) {
                    mVar.h = tl.j(mVar.s, mVar.ch, mVar.ya, false);
                }
                com.bytedance.sdk.openadsdk.core.xt.j jVar = m.this.gq;
                if (jVar != null) {
                    ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(m.this.h);
                }
                com.bytedance.sdk.openadsdk.core.xt.j jVar2 = m.this.rn;
                if (jVar2 != null) {
                    ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(m.this.h);
                }
                if (m.this.ff != null) {
                    m mVar2 = m.this;
                    mVar2.h.j(mVar2.ff);
                }
                com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = m.this.h;
                if (cwVar != null) {
                    cwVar.j(false);
                }
            }
        });
    }

    private boolean la() {
        n nVar = this.ch;
        return nVar != null && hh.m(nVar) == null && hh.ae(this.ch) == null && this.ch.k() == 1 && n.xt(this.ch);
    }

    private void p() {
        this.sm = 1;
        String strXt = uf.xt(this.ch);
        String str = "embeded_ad_landingpage";
        if (strXt == null) {
            strXt = this.p ? "embeded_ad" : "embeded_ad_landingpage";
        }
        this.sm = uf.xt(strXt);
        if (!this.p && strXt.equals("draw_ad")) {
            str = "draw_ad_landingpage";
        } else if (this.p || !strXt.equals("embeded_ad")) {
            str = strXt;
        }
        this.ya = str;
    }

    private boolean rn() {
        if (this.ch == null) {
            return false;
        }
        if ("fullscreen_interstitial_ad".equals(this.ya) || "rewarded_video".equals(this.ya)) {
            int iZw = this.ch.zw();
            float fUo = this.ch.uo();
            if (iZw == 1 && fUo == 100.0f) {
                return true;
            }
        }
        return false;
    }

    private boolean uf() {
        return TextUtils.equals(this.ya, "splash_ad") || TextUtils.equals(this.ya, "cache_splash_ad");
    }

    private void wq() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        n nVar = this.ch;
        if (nVar != null && com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            String strG = com.bytedance.sdk.openadsdk.core.tj.ed.g(this.ch);
            if (!TextUtils.isEmpty(strG)) {
                com.bytedance.sdk.openadsdk.g.xt.j(strG).j(this.rh);
            }
            String strCw = com.bytedance.sdk.openadsdk.core.tj.ed.cw(this.ch);
            String strTl = com.bytedance.sdk.openadsdk.core.tj.ed.tl(this.ch);
            if (!TextUtils.isEmpty(strCw)) {
                ed.j(this.ol, strCw);
            }
            if (this.nd == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.g.xt.j(strTl).cw(2).j(new av<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.10
                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(1)
                public void j(qv<Bitmap> qvVar) {
                    Bitmap bitmapJ = com.bytedance.sdk.component.adexpress.r.xt.j(m.this.s, qvVar.cw(), 25);
                    if (bitmapJ == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(m.this.nd.getResources(), bitmapJ);
                    com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (m.this.nd != null) {
                                m.this.nd.setBackground(bitmapDrawable);
                            }
                        }
                    });
                    m mVar = m.this;
                    com.bytedance.sdk.openadsdk.core.jy.cw.r(mVar.ch, mVar.ya, System.currentTimeMillis() - jCurrentTimeMillis);
                }

                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(2)
                public void j(int i, String str, Throwable th) {
                    m mVar = m.this;
                    com.bytedance.sdk.openadsdk.core.jy.cw.j(mVar.ch, mVar.ya, i, str);
                }
            }, 4);
        }
    }

    public void a() {
        if (uf()) {
            ed.j((View) this.cw, 8);
            ed.up(this.r);
            ed.up(this.up);
            ImageView imageView = this.m;
            if (imageView != null) {
                ed.up(imageView);
            }
        }
    }

    void av() {
        View view;
        p();
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.ch)) {
            com.bytedance.sdk.openadsdk.core.xt.j jVar = this.k;
            if (jVar != null) {
                this.gq = jVar;
            } else {
                this.gq = new com.bytedance.sdk.openadsdk.core.xt.j(this.s, this.ch, this.ya, this.sm);
            }
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.gq.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(new j.InterfaceC0376j() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.5
                @Override // com.bytedance.sdk.openadsdk.core.xt.j.j.j.InterfaceC0376j
                public void j(View view2, int i) {
                    if (m.this.n != null) {
                        m.this.n.j(view2, i);
                    }
                }
            });
            if (this.k == null && (view = this.j) != null) {
                view.setOnClickListener(this.gq);
                this.j.setOnTouchListener(this.gq);
            }
            if (ed.r(this.hh)) {
                this.hh.setOnClickListener(this.gq);
                this.hh.setOnTouchListener(this.gq);
                return;
            }
            return;
        }
        gq();
        com.bytedance.sdk.openadsdk.core.xt.j jVar2 = new com.bytedance.sdk.openadsdk.core.xt.j(this.s, this.ch, this.ya, this.sm);
        this.gq = jVar2;
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).xt(true);
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.gq.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(new j.InterfaceC0376j() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.6
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.j.j.InterfaceC0376j
            public void j(View view2, int i) {
                if (m.this.n != null) {
                    m.this.n.j(view2, i);
                }
            }
        });
        xt(this.gq);
        if (this.p) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.gq.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(true);
        } else {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.gq.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(false);
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.gq.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(true);
        }
        if (la()) {
            com.bytedance.sdk.openadsdk.core.xt.j jVar3 = new com.bytedance.sdk.openadsdk.core.xt.j(this.s, this.ch, this.ya, this.sm);
            this.rn = jVar3;
            xt(jVar3);
            this.ry = new ae(this);
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.rn.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).xt(true);
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.rn.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(new j.InterfaceC0376j() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.7
                @Override // com.bytedance.sdk.openadsdk.core.xt.j.j.j.InterfaceC0376j
                public void j(View view2, int i) {
                    if (m.this.n != null) {
                        m.this.n.j(view2, i);
                    }
                }
            });
            if (this.p) {
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.rn.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(true);
            } else {
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.rn.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(false);
            }
            j(this.rn);
            View view2 = this.j;
            if (view2 != null) {
                view2.setOnClickListener(this.rn);
                this.j.setOnTouchListener(this.rn);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ws.j
    public boolean az() {
        az azVar = this.f8178a;
        return azVar != null && azVar.j();
    }

    void ch() {
        ed.j(this.tl, 8);
        ed.j((View) this.g, 8);
        ed.j(this.oq, 8);
        ed.j((View) this.qv, 8);
        ed.j((View) this.vl, 8);
        ed.j((View) this.jy, 8);
        ed.j((View) this.ws, 8);
        ed.j(this.hl, 8);
        ed.j((View) this.f8179b, 8);
    }

    public void cw(boolean z) {
    }

    public boolean cw(int i) {
        return false;
    }

    protected void f() {
        ed.j(this.r, 8);
        ed.j((View) this.nd, 0);
        wq();
    }

    public com.bykv.vk.openvk.component.video.api.renderview.xt i() {
        return this.xt;
    }

    public void j(long j) {
    }

    public void j(long j, long j2) {
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ws.j
    public void j(View view, boolean z) {
    }

    public void j(ViewGroup viewGroup) {
    }

    public void j(String str) {
    }

    public boolean jy() {
        return this.f;
    }

    public void kt() {
        az azVar = this.f8178a;
        if (azVar != null) {
            azVar.j(false);
        }
    }

    boolean l() {
        return !this.x.contains(xt.j.alwayShowMediaView) || this.tj;
    }

    public void m() {
    }

    void mi() {
        if (this.l == null || this.f8178a != null) {
            return;
        }
        System.currentTimeMillis();
        az azVar = new az();
        this.f8178a = azVar;
        azVar.j(this.s, this.j);
        this.f8178a.j(this.l, this);
        System.currentTimeMillis();
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.az.xt
    public boolean oq() {
        return false;
    }

    public boolean qv() {
        return this.tj;
    }

    public void s() {
        n nVar = this.ch;
        if (nVar == null) {
            return;
        }
        if (this.ch.tz() != 5 ? nVar.tz() == 1 && e.i(this.ch) : true) {
            j(false, this.tj);
            j(this.j, v.getContext());
            if (this.g == null || TextUtils.isEmpty(ln.xt(this.ch))) {
                return;
            }
            ed.j(this.tl, 0);
            ed.j((View) this.g, 0);
            ed.j(this.oq, 8);
            com.bytedance.sdk.openadsdk.g.xt.j(ln.xt(this.ch)).j(this.g);
            j(this.g, ln.xt(this.ch));
        }
    }

    boolean tj() {
        if (this.l != null) {
            return true;
        }
        vl.r("NewLiveViewLayout", "callback is null");
        return false;
    }

    public void up() {
    }

    public void v() {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.ch)) {
            f();
        } else {
            ed.j((View) this.nd, 8);
            ed.m(this.r);
            ed.m(this.up);
        }
        ImageView imageView = this.cw;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        ed.j((View) this.cw, 8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.az.xt
    public void vl() {
        j(true, false);
    }

    protected void w() {
        if (this.ch == null) {
            return;
        }
        if (this.xq) {
            ed.j((View) this.qb, 8);
        }
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.ch)) {
            String strG = com.bytedance.sdk.openadsdk.core.tj.ed.g(this.ch);
            String strCw = com.bytedance.sdk.openadsdk.core.tj.ed.cw(this.ch);
            String strTl = com.bytedance.sdk.openadsdk.core.tj.ed.tl(this.ch);
            ed.j(this.hl, 0);
            ed.j((View) this.f8179b, 0);
            if (!TextUtils.isEmpty(strG)) {
                com.bytedance.sdk.openadsdk.g.xt.j(strG).j(this.e);
            }
            if (!TextUtils.isEmpty(strCw)) {
                ed.j(this.q, strCw);
            }
            if (this.f8179b == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.g.xt.j(strTl).cw(2).j(new av<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.9
                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(2)
                public void j(int i, String str, Throwable th) {
                }

                @Override // com.bytedance.sdk.component.m.av
                @ATSMethod(1)
                public void j(qv<Bitmap> qvVar) {
                    Bitmap bitmapJ = com.bytedance.sdk.component.adexpress.r.xt.j(m.this.s, qvVar.cw(), 25);
                    if (bitmapJ == null) {
                        return;
                    }
                    final BitmapDrawable bitmapDrawable = new BitmapDrawable(m.this.f8179b.getResources(), bitmapJ);
                    com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (m.this.f8179b != null) {
                                m.this.f8179b.setBackground(bitmapDrawable);
                            }
                        }
                    });
                }
            }, 4);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.ws.j
    public void ws() {
    }

    @TargetApi(14)
    public void x() {
        ed.j(this.j, 0);
        com.bykv.vk.openvk.component.video.api.renderview.xt xtVar = this.xt;
        if (xtVar != null) {
            View view = xtVar.getView();
            ed.j(view, 8);
            ed.j(view, 0);
        }
    }

    public void xt(ViewGroup viewGroup) {
    }

    public void xt(boolean z) {
    }

    private int ae(int i) {
        if (this.mi <= 0 || this.kt <= 0) {
            return 0;
        }
        int iCw = ed.cw(this.s, 228.0f);
        int iCw2 = ed.cw(this.s, 160.0f);
        int i2 = (int) (this.kt * ((i * 1.0f) / this.mi));
        return i2 > iCw ? iCw : i2 < iCw2 ? iCw2 : i2;
    }

    private void tl(int i) {
        ed.j(this.oq, i);
        ed.j(this.ed, i);
    }

    private void xt(com.bytedance.sdk.openadsdk.core.xt.j jVar) {
        n nVar;
        if (jVar == null || (nVar = this.ch) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.i.cw.xt.ws wsVarJ = com.bytedance.sdk.openadsdk.core.video.r.j.j(Integer.valueOf(nVar.hashCode()));
        if (wsVarJ instanceof com.bytedance.sdk.openadsdk.core.nativeexpress.v) {
            ((com.bytedance.sdk.openadsdk.core.nativeexpress.v) wsVarJ).j((com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class));
        }
    }

    public void cw(int i, int i2) {
        this.mi = i;
        this.kt = i2;
    }

    public void g() {
        TTProgressBar tTProgressBar = this.az;
        if (tTProgressBar != null) {
            tTProgressBar.setProgress(0);
            this.az.setSecondaryProgress(0);
        }
        r(8);
        if (l()) {
            this.xt.setVisibility(8);
        }
        ImageView imageView = this.m;
        if (imageView != null) {
            imageView.setImageDrawable(null);
            this.m.setBackground(null);
        }
        ImageView imageView2 = this.g;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
            this.g.setBackground(null);
        }
        r(8);
        ed.j(this.tl, 8);
        ed.j((View) this.g, 8);
        ed.j(this.oq, 8);
        ed.j((View) this.qv, 8);
        ed.j((View) this.vl, 8);
        ed.j((View) this.jy, 8);
        ed.j(this.hl, 8);
        ed.j((View) this.f8179b, 8);
        az azVar = this.f8178a;
        if (azVar != null) {
            azVar.j(true);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.xt
    @SuppressLint({"ClickableViewAccessibility"})
    public /* bridge */ /* synthetic */ void j(n nVar, WeakReference weakReference, boolean z) {
        j2(nVar, (WeakReference<Context>) weakReference, z);
    }

    public void m(int i) {
        n nVar;
        if (this.qv == null || (nVar = this.ch) == null || nVar.ig() == null || this.ch.ig().j() == null) {
            return;
        }
        if (i == 1) {
            int iCw = ed.cw(this.s, 71.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iCw, iCw);
            layoutParams.addRule(14);
            this.qv.setLayoutParams(layoutParams);
            this.vl.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.bottomMargin = ed.cw(this.s, 16.0f);
            layoutParams2.topMargin = ed.cw(this.s, 8.0f);
            layoutParams2.leftMargin = ed.cw(this.s, 16.0f);
            layoutParams2.rightMargin = ed.cw(this.s, 16.0f);
            layoutParams2.addRule(3, this.qv.getId());
            layoutParams2.addRule(14);
            this.jy.setLayoutParams(layoutParams2);
            this.jy.setTextSize(16.0f);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, ed.cw(this.s, 32.0f));
            layoutParams3.addRule(14);
            layoutParams3.addRule(3, this.jy.getId());
            layoutParams3.leftMargin = ed.cw(this.s, 20.0f);
            layoutParams3.rightMargin = ed.cw(this.s, 20.0f);
            this.ws.setPadding(ed.cw(this.s, 36.0f), ed.cw(this.s, 7.0f), ed.cw(this.s, 36.0f), ed.cw(this.s, 8.0f));
            this.ws.setLayoutParams(layoutParams3);
            this.ws.setEllipsize(TextUtils.TruncateAt.END);
            this.ws.setSingleLine(true);
            this.ws.setTextSize(14.0f);
            return;
        }
        if (i == 2) {
            int iCw2 = ed.cw(this.s, 40.0f);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iCw2, iCw2);
            layoutParams4.addRule(14);
            this.qv.setLayoutParams(layoutParams4);
            this.vl.setLayoutParams(layoutParams4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams5.bottomMargin = ed.cw(this.s, 8.0f);
            layoutParams5.topMargin = ed.cw(this.s, 8.0f);
            layoutParams5.addRule(3, this.qv.getId());
            layoutParams5.addRule(14);
            this.jy.setLayoutParams(layoutParams5);
            this.jy.setTextSize(10.0f);
            ed.j((View) this.ws, 8);
            return;
        }
        int iCw3 = ed.cw(this.s, 49.0f);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(iCw3, iCw3);
        layoutParams6.addRule(14);
        this.qv.setLayoutParams(layoutParams6);
        this.vl.setLayoutParams(layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.bottomMargin = ed.cw(this.s, 8.0f);
        layoutParams7.topMargin = ed.cw(this.s, 8.0f);
        layoutParams7.addRule(3, this.qv.getId());
        layoutParams7.addRule(14);
        this.jy.setLayoutParams(layoutParams7);
        this.jy.setTextSize(13.0f);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, ed.cw(this.s, 28.0f));
        layoutParams8.addRule(13);
        layoutParams8.addRule(3, this.jy.getId());
        int iCw4 = ed.cw(this.s, 20.0f);
        int iCw5 = ed.cw(this.s, 25.0f);
        int iCw6 = ed.cw(this.s, 6.0f);
        TextPaint paint = this.ws.getPaint();
        Rect rect = new Rect();
        CharSequence text = this.ws.getText();
        if (TextUtils.isEmpty(text)) {
            text = "";
        }
        String string = text.toString();
        paint.getTextBounds(string, 0, string.length(), rect);
        this.ws.setTextSize(13.0f);
        if (this.ws.getWidth() > (iCw5 * 2) + rect.width() && this.ws.getHeight() > (iCw6 * 2) + rect.height()) {
            layoutParams8.leftMargin = iCw4;
            layoutParams8.rightMargin = iCw4;
            this.ws.setPadding(iCw5, ed.cw(this.s, 5.0f), iCw5, iCw6);
        }
        this.ws.setEllipsize(TextUtils.TruncateAt.END);
        this.ws.setSingleLine(true);
        this.ws.setLayoutParams(layoutParams8);
    }

    void r() {
        this.xt.j(this);
        ImageView imageView = this.cw;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.11
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (m.this.tj()) {
                        TextView textView = m.this.ws;
                        if (textView == null || textView.getVisibility() != 0) {
                            m mVar = m.this;
                            mVar.l.j(mVar, view);
                        }
                    }
                }
            });
        }
    }

    public void up(int i) {
        ed.j(this.j, 0);
        com.bykv.vk.openvk.component.video.api.renderview.xt xtVar = this.xt;
        if (xtVar != null) {
            xtVar.setVisibility(i);
        }
    }

    private void j(com.bytedance.sdk.openadsdk.core.xt.j jVar) {
        n nVar;
        if (jVar == null || (nVar = this.ch) == null || !com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("click_live_element", "click_live_feed");
        ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).j(map);
    }

    public void cw(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        if (this.j.getParent() == null) {
            viewGroup.addView(this.j);
        }
        r(0);
    }

    public void tl() {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.ch)) {
            ed.j((View) this.nd, 8);
        } else {
            ed.up(this.r);
        }
    }

    public void r(boolean z) {
        this.p = z;
        if (z) {
            com.bytedance.sdk.openadsdk.core.xt.j jVar = this.gq;
            if (jVar != null) {
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(true);
            }
            com.bytedance.sdk.openadsdk.core.xt.j jVar2 = this.rn;
            if (jVar2 != null) {
                ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(true);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.xt.j jVar3 = this.gq;
        if (jVar3 != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar3.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(true);
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.gq.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(true);
        }
        com.bytedance.sdk.openadsdk.core.xt.j jVar4 = this.rn;
        if (jVar4 != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar4.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).cw(true);
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) this.rn.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(true);
        }
    }

    public void up(boolean z) {
        this.xq = z;
    }

    private void xt(Context context, View view) {
        if (view == null) {
            return;
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(2114387894);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(2114387694);
        if (rn()) {
            ed.j((View) relativeLayout, 0);
            ed.j((View) relativeLayout2, 8);
            this.nd = relativeLayout;
        } else {
            ed.j((View) relativeLayout2, 0);
            ed.j((View) relativeLayout, 8);
            this.nd = relativeLayout2;
        }
        RelativeLayout relativeLayout3 = this.nd;
        if (relativeLayout3 == null) {
            return;
        }
        this.rh = (RoundImageView) relativeLayout3.findViewById(2114387837);
        this.ol = (TextView) this.nd.findViewById(2114387748);
        this.hh = (RelativeLayout) this.nd.findViewById(2114387699);
    }

    public void ae() {
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(this.ch)) {
            f();
        } else {
            ed();
        }
        ImageView imageView = this.cw;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        ed.j((View) this.cw, 8);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.xt
    public View cw() {
        return this.j;
    }

    public void j(NativeVideoTsView.j jVar) {
        this.n = jVar;
    }

    public void j(jy jyVar) {
        j(jyVar, this.gq);
        j(jyVar, this.rn);
    }

    private void j(jy jyVar, com.bytedance.sdk.openadsdk.core.xt.j jVar) {
        f fVarR;
        if (jVar == null) {
            return;
        }
        ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(jyVar);
        com.bytedance.sdk.openadsdk.core.xt.j.cw.cw cwVar = (com.bytedance.sdk.openadsdk.core.xt.j.cw.cw) jVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.cw.class);
        if ((jyVar instanceof com.bytedance.sdk.openadsdk.core.f.r) && (fVarR = ((com.bytedance.sdk.openadsdk.core.f.r) jyVar).r()) != null) {
            fVarR.j(cwVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, com.bykv.vk.openvk.component.video.api.renderview.xt] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.view.ViewGroup, android.widget.RelativeLayout] */
    void j(Context context, View view, n nVar) {
        ?? sSRenderTextureView;
        System.currentTimeMillis();
        if (view != null) {
            view.setKeepScreenOn(true);
        }
        if (com.bytedance.sdk.openadsdk.up.j.xt(nVar)) {
            sSRenderTextureView = new TTLottieVideoContainer(this.s);
        } else if (com.bytedance.sdk.openadsdk.up.j.cw(nVar)) {
            sSRenderTextureView = new UpieVideoView(context, com.bytedance.sdk.openadsdk.up.j.g(nVar));
        } else {
            sSRenderTextureView = new SSRenderTextureView(this.s);
        }
        if (view instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            ((RelativeLayout) view).addView(sSRenderTextureView, 0, layoutParams);
            if (uf()) {
                view.setBackgroundColor(0);
            } else {
                view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
        ed.j((View) sSRenderTextureView, 8);
        this.xt = sSRenderTextureView;
        this.cw = (ImageView) view.findViewById(2114387632);
        this.az = (TTProgressBar) view.findViewById(2114387659);
        this.r = view.findViewById(2114387906);
        this.up = view.findViewById(2114387637);
        this.m = (ImageView) view.findViewById(2114387657);
        this.ae = (TTViewStub) view.findViewById(2114387750);
        this.z = (TTViewStub) view.findViewById(2114387672);
        this.av = (TTViewStub) view.findViewById(2114387834);
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            xt(context, view);
        }
        System.currentTimeMillis();
    }

    public void r(int i) {
        this.v = i;
        ed.j(this.j, i);
    }

    private void xt(View view, Context context) {
        TTViewStub tTViewStub;
        if (view == null || context == null || (tTViewStub = this.av) == null || tTViewStub.getParent() == null || this.ed != null) {
            return;
        }
        this.av.j();
        this.ed = view.findViewById(2114387680);
        this.f8180c = (TextView) view.findViewById(2114387874);
        this.gx = (TextView) view.findViewById(2114387848);
    }

    public m(Context context, View view, boolean z, EnumSet<xt.j> enumSet, n nVar, com.bykv.vk.openvk.component.video.api.r.cw cwVar, com.bytedance.sdk.openadsdk.core.xt.j jVar) {
        this(context, view, z, enumSet, nVar, cwVar, true, jVar);
    }

    public void xt(boolean z, boolean z2) {
        ImageView imageView = this.cw;
        if (imageView != null) {
            if (z) {
                kt.j(this.s, "tt_play_movebar_textpage", imageView);
            } else {
                kt.j(this.s, "tt_stop_movebar_textpage", imageView);
            }
        }
    }

    public void xt(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        View view = this.j;
        if (view == null || (layoutParams = view.getLayoutParams()) == null) {
            return;
        }
        if (i == -1 || i == -2 || i > 0) {
            layoutParams.width = i;
        }
        if (i2 == -1 || i2 == -2 || i2 > 0) {
            layoutParams.height = i2;
        }
        this.j.setLayoutParams(layoutParams);
    }

    public void xt(int i) {
        vl.j("Progress", "setSeekProgress-percent=".concat(String.valueOf(i)));
        ed.j((View) this.az, 0);
        TTProgressBar tTProgressBar = this.az;
        if (tTProgressBar != null) {
            tTProgressBar.setProgress(i);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.xt
    public void xt() {
        if (uf()) {
            ed.j(this.r, 8);
            ed.j(this.up, 8);
            ed.j((View) this.m, 8);
            ed.j((View) this.cw, 8);
            return;
        }
        ed.j((View) this.nd, 8);
        ed.up(this.r);
        ed.up(this.up);
        ImageView imageView = this.m;
        if (imageView != null) {
            ed.up(imageView);
        }
    }

    protected void j(Context context, View view) {
        TTViewStub tTViewStub;
        if (view == null || context == null || (tTViewStub = this.z) == null || tTViewStub.getParent() == null || this.hl != null) {
            return;
        }
        this.hl = this.z.j();
        this.f8179b = (RelativeLayout) view.findViewById(2114387953);
        this.e = (RoundImageView) view.findViewById(2114387958);
        this.q = (TextView) view.findViewById(2114387932);
        this.qb = (TextView) view.findViewById(2114387883);
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.j
    public void xt(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.xt.getHolder()) {
            return;
        }
        this.f = false;
        if (tj()) {
            this.l.xt(this, surfaceHolder);
        }
    }

    void j(View view, Context context) {
        TTViewStub tTViewStub;
        if (view == null || context == null || (tTViewStub = this.ae) == null || tTViewStub.getParent() == null || this.tl != null) {
            return;
        }
        this.tl = this.ae.j();
        this.ae.setVisibility(0);
        this.g = (ImageView) view.findViewById(2114387810);
        this.oq = view.findViewById(2114387961);
        this.qv = (RoundImageView) view.findViewById(2114387670);
        this.vl = (TextView) view.findViewById(2114387957);
        this.jy = (TextView) view.findViewById(2114387770);
        this.ws = (TextView) view.findViewById(2114387692);
    }

    public boolean j(int i, com.bykv.vk.openvk.component.video.api.cw.cw cwVar, boolean z) {
        az azVar = this.f8178a;
        return azVar == null || azVar.j(i, cwVar, z);
    }

    public void j(com.bykv.vk.openvk.component.video.api.r.j jVar) {
        if (jVar instanceof xt) {
            this.l = (xt) jVar;
            mi();
        }
    }

    public void j(int i, int i2) {
        if (i == -1) {
            i = ed.r(this.s);
        }
        if (i <= 0) {
            return;
        }
        this.i = i;
        if (!qv() && !oq() && !this.x.contains(xt.j.fixedSize)) {
            this.w = ae(i);
        } else {
            this.w = i2;
        }
        xt(this.i, this.w);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.xt
    public void j() {
        j(false, this.tj);
        ch();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.xt
    public void j(boolean z) {
        this.uf = z;
    }

    protected void j(final ImageView imageView, String str) {
        if (imageView == null || !com.bytedance.sdk.openadsdk.up.j.j(this.ch) || com.bytedance.sdk.openadsdk.up.j.ae(this.ch)) {
            return;
        }
        com.bytedance.sdk.openadsdk.g.xt.j(str).j(Bitmap.Config.ARGB_4444).cw(2).j(new av<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.12
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i, String str2, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(qv<Bitmap> qvVar) {
                Bitmap bitmapCw;
                if (qvVar == null || (bitmapCw = qvVar.cw()) == null) {
                    return;
                }
                final Bitmap bitmapJ = com.bytedance.sdk.component.adexpress.r.xt.j(m.this.s, bitmapCw, 25);
                com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (bitmapJ != null) {
                            imageView.setBackground(new BitmapDrawable(bitmapJ));
                        }
                    }
                });
            }
        }, 4);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: j, reason: avoid collision after fix types in other method */
    public void j2(n nVar, WeakReference<Context> weakReference, boolean z) {
        String strZk;
        n nVar2;
        if (nVar == null || uf()) {
            return;
        }
        j(false, this.tj);
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            j(v.getContext(), this.j);
            w();
            return;
        }
        j(this.j, v.getContext());
        View view = this.tl;
        if (view != null) {
            ed.j(view, 0);
        }
        ImageView imageView = this.g;
        if (imageView != null) {
            ed.j((View) imageView, 0);
        }
        if (uf.cw(this.ch)) {
            xt(this.j, v.getContext());
            ed.j(this.oq, 8);
            ed.j((View) this.g, 0);
            ed.j(this.ed, 0);
            ed.j((View) this.f8180c, 0);
            ed.j((View) this.gx, 0);
            if (this.gx != null && com.bytedance.sdk.component.utils.ws.cw(v.getContext()) == 0) {
                ed.j((View) this.gx, 8);
            }
            View view2 = this.tl;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        com.bykv.vk.openvk.component.video.api.r.cw cwVar = m.this.la;
                        if (cwVar != null) {
                            ((com.bykv.vk.openvk.component.video.api.r.j) cwVar).j();
                            com.bytedance.sdk.openadsdk.f.j.xt.j.j jVar = m.this.wq;
                            if (jVar != null) {
                                jVar.j();
                            }
                        }
                    }
                });
            }
            if (this.g != null && !TextUtils.isEmpty(ln.xt(this.ch))) {
                if (com.bytedance.sdk.openadsdk.up.j.xt(nVar)) {
                    com.bytedance.sdk.openadsdk.g.xt.j(ln.xt(this.ch)).j(this.g);
                    j(this.g, ln.xt(this.ch));
                } else {
                    com.bykv.vk.openvk.component.video.j.up.xt.j(2147483647L, ln.j(this.ch), new xt.InterfaceC0187xt() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.3
                        @Override // com.bykv.vk.openvk.component.video.j.up.xt.InterfaceC0187xt
                        public void j(Bitmap bitmap) {
                            if (bitmap == null) {
                                com.bytedance.sdk.openadsdk.g.xt.j(ln.xt(m.this.ch)).j(m.this.g);
                                return;
                            }
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) m.this.g.getLayoutParams();
                            if (bitmap.getWidth() > bitmap.getHeight()) {
                                float height = (bitmap.getHeight() * ed.r(v.getContext())) / bitmap.getWidth();
                                layoutParams.width = ed.r(v.getContext());
                                layoutParams.height = (int) height;
                                layoutParams.addRule(13);
                                m.this.g.setLayoutParams(layoutParams);
                            }
                            m.this.g.setImageBitmap(bitmap);
                        }
                    });
                }
            }
        } else {
            ed.j(this.oq, 0);
            if (this.g != null && !TextUtils.isEmpty(ln.xt(this.ch))) {
                com.bytedance.sdk.openadsdk.g.xt.j(ln.xt(this.ch)).j(this.g);
                j(this.g, ln.xt(this.ch));
            }
            if (gx()) {
                this.oq.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.m.4
                    @Override // java.lang.Runnable
                    public void run() {
                        m.this.c();
                    }
                });
            }
        }
        if (!TextUtils.isEmpty(nVar.rs())) {
            strZk = nVar.rs();
        } else if (!TextUtils.isEmpty(nVar.hw())) {
            strZk = nVar.hw();
        } else {
            strZk = !TextUtils.isEmpty(nVar.zk()) ? nVar.zk() : "";
        }
        if (this.qv != null && (nVar2 = this.ch) != null && nVar2.ig() != null && this.ch.ig().j() != null) {
            ed.j((View) this.qv, 0);
            ed.j((View) this.vl, 4);
            com.bytedance.sdk.openadsdk.g.xt.j(this.ch.ig()).j(this.qv);
            if (la()) {
                this.qv.setOnClickListener(this.rn);
                this.qv.setOnTouchListener(this.rn);
            } else {
                this.qv.setOnClickListener(this.gq);
                this.qv.setOnTouchListener(this.gq);
            }
        } else if (!TextUtils.isEmpty(strZk)) {
            ed.j((View) this.qv, 4);
            ed.j((View) this.vl, 0);
            TextView textView = this.vl;
            if (textView != null) {
                textView.setText(strZk.substring(0, 1));
                if (la()) {
                    this.vl.setOnClickListener(this.rn);
                    this.vl.setOnTouchListener(this.rn);
                } else {
                    this.vl.setOnClickListener(this.gq);
                    this.vl.setOnTouchListener(this.gq);
                }
            }
        }
        if (this.jy != null && !TextUtils.isEmpty(strZk)) {
            this.jy.setText(strZk);
        }
        ed.j((View) this.jy, 0);
        ed.j((View) this.ws, 0);
        String strSf = nVar.sf();
        if (TextUtils.isEmpty(strSf)) {
            int iJl = nVar.jl();
            strSf = iJl != 4 ? iJl != 5 ? "查看详情" : "立即拨打" : "立即下载";
        }
        TextView textView2 = this.ws;
        if (textView2 != null) {
            textView2.setText(strSf);
            this.ws.setOnClickListener(this.gq);
            this.ws.setOnTouchListener(this.gq);
        }
        TextView textView3 = this.f8180c;
        if (textView3 != null) {
            textView3.setText(strSf);
            this.f8180c.setOnClickListener(this.gq);
            this.f8180c.setOnTouchListener(this.gq);
        }
        if (this.uf) {
            return;
        }
        tl(4);
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.j
    public void j(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != this.xt.getHolder()) {
            return;
        }
        this.f = true;
        if (tj()) {
            this.l.j(this, surfaceHolder);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.j
    public void j(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder != this.xt.getHolder()) {
            return;
        }
        tj();
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.j
    public void j(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f = true;
        if (tj()) {
            this.l.j(this, surfaceTexture);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.renderview.j
    public boolean j(SurfaceTexture surfaceTexture) {
        this.f = false;
        if (!tj()) {
            return true;
        }
        this.l.xt(this, surfaceTexture);
        return true;
    }

    public void j(boolean z, boolean z2, boolean z3) {
        ed.j((View) this.az, 0);
        ed.j((View) this.cw, (z && (ed.r(this.r) && ed.r(this.nd))) ? 0 : 8);
    }

    public void j(boolean z, boolean z2) {
        ed.j((View) this.az, z ? 0 : 8);
        ed.j((View) this.cw, 8);
    }

    public void j(com.bytedance.sdk.openadsdk.f.j.xt.j.j jVar) {
        this.wq = jVar;
        com.bytedance.sdk.openadsdk.core.xt.j jVar2 = this.gq;
        if (jVar2 != null) {
            ((com.bytedance.sdk.openadsdk.core.xt.j.j.j) jVar2.j(com.bytedance.sdk.openadsdk.core.xt.j.j.j.class)).j(jVar);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.xt
    public void j(Drawable drawable) {
        View view = this.j;
        if (view != null) {
            view.setBackgroundDrawable(drawable);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.xt
    public void j(int i) {
        ed.j((View) this.hh, i);
    }

    public void j(j.InterfaceC0343j interfaceC0343j) {
        this.ff = interfaceC0343j;
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVar = this.h;
        if (cwVar != null) {
            cwVar.j(interfaceC0343j);
        }
    }
}
