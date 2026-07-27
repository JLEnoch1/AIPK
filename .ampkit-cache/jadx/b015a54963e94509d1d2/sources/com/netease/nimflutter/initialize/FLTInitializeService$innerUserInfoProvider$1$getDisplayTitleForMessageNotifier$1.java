package com.netease.nimflutter.initialize;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.netease.nimflutter.ExtensionsKt;
import com.netease.nimflutter.MethodChannelSuspendResult;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import defpackage.e50;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes4.dex */
@j90(c = "com.netease.nimflutter.initialize.FLTInitializeService$innerUserInfoProvider$1$getDisplayTitleForMessageNotifier$1", f = "Initializer.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_PLAY_TYPE}, m = "invokeSuspend")
final class FLTInitializeService$innerUserInfoProvider$1$getDisplayTitleForMessageNotifier$1 extends SuspendLambda implements s31<e50, o40<? super String>, Object> {
    final /* synthetic */ IMMessage $message;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ FLTInitializeService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FLTInitializeService$innerUserInfoProvider$1$getDisplayTitleForMessageNotifier$1(FLTInitializeService fLTInitializeService, IMMessage iMMessage, o40<? super FLTInitializeService$innerUserInfoProvider$1$getDisplayTitleForMessageNotifier$1> o40Var) {
        super(2, o40Var);
        this.this$0 = fLTInitializeService;
        this.$message = iMMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        return new FLTInitializeService$innerUserInfoProvider$1$getDisplayTitleForMessageNotifier$1(this.this$0, this.$message, o40Var);
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<? super String> o40Var) {
        return ((FLTInitializeService$innerUserInfoProvider$1$getDisplayTitleForMessageNotifier$1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            FLTInitializeService fLTInitializeService = this.this$0;
            IMMessage iMMessage = this.$message;
            this.L$0 = fLTInitializeService;
            this.L$1 = iMMessage;
            this.label = 1;
            mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(this), 1);
            muVar.A();
            pn1.c(iMMessage);
            fLTInitializeService.notifyEvent("onGetDisplayTitleForMessageNotifier", a0.f(k14.a("message", ExtensionsKt.toMap(iMMessage))), new MethodChannelSuspendResult(muVar));
            obj = muVar.x();
            if (obj == b.d()) {
                m90.c(this);
            }
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        return (String) obj;
    }
}
