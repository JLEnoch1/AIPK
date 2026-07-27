package com.netease.nimlib.i;

import com.netease.nimlib.sdk.AbortableFuture;
import com.netease.nimlib.sdk.RequestCallback;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i<T> implements AbortableFuture {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected T f15179c;

    public i(T t) {
        this.f15179c = t;
    }

    @Override // com.netease.nimlib.sdk.InvocationFuture
    public void setCallback(RequestCallback requestCallback) {
    }
}
