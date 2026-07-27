package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes5.dex */
public final class FlowKt__LimitKt$collectWhile$collector$1<T> implements my0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ s31<T, o40<? super Boolean>, Object> f23576a;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__LimitKt$collectWhile$collector$1(s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var) {
        this.f23576a = s31Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.my0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object emit(T t, o40<? super k34> o40Var) {
        FlowKt__LimitKt$collectWhile$collector$1$emit$1 flowKt__LimitKt$collectWhile$collector$1$emit$1;
        FlowKt__LimitKt$collectWhile$collector$1<T> flowKt__LimitKt$collectWhile$collector$1;
        if (o40Var instanceof FlowKt__LimitKt$collectWhile$collector$1$emit$1) {
            flowKt__LimitKt$collectWhile$collector$1$emit$1 = (FlowKt__LimitKt$collectWhile$collector$1$emit$1) o40Var;
            int i = flowKt__LimitKt$collectWhile$collector$1$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$collectWhile$collector$1$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$collectWhile$collector$1$emit$1 = new FlowKt__LimitKt$collectWhile$collector$1$emit$1(this, o40Var);
            }
        }
        Object objInvoke = flowKt__LimitKt$collectWhile$collector$1$emit$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__LimitKt$collectWhile$collector$1$emit$1.label;
        if (i2 == 0) {
            p83.b(objInvoke);
            s31<T, o40<? super Boolean>, Object> s31Var = this.f23576a;
            flowKt__LimitKt$collectWhile$collector$1$emit$1.L$0 = this;
            flowKt__LimitKt$collectWhile$collector$1$emit$1.label = 1;
            objInvoke = s31Var.invoke(t, flowKt__LimitKt$collectWhile$collector$1$emit$1);
            if (objInvoke == objD) {
                return objD;
            }
            flowKt__LimitKt$collectWhile$collector$1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__LimitKt$collectWhile$collector$1 = (FlowKt__LimitKt$collectWhile$collector$1) flowKt__LimitKt$collectWhile$collector$1$emit$1.L$0;
            p83.b(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            return k34.f23233a;
        }
        throw new AbortFlowException(flowKt__LimitKt$collectWhile$collector$1);
    }
}
