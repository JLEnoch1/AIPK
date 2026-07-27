package com.bytedance.sdk.openadsdk.core.component.splash;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.rn.ed;

/* JADX INFO: loaded from: classes3.dex */
public class SplashClickBarArrow extends FrameLayout {
    private ImageView ae;
    private ImageView cw;
    private RelativeLayout g;
    private ImageView j;
    private FrameLayout m;
    private boolean oq;
    private int qv;
    private ImageView r;
    private SplashDiffuseView tl;
    private ImageView up;
    private AnimatorSet vl;
    private RelativeLayout xt;

    private static class j implements Interpolator {
        private j() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.38f ? f * 2.631579f : (f * (-1.6129032f)) + 1.6129032f;
        }
    }

    public SplashClickBarArrow(Context context) {
        super(context);
        this.oq = true;
        this.vl = new AnimatorSet();
        xt(context);
    }

    public Animator getAnimator() {
        return this.vl;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            AnimatorSet animatorSet = this.vl;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        } catch (Exception e) {
            vl.cw(e.getMessage());
        }
    }

    private void cw() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.ae, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.SplashClickBarArrow.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (SplashClickBarArrow.this.oq) {
                    SplashClickBarArrow.this.tl.j();
                }
                SplashClickBarArrow.this.oq = !r2.oq;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(SplashClickBarArrow.this.ae, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                SplashClickBarArrow.this.ae.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.ae, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.vl.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.vl.setStartDelay(1000L);
    }

    private void xt(Context context) {
        View viewJ = j(getContext());
        if (viewJ == null) {
            return;
        }
        addView(viewJ);
        SplashDiffuseView splashDiffuseView = new SplashDiffuseView(getContext());
        this.tl = splashDiffuseView;
        this.m.addView(splashDiffuseView, 0);
        ViewGroup.LayoutParams layoutParams = this.tl.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        this.tl.setVisibility(4);
    }

    public void j(int i) {
        this.qv = i;
        j();
    }

    private View j(Context context) {
        Resources resources = context.getResources();
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setClipChildren(false);
        frameLayout.setLayoutParams(layoutParams);
        this.j = new ImageView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        this.j.setId(2114387598);
        layoutParams2.gravity = 16;
        j(context, "tt_splash_click_bar_go", this.j, true);
        this.j.setLayoutParams(layoutParams2);
        frameLayout.addView(this.j);
        ed.j((View) this.j, 8);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.xt = relativeLayout;
        relativeLayout.setId(2114387597);
        new FrameLayout.LayoutParams(-2, -2).gravity = 16;
        this.xt.setPadding(ed.cw(context, 4.0f), 0, 0, 0);
        frameLayout.addView(this.xt);
        ed.j((View) this.xt, 8);
        ImageView imageView = new ImageView(context);
        this.cw = imageView;
        imageView.setId(2114387596);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        this.cw.setAlpha(0.0f);
        j(context, "tt_splash_arrow", this.cw, false);
        this.cw.setLayoutParams(layoutParams3);
        this.xt.addView(this.cw);
        ImageView imageView2 = new ImageView(context);
        this.r = imageView2;
        imageView2.setId(2114387595);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        this.r.setAlpha(0.0f);
        j(context, "tt_splash_arrow", this.r, true);
        this.r.setLayoutParams(layoutParams4);
        this.xt.addView(this.r);
        ImageView imageView3 = new ImageView(context);
        this.up = imageView3;
        imageView3.setId(2114387594);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        this.up.setAlpha(0.0f);
        j(context, "tt_splash_arrow", this.up, true);
        this.up.setLayoutParams(layoutParams5);
        this.xt.addView(this.up);
        View view = new View(context);
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics())));
        this.xt.addView(view);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.m = frameLayout2;
        frameLayout2.setId(2114387593);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        this.m.setClipChildren(false);
        this.m.setLayoutParams(layoutParams6);
        frameLayout.addView(this.m);
        ed.j((View) this.m, 8);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        this.g = relativeLayout2;
        relativeLayout2.setId(2114387592);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -1);
        this.g.setClipChildren(false);
        this.g.setLayoutParams(layoutParams7);
        this.m.addView(this.g);
        ImageView imageView4 = new ImageView(context);
        this.ae = imageView4;
        imageView4.setId(2114387591);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 50.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 50.0f, resources.getDisplayMetrics()));
        j(context, "tt_splash_hand", this.ae, false);
        this.ae.setLayoutParams(layoutParams8);
        this.g.addView(this.ae);
        ed.j((View) this.ae, 4);
        return frameLayout;
    }

    private void xt() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.cw, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new j());
        objectAnimatorOfFloat.setDuration(1300L);
        objectAnimatorOfFloat.setStartDelay(700L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.cw, "translationX", 0.0f, ed.cw(getContext(), 20.0f));
        objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        objectAnimatorOfFloat2.setDuration(1300L);
        objectAnimatorOfFloat2.setStartDelay(700L);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.r, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new j());
        objectAnimatorOfFloat3.setDuration(1300L);
        objectAnimatorOfFloat3.setStartDelay(500L);
        objectAnimatorOfFloat3.setRepeatCount(-1);
        objectAnimatorOfFloat3.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.r, "translationX", ed.cw(getContext(), 23.0f));
        objectAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        objectAnimatorOfFloat4.setDuration(1300L);
        objectAnimatorOfFloat4.setStartDelay(500L);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        objectAnimatorOfFloat4.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.up, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat5.setInterpolator(new j());
        objectAnimatorOfFloat5.setDuration(1300L);
        objectAnimatorOfFloat5.setStartDelay(200L);
        objectAnimatorOfFloat5.setRepeatCount(-1);
        objectAnimatorOfFloat5.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.up, "translationX", ed.cw(getContext(), 25.0f));
        objectAnimatorOfFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        objectAnimatorOfFloat6.setDuration(1300L);
        objectAnimatorOfFloat6.setStartDelay(200L);
        objectAnimatorOfFloat6.setRepeatCount(-1);
        objectAnimatorOfFloat6.setRepeatMode(1);
        this.vl.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat5, objectAnimatorOfFloat2, objectAnimatorOfFloat4, objectAnimatorOfFloat6);
    }

    private void j() {
        this.j.setVisibility(8);
        this.xt.setVisibility(8);
        int i = this.qv;
        if (i == 1) {
            this.xt.setVisibility(0);
            xt();
            return;
        }
        if (i == 2) {
            this.m.setVisibility(0);
            post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.SplashClickBarArrow.1
                @Override // java.lang.Runnable
                public void run() {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) SplashClickBarArrow.this.g.getLayoutParams();
                    layoutParams.topMargin = (int) ((SplashClickBarArrow.this.tl.getMeasuredHeight() / 2.0f) - ed.cw(SplashClickBarArrow.this.getContext(), 5.0f));
                    layoutParams.leftMargin = (int) ((SplashClickBarArrow.this.tl.getMeasuredWidth() / 2.0f) - ed.cw(SplashClickBarArrow.this.getContext(), 5.0f));
                    layoutParams.bottomMargin = (int) (((-SplashClickBarArrow.this.tl.getMeasuredHeight()) / 2.0f) + ed.cw(SplashClickBarArrow.this.getContext(), 5.0f));
                    layoutParams.rightMargin = (int) (((-SplashClickBarArrow.this.tl.getMeasuredWidth()) / 2.0f) + ed.cw(SplashClickBarArrow.this.getContext(), 5.0f));
                    SplashClickBarArrow.this.g.setLayoutParams(layoutParams);
                }
            });
            cw();
        } else {
            if (i == 3 || i == 4 || i == 5 || i == 7) {
                return;
            }
            this.j.setVisibility(0);
        }
    }

    private void j(final Context context, final String str, final ImageView imageView, final boolean z) {
        com.bytedance.sdk.component.utils.tl.cw().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.SplashClickBarArrow.3
            @Override // java.lang.Runnable
            public void run() {
                final Drawable drawableCw = kt.cw(context, str);
                com.bytedance.sdk.component.utils.tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.SplashClickBarArrow.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Drawable drawable;
                        try {
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            ImageView imageView2 = imageView;
                            if (imageView2 == null || (drawable = drawableCw) == null) {
                                return;
                            }
                            if (z) {
                                imageView2.setBackground(drawable);
                            } else {
                                imageView2.setImageDrawable(drawable);
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        });
    }
}
