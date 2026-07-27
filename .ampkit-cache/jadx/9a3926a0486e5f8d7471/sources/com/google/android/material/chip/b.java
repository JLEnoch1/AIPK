package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.internal.h;
import com.google.android.material.internal.j;
import com.google.android.material.internal.l;
import e3.d;
import h3.g;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import okhttp3.HttpUrl;
import v2.c;

/* JADX INFO: loaded from: classes.dex */
public class b extends g implements Drawable.Callback, h.b {
    private static final int[] J0 = {R.attr.state_enabled};
    private static final ShapeDrawable K0 = new ShapeDrawable(new OvalShape());
    private ColorStateList A;
    private PorterDuff.Mode A0;
    private float B;
    private int[] B0;
    private float C;
    private boolean C0;
    private ColorStateList D;
    private ColorStateList D0;
    private float E;
    private WeakReference E0;
    private ColorStateList F;
    private TextUtils.TruncateAt F0;
    private CharSequence G;
    private boolean G0;
    private boolean H;
    private int H0;
    private Drawable I;
    private boolean I0;
    private ColorStateList J;
    private float K;
    private boolean L;
    private boolean M;
    private Drawable N;
    private Drawable O;
    private ColorStateList P;
    private float Q;
    private CharSequence R;
    private boolean S;
    private boolean T;
    private Drawable U;
    private ColorStateList V;
    private c W;
    private c X;
    private float Y;
    private float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f5210a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f5211b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f5212c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f5213d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f5214e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f5215f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Context f5216g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Paint f5217h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Paint f5218i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final Paint.FontMetrics f5219j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final RectF f5220k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final PointF f5221l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final Path f5222m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final h f5223n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f5224o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f5225p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f5226q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f5227r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f5228s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private int f5229t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private boolean f5230u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f5231v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private int f5232w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private ColorFilter f5233x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private PorterDuffColorFilter f5234y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f5235z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private ColorStateList f5236z0;

    public interface a {
        void a();
    }

    private b(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.C = -1.0f;
        this.f5217h0 = new Paint(1);
        this.f5219j0 = new Paint.FontMetrics();
        this.f5220k0 = new RectF();
        this.f5221l0 = new PointF();
        this.f5222m0 = new Path();
        this.f5232w0 = 255;
        this.A0 = PorterDuff.Mode.SRC_IN;
        this.E0 = new WeakReference(null);
        K(context);
        this.f5216g0 = context;
        h hVar = new h(this);
        this.f5223n0 = hVar;
        this.G = HttpUrl.FRAGMENT_ENCODE_SET;
        hVar.e().density = context.getResources().getDisplayMetrics().density;
        this.f5218i0 = null;
        int[] iArr = J0;
        setState(iArr);
        g2(iArr);
        this.G0 = true;
        if (f3.b.f10088a) {
            K0.setTint(-1);
        }
    }

    private boolean H2() {
        return this.T && this.U != null && this.f5230u0;
    }

    private boolean I2() {
        return this.H && this.I != null;
    }

    private boolean J2() {
        return this.M && this.N != null;
    }

    private void K2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void L2() {
        this.D0 = this.C0 ? f3.b.a(this.F) : null;
    }

    private void M2() {
        this.O = new RippleDrawable(f3.b.a(a1()), this.N, K0);
    }

