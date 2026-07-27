package io.reactivex.internal.operators.flowable;

import defpackage.n23;
import defpackage.pq3;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.util.ErrorMode;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableConcatMapEagerPublisher<T, R> extends Flowable<R> {
    final ErrorMode errorMode;
    final Function<? super T, ? extends n23<? extends R>> mapper;
    final int maxConcurrency;
    final int prefetch;
    final n23<T> source;

    public FlowableConcatMapEagerPublisher(n23<T> n23Var, Function<? super T, ? extends n23<? extends R>> function, int i, int i2, ErrorMode errorMode) {
        this.source = n23Var;
        this.mapper = function;
        this.maxConcurrency = i;
        this.prefetch = i2;
        this.errorMode = errorMode;
    }

    @Override // io.reactivex.Flowable
    protected void subscribeActual(pq3<? super R> pq3Var) {
        this.source.subscribe(new FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber(pq3Var, this.mapper, this.maxConcurrency, this.prefetch, this.errorMode));
    }
}
