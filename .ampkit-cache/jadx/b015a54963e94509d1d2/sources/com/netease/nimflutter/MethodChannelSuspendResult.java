package com.netease.nimflutter;

import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import io.flutter.plugin.common.MethodChannel;
import kotlin.NotImplementedError;
import kotlin.Result;

/* JADX INFO: loaded from: classes4.dex */
public final class MethodChannelSuspendResult implements MethodChannel.Result {
    private final o40<Object> continuation;

    public MethodChannelSuspendResult(o40<Object> o40Var) {
        pn1.f(o40Var, "continuation");
        this.continuation = o40Var;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void error(String str, String str2, Object obj) {
        pn1.f(str, "errorCode");
        o40<Object> o40Var = this.continuation;
        Result.a aVar = Result.Companion;
        o40Var.resumeWith(Result.m788constructorimpl(p83.a(new MethodChannelError(str, str2, obj))));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void notImplemented() {
        o40<Object> o40Var = this.continuation;
        Result.a aVar = Result.Companion;
        o40Var.resumeWith(Result.m788constructorimpl(p83.a(new NotImplementedError(null, 1, null))));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void success(Object obj) {
        this.continuation.resumeWith(Result.m788constructorimpl(obj));
    }
}
