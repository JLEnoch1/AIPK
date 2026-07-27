package io.reactivex.internal.operators.flowable;

import defpackage.pq3;
import defpackage.rq3;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableScan<T> extends AbstractFlowableWithUpstream<T, T> {
    final BiFunction<T, T, T> accumulator;

    static final class ScanSubscriber<T> implements FlowableSubscriber<T>, rq3 {
        final BiFunction<T, T, T> accumulator;
        boolean done;
        final pq3<? super T> downstream;
        rq3 upstream;
        T value;

        ScanSubscriber(pq3<? super T> pq3Var, BiFunction<T, T, T> biFunction) {
            this.downstream = pq3Var;
            this.accumulator = biFunction;
        }

        @Override // defpackage.rq3
        public void cancel() {
            this.upstream.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.downstream.onComplete();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.onError(th);
            } else {
                this.done = true;
                this.downstream.onError(th);
            }
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            pq3<? super T> pq3Var = this.downstream;
            T t2 = this.value;
            if (t2 == null) {
                this.value = t;
                pq3Var.onNext(t);
                return;
            }
            try {
                ?? r4 = (T) ObjectHelper.requireNonNull(this.accumulator.apply(t2, t), "The value returned by the accumulator is null");
                this.value = r4;
                pq3Var.onNext(r4);
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                this.upstream.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onSubscribe(rq3 rq3Var) {
            if (SubscriptionHelper.validate(this.upstream, rq3Var)) {
                this.upstream = rq3Var;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // defpackage.rq3
        public void request(long j) {
            this.upstream.request(j);
        }
    }

    public FlowableScan(Flowable<T> flowable, BiFunction<T, T, T> biFunction) {
        super(flowable);
        this.accumulator = biFunction;
    }

    @Override // io.reactivex.Flowable
    protected void subscribeActual(pq3<? super T> pq3Var) {
        this.source.subscribe((FlowableSubscriber) new ScanSubscriber(pq3Var, this.accumulator));
    }
}
