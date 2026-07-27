package defpackage;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.text.p;

/* JADX INFO: loaded from: classes5.dex */
public final class gr0 {
    public static final void d(ExecutorService executorService, SentryOptions sentryOptions) {
        pn1.f(executorService, "<this>");
        pn1.f(sentryOptions, "options");
        synchronized (executorService) {
            if (!executorService.isShutdown()) {
                executorService.shutdown();
            }
            try {
            } catch (InterruptedException unused) {
                executorService.shutdownNow();
                Thread.currentThread().interrupt();
            }
            if (executorService.awaitTermination(sentryOptions.getShutdownTimeoutMillis(), TimeUnit.MILLISECONDS)) {
                k34 k34Var = k34.f23233a;
            } else {
                executorService.shutdownNow();
                k34 k34Var2 = k34.f23233a;
            }
        }
    }

    public static final ScheduledFuture<?> e(ScheduledExecutorService scheduledExecutorService, final SentryOptions sentryOptions, final String str, long j, long j2, TimeUnit timeUnit, final Runnable runnable) {
        pn1.f(scheduledExecutorService, "<this>");
        pn1.f(sentryOptions, "options");
        pn1.f(str, "taskName");
        pn1.f(timeUnit, "unit");
        pn1.f(runnable, "task");
        try {
            return scheduledExecutorService.scheduleAtFixedRate(new Runnable() { // from class: er0
                @Override // java.lang.Runnable
                public final void run() {
                    gr0.f(runnable, sentryOptions, str);
                }
            }, j, j2, timeUnit);
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Failed to submit task " + str + " to executor", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Runnable runnable, SentryOptions sentryOptions, String str) {
        pn1.f(runnable, "$task");
        pn1.f(sentryOptions, "$options");
        pn1.f(str, "$taskName");
        try {
            runnable.run();
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Failed to execute task " + str, th);
        }
    }

    public static final Future<?> g(gg1 gg1Var, final SentryOptions sentryOptions, final String str, final Runnable runnable) {
        pn1.f(gg1Var, "<this>");
        pn1.f(sentryOptions, "options");
        pn1.f(str, "taskName");
        pn1.f(runnable, "task");
        try {
            return gg1Var.submit(new Runnable() { // from class: dr0
                @Override // java.lang.Runnable
                public final void run() {
                    gr0.i(runnable, sentryOptions, str);
                }
            });
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Failed to submit task " + str + " to executor", th);
            return null;
        }
    }

    public static final Future<?> h(ExecutorService executorService, final SentryOptions sentryOptions, final String str, final Runnable runnable) {
        pn1.f(executorService, "<this>");
        pn1.f(sentryOptions, "options");
        pn1.f(str, "taskName");
        pn1.f(runnable, "task");
        String name = Thread.currentThread().getName();
        pn1.e(name, "currentThread().name");
        if (p.z(name, "SentryReplayIntegration", false, 2, null)) {
            runnable.run();
            return null;
        }
        try {
            return executorService.submit(new Runnable() { // from class: cr0
                @Override // java.lang.Runnable
                public final void run() {
                    gr0.j(runnable, sentryOptions, str);
                }
            });
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Failed to submit task " + str + " to executor", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(Runnable runnable, SentryOptions sentryOptions, String str) {
        pn1.f(runnable, "$task");
        pn1.f(sentryOptions, "$options");
        pn1.f(str, "$taskName");
        try {
            runnable.run();
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Failed to execute task " + str, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(Runnable runnable, SentryOptions sentryOptions, String str) {
        pn1.f(runnable, "$task");
        pn1.f(sentryOptions, "$options");
        pn1.f(str, "$taskName");
        try {
            runnable.run();
        } catch (Throwable th) {
            sentryOptions.getLogger().b(SentryLevel.ERROR, "Failed to execute task " + str, th);
        }
    }
}
