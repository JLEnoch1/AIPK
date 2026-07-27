package io.reactivex.internal.subscriptions;

import defpackage.rq3;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes5.dex */
public final class ArrayCompositeSubscription extends AtomicReferenceArray<rq3> implements Disposable {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeSubscription(int i) {
        super(i);
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        rq3 andSet;
        if (get(0) != SubscriptionHelper.CANCELLED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                rq3 rq3Var = get(i);
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (rq3Var != subscriptionHelper && (andSet = getAndSet(i, subscriptionHelper)) != subscriptionHelper && andSet != null) {
                    andSet.cancel();
                }
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return get(0) == SubscriptionHelper.CANCELLED;
    }

    public rq3 replaceResource(int i, rq3 rq3Var) {
        rq3 rq3Var2;
        do {
            rq3Var2 = get(i);
            if (rq3Var2 == SubscriptionHelper.CANCELLED) {
                if (rq3Var == null) {
                    return null;
                }
                rq3Var.cancel();
                return null;
            }
        } while (!compareAndSet(i, rq3Var2, rq3Var));
        return rq3Var2;
    }

    public boolean setResource(int i, rq3 rq3Var) {
        rq3 rq3Var2;
        do {
            rq3Var2 = get(i);
            if (rq3Var2 == SubscriptionHelper.CANCELLED) {
                if (rq3Var == null) {
                    return false;
                }
                rq3Var.cancel();
                return false;
            }
        } while (!compareAndSet(i, rq3Var2, rq3Var));
        if (rq3Var2 == null) {
            return true;
        }
        rq3Var2.cancel();
        return true;
    }
}
