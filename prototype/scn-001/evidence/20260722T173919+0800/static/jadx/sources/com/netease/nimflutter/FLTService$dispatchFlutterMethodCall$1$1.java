package com.netease.nimflutter;

import com.netease.yunxin.kit.alog.ALog;
import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import java.util.Map;
import kotlin.Result;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes4.dex */
@j90(c = "com.netease.nimflutter.FLTService$dispatchFlutterMethodCall$1$1", f = "FLTService.kt", l = {40}, m = "invokeSuspend")
final class FLTService$dispatchFlutterMethodCall$1$1 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
    final /* synthetic */ Map<String, ?> $arguments;
    final /* synthetic */ s31<Map<String, ?>, o40<? super NimResult<?>>, Object> $func;
    final /* synthetic */ String $method;
    final /* synthetic */ SafeResult $safeResult;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FLTService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FLTService$dispatchFlutterMethodCall$1$1(s31<? super Map<String, ?>, ? super o40<? super NimResult<?>>, ? extends Object> s31Var, Map<String, ?> map, SafeResult safeResult, FLTService fLTService, String str, o40<? super FLTService$dispatchFlutterMethodCall$1$1> o40Var) {
        super(2, o40Var);
        this.$func = s31Var;
        this.$arguments = map;
        this.$safeResult = safeResult;
        this.this$0 = fLTService;
        this.$method = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        FLTService$dispatchFlutterMethodCall$1$1 fLTService$dispatchFlutterMethodCall$1$1 = new FLTService$dispatchFlutterMethodCall$1$1(this.$func, this.$arguments, this.$safeResult, this.this$0, this.$method, o40Var);
        fLTService$dispatchFlutterMethodCall$1$1.L$0 = obj;
        return fLTService$dispatchFlutterMethodCall$1$1;
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
        return ((FLTService$dispatchFlutterMethodCall$1$1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM788constructorimpl;
        Object objD = b.d();
        int i = this.label;
        try {
            if (i == 0) {
                p83.b(obj);
                s31<Map<String, ?>, o40<? super NimResult<?>>, Object> s31Var = this.$func;
                Map<String, ?> map = this.$arguments;
                Result.a aVar = Result.Companion;
                this.label = 1;
                obj = s31Var.invoke(map, this);
                if (obj == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            objM788constructorimpl = Result.m788constructorimpl((NimResult) obj);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        SafeResult safeResult = this.$safeResult;
        FLTService fLTService = this.this$0;
        String str = this.$method;
        Throwable thM791exceptionOrNullimpl = Result.m791exceptionOrNullimpl(objM788constructorimpl);
        if (thM791exceptionOrNullimpl == null) {
            safeResult.success(((NimResult) objM788constructorimpl).toMap());
        } else {
            ALog.e(fLTService.getServiceName() + "_K", str + " onException", thM791exceptionOrNullimpl);
            safeResult.success(new NimResult(-1, null, thM791exceptionOrNullimpl.getMessage(), null, 10, null).toMap());
        }
        return k34.f23233a;
    }
}
