package io.reactivex.internal.operators.flowable;

import defpackage.pq3;
import io.reactivex.Flowable;
import io.reactivex.internal.subscriptions.EmptySubscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableNever extends Flowable<Object> {
    public static final Flowable<Object> INSTANCE = new FlowableNever();

    private FlowableNever() {
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(pq3<? super Object> pq3Var) {
        pq3Var.onSubscribe(EmptySubscription.INSTANCE);
    }
}
