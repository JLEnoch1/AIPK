package io.reactivex.internal.subscriptions;

import defpackage.rq3;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class BooleanSubscription extends AtomicBoolean implements rq3 {
    private static final long serialVersionUID = -8127758972444290902L;

    @Override // defpackage.rq3
    public void cancel() {
        lazySet(true);
    }

    public boolean isCancelled() {
        return get();
    }

    @Override // defpackage.rq3
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public String toString() {
        return "BooleanSubscription(cancelled=" + get() + ")";
    }
}
