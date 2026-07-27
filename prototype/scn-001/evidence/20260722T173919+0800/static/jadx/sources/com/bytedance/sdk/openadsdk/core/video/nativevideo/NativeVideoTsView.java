package com.bytedance.sdk.openadsdk.core.video.nativevideo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bykv.vk.openvk.component.video.api.r.cw;
import com.bytedance.sdk.component.adexpress.widget.GifView;
import com.bytedance.sdk.component.m.av;
import com.bytedance.sdk.component.m.qv;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.ats.ATSMethod;
import com.bytedance.sdk.openadsdk.core.kt;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.h;
import com.bytedance.sdk.openadsdk.core.rn.i;
import com.bytedance.sdk.openadsdk.core.tj.az;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.r;
import com.bytedance.sdk.openadsdk.i.cw.xt.jy;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.l.oq;
import com.bytedance.sdk.openadsdk.m.cw.i;
import com.bytedance.sdk.openadsdk.res.layout.TTViewStub;
import com.google.android.material.badge.BadgeDrawable;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public class NativeVideoTsView extends FrameLayout implements cw.j, l.j, r.j {
    private static volatile com.bytedance.sdk.component.r.j.xt ya;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NativeExpressVideoView f8174a;
    protected FrameLayout ae;
    protected int av;
    protected String az;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f8175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8176c;
    private boolean ch;
    protected final Context cw;
    private View.OnAttachStateChangeListener e;
    private cw.InterfaceC0184cw ed;
    private boolean f;
    private boolean ff;
    protected boolean g;
    private final String gq;
    private boolean gx;
    private final l h;
    private boolean hh;
    private ViewTreeObserver.OnGlobalLayoutListener hl;
    AtomicBoolean i;
    private boolean j;
    protected ImageView jy;
    private boolean k;
    protected final AtomicBoolean kt;
    private boolean l;
    private boolean la;
    protected ViewGroup m;
    public r mi;
    private int n;
    private int nd;
    private boolean ol;
    protected RelativeLayout oq;
    private long p;
    private ViewGroup q;
    private com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae qb;
    protected ImageView qv;
    protected n r;
    private boolean rh;
    private TTViewStub rn;
    private volatile boolean ry;
    private boolean s;
    private xt sm;
    private String tj;
    protected boolean tl;
    private long uf;
    protected com.bykv.vk.openvk.component.video.api.r.cw up;
    private boolean v;
    protected ImageView vl;
    boolean w;
    private long wq;
    protected boolean ws;
    private boolean x;
    private boolean xq;
    private boolean xt;
    private cw z;
    private AtomicBoolean zz;

    public static class cw implements av {
        private int ae;
        private WeakReference<GifView> cw = new WeakReference<>(null);
        private az j;
        private int m;
        private n r;
        private String up;
        private WeakReference<ViewGroup> xt;

        public cw(az azVar, ViewGroup viewGroup, n nVar, String str, int i, int i2) {
            this.j = azVar;
            this.xt = new WeakReference<>(viewGroup);
            this.r = nVar;
            this.up = str;
            this.m = i;
            this.ae = i2;
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(1)
        public void j(final qv qvVar) {
            try {
                ViewGroup viewGroup = this.xt.get();
                if (viewGroup == null) {
                    return;
                }
                viewGroup.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.cw.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ViewGroup viewGroup2 = (ViewGroup) cw.this.xt.get();
                            if (viewGroup2 == null) {
                                return;
                            }
                            Context context = viewGroup2.getContext();
                            cw cwVar = cw.this;
                            cwVar.j(context, cwVar.j, qvVar, viewGroup2);
                        } catch (Exception e) {
                            vl.j(e);
                        }
                    }
                }, 100L);
            } catch (Exception e) {
                j(1002, "", e);
            }
        }

        @Override // com.bytedance.sdk.component.m.av
        @ATSMethod(2)
        public void j(int i, String str, Throwable th) {
            vl.r("copflg", "fail: ".concat(String.valueOf(str)));
            GifView gifView = this.cw.get();
            if (gifView != null) {
                gifView.setVisibility(8);
            }
            com.bytedance.sdk.openadsdk.core.jy.cw.j(this.r, this.up, 2);
        }

        private int j() {
            if (this.j.m() > 0.0d) {
                return (int) (((double) this.ae) * this.j.m());
            }
            return this.ae / 2;
        }

        private void j(Context context, FrameLayout.LayoutParams layoutParams, int i) {
            if (this.j.cw() == 2) {
                layoutParams.gravity = BadgeDrawable.BOTTOM_END;
                layoutParams.rightMargin = i;
                layoutParams.bottomMargin = i;
            } else {
                layoutParams.gravity = BadgeDrawable.TOP_START;
                layoutParams.leftMargin = i;
                layoutParams.topMargin = ed.cw(context, 19.0f);
            }
        }

        private void j(Object obj, qv qvVar, GifView gifView) {
            if (obj instanceof byte[]) {
                if (qvVar.tl()) {
                    gifView.j((byte[]) obj, false);
                    gifView.setRepeatConfig(false);
                } else {
                    gifView.setImageDrawable(i.j((byte[]) obj, 0));
                }
            }
        }

        private void j(GifView gifView) {
            if (gifView == null || gifView.getParent() == null) {
                return;
            }
            ((ViewGroup) gifView.getParent()).removeView(gifView);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(Context context, az azVar, qv qvVar, ViewGroup viewGroup) {
            FrameLayout.LayoutParams layoutParams;
            GifView gifView = new GifView(context);
            gifView.setAdjustViewBounds(true);
            gifView.setBackgroundColor(0);
            int iCw = ed.cw(context, 12.0f);
            this.m = viewGroup.getWidth() <= 0 ? this.m : viewGroup.getWidth();
            this.ae = viewGroup.getHeight() <= 0 ? this.ae : viewGroup.getHeight();
            int iJ = j();
            if (azVar.j() == 3) {
                if (iJ > ed.cw(context, 88.0f)) {
                    iJ = ed.cw(context, 88.0f);
                }
            } else if (azVar.j() == 4 && iJ > ed.cw(context, 178.0f)) {
                iJ = ed.cw(context, 178.0f);
            }
            int i = this.m - iCw;
            int iAe = (int) (((double) iJ) * azVar.ae());
            if (iAe > i && iAe > 0 && i > 0) {
                layoutParams = new FrameLayout.LayoutParams(i, -2);
            } else {
                layoutParams = new FrameLayout.LayoutParams(-2, iJ);
            }
            j(context, layoutParams, iCw);
            gifView.setVisibility(0);
            j(qvVar.cw(), qvVar, gifView);
            j(this.cw.get());
            viewGroup.addView(gifView, layoutParams);
            this.cw = new WeakReference<>(gifView);
            com.bytedance.sdk.openadsdk.core.jy.cw.j(this.r, this.up, 0);
        }
    }

    public interface j {
        void j(View view, int i);
    }

    public interface r {
        void j(boolean z, long j, long j2, long j3, boolean z2, boolean z3);
    }

    private class xt implements Runnable {
        private volatile boolean xt;

        private xt() {
        }

        public Runnable j(boolean z) {
            this.xt = z;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            NativeVideoTsView.this.xt(this.xt);
        }
    }

    public NativeVideoTsView(Context context, n nVar) {
        this(context, nVar, false, false);
    }

    private boolean a() {
        View view;
        if (!oq.j(this.r)) {
            view = this;
        } else if (hh.j(this.r) == 2) {
            view = this.f8174a;
        } else {
            ViewParent parent = getParent();
            view = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        }
        return uf.xt(view, 50, 5);
    }

    private boolean ch() {
        return TextUtils.equals(this.az, "splash_ad") || TextUtils.equals(this.az, "cache_splash_ad");
    }

    private void f() {
        if (!(this instanceof NativeDrawVideoTsView) || this.i.get() || com.bytedance.sdk.openadsdk.core.oq.i().rh() == null) {
            return;
        }
        this.jy.setImageBitmap(com.bytedance.sdk.openadsdk.core.oq.i().rh());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.jy.getLayoutParams();
        int iCw = ed.cw(getContext(), this.av);
        layoutParams.width = iCw;
        layoutParams.height = iCw;
        this.jy.setLayoutParams(layoutParams);
        this.i.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.bytedance.sdk.component.r.j.xt getKvCache() {
        return h.j("sp_multi_native_video_data");
    }

    private boolean gq() {
        return 2 == v.xt().ae(com.bytedance.sdk.openadsdk.core.rn.uf.g(this.r));
    }

    private void h() {
        if (this.q == null) {
            return;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                viewGroup.setClipChildren(false);
                if (viewGroup.hashCode() == this.q.hashCode()) {
                    this.q.hashCode();
                    return;
                }
            }
        }
    }

    private boolean l() {
        if (av()) {
            return false;
        }
        if (ya == null) {
            ya = getKvCache();
        }
        return ya.xt("key_video_is_from_detail_page", false) || ya.xt("key_video_isfromvideodetailpage", false);
    }

    private void la() {
        if (ya == null) {
            ya = getKvCache();
        }
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar == null || av() || !ya.xt("key_video_is_update_flag", false)) {
            return;
        }
        boolean zXt = ya.xt("key_native_video_complete", false);
        long jXt = ya.xt("key_video_current_play_position", -1L);
        long jXt2 = ya.xt("key_video_total_play_duration", cwVar.ws() + cwVar.vl());
        long jXt3 = ya.xt("key_video_duration", cwVar.ws());
        cwVar.cw(zXt);
        if (zXt) {
            cwVar.xt(jXt3);
        } else {
            cwVar.xt(jXt);
        }
        cwVar.cw(jXt2);
        cwVar.r(jXt3);
        ya.j("key_video_is_update_flag", false);
    }

    private void p() {
        if (av()) {
            return;
        }
        if (ya == null) {
            ya = getKvCache();
        }
        ya.j("key_video_isfromvideodetailpage", false);
        ya.j("key_video_is_from_detail_page", false);
    }

    private boolean rn() {
        return 5 == v.xt().ae(com.bytedance.sdk.openadsdk.core.rn.uf.g(this.r));
    }

    private void s() {
        boolean zA = a();
        if (this.ry && zA) {
            com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
            if (cwVar instanceof com.bytedance.sdk.openadsdk.core.video.nativevideo.r) {
                ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) cwVar).h();
            }
            this.ry = false;
        } else {
            if (this.sm == null) {
                this.sm = new xt();
            } else {
                tl.xt().removeCallbacks(this.sm);
            }
            this.sm.j(zA);
            tl.xt().post(this.sm);
        }
        this.h.sendEmptyMessageDelayed(1, this.wq);
    }

    private void tj() {
        addView(j(this.cw));
        B_();
    }

    private void tl() {
        j(0L, 0);
        this.ed = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        ViewTreeObserver viewTreeObserver = this.f8175b;
        if (viewTreeObserver == null || (onGlobalLayoutListener = this.hl) == null) {
            return;
        }
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    private void wq() {
        ed.up(this.vl);
        ed.up(this.oq);
    }

    private void x() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar == null) {
            return;
        }
        cwVar.r(this.j);
        ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) this.up).j((r.j) this);
        this.up.j(this);
    }

    protected void B_() {
        this.up = j(this.cw, this.ae, this.r, this.az, !av(), this.x, this.ch);
        x();
        this.e = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                NativeVideoTsView nativeVideoTsView = NativeVideoTsView.this;
                nativeVideoTsView.f8175b = nativeVideoTsView.m.getViewTreeObserver();
                if (NativeVideoTsView.this.f8175b == null || NativeVideoTsView.this.hl == null) {
                    return;
                }
                NativeVideoTsView.this.f8175b.addOnGlobalLayoutListener(NativeVideoTsView.this.hl);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                NativeVideoTsView.this.v();
            }
        };
        this.hl = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int width = NativeVideoTsView.this.m.getWidth();
                int height = NativeVideoTsView.this.m.getHeight();
                ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) NativeVideoTsView.this.up).j(width, height);
                NativeVideoTsView.this.v();
                NativeVideoTsView.this.xt(width, height);
            }
        };
    }

    public void C_() {
        ed.j((View) this.oq, 8);
        cw.InterfaceC0184cw interfaceC0184cw = this.ed;
        if (interfaceC0184cw != null && !this.ff) {
            this.ff = true;
            interfaceC0184cw.q_();
        }
        ed.j((View) this.oq, 8);
        com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae aeVar = this.qb;
        if (aeVar != null) {
            aeVar.j();
        }
    }

    protected void ae() {
        n nVar = this.r;
        if (nVar == null) {
            return;
        }
        int iG = com.bytedance.sdk.openadsdk.core.rn.uf.g(nVar);
        int iAe = v.xt().ae(iG);
        if (iAe == 1) {
            this.j = ws.r(this.cw);
        } else if (iAe == 2) {
            this.j = ws.up(this.cw) || ws.r(this.cw) || ws.m(this.cw) || ws.cw(v.getContext()) == 1;
        } else if (iAe == 3) {
            this.j = false;
        } else if (iAe == 4) {
            this.w = true;
        } else if (iAe == 5) {
            this.j = ws.r(this.cw) || ws.m(this.cw);
        }
        if (this.xt) {
            this.tl = false;
        } else {
            this.tl = v.xt().r(iG);
        }
        if ("splash_ad".equals(this.az)) {
            this.j = true;
            this.tl = true;
        }
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.r(this.j);
        }
    }

    public boolean av() {
        return this.xt;
    }

    public boolean az() {
        return this.tl;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.r.j
    public void g() {
        this.ry = true;
        if (this.h.hasMessages(1)) {
            return;
        }
        this.h.sendEmptyMessage(1);
    }

    public com.bykv.vk.openvk.component.video.api.r.cw getNativeVideoController() {
        return this.up;
    }

    public boolean getVideoError() {
        return this.v;
    }

    public void i() {
        com.bykv.vk.openvk.component.video.api.r.xt xtVarW;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar == null || (xtVarW = cwVar.w()) == null) {
            return;
        }
        xtVarW.j();
        View viewCw = xtVarW.cw();
        if (viewCw != null) {
            viewCw.setVisibility(8);
            if (viewCw.getParent() != null) {
                ((ViewGroup) viewCw.getParent()).removeView(viewCw);
            }
        }
    }

    public void jy() {
        if (!this.kt.get()) {
            this.kt.set(true);
            if (this.up != null) {
                l lVar = this.h;
                if (lVar != null) {
                    lVar.removeCallbacksAndMessages(null);
                }
                this.up.j(true, 3);
            }
        }
        this.zz.set(false);
    }

    public void mi() {
        l lVar = this.h;
        if (lVar != null) {
            lVar.removeCallbacksAndMessages(null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        super.onAttachedToWindow();
        if (this.rh) {
            ViewGroup viewGroup = this.m;
            if (viewGroup != null && (onAttachStateChangeListener = this.e) != null) {
                viewGroup.addOnAttachStateChangeListener(onAttachStateChangeListener);
            }
            r();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        View.OnAttachStateChangeListener onAttachStateChangeListener;
        super.onDetachedFromWindow();
        ViewGroup viewGroup = this.m;
        if (viewGroup != null && (onAttachStateChangeListener = this.e) != null) {
            viewGroup.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        up();
        this.z = null;
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        if (this.rh) {
            r();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        oq();
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        up();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar2;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar3;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar4;
        super.onWindowFocusChanged(z);
        if (this.rh) {
            this.f8176c = z;
            la();
            if (l() && (cwVar4 = this.up) != null && cwVar4.kt()) {
                p();
                ed.j((View) this.oq, 8);
                r(true);
                tl();
                return;
            }
            ae();
            if (!av() && ws() && (cwVar2 = this.up) != null && !cwVar2.av()) {
                if (this.h != null) {
                    if (z && (cwVar3 = this.up) != null && !cwVar3.kt()) {
                        this.h.obtainMessage(1).sendToTarget();
                        return;
                    } else {
                        this.h.removeMessages(1);
                        xt(false);
                        return;
                    }
                }
                return;
            }
            if (ws()) {
                return;
            }
            if (!z && (cwVar = this.up) != null && cwVar.i() != null && this.up.i().jy()) {
                this.h.removeMessages(1);
                xt(false);
            } else if (z) {
                this.h.obtainMessage(1).sendToTarget();
            }
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar2;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar3;
        super.onWindowVisibilityChanged(i);
        if (this.rh) {
            h();
            la();
            if (this.k) {
                this.k = i == 0;
            }
            if (l() && (cwVar3 = this.up) != null && cwVar3.kt()) {
                p();
                ed.j((View) this.oq, 8);
                r(true);
                tl();
                return;
            }
            ae();
            if (av() || !ws() || (cwVar = this.up) == null || cwVar.av() || this.r == null) {
                return;
            }
            boolean zXt = uf.xt(this, 20, 5);
            isShown();
            if (this.l && ln.ws(this.r) != null && zXt) {
                com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(4, this.r);
                rVarJ.xt(this.r.fs());
                rVarJ.xt(this.m.getWidth());
                rVarJ.cw(this.m.getHeight());
                rVarJ.cw(this.r.os());
                rVarJ.j(this.p);
                rVarJ.xt(az());
                j(rVarJ);
                ed.j((View) this.oq, 8);
            } else {
                try {
                    StringBuilder sb = new StringBuilder("onWindowVisibilityChanged materialMeta.getVideo() is null ");
                    sb.append(this.oq == null);
                    sb.append(" ");
                    sb.append(this.k);
                    sb.append(" ");
                    sb.append(hashCode());
                    vl.r("NativeVideoAdView", sb.toString());
                    if (this.k && this.oq == null) {
                        qv();
                        ed.j((View) this.oq, 0);
                    }
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
            if (i != 0 || !this.f8176c || this.h == null || (cwVar2 = this.up) == null || cwVar2.kt()) {
                return;
            }
            this.h.obtainMessage(1).sendToTarget();
        }
    }

    public void oq() {
        r rVar;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar;
        if (this.xt || (rVar = this.mi) == null || (cwVar = this.up) == null) {
            return;
        }
        rVar.j(cwVar.kt(), this.up.ws(), this.up.ws() + this.up.vl(), this.up.qv(), this.j, this.tl);
    }

    public void qv() {
        TTViewStub tTViewStub;
        if (ch() || this.cw == null || (tTViewStub = this.rn) == null || tTViewStub.getParent() == null || this.r == null || this.oq != null) {
            return;
        }
        if (this.rn.getParent() != null && (this.rn.getParent() instanceof ViewGroup)) {
            this.oq = (RelativeLayout) this.rn.j();
        }
        this.qv = (ImageView) findViewById(2114387954);
        ImageView imageView = (ImageView) findViewById(2114387853);
        this.jy = imageView;
        if (this.ws) {
            ed.j((View) imageView, 0);
        }
        if (!TextUtils.isEmpty(ln.xt(this.r))) {
            com.bytedance.sdk.openadsdk.g.xt.j(ln.xt(this.r)).j(this.qv);
            j(this.qv, ln.xt(this.r));
        }
        f();
    }

    public void setAdCreativeClickListener(j jVar) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) cwVar).j(jVar);
        }
    }

    public void setComplete(boolean z) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.cw(z);
        }
    }

    public void setControllerStatusCallBack(r rVar) {
        this.mi = rVar;
    }

    public void setDrawVideoListener(com.bytedance.sdk.openadsdk.f.j.xt.j.j jVar) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) cwVar).j(jVar);
        }
    }

    public void setEasyPlayableEventSender(com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae aeVar) {
        this.qb = aeVar;
    }

    public void setEnableAutoCheck(boolean z) {
        this.rh = z;
    }

    public void setEnableBlur(boolean z) {
        this.g = z;
    }

    public void setIsAutoPlay(boolean z) {
        n nVar;
        if (this.la || (nVar = this.r) == null) {
            return;
        }
        int iAe = v.xt().ae(com.bytedance.sdk.openadsdk.core.rn.uf.g(nVar));
        if (z && iAe != 4 && (!ws.up(this.cw) ? !(!ws.m(this.cw) ? ws.r(this.cw) : gq() || rn()) : !gq())) {
            z = false;
        }
        this.j = z;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.r(z);
        }
        if (this.j) {
            ed.j((View) this.oq, 8);
        } else {
            qv();
            RelativeLayout relativeLayout = this.oq;
            if (relativeLayout != null) {
                ed.j((View) relativeLayout, 0);
                if (ln.ws(this.r) != null) {
                    com.bytedance.sdk.openadsdk.g.xt.j(ln.xt(this.r)).j(this.qv);
                    j(this.qv, ln.xt(this.r));
                } else {
                    vl.r("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
                }
            }
        }
        this.la = true;
    }

    public void setIsQuiet(boolean z) {
        this.tl = z;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.xt(z);
        }
    }

    public void setMaterialMeta(n nVar) {
        this.r = nVar;
    }

    public void setNativeExpressVideoView(NativeExpressVideoView nativeExpressVideoView) {
        this.f8174a = nativeExpressVideoView;
    }

    public void setNativeVideoAdListener(cw.j jVar) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.j(jVar);
        }
    }

    public void setNativeVideoController(com.bykv.vk.openvk.component.video.api.r.cw cwVar) {
        this.up = cwVar;
    }

    public void setNeedNativeVideoPlayBtnVisible(boolean z) {
        this.ws = z;
    }

    public void setVideoAdClickListenerTTNativeAd(jy jyVar) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) cwVar).j(jyVar);
        }
    }

    public void setVideoAdInteractionListener(cw.InterfaceC0184cw interfaceC0184cw) {
        this.ed = interfaceC0184cw;
    }

    public void setVideoAdLoadListener(cw.r rVar) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.j(rVar);
        }
    }

    public void setVideoCacheUrl(String str) {
        this.tj = str;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 4 || i == 8) {
            jy();
        }
    }

    public void up() {
        this.mi = null;
        i();
        jy();
    }

    public boolean vl() {
        n nVar = this.r;
        return nVar != null && nVar.to() == 4 && hh.j(this.r) == 1 && !TextUtils.equals("draw_ad", this.az);
    }

    public void w() {
        if (this.up != null) {
            wq();
            this.up.xt();
        }
    }

    public boolean ws() {
        return this.j;
    }

    public NativeVideoTsView(Context context) {
        this(context, null, false, false);
    }

    public void cw(boolean z) {
        com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae aeVar = this.qb;
        if (aeVar != null) {
            aeVar.j(z);
        }
    }

    public void r() {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar == null) {
            B_();
        } else if ((cwVar instanceof com.bytedance.sdk.openadsdk.core.video.nativevideo.r) && !av()) {
            ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) this.up).z();
        }
        if (this.up == null || !this.kt.get()) {
            return;
        }
        this.kt.set(false);
        ae();
        if (!ws()) {
            if (this.up.kt()) {
                r(true);
                return;
            }
            vl.j("NativeVideoAdView", "attachTask.......mRlImgCover.....VISIBLE");
            qv();
            ed.j((View) this.oq, 0);
            return;
        }
        ImageView imageView = this.vl;
        if (imageView != null) {
            ed.j((View) imageView, 8);
        }
        if (ln.ws(this.r) == null) {
            vl.r("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
            return;
        }
        com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(4, this.r);
        rVarJ.xt(this.r.fs());
        rVarJ.xt(this.m.getWidth());
        rVarJ.cw(this.m.getHeight());
        rVarJ.cw(this.r.os());
        rVarJ.j(0L);
        rVarJ.j(oq.j(this.r));
        rVarJ.xt(az());
        if (ch()) {
            String strCw = g.j(0).cw();
            if (this.r.ih()) {
                strCw = g.j();
            }
            rVarJ.j(strCw);
        }
        j(rVarJ);
        this.up.cw(false);
    }

    public void xt(long j2, int i) {
        this.v = true;
    }

    public NativeVideoTsView(Context context, n nVar, boolean z, boolean z2) {
        this(context, nVar, z, z2, "embeded_ad", false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(int i, int i2) {
        if (av()) {
            return;
        }
        n nVar = this.r;
        az azVarVd = nVar == null ? null : nVar.vd();
        if (azVarVd != null && i2 > 0) {
            if (!azVarVd.tl()) {
                com.bytedance.sdk.openadsdk.core.jy.cw.j(this.r, this.az, 1);
                return;
            }
            this.n = i;
            this.nd = i2;
            if (this.z == null) {
                this.z = new cw(azVarVd, this.m, this.r, this.az, i, i2);
            }
            com.bytedance.sdk.openadsdk.g.xt.j(azVarVd.up()).cw(3).j(Bitmap.Config.RGB_565).j(this.z);
        }
    }

    public NativeVideoTsView(Context context, n nVar, String str, boolean z, boolean z2) {
        this(context, nVar, false, false, str, z, z2);
    }

    public NativeVideoTsView(Context context, n nVar, boolean z, boolean z2, String str, boolean z3, boolean z4) {
        super(context);
        this.j = true;
        this.tl = true;
        this.xt = false;
        this.f = false;
        this.v = false;
        this.x = false;
        this.ch = true;
        this.s = false;
        this.ws = true;
        this.az = "embeded_ad";
        this.av = 50;
        this.l = true;
        this.i = new AtomicBoolean(false);
        this.la = false;
        this.gq = kt.v();
        this.w = false;
        this.wq = 50L;
        this.uf = 500L;
        this.f8176c = true;
        this.gx = false;
        this.rh = true;
        this.ol = true;
        this.xq = false;
        this.kt = new AtomicBoolean(false);
        this.k = true;
        this.ry = false;
        this.zz = new AtomicBoolean(false);
        this.az = str;
        this.cw = context;
        this.r = nVar;
        this.xt = z;
        this.s = z2;
        this.x = z3;
        this.ch = z4;
        this.h = new l(com.bytedance.sdk.openadsdk.l.ae.xt(), this);
        setContentDescription("NativeVideoAdView");
        ae();
        tj();
        com.bytedance.sdk.openadsdk.l.ae.xt(new com.bytedance.sdk.component.oq.g("ts_video") { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.1
            @Override // java.lang.Runnable
            public void run() {
                if (NativeVideoTsView.ya == null) {
                    com.bytedance.sdk.component.r.j.xt unused = NativeVideoTsView.ya = NativeVideoTsView.this.getKvCache();
                }
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.j
    public void j(long j2, int i) {
        this.xq = true;
        cw.InterfaceC0184cw interfaceC0184cw = this.ed;
        if (interfaceC0184cw != null) {
            interfaceC0184cw.t_();
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.j
    public void j() {
        if (this.ed == null || !ch()) {
            return;
        }
        this.ed.t_();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.j
    public void j(long j2, long j3) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar;
        if (j2 != j3) {
            this.xq = false;
        }
        cw.InterfaceC0184cw interfaceC0184cw = this.ed;
        if (interfaceC0184cw != null) {
            interfaceC0184cw.j(j2, j3);
        }
        if (a() || (cwVar = this.up) == null) {
            return;
        }
        cwVar.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(boolean z) {
        if (this.xq || this.f == z) {
            return;
        }
        if (!z) {
            tl.xt().removeCallbacks(this.sm);
        }
        this.f = z;
        cw(z);
        if (this.r == null || this.up == null) {
            return;
        }
        boolean zL = l();
        p();
        if (zL && this.up.kt()) {
            r(true);
            tl();
            return;
        }
        if (z && !this.up.kt() && !this.up.av()) {
            if (this.up.i() != null && this.up.i().ws()) {
                if (this.j) {
                    if ("ALP-AL00".equals(this.gq)) {
                        this.up.tl();
                    } else {
                        ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) this.up).m(zL);
                    }
                    cw.InterfaceC0184cw interfaceC0184cw = this.ed;
                    if (interfaceC0184cw != null) {
                        interfaceC0184cw.s_();
                        return;
                    }
                    return;
                }
                this.f = false;
                return;
            }
            if (this.j && this.up.i() == null) {
                if (!this.kt.get()) {
                    this.kt.set(true);
                }
                this.zz.set(false);
                r();
                return;
            }
            return;
        }
        if (this.up.i() == null || !this.up.i().jy()) {
            return;
        }
        this.up.m();
        cw.InterfaceC0184cw interfaceC0184cw2 = this.ed;
        if (interfaceC0184cw2 != null) {
            interfaceC0184cw2.r_();
        }
    }

    private View j(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setId(2114387854);
        layoutParams.gravity = 17;
        frameLayout.setVisibility(8);
        this.m = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        frameLayout2.setId(2114387762);
        layoutParams2.gravity = 17;
        frameLayout2.setLayoutParams(layoutParams2);
        frameLayout.addView(frameLayout2);
        this.ae = frameLayout2;
        TTViewStub tTViewStub = new TTViewStub(context, new com.bytedance.sdk.openadsdk.res.layout.video.up());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        tTViewStub.setId(2114387613);
        tTViewStub.setLayoutParams(layoutParams3);
        frameLayout.addView(tTViewStub);
        this.rn = tTViewStub;
        return frameLayout;
    }

    protected void j(final ImageView imageView, String str) {
        if (imageView == null || !com.bytedance.sdk.openadsdk.up.j.j(this.r) || com.bytedance.sdk.openadsdk.up.j.ae(this.r)) {
            return;
        }
        com.bytedance.sdk.openadsdk.g.xt.j(str).j(Bitmap.Config.ARGB_4444).cw(2).j(new av<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.2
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
                final Bitmap bitmapJ = com.bytedance.sdk.component.adexpress.r.xt.j(NativeVideoTsView.this.cw, bitmapCw, 25);
                com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.2.1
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

    public void r(boolean z) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            cwVar.cw(z);
            com.bykv.vk.openvk.component.video.api.r.xt xtVarW = this.up.w();
            if (xtVarW != null) {
                xtVarW.xt();
                View viewCw = xtVarW.cw();
                if (viewCw != null) {
                    if (viewCw.getParent() != null) {
                        ((ViewGroup) viewCw.getParent()).removeView(viewCw);
                    }
                    viewCw.setVisibility(0);
                    addView(viewCw);
                    xtVarW.j(this.r, new WeakReference<>(this.cw), false);
                }
            }
        }
    }

    public void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.rn.getParent() != null && (this.rn.getParent() instanceof ViewGroup)) {
            this.oq = (RelativeLayout) this.rn.j();
        }
        ImageView imageView = (ImageView) findViewById(2114387954);
        this.qv = imageView;
        imageView.setImageDrawable(null);
        this.jy = (ImageView) findViewById(2114387853);
        com.bytedance.sdk.openadsdk.g.xt.j(str).j(this.qv);
        j(this.qv, str);
        ed.j((View) this.oq, 0);
    }

    public void xt(boolean z, boolean z2) {
        this.ol = z;
        this.hh = z2;
    }

    protected void xt(int i) {
        if (ws.cw(v.getContext()) == 0) {
            return;
        }
        if (this.up.i() != null) {
            if (this.up.i().jy() && i == 2) {
                xt(false);
                l lVar = this.h;
                if (lVar != null) {
                    lVar.removeMessages(1);
                }
                j(true);
                return;
            }
            if (this.up.i().ws() && i == 3) {
                this.j = true;
                xt(true);
                ae();
                l lVar2 = this.h;
                if (lVar2 != null) {
                    lVar2.sendEmptyMessageDelayed(1, this.wq);
                }
                j(false);
                return;
            }
        }
        if (ws() || this.zz.get()) {
            return;
        }
        this.zz.set(true);
        if (ln.ws(this.r) != null) {
            wq();
            com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(4, this.r);
            rVarJ.xt(this.r.fs());
            rVarJ.xt(this.m.getWidth());
            rVarJ.cw(this.m.getHeight());
            rVarJ.cw(this.r.os());
            rVarJ.j(this.p);
            rVarJ.xt(az());
            rVarJ.j(g.j(this.r.ly()).r());
            j(rVarJ);
        } else {
            vl.r("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
        }
        l lVar3 = this.h;
        if (lVar3 != null) {
            lVar3.sendEmptyMessageDelayed(1, this.wq);
        }
        j(false);
    }

    protected com.bykv.vk.openvk.component.video.api.r.cw j(Context context, ViewGroup viewGroup, n nVar, String str, boolean z, boolean z2, boolean z3) {
        return new com.bytedance.sdk.openadsdk.core.video.nativevideo.r(context, viewGroup, nVar, str, z, z2, z3);
    }

    public boolean j(long j2, boolean z, boolean z2) {
        boolean zJ = false;
        this.m.setVisibility(0);
        if (this.up == null) {
            this.up = new com.bytedance.sdk.openadsdk.core.video.nativevideo.r(this.cw, this.ae, this.r, this.az, this.x, this.ch);
            x();
        }
        this.p = j2;
        if (av()) {
            this.up.j(false);
            if (ln.ws(this.r) != null) {
                com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(4, this.r);
                rVarJ.xt(this.r.fs());
                rVarJ.xt(this.m.getWidth());
                rVarJ.cw(this.m.getHeight());
                rVarJ.cw(this.r.os());
                rVarJ.j(j2);
                rVarJ.xt(az());
                if (z2) {
                    this.up.xt(rVarJ);
                    return true;
                }
                zJ = j(rVarJ);
            }
            if (((j2 > 0 && !z && !z2) || (j2 > 0 && z && !this.s)) && (this.up instanceof com.bytedance.sdk.openadsdk.core.video.j.j)) {
                i.j jVar = new i.j();
                jVar.j(this.up.qv());
                jVar.cw(this.up.ws());
                jVar.xt(this.up.vl());
                com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
                ((com.bytedance.sdk.openadsdk.core.video.j.j) cwVar).xt(cwVar.w(), jVar);
            }
            return zJ;
        }
        if (vl() || this.g) {
            j(this.cw, 25, ln.xt(this.r));
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what != 1) {
            return;
        }
        s();
    }

    protected boolean j(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        if (this.up == null) {
            return false;
        }
        this.l = false;
        this.wq = this.uf;
        if (this.hh) {
            rVar.xt(this.ol);
        }
        return this.up.j(rVar);
    }

    protected void xt() {
        if (ws.cw(v.getContext()) == 0) {
            return;
        }
        if (this.up.i() != null) {
            if (this.up.i().jy()) {
                xt(false);
                l lVar = this.h;
                if (lVar != null) {
                    lVar.removeMessages(1);
                }
                j(true);
                return;
            }
            if (this.up.i().ws()) {
                this.j = true;
                xt(true);
                ae();
                l lVar2 = this.h;
                if (lVar2 != null) {
                    lVar2.sendEmptyMessageDelayed(1, this.wq);
                }
                j(false);
                return;
            }
        }
        if (ws() || this.zz.get()) {
            return;
        }
        this.zz.set(true);
        if (ln.ws(this.r) != null) {
            wq();
            com.bykv.vk.openvk.component.video.api.cw.r rVarJ = ln.j(4, this.r);
            rVarJ.xt(this.r.fs());
            rVarJ.xt(this.m.getWidth());
            rVarJ.cw(this.m.getHeight());
            rVarJ.cw(this.r.os());
            rVarJ.j(this.p);
            rVarJ.xt(az());
            j(rVarJ);
        } else {
            vl.r("NativeVideoAdView", "attachTask materialMeta.getVideo() is null !!");
        }
        l lVar3 = this.h;
        if (lVar3 != null) {
            lVar3.sendEmptyMessageDelayed(1, this.wq);
        }
        j(false);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.r.j
    public void j(int i) {
        ae();
    }

    protected void j(boolean z) {
        if (this.vl == null) {
            this.vl = new ImageView(getContext());
            if (com.bytedance.sdk.openadsdk.core.oq.i().rh() != null) {
                this.vl.setImageBitmap(com.bytedance.sdk.openadsdk.core.oq.i().rh());
            } else {
                com.bytedance.sdk.component.utils.kt.j(v.getContext(), "tt_new_play_video", this.vl);
            }
            this.vl.setScaleType(ImageView.ScaleType.FIT_XY);
            int iCw = ed.cw(getContext(), this.av);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iCw, iCw);
            layoutParams.gravity = 17;
            this.m.addView(this.vl, layoutParams);
        }
        if (z) {
            this.vl.setVisibility(0);
        } else {
            this.vl.setVisibility(8);
        }
    }

    public void j(int i, int i2) {
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar != null) {
            ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) cwVar).j(i, i2);
        }
    }

    public void j(final Context context, final int i, String str) {
        final com.bykv.vk.openvk.component.video.api.r.xt xtVarW;
        com.bykv.vk.openvk.component.video.api.r.cw cwVar = this.up;
        if (cwVar == null || (xtVarW = cwVar.w()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.g.xt.j(str).j(Bitmap.Config.ARGB_4444).cw(2).j(new av<Bitmap>() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.5
            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(2)
            public void j(int i2, String str2, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.m.av
            @ATSMethod(1)
            public void j(qv<Bitmap> qvVar) {
                Bitmap bitmapJ = com.bytedance.sdk.component.adexpress.r.xt.j(context, qvVar.cw(), i);
                if (bitmapJ == null) {
                    return;
                }
                final BitmapDrawable bitmapDrawable = new BitmapDrawable(NativeVideoTsView.this.getResources(), bitmapJ);
                com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bykv.vk.openvk.component.video.api.r.xt xtVar = xtVarW;
                        if (xtVar != null) {
                            xtVar.j(bitmapDrawable);
                        }
                    }
                });
            }
        }, 4);
    }
}
