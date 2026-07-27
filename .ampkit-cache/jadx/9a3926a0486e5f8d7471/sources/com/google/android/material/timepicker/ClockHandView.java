package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import e0.b0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u2.j;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ValueAnimator f5620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f5621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f5622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f5623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f5624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f5626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f5627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f5628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Paint f5629k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final RectF f5630l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f5631m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f5632n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5633o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f5634p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private double f5635q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5636r;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ClockHandView.this.n(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface c {
        void c(float f6, boolean z5);
    }

    public interface d {
        void e(float f6, boolean z5);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, u2.a.f13718u);
    }

    private void c(Canvas canvas) {
        int height = getHeight() / 2;
        float width = getWidth() / 2;
        float fCos = (this.f5636r * ((float) Math.cos(this.f5635q))) + width;
        float f6 = height;
        float fSin = (this.f5636r * ((float) Math.sin(this.f5635q))) + f6;
        this.f5629k.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f5627i, this.f5629k);
        double dSin = Math.sin(this.f5635q);
        double dCos = Math.cos(this.f5635q);
        this.f5629k.setStrokeWidth(this.f5631m);
        canvas.drawLine(width, f6, r1 + ((int) (dCos * d)), height + ((int) (d * dSin)), this.f5629k);
        canvas.drawCircle(width, f6, this.f5628j, this.f5629k);
    }

    private int e(float f6, float f7) {
        int degrees = ((int) Math.toDegrees(Math.atan2(f7 - (getHeight() / 2), f6 - (getWidth() / 2)))) + 90;
        return degrees < 0 ? degrees + 360 : degrees;
    }

    private Pair h(float f6) {
        float f7 = f();
        if (Math.abs(f7 - f6) > 180.0f) {
            if (f7 > 180.0f && f6 < 180.0f) {
                f6 += 360.0f;
            }
            if (f7 < 180.0f && f6 > 180.0f) {
                f7 += 360.0f;
            }
        }
        return new Pair(Float.valueOf(f7), Float.valueOf(f6));
    }

    private boolean i(float f6, float f7, boolean z5, boolean z6, boolean z7) {
        float fE = e(f6, f7);
        boolean z8 = false;
        boolean z9 = f() != fE;
        if (z6 && z9) {
            return true;
        }
        if (!z9 && !z5) {
            return false;
        }
        if (z7 && this.f5621c) {
            z8 = true;
        }
        m(fE, z8);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(float f6, boolean z5) {
        float f7 = f6 % 360.0f;
        this.f5632n = f7;
        this.f5635q = Math.toRadians(f7 - 90.0f);
        int height = getHeight() / 2;
        float width = (getWidth() / 2) + (this.f5636r * ((float) Math.cos(this.f5635q)));
        float fSin = height + (this.f5636r * ((float) Math.sin(this.f5635q)));
        RectF rectF = this.f5630l;
        int i6 = this.f5627i;
        rectF.set(width - i6, fSin - i6, width + i6, fSin + i6);
        Iterator it = this.f5626h.iterator();
        while (it.hasNext()) {
            ((d) it.next()).e(f7, z5);
        }
        invalidate();
    }

    public void b(d dVar) {
        this.f5626h.add(dVar);
    }

    public RectF d() {
        return this.f5630l;
    }

    public float f() {
        return this.f5632n;
    }

    public int g() {
        return this.f5627i;
    }

    public void j(boolean z5) {
        this.f5621c = z5;
    }

    public void k(int i6) {
        this.f5636r = i6;
        invalidate();
    }

    public void l(float f6) {
        m(f6, false);
    }

    public void m(float f6, boolean z5) {
        ValueAnimator valueAnimator = this.f5620b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z5) {
            n(f6, false);
            return;
        }
        Pair pairH = h(f6);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Float) pairH.first).floatValue(), ((Float) pairH.second).floatValue());
        this.f5620b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.f5620b.addUpdateListener(new a());
        this.f5620b.addListener(new b());
        this.f5620b.start();
    }

    public void o(c cVar) {
        this.f5634p = cVar;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        l(f());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5;
        boolean z6;
        boolean z7;
        c cVar;
        int actionMasked = motionEvent.getActionMasked();
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i6 = (int) (x5 - this.f5622d);
                int i7 = (int) (y5 - this.f5623e);
                this.f5624f = (i6 * i6) + (i7 * i7) > this.f5625g;
                boolean z8 = this.f5633o;
                z5 = actionMasked == 1;
                z6 = z8;
            } else {
                z5 = false;
                z6 = false;
            }
            z7 = false;
        } else {
            this.f5622d = x5;
            this.f5623e = y5;
            this.f5624f = true;
            this.f5633o = false;
            z5 = false;
            z6 = false;
            z7 = true;
        }
        boolean zI = i(x5, y5, z6, z7, z5) | this.f5633o;
        this.f5633o = zI;
        if (zI && z5 && (cVar = this.f5634p) != null) {
            cVar.c(e(x5, y5), this.f5624f);
        }
        return true;
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f5626h = new ArrayList();
        Paint paint = new Paint();
        this.f5629k = paint;
        this.f5630l = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.S0, i6, u2.i.f13848p);
        this.f5636r = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.U0, 0);
        this.f5627i = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.V0, 0);
        this.f5631m = getResources().getDimensionPixelSize(u2.c.f13737h);
        this.f5628j = r6.getDimensionPixelSize(u2.c.f13735f);
        int color = typedArrayObtainStyledAttributes.getColor(j.T0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        l(0.0f);
        this.f5625g = ViewConfiguration.get(context).getScaledTouchSlop();
        b0.u0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
