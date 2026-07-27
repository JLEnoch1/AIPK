package io.reactivex.internal.fuseable;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface QueueFuseable<T> extends SimpleQueue<T> {
    public static final int ANY = 3;
    public static final int ASYNC = 2;
    public static final int BOUNDARY = 4;
    public static final int NONE = 0;
    public static final int SYNC = 1;

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    /* synthetic */ void clear();

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    /* synthetic */ boolean isEmpty();

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    /* synthetic */ boolean offer(@NonNull T t);

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    /* synthetic */ boolean offer(@NonNull T t, @NonNull T t2);

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    /* synthetic */ T poll() throws Exception;

    int requestFusion(int i);
}
