package h3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import h3.k;
import h3.l;
import h3.m;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements x.e, n {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f10858x = "g";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Paint f10859y = new Paint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f10860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m.g[] f10861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m.g[] f10862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BitSet f10863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f10864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Matrix f10865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Path f10866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Path f10867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f10868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f10869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Region f10870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Region f10871m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private k f10872n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Paint f10873o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Paint f10874p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final g3.a f10875q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l.b f10876r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final l f10877s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private PorterDuffColorFilter f10878t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuffColorFilter f10879u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final RectF f10880v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f10881w;

    class a implements l.b {
        a() {
        }

        @Override // h3.l.b
        public void a(m mVar, Matrix matrix, int i6) {
            g.this.f10863e.set(i6 + 4, mVar.e());
            g.this.f10862d[i6] = mVar.f(matrix);
        }

        @Override // h3.l.b
        public void b(m mVar, Matrix matrix, int i6) {
            g.this.f10863e.set(i6, mVar.e());
            g.this.f10861c[i6] = mVar.f(matrix);
        }
    }

    class b implements k.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f10883a;

        b(float f6) {
            this.f10883a = f6;
        }

        @Override // h3.k.c
        public h3.c a(h3.c cVar) {
            return cVar instanceof i ? cVar : new h3.b(this.f10883a, cVar);
        }
    }

    static final class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k f10885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b3.a f10886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f10887c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f10888d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f10889e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ColorStateList f10890f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f10891g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f10892h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Rect f10893i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f10894j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f10895k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f10896l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f10897m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f10898n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f10899o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f10900p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f10901q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f10902r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f10903s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f10904t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f10905u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Paint.Style f10906v;

        public c(c cVar) {
            this.f10888d = null;
            this.f10889e = null;
            this.f10890f = null;
            this.f10891g = null;
            this.f10892h = PorterDuff.Mode.SRC_IN;
            this.f10893i = null;
            this.f10894j = 1.0f;
            this.f10895k = 1.0f;
            this.f10897m = 255;
            this.f10898n = 0.0f;
            this.f10899o = 0.0f;
            this.f10900p = 0.0f;
            this.f10901q = 0;
            this.f10902r = 0;
            this.f10903s = 0;
            this.f10904t = 0;
            this.f10905u = false;
            this.f10906v = Paint.Style.FILL_AND_STROKE;
            this.f10885a = cVar.f10885a;
            this.f10886b = cVar.f10886b;
            this.f10896l = cVar.f10896l;
            this.f10887c = cVar.f10887c;
            this.f10888d = cVar.f10888d;
            this.f10889e = cVar.f10889e;
            this.f10892h = cVar.f10892h;
            this.f10891g = cVar.f10891g;
            this.f10897m = cVar.f10897m;
            this.f10894j = cVar.f10894j;
            this.f10903s = cVar.f10903s;
            this.f10901q = cVar.f10901q;
            this.f10905u = cVar.f10905u;
            this.f10895k = cVar.f10895k;
            this.f10898n = cVar.f10898n;
            this.f10899o = cVar.f10899o;
            this.f10900p = cVar.f10900p;
            this.f10902r = cVar.f10902r;
            this.f10904t = cVar.f10904t;
            this.f10890f = cVar.f10890f;
            this.f10906v = cVar.f10906v;
            if (cVar.f10893i != null) {
                this.f10893i = new Rect(cVar.f10893i);
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this, null);
            gVar.f10864f = true;
            return gVar;
        }

        public c(k kVar, b3.a aVar) {
            this.f10888d = null;
            this.f10889e = null;
            this.f10890f = null;
            this.f10891g = null;
            this.f10892h = PorterDuff.Mode.SRC_IN;
            this.f10893i = null;
            this.f10894j = 1.0f;
            this.f10895k = 1.0f;
            this.f10897m = 255;
            this.f10898n = 0.0f;
            this.f10899o = 0.0f;
            this.f10900p = 0.0f;
            this.f10901q = 0;
            this.f10902r = 0;
            this.f10903s = 0;
            this.f10904t = 0;
            this.f10905u = false;
            this.f10906v = Paint.Style.FILL_AND_STROKE;
            this.f10885a = kVar;
            this.f10886b = aVar;
        }
    }

    public g() {
        this(new k());
    }

    private float C() {
        if (J()) {
            return this.f10874p.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean H() {
        c cVar = this.f10860b;
        int i6 = cVar.f10901q;
        return i6 != 1 && cVar.f10902r > 0 && (i6 == 2 || R());
    }

    private boolean I() {
        Paint.Style style = this.f10860b.f10906v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean J() {
        Paint.Style style = this.f10860b.f10906v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f10874p.getStrokeWidth() > 0.0f;
    }

    private void L() {
        super.invalidateSelf();
    }

    private void O(Canvas canvas) {
        if (H()) {
            canvas.save();
            Q(canvas);
            if (this.f10881w) {
                int iWidth = (int) (this.f10880v.width() - getBounds().width());
                int iHeight = (int) (this.f10880v.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f10880v.width()) + (this.f10860b.f10902r * 2) + iWidth, ((int) this.f10880v.height()) + (this.f10860b.f10902r * 2) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f6 = (getBounds().left - this.f10860b.f10902r) - iWidth;
                float f7 = (getBounds().top - this.f10860b.f10902r) - iHeight;
                canvas2.translate(-f6, -f7);
                n(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f6, f7, (Paint) null);
                bitmapCreateBitmap.recycle();
            } else {
                n(canvas);
            }
            canvas.restore();
        }
    }

    private static int P(int i6, int i7) {
        return (i6 * (i7 + (i7 >>> 7))) >>> 8;
    }

    private void Q(Canvas canvas) {
        canvas.translate(z(), A());
    }

    private boolean c0(int[] iArr) {
        boolean z5;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f10860b.f10888d == null || color2 == (colorForState2 = this.f10860b.f10888d.getColorForState(iArr, (color2 = this.f10873o.getColor())))) {
            z5 = false;
        } else {
            this.f10873o.setColor(colorForState2);
            z5 = true;
        }
        if (this.f10860b.f10889e == null || color == (colorForState = this.f10860b.f10889e.getColorForState(iArr, (color = this.f10874p.getColor())))) {
            return z5;
        }
        this.f10874p.setColor(colorForState);
        return true;
    }

    private boolean d0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f10878t;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f10879u;
        c cVar = this.f10860b;
        this.f10878t = k(cVar.f10891g, cVar.f10892h, this.f10873o, true);
        c cVar2 = this.f10860b;
        this.f10879u = k(cVar2.f10890f, cVar2.f10892h, this.f10874p, false);
        c cVar3 = this.f10860b;
        if (cVar3.f10905u) {
            this.f10875q.d(cVar3.f10891g.getColorForState(getState(), 0));
        }
        return (d0.d.a(porterDuffColorFilter, this.f10878t) && d0.d.a(porterDuffColorFilter2, this.f10879u)) ? false : true;
    }

    private void e0() {
        float fG = G();
        this.f10860b.f10902r = (int) Math.ceil(0.75f * fG);
        this.f10860b.f10903s = (int) Math.ceil(fG * 0.25f);
        d0();
        L();
    }

    private PorterDuffColorFilter f(Paint paint, boolean z5) {
        int color;
        int iL;
        if (!z5 || (iL = l((color = paint.getColor()))) == color) {
            return null;
        }
        return new PorterDuffColorFilter(iL, PorterDuff.Mode.SRC_IN);
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f10860b.f10894j != 1.0f) {
            this.f10865g.reset();
            Matrix matrix = this.f10865g;
            float f6 = this.f10860b.f10894j;
            matrix.setScale(f6, f6, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f10865g);
        }
        path.computeBounds(this.f10880v, true);
    }

    private void i() {
        k kVarY = B().y(new b(-C()));
        this.f10872n = kVarY;
        this.f10877s.d(kVarY, this.f10860b.f10895k, v(), this.f10867i);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z5) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z5) {
            colorForState = l(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z5) {
        return (colorStateList == null || mode == null) ? f(paint, z5) : j(colorStateList, mode, z5);
    }

    public static g m(Context context, float f6) {
        int iB = y2.a.b(context, u2.a.f13709l, g.class.getSimpleName());
        g gVar = new g();
        gVar.K(context);
        gVar.U(ColorStateList.valueOf(iB));
        gVar.T(f6);
        return gVar;
    }

    private void n(Canvas canvas) {
        if (this.f10863e.cardinality() > 0) {
            Log.w(f10858x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f10860b.f10903s != 0) {
            canvas.drawPath(this.f10866h, this.f10875q.c());
        }
        for (int i6 = 0; i6 < 4; i6++) {
            this.f10861c[i6].b(this.f10875q, this.f10860b.f10902r, canvas);
            this.f10862d[i6].b(this.f10875q, this.f10860b.f10902r, canvas);
        }
        if (this.f10881w) {
            int iZ = z();
            int iA = A();
            canvas.translate(-iZ, -iA);
            canvas.drawPath(this.f10866h, f10859y);
            canvas.translate(iZ, iA);
        }
    }

    private void o(Canvas canvas) {
        q(canvas, this.f10873o, this.f10866h, this.f10860b.f10885a, u());
    }

    private void q(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.t().a(rectF) * this.f10860b.f10895k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    private void r(Canvas canvas) {
        q(canvas, this.f10874p, this.f10867i, this.f10872n, v());
    }

    private RectF v() {
        this.f10869k.set(u());
        float fC = C();
        this.f10869k.inset(fC, fC);
        return this.f10869k;
    }

    public int A() {
        return (int) (((double) this.f10860b.f10903s) * Math.cos(Math.toRadians(r0.f10904t)));
    }

    public k B() {
        return this.f10860b.f10885a;
    }

    public float D() {
        return this.f10860b.f10885a.r().a(u());
    }

    public float E() {
        return this.f10860b.f10885a.t().a(u());
    }

    public float F() {
        return this.f10860b.f10900p;
    }

    public float G() {
        return w() + F();
    }

    public void K(Context context) {
        this.f10860b.f10886b = new b3.a(context);
        e0();
    }

    public boolean M() {
        b3.a aVar = this.f10860b.f10886b;
        return aVar != null && aVar.d();
    }

    public boolean N() {
        return this.f10860b.f10885a.u(u());
    }

    public boolean R() {
        return (N() || this.f10866h.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void S(h3.c cVar) {
        setShapeAppearanceModel(this.f10860b.f10885a.x(cVar));
    }

    public void T(float f6) {
        c cVar = this.f10860b;
        if (cVar.f10899o != f6) {
            cVar.f10899o = f6;
            e0();
        }
    }

    public void U(ColorStateList colorStateList) {
        c cVar = this.f10860b;
        if (cVar.f10888d != colorStateList) {
            cVar.f10888d = colorStateList;
            onStateChange(getState());
        }
    }

    public void V(float f6) {
        c cVar = this.f10860b;
        if (cVar.f10895k != f6) {
            cVar.f10895k = f6;
            this.f10864f = true;
            invalidateSelf();
        }
    }

    public void W(int i6, int i7, int i8, int i9) {
        c cVar = this.f10860b;
        if (cVar.f10893i == null) {
            cVar.f10893i = new Rect();
        }
        this.f10860b.f10893i.set(i6, i7, i8, i9);
        invalidateSelf();
    }

    public void X(float f6) {
        c cVar = this.f10860b;
        if (cVar.f10898n != f6) {
            cVar.f10898n = f6;
            e0();
        }
    }

    public void Y(float f6, int i6) {
        b0(f6);
        a0(ColorStateList.valueOf(i6));
    }

    public void Z(float f6, ColorStateList colorStateList) {
        b0(f6);
        a0(colorStateList);
    }

    public void a0(ColorStateList colorStateList) {
        c cVar = this.f10860b;
        if (cVar.f10889e != colorStateList) {
            cVar.f10889e = colorStateList;
            onStateChange(getState());
        }
    }

    public void b0(float f6) {
        this.f10860b.f10896l = f6;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f10873o.setColorFilter(this.f10878t);
        int alpha = this.f10873o.getAlpha();
        this.f10873o.setAlpha(P(alpha, this.f10860b.f10897m));
        this.f10874p.setColorFilter(this.f10879u);
        this.f10874p.setStrokeWidth(this.f10860b.f10896l);
        int alpha2 = this.f10874p.getAlpha();
        this.f10874p.setAlpha(P(alpha2, this.f10860b.f10897m));
        if (this.f10864f) {
            i();
            g(u(), this.f10866h);
            this.f10864f = false;
        }
        O(canvas);
        if (I()) {
            o(canvas);
        }
        if (J()) {
            r(canvas);
        }
        this.f10873o.setAlpha(alpha);
        this.f10874p.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f10860b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f10860b.f10901q == 2) {
            return;
        }
        if (N()) {
            outline.setRoundRect(getBounds(), D() * this.f10860b.f10895k);
            return;
        }
        g(u(), this.f10866h);
        if (this.f10866h.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(this.f10866h);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f10860b.f10893i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f10870l.set(getBounds());
        g(u(), this.f10866h);
        this.f10871m.setPath(this.f10866h, this.f10870l);
        this.f10870l.op(this.f10871m, Region.Op.DIFFERENCE);
        return this.f10870l;
    }

    protected final void h(RectF rectF, Path path) {
        l lVar = this.f10877s;
        c cVar = this.f10860b;
        lVar.e(cVar.f10885a, cVar.f10895k, rectF, this.f10876r, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f10864f = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f10860b.f10891g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f10860b.f10890f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f10860b.f10889e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f10860b.f10888d) != null && colorStateList4.isStateful())));
    }

    protected int l(int i6) {
        float fG = G() + y();
        b3.a aVar = this.f10860b.f10886b;
        return aVar != null ? aVar.c(i6, fG) : i6;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f10860b = new c(this.f10860b);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f10864f = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.h.b
    protected boolean onStateChange(int[] iArr) {
        boolean z5 = c0(iArr) || d0();
        if (z5) {
            invalidateSelf();
        }
        return z5;
    }

    protected void p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        q(canvas, paint, path, this.f10860b.f10885a, rectF);
    }

    public float s() {
        return this.f10860b.f10885a.j().a(u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        c cVar = this.f10860b;
        if (cVar.f10897m != i6) {
            cVar.f10897m = i6;
            L();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10860b.f10887c = colorFilter;
        L();
    }

    @Override // h3.n
    public void setShapeAppearanceModel(k kVar) {
        this.f10860b.f10885a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f10860b.f10891g = colorStateList;
        d0();
        L();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f10860b;
        if (cVar.f10892h != mode) {
            cVar.f10892h = mode;
            d0();
            L();
        }
    }

    public float t() {
        return this.f10860b.f10885a.l().a(u());
    }

    protected RectF u() {
        this.f10868j.set(getBounds());
        return this.f10868j;
    }

    public float w() {
        return this.f10860b.f10899o;
    }

    public ColorStateList x() {
        return this.f10860b.f10888d;
    }

    public float y() {
        return this.f10860b.f10898n;
    }

    public int z() {
        return (int) (((double) this.f10860b.f10903s) * Math.sin(Math.toRadians(r0.f10904t)));
    }

    public g(Context context, AttributeSet attributeSet, int i6, int i7) {
        this(k.e(context, attributeSet, i6, i7).m());
    }

    private g(c cVar) {
        this.f10861c = new m.g[4];
        this.f10862d = new m.g[4];
        this.f10863e = new BitSet(8);
        this.f10865g = new Matrix();
        this.f10866h = new Path();
        this.f10867i = new Path();
        this.f10868j = new RectF();
        this.f10869k = new RectF();
        this.f10870l = new Region();
        this.f10871m = new Region();
        Paint paint = new Paint(1);
        this.f10873o = paint;
        Paint paint2 = new Paint(1);
        this.f10874p = paint2;
        this.f10875q = new g3.a();
        this.f10877s = Looper.getMainLooper().getThread() == Thread.currentThread() ? l.k() : new l();
        this.f10880v = new RectF();
        this.f10881w = true;
        this.f10860b = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f10859y;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        d0();
        c0(getState());
        this.f10876r = new a();
    }

    /* synthetic */ g(c cVar, a aVar) {
        this(cVar);
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }
}
