package io.reactivex.internal.operators.flowable;

import defpackage.n23;
import defpackage.pq3;
import defpackage.rq3;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableAmb<T> extends Flowable<T> {
    final n23<? extends T>[] sources;
    final Iterable<? extends n23<? extends T>> sourcesIterable;

    static final class AmbCoordinator<T> implements rq3 {
        final pq3<? super T> downstream;
        final AmbInnerSubscriber<T>[] subscribers;
        final AtomicInteger winner = new AtomicInteger();

        AmbCoordinator(pq3<? super T> pq3Var, int i) {
            this.downstream = pq3Var;
            this.subscribers = new AmbInnerSubscriber[i];
        }

        @Override // defpackage.rq3
        public void cancel() {
            if (this.winner.get() != -1) {
                this.winner.lazySet(-1);
                for (AmbInnerSubscriber<T> ambInnerSubscriber : this.subscribers) {
                    ambInnerSubscriber.cancel();
                }
            }
        }

        @Override // defpackage.rq3
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                int i = this.winner.get();
                if (i > 0) {
                    this.subscribers[i - 1].request(j);
                    return;
                }
                if (i == 0) {
                    for (AmbInnerSubscriber<T> ambInnerSubscriber : this.subscribers) {
                        ambInnerSubscriber.request(j);
                    }
                }
            }
        }

        public void subscribe(n23<? extends T>[] n23VarArr) {
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.subscribers;
            int length = ambInnerSubscriberArr.length;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                ambInnerSubscriberArr[i] = new AmbInnerSubscriber<>(this, i2, this.downstream);
                i = i2;
            }
            this.winner.lazySet(0);
            this.downstream.onSubscribe(this);
            for (int i3 = 0; i3 < length && this.winner.get() == 0; i3++) {
                n23VarArr[i3].subscribe(ambInnerSubscriberArr[i3]);
            }
        }

        public boolean win(int i) {
            int i2 = 0;
            if (this.winner.get() != 0 || !this.winner.compareAndSet(0, i)) {
                return false;
            }
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.subscribers;
            int length = ambInnerSubscriberArr.length;
            while (i2 < length) {
                int i3 = i2 + 1;
                if (i3 != i) {
                    ambInnerSubscriberArr[i2].cancel();
                }
                i2 = i3;
            }
            return true;
        }
    }

    static final class AmbInnerSubscriber<T> extends AtomicReference<rq3> implements FlowableSubscriber<T>, rq3 {
        private static final long serialVersionUID = -1185974347409665484L;
        final pq3<? super T> downstream;
        final int index;
        final AtomicLong missedRequested = new AtomicLong();
        final AmbCoordinator<T> parent;
        boolean won;

        AmbInnerSubscriber(AmbCoordinator<T> ambCoordinator, int i, pq3<? super T> pq3Var) {
            this.parent = ambCoordinator;
            this.index = i;
            this.downstream = pq3Var;
        }

        @Override // defpackage.rq3
        public void cancel() {
            SubscriptionHelper.cancel(this);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onComplete() {
            if (this.won) {
                this.downstream.onComplete();
            } else if (!this.parent.win(this.index)) {
                get().cancel();
            } else {
                this.won = true;
                this.downstream.onComplete();
            }
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onError(Throwable th) {
            if (this.won) {
                this.downstream.onError(th);
            } else if (this.parent.win(this.index)) {
                this.won = true;
                this.downstream.onError(th);
            } else {
                get().cancel();
                RxJavaPlugins.onError(th);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onNext(T t) {
            if (this.won) {
                this.downstream.onNext(t);
            } else if (!this.parent.win(this.index)) {
                get().cancel();
            } else {
                this.won = true;
                this.downstream.onNext(t);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onSubscribe(rq3 rq3Var) {
            SubscriptionHelper.deferredSetOnce(this, this.missedRequested, rq3Var);
        }

        @Override // defpackage.rq3
        public void request(long j) {
            SubscriptionHelper.deferredRequest(this, this.missedRequested, j);
        }
    }

    public FlowableAmb(n23<? extends T>[] n23VarArr, Iterable<? extends n23<? extends T>> iterable) {
        this.sources = n23VarArr;
        this.sourcesIterable = iterable;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(pq3<? super T> pq3Var) {
        int length;
        n23<? extends T>[] n23VarArr = this.sources;
        if (n23VarArr == null) {
            n23VarArr = new n23[8];
            try {
                length = 0;
                for (n23<? extends T> n23Var : this.sourcesIterable) {
                    if (n23Var == null) {
                        EmptySubscription.error(new NullPointerException("One of the sources is null"), pq3Var);
                        return;
                    }
                    if (length == n23VarArr.length) {
                        n23<? extends T>[] n23VarArr2 = new n23[(length >> 2) + length];
                        System.arraycopy(n23VarArr, 0, n23VarArr2, 0, length);
                        n23VarArr = n23VarArr2;
                    }
                    int i = length + 1;
                    n23VarArr[length] = n23Var;
                    length = i;
                }
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                EmptySubscription.error(th, pq3Var);
                return;
            }
        } else {
            length = n23VarArr.length;
        }
        if (length == 0) {
            EmptySubscription.complete(pq3Var);
        } else if (length == 1) {
            n23VarArr[0].subscribe(pq3Var);
        } else {
            new AmbCoordinator(pq3Var, length).subscribe(n23VarArr);
        }
    }
}
