package com.bytedance.sdk.component.adexpress.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.r.tl;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes2.dex */
public class ClickInteractView extends FrameLayout {
    private ImageView j;
    private AnimatorSet xt;

    public ClickInteractView(Context context) {
        super(context);
        cw();
        r();
    }

    private void cw() {
        ImageView imageView = new ImageView(getContext());
        this.j = imageView;
        imageView.setImageResource(kt.up(getContext(), "tt_white_hand"));
        int iJ = (int) tl.j(getContext(), 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iJ, iJ);
        layoutParams.gravity = 17;
        addView(this.j, layoutParams);
    }

    private void r() {
        this.xt = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.j, "scaleX", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.j, "scaleY", 1.0f, 1.5f, 1.0f, 1.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(2000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.xt.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void j() {
        AnimatorSet animatorSet = this.xt;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public void xt() {
        AnimatorSet animatorSet = this.xt;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
