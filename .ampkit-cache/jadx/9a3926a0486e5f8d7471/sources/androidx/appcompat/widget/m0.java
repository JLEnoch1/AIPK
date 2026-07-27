package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Locale;
import v.f;

/* JADX INFO: loaded from: classes.dex */
class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a2 f993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a2 f994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a2 f995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a2 f996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a2 f997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a2 f998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a2 f999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final z0 f1000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1001j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1002k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Typeface f1003l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f1004m;

    class a extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f1005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1006b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WeakReference f1007c;

        a(int i6, int i7, WeakReference weakReference) {
            this.f1005a = i6;
            this.f1006b = i7;
            this.f1007c = weakReference;
        }

        @Override // v.f.a
        public void d(int i6) {
        }

        @Override // v.f.a
        public void e(Typeface typeface) {
            int i6;
            if (Build.VERSION.SDK_INT >= 28 && (i6 = this.f1005a) != -1) {
                typeface = Typeface.create(typeface, i6, (this.f1006b & 2) != 0);
            }
            m0.this.n(this.f1007c, typeface);
        }
    }

    m0(TextView textView) {
        this.f992a = textView;
        this.f1000i = new z0(textView);
    }

    private void A(int i6, float f6) {
        this.f1000i.v(i6, f6);
    }

    private void B(Context context, c2 c2Var) {
        String strO;
        Typeface typefaceCreate;
        Typeface typeface;
        this.f1001j = c2Var.k(b.j.M2, this.f1001j);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 28) {
            int iK = c2Var.k(b.j.R2, -1);
            this.f1002k = iK;
            if (iK != -1) {
                this.f1001j = (this.f1001j & 2) | 0;
            }
        }
        int i7 = b.j.Q2;
        if (!c2Var.s(i7) && !c2Var.s(b.j.S2)) {
            int i8 = b.j.L2;
            if (c2Var.s(i8)) {
                this.f1004m = false;
                int iK2 = c2Var.k(i8, 1);
                if (iK2 == 1) {
                    typeface = Typeface.SANS_SERIF;
                } else if (iK2 == 2) {
                    typeface = Typeface.SERIF;
                } else if (iK2 != 3) {
                    return;
                } else {
                    typeface = Typeface.MONOSPACE;
                }
                this.f1003l = typeface;
                return;
            }
            return;
        }
        this.f1003l = null;
        int i9 = b.j.S2;
        if (c2Var.s(i9)) {
            i7 = i9;
        }
        int i10 = this.f1002k;
        int i11 = this.f1001j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceJ = c2Var.j(i7, this.f1001j, new a(i10, i11, new WeakReference(this.f992a)));
                if (typefaceJ != null) {
                    if (i6 >= 28 && this.f1002k != -1) {
                        typefaceJ = Typeface.create(Typeface.create(typefaceJ, 0), this.f1002k, (this.f1001j & 2) != 0);
                    }
                    this.f1003l = typefaceJ;
                }
                this.f1004m = this.f1003l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1003l != null || (strO = c2Var.o(i7)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1002k == -1) {
            typefaceCreate = Typeface.create(strO, this.f1001j);
        } else {
            typefaceCreate = Typeface.create(Typeface.create(strO, 0), this.f1002k, (this.f1001j & 2) != 0);
        }
        this.f1003l = typefaceCreate;
    }

    private void a(Drawable drawable, a2 a2Var) {
        if (drawable == null || a2Var == null) {
            return;
        }
        j.i(drawable, a2Var, this.f992a.getDrawableState());
    }

    private static a2 d(Context context, j jVar, int i6) {
        ColorStateList colorStateListF = jVar.f(context, i6);
        if (colorStateListF == null) {
            return null;
        }
        a2 a2Var = new a2();
        a2Var.f830d = true;
        a2Var.f827a = colorStateListF;
        return a2Var;
    }

    private void x(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f992a.getCompoundDrawablesRelative();
            TextView textView = this.f992a;
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f992a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            TextView textView2 = this.f992a;
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            Drawable drawable8 = compoundDrawablesRelative2[2];
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            textView2.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, drawable8, drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f992a.getCompoundDrawables();
        TextView textView3 = this.f992a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView3.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void y() {
        a2 a2Var = this.f999h;
        this.f993b = a2Var;
        this.f994c = a2Var;
        this.f995d = a2Var;
        this.f996e = a2Var;
        this.f997f = a2Var;
        this.f998g = a2Var;
    }

    void b() {
        if (this.f993b != null || this.f994c != null || this.f995d != null || this.f996e != null) {
            Drawable[] compoundDrawables = this.f992a.getCompoundDrawables();
            a(compoundDrawables[0], this.f993b);
            a(compoundDrawables[1], this.f994c);
            a(compoundDrawables[2], this.f995d);
            a(compoundDrawables[3], this.f996e);
        }
        if (this.f997f == null && this.f998g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f992a.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f997f);
        a(compoundDrawablesRelative[2], this.f998g);
    }

    void c() {
        this.f1000i.a();
    }

    int e() {
        return this.f1000i.h();
    }

    int f() {
        return this.f1000i.i();
    }

    int g() {
        return this.f1000i.j();
    }

    int[] h() {
        return this.f1000i.k();
    }

    int i() {
        return this.f1000i.l();
    }

    ColorStateList j() {
        a2 a2Var = this.f999h;
        if (a2Var != null) {
            return a2Var.f827a;
        }
        return null;
    }

    PorterDuff.Mode k() {
        a2 a2Var = this.f999h;
        if (a2Var != null) {
            return a2Var.f828b;
        }
        return null;
    }

    boolean l() {
        return this.f1000i.p();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void m(AttributeSet attributeSet, int i6) {
        String strO;
        ColorStateList colorStateListC;
        String strO2;
        boolean zA;
        ColorStateList colorStateListC2;
        ColorStateList colorStateListC3;
        boolean z5;
        String str;
        int i7;
        String strO3;
        j jVar;
        int i8;
        Context context = this.f992a.getContext();
        j jVarB = j.b();
        int[] iArr = b.j.f2841a0;
        c2 c2VarV = c2.v(context, attributeSet, iArr, i6, 0);
        TextView textView = this.f992a;
        e0.b0.j0(textView, textView.getContext(), iArr, attributeSet, c2VarV.r(), i6, 0);
        int iN = c2VarV.n(b.j.f2846b0, -1);
        int i9 = b.j.f2861e0;
        if (c2VarV.s(i9)) {
            this.f993b = d(context, jVarB, c2VarV.n(i9, 0));
        }
        int i10 = b.j.f2851c0;
        if (c2VarV.s(i10)) {
            this.f994c = d(context, jVarB, c2VarV.n(i10, 0));
        }
        int i11 = b.j.f2866f0;
        if (c2VarV.s(i11)) {
            this.f995d = d(context, jVarB, c2VarV.n(i11, 0));
        }
        int i12 = b.j.f2856d0;
        if (c2VarV.s(i12)) {
            this.f996e = d(context, jVarB, c2VarV.n(i12, 0));
        }
        int i13 = Build.VERSION.SDK_INT;
        int i14 = b.j.f2871g0;
        if (c2VarV.s(i14)) {
            this.f997f = d(context, jVarB, c2VarV.n(i14, 0));
        }
        int i15 = b.j.f2876h0;
        if (c2VarV.s(i15)) {
            this.f998g = d(context, jVarB, c2VarV.n(i15, 0));
        }
        c2VarV.w();
        boolean z6 = this.f992a.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iN != -1) {
            c2 c2VarT = c2.t(context, iN, b.j.J2);
            if (!z6) {
                int i16 = b.j.U2;
                if (c2VarT.s(i16)) {
                    zA = c2VarT.a(i16, false);
                    z5 = true;
                } else {
                    zA = false;
                    z5 = false;
                }
                B(context, c2VarT);
                if (i13 < 23) {
                    int i17 = b.j.N2;
                    colorStateListC = c2VarT.s(i17) ? c2VarT.c(i17) : null;
                    int i18 = b.j.O2;
                    colorStateListC2 = c2VarT.s(i18) ? c2VarT.c(i18) : null;
                    int i19 = b.j.P2;
                    colorStateListC3 = c2VarT.s(i19) ? c2VarT.c(i19) : null;
                    int i20 = b.j.V2;
                    strO2 = !c2VarT.s(i20) ? c2VarT.o(i20) : null;
                    if (i13 < 26) {
                        int i21 = b.j.T2;
                        strO = c2VarT.s(i21) ? c2VarT.o(i21) : null;
                        c2VarT.w();
                    }
                } else {
                    colorStateListC = null;
                    colorStateListC2 = null;
                }
                int i202 = b.j.V2;
                if (!c2VarT.s(i202)) {
                }
                if (i13 < 26) {
                }
            }
        } else {
            strO = null;
            colorStateListC = null;
            strO2 = null;
            zA = false;
            colorStateListC2 = null;
            colorStateListC3 = null;
            z5 = false;
        }
        c2 c2VarV2 = c2.v(context, attributeSet, b.j.J2, i6, 0);
        if (!z6) {
            int i22 = b.j.U2;
            if (c2VarV2.s(i22)) {
                str = strO;
                zA = c2VarV2.a(i22, false);
                i7 = 23;
                z5 = true;
            } else {
                str = strO;
                i7 = 23;
            }
        }
        if (i13 < i7) {
            int i23 = b.j.N2;
            if (c2VarV2.s(i23)) {
                colorStateListC = c2VarV2.c(i23);
            }
            int i24 = b.j.O2;
            if (c2VarV2.s(i24)) {
                colorStateListC2 = c2VarV2.c(i24);
            }
            int i25 = b.j.P2;
            if (c2VarV2.s(i25)) {
                colorStateListC3 = c2VarV2.c(i25);
            }
        }
        int i26 = b.j.V2;
        if (c2VarV2.s(i26)) {
            strO2 = c2VarV2.o(i26);
        }
        if (i13 >= 26) {
            int i27 = b.j.T2;
            strO3 = c2VarV2.s(i27) ? c2VarV2.o(i27) : str;
        }
        if (i13 >= 28) {
            int i28 = b.j.K2;
            if (c2VarV2.s(i28)) {
                jVar = jVarB;
                if (c2VarV2.f(i28, -1) == 0) {
                    this.f992a.setTextSize(0, 0.0f);
                }
            } else {
                jVar = jVarB;
            }
        }
        B(context, c2VarV2);
        c2VarV2.w();
        if (colorStateListC != null) {
            this.f992a.setTextColor(colorStateListC);
        }
        if (colorStateListC2 != null) {
            this.f992a.setHintTextColor(colorStateListC2);
        }
        if (colorStateListC3 != null) {
            this.f992a.setLinkTextColor(colorStateListC3);
        }
        if (!z6 && z5) {
            r(zA);
        }
        Typeface typeface = this.f1003l;
        if (typeface != null) {
            if (this.f1002k == -1) {
                this.f992a.setTypeface(typeface, this.f1001j);
            } else {
                this.f992a.setTypeface(typeface);
            }
        }
        if (strO3 != null) {
            this.f992a.setFontVariationSettings(strO3);
        }
        if (strO2 != null) {
            if (i13 >= 24) {
                this.f992a.setTextLocales(LocaleList.forLanguageTags(strO2));
            } else {
                this.f992a.setTextLocale(Locale.forLanguageTag(strO2.substring(0, strO2.indexOf(44))));
            }
        }
        this.f1000i.q(attributeSet, i6);
        if (androidx.core.widget.b.f1665a && this.f1000i.l() != 0) {
            int[] iArrK = this.f1000i.k();
            if (iArrK.length > 0) {
                if (this.f992a.getAutoSizeStepGranularity() != -1.0f) {
                    this.f992a.setAutoSizeTextTypeUniformWithConfiguration(this.f1000i.i(), this.f1000i.h(), this.f1000i.j(), 0);
                } else {
                    this.f992a.setAutoSizeTextTypeUniformWithPresetSizes(iArrK, 0);
                }
            }
        }
        c2 c2VarU = c2.u(context, attributeSet, b.j.f2881i0);
        int iN2 = c2VarU.n(b.j.f2921q0, -1);
        j jVar2 = jVar;
        Drawable drawableC = iN2 != -1 ? jVar2.c(context, iN2) : null;
        int iN3 = c2VarU.n(b.j.f2946v0, -1);
        Drawable drawableC2 = iN3 != -1 ? jVar2.c(context, iN3) : null;
        int iN4 = c2VarU.n(b.j.f2926r0, -1);
        Drawable drawableC3 = iN4 != -1 ? jVar2.c(context, iN4) : null;
        int iN5 = c2VarU.n(b.j.f2911o0, -1);
        Drawable drawableC4 = iN5 != -1 ? jVar2.c(context, iN5) : null;
        int iN6 = c2VarU.n(b.j.f2931s0, -1);
        Drawable drawableC5 = iN6 != -1 ? jVar2.c(context, iN6) : null;
        int iN7 = c2VarU.n(b.j.f2916p0, -1);
        x(drawableC, drawableC2, drawableC3, drawableC4, drawableC5, iN7 != -1 ? jVar2.c(context, iN7) : null);
        int i29 = b.j.f2936t0;
        if (c2VarU.s(i29)) {
            androidx.core.widget.v.g(this.f992a, c2VarU.c(i29));
        }
        int i30 = b.j.f2941u0;
        if (c2VarU.s(i30)) {
            i8 = -1;
            androidx.core.widget.v.h(this.f992a, f1.d(c2VarU.k(i30, -1), null));
        } else {
            i8 = -1;
        }
        int iF = c2VarU.f(b.j.f2951w0, i8);
        int iF2 = c2VarU.f(b.j.f2956x0, i8);
        int iF3 = c2VarU.f(b.j.f2961y0, i8);
        c2VarU.w();
        if (iF != i8) {
            androidx.core.widget.v.j(this.f992a, iF);
        }
        if (iF2 != i8) {
            androidx.core.widget.v.k(this.f992a, iF2);
        }
        if (iF3 != i8) {
            androidx.core.widget.v.l(this.f992a, iF3);
        }
    }

    void n(WeakReference weakReference, Typeface typeface) {
        if (this.f1004m) {
            this.f1003l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, this.f1001j);
            }
        }
    }

    void o(boolean z5, int i6, int i7, int i8, int i9) {
        if (androidx.core.widget.b.f1665a) {
            return;
        }
        c();
    }

    void p() {
        b();
    }

    void q(Context context, int i6) {
        String strO;
        ColorStateList colorStateListC;
        c2 c2VarT = c2.t(context, i6, b.j.J2);
        int i7 = b.j.U2;
        if (c2VarT.s(i7)) {
            r(c2VarT.a(i7, false));
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 23) {
            int i9 = b.j.N2;
            if (c2VarT.s(i9) && (colorStateListC = c2VarT.c(i9)) != null) {
                this.f992a.setTextColor(colorStateListC);
            }
        }
        int i10 = b.j.K2;
        if (c2VarT.s(i10) && c2VarT.f(i10, -1) == 0) {
            this.f992a.setTextSize(0, 0.0f);
        }
        B(context, c2VarT);
        if (i8 >= 26) {
            int i11 = b.j.T2;
            if (c2VarT.s(i11) && (strO = c2VarT.o(i11)) != null) {
                this.f992a.setFontVariationSettings(strO);
            }
        }
        c2VarT.w();
        Typeface typeface = this.f1003l;
        if (typeface != null) {
            this.f992a.setTypeface(typeface, this.f1001j);
        }
    }

    void r(boolean z5) {
        this.f992a.setAllCaps(z5);
    }

    void s(int i6, int i7, int i8, int i9) {
        this.f1000i.r(i6, i7, i8, i9);
    }

    void t(int[] iArr, int i6) {
        this.f1000i.s(iArr, i6);
    }

    void u(int i6) {
        this.f1000i.t(i6);
    }

    void v(ColorStateList colorStateList) {
        if (this.f999h == null) {
            this.f999h = new a2();
        }
        a2 a2Var = this.f999h;
        a2Var.f827a = colorStateList;
        a2Var.f830d = colorStateList != null;
        y();
    }

    void w(PorterDuff.Mode mode) {
        if (this.f999h == null) {
            this.f999h = new a2();
        }
        a2 a2Var = this.f999h;
        a2Var.f828b = mode;
        a2Var.f829c = mode != null;
        y();
    }

    void z(int i6, float f6) {
        if (androidx.core.widget.b.f1665a || l()) {
            return;
        }
        A(i6, f6);
    }
}
