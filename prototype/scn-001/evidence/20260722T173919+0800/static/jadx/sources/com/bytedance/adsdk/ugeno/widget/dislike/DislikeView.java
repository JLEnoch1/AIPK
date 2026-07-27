package com.bytedance.adsdk.ugeno.widget.dislike;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.adsdk.ugeno.cw;

/* JADX INFO: loaded from: classes2.dex */
public class DislikeView extends View {
    private float ae;
    private int cw;
    private int g;
    private cw j;
    private Paint m;
    private RectF r;
    private Paint tl;
    private Paint up;
    private int xt;

    public DislikeView(Context context) {
        super(context);
        j();
    }

    private void j() {
        Paint paint = new Paint();
        this.up = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.tl = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.m = paint3;
        paint3.setAntiAlias(true);
        setBackgroundColor(0);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.up();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.m();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setBackgroundColor(0);
        RectF rectF = this.r;
        float f = this.ae;
        canvas.drawRoundRect(rectF, f, f, this.m);
        RectF rectF2 = this.r;
        float f2 = this.ae;
        canvas.drawRoundRect(rectF2, f2, f2, this.up);
        int i = this.xt;
        int i2 = this.cw;
        canvas.drawLine(i * 0.3f, i2 * 0.3f, i * 0.7f, i2 * 0.7f, this.tl);
        int i3 = this.xt;
        int i4 = this.cw;
        canvas.drawLine(i3 * 0.7f, i4 * 0.3f, i3 * 0.3f, i4 * 0.7f, this.tl);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        cw cwVar = this.j;
        if (cwVar != null) {
            int[] iArrJ = cwVar.j(i, i2);
            super.onMeasure(iArrJ[0], iArrJ[1]);
        } else {
            super.onMeasure(i, i2);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.xt = i;
        this.cw = i2;
        int i5 = this.g;
        this.r = new RectF(i5, i5, this.xt - i5, this.cw - i5);
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.xt(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        cw cwVar = this.j;
        if (cwVar != null) {
            cwVar.j(z);
        }
    }

    public void setBgColor(int i) {
        this.m.setStyle(Paint.Style.FILL);
        this.m.setColor(i);
    }

    public void setDislikeColor(int i) {
        this.tl.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.tl.setStrokeWidth(i);
    }

    public void setRadius(float f) {
        this.ae = f;
    }

    public void setStrokeColor(int i) {
        this.up.setStyle(Paint.Style.STROKE);
        this.up.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.up.setStrokeWidth(i);
        this.g = i;
    }

    public void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        this.j = cwVar;
    }
}
