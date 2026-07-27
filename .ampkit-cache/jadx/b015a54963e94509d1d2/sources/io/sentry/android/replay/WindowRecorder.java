package io.sentry.android.replay;

import android.annotation.TargetApi;
import android.view.View;
import defpackage.c31;
import defpackage.ce0;
import defpackage.e31;
import defpackage.gd3;
import defpackage.gr0;
import defpackage.k34;
import defpackage.pn1;
import defpackage.q43;
import defpackage.ut1;
import defpackage.w02;
import defpackage.ym2;
import io.sentry.SentryOptions;
import io.sentry.android.replay.WindowRecorder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.t;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(26)
public final class WindowRecorder implements q43, ym2 {
    public static final a k = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gd3 f22553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w02 f22554c;
    private final ScheduledExecutorService d;
    private final AtomicBoolean e;
    private final ArrayList<WeakReference<View>> f;
    private final Object g;
    private ScreenshotRecorder h;
    private ScheduledFuture<?> i;
    private final ut1 j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f22555a;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            pn1.f(runnable, "r");
            StringBuilder sb = new StringBuilder();
            sb.append("SentryWindowRecorder-");
            int i = this.f22555a;
            this.f22555a = i + 1;
            sb.append(i);
            Thread thread = new Thread(runnable, sb.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    public WindowRecorder(SentryOptions sentryOptions, gd3 gd3Var, w02 w02Var, ScheduledExecutorService scheduledExecutorService) {
        pn1.f(sentryOptions, "options");
        pn1.f(w02Var, "mainLooperHandler");
        pn1.f(scheduledExecutorService, "replayExecutor");
        this.f22552a = sentryOptions;
        this.f22553b = gd3Var;
        this.f22554c = w02Var;
        this.d = scheduledExecutorService;
        this.e = new AtomicBoolean(false);
        this.f = new ArrayList<>();
        this.g = new Object();
        this.j = kotlin.b.a(new c31<ScheduledExecutorService>() { // from class: io.sentry.android.replay.WindowRecorder$capturer$2
            @Override // defpackage.c31
            public final ScheduledExecutorService invoke() {
                return Executors.newSingleThreadScheduledExecutor(new WindowRecorder.b());
            }
        });
    }

    private final ScheduledExecutorService h() {
        return (ScheduledExecutorService) this.j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(WindowRecorder windowRecorder) {
        pn1.f(windowRecorder, "this$0");
        ScreenshotRecorder screenshotRecorder = windowRecorder.h;
        if (screenshotRecorder != null) {
            screenshotRecorder.i();
        }
    }

    @Override // defpackage.ym2
    public void b(final View view, boolean z) {
        pn1.f(view, "root");
        synchronized (this.g) {
            if (z) {
                this.f.add(new WeakReference<>(view));
                ScreenshotRecorder screenshotRecorder = this.h;
                if (screenshotRecorder != null) {
                    screenshotRecorder.h(view);
                    k34 k34Var = k34.f23233a;
                }
            } else {
                ScreenshotRecorder screenshotRecorder2 = this.h;
                if (screenshotRecorder2 != null) {
                    screenshotRecorder2.v(view);
                }
                t.B(this.f, new e31<WeakReference<View>, Boolean>() { // from class: io.sentry.android.replay.WindowRecorder$onRootViewsChanged$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // defpackage.e31
                    public final Boolean invoke(WeakReference<View> weakReference) {
                        pn1.f(weakReference, "it");
                        return Boolean.valueOf(pn1.a(weakReference.get(), view));
                    }
                });
                WeakReference weakReference = (WeakReference) CollectionsKt___CollectionsKt.X(this.f);
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 == null || pn1.a(view, view2)) {
                    k34 k34Var2 = k34.f23233a;
                } else {
                    ScreenshotRecorder screenshotRecorder3 = this.h;
                    if (screenshotRecorder3 != null) {
                        screenshotRecorder3.h(view2);
                        k34 k34Var3 = k34.f23233a;
                    }
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        stop();
        ScheduledExecutorService scheduledExecutorServiceH = h();
        pn1.e(scheduledExecutorServiceH, "capturer");
        gr0.d(scheduledExecutorServiceH, this.f22552a);
    }

    @Override // defpackage.q43
    public void pause() {
        ScreenshotRecorder screenshotRecorder = this.h;
        if (screenshotRecorder != null) {
            screenshotRecorder.t();
        }
    }

    @Override // defpackage.q43
    public void resume() {
        ScreenshotRecorder screenshotRecorder = this.h;
        if (screenshotRecorder != null) {
            screenshotRecorder.u();
        }
    }

    @Override // defpackage.q43
    public void start(io.sentry.android.replay.a aVar) {
        pn1.f(aVar, "recorderConfig");
        if (this.e.getAndSet(true)) {
            return;
        }
        this.h = new ScreenshotRecorder(aVar, this.f22552a, this.f22554c, this.d, this.f22553b);
        ScheduledExecutorService scheduledExecutorServiceH = h();
        pn1.e(scheduledExecutorServiceH, "capturer");
        this.i = gr0.e(scheduledExecutorServiceH, this.f22552a, "WindowRecorder.capture", 100L, 1000 / ((long) aVar.b()), TimeUnit.MILLISECONDS, new Runnable() { // from class: jg4
            @Override // java.lang.Runnable
            public final void run() {
                WindowRecorder.m(this.f23078a);
            }
        });
    }

    @Override // defpackage.q43
    public void stop() {
        synchronized (this.g) {
            Iterator<T> it = this.f.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                ScreenshotRecorder screenshotRecorder = this.h;
                if (screenshotRecorder != null) {
                    screenshotRecorder.v((View) weakReference.get());
                }
            }
            this.f.clear();
            k34 k34Var = k34.f23233a;
        }
        ScreenshotRecorder screenshotRecorder2 = this.h;
        if (screenshotRecorder2 != null) {
            screenshotRecorder2.m();
        }
        this.h = null;
        ScheduledFuture<?> scheduledFuture = this.i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.i = null;
        this.e.set(false);
    }
}
