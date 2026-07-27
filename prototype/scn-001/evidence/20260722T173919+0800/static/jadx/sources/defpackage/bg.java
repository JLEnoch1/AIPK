package defpackage;

import defpackage.od1;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.clientreport.DiscardReason;
import java.io.IOException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class bg implements og1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h33 f2095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ef1 f2096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SentryOptions f2097c;
    private final c43 d;
    private final qg1 e;
    private final ee1 f;
    private volatile Runnable g;

    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f2098a;

        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder();
            sb.append("SentryAsyncConnection-");
            int i = this.f2098a;
            this.f2098a = i + 1;
            sb.append(i);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final if3 f2099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final jd1 f2100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ef1 f2101c;
        private final q04 d = q04.a();

        c(if3 if3Var, jd1 jd1Var, ef1 ef1Var) {
            this.f2099a = (if3) tl2.c(if3Var, "Envelope is required.");
            this.f2100b = jd1Var;
            this.f2101c = (ef1) tl2.c(ef1Var, "EnvelopeCache is required.");
        }

        private q04 j() {
            q04 q04Var = this.d;
            this.f2099a.b().d(null);
            this.f2101c.r(this.f2099a, this.f2100b);
            od1.o(this.f2100b, ti0.class, new od1.a() { // from class: dg
                @Override // od1.a
                public final void accept(Object obj) {
                    this.f20161a.k((ti0) obj);
                }
            });
            if (!bg.this.e.isConnected()) {
                od1.p(this.f2100b, x83.class, new od1.a() { // from class: hg
                    @Override // od1.a
                    public final void accept(Object obj) {
                        ((x83) obj).c(true);
                    }
                }, new od1.b() { // from class: ig
                    @Override // od1.b
                    public final void a(Object obj, Class cls) {
                        this.f22221a.p(obj, cls);
                    }
                });
                return q04Var;
            }
            final if3 if3VarD = bg.this.f2097c.getClientReportRecorder().d(this.f2099a);
            try {
                if3VarD.b().d(b90.j(bg.this.f2097c.getDateProvider().now().g()));
                q04 q04VarH = bg.this.f.h(if3VarD);
                if (q04VarH.d()) {
                    this.f2101c.h(this.f2099a);
                    return q04VarH;
                }
                String str = "The transport failed to send the envelope with response code " + q04VarH.c();
                bg.this.f2097c.getLogger().c(SentryLevel.ERROR, str, new Object[0]);
                if (q04VarH.c() >= 400 && q04VarH.c() != 429) {
                    od1.n(this.f2100b, x83.class, new od1.c() { // from class: eg
                        @Override // od1.c
                        public final void accept(Object obj) {
                            this.f20474a.l(if3VarD, obj);
                        }
                    });
                }
                throw new IllegalStateException(str);
            } catch (IOException e) {
                od1.p(this.f2100b, x83.class, new od1.a() { // from class: fg
                    @Override // od1.a
                    public final void accept(Object obj) {
                        ((x83) obj).c(true);
                    }
                }, new od1.b() { // from class: gg
                    @Override // od1.b
                    public final void a(Object obj, Class cls) {
                        this.f21543a.n(if3VarD, obj, cls);
                    }
                });
                throw new IllegalStateException("Sending the event failed.", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void k(ti0 ti0Var) {
            if (!ti0Var.b(this.f2099a.b().a())) {
                bg.this.f2097c.getLogger().c(SentryLevel.DEBUG, "Not firing envelope flush as there's an ongoing transaction", new Object[0]);
            } else {
                ti0Var.d();
                bg.this.f2097c.getLogger().c(SentryLevel.DEBUG, "Disk flush envelope fired", new Object[0]);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void l(if3 if3Var, Object obj) {
            bg.this.f2097c.getClientReportRecorder().e(DiscardReason.NETWORK_ERROR, if3Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(if3 if3Var, Object obj, Class cls) {
            pz1.a(cls, obj, bg.this.f2097c.getLogger());
            bg.this.f2097c.getClientReportRecorder().e(DiscardReason.NETWORK_ERROR, if3Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p(Object obj, Class cls) {
            pz1.a(cls, obj, bg.this.f2097c.getLogger());
            bg.this.f2097c.getClientReportRecorder().e(DiscardReason.NETWORK_ERROR, this.f2099a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q(q04 q04Var, mq3 mq3Var) {
            bg.this.f2097c.getLogger().c(SentryLevel.DEBUG, "Marking envelope submission result: %s", Boolean.valueOf(q04Var.d()));
            mq3Var.setResult(q04Var.d());
        }

        @Override // java.lang.Runnable
        public void run() {
            bg.this.g = this;
            final q04 q04VarJ = this.d;
            try {
                q04VarJ = j();
                bg.this.f2097c.getLogger().c(SentryLevel.DEBUG, "Envelope flushed", new Object[0]);
            } finally {
            }
        }
    }

    public bg(SentryOptions sentryOptions, c43 c43Var, qg1 qg1Var, p63 p63Var) {
        this(A(sentryOptions.getMaxQueueSize(), sentryOptions.getEnvelopeDiskCache(), sentryOptions.getLogger(), sentryOptions.getDateProvider()), sentryOptions, c43Var, qg1Var, new ee1(sentryOptions, p63Var, c43Var));
    }

    private static h33 A(int i, final ef1 ef1Var, final mf1 mf1Var, hf3 hf3Var) {
        return new h33(1, i, new b(), new RejectedExecutionHandler() { // from class: yf
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                bg.D(ef1Var, mf1Var, runnable, threadPoolExecutor);
            }
        }, mf1Var, hf3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(ef1 ef1Var, mf1 mf1Var, Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        if (runnable instanceof c) {
            c cVar = (c) runnable;
            if (!od1.h(cVar.f2100b, js.class)) {
                ef1Var.r(cVar.f2099a, cVar.f2100b);
            }
            I(cVar.f2100b, true);
            mf1Var.c(SentryLevel.WARNING, "Envelope rejected", new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(to0 to0Var) {
        to0Var.b();
        this.f2097c.getLogger().c(SentryLevel.DEBUG, "Envelope enqueued", new Object[0]);
    }

    private static void I(jd1 jd1Var, final boolean z) {
        od1.o(jd1Var, mq3.class, new od1.a() { // from class: zf
            @Override // od1.a
            public final void accept(Object obj) {
                ((mq3) obj).setResult(false);
            }
        });
        od1.o(jd1Var, x83.class, new od1.a() { // from class: ag
            @Override // od1.a
            public final void accept(Object obj) {
                ((x83) obj).c(z);
            }
        });
    }

    @Override // defpackage.og1
    public /* synthetic */ void Q(if3 if3Var) throws IOException {
        ng1.b(this, if3Var);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        l(false);
    }

    @Override // defpackage.og1
    public boolean k() {
        return (this.d.A() || this.f2095a.a()) ? false : true;
    }

    @Override // defpackage.og1
    public void l(boolean z) throws IOException {
        long flushTimeoutMillis;
        this.d.close();
        this.f2095a.shutdown();
        this.f2097c.getLogger().c(SentryLevel.DEBUG, "Shutting down", new Object[0]);
        if (z) {
            flushTimeoutMillis = 0;
        } else {
            try {
                flushTimeoutMillis = this.f2097c.getFlushTimeoutMillis();
            } catch (InterruptedException unused) {
                this.f2097c.getLogger().c(SentryLevel.DEBUG, "Thread interrupted while closing the connection.", new Object[0]);
                Thread.currentThread().interrupt();
                return;
            }
        }
        if (this.f2095a.awaitTermination(flushTimeoutMillis, TimeUnit.MILLISECONDS)) {
            return;
        }
        this.f2097c.getLogger().c(SentryLevel.WARNING, "Failed to shutdown the async connection async sender  within " + flushTimeoutMillis + " ms. Trying to force it now.", new Object[0]);
        this.f2095a.shutdownNow();
        if (this.g != null) {
            this.f2095a.getRejectedExecutionHandler().rejectedExecution(this.g, this.f2095a);
        }
    }

    @Override // defpackage.og1
    public c43 n() {
        return this.d;
    }

    @Override // defpackage.og1
    public void o(long j) {
        this.f2095a.c(j);
    }

    @Override // defpackage.og1
    public void z(if3 if3Var, jd1 jd1Var) throws IOException {
        ef1 ef1VarA = this.f2096b;
        boolean z = false;
        if (od1.h(jd1Var, js.class)) {
            ef1VarA = ve2.a();
            this.f2097c.getLogger().c(SentryLevel.DEBUG, "Captured Envelope is already cached", new Object[0]);
            z = true;
        }
        if3 if3VarQ = this.d.q(if3Var, jd1Var);
        if (if3VarQ == null) {
            if (z) {
                this.f2096b.h(if3Var);
                return;
            }
            return;
        }
        if (od1.h(jd1Var, UncaughtExceptionHandlerIntegration.a.class)) {
            if3VarQ = this.f2097c.getClientReportRecorder().d(if3VarQ);
        }
        Future<?> futureSubmit = this.f2095a.submit(new c(if3VarQ, jd1Var, ef1VarA));
        if (futureSubmit == null || !futureSubmit.isCancelled()) {
            od1.o(jd1Var, to0.class, new od1.a() { // from class: xf
                @Override // od1.a
                public final void accept(Object obj) {
                    this.f27748a.H((to0) obj);
                }
            });
        } else {
            this.f2097c.getClientReportRecorder().e(DiscardReason.QUEUE_OVERFLOW, if3VarQ);
        }
    }

    public bg(h33 h33Var, SentryOptions sentryOptions, c43 c43Var, qg1 qg1Var, ee1 ee1Var) {
        this.g = null;
        this.f2095a = (h33) tl2.c(h33Var, "executor is required");
        this.f2096b = (ef1) tl2.c(sentryOptions.getEnvelopeDiskCache(), "envelopeCache is required");
        this.f2097c = (SentryOptions) tl2.c(sentryOptions, "options is required");
        this.d = (c43) tl2.c(c43Var, "rateLimiter is required");
        this.e = (qg1) tl2.c(qg1Var, "transportGate is required");
        this.f = (ee1) tl2.c(ee1Var, "httpConnection is required");
    }
}
