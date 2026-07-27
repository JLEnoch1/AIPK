package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: loaded from: classes.dex */
class v extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f1079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f1081f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f1082g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1083h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1084i;

    v(SeekBar seekBar) {
        super(seekBar);
        this.f1081f = null;
        this.f1082g = null;
        this.f1083h = false;
        this.f1084i = false;
        this.f1079d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1080e;
        if (drawable != null) {
            if (this.f1083h || this.f1084i) {
                Drawable drawableR = x.b.r(drawable.mutate());
                this.f1080e = drawableR;
                if (this.f1083h) {
                    x.b.o(drawableR, this.f1081f);
                }
                if (this.f1084i) {
                    x.b.p(this.f1080e, this.f1082g);
                }
                if (this.f1080e.isStateful()) {
                    this.f1080e.setState(this.f1079d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.r
    void c(AttributeSet attributeSet, int i6) {
        super.c(attributeSet, i6);
        Context context = this.f1079d.getContext();
        int[] iArr = b.j.V;
        c2 c2VarV = c2.v(context, attributeSet, iArr, i6, 0);
        SeekBar seekBar = this.f1079d;
        e0.b0.j0(seekBar, seekBar.getContext(), iArr, attributeSet, c2VarV.r(), i6, 0);
        Drawable drawableH = c2VarV.h(b.j.W);
        if (drawableH != null) {
            this.f1079d.setThumb(drawableH);
        }
        j(c2VarV.g(b.j.X));
        int i7 = b.j.Z;
        if (c2VarV.s(i7)) {
            this.f1082g = f1.d(c2VarV.k(i7, -1), this.f1082g);
            this.f1084i = true;
        }
        int i8 = b.j.Y;
        if (c2VarV.s(i8)) {
            this.f1081f = c2VarV.c(i8);
            this.f1083h = true;
        }
        c2VarV.w();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1080e != null) {
            int max = this.f1079d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1080e.getIntrinsicWidth();
                int intrinsicHeight = this.f1080e.getIntrinsicHeight();
                int i6 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i7 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1080e.setBounds(-i6, -i7, i6, i7);
                float width = ((this.f1079d.getWidth() - this.f1079d.getPaddingLeft()) - this.f1079d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1079d.getPaddingLeft(), this.f1079d.getHeight() / 2);
                for (int i8 = 0; i8 <= max; i8++) {
                    this.f1080e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1080e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1079d.getDrawableState())) {
            this.f1079d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1080e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1080e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1080e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1079d);
            x.b.m(drawable, e0.b0.B(this.f1079d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1079d.getDrawableState());
            }
            f();
        }
        this.f1079d.invalidate();
    }
}
