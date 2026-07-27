package io.reactivex;

import defpackage.pq3;
import defpackage.rq3;
import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface FlowableSubscriber<T> extends pq3<T> {
    @Override // defpackage.pq3
    /* synthetic */ void onComplete();

    @Override // defpackage.pq3
    /* synthetic */ void onError(Throwable th);

    @Override // defpackage.pq3
    /* synthetic */ void onNext(T t);

    @Override // defpackage.pq3
    void onSubscribe(@NonNull rq3 rq3Var);
}
