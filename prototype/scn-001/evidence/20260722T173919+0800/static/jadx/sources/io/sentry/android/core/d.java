package io.sentry.android.core;

import android.app.Activity;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import defpackage.i8;
import defpackage.mg3;
import defpackage.pv1;
import defpackage.y12;
import io.sentry.SentryLevel;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.VisibleForTesting;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FrameMetricsAggregator f22450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SentryAndroidOptions f22451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<mg3, Map<String, y12>> f22452c;
    private final Map<Activity, b> d;
    private final z e;

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f22453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f22454b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f22455c;

        private b(int i, int i2, int i3) {
            this.f22453a = i;
            this.f22454b = i2;
            this.f22455c = i3;
        }
    }

    public d(pv1 pv1Var, SentryAndroidOptions sentryAndroidOptions, z zVar) {
        this.f22450a = null;
        this.f22452c = new ConcurrentHashMap();
        this.d = new WeakHashMap();
        if (pv1Var.a("androidx.core.app.FrameMetricsAggregator", sentryAndroidOptions.getLogger())) {
            this.f22450a = new FrameMetricsAggregator();
        }
        this.f22451b = sentryAndroidOptions;
        this.e = zVar;
    }

    private b f() {
        FrameMetricsAggregator frameMetricsAggregator;
        int i;
        int i2;
        SparseIntArray sparseIntArray;
        if (!h() || (frameMetricsAggregator = this.f22450a) == null) {
            return null;
        }
        SparseIntArray[] metrics = frameMetricsAggregator.getMetrics();
        int i3 = 0;
        if (metrics == null || metrics.length <= 0 || (sparseIntArray = metrics[0]) == null) {
            i = 0;
            i2 = 0;
        } else {
            int i4 = 0;
            i = 0;
            i2 = 0;
            while (i3 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i3);
                int iValueAt = sparseIntArray.valueAt(i3);
                i4 += iValueAt;
                if (iKeyAt > 700) {
                    i2 += iValueAt;
                } else if (iKeyAt > 16) {
                    i += iValueAt;
                }
                i3++;
            }
            i3 = i4;
        }
        return new b(i3, i, i2);
    }

    private b g(Activity activity) {
        b bVarF;
        b bVarRemove = this.d.remove(activity);
        if (bVarRemove == null || (bVarF = f()) == null) {
            return null;
        }
        return new b(bVarF.f22453a - bVarRemove.f22453a, bVarF.f22454b - bVarRemove.f22454b, bVarF.f22455c - bVarRemove.f22455c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(Activity activity) {
        this.f22450a.add(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(Runnable runnable, String str) {
        try {
            runnable.run();
        } catch (Throwable unused) {
            if (str != null) {
                this.f22451b.getLogger().c(SentryLevel.WARNING, "Failed to execute " + str, new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(Activity activity) {
        this.f22450a.remove(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.f22450a.stop();
    }

    private void m(final Runnable runnable, final String str) {
        try {
            if (i8.b().a()) {
                runnable.run();
            } else {
                this.e.b(new Runnable() { // from class: y3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f28276a.j(runnable, str);
                    }
                });
            }
        } catch (Throwable unused) {
            if (str != null) {
                this.f22451b.getLogger().c(SentryLevel.WARNING, "Failed to execute " + str, new Object[0]);
            }
        }
    }

    private void o(Activity activity) {
        b bVarF = f();
        if (bVarF != null) {
            this.d.put(activity, bVarF);
        }
    }

    public synchronized void e(final Activity activity) {
        if (h()) {
            m(new Runnable() { // from class: v3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26981a.i(activity);
                }
            }, "FrameMetricsAggregator.add");
            o(activity);
        }
    }

    @VisibleForTesting
    public boolean h() {
        return (this.f22450a == null || !this.f22451b.isEnableFramesTracking() || this.f22451b.isEnablePerformanceV2()) ? false : true;
    }

    public synchronized void n(final Activity activity, mg3 mg3Var) {
        if (h()) {
            m(new Runnable() { // from class: w3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f27282a.k(activity);
                }
            }, null);
            b bVarG = g(activity);
            if (bVarG != null && (bVarG.f22453a != 0 || bVarG.f22454b != 0 || bVarG.f22455c != 0)) {
                y12 y12Var = new y12(Integer.valueOf(bVarG.f22453a), "none");
                y12 y12Var2 = new y12(Integer.valueOf(bVarG.f22454b), "none");
                y12 y12Var3 = new y12(Integer.valueOf(bVarG.f22455c), "none");
                HashMap map = new HashMap();
                map.put("frames_total", y12Var);
                map.put("frames_slow", y12Var2);
                map.put("frames_frozen", y12Var3);
                this.f22452c.put(mg3Var, map);
            }
        }
    }

    public synchronized void p() {
        if (h()) {
            m(new Runnable() { // from class: x3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f27637a.l();
                }
            }, "FrameMetricsAggregator.stop");
            this.f22450a.reset();
        }
        this.f22452c.clear();
    }

    public synchronized Map<String, y12> q(mg3 mg3Var) {
        if (!h()) {
            return null;
        }
        Map<String, y12> map = this.f22452c.get(mg3Var);
        this.f22452c.remove(mg3Var);
        return map;
    }

    public d(pv1 pv1Var, SentryAndroidOptions sentryAndroidOptions) {
        this(pv1Var, sentryAndroidOptions, new z());
    }
}
