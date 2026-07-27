package io.reactivex;

import defpackage.pq3;
import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: classes5.dex */
public interface FlowableOperator<Downstream, Upstream> {
    @NonNull
    pq3<? super Upstream> apply(@NonNull pq3<? super Downstream> pq3Var) throws Exception;
}
