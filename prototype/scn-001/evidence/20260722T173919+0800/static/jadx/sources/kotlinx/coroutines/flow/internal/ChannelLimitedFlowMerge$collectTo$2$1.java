package kotlinx.coroutines.flow.internal;

import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.ly0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.ue3;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", f = "Merge.kt", l = {96}, m = "invokeSuspend")
final class ChannelLimitedFlowMerge$collectTo$2$1 extends SuspendLambda implements s31<e50, o40<? super k34>, Object> {
    final /* synthetic */ ue3<Object> $collector;
    final /* synthetic */ ly0<Object> $flow;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChannelLimitedFlowMerge$collectTo$2$1(ly0<Object> ly0Var, ue3<Object> ue3Var, o40<? super ChannelLimitedFlowMerge$collectTo$2$1> o40Var) {
        super(2, o40Var);
        this.$flow = ly0Var;
        this.$collector = ue3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        return new ChannelLimitedFlowMerge$collectTo$2$1(this.$flow, this.$collector, o40Var);
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<? super k34> o40Var) {
        return ((ChannelLimitedFlowMerge$collectTo$2$1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            ly0<Object> ly0Var = this.$flow;
            ue3<Object> ue3Var = this.$collector;
            this.label = 1;
            if (ly0Var.collect(ue3Var, this) == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        return k34.f23233a;
    }
}
