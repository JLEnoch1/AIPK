package com.netease.nimlib.sdk;

/* JADX INFO: loaded from: classes4.dex */
public interface RequestCallback<T> {
    void onException(Throwable th);

    void onFailed(int i);

    void onSuccess(T t);
}
