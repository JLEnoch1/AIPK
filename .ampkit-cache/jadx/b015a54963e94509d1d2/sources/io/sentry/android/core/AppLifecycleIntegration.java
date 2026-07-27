package io.sentry.android.core;

import androidx.lifecycle.ProcessLifecycleOwner;
import defpackage.gm1;
import defpackage.hm1;
import defpackage.i8;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.tl2;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class AppLifecycleIntegration implements gm1, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile LifecycleWatcher f22397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SentryAndroidOptions f22398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z f22399c;

    public AppLifecycleIntegration() {
        this(new z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void q(lf1 lf1Var) {
        SentryAndroidOptions sentryAndroidOptions = this.f22398b;
        if (sentryAndroidOptions == null) {
            return;
        }
        this.f22397a = new LifecycleWatcher(lf1Var, sentryAndroidOptions.getSessionTrackingIntervalMillis(), this.f22398b.isEnableAutoSessionTracking(), this.f22398b.isEnableAppLifecycleBreadcrumbs());
        try {
            ProcessLifecycleOwner.get().getLifecycle().addObserver(this.f22397a);
            this.f22398b.getLogger().c(SentryLevel.DEBUG, "AppLifecycleIntegration installed.", new Object[0]);
            hm1.a("AppLifecycle");
        } catch (Throwable th) {
            this.f22397a = null;
            this.f22398b.getLogger().b(SentryLevel.ERROR, "AppLifecycleIntegration failed to get Lifecycle and could not be installed.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void h() {
        LifecycleWatcher lifecycleWatcher = this.f22397a;
        if (lifecycleWatcher != null) {
            ProcessLifecycleOwner.get().getLifecycle().removeObserver(lifecycleWatcher);
            SentryAndroidOptions sentryAndroidOptions = this.f22398b;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "AppLifecycleIntegration removed.", new Object[0]);
            }
        }
        this.f22397a = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f22397a == null) {
            return;
        }
        if (i8.b().a()) {
            h();
        } else {
            this.f22399c.b(new Runnable() { // from class: ae
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1253a.h();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0078 -> B:20:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0085 -> B:20:0x0090). Please report as a decompilation issue!!! */
    @Override // defpackage.gm1
    public void m(final lf1 lf1Var, SentryOptions sentryOptions) {
        tl2.c(lf1Var, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) tl2.c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f22398b = sentryAndroidOptions;
        mf1 logger = sentryAndroidOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.c(sentryLevel, "enableSessionTracking enabled: %s", Boolean.valueOf(this.f22398b.isEnableAutoSessionTracking()));
        this.f22398b.getLogger().c(sentryLevel, "enableAppLifecycleBreadcrumbs enabled: %s", Boolean.valueOf(this.f22398b.isEnableAppLifecycleBreadcrumbs()));
        if (this.f22398b.isEnableAutoSessionTracking() || this.f22398b.isEnableAppLifecycleBreadcrumbs()) {
            try {
                ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.Companion;
                if (i8.b().a()) {
                    q(lf1Var);
                    sentryOptions = sentryOptions;
                } else {
                    this.f22399c.b(new Runnable() { // from class: be
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f2078a.q(lf1Var);
                        }
                    });
                    sentryOptions = sentryOptions;
                }
            } catch (ClassNotFoundException e) {
                mf1 logger2 = sentryOptions.getLogger();
                logger2.b(SentryLevel.INFO, "androidx.lifecycle is not available, AppLifecycleIntegration won't be installed", e);
                sentryOptions = logger2;
            } catch (IllegalStateException e2) {
                mf1 logger3 = sentryOptions.getLogger();
                logger3.b(SentryLevel.ERROR, "AppLifecycleIntegration could not be installed", e2);
                sentryOptions = logger3;
            }
        }
    }

    AppLifecycleIntegration(z zVar) {
        this.f22399c = zVar;
    }
}
