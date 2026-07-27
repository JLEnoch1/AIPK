package com.netease.nimlib.v2.g;

import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMProgressCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;

/* JADX INFO: loaded from: classes4.dex */
public class j<T> extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V2NIMSuccessCallback<T> f17248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V2NIMFailureCallback f17249c;
    private V2NIMProgressCallback d;

    public j(b bVar) {
        super(bVar);
    }

    public void a(V2NIMSuccessCallback<T> v2NIMSuccessCallback) {
        this.f17248b = v2NIMSuccessCallback;
    }

    public V2NIMSuccessCallback<T> q() {
        return this.f17248b;
    }

    public V2NIMFailureCallback r() {
        return this.f17249c;
    }

    public V2NIMProgressCallback s() {
        return this.d;
    }

    public void a(V2NIMFailureCallback v2NIMFailureCallback) {
        this.f17249c = v2NIMFailureCallback;
    }

    public void a(V2NIMProgressCallback v2NIMProgressCallback) {
        this.d = v2NIMProgressCallback;
    }
}