    private float U0() {
        Drawable drawable = this.f5230u0 ? this.U : this.I;
        float fCeil = this.K;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(l.b(this.f5216g0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float V0() {
        Drawable drawable = this.f5230u0 ? this.U : this.I;
        float f6 = this.K;
        return (f6 > 0.0f || drawable == null) ? f6 : drawable.getIntrinsicWidth();
    }

    private void W1(ColorStateList colorStateList) {
        if (this.f5235z != colorStateList) {
            this.f5235z = colorStateList;
            onStateChange(getState());
        }
    }

    private void f0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        x.b.m(drawable, x.b.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.N) {
            if (drawable.isStateful()) {
                drawable.setState(R0());
            }
            x.b.o(drawable, this.P);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.I;
        if (drawable == drawable2 && this.L) {
            x.b.o(drawable2, this.J);
        }
    }

    private void g0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (I2() || H2()) {
            float f6 = this.Y + this.Z;
            float fV0 = V0();
            if (x.b.f(this) == 0) {
                float f7 = rect.left + f6;
                rectF.left = f7;
                rectF.right = f7 + fV0;
            } else {
                float f8 = rect.right - f6;
                rectF.right = f8;
                rectF.left = f8 - fV0;
            }
            float fU0 = U0();
            float fExactCenterY = rect.exactCenterY() - (fU0 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fU0;
        }
    }

    private ColorFilter g1() {
        ColorFilter colorFilter = this.f5233x0;
        return colorFilter != null ? colorFilter : this.f5234y0;
    }

    private void i0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (J2()) {
            float f6 = this.f5215f0 + this.f5214e0 + this.Q + this.f5213d0 + this.f5212c0;
            if (x.b.f(this) == 0) {
                rectF.right = rect.right - f6;
            } else {
                rectF.left = rect.left + f6;
            }
        }
    }

    private static boolean i1(int[] iArr, int i6) {
        if (iArr == null) {
            return false;
        }
        for (int i7 : iArr) {
            if (i7 == i6) {
                return true;
            }
        }
        return false;
    }

    private void j0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (J2()) {
            float f6 = this.f5215f0 + this.f5214e0;
            if (x.b.f(this) == 0) {
                float f7 = rect.right - f6;
                rectF.right = f7;
                rectF.left = f7 - this.Q;
            } else {
                float f8 = rect.left + f6;
                rectF.left = f8;
                rectF.right = f8 + this.Q;
            }
            float fExactCenterY = rect.exactCenterY();
            float f9 = this.Q;
            float f10 = fExactCenterY - (f9 / 2.0f);
            rectF.top = f10;
            rectF.bottom = f10 + f9;
        }
    }

    private void k0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (J2()) {
            float f6 = this.f5215f0 + this.f5214e0 + this.Q + this.f5213d0 + this.f5212c0;
            if (x.b.f(this) == 0) {
                float f7 = rect.right;
                rectF.right = f7;
                rectF.left = f7 - f6;
            } else {
                int i6 = rect.left;
                rectF.left = i6;
                rectF.right = i6 + f6;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void m0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.G != null) {
            float fH0 = this.Y + h0() + this.f5211b0;
            float fL0 = this.f5215f0 + l0() + this.f5212c0;
            if (x.b.f(this) == 0) {
                rectF.left = rect.left + fH0;
                rectF.right = rect.right - fL0;
            } else {
                rectF.left = rect.left + fL0;
                rectF.right = rect.right - fH0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean m1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private float n0() {
        this.f5223n0.e().getFontMetrics(this.f5219j0);
        Paint.FontMetrics fontMetrics = this.f5219j0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean n1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean o1(d dVar) {
        ColorStateList colorStateList;
        return (dVar == null || (colorStateList = dVar.f9693a) == null || !colorStateList.isStateful()) ? false : true;
    }

    private boolean p0() {
        return this.T && this.U != null && this.S;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void p1(AttributeSet attributeSet, int i6, int i7) {
        TextUtils.TruncateAt truncateAt;
        int i8;
        int i9;
        TypedArray typedArrayH = j.h(this.f5216g0, attributeSet, u2.j.Q, i6, i7, new int[0]);
        this.I0 = typedArrayH.hasValue(u2.j.C0);
        W1(e3.c.a(this.f5216g0, typedArrayH, u2.j.f13953p0));
        A1(e3.c.a(this.f5216g0, typedArrayH, u2.j.f13865c0));
        O1(typedArrayH.getDimension(u2.j.f13921k0, 0.0f));
        int i10 = u2.j.f13872d0;
        if (typedArrayH.hasValue(i10)) {
            C1(typedArrayH.getDimension(i10, 0.0f));
        }
        S1(e3.c.a(this.f5216g0, typedArrayH, u2.j.f13941n0));
        U1(typedArrayH.getDimension(u2.j.f13947o0, 0.0f));
        t2(e3.c.a(this.f5216g0, typedArrayH, u2.j.B0));
        y2(typedArrayH.getText(u2.j.W));
        d dVarF = e3.c.f(this.f5216g0, typedArrayH, u2.j.R);
        dVarF.f9706n = typedArrayH.getDimension(u2.j.S, dVarF.f9706n);
        z2(dVarF);
        int i11 = typedArrayH.getInt(u2.j.U, 0);
        if (i11 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            if (i11 != 2) {
                if (i11 == 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                N1(typedArrayH.getBoolean(u2.j.f13914j0, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                    N1(typedArrayH.getBoolean(u2.j.f13893g0, false));
                }
                G1(e3.c.d(this.f5216g0, typedArrayH, u2.j.f13886f0));
                i8 = u2.j.f13907i0;
                if (typedArrayH.hasValue(i8)) {
                    K1(e3.c.a(this.f5216g0, typedArrayH, i8));
                }
                I1(typedArrayH.getDimension(u2.j.f13900h0, -1.0f));
                j2(typedArrayH.getBoolean(u2.j.f13995w0, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                    j2(typedArrayH.getBoolean(u2.j.f13965r0, false));
                }
                X1(e3.c.d(this.f5216g0, typedArrayH, u2.j.f13959q0));
                h2(e3.c.a(this.f5216g0, typedArrayH, u2.j.f13989v0));
                c2(typedArrayH.getDimension(u2.j.f13977t0, 0.0f));
                s1(typedArrayH.getBoolean(u2.j.X, false));
                z1(typedArrayH.getBoolean(u2.j.f13858b0, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                    z1(typedArrayH.getBoolean(u2.j.Z, false));
                }
                u1(e3.c.d(this.f5216g0, typedArrayH, u2.j.Y));
                i9 = u2.j.f13851a0;
                if (typedArrayH.hasValue(i9)) {
                    w1(e3.c.a(this.f5216g0, typedArrayH, i9));
                }
                w2(c.b(this.f5216g0, typedArrayH, u2.j.D0));
                m2(c.b(this.f5216g0, typedArrayH, u2.j.f14007y0));
                Q1(typedArrayH.getDimension(u2.j.f13935m0, 0.0f));
                q2(typedArrayH.getDimension(u2.j.A0, 0.0f));
                o2(typedArrayH.getDimension(u2.j.f14013z0, 0.0f));
                D2(typedArrayH.getDimension(u2.j.F0, 0.0f));
                B2(typedArrayH.getDimension(u2.j.E0, 0.0f));
                e2(typedArrayH.getDimension(u2.j.f13983u0, 0.0f));
                Z1(typedArrayH.getDimension(u2.j.f13971s0, 0.0f));
                E1(typedArrayH.getDimension(u2.j.f13879e0, 0.0f));
                s2(typedArrayH.getDimensionPixelSize(u2.j.V, Integer.MAX_VALUE));
                typedArrayH.recycle();
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        l2(truncateAt);
        N1(typedArrayH.getBoolean(u2.j.f13914j0, false));
        if (attributeSet != null) {
            N1(typedArrayH.getBoolean(u2.j.f13893g0, false));
        }
        G1(e3.c.d(this.f5216g0, typedArrayH, u2.j.f13886f0));
        i8 = u2.j.f13907i0;
        if (typedArrayH.hasValue(i8)) {
        }
        I1(typedArrayH.getDimension(u2.j.f13900h0, -1.0f));
        j2(typedArrayH.getBoolean(u2.j.f13995w0, false));
        if (attributeSet != null) {
            j2(typedArrayH.getBoolean(u2.j.f13965r0, false));
        }
        X1(e3.c.d(this.f5216g0, typedArrayH, u2.j.f13959q0));
        h2(e3.c.a(this.f5216g0, typedArrayH, u2.j.f13989v0));
        c2(typedArrayH.getDimension(u2.j.f13977t0, 0.0f));
        s1(typedArrayH.getBoolean(u2.j.X, false));
        z1(typedArrayH.getBoolean(u2.j.f13858b0, false));
        if (attributeSet != null) {
            z1(typedArrayH.getBoolean(u2.j.Z, false));
        }
        u1(e3.c.d(this.f5216g0, typedArrayH, u2.j.Y));
        i9 = u2.j.f13851a0;
        if (typedArrayH.hasValue(i9)) {
        }
        w2(c.b(this.f5216g0, typedArrayH, u2.j.D0));
        m2(c.b(this.f5216g0, typedArrayH, u2.j.f14007y0));
        Q1(typedArrayH.getDimension(u2.j.f13935m0, 0.0f));
        q2(typedArrayH.getDimension(u2.j.A0, 0.0f));
        o2(typedArrayH.getDimension(u2.j.f14013z0, 0.0f));
        D2(typedArrayH.getDimension(u2.j.F0, 0.0f));
        B2(typedArrayH.getDimension(u2.j.E0, 0.0f));
        e2(typedArrayH.getDimension(u2.j.f13983u0, 0.0f));
        Z1(typedArrayH.getDimension(u2.j.f13971s0, 0.0f));
        E1(typedArrayH.getDimension(u2.j.f13879e0, 0.0f));
        s2(typedArrayH.getDimensionPixelSize(u2.j.V, Integer.MAX_VALUE));
        typedArrayH.recycle();
    }

    public static b q0(Context context, AttributeSet attributeSet, int i6, int i7) {
        b bVar = new b(context, attributeSet, i6, i7);
        bVar.p1(attributeSet, i6, i7);
        return bVar;
    }

    private void r0(Canvas canvas, Rect rect) {
        if (H2()) {
            g0(rect, this.f5220k0);
            RectF rectF = this.f5220k0;
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas.translate(f6, f7);
            this.U.setBounds(0, 0, (int) this.f5220k0.width(), (int) this.f5220k0.height());
            this.U.draw(canvas);
            canvas.translate(-f6, -f7);
        }
    }

    private boolean r1(int[] iArr, int[] iArr2) {
        boolean z5;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f5235z;
        int iL = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f5224o0) : 0);
        boolean state = true;
        if (this.f5224o0 != iL) {
            this.f5224o0 = iL;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.A;
        int iL2 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f5225p0) : 0);
        if (this.f5225p0 != iL2) {
            this.f5225p0 = iL2;
            zOnStateChange = true;
        }
        int iF = y2.a.f(iL, iL2);
        if ((this.f5226q0 != iF) | (x() == null)) {
            this.f5226q0 = iF;
            U(ColorStateList.valueOf(iF));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.D;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f5227r0) : 0;
        if (this.f5227r0 != colorForState) {
            this.f5227r0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.D0 == null || !f3.b.b(iArr)) ? 0 : this.D0.getColorForState(iArr, this.f5228s0);
        if (this.f5228s0 != colorForState2) {
            this.f5228s0 = colorForState2;
            if (this.C0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f5223n0.d() == null || this.f5223n0.d().f9693a == null) ? 0 : this.f5223n0.d().f9693a.getColorForState(iArr, this.f5229t0);
        if (this.f5229t0 != colorForState3) {
            this.f5229t0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z6 = i1(getState(), R.attr.state_checked) && this.S;
        if (this.f5230u0 == z6 || this.U == null) {
            z5 = false;
        } else {
            float fH0 = h0();
            this.f5230u0 = z6;
            if (fH0 != h0()) {
                zOnStateChange = true;
                z5 = true;
            } else {
                zOnStateChange = true;
                z5 = false;
            }
        }
        ColorStateList colorStateList4 = this.f5236z0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f5231v0) : 0;
        if (this.f5231v0 != colorForState4) {
            this.f5231v0 = colorForState4;
            this.f5234y0 = a3.a.a(this, this.f5236z0, this.A0);
        } else {
            state = zOnStateChange;
        }
        if (n1(this.I)) {
            state |= this.I.setState(iArr);
        }
        if (n1(this.U)) {
            state |= this.U.setState(iArr);
        }
        if (n1(this.N)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.N.setState(iArr3);
        }
        if (f3.b.f10088a && n1(this.O)) {
            state |= this.O.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z5) {
            q1();
        }
        return state;
    }

    private void s0(Canvas canvas, Rect rect) {
        if (this.I0) {
            return;
        }
        this.f5217h0.setColor(this.f5225p0);
        this.f5217h0.setStyle(Paint.Style.FILL);
        this.f5217h0.setColorFilter(g1());
        this.f5220k0.set(rect);
        canvas.drawRoundRect(this.f5220k0, D0(), D0(), this.f5217h0);
    }

    private void t0(Canvas canvas, Rect rect) {
        if (I2()) {
            g0(rect, this.f5220k0);
            RectF rectF = this.f5220k0;
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas.translate(f6, f7);
            this.I.setBounds(0, 0, (int) this.f5220k0.width(), (int) this.f5220k0.height());
            this.I.draw(canvas);
            canvas.translate(-f6, -f7);
        }
    }

    private void u0(Canvas canvas, Rect rect) {
        if (this.E <= 0.0f || this.I0) {
            return;
        }
        this.f5217h0.setColor(this.f5227r0);
        this.f5217h0.setStyle(Paint.Style.STROKE);
        if (!this.I0) {
            this.f5217h0.setColorFilter(g1());
        }
        RectF rectF = this.f5220k0;
        float f6 = rect.left;
        float f7 = this.E;
        rectF.set(f6 + (f7 / 2.0f), rect.top + (f7 / 2.0f), rect.right - (f7 / 2.0f), rect.bottom - (f7 / 2.0f));
        float f8 = this.C - (this.E / 2.0f);
        canvas.drawRoundRect(this.f5220k0, f8, f8, this.f5217h0);
    }

    private void v0(Canvas canvas, Rect rect) {
        if (this.I0) {
            return;
        }
        this.f5217h0.setColor(this.f5224o0);
        this.f5217h0.setStyle(Paint.Style.FILL);
        this.f5220k0.set(rect);
        canvas.drawRoundRect(this.f5220k0, D0(), D0(), this.f5217h0);
    }

    private void w0(Canvas canvas, Rect rect) {
        Drawable drawable;
        if (J2()) {
            j0(rect, this.f5220k0);
            RectF rectF = this.f5220k0;
            float f6 = rectF.left;
            float f7 = rectF.top;
            canvas.translate(f6, f7);
            this.N.setBounds(0, 0, (int) this.f5220k0.width(), (int) this.f5220k0.height());
            if (f3.b.f10088a) {
                this.O.setBounds(this.N.getBounds());
                this.O.jumpToCurrentState();
                drawable = this.O;
            } else {
                drawable = this.N;
            }
            drawable.draw(canvas);
            canvas.translate(-f6, -f7);
        }
    }

    private void x0(Canvas canvas, Rect rect) {
        this.f5217h0.setColor(this.f5228s0);
        this.f5217h0.setStyle(Paint.Style.FILL);
        this.f5220k0.set(rect);
        if (!this.I0) {
            canvas.drawRoundRect(this.f5220k0, D0(), D0(), this.f5217h0);
        } else {
            h(new RectF(rect), this.f5222m0);
            super.p(canvas, this.f5217h0, this.f5222m0, u());
        }
    }

    private void y0(Canvas canvas, Rect rect) {
        Paint paint = this.f5218i0;
        if (paint != null) {
            paint.setColor(w.a.h(-16777216, 127));
            canvas.drawRect(rect, this.f5218i0);
            if (I2() || H2()) {
                g0(rect, this.f5220k0);
                canvas.drawRect(this.f5220k0, this.f5218i0);
            }
            if (this.G != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f5218i0);
            }
            if (J2()) {
                j0(rect, this.f5220k0);
                canvas.drawRect(this.f5220k0, this.f5218i0);
            }
            this.f5218i0.setColor(w.a.h(-65536, 127));
            i0(rect, this.f5220k0);
            canvas.drawRect(this.f5220k0, this.f5218i0);
            this.f5218i0.setColor(w.a.h(-16711936, 127));
            k0(rect, this.f5220k0);
            canvas.drawRect(this.f5220k0, this.f5218i0);
        }
    }

    private void z0(Canvas canvas, Rect rect) {
        if (this.G != null) {
            Paint.Align alignO0 = o0(rect, this.f5221l0);
            m0(rect, this.f5220k0);
            if (this.f5223n0.d() != null) {
                this.f5223n0.e().drawableState = getState();
                this.f5223n0.j(this.f5216g0);
            }
            this.f5223n0.e().setTextAlign(alignO0);
            int iSave = 0;
            boolean z5 = Math.round(this.f5223n0.f(c1().toString())) > Math.round(this.f5220k0.width());
            if (z5) {
                iSave = canvas.save();
                canvas.clipRect(this.f5220k0);
            }
            CharSequence charSequenceEllipsize = this.G;
            if (z5 && this.F0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f5223n0.e(), this.f5220k0.width(), this.F0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f5221l0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f5223n0.e());
            if (z5) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    public Drawable A0() {
        return this.U;
    }

    public void A1(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            onStateChange(getState());
        }
    }

    public void A2(int i6) {
        z2(new d(this.f5216g0, i6));
    }

    public ColorStateList B0() {
        return this.V;
    }

    public void B1(int i6) {
        A1(e.b.c(this.f5216g0, i6));
    }

    public void B2(float f6) {
        if (this.f5212c0 != f6) {
            this.f5212c0 = f6;
            invalidateSelf();
            q1();
        }
    }

    public ColorStateList C0() {
        return this.A;
    }

    public void C1(float f6) {
        if (this.C != f6) {
            this.C = f6;
            setShapeAppearanceModel(B().w(f6));
        }
    }

    public void C2(int i6) {
        B2(this.f5216g0.getResources().getDimension(i6));
    }

    public float D0() {
        return this.I0 ? D() : this.C;
    }

    public void D1(int i6) {
        C1(this.f5216g0.getResources().getDimension(i6));
    }

    public void D2(float f6) {
        if (this.f5211b0 != f6) {
            this.f5211b0 = f6;
            invalidateSelf();
            q1();
        }
    }

    public float E0() {
        return this.f5215f0;
    }

    public void E1(float f6) {
        if (this.f5215f0 != f6) {
            this.f5215f0 = f6;
            invalidateSelf();
            q1();
        }
    }

    public void E2(int i6) {
        D2(this.f5216g0.getResources().getDimension(i6));
    }

    public Drawable F0() {
        Drawable drawable = this.I;
        if (drawable != null) {
            return x.b.q(drawable);
        }
        return null;
    }

    public void F1(int i6) {
        E1(this.f5216g0.getResources().getDimension(i6));
    }

    public void F2(boolean z5) {
        if (this.C0 != z5) {
            this.C0 = z5;
            L2();
            onStateChange(getState());
        }
    }

    public float G0() {
        return this.K;
    }

    public void G1(Drawable drawable) {
        Drawable drawableF0 = F0();
        if (drawableF0 != drawable) {
            float fH0 = h0();
            this.I = drawable != null ? x.b.r(drawable).mutate() : null;
            float fH02 = h0();
            K2(drawableF0);
            if (I2()) {
                f0(this.I);
            }
            invalidateSelf();
            if (fH0 != fH02) {
                q1();
            }
        }
    }

    boolean G2() {
        return this.G0;
    }

    public ColorStateList H0() {
        return this.J;
    }

    public void H1(int i6) {
        G1(e.b.d(this.f5216g0, i6));
    }

    public float I0() {
        return this.B;
    }

    public void I1(float f6) {
        if (this.K != f6) {
            float fH0 = h0();
            this.K = f6;
            float fH02 = h0();
            invalidateSelf();
            if (fH0 != fH02) {
                q1();
            }
        }
    }

    public float J0() {
        return this.Y;
    }

    public void J1(int i6) {
        I1(this.f5216g0.getResources().getDimension(i6));
    }

    public ColorStateList K0() {
        return this.D;
    }

    public void K1(ColorStateList colorStateList) {
        this.L = true;
        if (this.J != colorStateList) {
            this.J = colorStateList;
            if (I2()) {
                x.b.o(this.I, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float L0() {
        return this.E;
    }

    public void L1(int i6) {
        K1(e.b.c(this.f5216g0, i6));
    }

    public Drawable M0() {
        Drawable drawable = this.N;
        if (drawable != null) {
            return x.b.q(drawable);
        }
        return null;
    }

    public void M1(int i6) {
        N1(this.f5216g0.getResources().getBoolean(i6));
    }

    public CharSequence N0() {
        return this.R;
    }

    public void N1(boolean z5) {
        if (this.H != z5) {
            boolean zI2 = I2();
            this.H = z5;
            boolean zI22 = I2();
            if (zI2 != zI22) {
                if (zI22) {
                    f0(this.I);
                } else {
                    K2(this.I);
                }
                invalidateSelf();
                q1();
            }
        }
    }

    public float O0() {
        return this.f5214e0;
    }

    public void O1(float f6) {
        if (this.B != f6) {
            this.B = f6;
            invalidateSelf();
            q1();
        }
    }

    public float P0() {
        return this.Q;
    }

    public void P1(int i6) {
        O1(this.f5216g0.getResources().getDimension(i6));
    }

    public float Q0() {
        return this.f5213d0;
    }

    public void Q1(float f6) {
        if (this.Y != f6) {
            this.Y = f6;
            invalidateSelf();
            q1();
        }
    }

    public int[] R0() {
        return this.B0;
    }

    public void R1(int i6) {
        Q1(this.f5216g0.getResources().getDimension(i6));
    }

    public ColorStateList S0() {
        return this.P;
    }

    public void S1(ColorStateList colorStateList) {
        if (this.D != colorStateList) {
            this.D = colorStateList;
            if (this.I0) {
                a0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void T0(RectF rectF) {
        k0(getBounds(), rectF);
    }

    public void T1(int i6) {
        S1(e.b.c(this.f5216g0, i6));
    }

    public void U1(float f6) {
        if (this.E != f6) {
            this.E = f6;
            this.f5217h0.setStrokeWidth(f6);
            if (this.I0) {
                super.b0(f6);
            }
            invalidateSelf();
        }
    }

    public void V1(int i6) {
        U1(this.f5216g0.getResources().getDimension(i6));
    }

    public TextUtils.TruncateAt W0() {
        return this.F0;
    }

    public c X0() {
        return this.X;
    }

    public void X1(Drawable drawable) {
        Drawable drawableM0 = M0();
        if (drawableM0 != drawable) {
            float fL0 = l0();
            this.N = drawable != null ? x.b.r(drawable).mutate() : null;
            if (f3.b.f10088a) {
                M2();
            }
            float fL02 = l0();
            K2(drawableM0);
            if (J2()) {
                f0(this.N);
            }
            invalidateSelf();
            if (fL0 != fL02) {
                q1();
            }
        }
    }

    public float Y0() {
        return this.f5210a0;
    }

    public void Y1(CharSequence charSequence) {
        if (this.R != charSequence) {
            this.R = c0.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float Z0() {
        return this.Z;
    }

    public void Z1(float f6) {
        if (this.f5214e0 != f6) {
            this.f5214e0 = f6;
            invalidateSelf();
            if (J2()) {
                q1();
            }
        }
    }

    @Override // com.google.android.material.internal.h.b
    public void a() {
        q1();
        invalidateSelf();
    }

    public ColorStateList a1() {
        return this.F;
    }

    public void a2(int i6) {
        Z1(this.f5216g0.getResources().getDimension(i6));
    }

    public c b1() {
        return this.W;
    }

    public void b2(int i6) {
        X1(e.b.d(this.f5216g0, i6));
    }

    public CharSequence c1() {
        return this.G;
    }

    public void c2(float f6) {
        if (this.Q != f6) {
            this.Q = f6;
            invalidateSelf();
            if (J2()) {
                q1();
            }
        }
    }

    public d d1() {
        return this.f5223n0.d();
    }

    public void d2(int i6) {
        c2(this.f5216g0.getResources().getDimension(i6));
    }

    @Override // h3.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i6 = this.f5232w0;
        int iA = i6 < 255 ? w2.a.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i6) : 0;
        v0(canvas, bounds);
        s0(canvas, bounds);
        if (this.I0) {
            super.draw(canvas);
        }
        u0(canvas, bounds);
        x0(canvas, bounds);
        t0(canvas, bounds);
        r0(canvas, bounds);
        if (this.G0) {
            z0(canvas, bounds);
        }
        w0(canvas, bounds);
        y0(canvas, bounds);
        if (this.f5232w0 < 255) {
            canvas.restoreToCount(iA);
        }
    }

    public float e1() {
        return this.f5212c0;
    }

    public void e2(float f6) {
        if (this.f5213d0 != f6) {
            this.f5213d0 = f6;
            invalidateSelf();
            if (J2()) {
                q1();
            }
        }
    }

    public float f1() {
        return this.f5211b0;
    }

    public void f2(int i6) {
        e2(this.f5216g0.getResources().getDimension(i6));
    }

    public boolean g2(int[] iArr) {
        if (Arrays.equals(this.B0, iArr)) {
            return false;
        }
        this.B0 = iArr;
        if (J2()) {
            return r1(getState(), iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f5232w0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f5233x0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.B;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.Y + h0() + this.f5211b0 + this.f5223n0.f(c1().toString()) + this.f5212c0 + l0() + this.f5215f0), this.H0);
    }

    @Override // h3.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // h3.g, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.I0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.C);
        } else {
            outline.setRoundRect(bounds, this.C);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    float h0() {
        if (I2() || H2()) {
            return this.Z + V0() + this.f5210a0;
        }
        return 0.0f;
    }

    public boolean h1() {
        return this.C0;
    }

    public void h2(ColorStateList colorStateList) {
        if (this.P != colorStateList) {
            this.P = colorStateList;
            if (J2()) {
                x.b.o(this.N, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void i2(int i6) {
        h2(e.b.c(this.f5216g0, i6));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // h3.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return m1(this.f5235z) || m1(this.A) || m1(this.D) || (this.C0 && m1(this.D0)) || o1(this.f5223n0.d()) || p0() || n1(this.I) || n1(this.U) || m1(this.f5236z0);
    }

    public boolean j1() {
        return this.S;
    }

    public void j2(boolean z5) {
        if (this.M != z5) {
            boolean zJ2 = J2();
            this.M = z5;
            boolean zJ22 = J2();
            if (zJ2 != zJ22) {
                if (zJ22) {
                    f0(this.N);
                } else {
                    K2(this.N);
                }
                invalidateSelf();
                q1();
            }
        }
    }

    public boolean k1() {
        return n1(this.N);
    }

    public void k2(a aVar) {
        this.E0 = new WeakReference(aVar);
    }

    float l0() {
        if (J2()) {
            return this.f5213d0 + this.Q + this.f5214e0;
        }
        return 0.0f;
    }

    public boolean l1() {
        return this.M;
    }

    public void l2(TextUtils.TruncateAt truncateAt) {
        this.F0 = truncateAt;
    }

    public void m2(c cVar) {
        this.X = cVar;
    }

    public void n2(int i6) {
        m2(c.c(this.f5216g0, i6));
    }

    Paint.Align o0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.G != null) {
            float fH0 = this.Y + h0() + this.f5211b0;
            if (x.b.f(this) == 0) {
                pointF.x = rect.left + fH0;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = rect.right - fH0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - n0();
        }
        return align;
    }

    public void o2(float f6) {
        if (this.f5210a0 != f6) {
            float fH0 = h0();
            this.f5210a0 = f6;
            float fH02 = h0();
            invalidateSelf();
            if (fH0 != fH02) {
                q1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i6) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i6);
        if (I2()) {
            zOnLayoutDirectionChanged |= x.b.m(this.I, i6);
        }
        if (H2()) {
            zOnLayoutDirectionChanged |= x.b.m(this.U, i6);
        }
        if (J2()) {
            zOnLayoutDirectionChanged |= x.b.m(this.N, i6);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        boolean zOnLevelChange = super.onLevelChange(i6);
        if (I2()) {
            zOnLevelChange |= this.I.setLevel(i6);
        }
        if (H2()) {
            zOnLevelChange |= this.U.setLevel(i6);
        }
        if (J2()) {
            zOnLevelChange |= this.N.setLevel(i6);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // h3.g, android.graphics.drawable.Drawable, com.google.android.material.internal.h.b
    public boolean onStateChange(int[] iArr) {
        if (this.I0) {
            super.onStateChange(iArr);
        }
        return r1(iArr, R0());
    }

    public void p2(int i6) {
        o2(this.f5216g0.getResources().getDimension(i6));
    }

    protected void q1() {
        a aVar = (a) this.E0.get();
        if (aVar != null) {
            aVar.a();
        }
    }

    public void q2(float f6) {
        if (this.Z != f6) {
            float fH0 = h0();
            this.Z = f6;
            float fH02 = h0();
            invalidateSelf();
            if (fH0 != fH02) {
                q1();
            }
        }
    }

    public void r2(int i6) {
        q2(this.f5216g0.getResources().getDimension(i6));
    }

    public void s1(boolean z5) {
        if (this.S != z5) {
            this.S = z5;
            float fH0 = h0();
            if (!z5 && this.f5230u0) {
                this.f5230u0 = false;
            }
            float fH02 = h0();
            invalidateSelf();
            if (fH0 != fH02) {
                q1();
            }
        }
    }

    public void s2(int i6) {
        this.H0 = i6;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j6);
        }
    }

    @Override // h3.g, android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (this.f5232w0 != i6) {
            this.f5232w0 = i6;
            invalidateSelf();
        }
    }

    @Override // h3.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f5233x0 != colorFilter) {
            this.f5233x0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // h3.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f5236z0 != colorStateList) {
            this.f5236z0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // h3.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.A0 != mode) {
            this.A0 = mode;
            this.f5234y0 = a3.a.a(this, this.f5236z0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        if (I2()) {
            visible |= this.I.setVisible(z5, z6);
        }
        if (H2()) {
            visible |= this.U.setVisible(z5, z6);
        }
        if (J2()) {
            visible |= this.N.setVisible(z5, z6);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t1(int i6) {
        s1(this.f5216g0.getResources().getBoolean(i6));
    }

    public void t2(ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            L2();
            onStateChange(getState());
        }
    }

    public void u1(Drawable drawable) {
        if (this.U != drawable) {
            float fH0 = h0();
            this.U = drawable;
            float fH02 = h0();
            K2(this.U);
            f0(this.U);
            invalidateSelf();
            if (fH0 != fH02) {
                q1();
            }
        }
    }

    public void u2(int i6) {
        t2(e.b.c(this.f5216g0, i6));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v1(int i6) {
        u1(e.b.d(this.f5216g0, i6));
    }

    void v2(boolean z5) {
        this.G0 = z5;
    }

    public void w1(ColorStateList colorStateList) {
        if (this.V != colorStateList) {
            this.V = colorStateList;
            if (p0()) {
                x.b.o(this.U, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void w2(c cVar) {
        this.W = cVar;
    }

    public void x1(int i6) {
        w1(e.b.c(this.f5216g0, i6));
    }

    public void x2(int i6) {
        w2(c.c(this.f5216g0, i6));
    }

    public void y1(int i6) {
        z1(this.f5216g0.getResources().getBoolean(i6));
    }

    public void y2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        if (TextUtils.equals(this.G, charSequence)) {
            return;
        }
        this.G = charSequence;
        this.f5223n0.i(true);
        invalidateSelf();
        q1();
    }

    public void z1(boolean z5) {
        if (this.T != z5) {
            boolean zH2 = H2();
            this.T = z5;
            boolean zH22 = H2();
            if (zH2 != zH22) {
                if (zH22) {
                    f0(this.U);
                } else {
                    K2(this.U);
                }
                invalidateSelf();
                q1();
            }
        }
    }

    public void z2(d dVar) {
        this.f5223n0.h(dVar, this.f5216g0);
    }
}
