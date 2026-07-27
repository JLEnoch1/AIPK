package f;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
abstract class c extends Drawable implements Drawable.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbstractC0161c f9860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f9861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Drawable f9862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f9863e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9865g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Runnable f9868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f9869k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f9870l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f9871m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9864f = 255;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9866h = -1;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.a(true);
            c.this.invalidateSelf();
        }
    }

    static class b implements Drawable.Callback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Drawable.Callback f9873b;

        b() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f9873b;
            this.f9873b = null;
            return callback;
        }

        public b b(Drawable.Callback callback) {
            this.f9873b = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
            Drawable.Callback callback = this.f9873b;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j6);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f9873b;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: renamed from: f.c$c, reason: collision with other inner class name */
    static abstract class AbstractC0161c extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f9874a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Resources f9875b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f9876c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f9877d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f9878e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        SparseArray f9879f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Drawable[] f9880g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f9881h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f9882i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f9883j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Rect f9884k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f9885l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f9886m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f9887n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f9888o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f9889p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f9890q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f9891r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f9892s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f9893t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f9894u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f9895v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f9896w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f9897x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f9898y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f9899z;

        AbstractC0161c(AbstractC0161c abstractC0161c, c cVar, Resources resources) {
            this.f9876c = 160;
            this.f9882i = false;
            this.f9885l = false;
            this.f9897x = true;
            this.A = 0;
            this.B = 0;
            this.f9874a = cVar;
            this.f9875b = resources != null ? resources : abstractC0161c != null ? abstractC0161c.f9875b : null;
            int iF = c.f(resources, abstractC0161c != null ? abstractC0161c.f9876c : 0);
            this.f9876c = iF;
            if (abstractC0161c == null) {
                this.f9880g = new Drawable[10];
                this.f9881h = 0;
                return;
            }
            this.f9877d = abstractC0161c.f9877d;
            this.f9878e = abstractC0161c.f9878e;
            this.f9895v = true;
            this.f9896w = true;
            this.f9882i = abstractC0161c.f9882i;
            this.f9885l = abstractC0161c.f9885l;
            this.f9897x = abstractC0161c.f9897x;
            this.f9898y = abstractC0161c.f9898y;
            this.f9899z = abstractC0161c.f9899z;
            this.A = abstractC0161c.A;
            this.B = abstractC0161c.B;
            this.C = abstractC0161c.C;
            this.D = abstractC0161c.D;
            this.E = abstractC0161c.E;
            this.F = abstractC0161c.F;
            this.G = abstractC0161c.G;
            this.H = abstractC0161c.H;
            this.I = abstractC0161c.I;
            if (abstractC0161c.f9876c == iF) {
                if (abstractC0161c.f9883j) {
                    this.f9884k = new Rect(abstractC0161c.f9884k);
                    this.f9883j = true;
                }
                if (abstractC0161c.f9886m) {
                    this.f9887n = abstractC0161c.f9887n;
                    this.f9888o = abstractC0161c.f9888o;
                    this.f9889p = abstractC0161c.f9889p;
                    this.f9890q = abstractC0161c.f9890q;
                    this.f9886m = true;
                }
            }
            if (abstractC0161c.f9891r) {
                this.f9892s = abstractC0161c.f9892s;
                this.f9891r = true;
            }
            if (abstractC0161c.f9893t) {
                this.f9894u = abstractC0161c.f9894u;
                this.f9893t = true;
            }
            Drawable[] drawableArr = abstractC0161c.f9880g;
            this.f9880g = new Drawable[drawableArr.length];
            this.f9881h = abstractC0161c.f9881h;
            SparseArray sparseArray = abstractC0161c.f9879f;
            this.f9879f = sparseArray != null ? sparseArray.clone() : new SparseArray(this.f9881h);
            int i6 = this.f9881h;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f9879f.put(i7, constantState);
                    } else {
                        this.f9880g[i7] = drawableArr[i7];
                    }
                }
            }
        }

        private void e() {
            SparseArray sparseArray = this.f9879f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i6 = 0; i6 < size; i6++) {
                    this.f9880g[this.f9879f.keyAt(i6)] = s(((Drawable.ConstantState) this.f9879f.valueAt(i6)).newDrawable(this.f9875b));
                }
                this.f9879f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(this.f9899z);
            }
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f9874a);
            return drawableMutate;
        }

        public final int a(Drawable drawable) {
            int i6 = this.f9881h;
            if (i6 >= this.f9880g.length) {
                o(i6, i6 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f9874a);
            this.f9880g[i6] = drawable;
            this.f9881h++;
            this.f9878e = drawable.getChangingConfigurations() | this.f9878e;
            p();
            this.f9884k = null;
            this.f9883j = false;
            this.f9886m = false;
            this.f9895v = false;
            return i6;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i6 = this.f9881h;
                Drawable[] drawableArr = this.f9880g;
                for (int i7 = 0; i7 < i6; i7++) {
                    Drawable drawable = drawableArr[i7];
                    if (drawable != null && drawable.canApplyTheme()) {
                        drawableArr[i7].applyTheme(theme);
                        this.f9878e |= drawableArr[i7].getChangingConfigurations();
                    }
                }
                y(theme.getResources());
            }
        }

        public synchronized boolean c() {
            if (this.f9895v) {
                return this.f9896w;
            }
            e();
            this.f9895v = true;
            int i6 = this.f9881h;
            Drawable[] drawableArr = this.f9880g;
            for (int i7 = 0; i7 < i6; i7++) {
                if (drawableArr[i7].getConstantState() == null) {
                    this.f9896w = false;
                    return false;
                }
            }
            this.f9896w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i6 = this.f9881h;
            Drawable[] drawableArr = this.f9880g;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                if (drawable == null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f9879f.get(i7);
                    if (constantState != null && constantState.canApplyTheme()) {
                        return true;
                    }
                } else if (drawable.canApplyTheme()) {
                    return true;
                }
            }
            return false;
        }

        protected void d() {
            this.f9886m = true;
            e();
            int i6 = this.f9881h;
            Drawable[] drawableArr = this.f9880g;
            this.f9888o = -1;
            this.f9887n = -1;
            this.f9890q = 0;
            this.f9889p = 0;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f9887n) {
                    this.f9887n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f9888o) {
                    this.f9888o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f9889p) {
                    this.f9889p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f9890q) {
                    this.f9890q = minimumHeight;
                }
            }
        }

        final int f() {
            return this.f9880g.length;
        }

        public final Drawable g(int i6) {
            int iIndexOfKey;
            Drawable drawable = this.f9880g[i6];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f9879f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i6)) < 0) {
                return null;
            }
            Drawable drawableS = s(((Drawable.ConstantState) this.f9879f.valueAt(iIndexOfKey)).newDrawable(this.f9875b));
            this.f9880g[i6] = drawableS;
            this.f9879f.removeAt(iIndexOfKey);
            if (this.f9879f.size() == 0) {
                this.f9879f = null;
            }
            return drawableS;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f9877d | this.f9878e;
        }

        public final int h() {
            return this.f9881h;
        }

        public final int i() {
            if (!this.f9886m) {
                d();
            }
            return this.f9888o;
        }

        public final int j() {
            if (!this.f9886m) {
                d();
            }
            return this.f9890q;
        }

        public final int k() {
            if (!this.f9886m) {
                d();
            }
            return this.f9889p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f9882i) {
                return null;
            }
            Rect rect2 = this.f9884k;
            if (rect2 != null || this.f9883j) {
                return rect2;
            }
            e();
            Rect rect3 = new Rect();
            int i6 = this.f9881h;
            Drawable[] drawableArr = this.f9880g;
            for (int i7 = 0; i7 < i6; i7++) {
                if (drawableArr[i7].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i8 = rect3.left;
                    if (i8 > rect.left) {
                        rect.left = i8;
                    }
                    int i9 = rect3.top;
                    if (i9 > rect.top) {
                        rect.top = i9;
                    }
                    int i10 = rect3.right;
                    if (i10 > rect.right) {
                        rect.right = i10;
                    }
                    int i11 = rect3.bottom;
                    if (i11 > rect.bottom) {
                        rect.bottom = i11;
                    }
                }
            }
            this.f9883j = true;
            this.f9884k = rect;
            return rect;
        }

        public final int m() {
            if (!this.f9886m) {
                d();
            }
            return this.f9887n;
        }

        public final int n() {
            if (this.f9891r) {
                return this.f9892s;
            }
            e();
            int i6 = this.f9881h;
            Drawable[] drawableArr = this.f9880g;
            int opacity = i6 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i7 = 1; i7 < i6; i7++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i7].getOpacity());
            }
            this.f9892s = opacity;
            this.f9891r = true;
            return opacity;
        }

        public void o(int i6, int i7) {
            Drawable[] drawableArr = new Drawable[i7];
            System.arraycopy(this.f9880g, 0, drawableArr, 0, i6);
            this.f9880g = drawableArr;
        }

        void p() {
            this.f9891r = false;
            this.f9893t = false;
        }

        public final boolean q() {
            return this.f9885l;
        }

        abstract void r();

        public final void t(boolean z5) {
            this.f9885l = z5;
        }

        public final void u(int i6) {
            this.A = i6;
        }

        public final void v(int i6) {
            this.B = i6;
        }

        final boolean w(int i6, int i7) {
            int i8 = this.f9881h;
            Drawable[] drawableArr = this.f9880g;
            boolean z5 = false;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                if (drawable != null) {
                    boolean layoutDirection = Build.VERSION.SDK_INT >= 23 ? drawable.setLayoutDirection(i6) : false;
                    if (i9 == i7) {
                        z5 = layoutDirection;
                    }
                }
            }
            this.f9899z = i6;
            return z5;
        }

        public final void x(boolean z5) {
            this.f9882i = z5;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.f9875b = resources;
                int iF = c.f(resources, this.f9876c);
                int i6 = this.f9876c;
                this.f9876c = iF;
                if (i6 != iF) {
                    this.f9886m = false;
                    this.f9883j = false;
                }
            }
        }
    }

    c() {
    }

    private void d(Drawable drawable) {
        if (this.f9871m == null) {
            this.f9871m = new b();
        }
        drawable.setCallback(this.f9871m.b(drawable.getCallback()));
        try {
            if (this.f9860b.A <= 0 && this.f9865g) {
                drawable.setAlpha(this.f9864f);
            }
            AbstractC0161c abstractC0161c = this.f9860b;
            if (abstractC0161c.E) {
                drawable.setColorFilter(abstractC0161c.D);
            } else {
                if (abstractC0161c.H) {
                    x.b.o(drawable, abstractC0161c.F);
                }
                AbstractC0161c abstractC0161c2 = this.f9860b;
                if (abstractC0161c2.I) {
                    x.b.p(drawable, abstractC0161c2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f9860b.f9897x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                drawable.setLayoutDirection(getLayoutDirection());
            }
            drawable.setAutoMirrored(this.f9860b.C);
            Rect rect = this.f9861c;
            if (rect != null) {
                drawable.setHotspotBounds(rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.f9871m.a());
        }
    }

    private boolean e() {
        return isAutoMirrored() && x.b.f(this) == 1;
    }

    static int f(Resources resources, int i6) {
        if (resources != null) {
            i6 = resources.getDisplayMetrics().densityDpi;
        }
        if (i6 == 0) {
            return 160;
        }
        return i6;
    }

    void a(boolean z5) {
        boolean z6;
        boolean z7 = true;
        this.f9865g = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable = this.f9862d;
        if (drawable != null) {
            long j6 = this.f9869k;
            if (j6 == 0) {
                z6 = false;
            } else if (j6 <= jUptimeMillis) {
                drawable.setAlpha(this.f9864f);
                this.f9869k = 0L;
                z6 = false;
            } else {
                drawable.setAlpha(((255 - (((int) ((j6 - jUptimeMillis) * 255)) / this.f9860b.A)) * this.f9864f) / 255);
                z6 = true;
            }
        } else {
            this.f9869k = 0L;
            z6 = false;
        }
        Drawable drawable2 = this.f9863e;
        if (drawable2 != null) {
            long j7 = this.f9870l;
            if (j7 == 0) {
                z7 = z6;
            } else if (j7 <= jUptimeMillis) {
                drawable2.setVisible(false, false);
                this.f9863e = null;
                this.f9870l = 0L;
                z7 = z6;
            } else {
                drawable2.setAlpha(((((int) ((j7 - jUptimeMillis) * 255)) / this.f9860b.B) * this.f9864f) / 255);
            }
        } else {
            this.f9870l = 0L;
            z7 = z6;
        }
        if (z5 && z7) {
            scheduleSelf(this.f9868j, jUptimeMillis + 16);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f9860b.b(theme);
    }

    abstract AbstractC0161c b();

    int c() {
        return this.f9866h;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f9860b.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f9862d;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f9863e;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean g(int i6) {
        if (i6 == this.f9866h) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f9860b.B > 0) {
            Drawable drawable = this.f9863e;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f9862d;
            if (drawable2 != null) {
                this.f9863e = drawable2;
                this.f9870l = ((long) this.f9860b.B) + jUptimeMillis;
            } else {
                this.f9863e = null;
                this.f9870l = 0L;
            }
        } else {
            Drawable drawable3 = this.f9862d;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i6 >= 0) {
            AbstractC0161c abstractC0161c = this.f9860b;
            if (i6 < abstractC0161c.f9881h) {
                Drawable drawableG = abstractC0161c.g(i6);
                this.f9862d = drawableG;
                this.f9866h = i6;
                if (drawableG != null) {
                    int i7 = this.f9860b.A;
                    if (i7 > 0) {
                        this.f9869k = jUptimeMillis + ((long) i7);
                    }
                    d(drawableG);
                }
            } else {
                this.f9862d = null;
                this.f9866h = -1;
            }
        }
        if (this.f9869k != 0 || this.f9870l != 0) {
            Runnable runnable = this.f9868j;
            if (runnable == null) {
                this.f9868j = new a();
            } else {
                unscheduleSelf(runnable);
            }
            a(true);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9864f;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f9860b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f9860b.c()) {
            return null;
        }
        this.f9860b.f9877d = getChangingConfigurations();
        return this.f9860b;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f9862d;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f9861c;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f9860b.q()) {
            return this.f9860b.i();
        }
        Drawable drawable = this.f9862d;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f9860b.q()) {
            return this.f9860b.m();
        }
        Drawable drawable = this.f9862d;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f9860b.q()) {
            return this.f9860b.j();
        }
        Drawable drawable = this.f9862d;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f9860b.q()) {
            return this.f9860b.k();
        }
        Drawable drawable = this.f9862d;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f9862d;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f9860b.n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f9862d;
        if (drawable != null) {
            drawable.getOutline(outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectL = this.f9860b.l();
        if (rectL != null) {
            rect.set(rectL);
            padding = (rectL.right | ((rectL.left | rectL.top) | rectL.bottom)) != 0;
        } else {
            Drawable drawable = this.f9862d;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i6 = rect.left;
            rect.left = rect.right;
            rect.right = i6;
        }
        return padding;
    }

    void h(AbstractC0161c abstractC0161c) {
        this.f9860b = abstractC0161c;
        int i6 = this.f9866h;
        if (i6 >= 0) {
            Drawable drawableG = abstractC0161c.g(i6);
            this.f9862d = drawableG;
            if (drawableG != null) {
                d(drawableG);
            }
        }
        this.f9863e = null;
    }

    final void i(Resources resources) {
        this.f9860b.y(resources);
    }

    public void invalidateDrawable(Drawable drawable) {
        AbstractC0161c abstractC0161c = this.f9860b;
        if (abstractC0161c != null) {
            abstractC0161c.p();
        }
        if (drawable != this.f9862d || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f9860b.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z5;
        Drawable drawable = this.f9863e;
        boolean z6 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f9863e = null;
            z5 = true;
        } else {
            z5 = false;
        }
        Drawable drawable2 = this.f9862d;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f9865g) {
                this.f9862d.setAlpha(this.f9864f);
            }
        }
        if (this.f9870l != 0) {
            this.f9870l = 0L;
            z5 = true;
        }
        if (this.f9869k != 0) {
            this.f9869k = 0L;
        } else {
            z6 = z5;
        }
        if (z6) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f9867i && super.mutate() == this) {
            AbstractC0161c abstractC0161cB = b();
            abstractC0161cB.r();
            h(abstractC0161cB);
            this.f9867i = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f9863e;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f9862d;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i6) {
        return this.f9860b.w(i6, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        Drawable drawable = this.f9863e;
        if (drawable != null) {
            return drawable.setLevel(i6);
        }
        Drawable drawable2 = this.f9862d;
        if (drawable2 != null) {
            return drawable2.setLevel(i6);
        }
        return false;
    }

    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        if (drawable != this.f9862d || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (this.f9865g && this.f9864f == i6) {
            return;
        }
        this.f9865g = true;
        this.f9864f = i6;
        Drawable drawable = this.f9862d;
        if (drawable != null) {
            if (this.f9869k == 0) {
                drawable.setAlpha(i6);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z5) {
        AbstractC0161c abstractC0161c = this.f9860b;
        if (abstractC0161c.C != z5) {
            abstractC0161c.C = z5;
            Drawable drawable = this.f9862d;
            if (drawable != null) {
                x.b.j(drawable, z5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        AbstractC0161c abstractC0161c = this.f9860b;
        abstractC0161c.E = true;
        if (abstractC0161c.D != colorFilter) {
            abstractC0161c.D = colorFilter;
            Drawable drawable = this.f9862d;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z5) {
        AbstractC0161c abstractC0161c = this.f9860b;
        if (abstractC0161c.f9897x != z5) {
            abstractC0161c.f9897x = z5;
            Drawable drawable = this.f9862d;
            if (drawable != null) {
                drawable.setDither(z5);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f6, float f7) {
        Drawable drawable = this.f9862d;
        if (drawable != null) {
            x.b.k(drawable, f6, f7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i6, int i7, int i8, int i9) {
        Rect rect = this.f9861c;
        if (rect == null) {
            this.f9861c = new Rect(i6, i7, i8, i9);
        } else {
            rect.set(i6, i7, i8, i9);
        }
        Drawable drawable = this.f9862d;
        if (drawable != null) {
            x.b.l(drawable, i6, i7, i8, i9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        AbstractC0161c abstractC0161c = this.f9860b;
        abstractC0161c.H = true;
        if (abstractC0161c.F != colorStateList) {
            abstractC0161c.F = colorStateList;
            x.b.o(this.f9862d, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        AbstractC0161c abstractC0161c = this.f9860b;
        abstractC0161c.I = true;
        if (abstractC0161c.G != mode) {
            abstractC0161c.G = mode;
            x.b.p(this.f9862d, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        Drawable drawable = this.f9863e;
        if (drawable != null) {
            drawable.setVisible(z5, z6);
        }
        Drawable drawable2 = this.f9862d;
        if (drawable2 != null) {
            drawable2.setVisible(z5, z6);
        }
        return visible;
    }

    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f9862d || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
