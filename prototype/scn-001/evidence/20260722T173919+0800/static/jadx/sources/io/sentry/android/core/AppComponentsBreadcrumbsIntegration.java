package io.sentry.android.core;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import androidx.core.app.NotificationCompat;
import com.baidu.platform.comapi.map.MapBundleKey;
import defpackage.di0;
import defpackage.gm1;
import defpackage.hm1;
import defpackage.jd1;
import defpackage.lf1;
import defpackage.mf1;
import defpackage.tl2;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.protocol.Device;
import java.io.Closeable;
import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class AppComponentsBreadcrumbsIntegration implements gm1, Closeable, ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private lf1 f22395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SentryAndroidOptions f22396c;

    public AppComponentsBreadcrumbsIntegration(Context context) {
        this.f22394a = (Context) tl2.c(p.h(context), "Context is required");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(long j) {
        q(j, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(long j, int i) {
        q(j, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void w(long j, Configuration configuration) {
        if (this.f22395b != null) {
            Device.DeviceOrientation deviceOrientationA = di0.a(this.f22394a.getResources().getConfiguration().orientation);
            String lowerCase = deviceOrientationA != null ? deviceOrientationA.name().toLowerCase(Locale.ROOT) : "undefined";
            io.sentry.c cVar = new io.sentry.c(j);
            cVar.q(NotificationCompat.CATEGORY_NAVIGATION);
            cVar.m("device.orientation");
            cVar.n("position", lowerCase);
            cVar.o(SentryLevel.INFO);
            jd1 jd1Var = new jd1();
            jd1Var.k("android:configuration", configuration);
            this.f22395b.t(cVar, jd1Var);
        }
    }

    private void q(long j, Integer num) {
        if (this.f22395b != null) {
            io.sentry.c cVar = new io.sentry.c(j);
            if (num != null) {
                if (num.intValue() < 40) {
                    return;
                } else {
                    cVar.n(MapBundleKey.MapObjKey.OBJ_LEVEL, num);
                }
            }
            cVar.q("system");
            cVar.m("device.event");
            cVar.p("Low memory");
            cVar.n(com.umeng.ccg.a.z, "LOW_MEMORY");
            cVar.o(SentryLevel.WARNING);
            this.f22395b.r(cVar);
        }
    }

    private void r(Runnable runnable) {
        SentryAndroidOptions sentryAndroidOptions = this.f22396c;
        if (sentryAndroidOptions != null) {
            try {
                sentryAndroidOptions.getExecutorService().submit(runnable);
            } catch (Throwable th) {
                this.f22396c.getLogger().a(SentryLevel.ERROR, th, "Failed to submit app components breadcrumb task", new Object[0]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.f22394a.unregisterComponentCallbacks(this);
        } catch (Throwable th) {
            SentryAndroidOptions sentryAndroidOptions = this.f22396c;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().a(SentryLevel.DEBUG, th, "It was not possible to unregisterComponentCallbacks", new Object[0]);
            }
        }
        SentryAndroidOptions sentryAndroidOptions2 = this.f22396c;
        if (sentryAndroidOptions2 != null) {
            sentryAndroidOptions2.getLogger().c(SentryLevel.DEBUG, "AppComponentsBreadcrumbsIntegration removed.", new Object[0]);
        }
    }

    @Override // defpackage.gm1
    public void m(lf1 lf1Var, SentryOptions sentryOptions) {
        this.f22395b = (lf1) tl2.c(lf1Var, "Hub is required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) tl2.c(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.f22396c = sentryAndroidOptions;
        mf1 logger = sentryAndroidOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.c(sentryLevel, "AppComponentsBreadcrumbsIntegration enabled: %s", Boolean.valueOf(this.f22396c.isEnableAppComponentBreadcrumbs()));
        if (this.f22396c.isEnableAppComponentBreadcrumbs()) {
            try {
                this.f22394a.registerComponentCallbacks(this);
                sentryOptions.getLogger().c(sentryLevel, "AppComponentsBreadcrumbsIntegration installed.", new Object[0]);
                hm1.a("AppComponentsBreadcrumbs");
            } catch (Throwable th) {
                this.f22396c.setEnableAppComponentBreadcrumbs(false);
                sentryOptions.getLogger().a(SentryLevel.INFO, th, "ComponentCallbacks2 is not available.", new Object[0]);
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(final Configuration configuration) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        r(new Runnable() { // from class: xd
            @Override // java.lang.Runnable
            public final void run() {
                this.f27726a.w(jCurrentTimeMillis, configuration);
            }
        });
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        r(new Runnable() { // from class: vd
            @Override // java.lang.Runnable
            public final void run() {
                this.f27063a.A(jCurrentTimeMillis);
            }
        });
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(final int i) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        r(new Runnable() { // from class: wd
            @Override // java.lang.Runnable
            public final void run() {
                this.f27381a.D(jCurrentTimeMillis, i);
            }
        });
    }
}
