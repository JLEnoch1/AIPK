package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import e0.b0;
import u2.j;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f5446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f5447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5449e;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.V3);
        this.f5448d = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.W3, -1);
        this.f5449e = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f13876d4, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    private static void a(View view, int i6, int i7) {
        if (b0.T(view)) {
            b0.x0(view, b0.G(view), i6, b0.F(view), i7);
        } else {
            view.setPadding(view.getPaddingLeft(), i6, view.getPaddingRight(), i7);
        }
    }

    private boolean b(int i6, int i7, int i8) {
        boolean z5;
        if (i6 != getOrientation()) {
            setOrientation(i6);
            z5 = true;
        } else {
            z5 = false;
        }
        if (this.f5446b.getPaddingTop() == i7 && this.f5446b.getPaddingBottom() == i8) {
            return z5;
        }
        a(this.f5446b, i7, i8);
        return true;
    }

    public Button getActionView() {
        return this.f5447c;
    }

    public TextView getMessageView() {
        return this.f5446b;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f5446b = (TextView) findViewById(u2.e.Q);
        this.f5447c = (Button) findViewById(u2.e.P);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f5448d > 0) {
            int measuredWidth = getMeasuredWidth();
            int i8 = this.f5448d;
            if (measuredWidth > i8) {
                i6 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                super.onMeasure(i6, i7);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(u2.c.f13733d);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(u2.c.f13732c);
        boolean z5 = false;
        boolean z6 = this.f5446b.getLayout().getLineCount() > 1;
        if (!z6 || this.f5449e <= 0 || this.f5447c.getMeasuredWidth() <= this.f5449e) {
            if (!z6) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (b(0, dimensionPixelSize, dimensionPixelSize)) {
                z5 = true;
            }
        } else if (b(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
        }
        if (z5) {
            super.onMeasure(i6, i7);
        }
    }

    public void setMaxInlineActionWidth(int i6) {
        this.f5449e = i6;
    }
}
