package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.b;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.h;
import defpackage.g04;
import defpackage.g73;
import defpackage.gl0;
import defpackage.gp3;
import defpackage.gs0;
import defpackage.i73;
import defpackage.is3;
import defpackage.mm3;
import defpackage.n63;
import defpackage.nz1;
import defpackage.o54;
import defpackage.sa1;
import defpackage.t63;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class SingleRequest<R> implements n63, mm3, i73 {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);

    @GuardedBy("requestLock")
    private int A;

    @GuardedBy("requestLock")
    private int B;

    @GuardedBy("requestLock")
    private boolean C;

    @Nullable
    private RuntimeException D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f7921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gp3 f7922c;
    private final Object d;

    @Nullable
    private final t63<R> e;
    private final RequestCoordinator f;
    private final Context g;
    private final com.bumptech.glide.c h;

    @Nullable
    private final Object i;
    private final Class<R> j;
    private final a<?> k;
    private final int l;
    private final int m;
    private final Priority n;
    private final is3<R> o;

    @Nullable
    private final List<t63<R>> p;
    private final g04<? super R> q;
    private final Executor r;

    @GuardedBy("requestLock")
    private g73<R> s;

    @GuardedBy("requestLock")
    private h.d t;

    @GuardedBy("requestLock")
    private long u;
    private volatile h v;

    @GuardedBy("requestLock")
    private Status w;

    @Nullable
    @GuardedBy("requestLock")
    private Drawable x;

    @Nullable
    @GuardedBy("requestLock")
    private Drawable y;

    @Nullable
    @GuardedBy("requestLock")
    private Drawable z;

    private enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private SingleRequest(Context context, com.bumptech.glide.c cVar, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, a<?> aVar, int i, int i2, Priority priority, is3<R> is3Var, @Nullable t63<R> t63Var, @Nullable List<t63<R>> list, RequestCoordinator requestCoordinator, h hVar, g04<? super R> g04Var, Executor executor) {
        this.f7921b = E ? String.valueOf(super.hashCode()) : null;
        this.f7922c = gp3.a();
        this.d = obj;
        this.g = context;
        this.h = cVar;
        this.i = obj2;
        this.j = cls;
        this.k = aVar;
        this.l = i;
        this.m = i2;
        this.n = priority;
        this.o = is3Var;
        this.e = t63Var;
        this.p = list;
        this.f = requestCoordinator;
        this.v = hVar;
        this.q = g04Var;
        this.r = executor;
        this.w = Status.PENDING;
        if (this.D == null && cVar.g().a(b.c.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    @GuardedBy("requestLock")
    private void A(g73<R> g73Var, R r, DataSource dataSource, boolean z) {
        boolean zB;
        boolean zS = s();
        this.w = Status.COMPLETE;
        this.s = g73Var;
        if (this.h.h() <= 3) {
            Log.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + dataSource + " for " + this.i + " with size [" + this.A + "x" + this.B + "] in " + nz1.a(this.u) + " ms");
        }
        x();
        boolean z2 = true;
        this.C = true;
        try {
            List<t63<R>> list = this.p;
            if (list != null) {
                Iterator<t63<R>> it = list.iterator();
                zB = false;
                while (it.hasNext()) {
                    zB |= it.next().b(r, this.i, this.o, dataSource, zS);
                }
            } else {
                zB = false;
            }
            t63<R> t63Var = this.e;
            if (t63Var == null || !t63Var.b(r, this.i, this.o, dataSource, zS)) {
                z2 = false;
            }
            if (!(z2 | zB)) {
                this.o.i(r, this.q.a(dataSource, zS));
            }
            this.C = false;
            sa1.f("GlideRequest", this.f7920a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    @GuardedBy("requestLock")
    private void B() {
        if (l()) {
            Drawable drawableQ = this.i == null ? q() : null;
            if (drawableQ == null) {
                drawableQ = p();
            }
            if (drawableQ == null) {
                drawableQ = r();
            }
            this.o.n(drawableQ);
        }
    }

    @GuardedBy("requestLock")
    private void i() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @GuardedBy("requestLock")
    private boolean k() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || requestCoordinator.b(this);
    }

    @GuardedBy("requestLock")
    private boolean l() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || requestCoordinator.f(this);
    }

    @GuardedBy("requestLock")
    private boolean m() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || requestCoordinator.i(this);
    }

    @GuardedBy("requestLock")
    private void n() {
        i();
        this.f7922c.c();
        this.o.m(this);
        h.d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
    }

    private void o(Object obj) {
        List<t63<R>> list = this.p;
        if (list == null) {
            return;
        }
        for (t63<R> t63Var : list) {
            if (t63Var instanceof gs0) {
                ((gs0) t63Var).c(obj);
            }
        }
    }

    @GuardedBy("requestLock")
    private Drawable p() {
        if (this.x == null) {
            Drawable drawableL = this.k.l();
            this.x = drawableL;
            if (drawableL == null && this.k.k() > 0) {
                this.x = t(this.k.k());
            }
        }
        return this.x;
    }

    @GuardedBy("requestLock")
    private Drawable q() {
        if (this.z == null) {
            Drawable drawableN = this.k.n();
            this.z = drawableN;
            if (drawableN == null && this.k.o() > 0) {
                this.z = t(this.k.o());
            }
        }
        return this.z;
    }

    @GuardedBy("requestLock")
    private Drawable r() {
        if (this.y == null) {
            Drawable drawableU = this.k.u();
            this.y = drawableU;
            if (drawableU == null && this.k.v() > 0) {
                this.y = t(this.k.v());
            }
        }
        return this.y;
    }

    @GuardedBy("requestLock")
    private boolean s() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || !requestCoordinator.getRoot().a();
    }

    @GuardedBy("requestLock")
    private Drawable t(@DrawableRes int i) {
        return gl0.a(this.g, i, this.k.A() != null ? this.k.A() : this.g.getTheme());
    }

    private void u(String str) {
        Log.v("GlideRequest", str + " this: " + this.f7921b);
    }

    private static int v(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    @GuardedBy("requestLock")
    private void w() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null) {
            requestCoordinator.c(this);
        }
    }

    @GuardedBy("requestLock")
    private void x() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null) {
            requestCoordinator.d(this);
        }
    }

    public static <R> SingleRequest<R> y(Context context, com.bumptech.glide.c cVar, Object obj, Object obj2, Class<R> cls, a<?> aVar, int i, int i2, Priority priority, is3<R> is3Var, t63<R> t63Var, @Nullable List<t63<R>> list, RequestCoordinator requestCoordinator, h hVar, g04<? super R> g04Var, Executor executor) {
        return new SingleRequest<>(context, cVar, obj, obj2, cls, aVar, i, i2, priority, is3Var, t63Var, list, requestCoordinator, hVar, g04Var, executor);
    }

    private void z(GlideException glideException, int i) {
        boolean zA;
        this.f7922c.c();
        synchronized (this.d) {
            glideException.setOrigin(this.D);
            int iH = this.h.h();
            if (iH <= i) {
                Log.w("Glide", "Load failed for [" + this.i + "] with dimensions [" + this.A + "x" + this.B + "]", glideException);
                if (iH <= 4) {
                    glideException.logRootCauses("Glide");
                }
            }
            this.t = null;
            this.w = Status.FAILED;
            w();
            boolean z = true;
            this.C = true;
            try {
                List<t63<R>> list = this.p;
                if (list != null) {
                    Iterator<t63<R>> it = list.iterator();
                    zA = false;
                    while (it.hasNext()) {
                        zA |= it.next().a(glideException, this.i, this.o, s());
                    }
                } else {
                    zA = false;
                }
                t63<R> t63Var = this.e;
                if (t63Var == null || !t63Var.a(glideException, this.i, this.o, s())) {
                    z = false;
                }
                if (!(zA | z)) {
                    B();
                }
                this.C = false;
                sa1.f("GlideRequest", this.f7920a);
            } catch (Throwable th) {
                this.C = false;
                throw th;
            }
        }
    }

    @Override // defpackage.n63
    public boolean a() {
        boolean z;
        synchronized (this.d) {
            z = this.w == Status.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.i73
    public void b(g73<?> g73Var, DataSource dataSource, boolean z) {
        this.f7922c.c();
        g73<?> g73Var2 = null;
        try {
            synchronized (this.d) {
                try {
                    this.t = null;
                    if (g73Var == null) {
                        c(new GlideException("Expected to receive a Resource<R> with an object of " + this.j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = g73Var.get();
                    try {
                        if (obj != null && this.j.isAssignableFrom(obj.getClass())) {
                            if (m()) {
                                A(g73Var, obj, dataSource, z);
                                return;
                            }
                            this.s = null;
                            this.w = Status.COMPLETE;
                            sa1.f("GlideRequest", this.f7920a);
                            this.v.l(g73Var);
                            return;
                        }
                        this.s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.j);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(g73Var);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        c(new GlideException(sb.toString()));
                        this.v.l(g73Var);
                    } catch (Throwable th) {
                        g73Var2 = g73Var;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (g73Var2 != null) {
                this.v.l(g73Var2);
            }
            throw th3;
        }
    }

    @Override // defpackage.i73
    public void c(GlideException glideException) {
        z(glideException, 5);
    }

    @Override // defpackage.n63
    public void clear() {
        synchronized (this.d) {
            i();
            this.f7922c.c();
            Status status = this.w;
            Status status2 = Status.CLEARED;
            if (status == status2) {
                return;
            }
            n();
            g73<R> g73Var = this.s;
            if (g73Var != null) {
                this.s = null;
            } else {
                g73Var = null;
            }
            if (k()) {
                this.o.k(r());
            }
            sa1.f("GlideRequest", this.f7920a);
            this.w = status2;
            if (g73Var != null) {
                this.v.l(g73Var);
            }
        }
    }

    @Override // defpackage.mm3
    public void d(int i, int i2) throws Throwable {
        Object obj;
        this.f7922c.c();
        Object obj2 = this.d;
        synchronized (obj2) {
            try {
                try {
                    boolean z = E;
                    if (z) {
                        u("Got onSizeReady in " + nz1.a(this.u));
                    }
                    if (this.w == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        this.w = status;
                        float fZ = this.k.z();
                        this.A = v(i, fZ);
                        this.B = v(i2, fZ);
                        if (z) {
                            u("finished setup for calling load in " + nz1.a(this.u));
                        }
                        obj = obj2;
                        try {
                            this.t = this.v.g(this.h, this.i, this.k.y(), this.A, this.B, this.k.x(), this.j, this.n, this.k.i(), this.k.B(), this.k.L(), this.k.H(), this.k.q(), this.k.F(), this.k.D(), this.k.C(), this.k.p(), this, this.r);
                            if (this.w != status) {
                                this.t = null;
                            }
                            if (z) {
                                u("finished onSizeReady in " + nz1.a(this.u));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    @Override // defpackage.n63
    public boolean e() {
        boolean z;
        synchronized (this.d) {
            z = this.w == Status.CLEARED;
        }
        return z;
    }

    @Override // defpackage.i73
    public Object f() {
        this.f7922c.c();
        return this.d;
    }

    @Override // defpackage.n63
    public boolean g() {
        boolean z;
        synchronized (this.d) {
            z = this.w == Status.COMPLETE;
        }
        return z;
    }

    @Override // defpackage.n63
    public boolean h(n63 n63Var) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        a<?> aVar;
        Priority priority;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        a<?> aVar2;
        Priority priority2;
        int size2;
        if (!(n63Var instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.d) {
            i = this.l;
            i2 = this.m;
            obj = this.i;
            cls = this.j;
            aVar = this.k;
            priority = this.n;
            List<t63<R>> list = this.p;
            size = list != null ? list.size() : 0;
        }
        SingleRequest singleRequest = (SingleRequest) n63Var;
        synchronized (singleRequest.d) {
            i3 = singleRequest.l;
            i4 = singleRequest.m;
            obj2 = singleRequest.i;
            cls2 = singleRequest.j;
            aVar2 = singleRequest.k;
            priority2 = singleRequest.n;
            List<t63<R>> list2 = singleRequest.p;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i == i3 && i2 == i4 && o54.c(obj, obj2) && cls.equals(cls2) && aVar.equals(aVar2) && priority == priority2 && size == size2;
    }

    @Override // defpackage.n63
    public boolean isRunning() {
        boolean z;
        synchronized (this.d) {
            Status status = this.w;
            z = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
        }
        return z;
    }

    @Override // defpackage.n63
    public void j() {
        synchronized (this.d) {
            i();
            this.f7922c.c();
            this.u = nz1.b();
            Object obj = this.i;
            if (obj == null) {
                if (o54.t(this.l, this.m)) {
                    this.A = this.l;
                    this.B = this.m;
                }
                z(new GlideException("Received null model"), q() == null ? 5 : 3);
                return;
            }
            Status status = this.w;
            Status status2 = Status.RUNNING;
            if (status == status2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (status == Status.COMPLETE) {
                b(this.s, DataSource.MEMORY_CACHE, false);
                return;
            }
            o(obj);
            this.f7920a = sa1.b("GlideRequest");
            Status status3 = Status.WAITING_FOR_SIZE;
            this.w = status3;
            if (o54.t(this.l, this.m)) {
                d(this.l, this.m);
            } else {
                this.o.h(this);
            }
            Status status4 = this.w;
            if ((status4 == status2 || status4 == status3) && l()) {
                this.o.j(r());
            }
            if (E) {
                u("finished run method in " + nz1.a(this.u));
            }
        }
    }

    @Override // defpackage.n63
    public void pause() {
        synchronized (this.d) {
            if (isRunning()) {
                clear();
            }
        }
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.d) {
            obj = this.i;
            cls = this.j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
