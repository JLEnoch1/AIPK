package io.sentry;

import defpackage.gm1;
import defpackage.hm1;
import defpackage.lf1;
import defpackage.tl2;
import io.sentry.ShutdownHookIntegration;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class ShutdownHookIntegration implements gm1, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runtime f22360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Thread f22361b;

    public ShutdownHookIntegration(Runtime runtime) {
        this.f22360a = (Runtime) tl2.c(runtime, "Runtime is required");
    }

    private void h(Runnable runnable) {
        try {
            runnable.run();
        } catch (IllegalStateException e) {
            String message = e.getMessage();
            if (message == null || !(message.equals("Shutdown in progress") || message.equals("VM already shutting down"))) {
                throw e;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.f22360a.removeShutdownHook(this.f22361b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(lf1 lf1Var, SentryOptions sentryOptions) {
        lf1Var.o(sentryOptions.getFlushTimeoutMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(SentryOptions sentryOptions) {
        this.f22360a.addShutdownHook(this.f22361b);
        sentryOptions.getLogger().c(SentryLevel.DEBUG, "ShutdownHookIntegration installed.", new Object[0]);
        hm1.a("ShutdownHook");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f22361b != null) {
            h(new Runnable() { // from class: hl3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21921a.q();
                }
            });
        }
    }

    @Override // defpackage.gm1
    public void m(final lf1 lf1Var, final SentryOptions sentryOptions) {
        tl2.c(lf1Var, "Hub is required");
        tl2.c(sentryOptions, "SentryOptions is required");
        if (!sentryOptions.isEnableShutdownHook()) {
            sentryOptions.getLogger().c(SentryLevel.INFO, "enableShutdownHook is disabled.", new Object[0]);
        } else {
            this.f22361b = new Thread(new Runnable() { // from class: il3
                @Override // java.lang.Runnable
                public final void run() {
                    ShutdownHookIntegration.r(lf1Var, sentryOptions);
                }
            });
            h(new Runnable() { // from class: jl3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f23110a.w(sentryOptions);
                }
            });
        }
    }

    public ShutdownHookIntegration() {
        this(Runtime.getRuntime());
    }
}
