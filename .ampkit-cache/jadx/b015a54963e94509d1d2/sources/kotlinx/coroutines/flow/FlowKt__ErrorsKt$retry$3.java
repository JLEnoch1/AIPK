package kotlinx.coroutines.flow;

import defpackage.j90;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.rp;
import defpackage.s31;
import defpackage.u31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retry$3", f = "Errors.kt", l = {95}, m = "invokeSuspend")
final class FlowKt__ErrorsKt$retry$3 extends SuspendLambda implements u31<my0<Object>, Throwable, Long, o40<? super Boolean>, Object> {
    final /* synthetic */ s31<Throwable, o40<? super Boolean>, Object> $predicate;
    final /* synthetic */ long $retries;
    /* synthetic */ long J$0;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__ErrorsKt$retry$3(long j, s31<? super Throwable, ? super o40<? super Boolean>, ? extends Object> s31Var, o40<? super FlowKt__ErrorsKt$retry$3> o40Var) {
        super(4, o40Var);
        this.$retries = j;
        this.$predicate = s31Var;
    }

    @Override // defpackage.u31
    public /* bridge */ /* synthetic */ Object invoke(my0<Object> my0Var, Throwable th, Long l, o40<? super Boolean> o40Var) {
        return invoke(my0Var, th, l.longValue(), o40Var);
    }

    public final Object invoke(my0<Object> my0Var, Throwable th, long j, o40<? super Boolean> o40Var) {
        FlowKt__ErrorsKt$retry$3 flowKt__ErrorsKt$retry$3 = new FlowKt__ErrorsKt$retry$3(this.$retries, this.$predicate, o40Var);
        flowKt__ErrorsKt$retry$3.L$0 = th;
        flowKt__ErrorsKt$retry$3.J$0 = j;
        return flowKt__ErrorsKt$retry$3.invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            Throwable th = (Throwable) this.L$0;
            if (this.J$0 < this.$retries) {
                s31<Throwable, o40<? super Boolean>, Object> s31Var = this.$predicate;
                this.label = 1;
                obj = s31Var.invoke(th, this);
                if (obj == objD) {
                    return objD;
                }
            }
            return rp.a(z);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p83.b(obj);
        boolean z = ((Boolean) obj).booleanValue();
        return rp.a(z);
    }
}
