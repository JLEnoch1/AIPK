package com.netease.nimlib.i.a.b;

import com.netease.nimlib.sdk.RequestCallbackWrapper;

/* JADX INFO: loaded from: classes4.dex */
public class a<T> extends RequestCallbackWrapper<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b<T> f15098a;

    public a(b<T> bVar) {
        this.f15098a = bVar;
    }

    @Override // com.netease.nimlib.sdk.RequestCallbackWrapper
    public void onResult(int i, T t, Throwable th) {
        this.f15098a.a(i, t, th);
    }
}
