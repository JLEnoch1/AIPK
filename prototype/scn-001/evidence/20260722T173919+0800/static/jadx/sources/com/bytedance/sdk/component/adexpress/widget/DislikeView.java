package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class DislikeView extends View {
    private Paint ae;
    private final RectF cw;
    private int j;
    private int m;
    private Paint r;
    private int tl;
    private Paint up;
    private int xt;

    public DislikeView(Context context) {
        super(context);
        this.cw = new RectF();
        j();
    }

    private void j() {
        Paint paint = new Paint();
        this.r = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.ae = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.up = paint3;
        paint3.setAntiAlias(true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.cw;
        int i = this.m;
        canvas.drawRoundRect(rectF, i, i, this.up);
        RectF rectF2 = this.cw;
        int i2 = this.m;
        canvas.drawRoundRect(rectF2, i2, i2, this.r);
        int i3 = this.j;
        int i4 = this.xt;
        canvas.drawLine(i3 * 0.3f, i4 * 0.3f, i3 * 0.7f, i4 * 0.7f, this.ae);
        int i5 = this.j;
        int i6 = this.xt;
        canvas.drawLine(i5 * 0.7f, i6 * 0.3f, i5 * 0.3f, i6 * 0.7f, this.ae);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.j = i;
        this.xt = i2;
        RectF rectF = this.cw;
        int i5 = this.tl;
        rectF.set(i5, i5, i - i5, i2 - i5);
    }

    public void setBgColor(int i) {
        this.up.setStyle(Paint.Style.FILL);
        this.up.setColor(i);
    }

    public void setDislikeColor(int i) {
        this.ae.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.ae.setStrokeWidth(i);
    }

    public void setRadius(int i) {
        this.m = i;
    }

    public void setStrokeColor(int i) {
        this.r.setStyle(Paint.Style.STROKE);
        this.r.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.r.setStrokeWidth(i);
        this.tl = i;
    }
}
