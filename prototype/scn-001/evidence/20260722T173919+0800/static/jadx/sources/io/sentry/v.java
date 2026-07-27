package io.sentry;

import defpackage.gg1;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes5.dex */
final class v implements gg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v f22797a = new v();

    private v() {
    }

    public static gg1 e() {
        return f22797a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object f() throws Exception {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object g() throws Exception {
        return null;
    }

    @Override // defpackage.gg1
    public void a(long j) {
    }

    @Override // defpackage.gg1
    public Future<?> b(Runnable runnable, long j) {
        return new FutureTask(new Callable() { // from class: io.sentry.u
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v.f();
            }
        });
    }

    @Override // defpackage.gg1
    public boolean isClosed() {
        return false;
    }

    @Override // defpackage.gg1
    public Future<?> submit(Runnable runnable) {
        return new FutureTask(new Callable() { // from class: io.sentry.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return v.g();
            }
        });
    }
}
