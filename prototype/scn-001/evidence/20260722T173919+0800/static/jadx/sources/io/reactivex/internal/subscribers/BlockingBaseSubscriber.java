package io.reactivex.internal.subscribers;

import androidx.core.location.LocationRequestCompat;
import defpackage.rq3;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BlockingBaseSubscriber<T> extends CountDownLatch implements FlowableSubscriber<T> {
    volatile boolean cancelled;
    Throwable error;
    rq3 upstream;
    T value;

    public BlockingBaseSubscriber() {
        super(1);
    }

    public final T blockingGet() {
        if (getCount() != 0) {
            try {
                BlockingHelper.verifyNonBlocking();
                await();
            } catch (InterruptedException e) {
                rq3 rq3Var = this.upstream;
                this.upstream = SubscriptionHelper.CANCELLED;
                if (rq3Var != null) {
                    rq3Var.cancel();
                }
                throw ExceptionHelper.wrapOrThrow(e);
            }
        }
        Throwable th = this.error;
        if (th == null) {
            return this.value;
        }
        throw ExceptionHelper.wrapOrThrow(th);
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public final void onComplete() {
        countDown();
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public abstract /* synthetic */ void onError(Throwable th);

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public abstract /* synthetic */ void onNext(T t);

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public final void onSubscribe(rq3 rq3Var) {
        if (SubscriptionHelper.validate(this.upstream, rq3Var)) {
            this.upstream = rq3Var;
            if (this.cancelled) {
                return;
            }
            rq3Var.request(LocationRequestCompat.PASSIVE_INTERVAL);
            if (this.cancelled) {
                this.upstream = SubscriptionHelper.CANCELLED;
                rq3Var.cancel();
            }
        }
    }
}
