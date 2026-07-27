package io.reactivex.internal.operators.flowable;

import defpackage.n23;
import defpackage.pq3;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.util.ErrorMode;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableConcatMapPublisher<T, R> extends Flowable<R> {
    final ErrorMode errorMode;
    final Function<? super T, ? extends n23<? extends R>> mapper;
    final int prefetch;
    final n23<T> source;

    public FlowableConcatMapPublisher(n23<T> n23Var, Function<? super T, ? extends n23<? extends R>> function, int i, ErrorMode errorMode) {
        this.source = n23Var;
        this.mapper = function;
        this.prefetch = i;
        this.errorMode = errorMode;
    }

    @Override // io.reactivex.Flowable
    protected void subscribeActual(pq3<? super R> pq3Var) {
        if (FlowableScalarXMap.tryScalarXMapSubscribe(this.source, pq3Var, this.mapper)) {
            return;
        }
        this.source.subscribe(FlowableConcatMap.subscribe(pq3Var, this.mapper, this.prefetch, this.errorMode));
    }
}
