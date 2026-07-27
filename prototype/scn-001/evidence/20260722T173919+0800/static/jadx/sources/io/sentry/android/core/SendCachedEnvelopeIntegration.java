package io.sentry.android.core;

import defpackage.c43;
import defpackage.gm1;
import defpackage.hm1;
import defpackage.lf1;
import defpackage.ne3;
import defpackage.pe3;
import defpackage.tl2;
import defpackage.xt1;
import io.sentry.DataCategory;
import io.sentry.IConnectionStatusProvider;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
final class SendCachedEnvelopeIntegration implements gm1, IConnectionStatusProvider.a, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final pe3 f22425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xt1<Boolean> f22426b;
    private IConnectionStatusProvider d;
    private lf1 e;
    private SentryAndroidOptions f;
    private ne3 g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f22427c = new AtomicBoolean(false);
    private final AtomicBoolean h = new AtomicBoolean(false);
    private final AtomicBoolean i = new AtomicBoolean(false);

    public SendCachedEnvelopeIntegration(pe3 pe3Var, xt1<Boolean> xt1Var) {
        this.f22425a = (pe3) tl2.c(pe3Var, "SendFireAndForgetFactory is required");
        this.f22426b = xt1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(SentryAndroidOptions sentryAndroidOptions, lf1 lf1Var) {
        try {
            if (this.i.get()) {
                sentryAndroidOptions.getLogger().c(SentryLevel.INFO, "SendCachedEnvelopeIntegration, not trying to send after closing.", new Object[0]);
                return;
            }
            if (!this.h.getAndSet(true)) {
                IConnectionStatusProvider connectionStatusProvider = sentryAndroidOptions.getConnectionStatusProvider();
                this.d = connectionStatusProvider;
                connectionStatusProvider.c(this);
                this.g = this.f22425a.a(lf1Var, sentryAndroidOptions);
            }
            IConnectionStatusProvider iConnectionStatusProvider = this.d;
            if (iConnectionStatusProvider != null && iConnectionStatusProvider.b() == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                sentryAndroidOptions.getLogger().c(SentryLevel.INFO, "SendCachedEnvelopeIntegration, no connection.", new Object[0]);
                return;
            }
            c43 c43VarN = lf1Var.n();
            if (c43VarN != null && c43VarN.w(DataCategory.All)) {
                sentryAndroidOptions.getLogger().c(SentryLevel.INFO, "SendCachedEnvelopeIntegration, rate limiting active.", new Object[0]);
                return;
            }
            ne3 ne3Var = this.g;
            if (ne3Var == null) {
                sentryAndroidOptions.getLogger().c(SentryLevel.ERROR, "SendCachedEnvelopeIntegration factory is null.", new Object[0]);
            } else {
                ne3Var.send();
            }
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().b(SentryLevel.ERROR, "Failed trying to send cached events.", th);
        }
    }

    private synchronized void h(final lf1 lf1Var, final SentryAndroidOptions sentryAndroidOptions) {
        try {
            try {
                Future<?> futureSubmit = sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f22456a.g(sentryAndroidOptions, lf1Var);
                    }
                });
                if (this.f22426b.a().booleanValue() && this.f22427c.compareAndSet(false, true)) {
                    sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "Startup Crash marker exists, blocking flush.", new Object[0]);
                    try {
                        futureSubmit.get(sentryAndroidOptions.getStartupCrashFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
                    } catch (TimeoutException unused) {
                        sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "Synchronous send timed out, continuing in the background.", new Object[0]);
                    }
                }
                sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "SendCachedEnvelopeIntegration installed.", new Object[0]);
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().b(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent", th);
            }
        } catch (RejectedExecutionException e) {
            sentryAndroidOptions.getLogger().b(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?", e);
        }
    }

    @Override // io.sentry.IConnectionStatusProvider.a
    public void b(IConnectionStatusProvider.ConnectionStatus connectionStatus) {
        SentryAndroidOptions sentryAndroidOptions;
        lf1 lf1Var = this.e;
        if (lf1Var == null || (sentryAndroidOptions = this.f) == null) {
            return;
        }
        h(lf1Var, sentryAndroidOptions);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.i.set(true);
        IConnectionStatusProvider iConnectionStatusProvider = this.d;
        if (iConnectionStatusProvider != null) {
            iConnectionStatusProvider.d(this);
        }
    }

    @Override // defpackage.gm1
    public void m(lf1 lf1Var, SentryOptions sentryOptions) {
        this.e = (lf1) tl2.c(lf1Var, "Hub is required");
        this.f = (SentryAndroidOptions) tl2.c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        if (!this.f22425a.b(sentryOptions.getCacheDirPath(), sentryOptions.getLogger())) {
            sentryOptions.getLogger().c(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
        } else {
            hm1.a("SendCachedEnvelope");
            h(lf1Var, this.f);
        }
    }
}
