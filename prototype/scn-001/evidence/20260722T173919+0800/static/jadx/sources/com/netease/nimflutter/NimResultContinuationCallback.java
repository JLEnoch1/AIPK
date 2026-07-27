package com.netease.nimflutter;

import com.netease.nimlib.sdk.RequestCallback;
import defpackage.ce0;
import defpackage.e31;
import defpackage.o40;
import defpackage.pn1;
import kotlin.Result;

/* JADX INFO: loaded from: classes4.dex */
public final class NimResultContinuationCallback<T> implements RequestCallback<T> {
    private final o40<NimResult<T>> continuation;
    private final e31<T, NimResult<T>> handler;

    /* JADX WARN: Multi-variable type inference failed */
    public NimResultContinuationCallback(o40<? super NimResult<T>> o40Var, e31<? super T, NimResult<T>> e31Var) {
        pn1.f(o40Var, "continuation");
        this.continuation = o40Var;
        this.handler = e31Var;
    }

    @Override // com.netease.nimlib.sdk.RequestCallback
    public void onException(Throwable th) {
        o40<NimResult<T>> o40Var = this.continuation;
        Result.a aVar = Result.Companion;
        o40Var.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
    }

    @Override // com.netease.nimlib.sdk.RequestCallback
    public void onFailed(int i) {
        o40<NimResult<T>> o40Var = this.continuation;
        Result.a aVar = Result.Companion;
        o40Var.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
    }

    @Override // com.netease.nimlib.sdk.RequestCallback
    public void onSuccess(T t) {
        NimResult<T> nimResult;
        o40<NimResult<T>> o40Var = this.continuation;
        Result.a aVar = Result.Companion;
        e31<T, NimResult<T>> e31Var = this.handler;
        if (e31Var == null || (nimResult = e31Var.invoke(t)) == null) {
            nimResult = new NimResult<>(0, t, null, null, 12, null);
        }
        o40Var.resumeWith(Result.m788constructorimpl(nimResult));
    }

    public /* synthetic */ NimResultContinuationCallback(o40 o40Var, e31 e31Var, int i, ce0 ce0Var) {
        this(o40Var, (i & 2) != 0 ? null : e31Var);
    }
}
