package io.reactivex.internal.operators.flowable;

import defpackage.n23;
import defpackage.pq3;
import io.reactivex.Flowable;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableFromPublisher<T> extends Flowable<T> {
    final n23<? extends T> publisher;

    public FlowableFromPublisher(n23<? extends T> n23Var) {
        this.publisher = n23Var;
    }

    @Override // io.reactivex.Flowable
    protected void subscribeActual(pq3<? super T> pq3Var) {
        this.publisher.subscribe(pq3Var);
    }
}
