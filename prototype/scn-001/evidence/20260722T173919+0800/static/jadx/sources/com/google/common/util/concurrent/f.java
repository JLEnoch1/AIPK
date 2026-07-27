package com.google.common.util.concurrent;

import com.google.common.util.concurrent.j;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.gv1;
import defpackage.j34;
import defpackage.nz2;
import defpackage.o31;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends i {
    @CanIgnoreReturnValue
    public static <V> V a(Future<V> future) throws ExecutionException {
        nz2.z(future.isDone(), "Future was expected to be done: %s", future);
        return (V) j34.a(future);
    }

    public static <V> gv1<V> b(Throwable th) {
        nz2.p(th);
        return new j.a(th);
    }

    public static <V> gv1<V> c(V v) {
        return v == null ? (gv1<V>) j.f11572b : new j(v);
    }

    public static <I, O> gv1<O> d(gv1<I> gv1Var, o31<? super I, ? extends O> o31Var, Executor executor) {
        return a.G(gv1Var, o31Var, executor);
    }
}
