package io.sentry.android.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Process;
import android.os.SystemClock;
import defpackage.gg3;
import defpackage.h8;
import defpackage.iq;
import defpackage.mf1;
import defpackage.mg1;
import defpackage.oy3;
import defpackage.sf3;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.performance.AppStartMetrics;
import io.sentry.k0;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class SentryPerformanceProvider extends u {
    private static final long e = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application f22428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mf1 f22429c;
    private final iq d;

    public SentryPerformanceProvider() {
        h8 h8Var = new h8();
        this.f22429c = h8Var;
        this.d = new iq(h8Var);
    }

    private void a(AppStartMetrics appStartMetrics) {
        Context context = getContext();
        if (context == null) {
            this.f22429c.c(SentryLevel.FATAL, "App. Context from ContentProvider is null", new Object[0]);
            return;
        }
        if (this.d.d() < 21) {
            return;
        }
        File file = new File(h.d(context), "app_start_profiling_config");
        if (file.exists() && file.canRead()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    k0 k0Var = (k0) new io.sentry.p(SentryOptions.empty()).c(bufferedReader, k0.class);
                    if (k0Var == null) {
                        this.f22429c.c(SentryLevel.WARNING, "Unable to deserialize the SentryAppStartProfilingOptions. App start profiling will not start.", new Object[0]);
                        bufferedReader.close();
                        return;
                    }
                    if (!k0Var.f()) {
                        this.f22429c.c(SentryLevel.INFO, "Profiling is not enabled. App start profiling will not start.", new Object[0]);
                        bufferedReader.close();
                        return;
                    }
                    oy3 oy3Var = new oy3(Boolean.valueOf(k0Var.g()), k0Var.d(), Boolean.valueOf(k0Var.e()), k0Var.a());
                    appStartMetrics.A(oy3Var);
                    if (oy3Var.b().booleanValue() && oy3Var.d().booleanValue()) {
                        this.f22429c.c(SentryLevel.DEBUG, "App start profiling started.", new Object[0]);
                        k kVar = new k(context, this.d, new gg3(context, this.f22429c, this.d), this.f22429c, k0Var.b(), k0Var.f(), k0Var.c(), new sf3());
                        appStartMetrics.z(kVar);
                        kVar.start();
                        bufferedReader.close();
                        return;
                    }
                    this.f22429c.c(SentryLevel.DEBUG, "App start profiling was not sampled. It will not start.", new Object[0]);
                    bufferedReader.close();
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException e2) {
                this.f22429c.b(SentryLevel.ERROR, "App start profiling config file not found. ", e2);
            } catch (Throwable th3) {
                this.f22429c.b(SentryLevel.ERROR, "Error reading app start profiling config file. ", th3);
            }
        }
    }

    @SuppressLint({"NewApi"})
    private void b(Context context, AppStartMetrics appStartMetrics) {
        appStartMetrics.q().s(e);
        if (this.d.d() >= 24) {
            appStartMetrics.j().s(Process.getStartUptimeMillis());
        }
        if (context instanceof Application) {
            this.f22428b = (Application) context;
        }
        Application application = this.f22428b;
        if (application == null) {
            return;
        }
        appStartMetrics.y(application);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        if (SentryPerformanceProvider.class.getName().equals(providerInfo.authority)) {
            throw new IllegalStateException("An applicationId is required to fulfill the manifest placeholder.");
        }
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        AppStartMetrics appStartMetricsP = AppStartMetrics.p();
        b(getContext(), appStartMetricsP);
        a(appStartMetricsP);
        return true;
    }

    @Override // android.content.ContentProvider
    public void shutdown() {
        synchronized (AppStartMetrics.p()) {
            mg1 mg1VarH = AppStartMetrics.p().h();
            if (mg1VarH != null) {
                mg1VarH.close();
            }
        }
    }
}
