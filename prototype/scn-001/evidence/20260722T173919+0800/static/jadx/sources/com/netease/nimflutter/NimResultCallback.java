package com.netease.nimflutter;

import com.netease.nimlib.sdk.RequestCallback;
import defpackage.ce0;
import defpackage.e31;
import defpackage.pn1;

/* JADX INFO: loaded from: classes4.dex */
public final class NimResultCallback<T> implements RequestCallback<T> {
    private final e31<T, NimResult<T>> handler;
    private final ResultCallback<T> resultCallback;

    /* JADX WARN: Multi-variable type inference failed */
    public NimResultCallback(ResultCallback<T> resultCallback, e31<? super T, NimResult<T>> e31Var) {
        pn1.f(resultCallback, "resultCallback");
        this.resultCallback = resultCallback;
        this.handler = e31Var;
    }

    @Override // com.netease.nimlib.sdk.RequestCallback
    public void onException(Throwable th) {
        this.resultCallback.result(new NimResult<>(-1, null, th != null ? th.getMessage() : null, null, 10, null));
    }

    @Override // com.netease.nimlib.sdk.RequestCallback
    public void onFailed(int i) {
        this.resultCallback.result(new NimResult<>(i, null, null, null, 14, null));
    }

    @Override // com.netease.nimlib.sdk.RequestCallback
    public void onSuccess(T t) {
        NimResult<T> nimResult;
        ResultCallback<T> resultCallback = this.resultCallback;
        e31<T, NimResult<T>> e31Var = this.handler;
        if (e31Var == null || (nimResult = e31Var.invoke(t)) == null) {
            nimResult = new NimResult<>(0, t, null, null, 12, null);
        }
        resultCallback.result(nimResult);
    }

    public /* synthetic */ NimResultCallback(ResultCallback resultCallback, e31 e31Var, int i, ce0 ce0Var) {
        this(resultCallback, (i & 2) != 0 ? null : e31Var);
    }

    public /* synthetic */ NimResultCallback(SafeResult safeResult, e31 e31Var, int i, ce0 ce0Var) {
        this(safeResult, (i & 2) != 0 ? null : e31Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NimResultCallback(SafeResult safeResult, e31<? super T, NimResult<T>> e31Var) {
        this(new ResultCallback(safeResult), e31Var);
        pn1.f(safeResult, "safeResult");
    }
}
