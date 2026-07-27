package xyz.adscope.common.network.simple;

import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import xyz.adscope.common.network.CancelerManager;
import xyz.adscope.common.network.Canceller;
import xyz.adscope.common.network.Kalle;

/* JADX INFO: loaded from: classes6.dex */
public class RequestManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static RequestManager f28164c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f28165a = Kalle.getConfig().getWorkExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CancelerManager f28166b = new CancelerManager();

    private static class AsyncCallback<S, F> extends Callback<S, F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Callback<S, F> f28169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f28170b = Kalle.getConfig().getMainExecutor();

        AsyncCallback(Callback<S, F> callback) {
            this.f28169a = callback;
        }

        @Override // xyz.adscope.common.network.simple.Callback
        public Type getFailed() {
            return this.f28169a.getFailed();
        }

        @Override // xyz.adscope.common.network.simple.Callback
        public Type getSucceed() {
            return this.f28169a.getSucceed();
        }

        @Override // xyz.adscope.common.network.simple.Callback
        public void onCancel() {
            if (this.f28169a == null) {
                return;
            }
            this.f28170b.execute(new Runnable() { // from class: xyz.adscope.common.network.simple.RequestManager.AsyncCallback.4
                @Override // java.lang.Runnable
                public void run() {
                    AsyncCallback.this.f28169a.onCancel();
                }
            });
        }

        @Override // xyz.adscope.common.network.simple.Callback
        public void onEnd() {
            if (this.f28169a == null) {
                return;
            }
            this.f28170b.execute(new Runnable() { // from class: xyz.adscope.common.network.simple.RequestManager.AsyncCallback.5
                @Override // java.lang.Runnable
                public void run() {
                    AsyncCallback.this.f28169a.onEnd();
                }
            });
        }

        @Override // xyz.adscope.common.network.simple.Callback
        public void onException(final Exception exc) {
            if (this.f28169a == null) {
                return;
            }
            this.f28170b.execute(new Runnable() { // from class: xyz.adscope.common.network.simple.RequestManager.AsyncCallback.3
                @Override // java.lang.Runnable
                public void run() {
                    AsyncCallback.this.f28169a.onException(exc);
                }
            });
        }

        @Override // xyz.adscope.common.network.simple.Callback
        public void onResponse(final SimpleResponse<S, F> simpleResponse) {
            if (this.f28169a == null) {
                return;
            }
            this.f28170b.execute(new Runnable() { // from class: xyz.adscope.common.network.simple.RequestManager.AsyncCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    AsyncCallback.this.f28169a.onResponse(simpleResponse);
                }
            });
        }

        @Override // xyz.adscope.common.network.simple.Callback
        public void onStart() {
            if (this.f28169a == null) {
                return;
            }
            this.f28170b.execute(new Runnable() { // from class: xyz.adscope.common.network.simple.RequestManager.AsyncCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    AsyncCallback.this.f28169a.onStart();
                }
            });
        }
    }

    private RequestManager() {
    }

    public static RequestManager getInstance() {
        if (f28164c == null) {
            synchronized (RequestManager.class) {
                if (f28164c == null) {
                    f28164c = new RequestManager();
                }
            }
        }
        return f28164c;
    }

    public void cancel(Object obj) {
        this.f28166b.cancel(obj);
    }

    public <S, F> Canceller perform(final SimpleUrlRequest simpleUrlRequest, Callback<S, F> callback) {
        Work work = new Work(new UrlWorker(simpleUrlRequest, callback.getSucceed(), callback.getFailed()), new AsyncCallback<S, F>(callback) { // from class: xyz.adscope.common.network.simple.RequestManager.1
            @Override // xyz.adscope.common.network.simple.RequestManager.AsyncCallback, xyz.adscope.common.network.simple.Callback
            public void onEnd() {
                super.onEnd();
                RequestManager.this.f28166b.removeCancel(simpleUrlRequest);
            }
        });
        this.f28166b.addCancel(simpleUrlRequest, work);
        this.f28165a.execute(work);
        return work;
    }

    public <S, F> SimpleResponse<S, F> perform(SimpleUrlRequest simpleUrlRequest, Type type, Type type2) {
        return new UrlWorker(simpleUrlRequest, type, type2).call();
    }

    public <S, F> Canceller perform(final SimpleBodyRequest simpleBodyRequest, Callback<S, F> callback) {
        Work work = new Work(new BodyWorker(simpleBodyRequest, callback.getSucceed(), callback.getFailed()), new AsyncCallback<S, F>(callback) { // from class: xyz.adscope.common.network.simple.RequestManager.2
            @Override // xyz.adscope.common.network.simple.RequestManager.AsyncCallback, xyz.adscope.common.network.simple.Callback
            public void onEnd() {
                super.onEnd();
                RequestManager.this.f28166b.removeCancel(simpleBodyRequest);
            }
        });
        this.f28166b.addCancel(simpleBodyRequest, work);
        this.f28165a.execute(work);
        return work;
    }

    public <S, F> SimpleResponse<S, F> perform(SimpleBodyRequest simpleBodyRequest, Type type, Type type2) {
        return new BodyWorker(simpleBodyRequest, type, type2).call();
    }
}
