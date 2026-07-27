package com.github.ybq.android.spinkit;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import defpackage.vn3;
import defpackage.yn3;

/* JADX INFO: loaded from: classes3.dex */
public class SpinKitView extends ProgressBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Style f9187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private vn3 f9189c;

    public SpinKitView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.SpinKitViewStyle);
    }

    private void a() {
        vn3 vn3VarA = yn3.a(this.f9187a);
        vn3VarA.u(this.f9188b);
        setIndeterminateDrawable(vn3VarA);
    }

    @Override // android.view.View
    public void onScreenStateChanged(int i) {
        vn3 vn3Var;
        super.onScreenStateChanged(i);
        if (i != 0 || (vn3Var = this.f9189c) == null) {
            return;
        }
        vn3Var.stop();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z && this.f9189c != null && getVisibility() == 0) {
            this.f9189c.start();
        }
    }

    public void setColor(int i) {
        this.f9188b = i;
        vn3 vn3Var = this.f9189c;
        if (vn3Var != null) {
            vn3Var.u(i);
        }
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (!(drawable instanceof vn3)) {
            throw new IllegalArgumentException("this d must be instanceof Sprite");
        }
        setIndeterminateDrawable((vn3) drawable);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        if (drawable instanceof vn3) {
            ((vn3) drawable).stop();
        }
    }

    public SpinKitView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, R.style.SpinKitView);
    }

    @Override // android.widget.ProgressBar
    public vn3 getIndeterminateDrawable() {
        return this.f9189c;
    }

    @TargetApi(21)
    public SpinKitView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SpinKitView, i, i2);
        this.f9187a = Style.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.SpinKitView_SpinKit_Style, 0)];
        this.f9188b = typedArrayObtainStyledAttributes.getColor(R.styleable.SpinKitView_SpinKit_Color, -1);
        typedArrayObtainStyledAttributes.recycle();
        a();
        setIndeterminate(true);
    }

    public void setIndeterminateDrawable(vn3 vn3Var) {
        super.setIndeterminateDrawable((Drawable) vn3Var);
        this.f9189c = vn3Var;
        if (vn3Var.c() == 0) {
            this.f9189c.u(this.f9188b);
        }
        onSizeChanged(getWidth(), getHeight(), getWidth(), getHeight());
        if (getVisibility() == 0) {
            this.f9189c.start();
        }
    }
}
