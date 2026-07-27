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
public class HandLongPressView extends FrameLayout {
    private CircleRippleView cw;
    private Context j;
    private TextView m;
    private AnimatorSet r;
    private boolean up;
    private ImageView xt;

    public HandLongPressView(Context context) {
        super(context);
        this.up = true;
        this.j = context;
        this.r = new AnimatorSet();
        cw();
        r();
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.widget.HandLongPressView.1
            @Override // java.lang.Runnable
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) HandLongPressView.this.xt.getLayoutParams();
                layoutParams.topMargin = ((int) ((HandLongPressView.this.cw.getMeasuredHeight() / 2.0f) - tl.j(HandLongPressView.this.getContext(), 5.0f))) + ((int) tl.j(HandLongPressView.this.j, 20.0f));
                layoutParams.leftMargin = ((int) ((HandLongPressView.this.cw.getMeasuredWidth() / 2.0f) - tl.j(HandLongPressView.this.getContext(), 5.0f))) + ((int) tl.j(HandLongPressView.this.j, 20.0f));
                layoutParams.bottomMargin = (int) (((-HandLongPressView.this.cw.getMeasuredHeight()) / 2.0f) + tl.j(HandLongPressView.this.getContext(), 5.0f));
                layoutParams.rightMargin = (int) (((-HandLongPressView.this.cw.getMeasuredWidth()) / 2.0f) + tl.j(HandLongPressView.this.getContext(), 5.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                HandLongPressView.this.xt.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.m.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.m.setTextColor(i);
    }

    private void cw() {
        this.cw = new CircleRippleView(this.j);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) tl.j(this.j, 80.0f), (int) tl.j(this.j, 80.0f));
        layoutParams.gravity = BadgeDrawable.TOP_START;
        layoutParams.topMargin = (int) tl.j(this.j, 20.0f);
        int iJ = (int) tl.j(this.j, 20.0f);
        layoutParams.leftMargin = iJ;
        layoutParams.setMarginStart(iJ);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.cw, layoutParams);
        this.cw.j();
        this.xt = new ImageView(this.j);
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) tl.j(this.j, 80.0f), (int) tl.j(this.j, 80.0f));
        this.xt.setImageResource(kt.up(this.j, "tt_splash_hand"));
        addView(this.xt, layoutParams2);
        TextView textView = new TextView(this.j);
        this.m = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) tl.j(this.j, 10.0f);
        addView(this.m, layoutParams3);
    }

    private void r() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.xt, "scaleX", 1.0f, 0.8f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.widget.HandLongPressView.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (HandLongPressView.this.up) {
                    HandLongPressView.this.cw.j();
                    HandLongPressView.this.cw.setAlpha(1.0f);
                } else {
                    HandLongPressView.this.cw.xt();
                    HandLongPressView.this.cw.setAlpha(0.0f);
                }
                HandLongPressView.this.up = !r2.up;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(HandLongPressView.this.xt, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                HandLongPressView.this.xt.setVisibility(0);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.xt, "scaleY", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.r.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void xt() {
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        CircleRippleView circleRippleView = this.cw;
        if (circleRippleView != null) {
            circleRippleView.xt();
        }
    }

    public void j() {
        this.r.start();
    }
}
