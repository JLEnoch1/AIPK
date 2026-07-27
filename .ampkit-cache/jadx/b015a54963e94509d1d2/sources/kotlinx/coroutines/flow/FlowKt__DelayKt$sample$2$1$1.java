package kotlinx.coroutines.flow;

import defpackage.bw;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.uk2;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.ChildCancelledException;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$1", f = "Delay.kt", l = {}, m = "invokeSuspend")
final class FlowKt__DelayKt$sample$2$1$1 extends SuspendLambda implements s31<bw<? extends Object>, o40<? super k34>, Object> {
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    final /* synthetic */ ReceiveChannel<k34> $ticker;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$sample$2$1$1(Ref$ObjectRef<Object> ref$ObjectRef, ReceiveChannel<k34> receiveChannel, o40<? super FlowKt__DelayKt$sample$2$1$1> o40Var) {
        super(2, o40Var);
        this.$lastValue = ref$ObjectRef;
        this.$ticker = receiveChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        FlowKt__DelayKt$sample$2$1$1 flowKt__DelayKt$sample$2$1$1 = new FlowKt__DelayKt$sample$2$1$1(this.$lastValue, this.$ticker, o40Var);
        flowKt__DelayKt$sample$2$1$1.L$0 = obj;
        return flowKt__DelayKt$sample$2$1$1;
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ Object invoke(bw<? extends Object> bwVar, o40<? super k34> o40Var) {
        return m802invokeWpGqRn0(bwVar.k(), o40Var);
    }

    /* JADX INFO: renamed from: invoke-WpGqRn0, reason: not valid java name */
    public final Object m802invokeWpGqRn0(Object obj, o40<? super k34> o40Var) {
        return ((FlowKt__DelayKt$sample$2$1$1) create(bw.b(obj), o40Var)).invokeSuspend(k34.f23233a);
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [T, sr3] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p83.b(obj);
        ?? K = ((bw) this.L$0).k();
        Ref$ObjectRef<Object> ref$ObjectRef = this.$lastValue;
        boolean z = K instanceof bw.c;
        if (!z) {
            ref$ObjectRef.element = K;
        }
        ReceiveChannel<k34> receiveChannel = this.$ticker;
        if (z) {
            Throwable thE = bw.e(K);
            if (thE != null) {
                throw thE;
            }
            receiveChannel.b(new ChildCancelledException());
            ref$ObjectRef.element = uk2.f26821c;
        }
        return k34.f23233a;
    }
}
