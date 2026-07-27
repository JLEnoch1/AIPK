package com.bytedance.sdk.component.adexpress.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class RippleView extends View {
    private float ae;
    private ValueAnimator cw;
    private Animator.AnimatorListener g;
    private float j;
    private long m;
    private int oq;
    private ValueAnimator r;
    private float tl;
    private Paint up;
    private float xt;

    public RippleView(Context context, int i) {
        super(context);
        this.m = 300L;
        this.ae = 0.0f;
        this.oq = i;
        j();
    }

    public void cw() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.tl, 0.0f);
        this.r = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.m);
        this.r.setInterpolator(new LinearInterpolator());
        this.r.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.widget.RippleView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleView.this.ae = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RippleView.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.g;
        if (animatorListener != null) {
            this.r.addListener(animatorListener);
        }
        this.r.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.j, this.xt, this.ae, this.up);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.j = i / 2.0f;
        this.xt = i2 / 2.0f;
        this.tl = (float) (Math.hypot(i, i2) / 2.0d);
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.g = animatorListener;
    }

    public void xt() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.tl);
        this.cw = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.m);
        this.cw.setInterpolator(new LinearInterpolator());
        this.cw.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.widget.RippleView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RippleView.this.ae = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RippleView.this.invalidate();
            }
        });
        this.cw.start();
    }

    public void j() {
        Paint paint = new Paint(1);
        this.up = paint;
        paint.setStyle(Paint.Style.FILL);
        this.up.setColor(this.oq);
    }
}
