package io.reactivex.internal.subscribers;

import defpackage.pq3;
import defpackage.rq3;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SubscriberResourceWrapper<T> extends AtomicReference<Disposable> implements FlowableSubscriber<T>, Disposable, rq3 {
    private static final long serialVersionUID = -8612022020200669122L;
    final pq3<? super T> downstream;
    final AtomicReference<rq3> upstream = new AtomicReference<>();

    public SubscriberResourceWrapper(pq3<? super T> pq3Var) {
        this.downstream = pq3Var;
    }

    @Override // defpackage.rq3
    public void cancel() {
        dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        SubscriptionHelper.cancel(this.upstream);
        DisposableHelper.dispose(this);
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.upstream.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public void onComplete() {
        DisposableHelper.dispose(this);
        this.downstream.onComplete();
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public void onError(Throwable th) {
        DisposableHelper.dispose(this);
        this.downstream.onError(th);
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public void onSubscribe(rq3 rq3Var) {
        if (SubscriptionHelper.setOnce(this.upstream, rq3Var)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // defpackage.rq3
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            this.upstream.get().request(j);
        }
    }

    public void setResource(Disposable disposable) {
        DisposableHelper.set(this, disposable);
    }
}
