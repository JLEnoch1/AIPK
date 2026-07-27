package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import e0.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends ViewGroup {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5406e;

    public c(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f5405d = false;
        d(context, attributeSet);
    }

    private static int a(int i6, int i7, int i8) {
        return i7 != Integer.MIN_VALUE ? i7 != 1073741824 ? i8 : i6 : Math.min(i8, i6);
    }

    private void d(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, u2.j.f13954p1, 0, 0);
        this.f5403b = typedArrayObtainStyledAttributes.getDimensionPixelSize(u2.j.f13966r1, 0);
        this.f5404c = typedArrayObtainStyledAttributes.getDimensionPixelSize(u2.j.f13960q1, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public int b(View view) {
        Object tag = view.getTag(u2.e.N);
        if (tag instanceof Integer) {
            return ((Integer) tag).intValue();
        }
        return -1;
    }

    public boolean c() {
        return this.f5405d;
    }

    protected int getItemSpacing() {
        return this.f5404c;
    }

    protected int getLineSpacing() {
        return this.f5403b;
    }

    protected int getRowCount() {
        return this.f5406e;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        int iA;
        int iB;
        if (getChildCount() == 0) {
            this.f5406e = 0;
            return;
        }
        this.f5406e = 1;
        boolean z6 = b0.B(this) == 1;
        int paddingRight = z6 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z6 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i10 = (i8 - i6) - paddingLeft;
        int measuredWidth = paddingRight;
        int i11 = paddingTop;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(u2.e.N, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iB = e0.g.b(marginLayoutParams);
                    iA = e0.g.a(marginLayoutParams);
                } else {
                    iA = 0;
                    iB = 0;
                }
                int measuredWidth2 = measuredWidth + iB + childAt.getMeasuredWidth();
                if (!this.f5405d && measuredWidth2 > i10) {
                    i11 = this.f5403b + paddingTop;
                    this.f5406e++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(u2.e.N, Integer.valueOf(this.f5406e - 1));
                int i13 = measuredWidth + iB;
                int measuredWidth3 = childAt.getMeasuredWidth() + i13;
                int measuredHeight = childAt.getMeasuredHeight() + i11;
                if (z6) {
                    i13 = i10 - measuredWidth3;
                    measuredWidth3 = (i10 - measuredWidth) - iB;
                }
                childAt.layout(i13, i11, measuredWidth3, measuredHeight);
                measuredWidth += iB + iA + childAt.getMeasuredWidth() + this.f5404c;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        int paddingLeft;
        int size = View.MeasureSpec.getSize(i6);
        int mode = View.MeasureSpec.getMode(i6);
        int size2 = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i7);
        int i10 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft2 = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i10 - getPaddingRight();
        int i11 = paddingTop;
        int i12 = 0;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i6, i7);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i8 = marginLayoutParams.leftMargin + 0;
                    i9 = marginLayoutParams.rightMargin + 0;
                } else {
                    i8 = 0;
                    i9 = 0;
                }
                int i14 = paddingLeft2;
                if (paddingLeft2 + i8 + childAt.getMeasuredWidth() <= paddingRight || c()) {
                    paddingLeft = i14;
                } else {
                    paddingLeft = getPaddingLeft();
                    i11 = this.f5403b + paddingTop;
                }
                int measuredWidth = paddingLeft + i8 + childAt.getMeasuredWidth();
                int measuredHeight = i11 + childAt.getMeasuredHeight();
                if (measuredWidth > i12) {
                    i12 = measuredWidth;
                }
                paddingLeft2 = paddingLeft + i8 + i9 + childAt.getMeasuredWidth() + this.f5404c;
                if (i13 == getChildCount() - 1) {
                    i12 += i9;
                }
                paddingTop = measuredHeight;
            }
        }
        setMeasuredDimension(a(size, mode, i12 + getPaddingRight()), a(size2, mode2, paddingTop + getPaddingBottom()));
    }

    protected void setItemSpacing(int i6) {
        this.f5404c = i6;
    }

    protected void setLineSpacing(int i6) {
        this.f5403b = i6;
    }

    public void setSingleLine(boolean z5) {
        this.f5405d = z5;
    }
}
