package io.reactivex.internal.subscribers;

import androidx.core.location.LocationRequestCompat;
import defpackage.j03;
import defpackage.rq3;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class FutureSubscriber<T> extends CountDownLatch implements FlowableSubscriber<T>, Future<T>, rq3 {
    Throwable error;
    final AtomicReference<rq3> upstream;
    T value;

    public FutureSubscriber() {
        super(1);
        this.upstream = new AtomicReference<>();
    }

    @Override // defpackage.rq3
    public void cancel() {
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        rq3 rq3Var;
        SubscriptionHelper subscriptionHelper;
        do {
            rq3Var = this.upstream.get();
            if (rq3Var == this || rq3Var == (subscriptionHelper = SubscriptionHelper.CANCELLED)) {
                return false;
            }
        } while (!j03.a(this.upstream, rq3Var, subscriptionHelper));
        if (rq3Var != null) {
            rq3Var.cancel();
        }
        countDown();
        return true;
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            BlockingHelper.verifyNonBlocking();
            await();
        }
        if (isCancelled()) {
            throw new CancellationException();
        }
        Throwable th = this.error;
        if (th == null) {
            return this.value;
        }
        throw new ExecutionException(th);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.upstream.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return getCount() == 0;
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public void onComplete() {
        rq3 rq3Var;
        if (this.value == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        do {
            rq3Var = this.upstream.get();
            if (rq3Var == this || rq3Var == SubscriptionHelper.CANCELLED) {
                return;
            }
        } while (!j03.a(this.upstream, rq3Var, this));
        countDown();
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public void onError(Throwable th) {
        rq3 rq3Var;
        do {
            rq3Var = this.upstream.get();
            if (rq3Var == this || rq3Var == SubscriptionHelper.CANCELLED) {
                RxJavaPlugins.onError(th);
                return;
            }
            this.error = th;
        } while (!j03.a(this.upstream, rq3Var, this));
        countDown();
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public void onNext(T t) {
        if (this.value == null) {
            this.value = t;
        } else {
            this.upstream.get().cancel();
            onError(new IndexOutOfBoundsException("More than one element received"));
        }
    }

    @Override // io.reactivex.FlowableSubscriber, defpackage.pq3
    public void onSubscribe(rq3 rq3Var) {
        SubscriptionHelper.setOnce(this.upstream, rq3Var, LocationRequestCompat.PASSIVE_INTERVAL);
    }

    @Override // defpackage.rq3
    public void request(long j) {
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (getCount() != 0) {
            BlockingHelper.verifyNonBlocking();
            if (!await(j, timeUnit)) {
                throw new TimeoutException(ExceptionHelper.timeoutMessage(j, timeUnit));
            }
        }
        if (!isCancelled()) {
            Throwable th = this.error;
            if (th == null) {
                return this.value;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}
