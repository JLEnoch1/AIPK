package defpackage;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class z11 extends Drawable implements Drawable.Callback, zz3, yz3, jl0 {
    private static final Matrix d = new Matrix();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private Drawable f28590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kl0 f28591b = new kl0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected zz3 f28592c;

    public z11(@Nullable Drawable drawable) {
        this.f28590a = drawable;
        tl0.d(drawable, this, this);
    }

    public void c(Matrix matrix) {
        m(matrix);
    }

    @Override // defpackage.jl0
    public Drawable d(@Nullable Drawable drawable) {
        return o(drawable);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f28590a;
        if (drawable != null) {
            drawable.draw(canvas);
        }
    }

    @Override // defpackage.yz3
    public void g(zz3 zz3Var) {
        this.f28592c = zz3Var;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable.ConstantState getConstantState() {
        Drawable drawable = this.f28590a;
        return drawable == null ? super.getConstantState() : drawable.getConstantState();
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public Drawable getCurrent() {
        return this.f28590a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f28590a;
        return drawable == null ? super.getIntrinsicHeight() : drawable.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f28590a;
        return drawable == null ? super.getIntrinsicWidth() : drawable.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f28590a;
        if (drawable == null) {
            return 0;
        }
        return drawable.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Drawable drawable = this.f28590a;
        return drawable == null ? super.getPadding(rect) : drawable.getPadding(rect);
    }

    @Override // defpackage.zz3
    public void i(RectF rectF) {
        zz3 zz3Var = this.f28592c;
        if (zz3Var != null) {
            zz3Var.i(rectF);
        } else {
            rectF.set(getBounds());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f28590a;
        if (drawable == null) {
            return false;
        }
        return drawable.isStateful();
    }

    @Override // defpackage.jl0
    @Nullable
    public Drawable j() {
        return getCurrent();
    }

    protected void m(Matrix matrix) {
        zz3 zz3Var = this.f28592c;
        if (zz3Var != null) {
            zz3Var.c(matrix);
        } else {
            matrix.reset();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f28590a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    public void n(RectF rectF) {
        Matrix matrix = d;
        m(matrix);
        rectF.set(getBounds());
        matrix.mapRect(rectF);
    }

    @Nullable
    public Drawable o(@Nullable Drawable drawable) {
        Drawable drawableP = p(drawable);
        invalidateSelf();
        return drawableP;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f28590a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i) {
        Drawable drawable = this.f28590a;
        return drawable == null ? super.onLevelChange(i) : drawable.setLevel(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f28590a;
        return drawable == null ? super.onStateChange(iArr) : drawable.setState(iArr);
    }

    @Nullable
    protected Drawable p(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f28590a;
        tl0.d(drawable2, null, null);
        tl0.d(drawable, null, null);
        tl0.e(drawable, this.f28591b);
        tl0.a(drawable, this);
        tl0.d(drawable, this, this);
        this.f28590a = drawable;
        return drawable2;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        scheduleSelf(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.f28591b.b(i);
        Drawable drawable = this.f28590a;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f28591b.c(colorFilter);
        Drawable drawable = this.f28590a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        this.f28591b.d(z);
        Drawable drawable = this.f28590a;
        if (drawable != null) {
            drawable.setDither(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.f28591b.e(z);
        Drawable drawable = this.f28590a;
        if (drawable != null) {
            drawable.setFilterBitmap(z);
        }
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void setHotspot(float f, float f2) {
        Drawable drawable = this.f28590a;
        if (drawable != null) {
            drawable.setHotspot(f, f2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        Drawable drawable = this.f28590a;
        return drawable == null ? visible : drawable.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }
}
