package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.internal.l;
import e0.b0;
import u2.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends FrameLayout {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final View.OnTouchListener f5450g = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f5452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f5453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ColorStateList f5454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PorterDuff.Mode f5455f;

    static class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    protected d(Context context, AttributeSet attributeSet) {
        super(i3.a.c(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, j.V3);
        if (typedArrayObtainStyledAttributes.hasValue(j.f13869c4)) {
            b0.s0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(r1, 0));
        }
        this.f5451b = typedArrayObtainStyledAttributes.getInt(j.Y3, 0);
        this.f5452c = typedArrayObtainStyledAttributes.getFloat(j.Z3, 1.0f);
        setBackgroundTintList(e3.c.a(context2, typedArrayObtainStyledAttributes, j.f13855a4));
        setBackgroundTintMode(l.e(typedArrayObtainStyledAttributes.getInt(j.f13862b4, -1), PorterDuff.Mode.SRC_IN));
        this.f5453d = typedArrayObtainStyledAttributes.getFloat(j.X3, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f5450g);
        setFocusable(true);
        if (getBackground() == null) {
            b0.o0(this, a());
        }
    }

    private Drawable a() {
        float dimension = getResources().getDimension(u2.c.L);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(y2.a.h(this, u2.a.f13709l, u2.a.f13706i, getBackgroundOverlayColorAlpha()));
        if (this.f5454e == null) {
            return x.b.r(gradientDrawable);
        }
        Drawable drawableR = x.b.r(gradientDrawable);
        x.b.o(drawableR, this.f5454e);
        return drawableR;
    }

    float getActionTextColorAlpha() {
        return this.f5453d;
    }

    int getAnimationMode() {
        return this.f5451b;
    }

    float getBackgroundOverlayColorAlpha() {
        return this.f5452c;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b0.i0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
    }

    void setAnimationMode(int i6) {
        this.f5451b = i6;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f5454e != null) {
            drawable = x.b.r(drawable.mutate());
            x.b.o(drawable, this.f5454e);
            x.b.p(drawable, this.f5455f);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f5454e = colorStateList;
        if (getBackground() != null) {
            Drawable drawableR = x.b.r(getBackground().mutate());
            x.b.o(drawableR, colorStateList);
            x.b.p(drawableR, this.f5455f);
            if (drawableR != getBackground()) {
                super.setBackgroundDrawable(drawableR);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f5455f = mode;
        if (getBackground() != null) {
            Drawable drawableR = x.b.r(getBackground().mutate());
            x.b.p(drawableR, mode);
            if (drawableR != getBackground()) {
                super.setBackgroundDrawable(drawableR);
            }
        }
    }

    void setOnAttachStateChangeListener(b bVar) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f5450g);
        super.setOnClickListener(onClickListener);
    }

    void setOnLayoutChangeListener(c cVar) {
    }
}
