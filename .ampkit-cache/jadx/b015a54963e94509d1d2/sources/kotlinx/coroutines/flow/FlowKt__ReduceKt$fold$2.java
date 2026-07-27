package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.t31;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowKt__ReduceKt$fold$2<T> implements my0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Ref$ObjectRef<R> f23595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t31<R, T, o40<? super R>, Object> f23596b;

    /* JADX WARN: Multi-variable type inference failed */
    public FlowKt__ReduceKt$fold$2(Ref$ObjectRef<R> ref$ObjectRef, t31<? super R, ? super T, ? super o40<? super R>, ? extends Object> t31Var) {
        this.f23595a = ref$ObjectRef;
        this.f23596b = t31Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.my0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t, o40<? super k34> o40Var) {
        FlowKt__ReduceKt$fold$2$emit$1 flowKt__ReduceKt$fold$2$emit$1;
        Ref$ObjectRef ref$ObjectRef;
        if (o40Var instanceof FlowKt__ReduceKt$fold$2$emit$1) {
            flowKt__ReduceKt$fold$2$emit$1 = (FlowKt__ReduceKt$fold$2$emit$1) o40Var;
            int i = flowKt__ReduceKt$fold$2$emit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ReduceKt$fold$2$emit$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ReduceKt$fold$2$emit$1 = new FlowKt__ReduceKt$fold$2$emit$1(this, o40Var);
            }
        }
        Object obj = flowKt__ReduceKt$fold$2$emit$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ReduceKt$fold$2$emit$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = this.f23595a;
            t31<R, T, o40<? super R>, Object> t31Var = this.f23596b;
            T t2 = ref$ObjectRef2.element;
            flowKt__ReduceKt$fold$2$emit$1.L$0 = ref$ObjectRef2;
            flowKt__ReduceKt$fold$2$emit$1.label = 1;
            Object objInvoke = t31Var.invoke((R) t2, t, flowKt__ReduceKt$fold$2$emit$1);
            if (objInvoke == objD) {
                return objD;
            }
            obj = (T) objInvoke;
            ref$ObjectRef = ref$ObjectRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ReduceKt$fold$2$emit$1.L$0;
            p83.b(obj);
        }
        ref$ObjectRef.element = (T) obj;
        return k34.f23233a;
    }
}
