package io.reactivex.disposables;

import defpackage.rq3;
import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes5.dex */
final class SubscriptionDisposable extends ReferenceDisposable<rq3> {
    private static final long serialVersionUID = -707001650852963139L;

    SubscriptionDisposable(rq3 rq3Var) {
        super(rq3Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.reactivex.disposables.ReferenceDisposable
    public void onDisposed(@NonNull rq3 rq3Var) {
        rq3Var.cancel();
    }
}
