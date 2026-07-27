package io.sentry.android.core;

import defpackage.gm1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.tl2;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class EnvelopeFileObserverIntegration implements gm1, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v f22401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private mf1 f22402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22403c = false;
    private final Object d = new Object();

    private static final class OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
        private OutboxEnvelopeFileObserverIntegration() {
        }

        @Override // io.sentry.android.core.EnvelopeFileObserverIntegration
        protected String q(SentryOptions sentryOptions) {
            return sentryOptions.getOutboxPath();
        }
    }

    public static EnvelopeFileObserverIntegration h() {
        return new OutboxEnvelopeFileObserverIntegration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(lf1 lf1Var, SentryOptions sentryOptions, String str) {
        synchronized (this.d) {
            if (!this.f22403c) {
                w(lf1Var, sentryOptions, str);
            }
        }
    }

    private void w(lf1 lf1Var, SentryOptions sentryOptions, String str) {
        v vVar = new v(str, new io.sentry.y(lf1Var, sentryOptions.getEnvelopeReader(), sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis());
        this.f22401a = vVar;
        try {
            vVar.startWatching();
            sentryOptions.getLogger().c(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration installed.", new Object[0]);
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.d) {
            this.f22403c = true;
        }
        v vVar = this.f22401a;
        if (vVar != null) {
            vVar.stopWatching();
            mf1 mf1Var = this.f22402b;
            if (mf1Var != null) {
                mf1Var.c(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // defpackage.gm1
    public final void m(final lf1 lf1Var, final SentryOptions sentryOptions) {
        tl2.c(lf1Var, "Hub is required");
        tl2.c(sentryOptions, "SentryOptions is required");
        this.f22402b = sentryOptions.getLogger();
        final String strQ = q(sentryOptions);
        if (strQ == null) {
            this.f22402b.c(SentryLevel.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.", new Object[0]);
            return;
        }
        this.f22402b.c(SentryLevel.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", strQ);
        try {
            sentryOptions.getExecutorService().submit(new Runnable() { // from class: bp0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f2201a.r(lf1Var, sentryOptions, strQ);
                }
            });
        } catch (Throwable th) {
            this.f22402b.b(SentryLevel.DEBUG, "Failed to start EnvelopeFileObserverIntegration on executor thread.", th);
        }
    }

    abstract String q(SentryOptions sentryOptions);
}
