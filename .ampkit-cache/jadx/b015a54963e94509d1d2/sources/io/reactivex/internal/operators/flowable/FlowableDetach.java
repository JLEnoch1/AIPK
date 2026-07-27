package io.reactivex.internal.operators.flowable;

import defpackage.pq3;
import defpackage.rq3;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EmptyComponent;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableDetach<T> extends AbstractFlowableWithUpstream<T, T> {

    static final class DetachSubscriber<T> implements FlowableSubscriber<T>, rq3 {
        pq3<? super T> downstream;
        rq3 upstream;

        DetachSubscriber(pq3<? super T> pq3Var) {
            this.downstream = pq3Var;
        }

        @Override // defpackage.rq3
        public void cancel() {
            rq3 rq3Var = this.upstream;
            this.upstream = EmptyComponent.INSTANCE;
            this.downstream = EmptyComponent.asSubscriber();
            rq3Var.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onComplete() {
            pq3<? super T> pq3Var = this.downstream;
            this.upstream = EmptyComponent.INSTANCE;
            this.downstream = EmptyComponent.asSubscriber();
            pq3Var.onComplete();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onError(Throwable th) {
            pq3<? super T> pq3Var = this.downstream;
            this.upstream = EmptyComponent.INSTANCE;
            this.downstream = EmptyComponent.asSubscriber();
            pq3Var.onError(th);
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

    public FlowableDetach(Flowable<T> flowable) {
        super(flowable);
    }

    @Override // io.reactivex.Flowable
    protected void subscribeActual(pq3<? super T> pq3Var) {
        this.source.subscribe((FlowableSubscriber) new DetachSubscriber(pq3Var));
    }
}
