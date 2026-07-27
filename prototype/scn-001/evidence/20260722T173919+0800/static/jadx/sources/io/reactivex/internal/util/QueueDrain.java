package io.reactivex.internal.util;

import defpackage.pq3;

/* JADX INFO: loaded from: classes5.dex */
public interface QueueDrain<T, U> {
    boolean accept(pq3<? super U> pq3Var, T t);

    boolean cancelled();

    boolean done();

    boolean enter();

    Throwable error();

    int leave(int i);

    long produced(long j);

    long requested();
}
