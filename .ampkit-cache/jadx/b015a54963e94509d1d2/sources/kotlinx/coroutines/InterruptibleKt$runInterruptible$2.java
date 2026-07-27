package kotlinx.coroutines;

import defpackage.c31;
import defpackage.e50;
import defpackage.j90;
import defpackage.k34;
import defpackage.o40;
import defpackage.on1;
import defpackage.p83;
import defpackage.s31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", f = "Interruptible.kt", l = {}, m = "invokeSuspend")
final class InterruptibleKt$runInterruptible$2 extends SuspendLambda implements s31<e50, o40<Object>, Object> {
    final /* synthetic */ c31<Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InterruptibleKt$runInterruptible$2(c31<Object> c31Var, o40<? super InterruptibleKt$runInterruptible$2> o40Var) {
        super(2, o40Var);
        this.$block = c31Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        InterruptibleKt$runInterruptible$2 interruptibleKt$runInterruptible$2 = new InterruptibleKt$runInterruptible$2(this.$block, o40Var);
        interruptibleKt$runInterruptible$2.L$0 = obj;
        return interruptibleKt$runInterruptible$2;
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<Object> o40Var) {
        return ((InterruptibleKt$runInterruptible$2) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlin.coroutines.intrinsics.b.d();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p83.b(obj);
        return on1.b(((e50) this.L$0).getCoroutineContext(), this.$block);
    }
}
