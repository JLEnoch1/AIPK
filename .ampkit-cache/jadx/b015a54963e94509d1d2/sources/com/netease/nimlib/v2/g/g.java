package com.netease.nimlib.v2.g;

import android.os.Handler;
import android.util.SparseArray;
import com.netease.nimlib.o.z;
import com.netease.nimlib.sdk.AbortableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, e> f17239b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<AbortableFuture> f17240c = new SparseArray<>();
    private final Handler d = com.netease.nimlib.c.b.a.c().a("multi_transaction_executor");
    private final Handler e = com.netease.nimlib.c.b.a.c().a("multi_transaction_executor_high");

    g(int i) {
        this.f17238a = i;
    }

    Handler b(com.netease.nimlib.i.a aVar) {
        return aVar.d() > 0 ? this.e : this.d;
    }

    void c(final com.netease.nimlib.i.a aVar) {
        b(aVar).post(z.a(new Runnable() { // from class: com.netease.nimlib.v2.g.g.2
            @Override // java.lang.Runnable
            public void run() {
                Object objA = g.this.a(aVar);
                if (aVar.b()) {
                    com.netease.nimlib.n.a.a().c(aVar);
                }
                if (objA instanceof AbortableFuture) {
                    synchronized (g.this.f17240c) {
                        g.this.f17240c.put(aVar.c(), (AbortableFuture) objA);
                    }
                }
            }
        }, 2147483647L, new z.a() { // from class: com.netease.nimlib.v2.g.g.3
            @Override // com.netease.nimlib.o.z.a
            public void a(long j) {
                com.netease.nimlib.log.c.b.a.d("MultiTransactionExecutor", "execute(elapse=" + j + ") " + aVar);
            }
        }));
    }

    public void d(com.netease.nimlib.i.a aVar) {
        AbortableFuture abortableFuture;
        com.netease.nimlib.log.c.b.a.d("MultiTransactionExecutor", "abort " + aVar);
        synchronized (this.f17240c) {
            abortableFuture = this.f17240c.get(aVar.c());
            this.f17240c.remove(aVar.c());
        }
        if (abortableFuture != null) {
            abortableFuture.abort();
        }
        com.netease.nimlib.n.a.a().b(aVar);
    }

    void e(com.netease.nimlib.i.a aVar) {
        synchronized (this.f17240c) {
            this.f17240c.remove(aVar.c());
        }
    }

    public int a() {
        return this.f17238a;
    }

    public Object a(com.netease.nimlib.i.a aVar) {
        e eVar = this.f17239b.get(aVar.i());
        if (eVar == null) {
            return null;
        }
        d.a(aVar);
        try {
            com.netease.nimlib.log.c.b.a.d("MultiTransactionExecutor", "execute " + aVar);
            long jA = z.a();
            Object objA = eVar.a(aVar);
            a(aVar, jA);
            return objA;
        } catch (Throwable th) {
            th = th;
            try {
                if ((th instanceof InvocationTargetException) && th.getCause() != null) {
                    th = th.getCause();
                }
                com.netease.nimlib.log.c.b.a.b("MultiTransactionExecutor", "execute " + aVar + " exception", th);
                aVar.a(th, com.netease.nimlib.v2.f.a(eVar.a())).o();
                return null;
            } finally {
                d.d();
            }
        }
    }

    private static void a(final com.netease.nimlib.i.a aVar, long j) {
        z.a(j, 2147483647L, new z.a() { // from class: com.netease.nimlib.v2.g.g.1
            @Override // com.netease.nimlib.o.z.a
            public void a(long j2) {
                com.netease.nimlib.log.c.b.a.d("MultiTransactionExecutor", "execute(cost=" + j2 + ") " + aVar);
            }
        });
    }

    public void a(Class<?> cls, d dVar) {
        this.f17239b.put(cls.getSimpleName(), new e(cls, dVar));
    }
}
