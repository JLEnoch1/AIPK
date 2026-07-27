package io.reactivex;

import defpackage.n23;
import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface FlowableTransformer<Upstream, Downstream> {
    @NonNull
    n23<Downstream> apply(@NonNull Flowable<Upstream> flowable);
}
