package com.beizi.ad.internal.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes2.dex */
public class CustomRoundImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RectF f6877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6878b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6879c;
    private int d;
    private final Paint e;
    private final Paint f;

    public CustomRoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f6877a = new RectF();
        this.f6878b = 0.0f;
        this.f6879c = null;
        this.d = 0;
        this.e = new Paint();
        this.f = new Paint();
        a();
    }

    private void a() {
        this.e.setAntiAlias(true);
        this.e.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.f.setAntiAlias(true);
        this.f.setColor(-1);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.saveLayer(this.f6877a, this.f, 31);
        RectF rectF = this.f6877a;
        float f = this.f6878b;
        canvas.drawRoundRect(rectF, f, f, this.f);
        canvas.saveLayer(this.f6877a, this.e, 31);
        super.draw(canvas);
        if (this.d > 0 && !TextUtils.isEmpty(this.f6879c) && this.f6879c.startsWith("#")) {
            Paint paint = new Paint();
            paint.setColor(Color.parseColor(this.f6879c));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(this.d);
            paint.setAntiAlias(true);
            RectF rectF2 = this.f6877a;
            float f2 = this.f6878b;
            canvas.drawRoundRect(rectF2, f2, f2, paint);
        }
        canvas.restore();
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.f6877a.set(0.0f, 0.0f, getWidth(), getHeight());
    }

    public void setBorderColor(String str) {
        this.f6879c = str;
        invalidate();
    }

    public void setBorderWidth(int i) {
        this.d = i;
        invalidate();
    }

    public void setRectRadius(float f) {
        this.f6878b = f;
        invalidate();
    }

    public CustomRoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6877a = new RectF();
        this.f6878b = 0.0f;
        this.f6879c = null;
        this.d = 0;
        this.e = new Paint();
        this.f = new Paint();
        a();
    }

    public CustomRoundImageView(Context context) {
        super(context);
        this.f6877a = new RectF();
        this.f6878b = 0.0f;
        this.f6879c = null;
        this.d = 0;
        this.e = new Paint();
        this.f = new Paint();
        a();
    }
}
