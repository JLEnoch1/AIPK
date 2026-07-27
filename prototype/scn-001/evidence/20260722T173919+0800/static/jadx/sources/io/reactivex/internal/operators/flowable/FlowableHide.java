package io.reactivex.internal.operators.flowable;

import defpackage.pq3;
import defpackage.rq3;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableHide<T> extends AbstractFlowableWithUpstream<T, T> {

    static final class HideSubscriber<T> implements FlowableSubscriber<T>, rq3 {
        final pq3<? super T> downstream;
        rq3 upstream;

        HideSubscriber(pq3<? super T> pq3Var) {
            this.downstream = pq3Var;
        }

        @Override // defpackage.rq3
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onError(Throwable th) {
            this.downstream.onError(th);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onSubscribe(rq3 rq3Var) {
            if (SubscriptionHelper.validate(this.upstream, rq3Var)) {
                this.upstream = rq3Var;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.rq3
        public void request(long j) {
            this.upstream.request(j);
        }
    }

    public FlowableHide(Flowable<T> flowable) {
        super(flowable);
    }

    @Override // io.reactivex.Flowable
    protected void subscribeActual(pq3<? super T> pq3Var) {
        this.source.subscribe((FlowableSubscriber) new HideSubscriber(pq3Var));
    }
}
