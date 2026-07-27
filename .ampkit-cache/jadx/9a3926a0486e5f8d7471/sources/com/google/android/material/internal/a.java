package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import c0.p;
import com.google.android.material.internal.g;
import e0.b0;
import e3.a;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final boolean f5363j0 = false;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Paint f5364k0 = null;
    private e3.a A;
    private CharSequence B;
    private CharSequence C;
    private boolean D;
    private boolean F;
    private Bitmap G;
    private Paint H;
    private float I;
    private float J;
    private int[] K;
    private boolean L;
    private final TextPaint M;
    private final TextPaint N;
    private TimeInterpolator O;
    private TimeInterpolator P;
    private float Q;
    private float R;
    private float S;
    private ColorStateList T;
    private float U;
    private float V;
    private float W;
    private ColorStateList X;
    private float Y;
    private float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f5365a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private StaticLayout f5366a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5367b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f5368b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f5369c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f5370c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5371d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f5372d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f5373e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private CharSequence f5374e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f5375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f5379h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Rect f5381i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f5383j;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f5388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f5389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f5390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f5391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f5392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f5393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f5394u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f5395v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Typeface f5396w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Typeface f5397x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Typeface f5398y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private e3.a f5399z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5384k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5385l = 16;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f5386m = 15.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f5387n = 15.0f;
    private boolean E = true;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f5376f0 = 1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f5378g0 = 0.0f;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f5380h0 = 1.0f;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f5382i0 = g.f5413n;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    class C0048a implements a.InterfaceC0159a {
        C0048a() {
        }

        @Override // e3.a.InterfaceC0159a
        public void a(Typeface typeface) {
            a.this.R(typeface);
        }
    }

    public a(View view) {
        this.f5365a = view;
        TextPaint textPaint = new TextPaint(129);
        this.M = textPaint;
        this.N = new TextPaint(textPaint);
        this.f5381i = new Rect();
        this.f5379h = new Rect();
        this.f5383j = new RectF();
        this.f5375f = f();
    }

    private void A(TextPaint textPaint) {
        textPaint.setTextSize(this.f5386m);
        textPaint.setTypeface(this.f5397x);
        textPaint.setLetterSpacing(this.Z);
    }

    private void B(float f6) {
        if (this.f5371d) {
            this.f5383j.set(f6 < this.f5375f ? this.f5379h : this.f5381i);
            return;
        }
        this.f5383j.left = G(this.f5379h.left, this.f5381i.left, f6, this.O);
        this.f5383j.top = G(this.f5390q, this.f5391r, f6, this.O);
        this.f5383j.right = G(this.f5379h.right, this.f5381i.right, f6, this.O);
        this.f5383j.bottom = G(this.f5379h.bottom, this.f5381i.bottom, f6, this.O);
    }

    private static boolean C(float f6, float f7) {
        return Math.abs(f6 - f7) < 0.001f;
    }

    private boolean D() {
        return b0.B(this.f5365a) == 1;
    }

    private boolean F(CharSequence charSequence, boolean z5) {
        return (z5 ? p.f3251d : p.f3250c).a(charSequence, 0, charSequence.length());
    }

    private static float G(float f6, float f7, float f8, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f8 = timeInterpolator.getInterpolation(f8);
        }
        return v2.a.a(f6, f7, f8);
    }

    private static boolean K(Rect rect, int i6, int i7, int i8, int i9) {
        return rect.left == i6 && rect.top == i7 && rect.right == i8 && rect.bottom == i9;
    }

    private void O(float f6) {
        this.f5368b0 = f6;
        b0.c0(this.f5365a);
    }

    private boolean S(Typeface typeface) {
        e3.a aVar = this.A;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f5396w == typeface) {
            return false;
        }
        this.f5396w = typeface;
        return true;
    }

    private void V(float f6) {
        this.f5370c0 = f6;
        b0.c0(this.f5365a);
    }

    private boolean Z(Typeface typeface) {
        e3.a aVar = this.f5399z;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f5397x == typeface) {
            return false;
        }
        this.f5397x = typeface;
        return true;
    }

    private static int a(int i6, int i7, float f6) {
        float f7 = 1.0f - f6;
        return Color.argb((int) ((Color.alpha(i6) * f7) + (Color.alpha(i7) * f6)), (int) ((Color.red(i6) * f7) + (Color.red(i7) * f6)), (int) ((Color.green(i6) * f7) + (Color.green(i7) * f6)), (int) ((Color.blue(i6) * f7) + (Color.blue(i7) * f6)));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b(boolean z5) {
        float fAscent;
        int i6;
        float fCenterX;
        float fMeasureText;
        StaticLayout staticLayout;
        int i7;
        int i8;
        float fCenterX2;
        float f6;
        StaticLayout staticLayout2;
        float f7 = this.J;
        j(this.f5387n, z5);
        CharSequence charSequence = this.C;
        if (charSequence != null && (staticLayout2 = this.f5366a0) != null) {
            this.f5374e0 = TextUtils.ellipsize(charSequence, this.M, staticLayout2.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.f5374e0;
        float fMeasureText2 = charSequence2 != null ? this.M.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int iB = e0.d.b(this.f5385l, this.D ? 1 : 0);
        int i9 = iB & 112;
        if (i9 == 48) {
            fAscent = this.f5381i.top;
        } else {
            if (i9 != 80) {
                this.f5391r = this.f5381i.centerY() - ((this.M.descent() - this.M.ascent()) / 2.0f);
                i6 = iB & 8388615;
                if (i6 != 1) {
                    fCenterX = this.f5381i.centerX();
                    fMeasureText2 /= 2.0f;
                } else {
                    if (i6 != 5) {
                        this.f5393t = this.f5381i.left;
                        j(this.f5386m, z5);
                        float height = this.f5366a0 != null ? r13.getHeight() : 0.0f;
                        CharSequence charSequence3 = this.C;
                        fMeasureText = charSequence3 != null ? this.M.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
                        staticLayout = this.f5366a0;
                        if (staticLayout != null && this.f5376f0 > 1) {
                            fMeasureText = staticLayout.getWidth();
                        }
                        StaticLayout staticLayout3 = this.f5366a0;
                        this.f5372d0 = staticLayout3 != null ? this.f5376f0 > 1 ? staticLayout3.getLineStart(0) : staticLayout3.getLineLeft(0) : 0.0f;
                        int iB2 = e0.d.b(this.f5384k, this.D ? 1 : 0);
                        i7 = iB2 & 112;
                        if (i7 != 48) {
                            this.f5390q = i7 != 80 ? this.f5379h.centerY() - (height / 2.0f) : (this.f5379h.bottom - height) + this.M.descent();
                        } else {
                            this.f5390q = this.f5379h.top;
                        }
                        i8 = iB2 & 8388615;
                        if (i8 == 1) {
                            fCenterX2 = this.f5379h.centerX();
                            fMeasureText /= 2.0f;
                        } else {
                            if (i8 != 5) {
                                f6 = this.f5379h.left;
                                this.f5392s = f6;
                                k();
                                b0(f7);
                            }
                            fCenterX2 = this.f5379h.right;
                        }
                        f6 = fCenterX2 - fMeasureText;
                        this.f5392s = f6;
                        k();
                        b0(f7);
                    }
                    fCenterX = this.f5381i.right;
                }
                this.f5393t = fCenterX - fMeasureText2;
                j(this.f5386m, z5);
                if (this.f5366a0 != null) {
                }
                CharSequence charSequence32 = this.C;
                if (charSequence32 != null) {
                }
                staticLayout = this.f5366a0;
                if (staticLayout != null) {
                    fMeasureText = staticLayout.getWidth();
                }
                StaticLayout staticLayout32 = this.f5366a0;
                this.f5372d0 = staticLayout32 != null ? this.f5376f0 > 1 ? staticLayout32.getLineStart(0) : staticLayout32.getLineLeft(0) : 0.0f;
                int iB22 = e0.d.b(this.f5384k, this.D ? 1 : 0);
                i7 = iB22 & 112;
                if (i7 != 48) {
                }
                i8 = iB22 & 8388615;
                if (i8 == 1) {
                }
                f6 = fCenterX2 - fMeasureText;
                this.f5392s = f6;
                k();
                b0(f7);
            }
            fAscent = this.f5381i.bottom + this.M.ascent();
        }
        this.f5391r = fAscent;
        i6 = iB & 8388615;
        if (i6 != 1) {
        }
        this.f5393t = fCenterX - fMeasureText2;
        j(this.f5386m, z5);
        if (this.f5366a0 != null) {
        }
        CharSequence charSequence322 = this.C;
        if (charSequence322 != null) {
        }
        staticLayout = this.f5366a0;
        if (staticLayout != null) {
        }
        StaticLayout staticLayout322 = this.f5366a0;
        this.f5372d0 = staticLayout322 != null ? this.f5376f0 > 1 ? staticLayout322.getLineStart(0) : staticLayout322.getLineLeft(0) : 0.0f;
        int iB222 = e0.d.b(this.f5384k, this.D ? 1 : 0);
        i7 = iB222 & 112;
        if (i7 != 48) {
        }
        i8 = iB222 & 8388615;
        if (i8 == 1) {
        }
        f6 = fCenterX2 - fMeasureText;
        this.f5392s = f6;
        k();
        b0(f7);
    }

    private void b0(float f6) {
        i(f6);
        boolean z5 = f5363j0 && this.I != 1.0f;
        this.F = z5;
        if (z5) {
            o();
        }
        b0.c0(this.f5365a);
    }

    private void d() {
        h(this.f5369c);
    }

    private float e(float f6) {
        float f7 = this.f5375f;
        return f6 <= f7 ? v2.a.b(1.0f, 0.0f, this.f5373e, f7, f6) : v2.a.b(0.0f, 1.0f, f7, 1.0f, f6);
    }

    private float f() {
        float f6 = this.f5373e;
        return f6 + ((1.0f - f6) * 0.5f);
    }

    private boolean g(CharSequence charSequence) {
        boolean zD = D();
        return this.E ? F(charSequence, zD) : zD;
    }

    private void h(float f6) {
        float f7;
        B(f6);
        if (!this.f5371d) {
            this.f5394u = G(this.f5392s, this.f5393t, f6, this.O);
            this.f5395v = G(this.f5390q, this.f5391r, f6, this.O);
            b0(G(this.f5386m, this.f5387n, f6, this.P));
            f7 = f6;
        } else if (f6 < this.f5375f) {
            this.f5394u = this.f5392s;
            this.f5395v = this.f5390q;
            b0(this.f5386m);
            f7 = 0.0f;
        } else {
            this.f5394u = this.f5393t;
            this.f5395v = this.f5391r - Math.max(0, this.f5377g);
            b0(this.f5387n);
            f7 = 1.0f;
        }
        TimeInterpolator timeInterpolator = v2.a.f14087b;
        O(1.0f - G(0.0f, 1.0f, 1.0f - f6, timeInterpolator));
        V(G(1.0f, 0.0f, f6, timeInterpolator));
        if (this.f5389p != this.f5388o) {
            this.M.setColor(a(w(), u(), f7));
        } else {
            this.M.setColor(u());
        }
        float f8 = this.Y;
        float f9 = this.Z;
        if (f8 != f9) {
            this.M.setLetterSpacing(G(f9, f8, f6, timeInterpolator));
        } else {
            this.M.setLetterSpacing(f8);
        }
        this.M.setShadowLayer(G(this.U, this.Q, f6, null), G(this.V, this.R, f6, null), G(this.W, this.S, f6, null), a(v(this.X), v(this.T), f6));
        if (this.f5371d) {
            this.M.setAlpha((int) (e(f6) * 255.0f));
        }
        b0.c0(this.f5365a);
    }

    private boolean h0() {
        return this.f5376f0 > 1 && (!this.D || this.f5371d) && !this.F;
    }

    private void i(float f6) {
        j(f6, false);
    }

    private void j(float f6, boolean z5) {
        boolean z6;
        float f7;
        boolean z7;
        if (this.B == null) {
            return;
        }
        float fWidth = this.f5381i.width();
        float fWidth2 = this.f5379h.width();
        if (C(f6, this.f5387n)) {
            f7 = this.f5387n;
            this.I = 1.0f;
            Typeface typeface = this.f5398y;
            Typeface typeface2 = this.f5396w;
            if (typeface != typeface2) {
                this.f5398y = typeface2;
                z7 = true;
            } else {
                z7 = false;
            }
        } else {
            float f8 = this.f5386m;
            Typeface typeface3 = this.f5398y;
            Typeface typeface4 = this.f5397x;
            if (typeface3 != typeface4) {
                this.f5398y = typeface4;
                z6 = true;
            } else {
                z6 = false;
            }
            if (C(f6, f8)) {
                this.I = 1.0f;
            } else {
                this.I = f6 / this.f5386m;
            }
            float f9 = this.f5387n / this.f5386m;
            fWidth = (!z5 && fWidth2 * f9 > fWidth) ? Math.min(fWidth / f9, fWidth2) : fWidth2;
            f7 = f8;
            z7 = z6;
        }
        if (fWidth > 0.0f) {
            z7 = this.J != f7 || this.L || z7;
            this.J = f7;
            this.L = false;
        }
        if (this.C == null || z7) {
            this.M.setTextSize(this.J);
            this.M.setTypeface(this.f5398y);
            this.M.setLinearText(this.I != 1.0f);
            this.D = g(this.B);
            StaticLayout staticLayoutL = l(h0() ? this.f5376f0 : 1, fWidth, this.D);
            this.f5366a0 = staticLayoutL;
            this.C = staticLayoutL.getText();
        }
    }

    private void k() {
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
    }

    private StaticLayout l(int i6, float f6, boolean z5) {
        StaticLayout staticLayoutA;
        try {
            staticLayoutA = g.c(this.B, this.M, (int) f6).e(TextUtils.TruncateAt.END).h(z5).d(Layout.Alignment.ALIGN_NORMAL).g(false).j(i6).i(this.f5378g0, this.f5380h0).f(this.f5382i0).a();
        } catch (g.a e6) {
            Log.e("CollapsingTextHelper", e6.getCause().getMessage(), e6);
            staticLayoutA = null;
        }
        return (StaticLayout) d0.i.c(staticLayoutA);
    }

    private void n(Canvas canvas, float f6, float f7) {
        int alpha = this.M.getAlpha();
        canvas.translate(f6, f7);
        float f8 = alpha;
        this.M.setAlpha((int) (this.f5370c0 * f8));
        this.f5366a0.draw(canvas);
        this.M.setAlpha((int) (this.f5368b0 * f8));
        int lineBaseline = this.f5366a0.getLineBaseline(0);
        CharSequence charSequence = this.f5374e0;
        float f9 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f9, this.M);
        if (this.f5371d) {
            return;
        }
        String strTrim = this.f5374e0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.M.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f5366a0.getLineEnd(0), str.length()), 0.0f, f9, (Paint) this.M);
    }

    private void o() {
        if (this.G != null || this.f5379h.isEmpty() || TextUtils.isEmpty(this.C)) {
            return;
        }
        h(0.0f);
        int width = this.f5366a0.getWidth();
        int height = this.f5366a0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.G = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f5366a0.draw(new Canvas(this.G));
        if (this.H == null) {
            this.H = new Paint(3);
        }
    }

    private float s(int i6, int i7) {
        return (i7 == 17 || (i7 & 7) == 1) ? (i6 / 2.0f) - (c() / 2.0f) : ((i7 & 8388613) == 8388613 || (i7 & 5) == 5) ? this.D ? this.f5381i.left : this.f5381i.right - c() : this.D ? this.f5381i.right - c() : this.f5381i.left;
    }

    private float t(RectF rectF, int i6, int i7) {
        return (i7 == 17 || (i7 & 7) == 1) ? (i6 / 2.0f) + (c() / 2.0f) : ((i7 & 8388613) == 8388613 || (i7 & 5) == 5) ? this.D ? rectF.left + c() : this.f5381i.right : this.D ? this.f5381i.right : rectF.left + c();
    }

    private int v(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.K;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int w() {
        return v(this.f5388o);
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f5387n);
        textPaint.setTypeface(this.f5396w);
        textPaint.setLetterSpacing(this.Y);
    }

    public final boolean E() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f5389p;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f5388o) != null && colorStateList.isStateful());
    }

    void H() {
        this.f5367b = this.f5381i.width() > 0 && this.f5381i.height() > 0 && this.f5379h.width() > 0 && this.f5379h.height() > 0;
    }

    public void I() {
        J(false);
    }

    public void J(boolean z5) {
        if ((this.f5365a.getHeight() <= 0 || this.f5365a.getWidth() <= 0) && !z5) {
            return;
        }
        b(z5);
        d();
    }

    public void L(int i6, int i7, int i8, int i9) {
        if (K(this.f5381i, i6, i7, i8, i9)) {
            return;
        }
        this.f5381i.set(i6, i7, i8, i9);
        this.L = true;
        H();
    }

    public void M(Rect rect) {
        L(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void N(int i6) {
        e3.d dVar = new e3.d(this.f5365a.getContext(), i6);
        ColorStateList colorStateList = dVar.f9693a;
        if (colorStateList != null) {
            this.f5389p = colorStateList;
        }
        float f6 = dVar.f9706n;
        if (f6 != 0.0f) {
            this.f5387n = f6;
        }
        ColorStateList colorStateList2 = dVar.f9696d;
        if (colorStateList2 != null) {
            this.T = colorStateList2;
        }
        this.R = dVar.f9701i;
        this.S = dVar.f9702j;
        this.Q = dVar.f9703k;
        this.Y = dVar.f9705m;
        e3.a aVar = this.A;
        if (aVar != null) {
            aVar.c();
        }
        this.A = new e3.a(new C0048a(), dVar.e());
        dVar.h(this.f5365a.getContext(), this.A);
        I();
    }

    public void P(ColorStateList colorStateList) {
        if (this.f5389p != colorStateList) {
            this.f5389p = colorStateList;
            I();
        }
    }

    public void Q(int i6) {
        if (this.f5385l != i6) {
            this.f5385l = i6;
            I();
        }
    }

    public void R(Typeface typeface) {
        if (S(typeface)) {
            I();
        }
    }

    public void T(int i6, int i7, int i8, int i9) {
        if (K(this.f5379h, i6, i7, i8, i9)) {
            return;
        }
        this.f5379h.set(i6, i7, i8, i9);
        this.L = true;
        H();
    }

    public void U(Rect rect) {
        T(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void W(ColorStateList colorStateList) {
        if (this.f5388o != colorStateList) {
            this.f5388o = colorStateList;
            I();
        }
    }

    public void X(int i6) {
        if (this.f5384k != i6) {
            this.f5384k = i6;
            I();
        }
    }

    public void Y(float f6) {
        if (this.f5386m != f6) {
            this.f5386m = f6;
            I();
        }
    }

    public void a0(float f6) {
        float fA = z.a.a(f6, 0.0f, 1.0f);
        if (fA != this.f5369c) {
            this.f5369c = fA;
            d();
        }
    }

    public float c() {
        if (this.B == null) {
            return 0.0f;
        }
        z(this.N);
        TextPaint textPaint = this.N;
        CharSequence charSequence = this.B;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public void c0(TimeInterpolator timeInterpolator) {
        this.O = timeInterpolator;
        I();
    }

    public final boolean d0(int[] iArr) {
        this.K = iArr;
        if (!E()) {
            return false;
        }
        I();
        return true;
    }

    public void e0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.B, charSequence)) {
            this.B = charSequence;
            this.C = null;
            k();
            I();
        }
    }

    public void f0(TimeInterpolator timeInterpolator) {
        this.P = timeInterpolator;
        I();
    }

    public void g0(Typeface typeface) {
        boolean zS = S(typeface);
        boolean Z = Z(typeface);
        if (zS || Z) {
            I();
        }
    }

    public void m(Canvas canvas) {
        int iSave = canvas.save();
        if (this.C == null || !this.f5367b) {
            return;
        }
        float lineStart = (this.f5394u + (this.f5376f0 > 1 ? this.f5366a0.getLineStart(0) : this.f5366a0.getLineLeft(0))) - (this.f5372d0 * 2.0f);
        this.M.setTextSize(this.J);
        float f6 = this.f5394u;
        float f7 = this.f5395v;
        boolean z5 = this.F && this.G != null;
        float f8 = this.I;
        if (f8 != 1.0f && !this.f5371d) {
            canvas.scale(f8, f8, f6, f7);
        }
        if (z5) {
            canvas.drawBitmap(this.G, f6, f7, this.H);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!h0() || (this.f5371d && this.f5369c <= this.f5375f)) {
            canvas.translate(f6, f7);
            this.f5366a0.draw(canvas);
        } else {
            n(canvas, lineStart, f7);
        }
        canvas.restoreToCount(iSave);
    }

    public void p(RectF rectF, int i6, int i7) {
        this.D = g(this.B);
        rectF.left = s(i6, i7);
        rectF.top = this.f5381i.top;
        rectF.right = t(rectF, i6, i7);
        rectF.bottom = this.f5381i.top + r();
    }

    public ColorStateList q() {
        return this.f5389p;
    }

    public float r() {
        z(this.N);
        return -this.N.ascent();
    }

    public int u() {
        return v(this.f5389p);
    }

    public float x() {
        A(this.N);
        return -this.N.ascent();
    }

    public float y() {
        return this.f5369c;
    }
}
