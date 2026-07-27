package com.facebook.drawee.controller;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.facebook.drawee.components.DraweeEventTracker;
import com.facebook.infer.annotation.ReturnsOwnership;
import com.umeng.analytics.pro.f;
import defpackage.gi3;
import defpackage.kh0;
import defpackage.kz2;
import defpackage.qk;
import defpackage.ql2;
import defpackage.s40;
import defpackage.sk;
import defpackage.su0;
import defpackage.t40;
import defpackage.v83;
import defpackage.w91;
import defpackage.wl0;
import defpackage.xl0;
import defpackage.y11;
import defpackage.y70;
import defpackage.z21;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import javax.annotation.concurrent.NotThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@NotThreadSafe
public abstract class a<T, INFO> implements wl0, kh0.b, w91.a {
    private static final Class<?> u = a.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kh0 f9050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f9051c;

    @Nullable
    private v83 d;

    @Nullable
    private w91 e;

    @Nullable
    private s40<INFO> f;

    @Nullable
    private gi3 g;

    @Nullable
    private Drawable h;
    private String i;
    private Object j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;

    @Nullable
    private String p;

    @Nullable
    private y70<T> q;

    @Nullable
    private T r;

    @Nullable
    private Drawable s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DraweeEventTracker f9049a = DraweeEventTracker.a();
    private boolean t = true;

    /* JADX INFO: renamed from: com.facebook.drawee.controller.a$a, reason: collision with other inner class name */
    class C0411a extends sk<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f9053b;

        C0411a(String str, boolean z) {
            this.f9052a = str;
            this.f9053b = z;
        }

        @Override // defpackage.c80
        public void a(y70<T> y70Var) {
            boolean zIsFinished = y70Var.isFinished();
            a.this.B(this.f9052a, y70Var, y70Var.getProgress(), zIsFinished);
        }

        @Override // defpackage.sk
        public void e(y70<T> y70Var) {
            a.this.y(this.f9052a, y70Var, y70Var.b(), true);
        }

