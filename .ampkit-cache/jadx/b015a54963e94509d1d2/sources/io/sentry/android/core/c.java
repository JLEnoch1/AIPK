package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.SystemClock;
import defpackage.af1;
import defpackage.mf1;
import io.sentry.SentryLevel;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
final class c extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f22444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f22445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z f22446c;
    private final af1 d;
    private long e;
    private final long f;
    private final mf1 g;
    private volatile long h;
    private final AtomicBoolean i;
    private final Context j;
    private final Runnable k;

    public interface a {
        void a(ApplicationNotResponding applicationNotResponding);
    }

    c(long j, boolean z, a aVar, mf1 mf1Var, Context context) {
        this(new af1() { // from class: io.sentry.android.core.a
            @Override // defpackage.af1
            public final long a() {
                return SystemClock.uptimeMillis();
            }
        }, j, 500L, z, aVar, mf1Var, new z(), context);
    }

    private boolean c() {
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState;
        ActivityManager activityManager = (ActivityManager) this.j.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        try {
            processesInErrorState = activityManager.getProcessesInErrorState();
        } catch (Throwable th) {
            this.g.b(SentryLevel.ERROR, "Error getting ActivityManager#getProcessesInErrorState.", th);
            processesInErrorState = null;
        }
        if (processesInErrorState == null) {
            return false;
        }
        Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
        while (it.hasNext()) {
            if (it.next().condition == 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(af1 af1Var) {
        this.h = af1Var.a();
        this.i.set(false);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.k.run();
        while (!isInterrupted()) {
            this.f22446c.b(this.k);
            try {
                Thread.sleep(this.e);
                if (this.d.a() - this.h > this.f) {
                    if (!this.f22444a && (Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        this.g.c(SentryLevel.DEBUG, "An ANR was detected but ignored because the debugger is connected.", new Object[0]);
                        this.i.set(true);
                    } else if (c() && this.i.compareAndSet(false, true)) {
                        this.f22445b.a(new ApplicationNotResponding("Application Not Responding for at least " + this.f + " ms.", this.f22446c.a()));
                    }
                }
            } catch (InterruptedException e) {
                try {
                    Thread.currentThread().interrupt();
                    this.g.c(SentryLevel.WARNING, "Interrupted: %s", e.getMessage());
                    return;
                } catch (SecurityException unused) {
                    this.g.c(SentryLevel.WARNING, "Failed to interrupt due to SecurityException: %s", e.getMessage());
                    return;
                }
            }
        }
    }

    c(final af1 af1Var, long j, long j2, boolean z, a aVar, mf1 mf1Var, z zVar, Context context) {
        super("|ANR-WatchDog|");
        this.h = 0L;
        this.i = new AtomicBoolean(false);
        this.d = af1Var;
        this.f = j;
        this.e = j2;
        this.f22444a = z;
        this.f22445b = aVar;
        this.g = mf1Var;
        this.f22446c = zVar;
        this.j = context;
        this.k = new Runnable() { // from class: io.sentry.android.core.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f22441a.e(af1Var);
            }
        };
        if (j < this.e * 2) {
            throw new IllegalArgumentException(String.format("ANRWatchDog: timeoutIntervalMillis has to be at least %d ms", Long.valueOf(this.e * 2)));
        }
    }
}
