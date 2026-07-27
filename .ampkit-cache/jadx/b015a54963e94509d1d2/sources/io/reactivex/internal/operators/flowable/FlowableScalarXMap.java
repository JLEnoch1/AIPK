package io.reactivex.internal.operators.flowable;

import defpackage.a02;
import defpackage.n23;
import defpackage.pq3;
import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableScalarXMap {

    static final class ScalarXMapFlowable<T, R> extends Flowable<R> {
        final Function<? super T, ? extends n23<? extends R>> mapper;
        final T value;

        ScalarXMapFlowable(T t, Function<? super T, ? extends n23<? extends R>> function) {
            this.value = t;
            this.mapper = function;
        }

        @Override // io.reactivex.Flowable
        public void subscribeActual(pq3<? super R> pq3Var) {
            try {
                n23 n23Var = (n23) ObjectHelper.requireNonNull(this.mapper.apply(this.value), "The mapper returned a null Publisher");
                if (!(n23Var instanceof Callable)) {
                    n23Var.subscribe(pq3Var);
                    return;
                }
                try {
                    Object objCall = ((Callable) n23Var).call();
                    if (objCall == null) {
                        EmptySubscription.complete(pq3Var);
                    } else {
                        pq3Var.onSubscribe(new ScalarSubscription(pq3Var, objCall));
                    }
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    EmptySubscription.error(th, pq3Var);
                }
            } catch (Throwable th2) {
                EmptySubscription.error(th2, pq3Var);
            }
        }
    }

    private FlowableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> Flowable<U> scalarXMap(T t, Function<? super T, ? extends n23<? extends U>> function) {
        return RxJavaPlugins.onAssembly(new ScalarXMapFlowable(t, function));
    }

    public static <T, R> boolean tryScalarXMapSubscribe(n23<T> n23Var, pq3<? super R> pq3Var, Function<? super T, ? extends n23<? extends R>> function) {
        if (!(n23Var instanceof Callable)) {
            return false;
        }
        try {
            a02.a aVar = (Object) ((Callable) n23Var).call();
            if (aVar == null) {
                EmptySubscription.complete(pq3Var);
                return true;
            }
            try {
                n23 n23Var2 = (n23) ObjectHelper.requireNonNull(function.apply(aVar), "The mapper returned a null Publisher");
                if (n23Var2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) n23Var2).call();
                        if (objCall == null) {
                            EmptySubscription.complete(pq3Var);
                            return true;
                        }
                        pq3Var.onSubscribe(new ScalarSubscription(pq3Var, objCall));
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        EmptySubscription.error(th, pq3Var);
                        return true;
                    }
                } else {
                    n23Var2.subscribe(pq3Var);
                }
                return true;
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                EmptySubscription.error(th2, pq3Var);
                return true;
            }
        } catch (Throwable th3) {
            Exceptions.throwIfFatal(th3);
            EmptySubscription.error(th3, pq3Var);
            return true;
        }
    }
}
