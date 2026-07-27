package kotlinx.coroutines.flow;

import defpackage.ax3;
import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.qq0;
import defpackage.t31;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__EmittersKt {
    public static final void b(my0<?> my0Var) {
        if (my0Var instanceof ax3) {
            throw ((ax3) my0Var).f1932a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object c(my0<? super T> my0Var, t31<? super my0<? super T>, ? super Throwable, ? super o40<? super k34>, ? extends Object> t31Var, Throwable th, o40<? super k34> o40Var) {
        FlowKt__EmittersKt$invokeSafely$1 flowKt__EmittersKt$invokeSafely$1;
        if (o40Var instanceof FlowKt__EmittersKt$invokeSafely$1) {
            flowKt__EmittersKt$invokeSafely$1 = (FlowKt__EmittersKt$invokeSafely$1) o40Var;
            int i = flowKt__EmittersKt$invokeSafely$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__EmittersKt$invokeSafely$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__EmittersKt$invokeSafely$1 = new FlowKt__EmittersKt$invokeSafely$1(o40Var);
            }
        }
        Object obj = flowKt__EmittersKt$invokeSafely$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__EmittersKt$invokeSafely$1.label;
        try {
            if (i2 == 0) {
                p83.b(obj);
                flowKt__EmittersKt$invokeSafely$1.L$0 = th;
                flowKt__EmittersKt$invokeSafely$1.label = 1;
                if (t31Var.invoke(my0Var, th, flowKt__EmittersKt$invokeSafely$1) == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) flowKt__EmittersKt$invokeSafely$1.L$0;
                p83.b(obj);
            }
            return k34.f23233a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                qq0.a(th2, th);
            }
            throw th2;
        }
    }
}
