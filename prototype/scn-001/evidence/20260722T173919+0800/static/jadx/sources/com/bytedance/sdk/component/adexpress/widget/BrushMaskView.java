package com.bytedance.sdk.component.adexpress.widget;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.bytedance.component.sdk.annotation.RequiresApi;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes2.dex */
public class BrushMaskView extends View {
    private static final String j = "BrushMaskView";
    private Paint ae;
    private Bitmap cw;
    private BitmapDrawable m;
    private Canvas r;
    private Paint tl;
    private Paint up;
    private Paint xt;

    private void j(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.cw = bitmapCreateBitmap;
            Canvas canvas = this.r;
            if (canvas == null) {
                this.r = new Canvas(this.cw);
            } else {
                canvas.setBitmap(bitmapCreateBitmap);
            }
            this.r.drawRoundRect(new RectF(0.0f, 0.0f, i, i2), 120.0f, 120.0f, this.xt);
            if (this.m != null) {
                this.m.setBounds(new Rect(0, 0, i, i2));
                this.m.draw(this.r);
            }
        } catch (Exception e) {
            vl.r(j, e.getMessage());
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Bitmap bitmap = this.cw;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.up);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(j(i), j(i2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        j(i, i2);
    }

    public void setEraserSize(float f) {
        this.ae.setStrokeWidth(f);
        this.tl.setStrokeWidth(f);
    }

    public void setMaskColor(int i) {
        this.xt.setColor(i);
    }

    @RequiresApi(api = 21)
    public void setWatermark(int i) {
        if (i == -1) {
            this.m = null;
        } else {
            this.m = new BitmapDrawable(BitmapFactory.decodeResource(getResources(), i));
        }
    }

    private int j(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == 1073741824) {
            return size;
        }
        if (mode == Integer.MIN_VALUE) {
            return Math.min(0, size);
        }
        return 0;
    }
}
