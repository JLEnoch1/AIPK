package xyz.luan.audioplayers;

import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
@j90(c = "xyz.luan.audioplayers.AudioplayersPlugin$safeCall$1", f = "AudioplayersPlugin.kt", l = {}, m = "invokeSuspend")
final class AudioplayersPlugin$safeCall$1 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
    final /* synthetic */ MethodCall $call;
    final /* synthetic */ s31<MethodCall, MethodChannel.Result, k34> $handler;
    final /* synthetic */ MethodChannel.Result $response;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    AudioplayersPlugin$safeCall$1(s31<? super MethodCall, ? super MethodChannel.Result, k34> s31Var, MethodCall methodCall, MethodChannel.Result result, o40<? super AudioplayersPlugin$safeCall$1> o40Var) {
        super(2, o40Var);
        this.$handler = s31Var;
        this.$call = methodCall;
        this.$response = result;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        return new AudioplayersPlugin$safeCall$1(this.$handler, this.$call, this.$response, o40Var);
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
        return ((AudioplayersPlugin$safeCall$1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p83.b(obj);
        try {
            this.$handler.invoke(this.$call, this.$response);
        } catch (Exception e) {
            this.$response.error("Unexpected AndroidAudioError", e.getMessage(), e);
        }
        return k34.f23233a;
    }
}
