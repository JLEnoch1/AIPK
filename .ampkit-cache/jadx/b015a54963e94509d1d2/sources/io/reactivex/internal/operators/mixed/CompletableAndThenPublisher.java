package io.reactivex.internal.operators.mixed;

import defpackage.n23;
import defpackage.pq3;
import defpackage.rq3;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableAndThenPublisher<R> extends Flowable<R> {
    final n23<? extends R> other;
    final CompletableSource source;

    public CompletableAndThenPublisher(CompletableSource completableSource, n23<? extends R> n23Var) {
        this.source = completableSource;
        this.other = n23Var;
    }

    @Override // io.reactivex.Flowable
    protected void subscribeActual(pq3<? super R> pq3Var) {
        this.source.subscribe(new AndThenPublisherSubscriber(pq3Var, this.other));
    }

    static final class AndThenPublisherSubscriber<R> extends AtomicReference<rq3> implements FlowableSubscriber<R>, CompletableObserver, rq3 {
        private static final long serialVersionUID = -8948264376121066672L;
        final pq3<? super R> downstream;
        n23<? extends R> other;
        final AtomicLong requested = new AtomicLong();
        Disposable upstream;

        AndThenPublisherSubscriber(pq3<? super R> pq3Var, n23<? extends R> n23Var) {
            this.downstream = pq3Var;
            this.other = n23Var;
        }

        @Override // defpackage.rq3
        public void cancel() {
            this.upstream.dispose();
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onComplete() {
            n23<? extends R> n23Var = this.other;
            if (n23Var == null) {
                this.downstream.onComplete();
            } else {
                this.other = null;
                n23Var.subscribe(this);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        @Override // io.reactivex.CompletableObserver
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.rq3
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this, this.requested, j);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onSubscribe(rq3 rq3Var) {
            SubscriptionHelper.deferredSetOnce(this, this.requested, rq3Var);
        }
    }
}
