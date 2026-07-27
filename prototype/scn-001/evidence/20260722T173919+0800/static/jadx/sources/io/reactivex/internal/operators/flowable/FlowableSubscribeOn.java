package io.reactivex.internal.operators.flowable;

import defpackage.n23;
import defpackage.pq3;
import defpackage.rq3;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableSubscribeOn<T> extends AbstractFlowableWithUpstream<T, T> {
    final boolean nonScheduledRequests;
    final Scheduler scheduler;

    static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements FlowableSubscriber<T>, rq3, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;
        final pq3<? super T> downstream;
        final boolean nonScheduledRequests;
        n23<T> source;
        final Scheduler.Worker worker;
        final AtomicReference<rq3> upstream = new AtomicReference<>();
        final AtomicLong requested = new AtomicLong();

        static final class Request implements Runnable {
            final long n;
            final rq3 upstream;

            Request(rq3 rq3Var, long j) {
                this.upstream = rq3Var;
                this.n = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.upstream.request(this.n);
            }
        }

        SubscribeOnSubscriber(pq3<? super T> pq3Var, Scheduler.Worker worker, n23<T> n23Var, boolean z) {
            this.downstream = pq3Var;
            this.worker = worker;
            this.source = n23Var;
            this.nonScheduledRequests = !z;
        }

        @Override // defpackage.rq3
        public void cancel() {
            SubscriptionHelper.cancel(this.upstream);
            this.worker.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onComplete() {
            this.downstream.onComplete();
            this.worker.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onError(Throwable th) {
            this.downstream.onError(th);
            this.worker.dispose();
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onNext(T t) {
            this.downstream.onNext(t);
        }

        @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
        public void onSubscribe(rq3 rq3Var) {
            if (SubscriptionHelper.setOnce(this.upstream, rq3Var)) {
                long andSet = this.requested.getAndSet(0L);
                if (andSet != 0) {
                    requestUpstream(andSet, rq3Var);
                }
            }
        }

        @Override // defpackage.rq3
        public void request(long j) {
            if (SubscriptionHelper.validate(j)) {
                rq3 rq3Var = this.upstream.get();
                if (rq3Var != null) {
                    requestUpstream(j, rq3Var);
                    return;
                }
                BackpressureHelper.add(this.requested, j);
                rq3 rq3Var2 = this.upstream.get();
                if (rq3Var2 != null) {
                    long andSet = this.requested.getAndSet(0L);
                    if (andSet != 0) {
                        requestUpstream(andSet, rq3Var2);
                    }
                }
            }
        }

        void requestUpstream(long j, rq3 rq3Var) {
            if (this.nonScheduledRequests || Thread.currentThread() == get()) {
                rq3Var.request(j);
            } else {
                this.worker.schedule(new Request(rq3Var, j));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            lazySet(Thread.currentThread());
            n23<T> n23Var = this.source;
            this.source = null;
            n23Var.subscribe(this);
        }
    }

    public FlowableSubscribeOn(Flowable<T> flowable, Scheduler scheduler, boolean z) {
        super(flowable);
        this.scheduler = scheduler;
        this.nonScheduledRequests = z;
    }

    @Override // io.reactivex.Flowable
    public void subscribeActual(pq3<? super T> pq3Var) {
        Scheduler.Worker workerCreateWorker = this.scheduler.createWorker();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(pq3Var, workerCreateWorker, this.source, this.nonScheduledRequests);
        pq3Var.onSubscribe(subscribeOnSubscriber);
        workerCreateWorker.schedule(subscribeOnSubscriber);
    }
}
