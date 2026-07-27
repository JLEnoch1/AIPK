package com.netease.nimlib.sdk;

/* JADX INFO: loaded from: classes4.dex */
public interface AbortableFuture<T> extends InvocationFuture<T> {
    boolean abort();
}
