package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f942b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f943c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f944d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f945e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f946f;

    i(CompoundButton compoundButton) {
        this.f941a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.d.a(this.f941a);
        if (drawableA != null) {
            if (this.f944d || this.f945e) {
                Drawable drawableMutate = x.b.r(drawableA).mutate();
                if (this.f944d) {
                    x.b.o(drawableMutate, this.f942b);
                }
                if (this.f945e) {
                    x.b.p(drawableMutate, this.f943c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f941a.getDrawableState());
                }
                this.f941a.setButtonDrawable(drawableMutate);
            }
        }
    }

    int b(int i6) {
        return i6;
    }

    ColorStateList c() {
        return this.f942b;
    }

    PorterDuff.Mode d() {
        return this.f943c;
    }

    void e(AttributeSet attributeSet, int i6) {
        boolean z5;
        int iN;
        int iN2;
        Context context = this.f941a.getContext();
        int[] iArr = b.j.R0;
        c2 c2VarV = c2.v(context, attributeSet, iArr, i6, 0);
        CompoundButton compoundButton = this.f941a;
        e0.b0.j0(compoundButton, compoundButton.getContext(), iArr, attributeSet, c2VarV.r(), i6, 0);
        try {
            int i7 = b.j.T0;
            if (!c2VarV.s(i7) || (iN2 = c2VarV.n(i7, 0)) == 0) {
                z5 = false;
            } else {
                try {
                    CompoundButton compoundButton2 = this.f941a;
                    compoundButton2.setButtonDrawable(e.b.d(compoundButton2.getContext(), iN2));
                    z5 = true;
                } catch (Resources.NotFoundException unused) {
                    z5 = false;
                }
            }
            if (!z5) {
                int i8 = b.j.S0;
                if (c2VarV.s(i8) && (iN = c2VarV.n(i8, 0)) != 0) {
                    CompoundButton compoundButton3 = this.f941a;
                    compoundButton3.setButtonDrawable(e.b.d(compoundButton3.getContext(), iN));
                }
            }
            int i9 = b.j.U0;
            if (c2VarV.s(i9)) {
                androidx.core.widget.d.c(this.f941a, c2VarV.c(i9));
            }
            int i10 = b.j.V0;
            if (c2VarV.s(i10)) {
                androidx.core.widget.d.d(this.f941a, f1.d(c2VarV.k(i10, -1), null));
            }
        } finally {
            c2VarV.w();
        }
    }

    void f() {
        if (this.f946f) {
            this.f946f = false;
        } else {
            this.f946f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f942b = colorStateList;
        this.f944d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.f943c = mode;
        this.f945e = true;
        a();
    }
}
