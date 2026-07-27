package com.netease.nimlib.v2.g;

import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.v2.V2NIMFailureCallback;
import com.netease.nimlib.sdk.v2.V2NIMProgressCallback;
import com.netease.nimlib.sdk.v2.V2NIMSuccessCallback;

/* JADX INFO: loaded from: classes4.dex */
public class k<T> extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V2NIMSuccessCallback<T> f17250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private V2NIMFailureCallback f17251c;
    private V2NIMProgressCallback d;

    public void a(V2NIMSuccessCallback<T> v2NIMSuccessCallback) {
        this.f17250b = v2NIMSuccessCallback;
    }

    public V2NIMSuccessCallback<T> s() {
        return this.f17250b;
    }

    public V2NIMFailureCallback t() {
        return this.f17251c;
    }

    public V2NIMProgressCallback u() {
        return this.d;
    }

    public void a(V2NIMFailureCallback v2NIMFailureCallback) {
        this.f17251c = v2NIMFailureCallback;
    }

    public void a(V2NIMProgressCallback v2NIMProgressCallback) {
        this.d = v2NIMProgressCallback;
    }
}
