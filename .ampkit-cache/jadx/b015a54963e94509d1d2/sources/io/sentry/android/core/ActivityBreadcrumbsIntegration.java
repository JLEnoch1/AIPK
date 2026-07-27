package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.baidu.location.LocationConst;
import defpackage.gm1;
import defpackage.hm1;
import defpackage.jd1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.tl2;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class ActivityBreadcrumbsIntegration implements gm1, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f22375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lf1 f22376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22377c;

    public ActivityBreadcrumbsIntegration(Application application) {
        this.f22375a = (Application) tl2.c(application, "Application is required");
    }

    private void b(Activity activity, String str) {
        if (this.f22376b == null) {
            return;
        }
        io.sentry.c cVar = new io.sentry.c();
        cVar.q(NotificationCompat.CATEGORY_NAVIGATION);
        cVar.n(LocationConst.HDYawConst.KEY_HD_YAW_STATE, str);
        cVar.n("screen", d(activity));
        cVar.m("ui.lifecycle");
        cVar.o(SentryLevel.INFO);
        jd1 jd1Var = new jd1();
        jd1Var.k("android:activity", activity);
        this.f22376b.t(cVar, jd1Var);
    }

    private String d(Activity activity) {
        return activity.getClass().getSimpleName();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f22377c) {
            this.f22375a.unregisterActivityLifecycleCallbacks(this);
            lf1 lf1Var = this.f22376b;
            if (lf1Var != null) {
                lf1Var.getOptions().getLogger().c(SentryLevel.DEBUG, "ActivityBreadcrumbsIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // defpackage.gm1
    public void m(lf1 lf1Var, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) tl2.c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f22376b = (lf1) tl2.c(lf1Var, "Hub is required");
        this.f22377c = sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs();
        mf1 logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.c(sentryLevel, "ActivityBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f22377c));
        if (this.f22377c) {
            this.f22375a.registerActivityLifecycleCallbacks(this);
            sentryOptions.getLogger().c(sentryLevel, "ActivityBreadcrumbIntegration installed.", new Object[0]);
            hm1.a("ActivityBreadcrumbs");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        b(activity, "created");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityDestroyed(Activity activity) {
        b(activity, "destroyed");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityPaused(Activity activity) {
        b(activity, "paused");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        b(activity, "resumed");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        b(activity, "saveInstanceState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        b(activity, "started");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        b(activity, "stopped");
    }
}
