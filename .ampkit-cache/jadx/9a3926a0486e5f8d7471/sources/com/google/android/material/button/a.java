package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import com.google.android.material.internal.l;
import e0.b0;
import e3.c;
import h3.g;
import h3.k;
import h3.n;
import u2.j;
import x.b;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final boolean f5155t = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f5156a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f5157b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5159d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5160e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5161f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5162g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5163h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f5164i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f5165j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f5166k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f5167l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f5168m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5169n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5170o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5171p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f5172q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private LayerDrawable f5173r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5174s;

    a(MaterialButton materialButton, k kVar) {
        this.f5156a = materialButton;
        this.f5157b = kVar;
    }

    private void E(int i6, int i7) {
        int iG = b0.G(this.f5156a);
        int paddingTop = this.f5156a.getPaddingTop();
        int iF = b0.F(this.f5156a);
        int paddingBottom = this.f5156a.getPaddingBottom();
        int i8 = this.f5160e;
        int i9 = this.f5161f;
        this.f5161f = i7;
        this.f5160e = i6;
        if (!this.f5170o) {
            F();
        }
        b0.x0(this.f5156a, iG, (paddingTop + i6) - i8, iF, (paddingBottom + i7) - i9);
    }

    private void F() {
        this.f5156a.setInternalBackground(a());
        g gVarF = f();
        if (gVarF != null) {
            gVarF.T(this.f5174s);
        }
    }

    private void G(k kVar) {
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    private void I() {
        g gVarF = f();
        g gVarN = n();
        if (gVarF != null) {
            gVarF.Z(this.f5163h, this.f5166k);
            if (gVarN != null) {
                gVarN.Y(this.f5163h, this.f5169n ? y2.a.c(this.f5156a, u2.a.f13709l) : 0);
            }
        }
    }

    private InsetDrawable J(Drawable drawable) {
        return new InsetDrawable(drawable, this.f5158c, this.f5160e, this.f5159d, this.f5161f);
    }

    private Drawable a() {
        g gVar = new g(this.f5157b);
        gVar.K(this.f5156a.getContext());
        b.o(gVar, this.f5165j);
        PorterDuff.Mode mode = this.f5164i;
        if (mode != null) {
            b.p(gVar, mode);
        }
        gVar.Z(this.f5163h, this.f5166k);
        g gVar2 = new g(this.f5157b);
        gVar2.setTint(0);
        gVar2.Y(this.f5163h, this.f5169n ? y2.a.c(this.f5156a, u2.a.f13709l) : 0);
        if (f5155t) {
            g gVar3 = new g(this.f5157b);
            this.f5168m = gVar3;
            b.n(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(f3.b.a(this.f5167l), J(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.f5168m);
            this.f5173r = rippleDrawable;
            return rippleDrawable;
        }
        f3.a aVar = new f3.a(this.f5157b);
        this.f5168m = aVar;
        b.o(aVar, f3.b.a(this.f5167l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f5168m});
        this.f5173r = layerDrawable;
        return J(layerDrawable);
    }

    private g g(boolean z5) {
        LayerDrawable layerDrawable = this.f5173r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (g) (f5155t ? (LayerDrawable) ((InsetDrawable) this.f5173r.getDrawable(0)).getDrawable() : this.f5173r).getDrawable(!z5 ? 1 : 0);
    }

    private g n() {
        return g(true);
    }

    void A(ColorStateList colorStateList) {
        if (this.f5166k != colorStateList) {
            this.f5166k = colorStateList;
            I();
        }
    }

    void B(int i6) {
        if (this.f5163h != i6) {
            this.f5163h = i6;
            I();
        }
    }

    void C(ColorStateList colorStateList) {
        if (this.f5165j != colorStateList) {
            this.f5165j = colorStateList;
            if (f() != null) {
                b.o(f(), this.f5165j);
            }
        }
    }

    void D(PorterDuff.Mode mode) {
        if (this.f5164i != mode) {
            this.f5164i = mode;
            if (f() == null || this.f5164i == null) {
                return;
            }
            b.p(f(), this.f5164i);
        }
    }

    void H(int i6, int i7) {
        Drawable drawable = this.f5168m;
        if (drawable != null) {
            drawable.setBounds(this.f5158c, this.f5160e, i7 - this.f5159d, i6 - this.f5161f);
        }
    }

    int b() {
        return this.f5162g;
    }

    public int c() {
        return this.f5161f;
    }

    public int d() {
        return this.f5160e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.f5173r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (n) (this.f5173r.getNumberOfLayers() > 2 ? this.f5173r.getDrawable(2) : this.f5173r.getDrawable(1));
    }

    g f() {
        return g(false);
    }

    ColorStateList h() {
        return this.f5167l;
    }

    k i() {
        return this.f5157b;
    }

    ColorStateList j() {
        return this.f5166k;
    }

    int k() {
        return this.f5163h;
    }

    ColorStateList l() {
        return this.f5165j;
    }

    PorterDuff.Mode m() {
        return this.f5164i;
    }

    boolean o() {
        return this.f5170o;
    }

    boolean p() {
        return this.f5172q;
    }

    void q(TypedArray typedArray) {
        this.f5158c = typedArray.getDimensionPixelOffset(j.S1, 0);
        this.f5159d = typedArray.getDimensionPixelOffset(j.T1, 0);
        this.f5160e = typedArray.getDimensionPixelOffset(j.U1, 0);
        this.f5161f = typedArray.getDimensionPixelOffset(j.V1, 0);
        int i6 = j.Z1;
        if (typedArray.hasValue(i6)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i6, -1);
            this.f5162g = dimensionPixelSize;
            y(this.f5157b.w(dimensionPixelSize));
            this.f5171p = true;
        }
        this.f5163h = typedArray.getDimensionPixelSize(j.f13916j2, 0);
        this.f5164i = l.e(typedArray.getInt(j.Y1, -1), PorterDuff.Mode.SRC_IN);
        this.f5165j = c.a(this.f5156a.getContext(), typedArray, j.X1);
        this.f5166k = c.a(this.f5156a.getContext(), typedArray, j.f13909i2);
        this.f5167l = c.a(this.f5156a.getContext(), typedArray, j.f13902h2);
        this.f5172q = typedArray.getBoolean(j.W1, false);
        this.f5174s = typedArray.getDimensionPixelSize(j.f13853a2, 0);
        int iG = b0.G(this.f5156a);
        int paddingTop = this.f5156a.getPaddingTop();
        int iF = b0.F(this.f5156a);
        int paddingBottom = this.f5156a.getPaddingBottom();
        if (typedArray.hasValue(j.R1)) {
            s();
        } else {
            F();
        }
        b0.x0(this.f5156a, iG + this.f5158c, paddingTop + this.f5160e, iF + this.f5159d, paddingBottom + this.f5161f);
    }

    void r(int i6) {
        if (f() != null) {
            f().setTint(i6);
        }
    }

    void s() {
        this.f5170o = true;
        this.f5156a.setSupportBackgroundTintList(this.f5165j);
        this.f5156a.setSupportBackgroundTintMode(this.f5164i);
    }

    void t(boolean z5) {
        this.f5172q = z5;
    }

    void u(int i6) {
        if (this.f5171p && this.f5162g == i6) {
            return;
        }
        this.f5162g = i6;
        this.f5171p = true;
        y(this.f5157b.w(i6));
    }

    public void v(int i6) {
        E(this.f5160e, i6);
    }

    public void w(int i6) {
        E(i6, this.f5161f);
    }

    void x(ColorStateList colorStateList) {
        if (this.f5167l != colorStateList) {
            this.f5167l = colorStateList;
            boolean z5 = f5155t;
            if (z5 && (this.f5156a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f5156a.getBackground()).setColor(f3.b.a(colorStateList));
            } else {
                if (z5 || !(this.f5156a.getBackground() instanceof f3.a)) {
                    return;
                }
                ((f3.a) this.f5156a.getBackground()).setTintList(f3.b.a(colorStateList));
            }
        }
    }

    void y(k kVar) {
        this.f5157b = kVar;
        G(kVar);
    }

    void z(boolean z5) {
        this.f5169n = z5;
        I();
    }
}
