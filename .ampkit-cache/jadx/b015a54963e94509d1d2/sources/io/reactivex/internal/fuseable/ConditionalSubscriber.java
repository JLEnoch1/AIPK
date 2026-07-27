package io.reactivex.internal.fuseable;

import defpackage.rq3;
import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface ConditionalSubscriber<T> extends FlowableSubscriber<T> {
    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    /* synthetic */ void onComplete();

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    /* synthetic */ void onError(Throwable th);

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    /* synthetic */ void onNext(T t);

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    /* synthetic */ void onSubscribe(@NonNull rq3 rq3Var);

    boolean tryOnNext(T t);
}
