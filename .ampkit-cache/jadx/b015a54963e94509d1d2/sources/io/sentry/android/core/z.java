package io.sentry.android.core;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes5.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f22527a;

    z() {
        this(Looper.getMainLooper());
    }

    public Thread a() {
        return this.f22527a.getLooper().getThread();
    }

    public void b(Runnable runnable) {
        this.f22527a.post(runnable);
    }

    z(Looper looper) {
        this.f22527a = new Handler(looper);
    }
}
