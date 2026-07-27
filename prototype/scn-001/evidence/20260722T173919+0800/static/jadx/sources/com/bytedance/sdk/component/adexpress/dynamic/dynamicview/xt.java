package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.component.sdk.annotation.ColorInt;

/* JADX INFO: loaded from: classes2.dex */
public class xt extends GradientDrawable {
    protected Path j;
    private final Paint xt;

    public xt() {
        this.j = new Path();
        Paint paint = new Paint(1);
        this.xt = paint;
        paint.setColor(-1);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Path path = this.j;
        if (path == null || path.isEmpty()) {
            j(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.xt, 31);
        j(canvas);
        this.xt.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.j, this.xt);
        this.xt.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    protected void j(Canvas canvas) {
        super.draw(canvas);
    }

    public void update(int i, int i2, int i3, int i4) {
        this.j.addRect(i, i2, i3, i4, Path.Direction.CW);
        invalidateSelf();
    }

    public xt(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        super(orientation, iArr);
        this.j = new Path();
        Paint paint = new Paint(1);
        this.xt = paint;
        paint.setColor(-1);
    }
}