        @Override // defpackage.sk
        public void f(y70<T> y70Var) {
            boolean zIsFinished = y70Var.isFinished();
            boolean zD = y70Var.d();
            float progress = y70Var.getProgress();
            T result = y70Var.getResult();
            if (result != null) {
                a.this.A(this.f9052a, y70Var, result, progress, zIsFinished, this.f9053b, zD);
            } else if (zIsFinished) {
                a.this.y(this.f9052a, y70Var, new NullPointerException(), true);
            }
        }
    }

    private static class b<INFO> extends y11<INFO> {
        private b() {
        }

        public static <INFO> b<INFO> k(s40<? super INFO> s40Var, s40<? super INFO> s40Var2) {
            if (z21.d()) {
                z21.a("AbstractDraweeController#createInternal");
            }
            b<INFO> bVar = new b<>();
            bVar.g(s40Var);
            bVar.g(s40Var2);
            if (z21.d()) {
                z21.b();
            }
            return bVar;
        }
    }

    public a(kh0 kh0Var, Executor executor, String str, Object obj) {
        this.f9050b = kh0Var;
        this.f9051c = executor;
        t(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(String str, y70<T> y70Var, @Nullable T t, float f, boolean z, boolean z2, boolean z3) {
        try {
            if (z21.d()) {
                z21.a("AbstractDraweeController#onNewResultInternal");
            }
            if (!v(str, y70Var)) {
                x("ignore_old_datasource @ onNewResult", t);
                E(t);
                y70Var.close();
                if (z21.d()) {
                    z21.b();
                    return;
                }
                return;
            }
            this.f9049a.b(z ? DraweeEventTracker.Event.ON_DATASOURCE_RESULT : DraweeEventTracker.Event.ON_DATASOURCE_RESULT_INT);
            try {
                Drawable drawableH = h(t);
                T t2 = this.r;
                Drawable drawable = this.s;
                this.r = t;
                this.s = drawableH;
                try {
                    if (z) {
                        x("set_final_result @ onNewResult", t);
                        this.q = null;
                        this.g.e(drawableH, 1.0f, z2);
                        k().d(str, r(t), i());
                    } else if (z3) {
                        x("set_temporary_result @ onNewResult", t);
                        this.g.e(drawableH, 1.0f, z2);
                        k().d(str, r(t), i());
                    } else {
                        x("set_intermediate_result @ onNewResult", t);
                        this.g.e(drawableH, f, z2);
                        k().a(str, r(t));
                    }
                    if (drawable != null && drawable != drawableH) {
                        C(drawable);
                    }
                    if (t2 != null && t2 != t) {
                        x("release_previous_result @ onNewResult", t2);
                        E(t2);
                    }
                    if (z21.d()) {
                        z21.b();
                    }
                } catch (Throwable th) {
                    if (drawable != null && drawable != drawableH) {
                        C(drawable);
                    }
                    if (t2 != null && t2 != t) {
                        x("release_previous_result @ onNewResult", t2);
                        E(t2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                x("drawable_failed @ onNewResult", t);
                E(t);
                y(str, y70Var, e, z);
                if (z21.d()) {
                    z21.b();
                }
            }
        } catch (Throwable th2) {
            if (z21.d()) {
                z21.b();
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(String str, y70<T> y70Var, float f, boolean z) {
        if (!v(str, y70Var)) {
            w("ignore_old_datasource @ onProgress", null);
            y70Var.close();
        } else {
            if (z) {
                return;
            }
            this.g.c(f, false);
        }
    }

    private void D() {
        boolean z = this.l;
        this.l = false;
        this.n = false;
        y70<T> y70Var = this.q;
        if (y70Var != null) {
            y70Var.close();
            this.q = null;
        }
        Drawable drawable = this.s;
        if (drawable != null) {
            C(drawable);
        }
        if (this.p != null) {
            this.p = null;
        }
        this.s = null;
        T t = this.r;
        if (t != null) {
            x("release", t);
            E(this.r);
            this.r = null;
        }
        if (z) {
            k().c(this.i);
        }
    }

    private boolean M() {
        v83 v83Var;
        return this.n && (v83Var = this.d) != null && v83Var.e();
    }

    private synchronized void t(String str, Object obj) {
        kh0 kh0Var;
        if (z21.d()) {
            z21.a("AbstractDraweeController#init");
        }
        this.f9049a.b(DraweeEventTracker.Event.ON_INIT_CONTROLLER);
        if (!this.t && (kh0Var = this.f9050b) != null) {
            kh0Var.c(this);
        }
        this.k = false;
        this.m = false;
        D();
        this.o = false;
        v83 v83Var = this.d;
        if (v83Var != null) {
            v83Var.a();
        }
        w91 w91Var = this.e;
        if (w91Var != null) {
            w91Var.a();
            this.e.f(this);
        }
        s40<INFO> s40Var = this.f;
        if (s40Var instanceof b) {
            ((b) s40Var).h();
        } else {
            this.f = null;
        }
        gi3 gi3Var = this.g;
        if (gi3Var != null) {
            gi3Var.reset();
            this.g.f(null);
            this.g = null;
        }
        this.h = null;
        if (su0.l(2)) {
            su0.p(u, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.i, str);
        }
        this.i = str;
        this.j = obj;
        if (z21.d()) {
            z21.b();
        }
    }

    private boolean v(String str, y70<T> y70Var) {
        if (y70Var == null && this.q == null) {
            return true;
        }
        return str.equals(this.i) && y70Var == this.q && this.l;
    }

    private void w(String str, Throwable th) {
        if (su0.l(2)) {
            su0.q(u, "controller %x %s: %s: failure: %s", Integer.valueOf(System.identityHashCode(this)), this.i, str, th);
        }
    }

    private void x(String str, T t) {
        if (su0.l(2)) {
            su0.r(u, "controller %x %s: %s: image: %s %x", Integer.valueOf(System.identityHashCode(this)), this.i, str, p(t), Integer.valueOf(q(t)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(String str, y70<T> y70Var, Throwable th, boolean z) {
        Drawable drawable;
        if (z21.d()) {
            z21.a("AbstractDraweeController#onFailureInternal");
        }
        if (!v(str, y70Var)) {
            w("ignore_old_datasource @ onFailure", th);
            y70Var.close();
            if (z21.d()) {
                z21.b();
                return;
            }
            return;
        }
        this.f9049a.b(z ? DraweeEventTracker.Event.ON_DATASOURCE_FAILURE : DraweeEventTracker.Event.ON_DATASOURCE_FAILURE_INT);
        if (z) {
            w("final_failed @ onFailure", th);
            this.q = null;
            this.n = true;
            if (this.o && (drawable = this.s) != null) {
                this.g.e(drawable, 1.0f, true);
            } else if (M()) {
                this.g.a(th);
            } else {
                this.g.b(th);
            }
            k().b(this.i, th);
        } else {
            w("intermediate_failed @ onFailure", th);
            k().f(this.i, th);
        }
        if (z21.d()) {
            z21.b();
        }
    }

    protected abstract void C(@Nullable Drawable drawable);

    protected abstract void E(@Nullable T t);

    public void F(s40<? super INFO> s40Var) {
        kz2.g(s40Var);
        s40<INFO> s40Var2 = this.f;
        if (s40Var2 instanceof b) {
            ((b) s40Var2).j(s40Var);
        } else if (s40Var2 == s40Var) {
            this.f = null;
        }
    }

    public void G(@Nullable String str) {
        this.p = str;
    }

    protected void H(@Nullable Drawable drawable) {
        this.h = drawable;
        gi3 gi3Var = this.g;
        if (gi3Var != null) {
            gi3Var.f(drawable);
        }
    }

    public void I(@Nullable t40 t40Var) {
    }

    protected void J(@Nullable w91 w91Var) {
        this.e = w91Var;
        if (w91Var != null) {
            w91Var.f(this);
        }
    }

    protected void K(boolean z) {
        this.o = z;
    }

    protected boolean L() {
        return M();
    }

    protected void N() {
        if (z21.d()) {
            z21.a("AbstractDraweeController#submitRequest");
        }
        T tJ = j();
        if (tJ == null) {
            this.f9049a.b(DraweeEventTracker.Event.ON_DATASOURCE_SUBMIT);
            k().e(this.i, this.j);
            this.g.c(0.0f, true);
            this.l = true;
            this.n = false;
            this.q = m();
            if (su0.l(2)) {
                su0.p(u, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(this)), this.i, Integer.valueOf(System.identityHashCode(this.q)));
            }
            this.q.c(new C0411a(this.i, this.q.a()), this.f9051c);
            if (z21.d()) {
                z21.b();
                return;
            }
            return;
        }
        if (z21.d()) {
            z21.a("AbstractDraweeController#submitRequest->cache");
        }
        this.q = null;
        this.l = true;
        this.n = false;
        this.f9049a.b(DraweeEventTracker.Event.ON_SUBMIT_CACHE_HIT);
        k().e(this.i, this.j);
        z(this.i, tJ);
        A(this.i, this.q, tJ, 1.0f, true, true, true);
        if (z21.d()) {
            z21.b();
        }
        if (z21.d()) {
            z21.b();
        }
    }

    @Override // defpackage.wl0
    public void a(@Nullable xl0 xl0Var) {
        if (su0.l(2)) {
            su0.p(u, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.i, xl0Var);
        }
        this.f9049a.b(xl0Var != null ? DraweeEventTracker.Event.ON_SET_HIERARCHY : DraweeEventTracker.Event.ON_CLEAR_HIERARCHY);
        if (this.l) {
            this.f9050b.c(this);
            release();
        }
        gi3 gi3Var = this.g;
        if (gi3Var != null) {
            gi3Var.f(null);
            this.g = null;
        }
        if (xl0Var != null) {
            kz2.b(xl0Var instanceof gi3);
            gi3 gi3Var2 = (gi3) xl0Var;
            this.g = gi3Var2;
            gi3Var2.f(this.h);
        }
    }

    @Override // defpackage.wl0
    public void b() {
        if (z21.d()) {
            z21.a("AbstractDraweeController#onAttach");
        }
        if (su0.l(2)) {
            su0.p(u, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(this)), this.i, this.l ? "request already submitted" : "request needs submit");
        }
        this.f9049a.b(DraweeEventTracker.Event.ON_ATTACH_CONTROLLER);
        kz2.g(this.g);
        this.f9050b.c(this);
        this.k = true;
        if (!this.l) {
            N();
        }
        if (z21.d()) {
            z21.b();
        }
    }

    @Override // defpackage.wl0
    @Nullable
    public xl0 c() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void g(s40<? super INFO> s40Var) {
        kz2.g(s40Var);
        s40<INFO> s40Var2 = this.f;
        if (s40Var2 instanceof b) {
            ((b) s40Var2).g(s40Var);
        } else if (s40Var2 != null) {
            this.f = b.k(s40Var2, s40Var);
        } else {
            this.f = s40Var;
        }
    }

    protected abstract Drawable h(T t);

    @Nullable
    public Animatable i() {
        Object obj = this.s;
        if (obj instanceof Animatable) {
            return (Animatable) obj;
        }
        return null;
    }

    protected T j() {
        return null;
    }

    protected s40<INFO> k() {
        s40<INFO> s40Var = this.f;
        return s40Var == null ? qk.g() : s40Var;
    }

    @Nullable
    protected Drawable l() {
        return this.h;
    }

    protected abstract y70<T> m();

    @Nullable
    protected w91 n() {
        return this.e;
    }

    public String o() {
        return this.i;
    }

    @Override // w91.a
    public boolean onClick() {
        if (su0.l(2)) {
            su0.o(u, "controller %x %s: onClick", Integer.valueOf(System.identityHashCode(this)), this.i);
        }
        if (!M()) {
            return false;
        }
        this.d.b();
        this.g.reset();
        N();
        return true;
    }

    @Override // defpackage.wl0
    public void onDetach() {
        if (z21.d()) {
            z21.a("AbstractDraweeController#onDetach");
        }
        if (su0.l(2)) {
            su0.o(u, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(this)), this.i);
        }
        this.f9049a.b(DraweeEventTracker.Event.ON_DETACH_CONTROLLER);
        this.k = false;
        this.f9050b.f(this);
        if (z21.d()) {
            z21.b();
        }
    }

    @Override // defpackage.wl0
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (su0.l(2)) {
            su0.p(u, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(this)), this.i, motionEvent);
        }
        w91 w91Var = this.e;
        if (w91Var == null) {
            return false;
        }
        if (!w91Var.b() && !L()) {
            return false;
        }
        this.e.d(motionEvent);
        return true;
    }

    protected String p(@Nullable T t) {
        return t != null ? t.getClass().getSimpleName() : "<null>";
    }

    protected int q(@Nullable T t) {
        return System.identityHashCode(t);
    }

    @Nullable
    protected abstract INFO r(T t);

    @Override // kh0.b
    public void release() {
        this.f9049a.b(DraweeEventTracker.Event.ON_RELEASE_CONTROLLER);
        v83 v83Var = this.d;
        if (v83Var != null) {
            v83Var.c();
        }
        w91 w91Var = this.e;
        if (w91Var != null) {
            w91Var.e();
        }
        gi3 gi3Var = this.g;
        if (gi3Var != null) {
            gi3Var.reset();
        }
        D();
    }

    @ReturnsOwnership
    protected v83 s() {
        if (this.d == null) {
            this.d = new v83();
        }
        return this.d;
    }

    public String toString() {
        return ql2.d(this).c("isAttached", this.k).c("isRequestSubmitted", this.l).c("hasFetchFailed", this.n).a("fetchedImage", q(this.r)).b(f.ax, this.f9049a.toString()).toString();
    }

    protected void u(String str, Object obj) {
        t(str, obj);
        this.t = false;
    }

    protected void z(String str, T t) {
    }
}
