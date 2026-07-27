package io.reactivex.internal.subscriptions;

import defpackage.j03;
import defpackage.rq3;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public enum SubscriptionHelper implements rq3 {
    CANCELLED;

    public static boolean cancel(AtomicReference<rq3> atomicReference) {
        rq3 andSet;
        rq3 rq3Var = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (rq3Var == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static void deferredRequest(AtomicReference<rq3> atomicReference, AtomicLong atomicLong, long j) {
        rq3 rq3Var = atomicReference.get();
        if (rq3Var != null) {
            rq3Var.request(j);
            return;
        }
        if (validate(j)) {
            BackpressureHelper.add(atomicLong, j);
            rq3 rq3Var2 = atomicReference.get();
            if (rq3Var2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    rq3Var2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<rq3> atomicReference, AtomicLong atomicLong, rq3 rq3Var) {
        if (!setOnce(atomicReference, rq3Var)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        rq3Var.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<rq3> atomicReference, rq3 rq3Var) {
        rq3 rq3Var2;
        do {
            rq3Var2 = atomicReference.get();
            if (rq3Var2 == CANCELLED) {
                if (rq3Var == null) {
                    return false;
                }
                rq3Var.cancel();
                return false;
            }
        } while (!j03.a(atomicReference, rq3Var2, rq3Var));
        return true;
    }

    public static void reportMoreProduced(long j) {
        RxJavaPlugins.onError(new ProtocolViolationException("More produced than requested: " + j));
    }

    public static void reportSubscriptionSet() {
        RxJavaPlugins.onError(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<rq3> atomicReference, rq3 rq3Var) {
        rq3 rq3Var2;
        do {
            rq3Var2 = atomicReference.get();
            if (rq3Var2 == CANCELLED) {
                if (rq3Var == null) {
                    return false;
                }
                rq3Var.cancel();
                return false;
            }
        } while (!j03.a(atomicReference, rq3Var2, rq3Var));
        if (rq3Var2 == null) {
            return true;
        }
        rq3Var2.cancel();
        return true;
    }

    public static boolean setOnce(AtomicReference<rq3> atomicReference, rq3 rq3Var) {
        ObjectHelper.requireNonNull(rq3Var, "s is null");
        if (j03.a(atomicReference, null, rq3Var)) {
            return true;
        }
        rq3Var.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(rq3 rq3Var, rq3 rq3Var2) {
        if (rq3Var2 == null) {
            RxJavaPlugins.onError(new NullPointerException("next is null"));
            return false;
        }
        if (rq3Var == null) {
            return true;
        }
        rq3Var2.cancel();
        reportSubscriptionSet();
        return false;
    }

    @Override // defpackage.rq3
    public void cancel() {
    }

    @Override // defpackage.rq3
    public void request(long j) {
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        RxJavaPlugins.onError(new IllegalArgumentException("n > 0 required but it was " + j));
        return false;
    }

    public static boolean setOnce(AtomicReference<rq3> atomicReference, rq3 rq3Var, long j) {
        if (!setOnce(atomicReference, rq3Var)) {
            return false;
        }
        rq3Var.request(j);
        return true;
    }
}
