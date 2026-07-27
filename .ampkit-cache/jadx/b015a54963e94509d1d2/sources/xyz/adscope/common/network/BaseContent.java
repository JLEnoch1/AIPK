package xyz.adscope.common.network;

import java.io.OutputStream;
import java.util.concurrent.Executor;
import xyz.adscope.common.network.Content;
import xyz.adscope.common.network.util.ProgressOutputStream;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseContent<T extends Content> implements Content {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ProgressBar<T> f28043a;

    private static class AsyncProgressBar<T extends Content> implements ProgressBar<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ProgressBar<T> f28044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f28045b = Kalle.getConfig().getMainExecutor();

        public AsyncProgressBar(ProgressBar<T> progressBar) {
            this.f28044a = progressBar;
        }

        @Override // xyz.adscope.common.network.ProgressBar
        public void progress(final T t, final int i) {
            this.f28045b.execute(new Runnable() { // from class: xyz.adscope.common.network.BaseContent.AsyncProgressBar.1
                @Override // java.lang.Runnable
                public void run() {
                    AsyncProgressBar.this.f28044a.progress(t, i);
                }
            });
        }
    }

    protected abstract void a(OutputStream outputStream);

    public void onProgress(ProgressBar<T> progressBar) {
        this.f28043a = new AsyncProgressBar(progressBar);
    }

    @Override // xyz.adscope.common.network.Content
    public final void writeTo(OutputStream outputStream) {
        if (this.f28043a != null) {
            a(new ProgressOutputStream(outputStream, this, this.f28043a));
        } else {
            a(outputStream);
        }
    }
}
