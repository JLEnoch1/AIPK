package xyz.luan.audioplayers;

import defpackage.k34;
import defpackage.pn1;
import defpackage.s31;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes6.dex */
/* synthetic */ class AudioplayersPlugin$onAttachedToEngine$2$1 extends FunctionReferenceImpl implements s31<MethodCall, MethodChannel.Result, k34> {
    AudioplayersPlugin$onAttachedToEngine$2$1(Object obj) {
        super(2, obj, AudioplayersPlugin.class, "globalMethodHandler", "globalMethodHandler(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", 0);
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ k34 invoke(MethodCall methodCall, MethodChannel.Result result) {
        invoke2(methodCall, result);
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(methodCall, "p0");
        pn1.f(result, "p1");
        ((AudioplayersPlugin) this.receiver).r(methodCall, result);
    }
}
