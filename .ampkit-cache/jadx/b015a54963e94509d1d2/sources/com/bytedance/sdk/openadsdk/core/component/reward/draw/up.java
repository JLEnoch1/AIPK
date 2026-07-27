package com.bytedance.sdk.openadsdk.core.component.reward.draw;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.widget.recycler.RecyclerView;
import com.bytedance.sdk.openadsdk.core.component.reward.r.cw;
import com.bytedance.sdk.openadsdk.core.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.qv;
import com.bytedance.sdk.openadsdk.core.rn.a;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.h;
import com.bytedance.sdk.openadsdk.core.tj.z;
import com.bytedance.sdk.openadsdk.core.video.xt.j;
import com.bytedance.sdk.openadsdk.widget.TTProgressBar;
import com.bytedance.sdk.openadsdk.widget.TTRatingBar;
import com.bytedance.sdk.openadsdk.widget.TTRoundRectImageView;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class up extends RecyclerView.v implements l.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final AtomicBoolean f8124a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8125c;
    public r ch;
    private final AnimatorSet ed;
    public FrameLayout f;
    private int gq;
    private com.bytedance.sdk.openadsdk.core.component.reward.draw.xt h;
    public FullRewardExpressView i;
    public FrameLayout kt;
    private boolean l;
    private boolean la;
    public FrameLayout mi;
    private boolean p;
    private cw.j rn;
    protected final AtomicBoolean s;
    public FrameLayout tj;
    private LinearLayout uf;
    public FrameLayout v;
    public ViewGroup w;
    private final l wq;
    public TTProgressBar x;

    private static class j implements Interpolator {
        private j() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.38f ? f * 2.631579f : (f * (-1.6129032f)) + 1.6129032f;
        }
    }

    public up(View view) {
        super(view);
        this.wq = new l(Looper.getMainLooper(), this);
        this.ed = new AnimatorSet();
        this.s = new AtomicBoolean(false);
        this.f8124a = new AtomicBoolean(false);
        this.f8125c = Integer.MAX_VALUE;
        this.w = (ViewGroup) view.findViewById(2114387898);
        this.mi = (FrameLayout) view.findViewById(2114387784);
        this.kt = (FrameLayout) view.findViewById(2114387818);
        this.tj = (FrameLayout) view.findViewById(2114387676);
        this.f = (FrameLayout) view.findViewById(2114387827);
        this.v = (FrameLayout) view.findViewById(2114387685);
        this.x = (TTProgressBar) view.findViewById(2114387773);
        j(view.getContext());
    }

    private void gx() {
        FullRewardExpressView fullRewardExpressView = this.i;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.jy();
        }
        this.f8125c = Integer.MAX_VALUE;
        this.p = false;
        this.l = false;
        this.la = false;
        this.kt.removeAllViews();
        this.tj.removeAllViews();
        this.f.removeAllViews();
        this.v.removeAllViews();
        this.s.set(false);
        this.f8124a.set(false);
        this.mi.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r rVar = this.ch;
        if (rVar != null) {
            rVar.oq();
        }
    }

    public void a() {
        if (this.ed.isStarted() && this.ed.isRunning()) {
            this.ed.pause();
        }
    }

    public boolean c() {
        return this.f8124a.get();
    }

    public boolean ed() {
        r rVar = this.ch;
        if (rVar == null) {
            return false;
        }
        return rVar.ch();
    }

    public void gq() {
        r rVar = this.ch;
        if (rVar != null) {
            rVar.m();
        }
    }

    public void h() {
        if (this.ch != null && this.l && this.p) {
            this.h.oq();
            this.i.av();
            if (this.la && this.ch.x()) {
                cw(this.h.m());
                rn();
            } else {
                this.la = true;
                this.wq.sendEmptyMessageDelayed(101, PushUIConfig.dismissTime);
                this.h.j(this.i);
                this.ch.j(this.h.qv());
            }
        }
    }

    public void l() {
        if (this.ed.isStarted() && this.ed.isPaused()) {
            this.ed.resume();
        }
    }

    public long la() {
        com.bytedance.sdk.openadsdk.core.component.reward.draw.xt xtVar = this.h;
        if (xtVar == null) {
            return -1L;
        }
        return xtVar.vl();
    }

    public void p() {
        if (this.ed.isStarted() && this.ed.isRunning()) {
            this.ed.cancel();
        }
    }

    public void rn() {
        r rVar = this.ch;
        if (rVar != null) {
            rVar.tl();
        }
    }

    public com.bykv.vk.openvk.component.video.api.r.cw uf() {
        return this.ch;
    }

    public void wq() {
        FullRewardExpressView fullRewardExpressView = this.i;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.jy();
        }
        r rVar = this.ch;
        if (rVar != null) {
            rVar.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(boolean z) {
        if (this.l) {
            if (this.f8125c > ed.up(this.j.getContext()) * 0.7f) {
                ed.j((View) this.uf, 0);
                this.ed.start();
            }
            if (!z || this.s.get()) {
                return;
            }
            ed.j(this.w.getContext(), "视频加载错误，请上滑浏览其他内容", 0);
            this.s.set(true);
        }
    }

    public void cw(boolean z) {
        r rVar = this.ch;
        if (rVar != null) {
            rVar.xt(z);
        }
    }

    public void j(final com.bytedance.sdk.openadsdk.core.component.reward.draw.xt xtVar, float f, float f2) {
        this.h = xtVar;
        gx();
        this.x.setVisibility(0);
        FullRewardExpressView fullRewardExpressView = new FullRewardExpressView(this.w.getContext(), xtVar.j(), a.j(7, String.valueOf(uf.g(xtVar.j())), f, f2), xtVar.xt(), false);
        this.i = fullRewardExpressView;
        fullRewardExpressView.setExpressInteractionListener(new com.bytedance.sdk.openadsdk.core.nativeexpress.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.draw.up.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.j
            public void j(View view, float f3, float f4) {
                if (up.this.i.tj()) {
                    up.this.f.setVisibility(8);
                    up upVar = up.this;
                    upVar.v.addView(upVar.j(view.getContext(), xtVar));
                    up.this.v.setVisibility(0);
                } else {
                    up upVar2 = up.this;
                    upVar2.i.j((ViewGroup) upVar2.mi, false);
                }
                up upVar3 = up.this;
                upVar3.gq = upVar3.i.getDynamicShowType();
                up.this.p = true;
                up.this.h();
                up.this.x.setVisibility(8);
            }
        });
        this.i.setExpressVideoListenerProxy(new qv() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.draw.up.2
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void ae() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public int cw() {
                r rVar = up.this.ch;
                if (rVar == null) {
                    return 0;
                }
                return (int) (rVar.qv() / 1000);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void g() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public long getActualPlayDuration() {
                return 0L;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(float f3) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(int i) {
                up upVar = up.this;
                r rVar = upVar.ch;
                if (rVar == null) {
                    return;
                }
                if (i == 2) {
                    rVar.ae(true);
                    if (up.this.l) {
                        up.this.gq();
                        return;
                    }
                    return;
                }
                if (i != 3) {
                    return;
                }
                upVar.f8124a.set(false);
                up.this.ch.ae(false);
                if (up.this.l) {
                    up.this.rn.xt();
                    up.this.rn();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(int i, String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(boolean z) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void m() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void oq() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void qv() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void r() {
                up.this.f8124a.set(true);
                if (up.this.l) {
                    up.this.rn.j();
                    up.this.h.xt(false);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void setPauseFromExpressView(boolean z) {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void tl() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void up() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public int xt() {
                if (up.this.s.get()) {
                    return 4;
                }
                up upVar = up.this;
                if (upVar.ch == null || !upVar.la) {
                    return 2;
                }
                if (up.this.ch.ya()) {
                    return 5;
                }
                if (up.this.ch.f()) {
                    return 1;
                }
                if (up.this.ch.sm()) {
                    return 2;
                }
                up.this.ch.x();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void xt(int i) {
                up.this.rn.j(i);
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public long j() {
                return up.this.ch.qv();
            }

            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.qv
            public void j(float f3, float f4, float f5, float f6, int i) {
                up.this.j(f3, f4, f5, f6, i);
            }
        });
        this.i.setOnVideoSizeChangeListener(new FullRewardExpressView.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.draw.up.3
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.view.FullRewardExpressView.j
            public void j(int i) {
                up.this.f8125c = i;
            }
        });
        this.f.addView(this.i);
        r rVar = new r(this.w.getContext(), this.kt, xtVar.j());
        this.ch = rVar;
        this.i.setVideoController(rVar);
        xtVar.j(this.kt, this.tj, this.i);
        this.ch.j(new xt(xtVar.up(), z.cw(this.h.j()), new xt.j() { // from class: com.bytedance.sdk.openadsdk.core.component.reward.draw.up.4
            @Override // com.bytedance.sdk.openadsdk.core.component.reward.draw.up.xt.j
            public void j(boolean z) {
                up.this.r(z);
            }

            @Override // com.bytedance.sdk.openadsdk.core.component.reward.draw.up.xt.j
            public void j() {
                up.this.rn.r();
            }
        }, this.wq));
        this.ch.xt(this.h.vl());
        this.i.i();
        this.i.w();
    }

    public void xt(boolean z) {
        if (this.l == z) {
            return;
        }
        this.l = z;
        if (z) {
            h();
            return;
        }
        gq();
        ed.j((View) this.uf, 8);
        this.ed.cancel();
    }

    private static class xt implements j.InterfaceC0371j {
        private boolean cw = false;
        private final j.InterfaceC0371j j;
        private final int r;
        private final l up;
        private final j xt;

        interface j {
            void j();

            void j(boolean z);
        }

        xt(j.InterfaceC0371j interfaceC0371j, int i, j jVar, l lVar) {
            this.j = interfaceC0371j;
            this.xt = jVar;
            this.r = i;
            this.up = lVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
        public void cw() {
            j.InterfaceC0371j interfaceC0371j = this.j;
            if (interfaceC0371j != null) {
                interfaceC0371j.cw();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
        public void j() {
            this.cw = false;
            j.InterfaceC0371j interfaceC0371j = this.j;
            if (interfaceC0371j != null) {
                interfaceC0371j.j();
            }
            j jVar = this.xt;
            if (jVar != null) {
                jVar.j();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
        public void xt() {
            j(true);
            j.InterfaceC0371j interfaceC0371j = this.j;
            if (interfaceC0371j != null) {
                interfaceC0371j.xt();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
        public void j(int i, String str) {
            j(true);
            this.cw = false;
            j.InterfaceC0371j interfaceC0371j = this.j;
            if (interfaceC0371j != null) {
                interfaceC0371j.j(i, str);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.video.xt.j.InterfaceC0371j
        public void j(long j2, long j3) {
            this.up.removeMessages(101);
            if (j3 > 20000 && j2 > Math.min(((long) this.r) * 1000, j3) * 0.75f) {
                j(false);
                this.cw = true;
            }
            j.InterfaceC0371j interfaceC0371j = this.j;
            if (interfaceC0371j != null) {
                interfaceC0371j.j(j2, j3);
            }
        }

        private void j(boolean z) {
            j jVar;
            if (this.cw || (jVar = this.xt) == null) {
                return;
            }
            jVar.j(z);
        }
    }

    public View j(Context context, com.bytedance.sdk.openadsdk.core.component.reward.draw.xt xtVar) {
        String strSf;
        String strValueOf;
        View viewJy = com.bytedance.sdk.openadsdk.res.up.jy(context);
        RelativeLayout relativeLayout = (RelativeLayout) viewJy.findViewById(2114387655);
        TTRoundRectImageView tTRoundRectImageView = (TTRoundRectImageView) viewJy.findViewById(2114387799);
        TextView textView = (TextView) viewJy.findViewById(2114387881);
        TextView textView2 = (TextView) viewJy.findViewById(2114387636);
        TextView textView3 = (TextView) viewJy.findViewById(2114387836);
        TTRatingBar tTRatingBar = (TTRatingBar) viewJy.findViewById(2114387615);
        if (tTRatingBar != null) {
            tTRatingBar.setStarEmptyNum(1);
            tTRatingBar.setStarFillNum(4);
            tTRatingBar.setStarImageWidth(ed.cw(context, 15.0f));
            tTRatingBar.setStarImageHeight(ed.cw(context, 14.0f));
            tTRatingBar.setStarImagePadding(ed.cw(context, 4.0f));
            tTRatingBar.j();
        }
        if (tTRoundRectImageView != null) {
            h hVarIg = xtVar.j().ig();
            if (hVarIg != null && !TextUtils.isEmpty(hVarIg.j())) {
                com.bytedance.sdk.openadsdk.g.xt.j(hVarIg).j(tTRoundRectImageView);
            } else {
                kt.j(context, "tt_ad_logo_small", (ImageView) tTRoundRectImageView);
            }
        }
        if (textView != null) {
            if (xtVar.j().by() != null && !TextUtils.isEmpty(xtVar.j().by().cw())) {
                textView.setText(xtVar.j().by().cw());
            } else {
                textView.setText(xtVar.j().hw());
            }
        }
        if (textView2 != null) {
            int iM = xtVar.j().by() != null ? xtVar.j().by().m() : 6870;
            String strJ = kt.j(context, "tt_comment_num");
            if (iM > 10000) {
                strValueOf = (iM / 10000) + "万";
            } else {
                strValueOf = String.valueOf(iM);
            }
            textView2.setText(String.format(strJ, strValueOf));
        }
        if (textView3 != null) {
            if (TextUtils.isEmpty(xtVar.j().sf())) {
                strSf = xtVar.j().jl() != 4 ? "查看详情" : "立即下载";
            } else {
                strSf = xtVar.j().sf();
            }
            textView3.setText(strSf);
        }
        ed.j((View) relativeLayout, (View.OnClickListener) xtVar.cw(), "reward_draw_listener");
        return viewJy;
    }

    private void j(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        this.uf = linearLayout;
        linearLayout.setClipChildren(false);
        this.uf.setGravity(1);
        this.uf.setOrientation(1);
        ImageView imageView = new ImageView(context);
        kt.j(context, "tt_ic_back_light", imageView);
        this.uf.addView(imageView, -1, -2);
        ImageView imageView2 = new ImageView(context);
        kt.j(context, "tt_ic_back_light", imageView2);
        imageView2.setAlpha(0.7f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = ed.cw(context, -8.0f);
        this.uf.addView(imageView2, layoutParams);
        TextView textView = new TextView(context);
        textView.setGravity(1);
        textView.setTextColor(-1);
        textView.setText("上滑浏览更多内容");
        this.uf.addView(textView);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        layoutParams2.bottomMargin = ed.cw(context, 156.0f);
        this.w.addView(this.uf, layoutParams2);
        this.w.setClipChildren(false);
        this.uf.setVisibility(8);
        j(imageView, imageView2);
    }

    private void j(View view, View view2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new j());
        objectAnimatorOfFloat.setDuration(1300L);
        objectAnimatorOfFloat.setStartDelay(700L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, ed.cw(this.w.getContext(), -5.0f));
        objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.2f, 0.0f, -0.3f, 1.0f));
        objectAnimatorOfFloat2.setDuration(1300L);
        objectAnimatorOfFloat2.setStartDelay(700L);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new j());
        objectAnimatorOfFloat3.setDuration(1300L);
        objectAnimatorOfFloat3.setStartDelay(500L);
        objectAnimatorOfFloat3.setRepeatCount(-1);
        objectAnimatorOfFloat3.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "translationY", ed.cw(this.w.getContext(), -6.0f));
        objectAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.2f, 0.0f, -0.3f, 1.0f));
        objectAnimatorOfFloat4.setDuration(1300L);
        objectAnimatorOfFloat4.setStartDelay(500L);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        objectAnimatorOfFloat4.setRepeatMode(1);
        this.ed.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat2, objectAnimatorOfFloat4);
    }

    public void j(View view) {
        com.bytedance.sdk.openadsdk.core.component.reward.draw.xt xtVar = this.h;
        if (xtVar == null || xtVar.cw() == null) {
            return;
        }
        this.h.cw().onClick(view);
    }

    public void j(float f, float f2, float f3, float f4, int i) {
        FullRewardExpressView fullRewardExpressView = this.i;
        if (fullRewardExpressView == null || fullRewardExpressView.getVideoFrameLayout() == null) {
            return;
        }
        int measuredWidth = this.i.getVideoFrameLayout().getMeasuredWidth();
        int measuredHeight = this.i.getVideoFrameLayout().getMeasuredHeight();
        if (this.ch.q()) {
            this.i.getVideoFrameLayout().animate().translationY(-(measuredHeight * (1.0f - f2))).setDuration(i).start();
        } else {
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f, 1.0f, f2, measuredWidth * f3, measuredHeight * f4);
            scaleAnimation.setFillAfter(true);
            scaleAnimation.setDuration(i);
            this.i.getVideoFrameLayout().startAnimation(scaleAnimation);
        }
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what != 101) {
            return;
        }
        r(true);
        com.bytedance.sdk.openadsdk.core.component.reward.draw.xt xtVar = this.h;
        if (xtVar != null) {
            xtVar.tl();
        }
    }

    public void j(cw.j jVar) {
        r rVar;
        this.rn = jVar;
        if (jVar == null || (rVar = this.ch) == null) {
            return;
        }
        rVar.xt(jVar.cw());
    }
}
