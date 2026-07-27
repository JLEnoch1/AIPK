package xyz.adscope.common.network.download;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import xyz.adscope.common.network.Canceller;
import xyz.adscope.common.network.download.Download;

/* JADX INFO: loaded from: classes6.dex */
public class Work<T extends Download> extends FutureTask<String> implements Canceller {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BasicWorker<T> f28152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Callback f28153b;

    Work(BasicWorker<T> basicWorker, Callback callback) {
        super(basicWorker);
        this.f28152a = basicWorker;
        this.f28153b = callback;
    }

    @Override // xyz.adscope.common.network.Canceller
    public void cancel() {
        cancel(true);
        this.f28152a.cancel();
    }

    @Override // java.util.concurrent.FutureTask
    protected void done() {
        try {
            this.f28153b.onFinish(get());
        } catch (CancellationException unused) {
            this.f28153b.onCancel();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (isCancelled()) {
                this.f28153b.onCancel();
            } else if (cause == null || !(cause instanceof Exception)) {
                this.f28153b.onException(new Exception(cause));
            } else {
                this.f28153b.onException((Exception) cause);
            }
        } catch (Exception e2) {
            if (isCancelled()) {
                this.f28153b.onCancel();
            } else {
                this.f28153b.onException(e2);
            }
        }
        this.f28153b.onEnd();
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        this.f28153b.onStart();
        super.run();
    }
}
