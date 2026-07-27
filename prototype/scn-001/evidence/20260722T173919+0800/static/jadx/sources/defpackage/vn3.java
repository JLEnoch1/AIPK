package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* JADX INFO: loaded from: classes3.dex */
public abstract class vn3 extends Drawable implements ValueAnimator.AnimatorUpdateListener, Animatable, Drawable.Callback {
    private float d;
    private float e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private float l;
    private float m;
    private ValueAnimator n;
    private static final Rect s = new Rect();
    public static final Property<vn3, Integer> t = new c("rotateX");
    public static final Property<vn3, Integer> u = new d("rotate");
    public static final Property<vn3, Integer> v = new e("rotateY");
    public static final Property<vn3, Integer> w = new f("translateX");
    public static final Property<vn3, Integer> x = new g("translateY");
    public static final Property<vn3, Float> y = new h("translateXPercentage");
    public static final Property<vn3, Float> z = new i("translateYPercentage");
    public static final Property<vn3, Float> A = new j("scaleX");
    public static final Property<vn3, Float> B = new k("scaleY");
    public static final Property<vn3, Float> C = new a("scale");
    public static final Property<vn3, Integer> D = new b("alpha");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f27161a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f27162b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f27163c = 1.0f;
    private int o = 255;
    protected Rect p = s;
    private Camera q = new Camera();
    private Matrix r = new Matrix();

    static class a extends ky0<vn3> {
        a(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Float get(vn3 vn3Var) {
            return Float.valueOf(vn3Var.j());
        }

        @Override // defpackage.ky0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, float f) {
            vn3Var.C(f);
        }
    }

    static class b extends dm1<vn3> {
        b(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(vn3 vn3Var) {
            return Integer.valueOf(vn3Var.getAlpha());
        }

        @Override // defpackage.dm1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, int i) {
            vn3Var.setAlpha(i);
        }
    }

    static class c extends dm1<vn3> {
        c(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(vn3 vn3Var) {
            return Integer.valueOf(vn3Var.h());
        }

        @Override // defpackage.dm1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, int i) {
            vn3Var.A(i);
        }
    }

    static class d extends dm1<vn3> {
        d(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(vn3 vn3Var) {
            return Integer.valueOf(vn3Var.g());
        }

        @Override // defpackage.dm1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, int i) {
            vn3Var.z(i);
        }
    }

    static class e extends dm1<vn3> {
        e(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(vn3 vn3Var) {
            return Integer.valueOf(vn3Var.i());
        }

        @Override // defpackage.dm1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, int i) {
            vn3Var.B(i);
        }
    }

    static class f extends dm1<vn3> {
        f(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(vn3 vn3Var) {
            return Integer.valueOf(vn3Var.m());
        }

        @Override // defpackage.dm1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, int i) {
            vn3Var.F(i);
        }
    }

    static class g extends dm1<vn3> {
        g(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer get(vn3 vn3Var) {
            return Integer.valueOf(vn3Var.o());
        }

        @Override // defpackage.dm1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, int i) {
            vn3Var.H(i);
        }
    }

    static class h extends ky0<vn3> {
        h(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Float get(vn3 vn3Var) {
            return Float.valueOf(vn3Var.n());
        }

        @Override // defpackage.ky0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, float f) {
            vn3Var.G(f);
        }
    }

    static class i extends ky0<vn3> {
        i(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Float get(vn3 vn3Var) {
            return Float.valueOf(vn3Var.p());
        }

        @Override // defpackage.ky0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, float f) {
            vn3Var.I(f);
        }
    }

    static class j extends ky0<vn3> {
        j(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Float get(vn3 vn3Var) {
            return Float.valueOf(vn3Var.k());
        }

        @Override // defpackage.ky0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, float f) {
            vn3Var.D(f);
        }
    }

    static class k extends ky0<vn3> {
        k(String str) {
            super(str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Float get(vn3 vn3Var) {
            return Float.valueOf(vn3Var.l());
        }

        @Override // defpackage.ky0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(vn3 vn3Var, float f) {
            vn3Var.E(f);
        }
    }

    public void A(int i2) {
        this.g = i2;
    }

    public void B(int i2) {
        this.h = i2;
    }

    public void C(float f2) {
        this.f27161a = f2;
        D(f2);
        E(f2);
    }

    public void D(float f2) {
        this.f27162b = f2;
    }

    public void E(float f2) {
        this.f27163c = f2;
    }

    public void F(int i2) {
        this.i = i2;
    }

    public void G(float f2) {
        this.l = f2;
    }

    public void H(int i2) {
        this.j = i2;
    }

    public void I(float f2) {
        this.m = f2;
    }

    public Rect a(Rect rect) {
        int iMin = Math.min(rect.width(), rect.height());
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY();
        int i2 = iMin / 2;
        return new Rect(iCenterX - i2, iCenterY - i2, iCenterX + i2, iCenterY + i2);
    }

    protected abstract void b(Canvas canvas);

    public abstract int c();

    public Rect d() {
        return this.p;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iM = m();
        if (iM == 0) {
            iM = (int) (getBounds().width() * n());
        }
        int iO = o();
        if (iO == 0) {
            iO = (int) (getBounds().height() * p());
        }
        canvas.translate(iM, iO);
        canvas.scale(k(), l(), e(), f());
        canvas.rotate(g(), e(), f());
        if (h() != 0 || i() != 0) {
            this.q.save();
            this.q.rotateX(h());
            this.q.rotateY(i());
            this.q.getMatrix(this.r);
            this.r.preTranslate(-e(), -f());
            this.r.postTranslate(e(), f());
            this.q.restore();
            canvas.concat(this.r);
        }
        b(canvas);
    }

    public float e() {
        return this.d;
    }

    public float f() {
        return this.e;
    }

    public int g() {
        return this.k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public int h() {
        return this.g;
    }

    public int i() {
        return this.h;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return a9.a(this.n);
    }

    public float j() {
        return this.f27161a;
    }

    public float k() {
        return this.f27162b;
    }

    public float l() {
        return this.f27163c;
    }

    public int m() {
        return this.i;
    }

    public float n() {
        return this.l;
    }

    public int o() {
        return this.j;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        w(rect);
    }

    public float p() {
        return this.m;
    }

    public ValueAnimator q() {
        if (this.n == null) {
            this.n = r();
        }
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(this);
            this.n.setStartDelay(this.f);
        }
        return this.n;
    }

    public abstract ValueAnimator r();

    public void s() {
        this.f27161a = 1.0f;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0.0f;
        this.m = 0.0f;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.o = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (a9.c(this.n)) {
            return;
        }
        ValueAnimator valueAnimatorQ = q();
        this.n = valueAnimatorQ;
        if (valueAnimatorQ == null) {
            return;
        }
        a9.d(valueAnimatorQ);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (a9.c(this.n)) {
            this.n.removeAllUpdateListeners();
            this.n.end();
            s();
        }
    }

    public vn3 t(int i2) {
        this.f = i2;
        return this;
    }

    public abstract void u(int i2);

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }

    public void v(int i2, int i3, int i4, int i5) {
        this.p = new Rect(i2, i3, i4, i5);
        x(d().centerX());
        y(d().centerY());
    }

    public void w(Rect rect) {
        v(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void x(float f2) {
        this.d = f2;
    }

    public void y(float f2) {
        this.e = f2;
    }

    public void z(int i2) {
        this.k = i2;
    }
}
