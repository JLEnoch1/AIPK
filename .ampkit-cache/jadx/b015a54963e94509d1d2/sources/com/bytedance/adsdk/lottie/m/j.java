package com.bytedance.adsdk.lottie.m;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bytedance.adsdk.lottie.m;
import com.bytedance.component.sdk.annotation.FloatRange;

/* JADX INFO: loaded from: classes2.dex */
public class j<T> {
    public Float ae;
    private float av;
    private float az;
    public final Interpolator cw;
    public PointF g;
    public final T j;
    private int jy;
    public final float m;
    private final m oq;
    private float qv;
    public final Interpolator r;
    public PointF tl;
    public final Interpolator up;
    private float vl;
    private int ws;
    public T xt;

    public j(m mVar, T t, T t2, Interpolator interpolator, float f, Float f2) {
        this.qv = -3987645.8f;
        this.vl = -3987645.8f;
        this.jy = 784923401;
        this.ws = 784923401;
        this.az = Float.MIN_VALUE;
        this.av = Float.MIN_VALUE;
        this.tl = null;
        this.g = null;
        this.oq = mVar;
        this.j = t;
        this.xt = t2;
        this.cw = interpolator;
        this.r = null;
        this.up = null;
        this.m = f;
        this.ae = f2;
    }

    public float ae() {
        if (this.vl == -3987645.8f) {
            this.vl = ((Float) this.xt).floatValue();
        }
        return this.vl;
    }

    public float cw() {
        m mVar = this.oq;
        if (mVar == null) {
            return 0.0f;
        }
        if (this.az == Float.MIN_VALUE) {
            this.az = (this.m - mVar.m()) / this.oq.w();
        }
        return this.az;
    }

    public int g() {
        if (this.ws == 784923401) {
            this.ws = ((Integer) this.xt).intValue();
        }
        return this.ws;
    }

    public j<T> j(T t, T t2) {
        return new j<>(t, t2);
    }

    public float m() {
        if (this.qv == -3987645.8f) {
            this.qv = ((Float) this.j).floatValue();
        }
        return this.qv;
    }

    public float r() {
        if (this.oq == null) {
            return 1.0f;
        }
        if (this.av == Float.MIN_VALUE) {
            if (this.ae == null) {
                this.av = 1.0f;
            } else {
                this.av = cw() + ((this.ae.floatValue() - this.m) / this.oq.w());
            }
        }
        return this.av;
    }

    public int tl() {
        if (this.jy == 784923401) {
            this.jy = ((Integer) this.j).intValue();
        }
        return this.jy;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.j + ", endValue=" + this.xt + ", startFrame=" + this.m + ", endFrame=" + this.ae + ", interpolator=" + this.cw + '}';
    }

    public boolean up() {
        return this.cw == null && this.r == null && this.up == null;
    }

    public boolean j(@FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY) float f) {
        return f >= cw() && f < r();
    }

    public j(m mVar, T t, T t2, Interpolator interpolator, Interpolator interpolator2, float f, Float f2) {
        this.qv = -3987645.8f;
        this.vl = -3987645.8f;
        this.jy = 784923401;
        this.ws = 784923401;
        this.az = Float.MIN_VALUE;
        this.av = Float.MIN_VALUE;
        this.tl = null;
        this.g = null;
        this.oq = mVar;
        this.j = t;
        this.xt = t2;
        this.cw = null;
        this.r = interpolator;
        this.up = interpolator2;
        this.m = f;
        this.ae = f2;
    }

    protected j(m mVar, T t, T t2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f2) {
        this.qv = -3987645.8f;
        this.vl = -3987645.8f;
        this.jy = 784923401;
        this.ws = 784923401;
        this.az = Float.MIN_VALUE;
        this.av = Float.MIN_VALUE;
        this.tl = null;
        this.g = null;
        this.oq = mVar;
        this.j = t;
        this.xt = t2;
        this.cw = interpolator;
        this.r = interpolator2;
        this.up = interpolator3;
        this.m = f;
        this.ae = f2;
    }

    public j(T t) {
        this.qv = -3987645.8f;
        this.vl = -3987645.8f;
        this.jy = 784923401;
        this.ws = 784923401;
        this.az = Float.MIN_VALUE;
        this.av = Float.MIN_VALUE;
        this.tl = null;
        this.g = null;
        this.oq = null;
        this.j = t;
        this.xt = t;
        this.cw = null;
        this.r = null;
        this.up = null;
        this.m = Float.MIN_VALUE;
        this.ae = Float.valueOf(Float.MAX_VALUE);
    }

    private j(T t, T t2) {
        this.qv = -3987645.8f;
        this.vl = -3987645.8f;
        this.jy = 784923401;
        this.ws = 784923401;
        this.az = Float.MIN_VALUE;
        this.av = Float.MIN_VALUE;
        this.tl = null;
        this.g = null;
        this.oq = null;
        this.j = t;
        this.xt = t2;
        this.cw = null;
        this.r = null;
        this.up = null;
        this.m = Float.MIN_VALUE;
        this.ae = Float.valueOf(Float.MAX_VALUE);
    }
}
