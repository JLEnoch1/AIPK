package io.reactivex.internal.operators.maybe;

import defpackage.n23;
import io.reactivex.MaybeSource;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes5.dex */
public enum MaybeToPublisher implements Function<MaybeSource<Object>, n23<Object>> {
    INSTANCE;

    public static <T> Function<MaybeSource<T>, n23<T>> instance() {
        return INSTANCE;
    }

    @Override // io.reactivex.functions.Function
    public n23<Object> apply(MaybeSource<Object> maybeSource) throws Exception {
        return new MaybeToFlowable(maybeSource);
    }
}
