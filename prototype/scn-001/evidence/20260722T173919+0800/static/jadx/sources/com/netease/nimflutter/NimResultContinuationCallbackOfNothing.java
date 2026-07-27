package com.netease.nimflutter;

import com.netease.nimlib.sdk.RequestCallback;
import defpackage.o40;
import defpackage.pn1;
import kotlin.Result;

/* JADX INFO: loaded from: classes4.dex */
public final class NimResultContinuationCallbackOfNothing implements RequestCallback<Void> {
    private final o40<NimResult> continuation;

    /* JADX WARN: Multi-variable type inference failed */
    public NimResultContinuationCallbackOfNothing(o40<? super NimResult> o40Var) {
        pn1.f(o40Var, "continuation");
        this.continuation = o40Var;
    }

    @Override // com.netease.nimlib.sdk.RequestCallback
    public void onException(Throwable th) {
        o40<NimResult> o40Var = this.continuation;
        Result.a aVar = Result.Companion;
        o40Var.resumeWith(Result.m788constructorimpl(new NimResult(-1, null, th != null ? th.getMessage() : null, null, 10, null)));
    }

    @Override // com.netease.nimlib.sdk.RequestCallback
    public void onFailed(int i) {
        o40<NimResult> o40Var = this.continuation;
        Result.a aVar = Result.Companion;
        o40Var.resumeWith(Result.m788constructorimpl(new NimResult(i, null, null, null, 14, null)));
    }

    @Override // com.netease.nimlib.sdk.RequestCallback
    public void onSuccess(Void r2) {
        o40<NimResult> o40Var = this.continuation;
        Result.a aVar = Result.Companion;
        o40Var.resumeWith(Result.m788constructorimpl(NimResult.Companion.getSUCCESS()));
    }
}
