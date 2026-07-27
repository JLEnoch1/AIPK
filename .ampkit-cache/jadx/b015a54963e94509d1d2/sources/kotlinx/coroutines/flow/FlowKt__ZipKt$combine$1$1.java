package kotlinx.coroutines.flow;

import defpackage.j90;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.t31;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@j90(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", l = {33, 33}, m = "invokeSuspend")
final class FlowKt__ZipKt$combine$1$1 extends SuspendLambda implements t31<my0<Object>, Object[], o40<? super k34>, Object> {
    final /* synthetic */ t31<Object, Object, o40<Object>, Object> $transform;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__ZipKt$combine$1$1(t31<Object, Object, ? super o40<Object>, ? extends Object> t31Var, o40<? super FlowKt__ZipKt$combine$1$1> o40Var) {
        super(3, o40Var);
        this.$transform = t31Var;
    }

    @Override // defpackage.t31
    public final Object invoke(my0<Object> my0Var, Object[] objArr, o40<? super k34> o40Var) {
        FlowKt__ZipKt$combine$1$1 flowKt__ZipKt$combine$1$1 = new FlowKt__ZipKt$combine$1$1(this.$transform, o40Var);
        flowKt__ZipKt$combine$1$1.L$0 = my0Var;
        flowKt__ZipKt$combine$1$1.L$1 = objArr;
        return flowKt__ZipKt$combine$1$1.invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        my0 my0Var;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            my0Var = (my0) this.L$0;
            Object[] objArr = (Object[]) this.L$1;
            t31<Object, Object, o40<Object>, Object> t31Var = this.$transform;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            this.L$0 = my0Var;
            this.label = 1;
            obj = t31Var.invoke(obj2, obj3, this);
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p83.b(obj);
                return k34.f23233a;
            }
            my0Var = (my0) this.L$0;
            p83.b(obj);
        }
        this.L$0 = null;
        this.label = 2;
        if (my0Var.emit(obj, this) == objD) {
            return objD;
        }
        return k34.f23233a;
    }
}
