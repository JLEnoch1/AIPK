package io.reactivex.internal.operators.flowable;

import defpackage.n23;
import defpackage.pq3;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableMap;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableMapPublisher<T, U> extends Flowable<U> {
    final Function<? super T, ? extends U> mapper;
    final n23<T> source;

    public FlowableMapPublisher(n23<T> n23Var, Function<? super T, ? extends U> function) {
        this.source = n23Var;
        this.mapper = function;
    }

    @Override // io.reactivex.Flowable
    protected void subscribeActual(pq3<? super U> pq3Var) {
        this.source.subscribe(new FlowableMap.MapSubscriber(pq3Var, this.mapper));
    }
}
