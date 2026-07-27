package io.reactivex.internal.operators.flowable;

import defpackage.n23;
import defpackage.pq3;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableFlatMapPublisher<T, U> extends Flowable<U> {
    final int bufferSize;
    final boolean delayErrors;
    final Function<? super T, ? extends n23<? extends U>> mapper;
    final int maxConcurrency;
    final n23<T> source;

    public FlowableFlatMapPublisher(n23<T> n23Var, Function<? super T, ? extends n23<? extends U>> function, boolean z, int i, int i2) {
        this.source = n23Var;
        this.mapper = function;
        this.delayErrors = z;
        this.maxConcurrency = i;
        this.bufferSize = i2;
    }

    @Override // io.reactivex.Flowable
    protected void subscribeActual(pq3<? super U> pq3Var) {
        if (FlowableScalarXMap.tryScalarXMapSubscribe(this.source, pq3Var, this.mapper)) {
            return;
        }
        this.source.subscribe(FlowableFlatMap.subscribe(pq3Var, this.mapper, this.delayErrors, this.maxConcurrency, this.bufferSize));
    }
}
