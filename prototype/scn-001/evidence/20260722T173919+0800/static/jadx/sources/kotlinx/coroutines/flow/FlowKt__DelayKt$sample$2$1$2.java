package kotlinx.coroutines.flow;

import defpackage.j90;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.uk2;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$sample$2$1$2", f = "Delay.kt", l = {300}, m = "invokeSuspend")
final class FlowKt__DelayKt$sample$2$1$2 extends SuspendLambda implements s31<k34, o40<? super k34>, Object> {
    final /* synthetic */ my0<Object> $downstream;
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$sample$2$1$2(Ref$ObjectRef<Object> ref$ObjectRef, my0<Object> my0Var, o40<? super FlowKt__DelayKt$sample$2$1$2> o40Var) {
        super(2, o40Var);
        this.$lastValue = ref$ObjectRef;
        this.$downstream = my0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        return new FlowKt__DelayKt$sample$2$1$2(this.$lastValue, this.$downstream, o40Var);
    }

    @Override // defpackage.s31
    public final Object invoke(k34 k34Var, o40<? super k34> o40Var) {
        return ((FlowKt__DelayKt$sample$2$1$2) create(k34Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            Ref$ObjectRef<Object> ref$ObjectRef = this.$lastValue;
            Object obj2 = ref$ObjectRef.element;
            if (obj2 == null) {
                return k34.f23233a;
            }
            ref$ObjectRef.element = null;
            my0<Object> my0Var = this.$downstream;
            if (obj2 == uk2.f26819a) {
                obj2 = null;
            }
            this.label = 1;
            if (my0Var.emit(obj2, this) == objD) {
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
