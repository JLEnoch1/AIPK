package defpackage;

import com.facebook.common.memory.PooledByteBuffer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class eq {
    private static final Class<?> h = eq.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final iv0 f20547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dy2 f20548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gy2 f20549c;
    private final Executor d;
    private final Executor e;
    private final uo3 f = uo3.b();
    private final uh1 g;

    class a implements Callable<io0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f20550a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ xr f20551b;

        a(AtomicBoolean atomicBoolean, xr xrVar) {
            this.f20550a = atomicBoolean;
            this.f20551b = xrVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public io0 call() throws Exception {
            try {
                if (z21.d()) {
                    z21.a("BufferedDiskCache#getAsync");
                }
                if (this.f20550a.get()) {
                    throw new CancellationException();
                }
                io0 io0VarA = eq.this.f.a(this.f20551b);
                if (io0VarA != null) {
                    su0.n(eq.h, "Found image for %s in staging area", this.f20551b.a());
                    eq.this.g.a(this.f20551b);
                } else {
                    su0.n(eq.h, "Did not find image for %s in staging area", this.f20551b.a());
                    eq.this.g.l();
                    try {
                        yx yxVarH = yx.H(eq.this.l(this.f20551b));
                        try {
                            io0VarA = new io0((yx<PooledByteBuffer>) yxVarH);
                        } finally {
                            yx.w(yxVarH);
                        }
                    } catch (Exception unused) {
                        if (!z21.d()) {
                            return null;
                        }
                        z21.b();
                        return null;
                    }
                }
                if (!Thread.interrupted()) {
                    return io0VarA;
                }
                su0.m(eq.h, "Host thread was interrupted, decreasing reference count");
                io0VarA.close();
                throw new InterruptedException();
            } finally {
                if (z21.d()) {
                    z21.b();
                }
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ xr f20553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ io0 f20554b;

        b(xr xrVar, io0 io0Var) {
            this.f20553a = xrVar;
            this.f20554b = io0Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (z21.d()) {
                    z21.a("BufferedDiskCache#putAsync");
                }
                eq.this.n(this.f20553a, this.f20554b);
            } finally {
                eq.this.f.f(this.f20553a, this.f20554b);
                io0.q(this.f20554b);
                if (z21.d()) {
                    z21.b();
                }
            }
        }
    }

    class c implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ xr f20556a;

        c(xr xrVar) {
            this.f20556a = xrVar;
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            try {
                if (z21.d()) {
                    z21.a("BufferedDiskCache#remove");
                }
                eq.this.f.e(this.f20556a);
                eq.this.f20547a.b(this.f20556a);
            } finally {
                if (z21.d()) {
                    z21.b();
                }
            }
        }
    }

    class d implements ug4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ io0 f20558a;

        d(io0 io0Var) {
            this.f20558a = io0Var;
        }

        @Override // defpackage.ug4
        public void a(OutputStream outputStream) throws IOException {
            eq.this.f20549c.a(this.f20558a.getInputStream(), outputStream);
        }
    }

    public eq(iv0 iv0Var, dy2 dy2Var, gy2 gy2Var, Executor executor, Executor executor2, uh1 uh1Var) {
        this.f20547a = iv0Var;
        this.f20548b = dy2Var;
        this.f20549c = gy2Var;
        this.d = executor;
        this.e = executor2;
        this.g = uh1Var;
    }

    private ls3<io0> h(xr xrVar, io0 io0Var) {
        su0.n(h, "Found image for %s in staging area", xrVar.a());
        this.g.a(xrVar);
        return ls3.f(io0Var);
    }

    private ls3<io0> j(xr xrVar, AtomicBoolean atomicBoolean) {
        try {
            return ls3.call(new a(atomicBoolean, xrVar), this.d);
        } catch (Exception e) {
            su0.v(h, e, "Failed to schedule disk-cache read for %s", xrVar.a());
            return ls3.e(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PooledByteBuffer l(xr xrVar) throws IOException {
        try {
            Class<?> cls = h;
            su0.n(cls, "Disk cache read for %s", xrVar.a());
            xl xlVarA = this.f20547a.a(xrVar);
            if (xlVarA == null) {
                su0.n(cls, "Disk cache miss for %s", xrVar.a());
                this.g.k();
                return null;
            }
            su0.n(cls, "Found entry in disk cache for %s", xrVar.a());
            this.g.j(xrVar);
            InputStream inputStreamA = xlVarA.a();
            try {
                PooledByteBuffer pooledByteBufferB = this.f20548b.b(inputStreamA, (int) xlVarA.size());
                inputStreamA.close();
                su0.n(cls, "Successful read from disk cache for %s", xrVar.a());
                return pooledByteBufferB;
            } catch (Throwable th) {
                inputStreamA.close();
                throw th;
            }
        } catch (IOException e) {
            su0.v(h, e, "Exception reading from cache for %s", xrVar.a());
            this.g.d();
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(xr xrVar, io0 io0Var) {
        Class<?> cls = h;
        su0.n(cls, "About to write to disk-cache for key %s", xrVar.a());
        try {
            this.f20547a.insert(xrVar, new d(io0Var));
            su0.n(cls, "Successful disk-cache write for key %s", xrVar.a());
        } catch (IOException e) {
            su0.v(h, e, "Failed to write to disk-cache for key %s", xrVar.a());
        }
    }

    public ls3<io0> i(xr xrVar, AtomicBoolean atomicBoolean) {
        try {
            if (z21.d()) {
                z21.a("BufferedDiskCache#get");
            }
            io0 io0VarA = this.f.a(xrVar);
            if (io0VarA != null) {
                return h(xrVar, io0VarA);
            }
            ls3<io0> ls3VarJ = j(xrVar, atomicBoolean);
            if (z21.d()) {
                z21.b();
            }
            return ls3VarJ;
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    public void k(xr xrVar, io0 io0Var) {
        try {
            if (z21.d()) {
                z21.a("BufferedDiskCache#put");
            }
            kz2.g(xrVar);
            kz2.b(io0.U(io0Var));
            this.f.d(xrVar, io0Var);
            io0 io0VarM = io0.m(io0Var);
            try {
                this.e.execute(new b(xrVar, io0VarM));
            } catch (Exception e) {
                su0.v(h, e, "Failed to schedule disk-cache write for %s", xrVar.a());
                this.f.f(xrVar, io0Var);
                io0.q(io0VarM);
            }
        } finally {
            if (z21.d()) {
                z21.b();
            }
        }
    }

    public ls3<Void> m(xr xrVar) {
        kz2.g(xrVar);
        this.f.e(xrVar);
        try {
            return ls3.call(new c(xrVar), this.e);
        } catch (Exception e) {
            su0.v(h, e, "Failed to schedule disk-cache remove for %s", xrVar.a());
            return ls3.e(e);
        }
    }
}
