package io.reactivex.internal.observers;

import defpackage.pq3;
import defpackage.rq3;
import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class SubscriberCompletableObserver<T> implements CompletableObserver, rq3 {
    final pq3<? super T> subscriber;
    Disposable upstream;

    public SubscriberCompletableObserver(pq3<? super T> pq3Var) {
        this.subscriber = pq3Var;
    }

    @Override // defpackage.rq3
    public void cancel() {
        this.upstream.dispose();
    }

    @Override // io.reactivex.CompletableObserver, io.reactivex.MaybeObserver
    public void onComplete() {
        this.subscriber.onComplete();
    }

    @Override // io.reactivex.CompletableObserver
    public void onError(Throwable th) {
        this.subscriber.onError(th);
    }

    @Override // io.reactivex.CompletableObserver
    public void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.upstream, disposable)) {
            this.upstream = disposable;
            this.subscriber.onSubscribe(this);
        }
    }

    @Override // defpackage.rq3
    public void request(long j) {
    }
}
