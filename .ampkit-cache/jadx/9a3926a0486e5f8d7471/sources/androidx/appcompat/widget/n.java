package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f1009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a2 f1010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a2 f1011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a2 f1012d;

    public n(ImageView imageView) {
        this.f1009a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1012d == null) {
            this.f1012d = new a2();
        }
        a2 a2Var = this.f1012d;
        a2Var.a();
        ColorStateList colorStateListA = androidx.core.widget.f.a(this.f1009a);
        if (colorStateListA != null) {
            a2Var.f830d = true;
            a2Var.f827a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.f.b(this.f1009a);
        if (modeB != null) {
            a2Var.f829c = true;
            a2Var.f828b = modeB;
        }
        if (!a2Var.f830d && !a2Var.f829c) {
            return false;
        }
        j.i(drawable, a2Var, this.f1009a.getDrawableState());
        return true;
    }

    private boolean j() {
        int i6 = Build.VERSION.SDK_INT;
        return i6 > 21 ? this.f1010b != null : i6 == 21;
    }

    void b() {
        Drawable drawable = this.f1009a.getDrawable();
        if (drawable != null) {
            f1.b(drawable);
        }
        if (drawable != null) {
            if (j() && a(drawable)) {
                return;
            }
            a2 a2Var = this.f1011c;
            if (a2Var != null) {
                j.i(drawable, a2Var, this.f1009a.getDrawableState());
                return;
            }
            a2 a2Var2 = this.f1010b;
            if (a2Var2 != null) {
                j.i(drawable, a2Var2, this.f1009a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        a2 a2Var = this.f1011c;
        if (a2Var != null) {
            return a2Var.f827a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        a2 a2Var = this.f1011c;
        if (a2Var != null) {
            return a2Var.f828b;
        }
        return null;
    }

    boolean e() {
        return !(this.f1009a.getBackground() instanceof RippleDrawable);
    }

    public void f(AttributeSet attributeSet, int i6) {
        int iN;
        Context context = this.f1009a.getContext();
        int[] iArr = b.j.R;
        c2 c2VarV = c2.v(context, attributeSet, iArr, i6, 0);
        ImageView imageView = this.f1009a;
        e0.b0.j0(imageView, imageView.getContext(), iArr, attributeSet, c2VarV.r(), i6, 0);
        try {
            Drawable drawable = this.f1009a.getDrawable();
            if (drawable == null && (iN = c2VarV.n(b.j.S, -1)) != -1 && (drawable = e.b.d(this.f1009a.getContext(), iN)) != null) {
                this.f1009a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                f1.b(drawable);
            }
            int i7 = b.j.T;
            if (c2VarV.s(i7)) {
                androidx.core.widget.f.c(this.f1009a, c2VarV.c(i7));
            }
            int i8 = b.j.U;
            if (c2VarV.s(i8)) {
                androidx.core.widget.f.d(this.f1009a, f1.d(c2VarV.k(i8, -1), null));
            }
        } finally {
            c2VarV.w();
        }
    }

    public void g(int i6) {
        if (i6 != 0) {
            Drawable drawableD = e.b.d(this.f1009a.getContext(), i6);
            if (drawableD != null) {
                f1.b(drawableD);
            }
            this.f1009a.setImageDrawable(drawableD);
        } else {
            this.f1009a.setImageDrawable(null);
        }
        b();
    }

    void h(ColorStateList colorStateList) {
        if (this.f1011c == null) {
            this.f1011c = new a2();
        }
        a2 a2Var = this.f1011c;
        a2Var.f827a = colorStateList;
        a2Var.f830d = true;
        b();
    }

    void i(PorterDuff.Mode mode) {
        if (this.f1011c == null) {
            this.f1011c = new a2();
        }
        a2 a2Var = this.f1011c;
        a2Var.f828b = mode;
        a2Var.f829c = true;
        b();
    }
}
