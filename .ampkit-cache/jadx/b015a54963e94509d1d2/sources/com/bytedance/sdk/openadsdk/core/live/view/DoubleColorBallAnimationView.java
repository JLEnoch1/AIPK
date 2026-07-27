package com.bytedance.sdk.openadsdk.core.live.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import com.bykv.vk.component.ttvideo.player.C;
import com.bytedance.sdk.openadsdk.core.rn.ed;

/* JADX INFO: loaded from: classes3.dex */
public class DoubleColorBallAnimationView extends View {
    private int ae;
    private long av;
    private boolean az;
    private final float cw;
    private Paint g;
    private int i;
    private final float j;
    private boolean jy;
    private float kt;
    private final long m;
    private float mi;
    private final PorterDuffXfermode oq;
    private float qv;
    private final float r;
    private float tj;
    private int tl;
    private final float up;
    private boolean vl;
    private float w;
    private int ws;
    private final float xt;

    public DoubleColorBallAnimationView(Context context) {
        this(context, null);
    }

    private float j(float f) {
        return ((double) f) < 0.5d ? 2.0f * f * f : ((f * 2.0f) * (2.0f - f)) - 1.0f;
    }

    private Paint r() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    private void up() {
        this.av = -1L;
        if (this.i <= 0) {
            setProgressBarInfo(ed.cw(getContext(), 60.0f));
        }
        int iMin = Math.min(getMeasuredHeight(), getMeasuredWidth());
        if (this.i > iMin && iMin > 0) {
            setProgressBarInfo(iMin);
        }
        if (this.g == null) {
            this.g = r();
        }
        this.jy = true;
    }

    public void cw() {
        this.az = false;
        this.jy = false;
        this.qv = 0.0f;
    }

    public boolean j() {
        return this.az;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cw();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if ((j() || !this.vl) && this.jy) {
            if (this.vl) {
                long jNanoTime = System.nanoTime() / C.MICROS_PER_SECOND;
                if (this.av < 0) {
                    this.av = jNanoTime;
                }
                float f = (jNanoTime - this.av) / 400.0f;
                this.qv = f;
                int i = (int) f;
                z = ((this.ws + i) & 1) == 1;
                this.qv = f - i;
            }
            try {
                float fJ = j(this.qv);
                int i2 = this.i;
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, i2, i2, this.g, 31);
                float f2 = (this.tj * fJ) + this.kt;
                float f3 = ((double) fJ) < 0.5d ? fJ * 2.0f : 2.0f - (fJ * 2.0f);
                float f4 = this.mi;
                float f5 = (0.25f * f3 * f4) + f4;
                this.g.setColor(z ? this.tl : this.ae);
                canvas.drawCircle(f2, this.w, f5, this.g);
                float f6 = this.i - f2;
                float f7 = this.mi;
                float f8 = f7 - ((f3 * 0.375f) * f7);
                this.g.setColor(z ? this.ae : this.tl);
                this.g.setXfermode(this.oq);
                canvas.drawCircle(f6, this.w, f8, this.g);
                this.g.setXfermode(null);
                canvas.restoreToCount(iSaveLayer);
            } catch (Throwable unused) {
            }
            postInvalidateDelayed(17L);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int iMin = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        if (this.i <= iMin || iMin <= 0) {
            return;
        }
        setProgressBarInfo(iMin);
    }

    public void setCycleBias(int i) {
        this.ws = i;
    }

    public void setProgress(float f) {
        if (!this.jy) {
            up();
        }
        this.qv = f;
        this.az = false;
        this.vl = false;
        postInvalidate();
    }

    public void setProgressBarInfo(int i) {
        if (i > 0) {
            this.i = i;
            this.w = i / 2.0f;
            float f = (i >> 1) * 0.32f;
            this.mi = f;
            float f2 = (i * 0.16f) + f;
            this.kt = f2;
            this.tj = i - (f2 * 2.0f);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            xt();
        } else {
            cw();
        }
    }

    public void xt() {
        up();
        this.az = true;
        this.vl = true;
        postInvalidate();
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DoubleColorBallAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = 0.25f;
        this.xt = 0.375f;
        this.cw = 0.16f;
        this.r = 0.32f;
        this.up = 400.0f;
        this.m = 17L;
        this.ae = -119723;
        this.tl = -14289682;
        this.oq = new PorterDuffXfermode(PorterDuff.Mode.XOR);
        this.vl = false;
        this.jy = false;
        this.ws = 0;
        this.az = false;
        this.av = -1L;
        this.i = -1;
    }
}
