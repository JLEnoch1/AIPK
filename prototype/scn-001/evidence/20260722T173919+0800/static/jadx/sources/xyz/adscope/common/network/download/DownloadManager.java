package xyz.adscope.common.network.download;

import java.util.concurrent.Executor;
import xyz.adscope.common.network.CancelerManager;
import xyz.adscope.common.network.Canceller;
import xyz.adscope.common.network.Kalle;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static DownloadManager f28138c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28139a = Kalle.getConfig().getWorkExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CancelerManager f28140b = new CancelerManager();

    private static class AsyncCallback implements Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Callback f28143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f28144b = Kalle.getConfig().getMainExecutor();

        AsyncCallback(Callback callback) {
            this.f28143a = callback;
        }

        @Override // xyz.adscope.common.network.download.Callback
        public void onCancel() {
            if (this.f28143a == null) {
                return;
            }
            this.f28144b.execute(new Runnable() { // from class: xyz.adscope.common.network.download.DownloadManager.AsyncCallback.4
                @Override // java.lang.Runnable
                public void run() {
                    AsyncCallback.this.f28143a.onCancel();
                }
            });
        }

        @Override // xyz.adscope.common.network.download.Callback
        public void onEnd() {
            if (this.f28143a == null) {
                return;
            }
            this.f28144b.execute(new Runnable() { // from class: xyz.adscope.common.network.download.DownloadManager.AsyncCallback.5
                @Override // java.lang.Runnable
                public void run() {
                    AsyncCallback.this.f28143a.onEnd();
                }
            });
        }

        @Override // xyz.adscope.common.network.download.Callback
        public void onException(final Exception exc) {
            if (this.f28143a == null) {
                return;
            }
            this.f28144b.execute(new Runnable() { // from class: xyz.adscope.common.network.download.DownloadManager.AsyncCallback.3
                @Override // java.lang.Runnable
                public void run() {
                    AsyncCallback.this.f28143a.onException(exc);
                }
            });
        }

        @Override // xyz.adscope.common.network.download.Callback
        public void onFinish(final String str) {
            if (this.f28143a == null) {
                return;
            }
            this.f28144b.execute(new Runnable() { // from class: xyz.adscope.common.network.download.DownloadManager.AsyncCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    AsyncCallback.this.f28143a.onFinish(str);
                }
            });
        }

        @Override // xyz.adscope.common.network.download.Callback
        public void onStart() {
            if (this.f28143a == null) {
                return;
            }
            this.f28144b.execute(new Runnable() { // from class: xyz.adscope.common.network.download.DownloadManager.AsyncCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    AsyncCallback.this.f28143a.onStart();
                }
            });
        }
    }

    private DownloadManager() {
    }

    public static DownloadManager getInstance() {
        if (f28138c == null) {
            synchronized (DownloadManager.class) {
                if (f28138c == null) {
                    f28138c = new DownloadManager();
                }
            }
        }
        return f28138c;
    }

    public void cancel(Object obj) {
        this.f28140b.cancel(obj);
    }

    public Canceller perform(final UrlDownload urlDownload, Callback callback) {
        Work work = new Work(new UrlWorker(urlDownload), new AsyncCallback(callback) { // from class: xyz.adscope.common.network.download.DownloadManager.1
            @Override // xyz.adscope.common.network.download.DownloadManager.AsyncCallback, xyz.adscope.common.network.download.Callback
            public void onEnd() {
                super.onEnd();
                DownloadManager.this.f28140b.removeCancel(urlDownload);
            }
        });
        this.f28140b.addCancel(urlDownload, work);
        this.f28139a.execute(work);
        return work;
    }

    public String perform(UrlDownload urlDownload) {
        return new UrlWorker(urlDownload).call();
    }

    public Canceller perform(final BodyDownload bodyDownload, Callback callback) {
        Work work = new Work(new BodyWorker(bodyDownload), new AsyncCallback(callback) { // from class: xyz.adscope.common.network.download.DownloadManager.2
            @Override // xyz.adscope.common.network.download.DownloadManager.AsyncCallback, xyz.adscope.common.network.download.Callback
            public void onEnd() {
                super.onEnd();
                DownloadManager.this.f28140b.removeCancel(bodyDownload);
            }
        });
        this.f28140b.addCancel(bodyDownload, work);
        this.f28139a.execute(work);
        return work;
    }

    public String perform(BodyDownload bodyDownload) {
        return new BodyWorker(bodyDownload).call();
    }
}
