package me.relex.photodraweeview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.qk;
import defpackage.xi1;
import defpackage.y21;

/* JADX INFO: loaded from: classes5.dex */
public class PhotoDraweeView extends SimpleDraweeView implements IAttacher {
    private Attacher i;
    private boolean j;

    class a extends qk<xi1> {
        a() {
        }

        @Override // defpackage.qk, defpackage.s40
        public void b(String str, Throwable th) {
            super.b(str, th);
            PhotoDraweeView.this.j = false;
        }

        @Override // defpackage.qk, defpackage.s40
        public void f(String str, Throwable th) {
            super.f(str, th);
            PhotoDraweeView.this.j = false;
        }

        @Override // defpackage.qk, defpackage.s40
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(String str, xi1 xi1Var, Animatable animatable) {
            super.d(str, xi1Var, animatable);
            PhotoDraweeView.this.j = true;
            if (xi1Var != null) {
                PhotoDraweeView.this.update(xi1Var.getWidth(), xi1Var.getHeight());
            }
        }

        @Override // defpackage.qk, defpackage.s40
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void a(String str, xi1 xi1Var) {
            super.a(str, xi1Var);
            PhotoDraweeView.this.j = true;
            if (xi1Var != null) {
                PhotoDraweeView.this.update(xi1Var.getWidth(), xi1Var.getHeight());
            }
        }
    }

    public PhotoDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = true;
        n();
    }

    public Attacher getAttacher() {
        return this.i;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public float getMaximumScale() {
        return this.i.getMaximumScale();
    }

    @Override // me.relex.photodraweeview.IAttacher
    public float getMediumScale() {
        return this.i.getMediumScale();
    }

    @Override // me.relex.photodraweeview.IAttacher
    public float getMinimumScale() {
        return this.i.getMinimumScale();
    }

    @Override // me.relex.photodraweeview.IAttacher
    public OnPhotoTapListener getOnPhotoTapListener() {
        return this.i.getOnPhotoTapListener();
    }

    @Override // me.relex.photodraweeview.IAttacher
    public OnViewTapListener getOnViewTapListener() {
        return this.i.getOnViewTapListener();
    }

    @Override // me.relex.photodraweeview.IAttacher
    public float getScale() {
        return this.i.getScale();
    }

    protected void n() {
        Attacher attacher = this.i;
        if (attacher == null || attacher.n() == null) {
            this.i = new Attacher(this);
        }
    }

    public void o(Uri uri, @Nullable Context context) {
        this.j = false;
        setController(y21.d().w(context).a(uri).b(getController()).x(new a()).build());
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        n();
        super.onAttachedToWindow();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.i.r();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(@NonNull Canvas canvas) {
        int iSave = canvas.save();
        if (this.j) {
            canvas.concat(this.i.m());
        }
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setAllowParentInterceptOnEdge(boolean z) {
        this.i.setAllowParentInterceptOnEdge(z);
    }

    public void setEnableDraweeMatrix(boolean z) {
        this.j = z;
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setMaximumScale(float f) {
        this.i.setMaximumScale(f);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setMediumScale(float f) {
        this.i.setMediumScale(f);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setMinimumScale(float f) {
        this.i.setMinimumScale(f);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.i.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View, me.relex.photodraweeview.IAttacher
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.i.setOnLongClickListener(onLongClickListener);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOnPhotoTapListener(OnPhotoTapListener onPhotoTapListener) {
        this.i.setOnPhotoTapListener(onPhotoTapListener);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOnScaleChangeListener(OnScaleChangeListener onScaleChangeListener) {
        this.i.setOnScaleChangeListener(onScaleChangeListener);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOnViewTapListener(OnViewTapListener onViewTapListener) {
        this.i.setOnViewTapListener(onViewTapListener);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setOrientation(int i) {
        this.i.setOrientation(i);
    }

    public void setPhotoUri(Uri uri) {
        o(uri, null);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setScale(float f) {
        this.i.setScale(f);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setZoomTransitionDuration(long j) {
        this.i.setZoomTransitionDuration(j);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void update(int i, int i2) {
        this.i.update(i, i2);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setScale(float f, boolean z) {
        this.i.setScale(f, z);
    }

    @Override // me.relex.photodraweeview.IAttacher
    public void setScale(float f, float f2, float f3, boolean z) {
        this.i.setScale(f, f2, f3, z);
    }
}
