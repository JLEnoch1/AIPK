package xyz.adscope.common.network.simple;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import xyz.adscope.common.network.Canceller;
import xyz.adscope.common.network.simple.SimpleRequest;

/* JADX INFO: loaded from: classes6.dex */
final class Work<T extends SimpleRequest, S, F> extends FutureTask<SimpleResponse<S, F>> implements Canceller {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BasicWorker<T, S, F> f28184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Callback<S, F> f28185b;

    Work(BasicWorker<T, S, F> basicWorker, Callback<S, F> callback) {
        super(basicWorker);
        this.f28184a = basicWorker;
        this.f28185b = callback;
    }

    @Override // xyz.adscope.common.network.Canceller
    public void cancel() {
        cancel(true);
        this.f28184a.cancel();
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        try {
            this.f28185b.onResponse(get());
        } catch (CancellationException unused) {
            this.f28185b.onCancel();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (isCancelled()) {
                this.f28185b.onCancel();
            } else if (cause == null || !(cause instanceof Exception)) {
                this.f28185b.onException(new Exception(cause));
            } else {
                this.f28185b.onException((Exception) cause);
            }
        } catch (Exception e2) {
            if (isCancelled()) {
                this.f28185b.onCancel();
            } else {
                this.f28185b.onException(e2);
            }
        }
        this.f28185b.onEnd();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        this.f28185b.onStart();
        super.run();
    }
}
