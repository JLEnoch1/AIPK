package io.sentry;

import defpackage.gm1;
import defpackage.hm1;
import defpackage.jd1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.np;
import defpackage.od1;
import defpackage.rz3;
import defpackage.tl2;
import defpackage.yh3;
import defpackage.z12;
import io.sentry.exception.ExceptionMechanismException;
import io.sentry.hints.EventDropReason;
import io.sentry.v1;
import java.io.Closeable;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class UncaughtExceptionHandlerIntegration implements gm1, Thread.UncaughtExceptionHandler, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f22365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lf1 f22366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SentryOptions f22367c;
    private boolean d;
    private final v1 e;

    @ApiStatus.Internal
    public static class a extends np implements yh3, rz3 {
        private final AtomicReference<mg3> d;

        public a(long j, mf1 mf1Var) {
            super(j, mf1Var);
            this.d = new AtomicReference<>();
        }

        @Override // defpackage.ti0
        public boolean b(mg3 mg3Var) {
            mg3 mg3Var2 = this.d.get();
            return mg3Var2 != null && mg3Var2.equals(mg3Var);
        }

        @Override // defpackage.ti0
        public void c(mg3 mg3Var) {
            this.d.set(mg3Var);
        }
    }

    public UncaughtExceptionHandlerIntegration() {
        this(v1.a.c());
    }

    static Throwable b(Thread thread, Throwable th) {
        z12 z12Var = new z12();
        z12Var.i(Boolean.FALSE);
        z12Var.j("UncaughtExceptionHandler");
        return new ExceptionMechanismException(z12Var, th, thread);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this == this.e.b()) {
            this.e.a(this.f22365a);
            SentryOptions sentryOptions = this.f22367c;
            if (sentryOptions != null) {
                sentryOptions.getLogger().c(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // defpackage.gm1
    public void m(lf1 lf1Var, SentryOptions sentryOptions) {
        if (this.d) {
            sentryOptions.getLogger().c(SentryLevel.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.", new Object[0]);
            return;
        }
        this.d = true;
        this.f22366b = (lf1) tl2.c(lf1Var, "Hub is required");
        SentryOptions sentryOptions2 = (SentryOptions) tl2.c(sentryOptions, "SentryOptions is required");
        this.f22367c = sentryOptions2;
        mf1 logger = sentryOptions2.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.c(sentryLevel, "UncaughtExceptionHandlerIntegration enabled: %s", Boolean.valueOf(this.f22367c.isEnableUncaughtExceptionHandler()));
        if (this.f22367c.isEnableUncaughtExceptionHandler()) {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandlerB = this.e.b();
            if (uncaughtExceptionHandlerB != null) {
                this.f22367c.getLogger().c(sentryLevel, "default UncaughtExceptionHandler class='" + uncaughtExceptionHandlerB.getClass().getName() + "'", new Object[0]);
                if (uncaughtExceptionHandlerB instanceof UncaughtExceptionHandlerIntegration) {
                    this.f22365a = ((UncaughtExceptionHandlerIntegration) uncaughtExceptionHandlerB).f22365a;
                } else {
                    this.f22365a = uncaughtExceptionHandlerB;
                }
            }
            this.e.a(this);
            this.f22367c.getLogger().c(sentryLevel, "UncaughtExceptionHandlerIntegration installed.", new Object[0]);
            hm1.a("UncaughtExceptionHandler");
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        SentryOptions sentryOptions = this.f22367c;
        if (sentryOptions == null || this.f22366b == null) {
            return;
        }
        sentryOptions.getLogger().c(SentryLevel.INFO, "Uncaught exception received.", new Object[0]);
        try {
            a aVar = new a(this.f22367c.getFlushTimeoutMillis(), this.f22367c.getLogger());
            g1 g1Var = new g1(b(thread, th));
            g1Var.B0(SentryLevel.FATAL);
            if (this.f22366b.q() == null && g1Var.G() != null) {
                aVar.c(g1Var.G());
            }
            jd1 jd1VarE = od1.e(aVar);
            boolean zEquals = this.f22366b.B(g1Var, jd1VarE).equals(mg3.f24224b);
            EventDropReason eventDropReasonF = od1.f(jd1VarE);
            if ((!zEquals || EventDropReason.MULTITHREADED_DEDUPLICATION.equals(eventDropReasonF)) && !aVar.g()) {
                this.f22367c.getLogger().c(SentryLevel.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", g1Var.G());
            }
        } catch (Throwable th2) {
            this.f22367c.getLogger().b(SentryLevel.ERROR, "Error sending uncaught exception to Sentry.", th2);
        }
        if (this.f22365a != null) {
            this.f22367c.getLogger().c(SentryLevel.INFO, "Invoking inner uncaught exception handler.", new Object[0]);
            this.f22365a.uncaughtException(thread, th);
        } else if (this.f22367c.isPrintUncaughtStackTrace()) {
            th.printStackTrace();
        }
    }

    UncaughtExceptionHandlerIntegration(v1 v1Var) {
        this.d = false;
        this.e = (v1) tl2.c(v1Var, "threadAdapter is required.");
    }
}
