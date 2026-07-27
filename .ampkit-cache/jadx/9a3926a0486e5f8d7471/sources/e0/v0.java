package e0;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class v0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final v0 f9577b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f9578a;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Field f9579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Field f9580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static Field f9581c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static boolean f9582d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f9579a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f9580b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f9581c = declaredField3;
                declaredField3.setAccessible(true);
                f9582d = true;
            } catch (ReflectiveOperationException e6) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e6.getMessage(), e6);
            }
        }

        public static v0 a(View view) {
            if (f9582d && view.isAttachedToWindow()) {
                try {
                    Object obj = f9579a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f9580b.get(obj);
                        Rect rect2 = (Rect) f9581c.get(obj);
                        if (rect != null && rect2 != null) {
                            v0 v0VarA = new b().b(w.g.c(rect)).c(w.g.c(rect2)).a();
                            v0VarA.p(v0VarA);
                            v0VarA.d(view.getRootView());
                            return v0VarA;
                        }
                    }
                } catch (IllegalAccessException e6) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e6.getMessage(), e6);
                }
            }
            return null;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f9583a;

        public b() {
            int i6 = Build.VERSION.SDK_INT;
            this.f9583a = i6 >= 30 ? new e() : i6 >= 29 ? new d() : new c();
        }

        public v0 a() {
            return this.f9583a.b();
        }

        public b b(w.g gVar) {
            this.f9583a.d(gVar);
            return this;
        }

        public b c(w.g gVar) {
            this.f9583a.f(gVar);
            return this;
        }

        public b(v0 v0Var) {
            int i6 = Build.VERSION.SDK_INT;
            this.f9583a = i6 >= 30 ? new e(v0Var) : i6 >= 29 ? new d(v0Var) : new c(v0Var);
        }
    }

    private static class c extends f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Field f9584e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static boolean f9585f = false;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static Constructor f9586g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f9587h = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private WindowInsets f9588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private w.g f9589d;

        c() {
            this.f9588c = h();
        }

        private static WindowInsets h() {
            if (!f9585f) {
                try {
                    f9584e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e6);
                }
                f9585f = true;
            }
            Field field = f9584e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e7);
                }
            }
            if (!f9587h) {
                try {
                    f9586g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e8) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e8);
                }
                f9587h = true;
            }
            Constructor constructor = f9586g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e9) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e9);
                }
            }
            return null;
        }

        @Override // e0.v0.f
        v0 b() {
            a();
            v0 v0VarS = v0.s(this.f9588c);
            v0VarS.n(this.f9592b);
            v0VarS.q(this.f9589d);
            return v0VarS;
        }

        @Override // e0.v0.f
        void d(w.g gVar) {
            this.f9589d = gVar;
        }

        @Override // e0.v0.f
        void f(w.g gVar) {
            WindowInsets windowInsets = this.f9588c;
            if (windowInsets != null) {
                this.f9588c = windowInsets.replaceSystemWindowInsets(gVar.f14103a, gVar.f14104b, gVar.f14105c, gVar.f14106d);
            }
        }

        c(v0 v0Var) {
            this.f9588c = v0Var.r();
        }
    }

    private static class d extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f9590c;

        d() {
            e1.a();
            this.f9590c = c1.a();
        }

        @Override // e0.v0.f
        v0 b() {
            a();
            v0 v0VarS = v0.s(this.f9590c.build());
            v0VarS.n(this.f9592b);
            return v0VarS;
        }

        @Override // e0.v0.f
        void c(w.g gVar) {
            this.f9590c.setMandatorySystemGestureInsets(gVar.e());
        }

        @Override // e0.v0.f
        void d(w.g gVar) {
            this.f9590c.setStableInsets(gVar.e());
        }

        @Override // e0.v0.f
        void e(w.g gVar) {
            this.f9590c.setSystemGestureInsets(gVar.e());
        }

        @Override // e0.v0.f
        void f(w.g gVar) {
            this.f9590c.setSystemWindowInsets(gVar.e());
        }

        @Override // e0.v0.f
        void g(w.g gVar) {
            this.f9590c.setTappableElementInsets(gVar.e());
        }

        d(v0 v0Var) {
            WindowInsets.Builder builderA;
            WindowInsets windowInsetsR = v0Var.r();
            if (windowInsetsR != null) {
                e1.a();
                builderA = d1.a(windowInsetsR);
            } else {
                e1.a();
                builderA = c1.a();
            }
            this.f9590c = builderA;
        }
    }

    private static class e extends d {
        e() {
        }

        e(v0 v0Var) {
            super(v0Var);
        }
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final v0 f9591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        w.g[] f9592b;

        f() {
            this(new v0((v0) null));
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected final void a() {
            w.g gVar;
            w.g gVar2;
            w.g gVar3;
            w.g[] gVarArr = this.f9592b;
            if (gVarArr == null) {
                return;
            }
            w.g gVarA = gVarArr[m.a(1)];
            w.g gVar4 = this.f9592b[m.a(2)];
            if (gVarA == null || gVar4 == null) {
                if (gVarA == null) {
                    if (gVar4 != null) {
                        f(gVar4);
                    }
                }
                gVar = this.f9592b[m.a(16)];
                if (gVar != null) {
                    e(gVar);
                }
                gVar2 = this.f9592b[m.a(32)];
                if (gVar2 != null) {
                    c(gVar2);
                }
                gVar3 = this.f9592b[m.a(64)];
                if (gVar3 == null) {
                    g(gVar3);
                    return;
                }
                return;
            }
            gVarA = w.g.a(gVarA, gVar4);
            f(gVarA);
            gVar = this.f9592b[m.a(16)];
            if (gVar != null) {
            }
            gVar2 = this.f9592b[m.a(32)];
            if (gVar2 != null) {
            }
            gVar3 = this.f9592b[m.a(64)];
            if (gVar3 == null) {
            }
        }

        abstract v0 b();

        void c(w.g gVar) {
        }

        abstract void d(w.g gVar);

        void e(w.g gVar) {
        }

        abstract void f(w.g gVar);

        void g(w.g gVar) {
        }

        f(v0 v0Var) {
            this.f9591a = v0Var;
        }
    }

    private static class g extends l {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static boolean f9593h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static Method f9594i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static Class f9595j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static Class f9596k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static Field f9597l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static Field f9598m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final WindowInsets f9599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private w.g[] f9600d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private w.g f9601e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private v0 f9602f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        w.g f9603g;

        g(v0 v0Var, WindowInsets windowInsets) {
            super(v0Var);
            this.f9601e = null;
            this.f9599c = windowInsets;
        }

        private w.g q(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f9593h) {
                r();
            }
            Method method = f9594i;
            if (method != null && f9596k != null && f9597l != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f9597l.get(f9598m.get(objInvoke));
                    if (rect != null) {
                        return w.g.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e6) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void r() {
            try {
                f9594i = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                f9595j = Class.forName("android.view.ViewRootImpl");
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f9596k = cls;
                f9597l = cls.getDeclaredField("mVisibleInsets");
                f9598m = f9595j.getDeclaredField("mAttachInfo");
                f9597l.setAccessible(true);
                f9598m.setAccessible(true);
            } catch (ReflectiveOperationException e6) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
            }
            f9593h = true;
        }

        @Override // e0.v0.l
        void d(View view) {
            w.g gVarQ = q(view);
            if (gVarQ == null) {
                gVarQ = w.g.f14102e;
            }
            n(gVarQ);
        }

        @Override // e0.v0.l
        void e(v0 v0Var) {
            v0Var.p(this.f9602f);
            v0Var.o(this.f9603g);
        }

        @Override // e0.v0.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f9603g, ((g) obj).f9603g);
            }
            return false;
        }

        @Override // e0.v0.l
        final w.g i() {
            if (this.f9601e == null) {
                this.f9601e = w.g.b(this.f9599c.getSystemWindowInsetLeft(), this.f9599c.getSystemWindowInsetTop(), this.f9599c.getSystemWindowInsetRight(), this.f9599c.getSystemWindowInsetBottom());
            }
            return this.f9601e;
        }

        @Override // e0.v0.l
        v0 j(int i6, int i7, int i8, int i9) {
            b bVar = new b(v0.s(this.f9599c));
            bVar.c(v0.k(i(), i6, i7, i8, i9));
            bVar.b(v0.k(h(), i6, i7, i8, i9));
            return bVar.a();
        }

        @Override // e0.v0.l
        boolean l() {
            return this.f9599c.isRound();
        }

        @Override // e0.v0.l
        public void m(w.g[] gVarArr) {
            this.f9600d = gVarArr;
        }

        @Override // e0.v0.l
        void n(w.g gVar) {
            this.f9603g = gVar;
        }

        @Override // e0.v0.l
        void o(v0 v0Var) {
            this.f9602f = v0Var;
        }

        g(v0 v0Var, g gVar) {
            this(v0Var, new WindowInsets(gVar.f9599c));
        }
    }

    private static class h extends g {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private w.g f9604n;

        h(v0 v0Var, WindowInsets windowInsets) {
            super(v0Var, windowInsets);
            this.f9604n = null;
        }

        @Override // e0.v0.l
        v0 b() {
            return v0.s(this.f9599c.consumeStableInsets());
        }

        @Override // e0.v0.l
        v0 c() {
            return v0.s(this.f9599c.consumeSystemWindowInsets());
        }

        @Override // e0.v0.l
        final w.g h() {
            if (this.f9604n == null) {
                this.f9604n = w.g.b(this.f9599c.getStableInsetLeft(), this.f9599c.getStableInsetTop(), this.f9599c.getStableInsetRight(), this.f9599c.getStableInsetBottom());
            }
            return this.f9604n;
        }

        @Override // e0.v0.l
        boolean k() {
            return this.f9599c.isConsumed();
        }

        @Override // e0.v0.l
        public void p(w.g gVar) {
            this.f9604n = gVar;
        }

        h(v0 v0Var, h hVar) {
            super(v0Var, hVar);
            this.f9604n = null;
            this.f9604n = hVar.f9604n;
        }
    }

    private static class i extends h {
        i(v0 v0Var, WindowInsets windowInsets) {
            super(v0Var, windowInsets);
        }

        @Override // e0.v0.l
        v0 a() {
            return v0.s(this.f9599c.consumeDisplayCutout());
        }

        @Override // e0.v0.g, e0.v0.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f9599c, iVar.f9599c) && Objects.equals(this.f9603g, iVar.f9603g);
        }

        @Override // e0.v0.l
        e0.c f() {
            return e0.c.a(this.f9599c.getDisplayCutout());
        }

        @Override // e0.v0.l
        public int hashCode() {
            return this.f9599c.hashCode();
        }

        i(v0 v0Var, i iVar) {
            super(v0Var, iVar);
        }
    }

    private static class j extends i {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private w.g f9605o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private w.g f9606p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private w.g f9607q;

        j(v0 v0Var, WindowInsets windowInsets) {
            super(v0Var, windowInsets);
            this.f9605o = null;
            this.f9606p = null;
            this.f9607q = null;
        }

        @Override // e0.v0.l
        w.g g() {
            if (this.f9606p == null) {
                this.f9606p = w.g.d(this.f9599c.getMandatorySystemGestureInsets());
            }
            return this.f9606p;
        }

        @Override // e0.v0.g, e0.v0.l
        v0 j(int i6, int i7, int i8, int i9) {
            return v0.s(this.f9599c.inset(i6, i7, i8, i9));
        }

        @Override // e0.v0.h, e0.v0.l
        public void p(w.g gVar) {
        }

        j(v0 v0Var, j jVar) {
            super(v0Var, jVar);
            this.f9605o = null;
            this.f9606p = null;
            this.f9607q = null;
        }
    }

    private static class k extends j {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final v0 f9608r = v0.s(WindowInsets.CONSUMED);

        k(v0 v0Var, WindowInsets windowInsets) {
            super(v0Var, windowInsets);
        }

        @Override // e0.v0.g, e0.v0.l
        final void d(View view) {
        }

        k(v0 v0Var, k kVar) {
            super(v0Var, kVar);
        }
    }

    private static class l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final v0 f9609b = new b().a().a().b().c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v0 f9610a;

        l(v0 v0Var) {
            this.f9610a = v0Var;
        }

        v0 a() {
            return this.f9610a;
        }

        v0 b() {
            return this.f9610a;
        }

        v0 c() {
            return this.f9610a;
        }

        void d(View view) {
        }

        void e(v0 v0Var) {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return l() == lVar.l() && k() == lVar.k() && d0.d.a(i(), lVar.i()) && d0.d.a(h(), lVar.h()) && d0.d.a(f(), lVar.f());
        }

        e0.c f() {
            return null;
        }

        w.g g() {
            return i();
        }

        w.g h() {
            return w.g.f14102e;
        }

        public int hashCode() {
            return d0.d.b(Boolean.valueOf(l()), Boolean.valueOf(k()), i(), h(), f());
        }

        w.g i() {
            return w.g.f14102e;
        }

        v0 j(int i6, int i7, int i8, int i9) {
            return f9609b;
        }

        boolean k() {
            return false;
        }

        boolean l() {
            return false;
        }

        public void m(w.g[] gVarArr) {
        }

        void n(w.g gVar) {
        }

        void o(v0 v0Var) {
        }

        public void p(w.g gVar) {
        }
    }

    public static final class m {
        static int a(int i6) {
            if (i6 == 1) {
                return 0;
            }
            if (i6 == 2) {
                return 1;
            }
            if (i6 == 4) {
                return 2;
            }
            if (i6 == 8) {
                return 3;
            }
            if (i6 == 16) {
                return 4;
            }
            if (i6 == 32) {
                return 5;
            }
            if (i6 == 64) {
                return 6;
            }
            if (i6 == 128) {
                return 7;
            }
            if (i6 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i6);
        }
    }

    static {
        f9577b = Build.VERSION.SDK_INT >= 30 ? k.f9608r : l.f9609b;
    }

    private v0(WindowInsets windowInsets) {
        int i6 = Build.VERSION.SDK_INT;
        this.f9578a = i6 >= 30 ? new k(this, windowInsets) : i6 >= 29 ? new j(this, windowInsets) : i6 >= 28 ? new i(this, windowInsets) : new h(this, windowInsets);
    }

    static w.g k(w.g gVar, int i6, int i7, int i8, int i9) {
        int iMax = Math.max(0, gVar.f14103a - i6);
        int iMax2 = Math.max(0, gVar.f14104b - i7);
        int iMax3 = Math.max(0, gVar.f14105c - i8);
        int iMax4 = Math.max(0, gVar.f14106d - i9);
        return (iMax == i6 && iMax2 == i7 && iMax3 == i8 && iMax4 == i9) ? gVar : w.g.b(iMax, iMax2, iMax3, iMax4);
    }

    public static v0 s(WindowInsets windowInsets) {
        return t(windowInsets, null);
    }

    public static v0 t(WindowInsets windowInsets, View view) {
        v0 v0Var = new v0((WindowInsets) d0.i.c(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            v0Var.p(b0.H(view));
            v0Var.d(view.getRootView());
        }
        return v0Var;
    }

    public v0 a() {
        return this.f9578a.a();
    }

    public v0 b() {
        return this.f9578a.b();
    }

    public v0 c() {
        return this.f9578a.c();
    }

    void d(View view) {
        this.f9578a.d(view);
    }

    public w.g e() {
        return this.f9578a.g();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v0) {
            return d0.d.a(this.f9578a, ((v0) obj).f9578a);
        }
        return false;
    }

    public int f() {
        return this.f9578a.i().f14106d;
    }

    public int g() {
        return this.f9578a.i().f14103a;
    }

    public int h() {
        return this.f9578a.i().f14105c;
    }

    public int hashCode() {
        l lVar = this.f9578a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public int i() {
        return this.f9578a.i().f14104b;
    }

    public v0 j(int i6, int i7, int i8, int i9) {
        return this.f9578a.j(i6, i7, i8, i9);
    }

    public boolean l() {
        return this.f9578a.k();
    }

    public v0 m(int i6, int i7, int i8, int i9) {
        return new b(this).c(w.g.b(i6, i7, i8, i9)).a();
    }

    void n(w.g[] gVarArr) {
        this.f9578a.m(gVarArr);
    }

    void o(w.g gVar) {
        this.f9578a.n(gVar);
    }

    void p(v0 v0Var) {
        this.f9578a.o(v0Var);
    }

    void q(w.g gVar) {
        this.f9578a.p(gVar);
    }

    public WindowInsets r() {
        l lVar = this.f9578a;
        if (lVar instanceof g) {
            return ((g) lVar).f9599c;
        }
        return null;
    }

    public v0(v0 v0Var) {
        if (v0Var == null) {
            this.f9578a = new l(this);
            return;
        }
        l lVar = v0Var.f9578a;
        int i6 = Build.VERSION.SDK_INT;
        this.f9578a = (i6 < 30 || !(lVar instanceof k)) ? (i6 < 29 || !(lVar instanceof j)) ? (i6 < 28 || !(lVar instanceof i)) ? lVar instanceof h ? new h(this, (h) lVar) : lVar instanceof g ? new g(this, (g) lVar) : new l(this) : new i(this, (i) lVar) : new j(this, (j) lVar) : new k(this, (k) lVar);
        lVar.e(this);
    }
}
