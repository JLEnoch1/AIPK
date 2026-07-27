package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.r.tl;
import com.bytedance.sdk.component.utils.kt;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: loaded from: classes2.dex */
public class PressInteractView extends FrameLayout {
    private SplashDiffuseView cw;
    private Context j;
    private TextView m;
    private AnimatorSet r;
    private boolean up;
    private ImageView xt;

    public PressInteractView(Context context) {
        super(context);
        this.up = true;
        this.j = context;
        this.r = new AnimatorSet();
        cw();
        r();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.PressInteractView.1
            @Override // java.lang.Runnable
            public void run() {
                int iJ = (int) tl.j(PressInteractView.this.j, 50.0f);
                int iJ2 = (int) tl.j(PressInteractView.this.j, 50.0f);
                if (PressInteractView.this.cw.getMeasuredHeight() > 0) {
                    iJ = PressInteractView.this.cw.getMeasuredHeight();
                }
                if (PressInteractView.this.cw.getMeasuredWidth() > 0) {
                    iJ2 = PressInteractView.this.cw.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) PressInteractView.this.xt.getLayoutParams();
                layoutParams.topMargin = ((int) ((iJ / 2.0f) - tl.j(PressInteractView.this.getContext(), 5.0f))) + ((int) tl.j(PressInteractView.this.j, 40.0f));
                layoutParams.leftMargin = ((int) ((iJ2 / 2.0f) - tl.j(PressInteractView.this.getContext(), 5.0f))) + ((int) tl.j(PressInteractView.this.j, 20.0f));
                layoutParams.bottomMargin = (int) (((-iJ) / 2.0f) + tl.j(PressInteractView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-iJ2) / 2.0f) + tl.j(PressInteractView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                PressInteractView.this.xt.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.m.setVisibility(0);
        this.m.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.m.setTextColor(i);
    }

    private void cw() {
        this.cw = new SplashDiffuseView(this.j);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) tl.j(this.j, 50.0f), (int) tl.j(this.j, 50.0f));
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.topMargin = (int) tl.j(this.j, 40.0f);
        int iJ = (int) tl.j(this.j, 20.0f);
        layoutParams.leftMargin = iJ;
        layoutParams.setMarginStart(iJ);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.cw, layoutParams);
        this.xt = new ImageView(this.j);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) tl.j(this.j, 78.0f), (int) tl.j(this.j, 78.0f));
        this.xt.setImageResource(kt.up(this.j, "tt_splash_hand"));
        addView(this.xt, layoutParams2);
        TextView textView = new TextView(this.j);
        this.m = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) tl.j(this.j, 10.0f);
        addView(this.m, layoutParams3);
        this.m.setVisibility(8);
    }

    private void r() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.xt, "scaleX", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.widget.PressInteractView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (PressInteractView.this.up) {
                    PressInteractView.this.cw.j();
                }
                PressInteractView.this.up = !r2.up;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(PressInteractView.this.xt, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                PressInteractView.this.xt.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.xt, "scaleY", 1.0f, 1.0f, 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(600L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.r.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void xt() {
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        SplashDiffuseView splashDiffuseView = this.cw;
        if (splashDiffuseView != null) {
            splashDiffuseView.xt();
        }
        ImageView imageView = this.xt;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public void j() {
        this.r.start();
    }
}
