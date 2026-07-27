package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.m;
import defpackage.ar0;
import defpackage.ct1;
import defpackage.g73;
import defpackage.gp3;
import defpackage.i73;
import defpackage.pa1;
import defpackage.pz2;
import defpackage.vu0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
class i<R> implements DecodeJob.b<R>, vu0.f {
    private static final c z = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f7821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gp3 f7822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m.a f7823c;
    private final Pools.Pool<i<?>> d;
    private final c e;
    private final j f;
    private final pa1 g;
    private final pa1 h;
    private final pa1 i;
    private final pa1 j;
    private final AtomicInteger k;
    private ct1 l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private g73<?> q;
    DataSource r;
    private boolean s;
    GlideException t;
    private boolean u;
    m<?> v;
    private DecodeJob<R> w;
    private volatile boolean x;
    private boolean y;

    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i73 f7824a;

        a(i73 i73Var) {
            this.f7824a = i73Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f7824a.f()) {
                synchronized (i.this) {
                    if (i.this.f7821a.c(this.f7824a)) {
                        i.this.f(this.f7824a);
                    }
                    i.this.i();
                }
            }
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i73 f7826a;

        b(i73 i73Var) {
            this.f7826a = i73Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f7826a.f()) {
                synchronized (i.this) {
                    if (i.this.f7821a.c(this.f7826a)) {
                        i.this.v.c();
                        i.this.g(this.f7826a);
                        i.this.r(this.f7826a);
                    }
                    i.this.i();
                }
            }
        }
    }

    @VisibleForTesting
    static class c {
        c() {
        }

        public <R> m<R> a(g73<R> g73Var, boolean z, ct1 ct1Var, m.a aVar) {
            return new m<>(g73Var, z, true, ct1Var, aVar);
        }
    }

    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i73 f7828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f7829b;

        d(i73 i73Var, Executor executor) {
            this.f7828a = i73Var;
            this.f7829b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f7828a.equals(((d) obj).f7828a);
            }
            return false;
        }

        public int hashCode() {
            return this.f7828a.hashCode();
        }
    }

    static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f7830a;

        e() {
            this(new ArrayList(2));
        }

        private static d f(i73 i73Var) {
            return new d(i73Var, ar0.a());
        }

        void a(i73 i73Var, Executor executor) {
            this.f7830a.add(new d(i73Var, executor));
        }

        boolean c(i73 i73Var) {
            return this.f7830a.contains(f(i73Var));
        }

        void clear() {
            this.f7830a.clear();
        }

        e e() {
            return new e(new ArrayList(this.f7830a));
        }

        void i(i73 i73Var) {
            this.f7830a.remove(f(i73Var));
        }

        boolean isEmpty() {
            return this.f7830a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.f7830a.iterator();
        }

        int size() {
            return this.f7830a.size();
        }

        e(List<d> list) {
            this.f7830a = list;
        }
    }

    i(pa1 pa1Var, pa1 pa1Var2, pa1 pa1Var3, pa1 pa1Var4, j jVar, m.a aVar, Pools.Pool<i<?>> pool) {
        this(pa1Var, pa1Var2, pa1Var3, pa1Var4, jVar, aVar, pool, z);
    }

    private pa1 j() {
        return this.n ? this.i : this.o ? this.j : this.h;
    }

    private boolean m() {
        return this.u || this.s || this.x;
    }

    private synchronized void q() {
        if (this.l == null) {
            throw new IllegalArgumentException();
        }
        this.f7821a.clear();
        this.l = null;
        this.v = null;
        this.q = null;
        this.u = false;
        this.x = false;
        this.s = false;
        this.y = false;
        this.w.x(false);
        this.w = null;
        this.t = null;
        this.r = null;
        this.d.release(this);
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void a(DecodeJob<?> decodeJob) {
        j().execute(decodeJob);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void b(g73<R> g73Var, DataSource dataSource, boolean z2) {
        synchronized (this) {
            this.q = g73Var;
            this.r = dataSource;
            this.y = z2;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void c(GlideException glideException) {
        synchronized (this) {
            this.t = glideException;
        }
        n();
    }

    @Override // vu0.f
    @NonNull
    public gp3 d() {
        return this.f7822b;
    }

    synchronized void e(i73 i73Var, Executor executor) {
        this.f7822b.c();
        this.f7821a.a(i73Var, executor);
        boolean z2 = true;
        if (this.s) {
            k(1);
            executor.execute(new b(i73Var));
        } else if (this.u) {
            k(1);
            executor.execute(new a(i73Var));
        } else {
            if (this.x) {
                z2 = false;
            }
            pz2.a(z2, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    @GuardedBy("this")
    void f(i73 i73Var) {
        try {
            i73Var.c(this.t);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    @GuardedBy("this")
    void g(i73 i73Var) {
        try {
            i73Var.b(this.v, this.r, this.y);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.x = true;
        this.w.f();
        this.f.c(this, this.l);
    }

    void i() {
        m<?> mVar;
        synchronized (this) {
            this.f7822b.c();
            pz2.a(m(), "Not yet complete!");
            int iDecrementAndGet = this.k.decrementAndGet();
            pz2.a(iDecrementAndGet >= 0, "Can't decrement below 0");
            if (iDecrementAndGet == 0) {
                mVar = this.v;
                q();
            } else {
                mVar = null;
            }
        }
        if (mVar != null) {
            mVar.f();
        }
    }

    synchronized void k(int i) {
        m<?> mVar;
        pz2.a(m(), "Not yet complete!");
        if (this.k.getAndAdd(i) == 0 && (mVar = this.v) != null) {
            mVar.c();
        }
    }

    @VisibleForTesting
    synchronized i<R> l(ct1 ct1Var, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.l = ct1Var;
        this.m = z2;
        this.n = z3;
        this.o = z4;
        this.p = z5;
        return this;
    }

    void n() {
        synchronized (this) {
            this.f7822b.c();
            if (this.x) {
                q();
                return;
            }
            if (this.f7821a.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
            if (this.u) {
                throw new IllegalStateException("Already failed once");
            }
            this.u = true;
            ct1 ct1Var = this.l;
            e eVarE = this.f7821a.e();
            k(eVarE.size() + 1);
            this.f.b(this, ct1Var, null);
            for (d dVar : eVarE) {
                dVar.f7829b.execute(new a(dVar.f7828a));
            }
            i();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void o() {
        synchronized (this) {
            this.f7822b.c();
            if (this.x) {
                this.q.a();
                q();
                return;
            }
            if (this.f7821a.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            }
            if (this.s) {
                throw new IllegalStateException("Already have resource");
            }
            this.v = this.e.a(this.q, this.m, this.l, this.f7823c);
            this.s = true;
            e eVarE = this.f7821a.e();
            k(eVarE.size() + 1);
            this.f.b(this, this.l, this.v);
            for (d dVar : eVarE) {
                dVar.f7829b.execute(new b(dVar.f7828a));
            }
            i();
        }
    }

    boolean p() {
        return this.p;
    }

    synchronized void r(i73 i73Var) {
        this.f7822b.c();
        this.f7821a.i(i73Var);
        if (this.f7821a.isEmpty()) {
            h();
            if ((this.s || this.u) && this.k.get() == 0) {
                q();
            }
        }
    }

    public synchronized void s(DecodeJob<R> decodeJob) {
        this.w = decodeJob;
        (decodeJob.N() ? this.g : j()).execute(decodeJob);
    }

    @VisibleForTesting
    i(pa1 pa1Var, pa1 pa1Var2, pa1 pa1Var3, pa1 pa1Var4, j jVar, m.a aVar, Pools.Pool<i<?>> pool, c cVar) {
        this.f7821a = new e();
        this.f7822b = gp3.a();
        this.k = new AtomicInteger();
        this.g = pa1Var;
        this.h = pa1Var2;
        this.i = pa1Var3;
        this.j = pa1Var4;
        this.f = jVar;
        this.f7823c = aVar;
        this.d = pool;
        this.e = cVar;
    }
}
