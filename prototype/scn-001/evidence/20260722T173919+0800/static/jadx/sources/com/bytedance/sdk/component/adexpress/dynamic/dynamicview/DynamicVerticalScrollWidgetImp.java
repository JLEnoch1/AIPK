package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.cw.tl;
import com.netease.nimlib.sdk.SDKOptions;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicVerticalScrollWidgetImp extends DynamicBaseWidgetImp {
    private Runnable f;
    ObjectAnimator j;
    private int kt;
    private boolean tj;
    ObjectAnimator xt;

    public DynamicVerticalScrollWidgetImp(Context context, DynamicRootView dynamicRootView, tl tlVar) {
        super(context, dynamicRootView, tlVar);
        this.kt = 0;
        this.tj = false;
        this.f = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVerticalScrollWidgetImp.1
            @Override // java.lang.Runnable
            public void run() {
                DynamicVerticalScrollWidgetImp.this.g();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        final View childAt;
        final View childAt2 = getChildAt(this.kt);
        int i = this.kt;
        if (i == 0) {
            this.tj = false;
        }
        boolean z = i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.kt + 1)).getChildCount() <= 0;
        if (this.jy.oq().up().j() || !z) {
            View childAt3 = z ? getChildAt((this.kt + 2) % getChildCount()) : getChildAt((this.kt + 1) % getChildCount());
            this.j = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (-(this.tl + getChildAt(this.kt).getHeight())) / 2);
            if (z) {
                this.kt++;
            }
            childAt = childAt3;
        } else {
            this.tj = true;
            childAt = getChildAt(this.kt - 1);
            this.j = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (this.tl + getChildAt(this.kt).getHeight()) / 2);
        }
        this.j.setInterpolator(new LinearInterpolator());
        this.j.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVerticalScrollWidgetImp.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt2.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        if (this.tj) {
            this.xt = ObjectAnimator.ofFloat(childAt, "translationY", (-(this.tl + childAt.getHeight())) / 2, 0.0f);
        } else {
            this.xt = ObjectAnimator.ofFloat(childAt, "translationY", (this.tl + childAt.getHeight()) / 2, 0.0f);
        }
        this.xt.setInterpolator(new LinearInterpolator());
        this.xt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVerticalScrollWidgetImp.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt.setVisibility(0);
            }
        });
        this.j.setDuration(500L);
        this.xt.setDuration(500L);
        this.j.start();
        this.xt.start();
        if (this.tj) {
            this.kt--;
        } else {
            int i2 = this.kt + 1;
            this.kt = i2;
            this.kt = i2 % getChildCount();
        }
        postDelayed(this.f, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.tl - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.f, 2500L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.up
    public void xt() {
        removeCallbacks(this.f);
        ObjectAnimator objectAnimator = this.j;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.j.cancel();
        }
        ObjectAnimator objectAnimator2 = this.xt;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.xt.cancel();
        }
        super.xt();
    }
}
