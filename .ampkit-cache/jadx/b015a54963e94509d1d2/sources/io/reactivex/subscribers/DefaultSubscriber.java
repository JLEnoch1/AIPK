package io.reactivex.subscribers;

import androidx.core.location.LocationRequestCompat;
import defpackage.rq3;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EndConsumerHelper;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DefaultSubscriber<T> implements FlowableSubscriber<T> {
    rq3 upstream;

    protected final void cancel() {
        rq3 rq3Var = this.upstream;
        this.upstream = SubscriptionHelper.CANCELLED;
        rq3Var.cancel();
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public abstract /* synthetic */ void onComplete();

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public abstract /* synthetic */ void onError(Throwable th);

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public abstract /* synthetic */ void onNext(T t);

    protected void onStart() {
        request(LocationRequestCompat.PASSIVE_INTERVAL);
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public final void onSubscribe(rq3 rq3Var) {
        if (EndConsumerHelper.validate(this.upstream, rq3Var, getClass())) {
            this.upstream = rq3Var;
            onStart();
        }
    }

    protected final void request(long j) {
        rq3 rq3Var = this.upstream;
        if (rq3Var != null) {
            rq3Var.request(j);
        }
    }
}
