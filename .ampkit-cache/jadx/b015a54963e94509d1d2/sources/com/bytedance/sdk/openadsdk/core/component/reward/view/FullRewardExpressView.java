package com.bytedance.sdk.openadsdk.core.component.reward.view;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.xt.cw;
import com.bytedance.sdk.component.adexpress.xt.r;
import com.bytedance.sdk.component.adexpress.xt.ws;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.core.component.reward.swiper.FullSwiperItemView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.FullRewardExpressBackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.az;
import com.bytedance.sdk.openadsdk.core.nativeexpress.qv;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.tj.e;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.z;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.j.j;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public class FullRewardExpressView extends NativeExpressView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.ugeno.oq.j f8134a;
    private j.InterfaceC0368j ch;
    com.bytedance.sdk.openadsdk.core.video.xt.j cw;
    private HashSet<String> f;
    qv j;
    private r r;
    private FullSwiperItemView.j s;
    private ImageView tj;
    private ws up;
    private j v;
    private View x;
    FullRewardExpressBackupView xt;

    public interface j {
        void j(int i);
    }

    public FullRewardExpressView(Context context, n nVar, com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str, boolean z) {
        super(context, nVar, xtVar, str, z);
        this.f = new HashSet<>();
    }

    private void az() {
        setBackupListener(new cw() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.view.FullRewardExpressView.1
            @Override // com.bytedance.sdk.component.adexpress.xt.cw
            public boolean j(ViewGroup viewGroup, int i) {
                try {
                    ((NativeExpressView) viewGroup).mi();
                    FullRewardExpressView.this.xt = new FullRewardExpressBackupView(viewGroup.getContext());
                    FullRewardExpressView fullRewardExpressView = FullRewardExpressView.this;
                    fullRewardExpressView.xt.j(((NativeExpressView) fullRewardExpressView).g, (NativeExpressView) viewGroup);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
    }

    private void v() {
        com.bytedance.sdk.openadsdk.core.video.xt.j jVar;
        if ((this.r instanceof com.bytedance.sdk.component.adexpress.dynamic.j.j) && (jVar = this.cw) != null) {
            if (jVar.sm()) {
                this.cw.m();
                xt(true);
            } else {
                this.cw.tl();
                xt(false);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void ae() {
        super.ae();
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.ae();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void g() {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.g();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public long getActualPlayDuration() {
        qv qvVar = this.j;
        if (qvVar != null) {
            return qvVar.getActualPlayDuration();
        }
        return 0L;
    }

    public ws getRenderResult() {
        return this.up;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    public com.bykv.vk.openvk.component.video.api.r.cw getVideoController() {
        return this.cw;
    }

    public FrameLayout getVideoFrameLayout() {
        return tj() ? this.xt.getVideoContainer() : this.jy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    public void jy() {
        super.jy();
        this.f.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        cw(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void oq() {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.oq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void qv() {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.qv();
        }
    }

    public void setEasyPlayableContainer(View view) {
        this.x = view;
    }

    public void setExpressVideoListenerProxy(qv qvVar) {
        this.j = qvVar;
    }

    public void setInteractListener(FullSwiperItemView.j jVar) {
        this.s = jVar;
    }

    public void setOnVideoSizeChangeListener(j jVar) {
        this.v = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void setPauseFromExpressView(boolean z) {
    }

    public void setVideoController(com.bykv.vk.openvk.component.video.api.r.cw cwVar) {
        if (cwVar instanceof com.bytedance.sdk.openadsdk.core.video.xt.j) {
            com.bytedance.sdk.openadsdk.core.video.xt.j jVar = (com.bytedance.sdk.openadsdk.core.video.xt.j) cwVar;
            this.cw = jVar;
            jVar.r(50);
            this.cw.j(this.ch);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void tl() {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.tl();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void vl() {
        this.az = true;
        this.jy = new FrameLayout(this.m);
        super.vl();
        az();
        if (getJsObject() != null) {
            getJsObject().vl(this.mi);
        }
    }

    public boolean ws() {
        ws wsVar = this.up;
        if (wsVar == null) {
            return true;
        }
        return wsVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.cw ? ((com.bytedance.sdk.openadsdk.core.ugeno.express.cw) wsVar).av() != null : (wsVar.tl() == 0.0d || this.up.g() == 0.0d) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public int cw() {
        qv qvVar = this.j;
        if (qvVar != null) {
            return qvVar.cw();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void m() {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.m();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void r() {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.r();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void up() {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.up();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void xt(r<? extends View> rVar, ws wsVar) {
        boolean z;
        FrameLayout frameLayoutI;
        View view;
        this.r = rVar;
        if (rVar instanceof az) {
            az azVar = (az) rVar;
            if (azVar.D_() != null) {
                azVar.D_().j((qv) this);
            }
        }
        if (rVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.j) {
            ((com.bytedance.sdk.openadsdk.core.ugeno.express.j) rVar).j(this);
        }
        if (wsVar != null && wsVar.cw()) {
            this.up = wsVar;
            if (wsVar.xt() == 2) {
                View viewJ = wsVar.j();
                if (viewJ instanceof ViewGroup) {
                    ((ViewGroup) viewJ).addView(getVideoContainer());
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    j((ViewGroup) this.jy, true);
                }
                if (wsVar.xt() == 10 && (wsVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.cw)) {
                    this.f8134a = ((com.bytedance.sdk.openadsdk.core.ugeno.express.cw) wsVar).w();
                }
                if (wsVar.xt() == 10 && (wsVar instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.cw) && (frameLayoutI = ((com.bytedance.sdk.openadsdk.core.ugeno.express.cw) wsVar).i()) != null && (view = this.x) != null) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(this.x);
                    }
                    frameLayoutI.addView(this.x);
                }
            }
        }
        super.xt(rVar, wsVar);
        r(getVisibility());
    }

    public void j(final ViewGroup viewGroup, final boolean z) {
        if (this.up == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            xt(viewGroup, z);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.view.FullRewardExpressView.2
                @Override // java.lang.Runnable
                public void run() {
                    FullRewardExpressView.this.xt(viewGroup, z);
                }
            });
        }
    }

    private void cw(boolean z) {
        com.bytedance.sdk.openadsdk.core.video.xt.j jVar;
        if ((this.r instanceof com.bytedance.sdk.component.adexpress.dynamic.j.j) && z) {
            ImageView imageView = this.tj;
            if (imageView != null && imageView.getVisibility() == 0 && (jVar = this.cw) != null) {
                jVar.m();
            } else {
                j(this.mi);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(boolean z) {
        super.j(z);
        this.mi = z;
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.j(z);
        }
        r rVar = this.r;
        if (rVar == null || !(rVar instanceof com.bytedance.sdk.component.adexpress.dynamic.j.j)) {
            return;
        }
        ((com.bytedance.sdk.component.adexpress.dynamic.j.j) rVar).j(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(int i) {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.j(i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public long j() {
        qv qvVar = this.j;
        if (qvVar != null) {
            return qvVar.j();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(float f, float f2, float f3, float f4, int i) {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.j(f, f2, f3, f4, i);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(final int i, final String str) {
        this.ch = new j.InterfaceC0368j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.view.FullRewardExpressView.3
            @Override // com.bytedance.sdk.openadsdk.core.video.j.j.InterfaceC0368j
            public void j(long j2, long j3) {
                qv qvVar;
                int iAbs = (int) Math.abs(((long) i) - j2);
                if (FullRewardExpressView.this.cw.rn() && (qvVar = FullRewardExpressView.this.j) != null) {
                    iAbs = (int) Math.abs(((long) i) - qvVar.getActualPlayDuration());
                }
                FullRewardExpressView fullRewardExpressView = FullRewardExpressView.this;
                int i2 = fullRewardExpressView.cw instanceof com.bytedance.sdk.openadsdk.core.component.reward.draw.r ? 200 : 50;
                int i3 = i;
                if (i3 < 0 || iAbs > i2 || i3 > j3 || iAbs >= i2 || fullRewardExpressView.f.contains(str)) {
                    return;
                }
                if (i > j2) {
                    FullRewardExpressView.this.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.view.FullRewardExpressView.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            FullRewardExpressView.this.cw.m();
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            FullRewardExpressView.this.xt(i, str);
                            if (e.i(((NativeExpressView) FullRewardExpressView.this).g) || z.j(((NativeExpressView) FullRewardExpressView.this).g)) {
                                FullRewardExpressView.this.j.j(2);
                            }
                            qv qvVar2 = FullRewardExpressView.this.j;
                            if (qvVar2 != null) {
                                qvVar2.setPauseFromExpressView(true);
                            }
                        }
                    }, iAbs);
                } else {
                    FullRewardExpressView.this.cw.m();
                    FullRewardExpressView.this.xt(i, str);
                    if (e.i(((NativeExpressView) FullRewardExpressView.this).g) || z.j(((NativeExpressView) FullRewardExpressView.this).g)) {
                        FullRewardExpressView.this.j.j(2);
                    }
                    qv qvVar2 = FullRewardExpressView.this.j;
                    if (qvVar2 != null) {
                        qvVar2.setPauseFromExpressView(true);
                    }
                }
                FullRewardExpressView.this.f.add(str);
            }
        };
        com.bytedance.sdk.openadsdk.core.video.xt.j jVar = this.cw;
        if (jVar != null) {
            jVar.r(50);
            this.cw.j(this.ch);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void j(float f) {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.j(f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.xt.tl
    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar) {
        FullSwiperItemView.j jVar = this.s;
        if (jVar != null) {
            jVar.j();
        }
        if (i != -1 && cwVar != null && i == 3) {
            oq();
            return;
        }
        if (i == 5) {
            j(!this.mi);
        } else if (i == 4) {
            v();
        } else {
            super.j(view, i, cwVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void xt(ViewGroup viewGroup, boolean z) {
        ws wsVar = this.up;
        if (wsVar == null) {
            return;
        }
        double dM = wsVar.m();
        double dAe = this.up.ae();
        double dTl = this.up.tl();
        double dG = this.up.g();
        int iCw = ed.cw(this.m, (float) dM);
        int iCw2 = ed.cw(this.m, (float) dAe);
        int iCw3 = ed.cw(this.m, (float) dTl);
        int iCw4 = ed.cw(this.m, (float) dG);
        float fCw = this.up.vl() > 0.0f ? ed.cw(this.m, this.up.vl()) : 0.0f;
        float fCw2 = this.up.jy() > 0.0f ? ed.cw(this.m, this.up.jy()) : 0.0f;
        float fCw3 = this.up.ws() > 0.0f ? ed.cw(this.m, this.up.ws()) : 0.0f;
        float fCw4 = this.up.az() > 0.0f ? ed.cw(this.m, this.up.az()) : 0.0f;
        if (fCw2 < fCw) {
            fCw = fCw2;
        }
        if (fCw3 >= fCw) {
            fCw3 = fCw;
        }
        if (fCw4 >= fCw3) {
            fCw4 = fCw3;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(iCw3, iCw4);
        }
        layoutParams.width = iCw3;
        layoutParams.height = iCw4;
        layoutParams.topMargin = iCw2;
        layoutParams.leftMargin = iCw;
        viewGroup.setLayoutParams(layoutParams);
        ed.xt(viewGroup, fCw4);
        if (z) {
            viewGroup.removeAllViews();
            ViewGroup viewGroup2 = (ViewGroup) viewGroup.getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewGroup);
            }
            if (this.r.cw() == 7 || this.r.cw() == 10) {
                ws wsVar2 = this.up;
                if (wsVar2 instanceof com.bytedance.sdk.openadsdk.core.ugeno.express.cw) {
                    FrameLayout frameLayoutAv = ((com.bytedance.sdk.openadsdk.core.ugeno.express.cw) wsVar2).av();
                    if (frameLayoutAv != null) {
                        frameLayoutAv.addView(viewGroup, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else {
                    this.kt.addView(viewGroup);
                }
            }
            j jVar = this.v;
            if (jVar == null || iCw4 == 0) {
                return;
            }
            jVar.j(iCw4);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.xt.tl
    public void j(View view, int i, com.bytedance.sdk.component.adexpress.cw cwVar, int i2) {
        FullSwiperItemView.j jVar = this.s;
        if (jVar != null) {
            jVar.j();
        }
        if (i != -1 && cwVar != null && i == 3) {
            oq();
        } else {
            super.j(view, i, cwVar, i2);
        }
    }

    public void j(int i, int i2, int i3, int i4) {
        com.bytedance.sdk.openadsdk.core.ugeno.oq.j jVar = this.f8134a;
        if (jVar != null) {
            jVar.j(i, i2, i3, i4);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public int xt() {
        qv qvVar = this.j;
        if (qvVar != null) {
            return qvVar.xt();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.qv
    public void xt(int i) {
        qv qvVar = this.j;
        if (qvVar != null) {
            qvVar.xt(i);
        }
    }

    protected void xt(boolean z) {
        if (this.tj == null) {
            this.tj = new ImageView(getContext());
            if (oq.i().rh() != null) {
                this.tj.setImageBitmap(oq.i().rh());
            } else {
                kt.j(v.getContext(), "tt_new_play_video", this.tj);
            }
            this.tj.setScaleType(ImageView.ScaleType.FIT_XY);
            int iCw = ed.cw(getContext(), 50.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iCw, iCw);
            layoutParams.gravity = 17;
            this.jy.addView(this.tj, layoutParams);
        }
        if (z) {
            this.tj.setVisibility(0);
        } else {
            this.tj.setVisibility(8);
        }
    }
}
