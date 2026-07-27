package com.bytedance.sdk.component.adexpress.widget;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes2.dex */
public class j implements Interpolator {
    protected PointF cw;
    protected PointF j;
    protected PointF r;
    protected PointF up;
    protected PointF xt;

    public j(PointF pointF, PointF pointF2) throws IllegalArgumentException {
        this.cw = new PointF();
        this.r = new PointF();
        this.up = new PointF();
        float f = pointF.x;
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("startX value must be in the range [0, 1]");
        }
        float f2 = pointF2.x;
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("endX value must be in the range [0, 1]");
        }
        this.j = pointF;
        this.xt = pointF2;
    }

    private float cw(float f) {
        return this.up.x + (f * ((this.r.x * 2.0f) + (this.cw.x * 3.0f * f)));
    }

    private float r(float f) {
        PointF pointF = this.up;
        PointF pointF2 = this.j;
        float f2 = pointF2.x * 3.0f;
        pointF.x = f2;
        PointF pointF3 = this.r;
        float f3 = ((this.xt.x - pointF2.x) * 3.0f) - f2;
        pointF3.x = f3;
        PointF pointF4 = this.cw;
        float f4 = (1.0f - pointF.x) - f3;
        pointF4.x = f4;
        return f * (pointF.x + ((pointF3.x + (f4 * f)) * f));
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return j(xt(f));
    }

    protected float j(float f) {
        PointF pointF = this.up;
        PointF pointF2 = this.j;
        float f2 = pointF2.y * 3.0f;
        pointF.y = f2;
        PointF pointF3 = this.r;
        float f3 = ((this.xt.y - pointF2.y) * 3.0f) - f2;
        pointF3.y = f3;
        PointF pointF4 = this.cw;
        float f4 = (1.0f - pointF.y) - f3;
        pointF4.y = f4;
        return f * (pointF.y + ((pointF3.y + (f4 * f)) * f));
    }

    protected float xt(float f) {
        float fCw = f;
        for (int i = 1; i < 14; i++) {
            float fR = r(fCw) - f;
            if (Math.abs(fR) < 0.001d) {
                break;
            }
            fCw -= fR / cw(fCw);
        }
        return fCw;
    }

    public j(float f, float f2, float f3, float f4) {
        this(new PointF(f, f2), new PointF(f3, f4));
    }
}
