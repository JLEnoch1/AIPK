package kotlinx.coroutines.channels;

import defpackage.bw;
import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.qe3;
import defpackage.s31;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend")
final class ChannelsKt__ChannelsKt$trySendBlocking$2 extends SuspendLambda implements s31<e50, o40<? super bw<? extends k34>>, Object> {
    final /* synthetic */ Object $element;
    final /* synthetic */ qe3<Object> $this_trySendBlocking;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelsKt__ChannelsKt$trySendBlocking$2(qe3<Object> qe3Var, Object obj, o40<? super ChannelsKt__ChannelsKt$trySendBlocking$2> o40Var) {
        super(2, o40Var);
        this.$this_trySendBlocking = qe3Var;
        this.$element = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        ChannelsKt__ChannelsKt$trySendBlocking$2 channelsKt__ChannelsKt$trySendBlocking$2 = new ChannelsKt__ChannelsKt$trySendBlocking$2(this.$this_trySendBlocking, this.$element, o40Var);
        channelsKt__ChannelsKt$trySendBlocking$2.L$0 = obj;
        return channelsKt__ChannelsKt$trySendBlocking$2;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(e50 e50Var, o40<? super bw<k34>> o40Var) {
        return ((ChannelsKt__ChannelsKt$trySendBlocking$2) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ Object invoke(e50 e50Var, o40<? super bw<? extends k34>> o40Var) {
        return invoke2(e50Var, (o40<? super bw<k34>>) o40Var);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM788constructorimpl;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        try {
            if (i == 0) {
                p83.b(obj);
                qe3<Object> qe3Var = this.$this_trySendBlocking;
                Object obj2 = this.$element;
                Result.a aVar = Result.Companion;
                this.label = 1;
                if (qe3Var.m(obj2, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
            }
            objM788constructorimpl = Result.m788constructorimpl(k34.f23233a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        return bw.b(Result.m795isSuccessimpl(objM788constructorimpl) ? bw.f2279b.c(k34.f23233a) : bw.f2279b.a(Result.m791exceptionOrNullimpl(objM788constructorimpl)));
    }
}
