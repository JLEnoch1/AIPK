package io.sentry;

import defpackage.tl2;
import java.net.InetAddress;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
final class m {
    private static final long g = TimeUnit.HOURS.toMillis(5);
    private static final long h = TimeUnit.SECONDS.toMillis(1);
    private static m i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f22694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile String f22695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f22696c;
    private final AtomicBoolean d;
    private final Callable<InetAddress> e;
    private final ExecutorService f;

    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22697a;

        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append("SentryHostnameCache-");
            int i = this.f22697a;
            this.f22697a = i + 1;
            sb.append(i);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    private m() {
        this(g);
    }

    static m e() {
        if (i == null) {
            i = new m();
        }
        return i;
    }

    private void f() {
        this.f22696c = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void h() throws Exception {
        try {
            this.f22695b = this.e.call().getCanonicalHostName();
            this.f22696c = System.currentTimeMillis() + this.f22694a;
            this.d.set(false);
            return null;
        } catch (Throwable th) {
            this.d.set(false);
            throw th;
        }
    }

    private void i() {
        try {
            this.f.submit(new Callable() { // from class: io.sentry.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f22689a.h();
                }
            }).get(h, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            f();
        } catch (RuntimeException | ExecutionException | TimeoutException unused2) {
            f();
        }
    }

    void c() {
        this.f.shutdown();
    }

    String d() {
        if (this.f22696c < System.currentTimeMillis() && this.d.compareAndSet(false, true)) {
            i();
        }
        return this.f22695b;
    }

    m(long j) {
        this(j, new Callable() { // from class: io.sentry.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return InetAddress.getLocalHost();
            }
        });
    }

    m(long j, Callable<InetAddress> callable) {
        this.d = new AtomicBoolean(false);
        this.f = Executors.newSingleThreadExecutor(new b());
        this.f22694a = j;
        this.e = (Callable) tl2.c(callable, "getLocalhost is required");
        i();
    }
}
