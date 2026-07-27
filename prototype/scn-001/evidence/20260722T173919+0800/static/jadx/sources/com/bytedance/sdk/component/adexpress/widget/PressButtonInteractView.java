package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.r.tl;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes2.dex */
public class PressButtonInteractView extends FrameLayout {
    private SplashDiffuseView cw;
    private Context j;
    private AnimatorSet r;
    private boolean up;
    private ImageView xt;

    public PressButtonInteractView(Context context) {
        super(context);
        this.up = true;
        this.j = context;
        this.r = new AnimatorSet();
        cw();
        r();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.PressButtonInteractView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) PressButtonInteractView.this.xt.getLayoutParams();
                layoutParams.topMargin = (int) ((PressButtonInteractView.this.cw.getMeasuredHeight() / 2.0f) - tl.j(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((PressButtonInteractView.this.cw.getMeasuredWidth() / 2.0f) - tl.j(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (((-PressButtonInteractView.this.cw.getMeasuredHeight()) / 2.0f) + tl.j(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-PressButtonInteractView.this.cw.getMeasuredWidth()) / 2.0f) + tl.j(PressButtonInteractView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                PressButtonInteractView.this.xt.setLayoutParams(layoutParams);
            }
        });
    }

    private void r() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.xt, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.widget.PressButtonInteractView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (PressButtonInteractView.this.up) {
                    PressButtonInteractView.this.cw.j();
                }
                PressButtonInteractView.this.up = !r2.up;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(PressButtonInteractView.this.xt, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat2.start();
                PressButtonInteractView.this.xt.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.xt, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(800L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.r.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    private void cw() {
        this.cw = new SplashDiffuseView(this.j);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) tl.j(this.j, 40.0f), (int) tl.j(this.j, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.cw, layoutParams);
        this.xt = new ImageView(this.j);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) tl.j(this.j, 62.0f), (int) tl.j(this.j, 62.0f));
        layoutParams2.gravity = 16;
        this.xt.setImageResource(kt.up(this.j, "tt_splash_hand"));
        addView(this.xt, layoutParams2);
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
