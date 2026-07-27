package com.netease.nimlib.i.a.b;

import com.netease.nimlib.sdk.util.api.RequestResult;

/* JADX INFO: loaded from: classes4.dex */
public class b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.netease.nimlib.i.a.c.b f15099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RequestResult<T> f15100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15101c = false;

    public void a(com.netease.nimlib.i.a.c.b bVar) {
        this.f15099a = bVar;
    }

    public RequestResult<T> b() {
        return this.f15100b;
    }

    public void a(int i) {
        if (this.f15100b != null) {
            return;
        }
        this.f15100b = new RequestResult<>(i);
    }

    void a(int i, T t, Throwable th) {
        if (this.f15100b != null) {
            return;
        }
        this.f15100b = new RequestResult<>(i, t, th);
        this.f15101c = true;
        com.netease.nimlib.i.a.c.b bVar = this.f15099a;
        if (bVar != null) {
            bVar.b();
        }
    }

    public boolean a() {
        return this.f15101c;
    }
}
