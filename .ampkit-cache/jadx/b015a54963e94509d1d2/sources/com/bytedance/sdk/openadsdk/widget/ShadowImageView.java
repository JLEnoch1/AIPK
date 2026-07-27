package com.bytedance.sdk.openadsdk.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"AppCompatCustomView"})
public class ShadowImageView extends ImageView {
    private Paint j;
    private RectF xt;

    public ShadowImageView(Context context) {
        super(context);
        j();
    }

    private void j() {
        Paint paint = new Paint();
        this.j = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.j.setColor(Color.parseColor("#99333333"));
        this.j.setAntiAlias(true);
        this.j.setStrokeWidth(0.0f);
        this.xt = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.xt;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.j);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.xt.right == getMeasuredWidth() && this.xt.bottom == getMeasuredHeight()) {
            return;
        }
        this.xt.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }
}
