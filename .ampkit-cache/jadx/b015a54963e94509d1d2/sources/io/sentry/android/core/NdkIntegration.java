package io.sentry.android.core;

import defpackage.gm1;
import defpackage.hm1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.tl2;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class NdkIntegration implements gm1, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f22408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SentryAndroidOptions f22409b;

    public NdkIntegration(Class<?> cls) {
        this.f22408a = cls;
    }

    private void b(SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.setEnableNdk(false);
        sentryAndroidOptions.setEnableScopeSync(false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        SentryAndroidOptions sentryAndroidOptions = this.f22409b;
        if (sentryAndroidOptions == null || !sentryAndroidOptions.isEnableNdk()) {
            return;
        }
        Class<?> cls = this.f22408a;
        try {
            if (cls != null) {
                try {
                    try {
                        cls.getMethod("close", new Class[0]).invoke(null, new Object[0]);
                        this.f22409b.getLogger().c(SentryLevel.DEBUG, "NdkIntegration removed.", new Object[0]);
                    } catch (NoSuchMethodException e) {
                        this.f22409b.getLogger().b(SentryLevel.ERROR, "Failed to invoke the SentryNdk.close method.", e);
                    }
                } finally {
                }
                b(this.f22409b);
            }
        } catch (Throwable th) {
            b(this.f22409b);
        }
    }

    @Override // defpackage.gm1
    public final void m(lf1 lf1Var, SentryOptions sentryOptions) {
        tl2.c(lf1Var, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) tl2.c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f22409b = sentryAndroidOptions;
        boolean zIsEnableNdk = sentryAndroidOptions.isEnableNdk();
        mf1 logger = this.f22409b.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.c(sentryLevel, "NdkIntegration enabled: %s", Boolean.valueOf(zIsEnableNdk));
        if (!zIsEnableNdk || this.f22408a == null) {
            b(this.f22409b);
            return;
        }
        if (this.f22409b.getCacheDirPath() == null) {
            this.f22409b.getLogger().c(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
            b(this.f22409b);
            return;
        }
        try {
            this.f22408a.getMethod("init", SentryAndroidOptions.class).invoke(null, this.f22409b);
            this.f22409b.getLogger().c(sentryLevel, "NdkIntegration installed.", new Object[0]);
            hm1.a("Ndk");
        } catch (NoSuchMethodException e) {
            b(this.f22409b);
            this.f22409b.getLogger().b(SentryLevel.ERROR, "Failed to invoke the SentryNdk.init method.", e);
        } catch (Throwable th) {
            b(this.f22409b);
            this.f22409b.getLogger().b(SentryLevel.ERROR, "Failed to initialize SentryNdk.", th);
        }
    }
}
