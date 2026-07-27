package io.reactivex.internal.subscriptions;

import androidx.core.location.LocationRequestCompat;
import defpackage.rq3;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public class SubscriptionArbiter extends AtomicInteger implements rq3 {
    private static final long serialVersionUID = -2189523197179400958L;
    rq3 actual;
    final boolean cancelOnReplace;
    volatile boolean cancelled;
    long requested;
    protected boolean unbounded;
    final AtomicReference<rq3> missedSubscription = new AtomicReference<>();
    final AtomicLong missedRequested = new AtomicLong();
    final AtomicLong missedProduced = new AtomicLong();

    public SubscriptionArbiter(boolean z) {
        this.cancelOnReplace = z;
    }

    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        drain();
    }

    final void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }

    final void drainLoop() {
        int iAddAndGet = 1;
        long jAddCap = 0;
        rq3 rq3Var = null;
        do {
            rq3 andSet = this.missedSubscription.get();
            if (andSet != null) {
                andSet = this.missedSubscription.getAndSet(null);
            }
            long andSet2 = this.missedRequested.get();
            if (andSet2 != 0) {
                andSet2 = this.missedRequested.getAndSet(0L);
            }
            long andSet3 = this.missedProduced.get();
            if (andSet3 != 0) {
                andSet3 = this.missedProduced.getAndSet(0L);
            }
            rq3 rq3Var2 = this.actual;
            if (this.cancelled) {
                if (rq3Var2 != null) {
                    rq3Var2.cancel();
                    this.actual = null;
                }
                if (andSet != null) {
                    andSet.cancel();
                }
            } else {
                long jAddCap2 = this.requested;
                if (jAddCap2 != LocationRequestCompat.PASSIVE_INTERVAL) {
                    jAddCap2 = BackpressureHelper.addCap(jAddCap2, andSet2);
                    if (jAddCap2 != LocationRequestCompat.PASSIVE_INTERVAL) {
                        jAddCap2 -= andSet3;
                        if (jAddCap2 < 0) {
                            SubscriptionHelper.reportMoreProduced(jAddCap2);
                            jAddCap2 = 0;
                        }
                    }
                    this.requested = jAddCap2;
                }
                if (andSet != null) {
                    if (rq3Var2 != null && this.cancelOnReplace) {
                        rq3Var2.cancel();
                    }
                    this.actual = andSet;
                    if (jAddCap2 != 0) {
                        jAddCap = BackpressureHelper.addCap(jAddCap, jAddCap2);
                        rq3Var = andSet;
                    }
                } else if (rq3Var2 != null && andSet2 != 0) {
                    jAddCap = BackpressureHelper.addCap(jAddCap, andSet2);
                    rq3Var = rq3Var2;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jAddCap != 0) {
            rq3Var.request(jAddCap);
        }
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    public final boolean isUnbounded() {
        return this.unbounded;
    }

    public final void produced(long j) {
        if (this.unbounded) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            BackpressureHelper.add(this.missedProduced, j);
            drain();
            return;
        }
        long j2 = this.requested;
        if (j2 != LocationRequestCompat.PASSIVE_INTERVAL) {
            long j3 = j2 - j;
            if (j3 < 0) {
                SubscriptionHelper.reportMoreProduced(j3);
                j3 = 0;
            }
            this.requested = j3;
        }
        if (decrementAndGet() == 0) {
            return;
        }
        drainLoop();
    }

    @Override // defpackage.rq3
    public final void request(long j) {
        if (!SubscriptionHelper.validate(j) || this.unbounded) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            BackpressureHelper.add(this.missedRequested, j);
            drain();
            return;
        }
        long j2 = this.requested;
        if (j2 != LocationRequestCompat.PASSIVE_INTERVAL) {
            long jAddCap = BackpressureHelper.addCap(j2, j);
            this.requested = jAddCap;
            if (jAddCap == LocationRequestCompat.PASSIVE_INTERVAL) {
                this.unbounded = true;
            }
        }
        rq3 rq3Var = this.actual;
        if (decrementAndGet() != 0) {
            drainLoop();
        }
        if (rq3Var != null) {
            rq3Var.request(j);
        }
    }

    public final void setSubscription(rq3 rq3Var) {
        if (this.cancelled) {
            rq3Var.cancel();
            return;
        }
        ObjectHelper.requireNonNull(rq3Var, "s is null");
        if (get() != 0 || !compareAndSet(0, 1)) {
            rq3 andSet = this.missedSubscription.getAndSet(rq3Var);
            if (andSet != null && this.cancelOnReplace) {
                andSet.cancel();
            }
            drain();
            return;
        }
        rq3 rq3Var2 = this.actual;
        if (rq3Var2 != null && this.cancelOnReplace) {
            rq3Var2.cancel();
        }
        this.actual = rq3Var;
        long j = this.requested;
        if (decrementAndGet() != 0) {
            drainLoop();
        }
        if (j != 0) {
            rq3Var.request(j);
        }
    }
}
