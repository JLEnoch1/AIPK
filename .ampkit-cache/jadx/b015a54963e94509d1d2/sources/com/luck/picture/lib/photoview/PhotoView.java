package com.luck.picture.lib.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.an2;
import defpackage.dn2;
import defpackage.en2;
import defpackage.gu2;
import defpackage.qm2;
import defpackage.rm2;
import defpackage.tm2;
import defpackage.zm2;

/* JADX INFO: loaded from: classes4.dex */
public class PhotoView extends AppCompatImageView {
    private gu2 g;
    private ImageView.ScaleType h;

    public PhotoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void init() {
        this.g = new gu2(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.h;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.h = null;
        }
    }

    public gu2 getAttacher() {
        return this.g;
    }

    public RectF getDisplayRect() {
        return this.g.B();
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.g.E();
    }

    public float getMaximumScale() {
        return this.g.H();
    }

    public float getMediumScale() {
        return this.g.I();
    }

    public float getMinimumScale() {
        return this.g.J();
    }

    public float getScale() {
        return this.g.K();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.g.L();
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.g.O(z);
    }

    @Override // android.widget.ImageView
    protected boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.g.update();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        gu2 gu2Var = this.g;
        if (gu2Var != null) {
            gu2Var.update();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        gu2 gu2Var = this.g;
        if (gu2Var != null) {
            gu2Var.update();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        gu2 gu2Var = this.g;
        if (gu2Var != null) {
            gu2Var.update();
        }
    }

    public void setMaximumScale(float f) {
        this.g.Q(f);
    }

    public void setMediumScale(float f) {
        this.g.R(f);
    }

    public void setMinimumScale(float f) {
        this.g.S(f);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.g.T(onClickListener);
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.g.U(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.g.V(onLongClickListener);
    }

    public void setOnMatrixChangeListener(qm2 qm2Var) {
        this.g.W(qm2Var);
    }

    public void setOnOutsidePhotoTapListener(rm2 rm2Var) {
        this.g.X(rm2Var);
    }

    public void setOnPhotoTapListener(tm2 tm2Var) {
        this.g.Y(tm2Var);
    }

    public void setOnScaleChangeListener(zm2 zm2Var) {
        this.g.Z(zm2Var);
    }

    public void setOnSingleFlingListener(an2 an2Var) {
        this.g.a0(an2Var);
    }

    public void setOnViewDragListener(dn2 dn2Var) {
        this.g.b0(dn2Var);
    }

    public void setOnViewTapListener(en2 en2Var) {
        this.g.c0(en2Var);
    }

    public void setRotationBy(float f) {
        this.g.d0(f);
    }

    public void setRotationTo(float f) {
        this.g.e0(f);
    }

    public void setScale(float f) {
        this.g.f0(f);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        gu2 gu2Var = this.g;
        if (gu2Var == null) {
            this.h = scaleType;
        } else {
            gu2Var.i0(scaleType);
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.g.j0(i);
    }

    public void setZoomable(boolean z) {
        this.g.k0(z);
    }

    public PhotoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }
}
