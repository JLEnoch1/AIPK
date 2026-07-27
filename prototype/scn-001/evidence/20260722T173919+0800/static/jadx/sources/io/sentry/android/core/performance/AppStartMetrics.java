package io.sentry.android.core.performance;

import android.app.Activity;
import android.app.Application;
import android.content.ContentProvider;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.f4;
import defpackage.iq;
import defpackage.mg1;
import defpackage.ox0;
import defpackage.oy3;
import defpackage.q4;
import defpackage.qx3;
import defpackage.ze2;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class AppStartMetrics extends f4 {
    private static long n = SystemClock.uptimeMillis();

    @Nullable
    private static volatile AppStartMetrics o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppStartType f22505a = AppStartType.UNKNOWN;

    @Nullable
    private mg1 h = null;

    @Nullable
    private oy3 i = null;
    private boolean j = false;
    private boolean k = true;
    private final AtomicInteger l = new AtomicInteger();
    private final AtomicBoolean m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final qx3 f22507c = new qx3();
    private final qx3 d = new qx3();
    private final qx3 e = new qx3();
    private final Map<ContentProvider, qx3> f = new HashMap();
    private final List<q4> g = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22506b = p.u();

    public enum AppStartType {
        UNKNOWN,
        COLD,
        WARM
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void v() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: je
            @Override // java.lang.Runnable
            public final void run() {
                this.f23040a.s();
            }
        });
    }

    public static AppStartMetrics p() {
        if (o == null) {
            synchronized (AppStartMetrics.class) {
                if (o == null) {
                    o = new AppStartMetrics();
                }
            }
        }
        return o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        if (this.l.get() == 0) {
            this.f22506b = false;
            mg1 mg1Var = this.h;
            if (mg1Var == null || !mg1Var.isRunning()) {
                return;
            }
            this.h.close();
            this.h = null;
        }
    }

    public void A(@Nullable oy3 oy3Var) {
        this.i = oy3Var;
    }

    public boolean B() {
        return this.k && this.f22506b;
    }

    public void e(q4 q4Var) {
        this.g.add(q4Var);
    }

    public List<q4> g() {
        ArrayList arrayList = new ArrayList(this.g);
        Collections.sort(arrayList);
        return arrayList;
    }

    @Nullable
    public mg1 h() {
        return this.h;
    }

    @Nullable
    public oy3 i() {
        return this.i;
    }

    public qx3 j() {
        return this.f22507c;
    }

    public qx3 k(SentryAndroidOptions sentryAndroidOptions) {
        if (this.f22505a != AppStartType.UNKNOWN && this.f22506b) {
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                qx3 qx3VarJ = j();
                if (qx3VarJ.n() && qx3VarJ.d() <= TimeUnit.MINUTES.toMillis(1L)) {
                    return qx3VarJ;
                }
            }
            qx3 qx3VarQ = q();
            if (qx3VarQ.n() && qx3VarQ.d() <= TimeUnit.MINUTES.toMillis(1L)) {
                return qx3VarQ;
            }
        }
        return new qx3();
    }

    public AppStartType l() {
        return this.f22505a;
    }

    public qx3 m() {
        return this.e;
    }

    public long n() {
        return n;
    }

    public List<qx3> o() {
        ArrayList arrayList = new ArrayList(this.f.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.l.incrementAndGet() == 1 && !this.m.get()) {
            long jK = jUptimeMillis - this.f22507c.k();
            if (!this.f22506b || jK > TimeUnit.MINUTES.toMillis(1L)) {
                this.f22505a = AppStartType.WARM;
                this.k = true;
                this.f22507c.p();
                this.f22507c.u();
                this.f22507c.s(jUptimeMillis);
                n = jUptimeMillis;
                this.f.clear();
                this.e.p();
            } else {
                this.f22505a = bundle == null ? AppStartType.COLD : AppStartType.WARM;
            }
        }
        this.f22506b = true;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
        if (this.l.decrementAndGet() != 0 || activity.isChangingConfigurations()) {
            return;
        }
        this.f22506b = false;
        this.k = true;
        this.m.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
        if (this.m.get()) {
            return;
        }
        if (activity.getWindow() != null) {
            ox0.f(activity, new Runnable() { // from class: ge
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21535a.t();
                }
            }, new iq(ze2.e()));
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: he
                @Override // java.lang.Runnable
                public final void run() {
                    this.f21835a.u();
                }
            });
        }
    }

    public qx3 q() {
        return this.d;
    }

    public boolean r() {
        return this.f22506b;
    }

    public void w() {
        this.k = false;
        this.f.clear();
        this.g.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public synchronized void u() {
        if (!this.m.getAndSet(true)) {
            AppStartMetrics appStartMetricsP = p();
            appStartMetricsP.q().v();
            appStartMetricsP.j().v();
        }
    }

    public void y(Application application) {
        if (this.j) {
            return;
        }
        boolean z = true;
        this.j = true;
        if (!this.f22506b && !p.u()) {
            z = false;
        }
        this.f22506b = z;
        application.registerActivityLifecycleCallbacks(o);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: ie
            @Override // java.lang.Runnable
            public final void run() {
                this.f22196a.v();
            }
        });
    }

    public void z(@Nullable mg1 mg1Var) {
        this.h = mg1Var;
    }
}
