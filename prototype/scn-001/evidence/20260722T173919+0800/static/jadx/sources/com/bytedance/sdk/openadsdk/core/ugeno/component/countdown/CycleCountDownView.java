package com.bytedance.sdk.openadsdk.core.ugeno.component.countdown;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.sdk.component.utils.kt;

/* JADX INFO: loaded from: classes3.dex */
public class CycleCountDownView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8171a;
    protected boolean ae;
    private float av;
    private Paint az;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8172c;
    private Bitmap ch;
    protected int cw;
    private String ed;
    private boolean f;
    protected float g;
    private final Rect gq;
    private String gx;
    private final Rect h;
    private AnimatorSet i;
    protected int j;
    private Paint jy;
    private ValueAnimator kt;
    private final RectF l;
    private final Rect la;
    protected int m;
    private ValueAnimator mi;
    protected int oq;
    private final Rect p;
    private boolean qv;
    protected float r;
    private final Rect rn;
    private boolean s;
    private boolean tj;
    protected float tl;
    private String uf;
    protected float up;
    private Bitmap v;
    private Paint vl;
    private ValueAnimator w;
    private float wq;
    private Paint ws;
    private Bitmap x;
    protected int xt;

    public CycleCountDownView(Context context) {
        super(context);
        this.j = Color.parseColor("#FFDA7B");
        this.xt = Color.parseColor("#4D000000");
        this.cw = Color.parseColor("#ffffff");
        this.m = 270;
        this.ae = false;
        this.tl = 5.0f;
        this.g = 0.0f;
        this.oq = 0;
        this.qv = false;
        this.av = 0.0f;
        this.tj = false;
        this.f = false;
        this.s = false;
        this.f8171a = false;
        this.l = new RectF();
        this.p = new Rect();
        this.h = new Rect();
        this.la = new Rect();
        this.gq = new Rect();
        this.rn = new Rect();
        this.wq = 1.0f;
        this.r = j(4.0f);
        this.up = j(34.0f);
        this.m %= 360;
        xt();
        cw();
        setBackgroundColor(-16711681);
    }

    private void cw() {
        this.v = kt.r(getContext(), "tt_reward_chest_gift2");
        this.x = kt.r(getContext(), "tt_reward_chest_gift_open2");
        this.ch = j(getContext(), "tt_reward_chest_btn_bg");
    }

    private ValueAnimator getArcAnim() {
        ValueAnimator valueAnimator = this.mi;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mi = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.av, this.wq);
        this.mi = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.mi.setDuration(1000L);
        this.mi.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.CycleCountDownView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                CycleCountDownView.this.av = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                CycleCountDownView.this.postInvalidate();
            }
        });
        return this.mi;
    }

    private int getMinLine() {
        return Math.min(getMeasuredHeight(), getMeasuredWidth());
    }

    private int r() {
        return (int) ((((this.r / 2.0f) + this.up) * 2.0f) + j(4.0f));
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        try {
            AnimatorSet animatorSet = this.i;
            if (animatorSet != null) {
                animatorSet.cancel();
                this.i = null;
            }
            ValueAnimator valueAnimator = this.kt;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.kt = null;
            }
            ValueAnimator valueAnimator2 = this.w;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.w = null;
            }
            ValueAnimator valueAnimator3 = this.mi;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                this.mi = null;
            }
            this.av = 1.0f;
            invalidate();
        } catch (Exception unused) {
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        j(canvas);
        cw(canvas);
        xt(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824) {
            size = r();
        }
        if (mode2 != 1073741824) {
            size2 = r();
        }
        j(size, size2);
        setMeasuredDimension(size, size2);
        RectF rectF = this.l;
        float f = this.up;
        rectF.left = -f;
        rectF.right = f;
        rectF.top = -f;
        rectF.bottom = f;
        Rect rect = this.p;
        rect.left = 0;
        rect.top = 0;
        Bitmap bitmap = this.v;
        rect.right = bitmap != null ? bitmap.getWidth() : 0;
        Rect rect2 = this.p;
        Bitmap bitmap2 = this.v;
        rect2.bottom = bitmap2 != null ? bitmap2.getHeight() : 0;
        Rect rect3 = this.h;
        rect3.left = 0;
        rect3.top = 0;
        Bitmap bitmap3 = this.x;
        rect3.right = bitmap3 != null ? bitmap3.getWidth() : 0;
        Rect rect4 = this.h;
        Bitmap bitmap4 = this.x;
        rect4.bottom = bitmap4 != null ? bitmap4.getHeight() : 0;
        int minLine = getMinLine();
        Rect rect5 = this.la;
        int i3 = -minLine;
        int i4 = i3 / 2;
        rect5.left = i4;
        rect5.top = i4;
        int i5 = minLine / 2;
        rect5.right = i5;
        rect5.bottom = i5;
        Rect rect6 = this.gq;
        rect6.left = 0;
        rect6.top = 0;
        rect6.right = this.ch.getWidth();
        this.gq.bottom = this.ch.getHeight();
        Rect rect7 = this.rn;
        rect7.left = i3 / 3;
        rect7.top = minLine / 8;
        int i6 = minLine / 3;
        rect7.right = i6;
        rect7.bottom = i6;
        this.ws.setTextSize(((i6 - r0) / 2) - xt(2.0f));
    }

    public void setBoxFinish(Bitmap bitmap) {
        this.x = bitmap;
        this.f8171a = true;
        Rect rect = this.h;
        rect.left = 0;
        rect.top = 0;
        rect.right = bitmap != null ? bitmap.getWidth() : 0;
        Rect rect2 = this.h;
        Bitmap bitmap2 = this.x;
        rect2.bottom = bitmap2 != null ? bitmap2.getHeight() : 0;
    }

    public void setBoxImage(Bitmap bitmap) {
        this.v = bitmap;
        this.s = true;
        Rect rect = this.p;
        rect.left = 0;
        rect.top = 0;
        rect.right = bitmap != null ? bitmap.getWidth() : 0;
        Rect rect2 = this.p;
        Bitmap bitmap2 = this.v;
        rect2.bottom = bitmap2 != null ? bitmap2.getHeight() : 0;
    }

    public void setCanSkip(boolean z) {
        this.qv = z;
    }

    private void xt() {
        Paint paint = new Paint(1);
        this.vl = paint;
        paint.setColor(this.j);
        this.vl.setStrokeWidth(this.r);
        this.vl.setAntiAlias(true);
        this.vl.setStrokeCap(Paint.Cap.ROUND);
        this.vl.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint(1);
        this.jy = paint2;
        paint2.setColor(this.xt);
        this.jy.setAntiAlias(true);
        this.jy.setStrokeWidth(this.r);
        this.jy.setStyle(Paint.Style.FILL);
        Paint paint3 = new Paint(1);
        this.ws = paint3;
        paint3.setColor(this.cw);
        this.ws.setTextAlign(Paint.Align.CENTER);
        Paint paint4 = new Paint(1);
        this.az = paint4;
        paint4.setFilterBitmap(true);
        this.az.setDither(true);
    }

    private void cw(Canvas canvas) {
        float f;
        canvas.save();
        float f2 = this.av * 360.0f;
        if (this.ae) {
            f = this.m - f2;
        } else {
            f = this.m;
        }
        canvas.drawCircle(0.0f, 0.0f, this.up, this.jy);
        canvas.drawArc(this.l, f, f2, false, this.vl);
        canvas.restore();
    }

    private void j(int i, int i2) {
        this.up = (Math.min(i, i2) / 2.0f) - this.r;
    }

    private void j(Canvas canvas) {
        Bitmap bitmap;
        canvas.save();
        boolean z = false;
        if (this.oq <= 0 && (bitmap = this.x) != null) {
            boolean z2 = this.s;
            if (!(z2 && this.f8171a) && (z2 || this.f8171a)) {
                bitmap = this.v;
            } else {
                z = true;
            }
        } else {
            bitmap = this.v;
        }
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, z ? this.h : this.p, this.la, this.az);
        }
        canvas.restore();
    }

    private float j(float f) {
        return TypedValue.applyDimension(1, f, getResources().getDisplayMetrics());
    }

    public void j() {
        AnimatorSet animatorSet = this.i;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.i.cancel();
            this.i = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.i = animatorSet2;
        animatorSet2.playTogether(getArcAnim());
        this.i.setInterpolator(new LinearInterpolator());
        this.i.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.CycleCountDownView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                CycleCountDownView.this.tj = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (CycleCountDownView.this.tj) {
                    CycleCountDownView.this.tj = false;
                } else {
                    CycleCountDownView.this.f = true;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        this.i.start();
    }

    private void xt(Canvas canvas) {
        String str;
        canvas.save();
        canvas.drawBitmap(this.ch, this.gq, this.rn, this.az);
        Paint.FontMetrics fontMetrics = this.ws.getFontMetrics();
        float f = (fontMetrics.bottom - fontMetrics.top) / 2.0f;
        if (TextUtils.isEmpty(this.gx)) {
            str = this.uf + this.oq + this.ed;
        } else if (this.oq <= 0) {
            str = this.gx;
        } else {
            str = this.uf + this.oq + this.ed;
        }
        if (this.qv) {
            str = str + "｜" + this.f8172c;
        }
        canvas.drawText(str, 0.0f, ((getMinLine() / 3.0f) - (getMinLine() / 9.0f)) + (f / 2.0f), this.ws);
        canvas.restore();
    }

    public void j(int i, int i2, int i3) {
        float f = i;
        this.tl = f;
        float f2 = i2;
        this.g = f2;
        this.oq = i3;
        this.wq = f2 / f;
        j();
    }

    private Bitmap j(Context context, String str) {
        Drawable drawableCw = kt.cw(context, str);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableCw.getIntrinsicWidth(), drawableCw.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableCw.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawableCw.draw(canvas);
        return bitmapCreateBitmap;
    }

    private float xt(float f) {
        return TypedValue.applyDimension(2, f, getResources().getDisplayMetrics());
    }

    public void j(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        this.uf = str;
        this.ed = TextUtils.isEmpty(str2) ? "" : str2;
        if (TextUtils.isEmpty(str3)) {
            str3 = "跳过";
        }
        this.f8172c = str3;
        if (TextUtils.isEmpty(str2)) {
            str4 = "";
        }
        this.gx = str4;
    }
}
