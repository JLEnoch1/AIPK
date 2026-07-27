package kotlinx.coroutines.flow;

import defpackage.e31;
import defpackage.j90;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.sr3;
import defpackage.uk2;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$3$1", f = "Delay.kt", l = {233}, m = "invokeSuspend")
final class FlowKt__DelayKt$debounceInternal$1$3$1 extends SuspendLambda implements e31<o40<? super k34>, Object> {
    final /* synthetic */ my0<Object> $downstream;
    final /* synthetic */ Ref$ObjectRef<Object> $lastValue;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowKt__DelayKt$debounceInternal$1$3$1(my0<Object> my0Var, Ref$ObjectRef<Object> ref$ObjectRef, o40<? super FlowKt__DelayKt$debounceInternal$1$3$1> o40Var) {
        super(1, o40Var);
        this.$downstream = my0Var;
        this.$lastValue = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(o40<?> o40Var) {
        return new FlowKt__DelayKt$debounceInternal$1$3$1(this.$downstream, this.$lastValue, o40Var);
    }

    @Override // defpackage.e31
    public final Object invoke(o40<? super k34> o40Var) {
        return ((FlowKt__DelayKt$debounceInternal$1$3$1) create(o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            my0<Object> my0Var = this.$downstream;
            sr3 sr3Var = uk2.f26819a;
            Object obj2 = this.$lastValue.element;
            if (obj2 == sr3Var) {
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
        this.$lastValue.element = null;
        return k34.f23233a;
    }
}
