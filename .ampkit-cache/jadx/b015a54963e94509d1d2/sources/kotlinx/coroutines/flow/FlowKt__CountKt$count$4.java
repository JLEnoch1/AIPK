package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
final class FlowKt__CountKt$count$4<T> implements my0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ s31<T, o40<? super Boolean>, Object> f23564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Ref$IntRef f23565b;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__CountKt$count$4(s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var, Ref$IntRef ref$IntRef) {
        this.f23564a = s31Var;
        this.f23565b = ref$IntRef;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.my0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t, o40<? super k34> o40Var) {
        FlowKt__CountKt$count$4$emit$1 flowKt__CountKt$count$4$emit$1;
        FlowKt__CountKt$count$4<T> flowKt__CountKt$count$4;
        if (o40Var instanceof FlowKt__CountKt$count$4$emit$1) {
            flowKt__CountKt$count$4$emit$1 = (FlowKt__CountKt$count$4$emit$1) o40Var;
            int i = flowKt__CountKt$count$4$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__CountKt$count$4$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__CountKt$count$4$emit$1 = new FlowKt__CountKt$count$4$emit$1(this, o40Var);
            }
        }
        Object objInvoke = flowKt__CountKt$count$4$emit$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__CountKt$count$4$emit$1.label;
        if (i2 == 0) {
            p83.b(objInvoke);
            s31<T, o40<? super Boolean>, Object> s31Var = this.f23564a;
            flowKt__CountKt$count$4$emit$1.L$0 = this;
            flowKt__CountKt$count$4$emit$1.label = 1;
            objInvoke = s31Var.invoke(t, flowKt__CountKt$count$4$emit$1);
            if (objInvoke == objD) {
                return objD;
            }
            flowKt__CountKt$count$4 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            flowKt__CountKt$count$4 = (FlowKt__CountKt$count$4) flowKt__CountKt$count$4$emit$1.L$0;
            p83.b(objInvoke);
        }
        if (((Boolean) objInvoke).booleanValue()) {
            flowKt__CountKt$count$4.f23565b.element++;
        }
        return k34.f23233a;
    }
}
