package com.bytedance.adsdk.lottie.up;

import android.view.Choreographer;
import com.baidu.mapapi.map.WeightedLatLng;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.bytedance.component.sdk.annotation.MainThread;

/* JADX INFO: loaded from: classes2.dex */
public class m extends j implements Choreographer.FrameCallback {
    private com.bytedance.adsdk.lottie.m oq;
    private float xt = 1.0f;
    private boolean cw = false;
    private long r = 0;
    private float up = 0.0f;
    private float m = 0.0f;
    private int ae = 0;
    private float tl = -2.1474836E9f;
    private float g = 2.1474836E9f;
    protected boolean j = false;
    private boolean qv = false;

    private boolean kt() {
        return oq() < 0.0f;
    }

    private float mi() {
        com.bytedance.adsdk.lottie.m mVar = this.oq;
        if (mVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / mVar.jy()) / Math.abs(this.xt);
    }

    private void tj() {
        if (this.oq == null) {
            return;
        }
        float f = this.m;
        if (f < this.tl || f > this.g) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.tl), Float.valueOf(this.g), Float.valueOf(this.m)));
        }
    }

    public float ae() {
        return this.m;
    }

    public float av() {
        com.bytedance.adsdk.lottie.m mVar = this.oq;
        if (mVar == null) {
            return 0.0f;
        }
        float f = this.g;
        return f == 2.1474836E9f ? mVar.ae() : f;
    }

    public float az() {
        com.bytedance.adsdk.lottie.m mVar = this.oq;
        if (mVar == null) {
            return 0.0f;
        }
        float f = this.tl;
        return f == -2.1474836E9f ? mVar.m() : f;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        xt();
        w();
    }

    public void cw(boolean z) {
        this.qv = z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        i();
        if (this.oq == null || !isRunning()) {
            return;
        }
        com.bytedance.adsdk.lottie.up.j("LottieValueAnimator#doFrame");
        float fMi = (this.r != 0 ? j - r1 : 0L) / mi();
        float f = this.up;
        if (kt()) {
            fMi = -fMi;
        }
        float f2 = f + fMi;
        boolean z = !tl.cw(f2, az(), av());
        float f3 = this.up;
        float fXt = tl.xt(f2, az(), av());
        this.up = fXt;
        if (this.qv) {
            fXt = (float) Math.floor(fXt);
        }
        this.m = fXt;
        this.r = j;
        if (!this.qv || this.up != f3) {
            cw();
        }
        if (z) {
            if (getRepeatCount() == -1 || this.ae < getRepeatCount()) {
                j();
                this.ae++;
                if (getRepeatMode() == 2) {
                    this.cw = !this.cw;
                    g();
                } else {
                    float fAv = kt() ? av() : az();
                    this.up = fAv;
                    this.m = fAv;
                }
                this.r = j;
            } else {
                float fAz = this.xt < 0.0f ? az() : av();
                this.up = fAz;
                this.m = fAz;
                w();
                xt(kt());
            }
        }
        tj();
        com.bytedance.adsdk.lottie.up.xt("LottieValueAnimator#doFrame");
    }

    public void g() {
        cw(-oq());
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
    public float getAnimatedFraction() {
        float fAz;
        float fAv;
        float fAz2;
        if (this.oq == null) {
            return 0.0f;
        }
        if (kt()) {
            fAz = av() - this.m;
            fAv = av();
            fAz2 = az();
        } else {
            fAz = this.m - az();
            fAv = av();
            fAz2 = az();
        }
        return fAz / (fAv - fAz2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        com.bytedance.adsdk.lottie.m mVar = this.oq;
        if (mVar == null) {
            return 0L;
        }
        return (long) mVar.up();
    }

    protected void i() {
        if (isRunning()) {
            r(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.j;
    }

    public void j(com.bytedance.adsdk.lottie.m mVar) {
        boolean z = this.oq == null;
        this.oq = mVar;
        if (z) {
            j(Math.max(this.tl, mVar.m()), Math.min(this.g, mVar.ae()));
        } else {
            j((int) mVar.m(), (int) mVar.ae());
        }
        float f = this.m;
        this.m = 0.0f;
        this.up = 0.0f;
        j((int) f);
        cw();
    }

    @MainThread
    public void jy() {
        w();
        r();
    }

    @FloatRange(from = 0.0d, to = WeightedLatLng.DEFAULT_INTENSITY)
    public float m() {
        com.bytedance.adsdk.lottie.m mVar = this.oq;
        if (mVar == null) {
            return 0.0f;
        }
        return (this.m - mVar.m()) / (this.oq.ae() - this.oq.m());
    }

    public float oq() {
        return this.xt;
    }

    @MainThread
    public void qv() {
        this.j = true;
        j(kt());
        j((int) (kt() ? av() : az()));
        this.r = 0L;
        this.ae = 0;
        i();
    }

    @MainThread
    protected void r(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.j = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.cw) {
            return;
        }
        this.cw = false;
        g();
    }

    public void tl() {
        this.oq = null;
        this.tl = -2.1474836E9f;
        this.g = 2.1474836E9f;
    }

    @MainThread
    public void vl() {
        w();
        xt(kt());
    }

    @MainThread
    protected void w() {
        r(true);
    }

    @MainThread
    public void ws() {
        this.j = true;
        i();
        this.r = 0L;
        if (kt() && ae() == az()) {
            j(av());
        } else if (!kt() && ae() == av()) {
            j(az());
        }
        up();
    }

    public void xt(float f) {
        j(this.tl, f);
    }

    public void cw(float f) {
        this.xt = f;
    }

    @Override // com.bytedance.adsdk.lottie.up.j
    void xt() {
        super.xt();
        xt(kt());
    }

    public void j(float f) {
        if (this.up == f) {
            return;
        }
        float fXt = tl.xt(f, az(), av());
        this.up = fXt;
        if (this.qv) {
            fXt = (float) Math.floor(fXt);
        }
        this.m = fXt;
        this.r = 0L;
        cw();
    }

    public void j(int i) {
        j(i, (int) this.g);
    }

    public void j(float f, float f2) {
        if (f <= f2) {
            com.bytedance.adsdk.lottie.m mVar = this.oq;
            float fM = mVar == null ? -3.4028235E38f : mVar.m();
            com.bytedance.adsdk.lottie.m mVar2 = this.oq;
            float fAe = mVar2 == null ? Float.MAX_VALUE : mVar2.ae();
            float fXt = tl.xt(f, fM, fAe);
            float fXt2 = tl.xt(f2, fM, fAe);
            if (fXt == this.tl && fXt2 == this.g) {
                return;
            }
            this.tl = fXt;
            this.g = fXt2;
            j((int) tl.xt(this.m, fXt, fXt2));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }
}
