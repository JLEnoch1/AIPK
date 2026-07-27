package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import e0.b0;
import e0.v0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class b extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Rect f5011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Rect f5012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5014g;

    public b() {
        this.f5011d = new Rect();
        this.f5012e = new Rect();
        this.f5013f = 0;
    }

    private static int L(int i6) {
        if (i6 == 0) {
            return 8388659;
        }
        return i6;
    }

    @Override // com.google.android.material.appbar.c
    protected void F(CoordinatorLayout coordinatorLayout, View view, int i6) {
        int bottom;
        View viewG = G(coordinatorLayout.q(view));
        if (viewG != null) {
            CoordinatorLayout.e eVar = (CoordinatorLayout.e) view.getLayoutParams();
            Rect rect = this.f5011d;
            rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin, viewG.getBottom() + ((ViewGroup.MarginLayoutParams) eVar).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) eVar).rightMargin, ((coordinatorLayout.getHeight() + viewG.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
            v0 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
            if (lastWindowInsets != null && b0.y(coordinatorLayout) && !b0.y(view)) {
                rect.left += lastWindowInsets.g();
                rect.right -= lastWindowInsets.h();
            }
            Rect rect2 = this.f5012e;
            e0.d.a(L(eVar.f1532c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i6);
            int iH = H(viewG);
            view.layout(rect2.left, rect2.top - iH, rect2.right, rect2.bottom - iH);
            bottom = rect2.top - viewG.getBottom();
        } else {
            super.F(coordinatorLayout, view, i6);
            bottom = 0;
        }
        this.f5013f = bottom;
    }

    abstract View G(List list);

    final int H(View view) {
        if (this.f5014g == 0) {
            return 0;
        }
        float fI = I(view);
        int i6 = this.f5014g;
        return z.a.b((int) (fI * i6), 0, i6);
    }

    abstract float I(View view);

    int J(View view) {
        return view.getMeasuredHeight();
    }

    final int K() {
        return this.f5013f;
    }

    public final void M(int i6) {
        this.f5014g = i6;
    }

    protected boolean N() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean m(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8, int i9) {
        View viewG;
        v0 lastWindowInsets;
        int i10 = view.getLayoutParams().height;
        if ((i10 != -1 && i10 != -2) || (viewG = G(coordinatorLayout.q(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i8);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (b0.y(viewG) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.i() + lastWindowInsets.f();
        }
        int iJ = size + J(viewG);
        int measuredHeight = viewG.getMeasuredHeight();
        if (N()) {
            view.setTranslationY(-measuredHeight);
        } else {
            iJ -= measuredHeight;
        }
        coordinatorLayout.H(view, i6, i7, View.MeasureSpec.makeMeasureSpec(iJ, i10 == -1 ? 1073741824 : Integer.MIN_VALUE), i9);
        return true;
    }

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5011d = new Rect();
        this.f5012e = new Rect();
        this.f5013f = 0;
    }
}
