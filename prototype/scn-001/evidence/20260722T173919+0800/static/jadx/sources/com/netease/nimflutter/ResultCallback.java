package com.netease.nimflutter;

import defpackage.pn1;

/* JADX INFO: loaded from: classes4.dex */
public final class ResultCallback<T> {
    private final SafeResult safeResult;

    public ResultCallback(SafeResult safeResult) {
        pn1.f(safeResult, "safeResult");
        this.safeResult = safeResult;
    }

    public final void result(NimResult<T> nimResult) {
        pn1.f(nimResult, "data");
        this.safeResult.success(nimResult.toMap());
    }
}
