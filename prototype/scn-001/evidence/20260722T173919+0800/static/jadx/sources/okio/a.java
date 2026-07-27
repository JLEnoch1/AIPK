package okio;

import com.bykv.vk.component.ttvideo.player.C;
import defpackage.c31;
import defpackage.ce0;
import defpackage.cl1;
import defpackage.im3;
import defpackage.in3;
import defpackage.k34;
import defpackage.pn1;
import defpackage.xd3;
import defpackage.xp;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class a extends okio.b {
    public static final C0709a Companion = new C0709a(null);
    private static final long IDLE_TIMEOUT_MILLIS;
    private static final long IDLE_TIMEOUT_NANOS;
    private static final int TIMEOUT_WRITE_SIZE = 65536;
    private static a head;
    private boolean inQueue;
    private a next;
    private long timeoutAt;

    /* JADX INFO: renamed from: okio.a$a, reason: collision with other inner class name */
    public static final class C0709a {
        private C0709a() {
        }

        public /* synthetic */ C0709a(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(a aVar) {
            synchronized (a.class) {
                for (a aVar2 = a.head; aVar2 != null; aVar2 = aVar2.next) {
                    if (aVar2.next == aVar) {
                        aVar2.next = aVar.next;
                        aVar.next = null;
                        return false;
                    }
                }
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(a aVar, long j, boolean z) {
            synchronized (a.class) {
                if (a.head == null) {
                    a.head = new a();
                    new b().start();
                }
                long jNanoTime = System.nanoTime();
                if (j != 0 && z) {
                    aVar.timeoutAt = Math.min(j, aVar.deadlineNanoTime() - jNanoTime) + jNanoTime;
                } else if (j != 0) {
                    aVar.timeoutAt = j + jNanoTime;
                } else {
                    if (!z) {
                        throw new AssertionError();
                    }
                    aVar.timeoutAt = aVar.deadlineNanoTime();
                }
                long jRemainingNanos = aVar.remainingNanos(jNanoTime);
                a aVar2 = a.head;
                pn1.c(aVar2);
                while (aVar2.next != null) {
                    a aVar3 = aVar2.next;
                    pn1.c(aVar3);
                    if (jRemainingNanos < aVar3.remainingNanos(jNanoTime)) {
                        break;
                    }
                    aVar2 = aVar2.next;
                    pn1.c(aVar2);
                }
                aVar.next = aVar2.next;
                aVar2.next = aVar;
                if (aVar2 == a.head) {
                    a.class.notify();
                }
                k34 k34Var = k34.f23233a;
            }
        }

        public final a c() throws InterruptedException {
            a aVar = a.head;
            pn1.c(aVar);
            a aVar2 = aVar.next;
            if (aVar2 == null) {
                long jNanoTime = System.nanoTime();
                a.class.wait(a.IDLE_TIMEOUT_MILLIS);
                a aVar3 = a.head;
                pn1.c(aVar3);
                if (aVar3.next != null || System.nanoTime() - jNanoTime < a.IDLE_TIMEOUT_NANOS) {
                    return null;
                }
                return a.head;
            }
            long jRemainingNanos = aVar2.remainingNanos(System.nanoTime());
            if (jRemainingNanos > 0) {
                long j = jRemainingNanos / C.MICROS_PER_SECOND;
                a.class.wait(j, (int) (jRemainingNanos - (C.MICROS_PER_SECOND * j)));
                return null;
            }
            a aVar4 = a.head;
            pn1.c(aVar4);
            aVar4.next = aVar2.next;
            aVar2.next = null;
            return aVar2;
        }
    }

    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            a aVarC;
            while (true) {
                try {
                    synchronized (a.class) {
                        aVarC = a.Companion.c();
                        if (aVarC == a.head) {
                            a.head = null;
                            return;
                        }
                        k34 k34Var = k34.f23233a;
                    }
                    if (aVarC != null) {
                        aVarC.timedOut();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public static final class c implements im3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ im3 f24864b;

        c(im3 im3Var) {
            this.f24864b = im3Var;
        }

        @Override // defpackage.im3, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a aVar = a.this;
            aVar.enter();
            try {
                this.f24864b.close();
                k34 k34Var = k34.f23233a;
                if (aVar.exit()) {
                    throw aVar.access$newTimeoutException(null);
                }
            } catch (IOException e) {
                if (!aVar.exit()) {
                    throw e;
                }
                throw aVar.access$newTimeoutException(e);
            } finally {
                aVar.exit();
            }
        }

        @Override // defpackage.im3, java.io.Flushable
        public void flush() throws IOException {
            a aVar = a.this;
            aVar.enter();
            try {
                this.f24864b.flush();
                k34 k34Var = k34.f23233a;
                if (aVar.exit()) {
                    throw aVar.access$newTimeoutException(null);
                }
            } catch (IOException e) {
                if (!aVar.exit()) {
                    throw e;
                }
                throw aVar.access$newTimeoutException(e);
            } finally {
                aVar.exit();
            }
        }

        @Override // defpackage.im3
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a timeout() {
            return a.this;
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f24864b + ')';
        }

        @Override // defpackage.im3
        public void write(xp xpVar, long j) throws IOException {
            pn1.f(xpVar, "source");
            defpackage.d.b(xpVar.size(), 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                xd3 xd3Var = xpVar.f27826a;
                pn1.c(xd3Var);
                while (true) {
                    if (j2 >= 65536) {
                        break;
                    }
                    j2 += (long) (xd3Var.f27734c - xd3Var.f27733b);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    } else {
                        xd3Var = xd3Var.f;
                        pn1.c(xd3Var);
                    }
                }
                a aVar = a.this;
                aVar.enter();
                try {
                    this.f24864b.write(xpVar, j2);
                    k34 k34Var = k34.f23233a;
                    if (aVar.exit()) {
                        throw aVar.access$newTimeoutException(null);
                    }
                    j -= j2;
                } catch (IOException e) {
                    if (!aVar.exit()) {
                        throw e;
                    }
                    throw aVar.access$newTimeoutException(e);
                } finally {
                    aVar.exit();
                }
            }
        }
    }

    public static final class d implements in3 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ in3 f24866b;

        d(in3 in3Var) {
            this.f24866b = in3Var;
        }

        @Override // defpackage.in3, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            a aVar = a.this;
            aVar.enter();
            try {
                this.f24866b.close();
                k34 k34Var = k34.f23233a;
                if (aVar.exit()) {
                    throw aVar.access$newTimeoutException(null);
                }
            } catch (IOException e) {
                if (!aVar.exit()) {
                    throw e;
                }
                throw aVar.access$newTimeoutException(e);
            } finally {
                aVar.exit();
            }
        }

        @Override // defpackage.in3
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public a timeout() {
            return a.this;
        }

        @Override // defpackage.in3
        public long read(xp xpVar, long j) throws IOException {
            pn1.f(xpVar, "sink");
            a aVar = a.this;
            aVar.enter();
            try {
                long j2 = this.f24866b.read(xpVar, j);
                if (aVar.exit()) {
                    throw aVar.access$newTimeoutException(null);
                }
                return j2;
            } catch (IOException e) {
                if (aVar.exit()) {
                    throw aVar.access$newTimeoutException(e);
                }
                throw e;
            } finally {
                aVar.exit();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f24866b + ')';
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        IDLE_TIMEOUT_MILLIS = millis;
        IDLE_TIMEOUT_NANOS = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long remainingNanos(long j) {
        return this.timeoutAt - j;
    }

    public final IOException access$newTimeoutException(IOException iOException) {
        return newTimeoutException(iOException);
    }

    public final void enter() {
        if (!(!this.inQueue)) {
            throw new IllegalStateException("Unbalanced enter/exit".toString());
        }
        long jTimeoutNanos = timeoutNanos();
        boolean zHasDeadline = hasDeadline();
        if (jTimeoutNanos != 0 || zHasDeadline) {
            this.inQueue = true;
            Companion.e(this, jTimeoutNanos, zHasDeadline);
        }
    }

    public final boolean exit() {
        if (!this.inQueue) {
            return false;
        }
        this.inQueue = false;
        return Companion.d(this);
    }

    protected IOException newTimeoutException(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final im3 sink(im3 im3Var) {
        pn1.f(im3Var, "sink");
        return new c(im3Var);
    }

    public final in3 source(in3 in3Var) {
        pn1.f(in3Var, "source");
        return new d(in3Var);
    }

    protected void timedOut() {
    }

    public final <T> T withTimeout(c31<? extends T> c31Var) throws IOException {
        pn1.f(c31Var, "block");
        enter();
        try {
            try {
                T tInvoke = c31Var.invoke();
                cl1.b(1);
                if (exit()) {
                    throw access$newTimeoutException(null);
                }
                cl1.a(1);
                return tInvoke;
            } catch (IOException e) {
                if (exit()) {
                    throw access$newTimeoutException(e);
                }
                throw e;
            }
        } catch (Throwable th) {
            cl1.b(1);
            exit();
            cl1.a(1);
            throw th;
        }
    }
}
