package okio;

import com.bykv.vk.component.ttvideo.player.C;
import com.taobao.accs.common.Constants;
import defpackage.c31;
import defpackage.ce0;
import defpackage.cl1;
import defpackage.k34;
import defpackage.pn1;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static final C0710b Companion = new C0710b(null);
    public static final b NONE = new a();
    private long deadlineNanoTime;
    private boolean hasDeadline;
    private long timeoutNanos;

    public static final class a extends b {
        a() {
        }

        @Override // okio.b
        public b deadlineNanoTime(long j) {
            return this;
        }

        @Override // okio.b
        public void throwIfReached() {
        }

        @Override // okio.b
        public b timeout(long j, TimeUnit timeUnit) {
            pn1.f(timeUnit, "unit");
            return this;
        }
    }

    /* JADX INFO: renamed from: okio.b$b, reason: collision with other inner class name */
    public static final class C0710b {
        private C0710b() {
        }

        public /* synthetic */ C0710b(ce0 ce0Var) {
            this();
        }

        public final long a(long j, long j2) {
            return (j != 0 && (j2 == 0 || j < j2)) ? j : j2;
        }
    }

    public b clearDeadline() {
        this.hasDeadline = false;
        return this;
    }

    public b clearTimeout() {
        this.timeoutNanos = 0L;
        return this;
    }

    public final b deadline(long j, TimeUnit timeUnit) {
        pn1.f(timeUnit, "unit");
        if (j > 0) {
            return deadlineNanoTime(System.nanoTime() + timeUnit.toNanos(j));
        }
        throw new IllegalArgumentException(("duration <= 0: " + j).toString());
    }

    public long deadlineNanoTime() {
        if (this.hasDeadline) {
            return this.deadlineNanoTime;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public boolean hasDeadline() {
        return this.hasDeadline;
    }

    public final void intersectWith(b bVar, c31<k34> c31Var) {
        pn1.f(bVar, "other");
        pn1.f(c31Var, "block");
        long jTimeoutNanos = timeoutNanos();
        long jA = Companion.a(bVar.timeoutNanos(), timeoutNanos());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        timeout(jA, timeUnit);
        if (!hasDeadline()) {
            if (bVar.hasDeadline()) {
                deadlineNanoTime(bVar.deadlineNanoTime());
            }
            try {
                c31Var.invoke();
                cl1.b(1);
                timeout(jTimeoutNanos, timeUnit);
                if (bVar.hasDeadline()) {
                    clearDeadline();
                }
                cl1.a(1);
                return;
            } catch (Throwable th) {
                cl1.b(1);
                timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
                if (bVar.hasDeadline()) {
                    clearDeadline();
                }
                cl1.a(1);
                throw th;
            }
        }
        long jDeadlineNanoTime = deadlineNanoTime();
        if (bVar.hasDeadline()) {
            deadlineNanoTime(Math.min(deadlineNanoTime(), bVar.deadlineNanoTime()));
        }
        try {
            c31Var.invoke();
            cl1.b(1);
            timeout(jTimeoutNanos, timeUnit);
            if (bVar.hasDeadline()) {
                deadlineNanoTime(jDeadlineNanoTime);
            }
            cl1.a(1);
        } catch (Throwable th2) {
            cl1.b(1);
            timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            if (bVar.hasDeadline()) {
                deadlineNanoTime(jDeadlineNanoTime);
            }
            cl1.a(1);
            throw th2;
        }
    }

    public void throwIfReached() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public b timeout(long j, TimeUnit timeUnit) {
        pn1.f(timeUnit, "unit");
        if (j >= 0) {
            this.timeoutNanos = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j).toString());
    }

    public long timeoutNanos() {
        return this.timeoutNanos;
    }

    public final void waitUntilNotified(Object obj) throws InterruptedIOException {
        pn1.f(obj, Constants.KEY_MONIROT);
        try {
            boolean zHasDeadline = hasDeadline();
            long jTimeoutNanos = timeoutNanos();
            long jNanoTime = 0;
            if (!zHasDeadline && jTimeoutNanos == 0) {
                obj.wait();
                return;
            }
            long jNanoTime2 = System.nanoTime();
            if (zHasDeadline && jTimeoutNanos != 0) {
                jTimeoutNanos = Math.min(jTimeoutNanos, deadlineNanoTime() - jNanoTime2);
            } else if (zHasDeadline) {
                jTimeoutNanos = deadlineNanoTime() - jNanoTime2;
            }
            if (jTimeoutNanos > 0) {
                long j = jTimeoutNanos / C.MICROS_PER_SECOND;
                Long.signum(j);
                obj.wait(j, (int) (jTimeoutNanos - (C.MICROS_PER_SECOND * j)));
                jNanoTime = System.nanoTime() - jNanoTime2;
            }
            if (jNanoTime >= jTimeoutNanos) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    public b deadlineNanoTime(long j) {
        this.hasDeadline = true;
        this.deadlineNanoTime = j;
        return this;
    }
}
