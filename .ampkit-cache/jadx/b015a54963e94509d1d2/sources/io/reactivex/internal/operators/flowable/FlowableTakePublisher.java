package io.reactivex.internal.operators.flowable;

import defpackage.n23;
import defpackage.pq3;
import io.reactivex.Flowable;
import io.reactivex.internal.operators.flowable.FlowableTake;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableTakePublisher<T> extends Flowable<T> {
    final long limit;
    final n23<T> source;

    public FlowableTakePublisher(n23<T> n23Var, long j) {
        this.source = n23Var;
        this.limit = j;
    }

    @Override // io.reactivex.Flowable
    protected void subscribeActual(pq3<? super T> pq3Var) {
        this.source.subscribe(new FlowableTake.TakeSubscriber(pq3Var, this.limit));
    }
}
