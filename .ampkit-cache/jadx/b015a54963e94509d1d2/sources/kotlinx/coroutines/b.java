package kotlinx.coroutines;

import androidx.core.location.LocationRequestCompat;
import defpackage.q0;
import defpackage.rp0;
import defpackage.rw3;
import defpackage.z33;
import defpackage.zj0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.c;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends c implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final b f;
    private static final long g;

    static {
        Long l;
        b bVar = new b();
        f = bVar;
        rp0.V(bVar, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        g = timeUnit.toNanos(l.longValue());
    }

    private b() {
    }

    private final synchronized void S0() {
        if (V0()) {
            debugStatus = 3;
            M0();
            notifyAll();
        }
    }

    private final synchronized Thread T0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean U0() {
        return debugStatus == 4;
    }

    private final boolean V0() {
        int i = debugStatus;
        return i == 2 || i == 3;
    }

    private final synchronized boolean W0() {
        if (V0()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    private final void X0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.c
    public void I0(Runnable runnable) {
        if (U0()) {
            X0();
        }
        super.I0(runnable);
    }

    @Override // kotlinx.coroutines.c, defpackage.lh0
    public zj0 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        return P0(j, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zK0;
        rw3.f26019a.d(this);
        q0.a();
        try {
            if (!W0()) {
                if (zK0) {
                    return;
                } else {
                    return;
                }
            }
            long j = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jL0 = l0();
                if (jL0 == LocationRequestCompat.PASSIVE_INTERVAL) {
                    q0.a();
                    long jNanoTime = System.nanoTime();
                    if (j == LocationRequestCompat.PASSIVE_INTERVAL) {
                        j = g + jNanoTime;
                    }
                    long j2 = j - jNanoTime;
                    if (j2 <= 0) {
                        _thread = null;
                        S0();
                        q0.a();
                        if (K0()) {
                            return;
                        }
                        t0();
                        return;
                    }
                    jL0 = z33.e(jL0, j2);
                } else {
                    j = Long.MAX_VALUE;
                }
                if (jL0 > 0) {
                    if (V0()) {
                        _thread = null;
                        S0();
                        q0.a();
                        if (K0()) {
                            return;
                        }
                        t0();
                        return;
                    }
                    q0.a();
                    LockSupport.parkNanos(this, jL0);
                }
            }
        } finally {
            _thread = null;
            S0();
            q0.a();
            if (!K0()) {
                t0();
            }
        }
    }

    @Override // kotlinx.coroutines.c, defpackage.rp0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.sp0
    protected Thread t0() {
        Thread thread = _thread;
        return thread == null ? T0() : thread;
    }

    @Override // defpackage.sp0
    protected void v0(long j, c.AbstractRunnableC0700c abstractRunnableC0700c) {
        X0();
    }
}
