package io.reactivex.internal.operators.parallel;

import defpackage.n23;
import defpackage.pq3;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.parallel.ParallelFlowable;

/* JADX INFO: loaded from: classes5.dex */
public final class ParallelConcatMap<T, R> extends ParallelFlowable<R> {
    final ErrorMode errorMode;
    final Function<? super T, ? extends n23<? extends R>> mapper;
    final int prefetch;
    final ParallelFlowable<T> source;

    public ParallelConcatMap(ParallelFlowable<T> parallelFlowable, Function<? super T, ? extends n23<? extends R>> function, int i, ErrorMode errorMode) {
        this.source = parallelFlowable;
        this.mapper = (Function) ObjectHelper.requireNonNull(function, "mapper");
        this.prefetch = i;
        this.errorMode = (ErrorMode) ObjectHelper.requireNonNull(errorMode, "errorMode");
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public int parallelism() {
        return this.source.parallelism();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public void subscribe(pq3<? super R>[] pq3VarArr) {
        if (validate(pq3VarArr)) {
            int length = pq3VarArr.length;
            pq3<? super T>[] pq3VarArr2 = new pq3[length];
            for (int i = 0; i < length; i++) {
                pq3VarArr2[i] = FlowableConcatMap.subscribe(pq3VarArr[i], this.mapper, this.prefetch, this.errorMode);
            }
            this.source.subscribe(pq3VarArr2);
        }
    }
}
