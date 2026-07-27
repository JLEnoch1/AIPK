package io.reactivex.internal.operators.flowable;

import defpackage.n23;
import defpackage.pq3;
import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableDefer<T> extends Flowable<T> {
    final Callable<? extends n23<? extends T>> supplier;

    public FlowableDefer(Callable<? extends n23<? extends T>> callable) {
        this.supplier = callable;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(pq3<? super T> pq3Var) {
        try {
            ((n23) ObjectHelper.requireNonNull(this.supplier.call(), "The publisher supplied is null")).subscribe(pq3Var);
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            EmptySubscription.error(th, pq3Var);
        }
    }
}
