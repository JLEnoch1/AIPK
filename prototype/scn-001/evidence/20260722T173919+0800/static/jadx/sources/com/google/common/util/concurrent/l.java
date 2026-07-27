package com.google.common.util.concurrent;

import defpackage.nz2;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Executor f11575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractFuture f11576b;

        a(Executor executor, AbstractFuture abstractFuture) {
            this.f11575a = executor;
            this.f11576b = abstractFuture;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f11575a.execute(runnable);
            } catch (RejectedExecutionException e) {
                this.f11576b.D(e);
            }
        }
    }

    public static Executor a() {
        return DirectExecutor.INSTANCE;
    }

    static Executor b(Executor executor, AbstractFuture<?> abstractFuture) {
        nz2.p(executor);
        nz2.p(abstractFuture);
        return executor == a() ? executor : new a(executor, abstractFuture);
    }
}
