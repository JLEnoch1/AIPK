package com.netease.nimflutter.services;

import com.netease.nimflutter.MethodChannelSuspendResult;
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
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes4.dex */
@j90(c = "com.netease.nimflutter.services.FLTChatroomService$enterChatroom$2$callback$1$1", f = "FLTChatroomService.kt", l = {955}, m = "invokeSuspend")
final class FLTChatroomService$enterChatroom$2$callback$1$1 extends SuspendLambda implements s31<e50, o40<? super List<? extends String>>, Object> {
    final /* synthetic */ String $acc;
    final /* synthetic */ String $id;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FLTChatroomService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FLTChatroomService$enterChatroom$2$callback$1$1(FLTChatroomService fLTChatroomService, String str, String str2, o40<? super FLTChatroomService$enterChatroom$2$callback$1$1> o40Var) {
        super(2, o40Var);
        this.this$0 = fLTChatroomService;
        this.$id = str;
        this.$acc = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        return new FLTChatroomService$enterChatroom$2$callback$1$1(this.this$0, this.$id, this.$acc, o40Var);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(e50 e50Var, o40<? super List<String>> o40Var) {
        return ((FLTChatroomService$enterChatroom$2$callback$1$1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ Object invoke(e50 e50Var, o40<? super List<? extends String>> o40Var) {
        return invoke2(e50Var, (o40<? super List<String>>) o40Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            FLTChatroomService fLTChatroomService = this.this$0;
            String str = this.$id;
            String str2 = this.$acc;
            this.L$0 = fLTChatroomService;
            this.L$1 = str;
            this.L$2 = str2;
            this.label = 1;
            mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(this), 1);
            muVar.A();
            pn1.e(str, "id");
            fLTChatroomService.notifyEvent("getIndependentModeLinkAddress", b0.k(k14.a("roomId", str), k14.a("account", str2)), new MethodChannelSuspendResult(muVar));
            obj = muVar.x();
            if (obj == kotlin.coroutines.intrinsics.b.d()) {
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
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }
}
