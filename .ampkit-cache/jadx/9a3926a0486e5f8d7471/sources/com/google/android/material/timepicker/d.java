package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import e0.b0;
import u2.j;

/* JADX INFO: loaded from: classes.dex */
abstract class d extends ConstraintLayout {
    private h3.g A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Runnable f5668y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f5669z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.x();
        }
    }

    public d(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        LayoutInflater.from(context).inflate(u2.g.f13796g, this);
        b0.o0(this, t());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.f14010y3, i6, 0);
        this.f5669z = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f14016z3, 0);
        this.f5668y = new a();
        typedArrayObtainStyledAttributes.recycle();
    }

    private Drawable t() {
        h3.g gVar = new h3.g();
        this.A = gVar;
        gVar.S(new h3.i(0.5f));
        this.A.U(ColorStateList.valueOf(-1));
        return this.A;
    }

    private static boolean w(View view) {
        return "skip".equals(view.getTag());
    }

    private void y() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.f5668y);
            handler.post(this.f5668y);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i6, layoutParams);
        if (view.getId() == -1) {
            view.setId(b0.k());
        }
        y();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        x();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        y();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        this.A.U(ColorStateList.valueOf(i6));
    }

    public int u() {
        return this.f5669z;
    }

    public void v(int i6) {
        this.f5669z = i6;
        x();
    }

    protected void x() {
        int childCount = getChildCount();
        int i6 = 1;
        for (int i7 = 0; i7 < childCount; i7++) {
            if (w(getChildAt(i7))) {
                i6++;
            }
        }
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.g(this);
        float f6 = 0.0f;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            int id = childAt.getId();
            int i9 = u2.e.f13764b;
            if (id != i9 && !w(childAt)) {
                dVar.h(childAt.getId(), i9, this.f5669z, f6);
                f6 += 360.0f / (childCount - i6);
            }
        }
        dVar.c(this);
    }
}
