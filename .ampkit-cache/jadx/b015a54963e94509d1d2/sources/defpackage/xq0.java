package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.b;

/* JADX INFO: loaded from: classes5.dex */
public final class xq0 extends ExecutorCoroutineDispatcher implements lh0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f27838b;

    public xq0(Executor executor) {
        this.f27838b = executor;
        z10.a(M());
    }

    private final void J(CoroutineContext coroutineContext, RejectedExecutionException rejectedExecutionException) {
        eq1.c(coroutineContext, oq0.a("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture<?> P(ScheduledExecutorService scheduledExecutorService, Runnable runnable, CoroutineContext coroutineContext, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            J(coroutineContext, e);
            return null;
        }
    }

    public Executor M() {
        return this.f27838b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorM = M();
        ExecutorService executorService = executorM instanceof ExecutorService ? (ExecutorService) executorM : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        try {
            Executor executorM = M();
            q0.a();
            executorM.execute(runnable);
        } catch (RejectedExecutionException e) {
            q0.a();
            J(coroutineContext, e);
            jj0.b().dispatch(coroutineContext, runnable);
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof xq0) && ((xq0) obj).M() == M();
    }

    @Override // defpackage.lh0
    public void h(long j, lu<? super k34> luVar) {
        Executor executorM = M();
        ScheduledExecutorService scheduledExecutorService = executorM instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorM : null;
        ScheduledFuture<?> scheduledFutureP = scheduledExecutorService != null ? P(scheduledExecutorService, new t83(this, luVar), luVar.getContext(), j) : null;
        if (scheduledFutureP != null) {
            eq1.e(luVar, scheduledFutureP);
        } else {
            b.f.h(j, luVar);
        }
    }

    public int hashCode() {
        return System.identityHashCode(M());
    }

    @Override // defpackage.lh0
    public zj0 m(long j, Runnable runnable, CoroutineContext coroutineContext) {
        Executor executorM = M();
        ScheduledExecutorService scheduledExecutorService = executorM instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorM : null;
        ScheduledFuture<?> scheduledFutureP = scheduledExecutorService != null ? P(scheduledExecutorService, runnable, coroutineContext, j) : null;
        return scheduledFutureP != null ? new yj0(scheduledFutureP) : b.f.m(j, runnable, coroutineContext);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public String toString() {
        return M().toString();
    }
}
