package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bykv.vk.openvk.component.video.api.r.cw;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.video.j.j;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class NativeExpressVideoView extends NativeExpressView implements cw.InterfaceC0184cw, cw.r {
    private HashSet<String> ch;
    boolean cw;
    private long f;
    int j;
    int r;
    private com.bytedance.sdk.openadsdk.core.multipro.xt.j tj;
    boolean up;
    private long v;
    private com.bytedance.sdk.component.adexpress.xt.r x;
    boolean xt;

    public NativeExpressVideoView(Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str) {
        super(context, nVar, xtVar, str, true);
        this.j = 1;
        this.xt = false;
        this.cw = true;
        this.up = true;
        this.mi = com.bytedance.sdk.openadsdk.core.v.xt().r(uf.g(this.g));
        ws();
    }

    private void setShowAdInteractionView(boolean z) {
        ExpressVideoView expressVideoView = this.oq;
        if (expressVideoView != null) {
            expressVideoView.setShowAdInteractionView(z);
        }
    }

    private void v() {
        try {
            this.tj = new com.bytedance.sdk.openadsdk.core.multipro.xt.j();
            ExpressVideoView expressVideoViewJ = j(this.m, this.g, this.ae);
            this.oq = expressVideoViewJ;
            expressVideoViewJ.setNativeExpressVideoView(this);
            this.oq.setAdCreativeClickListener(new NativeVideoTsView.j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.1
                @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.j
                public void j(View view, int i) {
                    j expressInteractionListener = NativeExpressVideoView.this.getExpressInteractionListener();
                    if (expressInteractionListener == null) {
                        return;
                    }
                    expressInteractionListener.j(view, i);
                }
            });
            this.oq.setShouldCheckNetChange(false);
            this.oq.setControllerStatusCallBack(new NativeVideoTsView.r() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.2
                @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.r
                public void j(boolean z, long j, long j2, long j3, boolean z2, boolean z3) {
                    NativeExpressVideoView.this.tj.j = z;
                    NativeExpressVideoView.this.tj.up = j;
                    NativeExpressVideoView.this.tj.m = j2;
                    NativeExpressVideoView.this.tj.ae = j3;
                    NativeExpressVideoView.this.tj.r = z2;
                    NativeExpressVideoView.this.tj.tl = z3;
                }
            });
            this.oq.setVideoAdLoadListener(this);
            this.oq.setVideoAdInteractionListener(this);
            if ("embeded_ad".equals(this.ae)) {
                this.oq.setIsAutoPlay(this.xt ? this.tl.up() : this.cw);
            } else if ("splash_ad".equals(this.ae)) {
                this.oq.setIsAutoPlay(true);
            } else {
                this.oq.setIsAutoPlay(this.cw);
            }
            if ("splash_ad".equals(this.ae)) {
                this.oq.setIsQuiet(true);
            } else {
                this.oq.setIsQuiet(com.bytedance.sdk.openadsdk.core.v.xt().r(this.r));
            }
            this.oq.cw();
        } catch (Exception e) {
            this.oq = null;
            com.bytedance.sdk.component.utils.vl.r("NativeExpressVideoView", "（dev ignore）ExpressVideoView-->print:" + e.toString());
        }
    }

    private void x() {
        ExpressVideoView expressVideoView;
        com.bytedance.sdk.component.adexpress.xt.r rVar = this.x;
        if (((rVar instanceof com.bytedance.sdk.component.adexpress.dynamic.j.j) || (rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r)) && (expressVideoView = this.oq) != null) {
            expressVideoView.xt(true);
            if (this.oq.A_()) {
                this.oq.setPauseIcon(true);
                this.oq.setVideoPlayStatus(2);
            } else {
                this.oq.setVideoPlayStatus(3);
                this.oq.setPauseIcon(false);
            }
            this.oq.performClick();
            this.oq.m();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void ae() {
        super.ae();
    }

    public void az() {
        this.oq.oq();
    }

    void cw(int i) {
        int iAe = com.bytedance.sdk.openadsdk.core.v.xt().ae(i);
        if (3 == iAe) {
            this.xt = false;
            this.cw = false;
        } else if (1 == iAe) {
            this.xt = false;
            this.cw = com.bytedance.sdk.component.utils.ws.r(this.m);
        } else if (2 == iAe) {
            if (com.bytedance.sdk.component.utils.ws.up(this.m) || com.bytedance.sdk.component.utils.ws.r(this.m) || com.bytedance.sdk.component.utils.ws.m(this.m)) {
                this.xt = false;
                this.cw = true;
            }
        } else if (5 == iAe) {
            if (com.bytedance.sdk.component.utils.ws.r(this.m) || com.bytedance.sdk.component.utils.ws.m(this.m)) {
                this.xt = false;
                this.cw = true;
            }
        } else if (4 == iAe) {
            this.xt = true;
        }
        if (!this.cw) {
            this.j = 3;
        }
        com.bytedance.sdk.component.utils.vl.j("NativeVideoAdView", "mIsAutoPlay=" + this.cw + ",status=" + iAe);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void g() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    public com.bykv.vk.openvk.component.video.api.r.cw getVideoController() {
        ExpressVideoView expressVideoView = this.oq;
        if (expressVideoView != null) {
            return expressVideoView.getVideoController();
        }
        return null;
    }

    public com.bytedance.sdk.openadsdk.core.multipro.xt.j getVideoModel() {
        return this.tj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(float f) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(float f, float f2, float f3, float f4, int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    public void jy() {
        super.jy();
        ExpressVideoView expressVideoView = this.oq;
        if (expressVideoView != null) {
            expressVideoView.mi();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void m() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        ExpressVideoView expressVideoView;
        int i;
        super.onAttachedToWindow();
        com.bytedance.sdk.component.adexpress.xt.r rVar = this.x;
        if ((!(rVar instanceof com.bytedance.sdk.component.adexpress.dynamic.j.j) && !(rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r)) || (expressVideoView = this.oq) == null || (i = this.j) == 2 || i == 5) {
            return;
        }
        expressVideoView.setNeedNativeVideoPlayBtnVisible(true);
        this.oq.z_();
        this.oq.y_();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ExpressVideoView expressVideoView;
        ImageView imageView;
        super.onWindowFocusChanged(z);
        com.bytedance.sdk.component.adexpress.xt.r rVar = this.x;
        if (((rVar instanceof com.bytedance.sdk.component.adexpress.dynamic.j.j) || (rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r)) && (expressVideoView = this.oq) != null && z && (imageView = expressVideoView.xt) != null && imageView.getVisibility() == 0) {
            this.oq.xt.setVisibility(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void oq() {
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.r
    public void p_() {
        cw.r rVar = this.qv;
        if (rVar != null) {
            rVar.p_();
        }
        com.bytedance.sdk.component.adexpress.xt.r rVar2 = this.x;
        if (rVar2 != null) {
            if (rVar2 instanceof com.bytedance.sdk.component.adexpress.dynamic.j.j) {
                ((com.bytedance.sdk.component.adexpress.dynamic.j.j) rVar2).up();
            }
            com.bytedance.sdk.component.adexpress.xt.r rVar3 = this.x;
            if (rVar3 instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r) {
                ((com.bytedance.sdk.openadsdk.core.ugeno.express.r) rVar3).jy();
            }
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.InterfaceC0184cw
    public void q_() {
        this.up = false;
        cw.InterfaceC0184cw interfaceC0184cw = this.vl;
        if (interfaceC0184cw != null) {
            interfaceC0184cw.q_();
        }
        this.j = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void qv() {
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.InterfaceC0184cw
    public void r_() {
        this.up = false;
        cw.InterfaceC0184cw interfaceC0184cw = this.vl;
        if (interfaceC0184cw != null) {
            interfaceC0184cw.r_();
        }
        this.ws = true;
        this.j = 3;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.InterfaceC0184cw
    public void s_() {
        this.up = false;
        cw.InterfaceC0184cw interfaceC0184cw = this.vl;
        if (interfaceC0184cw != null) {
            interfaceC0184cw.s_();
        }
        this.ws = false;
        this.j = 2;
    }

    public void setCanInterruptVideoPlay(boolean z) {
        ExpressVideoView expressVideoView = this.oq;
        if (expressVideoView != null) {
            expressVideoView.setCanInterruptVideoPlay(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.InterfaceC0184cw
    public void t_() {
        this.up = false;
        com.bytedance.sdk.component.adexpress.xt.r rVar = this.x;
        if (rVar != null) {
            if (rVar instanceof com.bytedance.sdk.component.adexpress.dynamic.j.j) {
                ((com.bytedance.sdk.component.adexpress.dynamic.j.j) rVar).r();
            }
            com.bytedance.sdk.component.adexpress.xt.r rVar2 = this.x;
            if (rVar2 instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r) {
                ((com.bytedance.sdk.openadsdk.core.ugeno.express.r) rVar2).vl();
            }
        }
        cw.InterfaceC0184cw interfaceC0184cw = this.vl;
        if (interfaceC0184cw != null) {
            interfaceC0184cw.t_();
        }
        this.j = 5;
        com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar = this.tj;
        if (jVar != null) {
            jVar.j = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void tl() {
        super.tl();
    }

    protected void ws() {
        this.jy = new FrameLayout(this.m);
        this.r = uf.g(this.g);
        this.ch = new HashSet<>();
        cw(this.r);
        v();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    public void xt(com.bytedance.sdk.component.adexpress.xt.r<? extends View> rVar, com.bytedance.sdk.component.adexpress.xt.ws wsVar) {
        ExpressVideoView expressVideoView;
        this.x = rVar;
        if ((rVar instanceof az) && ((az) rVar).D_() != null) {
            ((az) this.x).D_().j((qv) this);
        }
        if (wsVar != null && wsVar.cw()) {
            if ((wsVar.xt() == 2 || wsVar.xt() == 7) && (expressVideoView = this.oq) != null) {
                expressVideoView.j(this.m, 25, ln.xt(this.g));
            }
            j(wsVar);
        }
        com.bytedance.sdk.component.adexpress.xt.r rVar2 = this.x;
        if (rVar2 != null && (rVar2 instanceof com.bytedance.sdk.component.adexpress.dynamic.j.j)) {
            ((com.bytedance.sdk.component.adexpress.dynamic.j.j) rVar2).j(com.bytedance.sdk.openadsdk.core.v.xt().r(this.r));
        }
        super.xt(rVar, wsVar);
    }

    protected ExpressVideoView j(Context context, n nVar, String str) {
        return new ExpressVideoView(context, nVar, str, false);
    }

    private void j(final com.bytedance.sdk.component.adexpress.xt.ws wsVar) {
        if (wsVar == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xt(wsVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.3
                @Override // java.lang.Runnable
                public void run() {
                    NativeExpressVideoView.this.xt(wsVar);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(boolean z) {
        super.j(z);
        this.mi = z;
        this.oq.xt(z, true);
        ExpressVideoView expressVideoView = this.oq;
        if (expressVideoView != null && expressVideoView.getNativeVideoController() != null) {
            this.oq.getNativeVideoController().xt(z);
        }
        com.bytedance.sdk.component.adexpress.xt.r rVar = this.x;
        if (rVar == null || !(rVar instanceof com.bytedance.sdk.component.adexpress.dynamic.j.j)) {
            return;
        }
        ((com.bytedance.sdk.component.adexpress.dynamic.j.j) rVar).j(z);
    }

    public NativeExpressVideoView(boolean z, Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str) {
        super(z, context, nVar, xtVar, str, true);
        this.j = 1;
        this.xt = false;
        this.cw = true;
        this.up = true;
        this.mi = com.bytedance.sdk.openadsdk.core.v.xt().r(uf.g(this.g));
        ws();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(com.bytedance.sdk.component.adexpress.xt.ws wsVar) {
        if (wsVar == null) {
            return;
        }
        double dM = wsVar.m();
        double dAe = wsVar.ae();
        double dTl = wsVar.tl();
        double dG = wsVar.g();
        int iCw = ed.cw(this.m, (float) dM);
        int iCw2 = ed.cw(this.m, (float) dAe);
        int iCw3 = ed.cw(this.m, (float) dTl);
        int iCw4 = ed.cw(this.m, (float) dG);
        float fCw = wsVar.vl() > 0.0f ? ed.cw(this.m, wsVar.vl()) : 0.0f;
        float fCw2 = wsVar.jy() > 0.0f ? ed.cw(this.m, wsVar.jy()) : 0.0f;
        float fCw3 = wsVar.ws() > 0.0f ? ed.cw(this.m, wsVar.ws()) : 0.0f;
        float fCw4 = wsVar.az() > 0.0f ? ed.cw(this.m, wsVar.az()) : 0.0f;
        if (fCw2 < fCw) {
            fCw = fCw2;
        }
        if (fCw3 >= fCw) {
            fCw3 = fCw;
        }
        if (fCw4 >= fCw3) {
            fCw4 = fCw3;
        }
        if (wsVar.xt() != 2) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.jy.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(iCw3, iCw4);
            }
            layoutParams.width = iCw3;
            layoutParams.height = iCw4;
            layoutParams.topMargin = iCw2;
            layoutParams.leftMargin = iCw;
            this.jy.setLayoutParams(layoutParams);
        }
        ed.xt(this.jy, fCw4);
        this.jy.removeAllViews();
        ExpressVideoView expressVideoView = this.oq;
        if (expressVideoView != null) {
            this.jy.addView(expressVideoView);
            this.oq.j(0L, true, false);
            cw(this.r);
            if (!com.bytedance.sdk.component.utils.ws.r(this.m) && !this.cw && this.up) {
                this.oq.z_();
            }
            setShowAdInteractionView(false);
        }
        ViewGroup viewGroup = (ViewGroup) this.jy.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(this.jy);
        }
        if (wsVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.cw) {
            FrameLayout frameLayoutAv = ((com.bytedance.sdk.openadsdk.core.ugeno.express.cw) wsVar).av();
            if (frameLayoutAv != null) {
                ExpressVideoView expressVideoView2 = this.oq;
                if (expressVideoView2 != null) {
                    expressVideoView2.setClickable(false);
                }
                frameLayoutAv.addView(this.jy, new FrameLayout.LayoutParams(-1, -1));
                return;
            }
            return;
        }
        if (wsVar.xt() == 2) {
            View viewJ = wsVar.j();
            if (viewJ instanceof ViewGroup) {
                ExpressVideoView expressVideoView3 = this.oq;
                if (expressVideoView3 != null) {
                    expressVideoView3.setClickable(false);
                }
                ((ViewGroup) viewJ).addView(this.jy);
                return;
            }
            return;
        }
        this.kt.addView(this.jy);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(int i) {
        ExpressVideoView expressVideoView = this.oq;
        if (expressVideoView == null) {
            com.bytedance.sdk.component.utils.vl.r("NativeExpressVideoView", "onChangeVideoState,ExpressVideoView is null !!!!!!!!!!!!");
            return;
        }
        if (i == 1) {
            expressVideoView.j(0L, true, false);
            return;
        }
        if (i == 2 || i == 3) {
            expressVideoView.setVideoPlayStatus(i);
            this.oq.setCanInterruptVideoPlay(true);
            this.oq.performClick();
        } else if (i == 4) {
            expressVideoView.getNativeVideoController().oq();
        } else {
            if (i != 5) {
                return;
            }
            expressVideoView.j(0L, true, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.xt.tl
    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar) {
        if (i == -1 || cwVar == null) {
            return;
        }
        if (i == 4) {
            x();
        } else if (i != 5) {
            super.j(view, i, cwVar);
        } else {
            j(!this.mi);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.xt.tl
    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar, int i2) {
        if (i == -1 || cwVar == null) {
            return;
        }
        if (i != 4) {
            if (i != 5) {
                super.j(view, i, cwVar, i2);
                return;
            }
        } else if (this.ae == "draw_ad") {
            ExpressVideoView expressVideoView = this.oq;
            if (expressVideoView != null) {
                expressVideoView.performClick();
                return;
            }
            return;
        }
        j(!this.mi);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public long j() {
        return this.f;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.InterfaceC0184cw
    public void j(long j, long j2) {
        this.up = false;
        cw.InterfaceC0184cw interfaceC0184cw = this.vl;
        if (interfaceC0184cw != null) {
            interfaceC0184cw.j(j, j2);
        }
        if (j(j)) {
            this.j = 2;
        }
        this.f = j;
        this.v = j2;
        if (!this.ch.isEmpty()) {
            com.bykv.vk.openvk.component.video.api.r.cw videoController = this.oq.getVideoController();
            if (videoController instanceof com.bytedance.sdk.openadsdk.core.video.nativevideo.r) {
                ((com.bytedance.sdk.openadsdk.core.video.nativevideo.r) videoController).r(50);
            }
        }
        com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar = this.tj;
        if (jVar != null) {
            jVar.ae = j;
        }
        com.bytedance.sdk.component.adexpress.xt.r rVar = this.x;
        if (rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.r) {
            ((com.bytedance.sdk.openadsdk.core.ugeno.express.r) rVar).j(j, j2);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw.r
    public void j(int i, int i2) {
        cw.r rVar = this.qv;
        if (rVar != null) {
            rVar.j(i, i2);
        }
        this.f = this.v;
        this.j = 4;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(final int i, final String str) {
        super.j(i, str);
        com.bykv.vk.openvk.component.video.api.r.cw videoController = this.oq.getVideoController();
        if (videoController instanceof com.bytedance.sdk.openadsdk.core.video.nativevideo.r) {
            com.bytedance.sdk.openadsdk.core.video.nativevideo.r rVar = (com.bytedance.sdk.openadsdk.core.video.nativevideo.r) videoController;
            rVar.r(50);
            rVar.j(new j.InterfaceC0368j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.4
                @Override // com.bytedance.sdk.openadsdk.core.video.j.j.InterfaceC0368j
                public void j(long j, long j2) {
                    int iAbs = (int) Math.abs(((long) i) - j);
                    int i2 = i;
                    if (i2 < 0 || iAbs > 50 || i2 > j2 || iAbs >= 50 || NativeExpressVideoView.this.ch.contains(str)) {
                        return;
                    }
                    if (i > j) {
                        NativeExpressVideoView.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressVideoView.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                NativeExpressVideoView.this.oq.setVideoPlayStatus(2);
                                NativeExpressVideoView.this.oq.setCanInterruptVideoPlay(true);
                                NativeExpressVideoView.this.oq.performClick();
                                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                NativeExpressVideoView.this.xt(i, str);
                            }
                        }, iAbs);
                    } else {
                        NativeExpressVideoView.this.oq.setVideoPlayStatus(2);
                        NativeExpressVideoView.this.oq.setCanInterruptVideoPlay(true);
                        NativeExpressVideoView.this.oq.performClick();
                        NativeExpressVideoView.this.xt(i, str);
                    }
                    NativeExpressVideoView.this.ch.add(str);
                }
            });
        }
    }

    private boolean j(long j) {
        int i = this.j;
        if (i != 5 && i != 3 && j > this.f) {
            return true;
        }
        ExpressVideoView expressVideoView = this.oq;
        return expressVideoView != null && expressVideoView.A_();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public int xt() {
        ExpressVideoView expressVideoView;
        if (this.j == 3 && (expressVideoView = this.oq) != null) {
            expressVideoView.cw();
        }
        ExpressVideoView expressVideoView2 = this.oq;
        if (expressVideoView2 == null || !expressVideoView2.getNativeVideoController().f()) {
            return this.j;
        }
        return 1;
    }
}
