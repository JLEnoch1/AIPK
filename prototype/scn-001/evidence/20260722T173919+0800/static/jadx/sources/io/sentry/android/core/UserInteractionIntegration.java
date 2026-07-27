package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import defpackage.gm1;
import defpackage.hm1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.mf2;
import defpackage.pv1;
import defpackage.tl2;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.gestures.SentryGestureListener;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class UserInteractionIntegration implements gm1, Closeable, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Application f22436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lf1 f22437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SentryAndroidOptions f22438c;
    private final boolean d;

    public UserInteractionIntegration(Application application, pv1 pv1Var) {
        this.f22436a = (Application) tl2.c(application, "Application is required");
        this.d = pv1Var.b("androidx.core.view.GestureDetectorCompat", this.f22438c);
    }

    private void b(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f22438c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().c(SentryLevel.INFO, "Window was null in startTracking", new Object[0]);
                return;
            }
            return;
        }
        if (this.f22437b == null || this.f22438c == null) {
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback == null) {
            callback = new mf2();
        }
        if (callback instanceof io.sentry.android.core.internal.gestures.a) {
            return;
        }
        window.setCallback(new io.sentry.android.core.internal.gestures.a(callback, activity, new SentryGestureListener(activity, this.f22437b, this.f22438c), this.f22438c));
    }

    private void d(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f22438c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().c(SentryLevel.INFO, "Window was null in stopTracking", new Object[0]);
                return;
            }
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof io.sentry.android.core.internal.gestures.a) {
            io.sentry.android.core.internal.gestures.a aVar = (io.sentry.android.core.internal.gestures.a) callback;
            aVar.c();
            if (aVar.a() instanceof mf2) {
                window.setCallback(null);
            } else {
                window.setCallback(aVar.a());
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f22436a.unregisterActivityLifecycleCallbacks(this);
        SentryAndroidOptions sentryAndroidOptions = this.f22438c;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().c(SentryLevel.DEBUG, "UserInteractionIntegration removed.", new Object[0]);
        }
    }

    @Override // defpackage.gm1
    public void m(lf1 lf1Var, SentryOptions sentryOptions) {
        this.f22438c = (SentryAndroidOptions) tl2.c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f22437b = (lf1) tl2.c(lf1Var, "Hub is required");
        boolean z = this.f22438c.isEnableUserInteractionBreadcrumbs() || this.f22438c.isEnableUserInteractionTracing();
        mf1 logger = this.f22438c.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.c(sentryLevel, "UserInteractionIntegration enabled: %s", Boolean.valueOf(z));
        if (z) {
            if (!this.d) {
                sentryOptions.getLogger().c(SentryLevel.INFO, "androidx.core is not available, UserInteractionIntegration won't be installed", new Object[0]);
                return;
            }
            this.f22436a.registerActivityLifecycleCallbacks(this);
            this.f22438c.getLogger().c(sentryLevel, "UserInteractionIntegration installed.", new Object[0]);
            hm1.a("UserInteraction");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
