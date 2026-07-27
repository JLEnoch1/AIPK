package com.bytedance.sdk.component.adexpress.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.r.tl;

/* JADX INFO: loaded from: classes2.dex */
public class ClickSlideUpView extends SlideUpView {
    private AnimatorSet cw;
    private TextView j;
    private View xt;

    public ClickSlideUpView(Context context) {
        super(context);
        this.cw = new AnimatorSet();
        xt(context);
    }

    private void r() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.xt, "translationY", 0.0f, tl.j(getContext(), -3.0f));
        objectAnimatorOfFloat.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.xt, "alpha", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.cw.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.cw.setDuration(1000L);
        this.cw.start();
    }

    private void xt(Context context) {
        View viewJ = com.bytedance.sdk.component.adexpress.cw.j.j(context);
        this.xt = viewJ;
        addView(viewJ);
        setClipChildren(false);
        this.j = (TextView) findViewById(2097610748);
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    public void j() {
        r();
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    protected void j(Context context) {
    }

    public void setButtonText(String str) {
        if (this.j == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.j.setText(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.widget.SlideUpView
    public void xt() {
        this.cw.cancel();
    }
}
