package defpackage;

import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.b;
import kotlinx.coroutines.c;

/* JADX INFO: loaded from: classes5.dex */
public abstract class sp0 extends rp0 {
    protected abstract Thread t0();

    protected void v0(long j, c.AbstractRunnableC0700c abstractRunnableC0700c) {
        b.f.N0(j, abstractRunnableC0700c);
    }

    protected final void y0() {
        Thread threadT0 = t0();
        if (Thread.currentThread() != threadT0) {
            q0.a();
            LockSupport.unpark(threadT0);
        }
    }
}
