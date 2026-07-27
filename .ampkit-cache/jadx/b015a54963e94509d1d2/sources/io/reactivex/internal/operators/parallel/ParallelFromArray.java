package io.reactivex.internal.operators.parallel;

import defpackage.n23;
import defpackage.pq3;
import io.reactivex.parallel.ParallelFlowable;

/* JADX INFO: loaded from: classes5.dex */
public final class ParallelFromArray<T> extends ParallelFlowable<T> {
    final n23<T>[] sources;

    public ParallelFromArray(n23<T>[] n23VarArr) {
        this.sources = n23VarArr;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public int parallelism() {
        return this.sources.length;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public void subscribe(pq3<? super T>[] pq3VarArr) {
        if (validate(pq3VarArr)) {
            int length = pq3VarArr.length;
            for (int i = 0; i < length; i++) {
                this.sources[i].subscribe(pq3VarArr[i]);
            }
        }
    }
}
