package io.sentry.android.core;

import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static o f22498b = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f22499a = null;

    private o() {
    }

    public static o a() {
        return f22498b;
    }

    public Boolean b() {
        return this.f22499a;
    }

    synchronized void c(boolean z) {
        this.f22499a = Boolean.valueOf(z);
    }
}
