package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.facebook.drawee.view.a;
import defpackage.ql2;
import defpackage.wl0;
import defpackage.xl0;
import defpackage.yl0;
import defpackage.z21;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class DraweeView<DH extends xl0> extends ImageView {
    private static boolean f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.C0412a f9066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f9067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private yl0<DH> f9068c;
    private boolean d;
    private boolean e;

    public DraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9066a = new a.C0412a();
        this.f9067b = 0.0f;
        this.d = false;
        this.e = false;
        c(context);
    }

    private void c(Context context) {
        boolean zD;
        try {
            if (z21.d()) {
                z21.a("DraweeView#init");
            }
            if (this.d) {
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            boolean z = true;
            this.d = true;
            this.f9068c = yl0.d(null, context);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                if (z21.d()) {
                    z21.b();
                    return;
                }
                return;
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!f || context.getApplicationInfo().targetSdkVersion < 24) {
                z = false;
            }
            this.e = z;
            if (z21.d()) {
                z21.b();
            }
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    private void d() {
        Drawable drawable;
        if (!this.e || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z) {
        f = z;
    }

    protected void a() {
        this.f9068c.j();
    }

    protected void b() {
        this.f9068c.k();
    }

    protected void e() {
        a();
    }

    protected void f() {
        b();
    }

    public float getAspectRatio() {
        return this.f9067b;
    }

    @Nullable
    public wl0 getController() {
        return this.f9068c.f();
    }

    public DH getHierarchy() {
        return (DH) this.f9068c.g();
    }

    @Nullable
    public Drawable getTopLevelDrawable() {
        return this.f9068c.h();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
        e();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d();
        f();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        d();
        e();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        a.C0412a c0412a = this.f9066a;
        c0412a.f9069a = i;
        c0412a.f9070b = i2;
        a.b(c0412a, this.f9067b, getLayoutParams(), getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
        a.C0412a c0412a2 = this.f9066a;
        super.onMeasure(c0412a2.f9069a, c0412a2.f9070b);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        d();
        f();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f9068c.l(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        d();
    }

    public void setAspectRatio(float f2) {
        if (f2 == this.f9067b) {
            return;
        }
        this.f9067b = f2;
        requestLayout();
    }

    public void setController(@Nullable wl0 wl0Var) {
        this.f9068c.n(wl0Var);
        super.setImageDrawable(this.f9068c.h());
    }

    public void setHierarchy(DH dh) {
        this.f9068c.o(dh);
        super.setImageDrawable(this.f9068c.h());
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        c(getContext());
        this.f9068c.n(null);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        c(getContext());
        this.f9068c.n(null);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i) {
        c(getContext());
        this.f9068c.n(null);
        super.setImageResource(i);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        c(getContext());
        this.f9068c.n(null);
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z) {
        this.e = z;
    }

    @Override // android.view.View
    public String toString() {
        ql2.b bVarD = ql2.d(this);
        yl0<DH> yl0Var = this.f9068c;
        return bVarD.b("holder", yl0Var != null ? yl0Var.toString() : "<no holder set>").toString();
    }
}
