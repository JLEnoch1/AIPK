package com.bytedance.sdk.component.adexpress.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes2.dex */
public class RingProgressView extends View {
    private boolean ae;
    private RectF cw;
    private Context j;
    private int m;
    private float r;
    private ValueAnimator up;
    private Paint xt;

    public RingProgressView(Context context) {
        super(context);
        this.m = TTAdConstant.STYLE_SIZE_RADIO_3_2;
        this.j = context;
        Paint paint = new Paint();
        this.xt = paint;
        paint.setAntiAlias(true);
        this.xt.setStyle(Paint.Style.STROKE);
        this.xt.setStrokeWidth(10.0f);
        this.xt.setColor(Color.parseColor("#80FFFFFF"));
        this.cw = new RectF();
    }

    public void cw() {
        this.ae = true;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.ae) {
            return;
        }
        canvas.drawArc(this.cw, 270.0f, this.r, false, this.xt);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.cw.set(5.0f, 5.0f, i - 5, i2 - 5);
    }

    public void setDuration(int i) {
        this.m = i;
    }

    public void xt() {
        ValueAnimator valueAnimator = this.up;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void j() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
        this.up = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.m);
        this.up.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.component.adexpress.widget.RingProgressView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                RingProgressView.this.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RingProgressView.this.requestLayout();
            }
        });
        this.up.start();
    }
}
