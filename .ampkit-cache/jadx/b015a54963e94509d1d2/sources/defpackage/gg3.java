package defpackage;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.Choreographer;
import android.view.FrameMetrics;
import android.view.Window;
import androidx.annotation.RequiresApi;
import io.sentry.SentryLevel;
import io.sentry.android.core.p;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class gg3 implements Application.ActivityLifecycleCallbacks {
    private static final long n = TimeUnit.SECONDS.toNanos(1);
    private static final long o = TimeUnit.MILLISECONDS.toNanos(700);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final iq f21548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Window> f21549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final mf1 f21550c;
    private Handler d;
    private WeakReference<Window> e;
    private final Map<String, b> f;
    private boolean g;
    private final c h;
    private Window.OnFrameMetricsAvailableListener i;
    private Choreographer j;
    private Field k;
    private long l;
    private long m;

    class a implements c {
        a() {
        }

        @Override // gg3.c
        public /* synthetic */ void a(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener, Handler handler) {
            hg3.a(this, window, onFrameMetricsAvailableListener, handler);
        }

        @Override // gg3.c
        public /* synthetic */ void b(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener) {
            hg3.b(this, window, onFrameMetricsAvailableListener);
        }
    }

    @ApiStatus.Internal
    public interface b {
        void e(long j, long j2, long j3, long j4, boolean z, boolean z2, float f);
    }

    @ApiStatus.Internal
    public interface c {
        @RequiresApi(api = 24)
        void a(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener, Handler handler);

        @RequiresApi(api = 24)
        void b(Window window, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener);
    }

    @SuppressLint({"NewApi"})
    public gg3(Context context, mf1 mf1Var, iq iqVar) {
        this(context, mf1Var, iqVar, new a());
    }

    @RequiresApi(api = 24)
    private long d(FrameMetrics frameMetrics) {
        return frameMetrics.getMetric(0) + frameMetrics.getMetric(1) + frameMetrics.getMetric(2) + frameMetrics.getMetric(3) + frameMetrics.getMetric(4) + frameMetrics.getMetric(5);
    }

    @SuppressLint({"NewApi"})
    private long e(FrameMetrics frameMetrics) {
        return this.f21548a.d() >= 26 ? frameMetrics.getMetric(10) : f();
    }

    public static boolean g(long j) {
        return j > o;
    }

    public static boolean h(long j, long j2) {
        return j > j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(mf1 mf1Var, Thread thread, Throwable th) {
        mf1Var.b(SentryLevel.ERROR, "Error during frames measurements.", th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(mf1 mf1Var) {
        try {
            this.j = Choreographer.getInstance();
        } catch (Throwable th) {
            mf1Var.b(SentryLevel.ERROR, "Error retrieving Choreographer instance. Slow and frozen frames will not be reported.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(iq iqVar, Window window, FrameMetrics frameMetrics, int i) {
        long jNanoTime = System.nanoTime();
        float refreshRate = iqVar.d() >= 30 ? window.getContext().getDisplay().getRefreshRate() : window.getWindowManager().getDefaultDisplay().getRefreshRate();
        long j = n;
        long jD = d(frameMetrics);
        long jMax = Math.max(0L, jD - ((long) (j / refreshRate)));
        long jE = e(frameMetrics);
        if (jE < 0) {
            jE = jNanoTime - jD;
        }
        long jMax2 = Math.max(jE, this.m);
        if (jMax2 == this.l) {
            return;
        }
        this.l = jMax2;
        this.m = jMax2 + jD;
        boolean zH = h(jD, (long) (j / (refreshRate - 1.0f)));
        boolean z = zH && g(jD);
        Iterator<b> it = this.f.values().iterator();
        while (it.hasNext()) {
            it.next().e(jMax2, this.m, jD, jMax, zH, z, refreshRate);
            jD = jD;
        }
    }

    private void l(Window window) {
        WeakReference<Window> weakReference = this.e;
        if (weakReference == null || weakReference.get() != window) {
            this.e = new WeakReference<>(window);
            p();
        }
    }

    @SuppressLint({"NewApi"})
    private void o(Window window) {
        if (this.f21549b.contains(window)) {
            if (this.f21548a.d() >= 24) {
                try {
                    this.h.b(window, this.i);
                } catch (Exception e) {
                    this.f21550c.b(SentryLevel.ERROR, "Failed to remove frameMetricsAvailableListener", e);
                }
            }
            this.f21549b.remove(window);
        }
    }

    @SuppressLint({"NewApi"})
    private void p() {
        WeakReference<Window> weakReference = this.e;
        Window window = weakReference != null ? weakReference.get() : null;
        if (window == null || !this.g || this.f21549b.contains(window) || this.f.isEmpty() || this.f21548a.d() < 24 || this.d == null) {
            return;
        }
        this.f21549b.add(window);
        this.h.a(window, this.i, this.d);
    }

    public long f() {
        Field field;
        Choreographer choreographer = this.j;
        if (choreographer == null || (field = this.k) == null) {
            return -1L;
        }
        try {
            Long l = (Long) field.get(choreographer);
            if (l != null) {
                return l.longValue();
            }
            return -1L;
        } catch (IllegalAccessException unused) {
            return -1L;
        }
    }

    public String m(b bVar) {
        if (!this.g) {
            return null;
        }
        String string = UUID.randomUUID().toString();
        this.f.put(string, bVar);
        p();
        return string;
    }

    public void n(String str) {
        if (this.g) {
            if (str != null) {
                this.f.remove(str);
            }
            WeakReference<Window> weakReference = this.e;
            Window window = weakReference != null ? weakReference.get() : null;
            if (window == null || !this.f.isEmpty()) {
                return;
            }
            o(window);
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
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        l(activity.getWindow());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        o(activity.getWindow());
        WeakReference<Window> weakReference = this.e;
        if (weakReference == null || weakReference.get() != activity.getWindow()) {
            return;
        }
        this.e = null;
    }

    @SuppressLint({"NewApi", "DiscouragedPrivateApi"})
    public gg3(Context context, final mf1 mf1Var, final iq iqVar, c cVar) {
        this.f21549b = new CopyOnWriteArraySet();
        this.f = new ConcurrentHashMap();
        this.g = false;
        this.l = 0L;
        this.m = 0L;
        Context context2 = (Context) tl2.c(p.h(context), "The context is required");
        this.f21550c = (mf1) tl2.c(mf1Var, "Logger is required");
        this.f21548a = (iq) tl2.c(iqVar, "BuildInfoProvider is required");
        this.h = (c) tl2.c(cVar, "WindowFrameMetricsManager is required");
        if ((context2 instanceof Application) && iqVar.d() >= 24) {
            this.g = true;
            HandlerThread handlerThread = new HandlerThread("io.sentry.android.core.internal.util.SentryFrameMetricsCollector");
            handlerThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: dg3
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    gg3.i(mf1Var, thread, th);
                }
            });
            handlerThread.start();
            this.d = new Handler(handlerThread.getLooper());
            ((Application) context2).registerActivityLifecycleCallbacks(this);
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: eg3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20476a.j(mf1Var);
                }
            });
            try {
                Field declaredField = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
                this.k = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                mf1Var.b(SentryLevel.ERROR, "Unable to get the frame timestamp from the choreographer: ", e);
            }
            this.i = new Window.OnFrameMetricsAvailableListener() { // from class: fg3
                @Override // android.view.Window.OnFrameMetricsAvailableListener
                public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                    this.f20796a.k(iqVar, window, frameMetrics, i);
                }
            };
        }
    }
}
