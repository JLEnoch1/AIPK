package com.bumptech.glide.request;

import defpackage.n63;

/* JADX INFO: loaded from: classes2.dex */
public interface RequestCoordinator {

    public enum RequestState {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        private final boolean isComplete;

        RequestState(boolean z) {
            this.isComplete = z;
        }

        boolean isComplete() {
            return this.isComplete;
        }
    }

    boolean a();

    boolean b(n63 n63Var);

    void c(n63 n63Var);

    void d(n63 n63Var);

    boolean f(n63 n63Var);

    RequestCoordinator getRoot();

    boolean i(n63 n63Var);
}
