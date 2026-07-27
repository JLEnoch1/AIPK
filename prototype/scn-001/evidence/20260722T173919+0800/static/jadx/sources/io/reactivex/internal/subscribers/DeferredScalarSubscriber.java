package io.reactivex.internal.subscribers;

import androidx.core.location.LocationRequestCompat;
import defpackage.pq3;
import defpackage.rq3;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DeferredScalarSubscriber<T, R> extends DeferredScalarSubscription<R> implements FlowableSubscriber<T> {
    private static final long serialVersionUID = 2984505488220891551L;
    protected boolean hasValue;
    protected rq3 upstream;

    public DeferredScalarSubscriber(pq3<? super R> pq3Var) {
        super(pq3Var);
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, io.reactivex.internal.fuseable.QueueSubscription, defpackage.rq3
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    public void onComplete() {
        if (this.hasValue) {
            complete(this.value);
        } else {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        this.value = null;
        this.downstream.onError(th);
    }

    public abstract /* synthetic */ void onNext(T t);

    public void onSubscribe(rq3 rq3Var) {
        if (SubscriptionHelper.validate(this.upstream, rq3Var)) {
            this.upstream = rq3Var;
            this.downstream.onSubscribe(this);
            rq3Var.request(LocationRequestCompat.PASSIVE_INTERVAL);
        }
    }
}
