package defpackage;

import androidx.core.location.LocationRequestCompat;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
final class lp<T> extends s<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Thread f23972c;
    private final rp0 d;

    public lp(CoroutineContext coroutineContext, Thread thread, rp0 rp0Var) {
        super(coroutineContext, true, true);
        this.f23972c = thread;
        this.d = rp0Var;
    }

    @Override // defpackage.iq1
    protected void C(Object obj) {
        if (pn1.a(Thread.currentThread(), this.f23972c)) {
            return;
        }
        Thread thread = this.f23972c;
        q0.a();
        LockSupport.unpark(thread);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T J0() throws Throwable {
        q0.a();
        try {
            rp0 rp0Var = this.d;
            if (rp0Var != null) {
                rp0.V(rp0Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    rp0 rp0Var2 = this.d;
                    long jL0 = rp0Var2 != null ? rp0Var2.l0() : LocationRequestCompat.PASSIVE_INTERVAL;
                    if (isCompleted()) {
                        q0.a();
                        T t = (T) jq1.h(a0());
                        m00Var = t instanceof m00 ? (m00) t : null;
                        if (m00Var == null) {
                            return t;
                        }
                        throw m00Var.f24064a;
                    }
                    q0.a();
                    LockSupport.parkNanos(this, jL0);
                } finally {
                    rp0 rp0Var3 = this.d;
                    if (rp0Var3 != null) {
                        rp0.M(rp0Var3, false, 1, null);
                    }
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            G(interruptedException);
            throw interruptedException;
        } catch (Throwable th) {
            q0.a();
            throw th;
        }
    }

    @Override // defpackage.iq1
    protected boolean e0() {
        return true;
    }
}
