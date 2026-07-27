package com.bytedance.sdk.openadsdk.core.component.splash.countdown;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.openadsdk.core.v;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class TTCountdownViewForCircle extends View implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ValueAnimator f8136a;
    private float ae;
    private Paint av;
    private boolean az;
    private ValueAnimator ch;
    private int cw;
    private RectF f;
    private boolean g;
    private Paint i;
    private int j;
    private String jy;
    private float kt;
    private boolean l;
    private float m;
    private Paint mi;
    private float oq;
    private AtomicBoolean p;
    private float qv;
    private int r;
    private ValueAnimator s;
    private float tj;
    private int tl;
    private float up;
    private j v;
    private float vl;
    private Paint w;
    private boolean ws;
    private AnimatorSet x;
    private int xt;

    public TTCountdownViewForCircle(Context context) {
        this(context, null);
    }

    private void ae() {
        try {
            AnimatorSet animatorSet = this.x;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.x = null;
            }
            ValueAnimator valueAnimator = this.f8136a;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f8136a = null;
            }
            ValueAnimator valueAnimator2 = this.ch;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.ch = null;
            }
            ValueAnimator valueAnimator3 = this.s;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.s = null;
            }
            this.kt = 1.0f;
            this.tj = 1.0f;
            invalidate();
        } catch (Exception unused) {
        }
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.s = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.kt, 0.0f);
        this.s = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.s.setDuration((long) (j(this.kt, this.oq) * 1000.0f));
        this.s.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.countdown.TTCountdownViewForCircle.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TTCountdownViewForCircle.this.kt = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                TTCountdownViewForCircle.this.invalidate();
            }
        });
        return this.s;
    }

    private ValueAnimator getNumAnim() {
        ValueAnimator valueAnimator = this.ch;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.ch = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.tj, 0.0f);
        this.ch = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.ch.setDuration((long) (j(this.tj, this.qv) * 1000.0f));
        this.ch.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.countdown.TTCountdownViewForCircle.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                TTCountdownViewForCircle.this.tj = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                TTCountdownViewForCircle.this.invalidate();
            }
        });
        return this.ch;
    }

    private int m() {
        return (int) ((((this.up / 2.0f) + this.ae) * 2.0f) + j(4.0f));
    }

    private void r() {
        Paint paint = new Paint(1);
        this.av = paint;
        paint.setColor(this.j);
        this.av.setStrokeWidth(this.up);
        this.av.setAntiAlias(true);
        this.av.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint(1);
        this.i = paint2;
        paint2.setColor(this.cw);
        this.i.setAntiAlias(true);
        this.i.setStrokeWidth(this.up);
        this.i.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.w = paint3;
        paint3.setColor(this.xt);
        this.w.setAntiAlias(true);
        this.w.setStrokeWidth(this.up / 2.0f);
        this.w.setStyle(Paint.Style.STROKE);
        Paint paint4 = new Paint(1);
        this.mi = paint4;
        paint4.setColor(this.r);
        this.w.setAntiAlias(true);
        this.mi.setTextSize(this.m);
        this.mi.setTextAlign(Paint.Align.CENTER);
    }

    private void up() {
        float f = this.ae;
        this.f = new RectF(-f, -f, f, f);
    }

    public void cw() {
        AnimatorSet animatorSet;
        try {
            if (this.az || (animatorSet = this.x) == null) {
                return;
            }
            animatorSet.resume();
        } catch (Throwable unused) {
        }
    }

    public j getCountdownListener() {
        return this.v;
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.r
    public View getView() {
        return this;
    }

    public float j(float f, float f2) {
        return f * f2;
    }

    public float j(float f, int i) {
        return i * f;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        ae();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        xt(canvas);
        j(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            size = m();
        }
        if (mode2 != 1073741824) {
            size2 = m();
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.p.set(z);
        if (this.az) {
            return;
        }
        if (this.p.get()) {
            cw();
        } else {
            xt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.r
    public void setCountDownTime(int i) {
        float f = i;
        this.qv = f;
        this.oq = f;
        ae();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.r
    public void setCountdownListener(j jVar) {
        this.v = jVar;
        this.p.get();
    }

    public TTCountdownViewForCircle(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TTCountdownViewForCircle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = Color.parseColor("#fce8b6");
        this.xt = Color.parseColor("#f0f0f0");
        this.cw = Color.parseColor("#ffffff");
        this.r = Color.parseColor("#7c7c7c");
        this.up = 2.0f;
        this.m = 12.0f;
        this.ae = 18.0f;
        this.tl = 270;
        this.g = false;
        this.oq = 5.0f;
        this.qv = 5.0f;
        this.vl = 0.8f;
        this.jy = "跳过";
        this.ws = false;
        this.az = false;
        this.kt = 1.0f;
        this.tj = 1.0f;
        this.l = false;
        this.p = new AtomicBoolean(true);
        this.up = j(2.0f);
        this.ae = j(18.0f);
        this.m = xt(12.0f);
        this.tl %= 360;
        r();
        up();
    }

    private void xt(Canvas canvas) {
        float f;
        canvas.save();
        float fJ = j(this.kt, 360);
        if (this.g) {
            f = this.tl - fJ;
        } else {
            f = this.tl;
        }
        canvas.drawCircle(0.0f, 0.0f, this.ae, this.i);
        canvas.drawCircle(0.0f, 0.0f, this.ae, this.w);
        canvas.drawArc(this.f, f, fJ, false, this.av);
        canvas.restore();
    }

    private void j(Canvas canvas) {
        canvas.save();
        Paint.FontMetrics fontMetrics = this.mi.getFontMetrics();
        String strT = v.xt().t();
        this.jy = strT;
        if (TextUtils.isEmpty(strT)) {
            this.jy = "跳过";
        }
        canvas.drawText(this.jy, 0.0f, 0.0f - ((fontMetrics.ascent + fontMetrics.descent) / 2.0f), this.mi);
        canvas.restore();
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.r
    public void j() {
        if (this.az) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.x.cancel();
            this.x = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.x = animatorSet2;
        animatorSet2.playTogether(getNumAnim(), getArcAnim());
        this.x.setInterpolator(new LinearInterpolator());
        this.x.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.component.splash.countdown.TTCountdownViewForCircle.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TTCountdownViewForCircle.this.l = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (TTCountdownViewForCircle.this.l) {
                    TTCountdownViewForCircle.this.l = false;
                } else if (TTCountdownViewForCircle.this.v != null) {
                    TTCountdownViewForCircle.this.v.j();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        try {
            Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
            declaredField.setAccessible(true);
            if (declaredField.getFloat(null) < 1.0f) {
                declaredField.setFloat(null, 1.0f);
            }
        } catch (Throwable unused) {
        }
        this.x.start();
        if (this.p.get()) {
            return;
        }
        xt();
    }

    private float xt(float f) {
        return TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    public void xt() {
        try {
            AnimatorSet animatorSet = this.x;
            if (animatorSet != null) {
                animatorSet.pause();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.component.splash.countdown.r
    public void j(boolean z) {
        this.az = z;
        if (z) {
            ae();
        }
    }

    private float j(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }
}
